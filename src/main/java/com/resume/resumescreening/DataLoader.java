package com.resume.resumescreening;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.resume.resumescreening.entity.Job;
import com.resume.resumescreening.repository.JobRepository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadDemoData(JobRepository jobRepository) {
        return args -> {
            int added = 0;

            // ── 🖥️ SOFTWARE ENGINEERING ──────────────────────────────────────────────
            added += save(jobRepository, "Java Developer",
                "java, spring boot, hibernate, sql",
                "rest api, maven, junit, git, microservices", 2, 65,
                "Build robust backend applications using Java and Spring ecosystem.");

            added += save(jobRepository, "Python Developer",
                "python, django, rest api, sql",
                "postgresql, docker, git, redis, flask", 2, 60,
                "Develop Python web apps and backend APIs.");

            added += save(jobRepository, "JavaScript Developer",
                "javascript, node.js, express, html, css",
                "typescript, react, mongodb, git, jest", 2, 60,
                "Build web applications using the JavaScript ecosystem.");

            added += save(jobRepository, "backend Engineer",
                "java, spring boot, rest api, microservices",
                "docker, kubernetes, redis, oracle, git", 3, 65,
                "Design and develop scalable backend services and APIs.");

            added += save(jobRepository, "Full Stack Developer",
                "java, spring boot, react, sql",
                "javascript, html, css, git, docker", 2, 60,
                "End-to-end development — backend APIs and React UIs.");

            added += save(jobRepository, "Frontend Developer",
                "react, javascript, html, css",
                "typescript, tailwind, git, figma, next.js", 2, 60,
                "Build modern, responsive user interfaces with React.");

            added += save(jobRepository, "React Developer",
                "react, javascript, html, css, git",
                "typescript, tailwind, redux, next.js, jest", 2, 60,
                "Build dynamic, component-driven UIs using React.");

            added += save(jobRepository, "Node.js Developer",
                "node.js, express, javascript, rest api",
                "mongodb, postgresql, docker, git, typescript", 2, 60,
                "Develop server-side applications using Node.js and Express.");

            added += save(jobRepository, "MEAN Stack Developer",
                "mongodb, express, angular, node.js",
                "typescript, git, docker, rest api", 2, 60,
                "Full-stack development using MongoDB, Express, Angular, Node.");

            added += save(jobRepository, "MERN Stack Developer",
                "mongodb, express, react, node.js",
                "javascript, git, docker, rest api, tailwind", 2, 60,
                "Full-stack development using MongoDB, Express, React, Node.");

            added += save(jobRepository, "PHP Developer",
                "php, mysql, html, css, javascript",
                "laravel, git, rest api, docker", 2, 55,
                "Develop web applications and APIs using PHP and Laravel.");

            added += save(jobRepository, ".NET Developer",
                "c#, .net, sql server, rest api",
                "azure, docker, git, entity framework", 2, 60,
                "Build enterprise-grade apps using C# and .NET.");

            added += save(jobRepository, "Go Developer",
                "go, rest api, docker, git",
                "kubernetes, postgresql, microservices, grpc", 3, 65,
                "Build high-performance backend services in Go.");

            added += save(jobRepository, "Kotlin Developer",
                "kotlin, android, rest api, sql",
                "java, git, firebase, jetpack compose", 2, 60,
                "Develop Android apps and backend services using Kotlin.");

            added += save(jobRepository, "Software Engineer",
                "java, python, sql, git, rest api",
                "docker, agile, testing, linux", 2, 60,
                "General software engineering — design, develop, and maintain systems.");

            // ── 📱 MOBILE DEVELOPMENT ─────────────────────────────────────────────────
            added += save(jobRepository, "Android Developer",
                "android, java, kotlin, rest api",
                "firebase, git, sqlite, jetpack compose", 2, 60,
                "Build native Android apps using Java and Kotlin.");

            added += save(jobRepository, "iOS Developer",
                "ios, swift, rest api, xcode",
                "firebase, git, objective-c, swiftui", 2, 60,
                "Build native iOS apps using Swift.");

            added += save(jobRepository, "Flutter Developer",
                "flutter, dart, firebase, mobile",
                "android, ios, rest api, git", 2, 60,
                "Develop cross-platform mobile apps using Flutter and Firebase.");

            added += save(jobRepository, "React Native Developer",
                "react native, javascript, rest api, mobile",
                "firebase, git, typescript, expo", 2, 60,
                "Build cross-platform apps using React Native.");

            // ── ☁️ CLOUD & DEVOPS ─────────────────────────────────────────────────────
            added += save(jobRepository, "DevOps Engineer",
                "aws, docker, kubernetes, jenkins",
                "git, terraform, ansible, linux, ci/cd", 3, 65,
                "Automate infrastructure, CI/CD pipelines, and cloud deployments.");

            added += save(jobRepository, "Cloud Engineer",
                "aws, azure, cloud, terraform",
                "docker, kubernetes, linux, git, networking", 3, 65,
                "Design and manage scalable cloud infrastructure.");

            added += save(jobRepository, "AWS Solutions Architect",
                "aws, cloud, terraform, networking",
                "docker, kubernetes, linux, security", 4, 70,
                "Architect and deploy AWS-based infrastructure solutions.");

            added += save(jobRepository, "SRE Engineer",
                "linux, kubernetes, docker, monitoring",
                "aws, git, python, ci/cd, bash", 3, 65,
                "Maintain system reliability, availability, and performance.");

            added += save(jobRepository, "Infrastructure Engineer",
                "linux, networking, ansible, terraform",
                "aws, docker, bash, git, monitoring", 3, 60,
                "Build and maintain on-prem and cloud infrastructure.");

            // ── 🛡️ CYBERSECURITY ───────────────────────────────────────────────────────
            added += save(jobRepository, "Cyber Security Analyst",
                "penetration testing, networking, firewall, ethical hacking",
                "soc, wireshark, kali linux, siem, incident response, security", 3, 65,
                "Protect digital infrastructure and respond to security threats.");

            added += save(jobRepository, "SOC Analyst",
                "soc, siem, incident response, security, networking",
                "firewall, wireshark, linux, ethical hacking", 2, 60,
                "Monitor and respond to security events in a SOC environment.");

            added += save(jobRepository, "Ethical Hacker",
                "penetration testing, ethical hacking, kali linux, networking",
                "metasploit, wireshark, python, security, soc", 3, 65,
                "Conduct authorized penetration tests and vulnerability assessments.");

            added += save(jobRepository, "Security Engineer",
                "security, networking, firewall, cryptography",
                "aws, siem, soc, docker, python, oauth", 4, 70,
                "Design and implement enterprise-grade security systems.");

            // ── 📊 DATA & ANALYTICS ───────────────────────────────────────────────────
            added += save(jobRepository, "Data Scientist",
                "python, machine learning, scikit-learn, sql",
                "pandas, numpy, tensorflow, tableau, matplotlib", 3, 65,
                "Build ML models and extract insights from large datasets.");

            added += save(jobRepository, "Data Analyst",
                "sql, excel, python, power bi",
                "tableau, data analysis, postgresql, git", 2, 60,
                "Analyze data trends and produce actionable business insights.");

            added += save(jobRepository, "Data Engineer",
                "python, sql, kafka, spark",
                "aws, airflow, docker, postgresql, hadoop, git", 3, 65,
                "Build and maintain large-scale data pipelines and warehouses.");

            added += save(jobRepository, "Business Intelligence Developer",
                "sql, power bi, tableau, data analysis",
                "excel, reporting, python, nosql", 2, 60,
                "Design and develop BI dashboards and reporting solutions.");

            added += save(jobRepository, "AI/ML Engineer",
                "python, machine learning, deep learning, tensorflow",
                "pytorch, scikit-learn, docker, git, nlp", 3, 70,
                "Research and deploy production-grade AI/ML models.");

            added += save(jobRepository, "NLP Engineer",
                "python, nlp, machine learning, tensorflow",
                "pytorch, deep learning, git, docker", 3, 65,
                "Build natural language processing models and applications.");

            added += save(jobRepository, "Computer Vision Engineer",
                "python, computer vision, deep learning, tensorflow",
                "pytorch, opencv, docker, git", 3, 65,
                "Build image/video recognition and computer vision systems.");

            // ── 🎨 DESIGN & UX ────────────────────────────────────────────────────────
            added += save(jobRepository, "UI/UX Designer",
                "figma, html, css, ui design",
                "javascript, adobe xd, sketch, prototyping, user research", 2, 60,
                "Design intuitive and visually stunning user interfaces.");

            added += save(jobRepository, "Graphic Designer",
                "adobe photoshop, illustrator, figma, ui design",
                "html, css, branding, printing, typography", 2, 55,
                "Create compelling visual content for digital and print media.");

            added += save(jobRepository, "Product Designer",
                "figma, ux design, user research, prototyping",
                "html, css, adobe xd, analytics", 3, 65,
                "Lead product design from research to final user experience.");

            // ── 📋 QUALITY ASSURANCE ──────────────────────────────────────────────────
            added += save(jobRepository, "QA Automation Engineer",
                "selenium, testing, automation, java",
                "junit, testng, maven, git, agile, jira", 2, 60,
                "Build automated test frameworks to ensure software quality.");

            added += save(jobRepository, "Manual QA Tester",
                "testing, agile, jira, test cases",
                "selenium, sql, api testing, postman", 1, 55,
                "Execute manual tests and track defects in an agile environment.");

            added += save(jobRepository, "Performance Test Engineer",
                "jmeter, testing, performance, java",
                "selenium, sql, git, agile, aws", 3, 60,
                "Test system scalability and performance under load.");

            // ── 🗄️ DATABASE ──────────────────────────────────────────────────────────
            added += save(jobRepository, "Database Administrator",
                "sql, oracle, mysql, postgresql",
                "nosql, linux, backup recovery, performance tuning, docker", 3, 65,
                "Manage, optimize, and secure enterprise databases.");

            added += save(jobRepository, "MongoDB Developer",
                "mongodb, nosql, javascript, node.js",
                "aggregation, indexing, docker, git", 2, 60,
                "Design and manage MongoDB databases for scalable apps.");

            // ── 📦 PRODUCT & PROJECT MANAGEMENT ──────────────────────────────────────
            added += save(jobRepository, "Product Manager",
                "agile, product roadmap, jira, user research",
                "sql, analytics, figma, scrum, confluence", 3, 65,
                "Define product vision and roadmap, bridging business and engineering.");

            added += save(jobRepository, "Project Manager",
                "agile, project planning, jira, scrum",
                "confluence, risk management, ms project, excel", 3, 60,
                "Plan, coordinate, and deliver software projects on time.");

            added += save(jobRepository, "Scrum Master",
                "agile, scrum, jira, sprint planning",
                "confluence, kanban, risk management, coaching", 2, 60,
                "Facilitate agile ceremonies and remove team impediments.");

            // ── 📣 MARKETING & CONTENT ────────────────────────────────────────────────
            added += save(jobRepository, "Digital Marketing Analyst",
                "seo, google analytics, social media, excel",
                "google ads, content marketing, power bi, email marketing", 2, 55,
                "Analyze digital campaigns and drive growth metrics.");

            added += save(jobRepository, "Content Writer",
                "content writing, seo, copywriting, research",
                "wordpress, social media, editing, proofreading", 1, 50,
                "Create engaging content for blogs, websites, and social media.");

            added += save(jobRepository, "SEO Specialist",
                "seo, google analytics, content writing, keyword research",
                "html, cms, link building, google ads", 2, 60,
                "Optimize web presence to improve search engine rankings.");

            // ── 💼 FINANCE & BUSINESS ─────────────────────────────────────────────────
            added += save(jobRepository, "Financial Analyst",
                "excel, financial modeling, sql, reporting",
                "power bi, python, tableau, accounting", 2, 60,
                "Analyze financial data and provide business performance insights.");

            added += save(jobRepository, "Business Analyst",
                "business analysis, sql, excel, requirements gathering",
                "jira, agile, tableau, power bi, stakeholder management", 2, 60,
                "Bridge business requirements and technical solutions.");

            // ── 👥 HR & OPERATIONS ────────────────────────────────────────────────────
            added += save(jobRepository, "HR Manager",
                "recruitment, hr policies, excel, compliance",
                "applicant tracking, payroll, performance management, jira", 3, 55,
                "Lead talent acquisition and HR operations.");

            added += save(jobRepository, "Technical Recruiter",
                "recruitment, sourcing, excel, interviewing",
                "linkedin, applicant tracking, jira, hr policies", 2, 55,
                "Source, screen, and place technical candidates.");

            // ── 🔧 EMBEDDED & HARDWARE ────────────────────────────────────────────────
            added += save(jobRepository, "Embedded Systems Engineer",
                "c, c++, embedded, microcontroller",
                "rtos, linux, iot, python, debugging, git", 3, 65,
                "Develop firmware and embedded software for hardware systems.");

            added += save(jobRepository, "IoT Developer",
                "iot, c, python, mqtt, embedded",
                "aws, raspberry pi, linux, rest api, docker", 2, 60,
                "Build connected device solutions and IoT cloud integrations.");

            // ── 🌐 NETWORKING ─────────────────────────────────────────────────────────
            added += save(jobRepository, "Network Engineer",
                "networking, cisco, routing, switching",
                "firewall, vpn, linux, aws, monitoring", 3, 65,
                "Design, configure, and maintain enterprise network infrastructure.");

            System.out.println("✅ DataLoader: " + added + " new job(s) added to the database.");
        };
    }

    /**
     * Save job only if a job with the same title doesn't already exist.
     * Returns 1 if saved, 0 if skipped.
     */
    private int save(JobRepository repo,
                     String title,
                     String mustHave,
                     String niceToHave,
                     int minExp,
                     int threshold,
                     String description) {
        if (repo.findByTitleIgnoreCase(title).isPresent()) {
            return 0; // already exists, skip
        }
        Job job = new Job();
        job.setTitle(title);
        job.setMustHaveSkills(mustHave);
        job.setNiceToHaveSkills(niceToHave);
        job.setMinExperience(minExp);
        job.setAcceptThreshold(threshold);
        job.setDescription(description);
        repo.save(job);
        return 1;
    }
}
