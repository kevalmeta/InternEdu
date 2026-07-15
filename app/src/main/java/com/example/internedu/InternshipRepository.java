package com.example.internedu;

import java.util.ArrayList;
import java.util.List;

public class InternshipRepository {

    private static List<Internship> internships;

    public static List<Internship> getAll() {
        if (internships == null) {
            internships = new ArrayList<>();

            internships.add(new Internship(
                    0, "MERN Stack Development Internship", "Full Stack Development", "INTERMEDIATE",
                    "₹299", "26 days ago", "15 days", "Immediately",
                    "Designed for students, beginners, and aspiring web developers, this 15-Day MERN Stack Development internship provides practical exposure to modern full stack web development technologies. Participants will gain foundational knowledge of MongoDB, Express.js, React.js, and Node.js while working on structured assignments and mini-projects.",
                    new String[]{"HTML", "CSS", "JavaScript", "React Basics", "Node.js Basics", "Express.js Basics"},
                    new String[]{"VS Code", "MongoDB", "Node.js", "Express.js", "React.js", "Git", "GitHub"},
                    new String[]{"Introduction to MERN Stack Development", "Hands-On Coding Assignments", "Practical Web Development Experience", "Beginner-Friendly Learning Path", "Portfolio Starter Project", "Mentor Guidance"},
                    new String[]{"Understand MERN Stack Fundamentals", "Build Responsive User Interfaces using React", "Create Basic Backend APIs using Node.js and Express", "Connect Applications with MongoDB", "Perform CRUD Operations", "Complete a Mini MERN Project"},
                    new String[]{"Students", "Freshers", "Beginners", "Aspiring Full Stack Developers"},
                    new String[]{"Internship Offer Letter", "Internship Completion Certificate", "Mini Project Experience"}
            ));

            internships.add(new Internship(
                    1, "Cyber Security Internship", "Cyber Security", "INTERMEDIATE",
                    "₹399", "18 days ago", "15 days", "Immediately",
                    "This internship introduces students to core cyber security concepts including network security, ethical hacking basics, and common vulnerability assessment techniques through hands-on exercises.",
                    new String[]{"Networking Basics", "Linux Fundamentals", "Web Security Basics"},
                    new String[]{"Kali Linux", "Wireshark", "Burp Suite", "Nmap"},
                    new String[]{"Hands-On Security Labs", "Real-World Vulnerability Scenarios", "Beginner-Friendly Learning Path", "Mentor Guidance"},
                    new String[]{"Understand Core Security Concepts", "Perform Basic Vulnerability Scans", "Learn Safe Ethical Hacking Practices"},
                    new String[]{"Students", "Freshers", "Beginners"},
                    new String[]{"Internship Offer Letter", "Internship Completion Certificate"}
            ));

            internships.add(new Internship(
                    2, "Node.js Development Internship", "Backend Development", "INTERMEDIATE",
                    "₹399", "20 days ago", "15 days", "Immediately",
                    "A focused internship on building backend services and REST APIs using Node.js and Express, covering routing, middleware, and database integration basics.",
                    new String[]{"JavaScript Basics", "HTTP Fundamentals"},
                    new String[]{"VS Code", "Node.js", "Express.js", "Postman", "Git"},
                    new String[]{"Practical Backend Development Experience", "Hands-On Coding Assignments", "Mentor Guidance"},
                    new String[]{"Build REST APIs with Express", "Understand Middleware and Routing", "Connect APIs to a Database"},
                    new String[]{"Students", "Freshers", "Aspiring Backend Developers"},
                    new String[]{"Internship Offer Letter", "Internship Completion Certificate"}
            ));

            internships.add(new Internship(
                    3, "Business Analytics Internship", "Analytics", "ADVANCED",
                    "₹399", "22 days ago", "15 days", "Immediately",
                    "This internship covers the fundamentals of business analytics, including data interpretation, dashboarding, and using analytics to support business decision-making.",
                    new String[]{"Excel Basics", "Analytical Thinking"},
                    new String[]{"Excel", "Power BI", "Google Sheets"},
                    new String[]{"Practical Analytics Assignments", "Real-World Case Studies", "Mentor Guidance"},
                    new String[]{"Interpret Business Data", "Build Basic Dashboards", "Support Data-Driven Decisions"},
                    new String[]{"Students", "Freshers", "Beginners"},
                    new String[]{"Internship Offer Letter", "Internship Completion Certificate"}
            ));

            internships.add(new Internship(
                    4, "Search Engine Optimization Internship", "Digital Marketing", "INTERMEDIATE",
                    "₹2499", "15 days ago", "15 days", "Immediately",
                    "Learn practical SEO techniques including keyword research, on-page optimization, and basic analytics reporting to improve website visibility.",
                    new String[]{"Basic Web Concepts"},
                    new String[]{"Google Search Console", "Google Analytics", "SEMrush"},
                    new String[]{"Practical SEO Assignments", "Real Website Optimization Practice", "Mentor Guidance"},
                    new String[]{"Perform Keyword Research", "Optimize On-Page SEO Elements", "Read Basic SEO Analytics Reports"},
                    new String[]{"Students", "Freshers", "Aspiring Digital Marketers"},
                    new String[]{"Internship Offer Letter", "Internship Completion Certificate"}
            ));
        }
        return internships;
    }

    public static Internship getById(int id) {
        for (Internship i : getAll()) {
            if (i.id == id) return i;
        }
        return null;
    }
}