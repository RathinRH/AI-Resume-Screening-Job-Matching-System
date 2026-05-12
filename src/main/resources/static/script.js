// ═══════════════════════════════════════════════════════════════════ STATE ══
const API = '';
let currentTheme = localStorage.getItem('theme') || 'dark';
let currentTab = 'candidate';
let lastRankData = null;

// ══════════════════════════════════════════════════════════════ BOOT ══════════
document.addEventListener('DOMContentLoaded', () => {
    applyTheme(currentTheme);
    loadJobsDropdown();
    setupDragDrop();
    loadRecruiterData();
});

// ══════════════════════════════════════════════════════════ THEME ══════════════
function toggleTheme() {
    currentTheme = currentTheme === 'dark' ? 'light' : 'dark';
    applyTheme(currentTheme);
    localStorage.setItem('theme', currentTheme);
}

function applyTheme(theme) {
    document.documentElement.setAttribute('data-theme', theme);
    const icon = document.getElementById('themeIcon');
    icon.style.opacity = '0';
    setTimeout(() => {
        icon.textContent = theme === 'dark' ? 'light_mode' : 'dark_mode';
        icon.style.opacity = '1';
    }, 150);
}

// ══════════════════════════════════════════════════════ TAB SWITCHING ══════════
function switchTab(tab) {
    if (tab === currentTab) return;

    const newPage = document.getElementById(`page-${tab}`);
    if (!newPage) return;

    // Hide all
    ['candidate', 'rankings', 'recruiter', 'results'].forEach(t => {
        const p = document.getElementById(`page-${t}`);
        const b = document.getElementById(`tab-${t}`);
        if (p) { p.classList.add('hidden'); p.classList.remove('active'); }
        if (b) { b.classList.remove('active'); }
    });

    // Show new
    newPage.classList.remove('hidden');
    // small timeout to allow display:flex to apply before adding active class for opacity transition
    setTimeout(() => {
        newPage.classList.add('active');
    }, 10);
    
    const btn = document.getElementById(`tab-${tab}`);
    if (btn) btn.classList.add('active');

    currentTab = tab;
}

// ══════════════════════════════════════════════ JOB DROPDOWN LOADER ═══════════
async function loadJobsDropdown() {
    try {
        const jobs = await fetchJSON('/jobs');
        const select = document.getElementById('jobRole');

        const placeholder = '— Select Opportunity —';
        if (select) select.innerHTML = `<option value="">${placeholder}</option>`;

        jobs.forEach(j => {
            const opt1 = new Option(j.title, j.title);
            if (select) select.appendChild(opt1);
        });
    } catch {
        console.warn('Could not load jobs from DB');
    }
}

// ══════════════════════════════════════════════════════ FILE UPLOAD ═══════════
function setupDragDrop() {
    const zone = document.getElementById('dropZone');
    if (!zone) return;
    ['dragenter', 'dragover', 'dragleave', 'drop'].forEach(e => zone.addEventListener(e, ev => { ev.preventDefault(); ev.stopPropagation(); }));
    zone.addEventListener('dragenter', () => zone.classList.add('drag-over'));
    zone.addEventListener('dragleave', () => zone.classList.remove('drag-over'));
    zone.addEventListener('drop', e => {
        zone.classList.remove('drag-over');
        if (e.dataTransfer.files.length) uploadResume(e.dataTransfer.files[0]);
    });
}

