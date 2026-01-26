function checkMatch() {
  const resumeSkills = document.getElementById("resumeSkills").value.trim();
  const experience = document.getElementById("experience").value;
  const jobRole = document.getElementById("jobRole").value;

  const errorMsg = document.getElementById("errorMsg");
  errorMsg.classList.add("hidden");
  errorMsg.textContent = "";

  // ✅ Validation
  if (!resumeSkills) {
    return showError("Please enter resume skills");
  }

  if (!experience || Number(experience) <= 0) {
    return showError("Please enter valid experience");
  }

  if (!jobRole) {
    return showError("Please select a job role");
  }

  // ✅ NEW request body (matches backend)
  const requestBody = {
    resumeSkills: resumeSkills,
    experience: Number(experience),
    jobRole: jobRole
  };

  fetch("http://localhost:8080/match/manual", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(requestBody)
  })
    .then(res => res.json())
    .then(data => {
      document.getElementById("resultSection").classList.remove("hidden");

      const statusBadge = document.getElementById("statusBadge");
      const matchScore = document.getElementById("matchScore");
      const matchedSkillsDiv = document.getElementById("matchedSkills");
      const missingSkillsDiv = document.getElementById("missingSkills");
      const jobTitle = document.getElementById("jobTitle");

      // Status
      statusBadge.textContent = data.status;
      statusBadge.className =
        "px-3 py-1 rounded-full text-xs font-bold " +
        (data.status === "ACCEPTED" ? "accepted" : "rejected");

      // Match %
      if (data.matchPercentage !== undefined) {
        matchScore.textContent = Math.round(data.matchPercentage) + "%";
      } else {
        // fallback calculation
        const total =
          data.matchedSkills.length + data.missingSkills.length;
        const score = Math.round(
          (data.matchedSkills.length / total) * 100
        );
        matchScore.textContent = score + "%";
      }

      jobTitle.textContent = "Match for " + data.jobTitle;

      matchedSkillsDiv.innerHTML = data.matchedSkills
        .map(skill => `<span class="skill-chip">${skill}</span>`)
        .join("");

      missingSkillsDiv.innerHTML = data.missingSkills
        .map(skill => `<span class="skill-chip">${skill}</span>`)
        .join("");
    })
    .catch(() => {
      showError("Unable to connect to server");
    });
}

// 🔴 Error helper
function showError(message) {
  const errorMsg = document.getElementById("errorMsg");
  errorMsg.textContent = message;
  errorMsg.classList.remove("hidden");
}
