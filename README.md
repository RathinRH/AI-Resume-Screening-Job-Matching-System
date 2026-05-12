# 🚀 MatchPro | AI Resume Screening & Job Matching System

An intelligent, full-stack application that automates the recruitment process by parsing resumes, semantically analyzing skills, and calculating weighted match scores against active job pipelines. 

Designed for both **Candidates** (to evaluate their fit and get career roadmaps) and **Recruiters** (to manage pipelines and audit applicant history) in a single, seamless dashboard.

---

## ✨ Key Features

### 🧑‍💻 Candidate Experience
- **Smart Resume Parsing:** Upload a PDF, DOC, or DOCX file, and the system uses Apache Tika to instantly extract candidate info, contact details, education, experience, and key skills.
- **Semantic Skill Expansion:** The matching engine understands context. If you know "React", it implies "JavaScript". If you know "Spring Boot", it knows you have "Java" experience.
- **Global Rankings:** Instantly rank a resume against *all* active job pipelines in the database to find the absolute best-fit roles.
- **Career Roadmaps:** Receive actionable feedback on missing skills, complete with direct links to learning resources.

### 💼 Recruiter Dashboard
- **Pipeline Management:** Create, edit, and configure custom job profiles with distinct "Must-Have" (weighted 2x) and "Nice-to-Have" (weighted 1x) skill requirements.
- **Custom Thresholds:** Define minimum experience requirements and acceptance percentage thresholds for individual job roles.
- **Audit History:** Track all screening activity, match percentages, and automated "Accept/Reject" decisions.

### 🎨 Premium UI/UX
- **Glassmorphism Design:** A stunning, highly responsive dark/light mode interface built with CSS Grid, translucent panels, and micro-animations.
- **Interactive Analytics:** Animated SVG score rings, confetti celebrations for excellent matches, and dynamic skill-gap visualizations.

---

## 🛠️ Technology Stack

### Backend Engine
- **Java 17** & **Spring Boot 3.3.4**
- **Spring Data JPA** (Hibernate)
- **Apache Tika 2.9.2** (For robust document parsing)
- **H2 In-Memory Database** (Zero-config setup for development) / Oracle DB (Production-ready)

### Frontend Layer
- **Vanilla HTML5, CSS3, ES6 JavaScript** (No heavy frameworks required)
- **Custom CSS Variables & Grid System** for native responsiveness
- **Google Fonts** (Outfit & Inter) & **Material Icons Round**

---

## ⚙️ How the Matching Engine Works

1. **Normalization:** Skills are converted to lowercase and common aliases are resolved (e.g., `k8s` → `kubernetes`, `reactjs` → `react`).
2. **Expansion:** The semantic graph expands skills. E.g., `Machine Learning` implies `Python`.
3. **Weighting:** 
   - Core / Must-Have skills = **2 points**
   - Secondary / Nice-to-Have skills = **1 point**
4. **Evaluation:** The system calculates `(Earned Points / Total Points) * 100` and verifies the hard minimum experience requirement.
5. **Decision:** The algorithm outputs a final percentage, an `ACCEPTED` or `REJECTED` status, and detailed gap analysis.

---

## 🚀 Getting Started

### 1. Prerequisites
- **Java 17** or higher installed.
- **Maven** (optional, as the Maven Wrapper `./mvnw` is included).

### 2. Database Configuration
By default, the app spins up an **H2 in-memory database**, automatically seeding itself with 50+ diverse job profiles across tech, marketing, HR, and design on startup.

*(Optional)* If you wish to use **Oracle Database**, navigate to `src/main/resources/application.properties`, uncomment the Oracle configuration block, and provide your credentials.

### 3. Run the Application
Navigate to the project root and execute the Spring Boot application using the provided Maven wrapper:

**Windows (PowerShell/CMD):**
```powershell
.\mvnw.cmd spring-boot:run
```

**macOS/Linux:**
```bash
./mvnw spring-boot:run
```

### 4. Access the Platform
Once the server starts, open your web browser and navigate to:
👉 **[http://localhost:8080](http://localhost:8080)**

---

## 👨‍💻 Author
**Rathindra**