function uploadResume(droppedFile) {
    const fileInput = document.getElementById('resumeFile');
    const file = droppedFile || (fileInput.files[0] || null);
    if (!file) return;

    const zone = document.getElementById('dropZone');
    const icon = document.getElementById('dropIcon');
    const text = document.getElementById('dropText');

    zone.classList.remove('success');
    icon.style.animation = 'spin 1s linear infinite';
    icon.textContent = 'sync';
    text.innerHTML = `<em>Analyzing <strong>${file.name}</strong>...</em>`;
    zone.style.pointerEvents = 'none';

    const fd = new FormData();
    fd.append('file', file);

    fetch('/resumes/upload', { method: 'POST', body: fd })
        .then(r => { if (!r.ok) throw new Error('HTTP ' + r.status); return r.json(); })
        .then(data => {
            zone.style.pointerEvents = '';
            icon.style.animation = '';

            if (data.skills && data.skills.trim()) {
                document.getElementById('resumeSkills').value = data.skills;
                icon.textContent = 'task_alt';
                zone.classList.add('success');
                text.innerHTML = `<strong>${file.name}</strong> analyzed successfully`;
            } else {
                icon.textContent = 'info';
                text.innerHTML = `No keywords found in <strong>${file.name}</strong>`;
            }
            if (data.experience > 0) document.getElementById('experience').value = data.experience;

            // Populate candidate info panel
            const info = document.getElementById('candidateInfo');
            const placeholder = document.getElementById('uploadPlaceholder');
            if (data.candidateName || data.email || data.phone || data.education) {
                if (placeholder) placeholder.classList.add('hidden');
                info.classList.remove('hidden');
                document.getElementById('infoName').textContent = data.candidateName || '—';
                document.getElementById('infoEmail').textContent = data.email || '—';
                document.getElementById('infoPhone').textContent = data.phone || '—';
                document.getElementById('infoEduc').textContent = truncate(data.education, 80) || '—';
                if (data.candidateName) document.getElementById('candidateName').value = data.candidateName;
            }
        })
        .catch(err => {
            zone.style.pointerEvents = '';
            icon.style.animation = '';
            icon.textContent = 'error_outline';
            text.innerHTML = `<span class="text-error">Upload failed: ${err.message}</span>`;
        });
}

// ══════════════════════════════════════════════════ SINGLE JOB MATCH ══════════
async function checkMatch() {
    const body = buildRequestBody();
    if (!body) return;

    showLoading(true);
    try {
        const data = await postJSON('/match/manual', body);
        renderResult(data);
    } catch (e) {
        showError('Analysis engine error: ' + e.message);
    } finally {
        showLoading(false);
    }
}

// ══════════════════════════════════════════════════ RANK ALL JOBS ════════════
async function rankAll() {
    const body = buildRequestBody(true);  // skip jobRole validation
    if (!body) return;

    showLoading(true);
    try {
        const data = await postJSON('/match/rank-all', body);
        lastRankData = data;
        renderRankings(data);
        switchTab('rankings');
        const badge = document.getElementById('rankBadge');
        badge.textContent = data.length;
        badge.style.display = 'flex';
    } catch (e) {
        showError('Ranking engine error: ' + e.message);
    } finally {
        showLoading(false);
    }
}

function buildRequestBody(skipRole = false) {
    const skills = document.getElementById('resumeSkills').value.trim();
    const exp = document.getElementById('experience').value;
    const role = document.getElementById('jobRole').value;
    const name = document.getElementById('candidateName').value.trim() || 'Candidate';

    hideError();
    if (!skills) { showError('Please provide resume skills for analysis'); return null; }
    if (!exp || Number(exp) < 0) { showError('Minimum experience required is 0'); return null; }
    if (!skipRole && !role) { showError('Select a target job role'); return null; }

    return { resumeSkills: skills, experience: Number(exp), jobRole: role, candidateName: name };
}

// ═════════════════════════════════════════════════ RENDER RESULT CARD ══════════
function renderResult(data) {
    const tabBtn = document.getElementById('tab-results');
    if (tabBtn) tabBtn.classList.remove('hidden');

    switchTab('results');

    document.getElementById('resultJobTitle').textContent = data.jobTitle;
    const badge = document.getElementById('statusBadge');
    badge.textContent = data.status;
    badge.className = 'badge ' + (data.status === 'ACCEPTED' ? 'status-accepted' : 'status-rejected');

    // Score ring animation
    animateRing(data.matchPercentage);

    // Rejection reason
    const reject = document.getElementById('rejectReason');
    if (data.status === 'REJECTED') {
        reject.classList.remove('hidden');
        if (data.matchPercentage >= (data.threshold || 60) && !data.experienceMatch) {
            reject.innerHTML = '<span class="material-icons-round">warning</span> Insufficient practical experience for this specific role.';
        } else {
            reject.innerHTML = `<span class="material-icons-round">info</span> Match score (${data.matchPercentage}%) is currently below the ${data.threshold || 60}% acceptance threshold.`;
        }
    } else {
        reject.classList.add('hidden');
    }

    // Skill chips
    const mustMissing = new Set((data.mustHaveMissing || []).map(s => s.toLowerCase()));
    
    document.getElementById('matchedSkills').innerHTML = 
        [...(data.matchedSkills || [])].length > 0 
        ? [...data.matchedSkills].map(s => `<span class="chip matched">${s}</span>`).join('')
        : '<p class="text-muted" style="font-size:0.85rem">No matched skills</p>';

    document.getElementById('missingSkills').innerHTML = 
        [...(data.missingSkills || [])].length > 0
        ? [...data.missingSkills].map(s => `<span class="chip missing">${s}${mustMissing.has(s.toLowerCase()) ? ' ★' : ''}</span>`).join('')
        : '<p class="text-muted" style="font-size:0.85rem">No missing skills</p>';

    // Skill gap roadmap
    const missing = [...(data.missingSkills || [])];
    if (missing.length > 0) {
        document.getElementById('roadmapSection').classList.remove('hidden');
        document.getElementById('roadmapItems').innerHTML = missing.slice(0, 5).map(skill => {
            const url = `https://www.google.com/search?q=learn+${encodeURIComponent(skill)}+tutorial`;
            return `<div class="roadmap-card-item">
                <strong>${skill}</strong>
                <a href="${url}" target="_blank" class="roadmap-link">
                    Explore <span class="material-icons-round" style="font-size:14px">launch</span>
                </a>
            </div>`;
        }).join('');
    } else {
        document.getElementById('roadmapSection').classList.add('hidden');
    }

    if (data.status === 'ACCEPTED') showCelebration();
}

// ═══════════════════════════════════════════════════ RENDER RANKINGS ══════════
function renderRankings(jobs) {
    const subtitle = document.getElementById('rankingsSubtitle');
    subtitle.textContent = `Analyzed ${jobs.length} roles against your profile.`;

    const list = document.getElementById('rankingsList');
    list.innerHTML = '';

    jobs.forEach((job, i) => {
        const pct = job.matchPercentage;
        const colorClass = pct >= 70 ? 'success' : pct >= 45 ? 'warning' : 'error';
        const statusClass = job.status === 'ACCEPTED' ? 'status-accepted' : 'status-rejected';

        const card = document.createElement('div');
        card.className = 'ranking-card';
        card.style.opacity = '0';
        card.style.transform = 'translateY(10px)';

        card.innerHTML = `
            <div class="ranking-header">
                <div class="ranking-info">
                    <div class="ranking-number">${i + 1}</div>
                    <div class="ranking-details">
                        <h3>${job.jobTitle}</h3>
                        <span class="badge ${statusClass}">${job.status}</span>
                    </div>
                </div>
                <div class="ranking-score">
                    <span style="color: var(--${colorClass})">${pct}%</span>
                </div>
            </div>
            <div class="progress-track">
                <div class="progress-fill" style="width: 0%; background: var(--${colorClass})"></div>
            </div>
        `;
        list.appendChild(card);

        // Staggered fade-in
        setTimeout(() => {
            card.style.opacity = '1';
            card.style.transform = 'translateY(0)';
            card.querySelector('.progress-fill').style.width = pct + '%';
        }, i * 100);
    });
}

// ═══════════════════════════════════════════ ANIMATED RING ════════════════════
function animateRing(pct) {
    const circumference = 100; // Because stroke-dasharray is 100
    const ring = document.getElementById('ringFill');
    const scoreEl = document.getElementById('scoreNum');

    const color = pct >= 70 ? 'var(--success)' : pct >= 45 ? 'var(--warning)' : 'var(--error)';
    ring.style.stroke = color;
    scoreEl.style.color = color;

    // Reset
    ring.style.strokeDasharray = `0, 100`;
    
    setTimeout(() => {
        ring.style.strokeDasharray = `${pct}, 100`;
    }, 50);

    // Count-up
    let count = 0;
    const duration = 1500;
    const startTime = performance.now();

    function update(time) {
        const elapsed = time - startTime;
        const progress = Math.min(elapsed / duration, 1);
        const currentScore = Math.round(progress * pct);
        scoreEl.textContent = currentScore + '%';
        if (progress < 1) requestAnimationFrame(update);
    }
    requestAnimationFrame(update);
}

// ══════════════════════════════════════════════ RECRUITER DATA ═══════════════
async function loadRecruiterData() {
    await loadJobsTable();
    await loadHistory();
}

async function loadJobsTable() {
    try {
        const jobs = await fetchJSON('/jobs');
        const wrap = document.getElementById('jobsTable');
        if (!jobs.length) { wrap.innerHTML = '<p class="empty-state">No pipeline data found.</p>'; return; }

        let html = `<table>
            <thead><tr>
                <th>Title</th><th>Min Exp</th><th>Threshold</th><th style="text-align:right">Actions</th>
            </tr></thead><tbody>`;
        jobs.forEach(j => {
            html += `<tr>
                <td><strong>${j.title}</strong></td>
                <td>${j.minExperience} yrs</td>
                <td>${j.acceptThreshold}%</td>
                <td style="text-align:right">
                    <button class="icon-btn outline" style="display:inline-flex; width:32px; height:32px;" onclick='openJobModal(${JSON.stringify(j)})' title="Edit">
                        <span class="material-icons-round" style="font-size:16px;">edit</span>
                    </button>
                    <button class="icon-btn outline text-error" style="display:inline-flex; width:32px; height:32px;" onclick="deleteJob(${j.id})" title="Delete">
                        <span class="material-icons-round" style="font-size:16px;">delete</span>
                    </button>
                </td>
            </tr>`;
        });
        html += '</tbody></table>';
        wrap.innerHTML = html;
    } catch {
        document.getElementById('jobsTable').innerHTML = '<p class="empty-state text-error">Failed to load pipelines.</p>';
    }
}

async function loadHistory() {
    try {
        const logs = await fetchJSON('/history');
        const wrap = document.getElementById('historyTable');
        if (!logs.length) { wrap.innerHTML = '<p class="empty-state">History is empty.</p>'; return; }

        let html = `<table>
            <thead><tr>
                <th>Candidate</th><th>Role</th><th>Match</th><th>Status</th>
            </tr></thead><tbody>`;
        logs.slice(0, 15).forEach(l => {
            const statusCls = l.status === 'ACCEPTED' ? 'status-accepted' : 'status-rejected';
            html += `<tr>
                <td>${l.candidateName || 'Anonymous'}</td>
                <td>${l.jobTitle}</td>
                <td><strong>${l.matchPercentage}%</strong></td>
                <td><span class="badge ${statusCls}">${l.status}</span></td>
            </tr>`;
        });
        html += '</tbody></table>';
        wrap.innerHTML = html;
    } catch {
        document.getElementById('historyTable').innerHTML = '<p class="empty-state text-error">Data sync failed.</p>';
    }
}

async function clearHistory() {
    if (!confirm('Permanently clear all audit logs?')) return;
    await fetch('/history', { method: 'DELETE' });
    loadHistory();
}

// ══════════════════════════════════════════════════ JOB MODAL ════════════════
function openJobModal(job = null) {
    document.getElementById('modalJobId').value = job?.id || '';
    document.getElementById('modalTitle').textContent = job ? 'Modify Pipeline' : 'Configure New Pipeline';
    document.getElementById('modalJobTitle').value = job?.title || '';
    document.getElementById('modalMustHave').value = job?.mustHaveSkills || '';
    document.getElementById('modalNiceToHave').value = job?.niceToHaveSkills || '';
    document.getElementById('modalMinExp').value = job?.minExperience ?? 2;
    document.getElementById('modalThreshold').value = job?.acceptThreshold ?? 60;
    document.getElementById('jobModal').classList.remove('hidden');
}

function closeJobModal(e) {
    if (e && e.target !== document.getElementById('jobModal')) return;
    document.getElementById('jobModal').classList.add('hidden');
}

async function saveJob() {
    const id = document.getElementById('modalJobId').value;
    const body = {
        title: document.getElementById('modalJobTitle').value.trim(),
        mustHaveSkills: document.getElementById('modalMustHave').value.trim(),
        niceToHaveSkills: document.getElementById('modalNiceToHave').value.trim(),
        minExperience: Number(document.getElementById('modalMinExp').value) || 0,
        acceptThreshold: Number(document.getElementById('modalThreshold').value) || 60
    };
    if (!body.title) return alert('Job Title is required');

    const url = id ? `/jobs/${id}` : '/jobs';
    const method = id ? 'PUT' : 'POST';
    await fetch(url, { method, headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(body) });
    document.getElementById('jobModal').classList.add('hidden');
    loadRecruiterData();
    loadJobsDropdown();
}

async function deleteJob(id) {
    if (!confirm('Delete this job pipeline?')) return;
    await fetch(`/jobs/${id}`, { method: 'DELETE' });
    loadRecruiterData();
    loadJobsDropdown();
}

// ══════════════════════════════════════════════════ PDF EXPORT ═══════════════
function exportPDF() { window.print(); }

// ═══════════════════════════════════════════════════ CELEBRATION ═════════════
function showCelebration() {
    const overlay = document.getElementById('celebrationOverlay');
    overlay.classList.remove('hidden');
    spawnConfetti();
    setTimeout(() => {
        overlay.style.opacity = '0';
        setTimeout(() => {
            overlay.classList.add('hidden');
            overlay.style.opacity = '1';
        }, 500);
    }, 3500);
}

function spawnConfetti() {
    const colors = ['#6366f1', '#10b981', '#3b82f6', '#f59e0b', '#ef4444'];
    for (let i = 0; i < 60; i++) {
        const el = document.createElement('div');
        el.style.cssText = `
            position: fixed; left:${Math.random() * 100}vw; top:-20px;
            width:10px; height:10px; background:${colors[Math.floor(Math.random() * colors.length)]};
            z-index:3000; pointer-events:none;
            border-radius: ${Math.random() > 0.5 ? '50%' : '2px'};
            transform: rotate(${Math.random() * 360}deg);
            animation: confettiFall ${1.5 + Math.random() * 2}s cubic-bezier(0.25, 0.46, 0.45, 0.94) forwards;
        `;
        document.body.appendChild(el);
        setTimeout(() => el.remove(), 4000);
    }
}

// ══════════════════════════════════════════════════════ LOADING ════════════
function showLoading(show) {
    const el = document.getElementById('loadingOverlay');
    if (show) {
        el.classList.remove('hidden');
    } else {
        el.classList.add('hidden');
    }
}

// ═══════════════════════════════════════════════════════ HELPERS ═════════════
async function fetchJSON(url) {
    const r = await fetch(API + url);
    if (!r.ok) throw new Error('ERR_' + r.status);
    return r.json();
}

async function postJSON(url, body) {
    const r = await fetch(API + url, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(body)
    });
    if (!r.ok) throw new Error('ERR_' + r.status);
    return r.json();
}

function truncate(str, n) {
    if (!str) return '';
    return str.length > n ? str.slice(0, n) + '...' : str;
}

function showError(msg) {
    const el = document.getElementById('errorMsg');
    el.innerHTML = `<span class="material-icons-round">error</span> ${msg}`;
    el.classList.remove('hidden');
}

function hideError() {
    document.getElementById('errorMsg').classList.add('hidden');
}
