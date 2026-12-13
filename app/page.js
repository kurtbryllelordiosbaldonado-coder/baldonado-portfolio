"use client";

import { useEffect, useState } from "react";
import ThemeToggle from "./components/theme-toggle";

// MY PROJECTS
// - images: screenshots in /public/projects/... (leave [] if you have none yet)
// - files:  source files in /public/projects/... shown as tabs in the popup
const projects = [
  {
    number: "01",
    name: "Student Grade Calculator",
    language: "C++",
    images: ["/projects/student-calculator/screenshot-1.jpg"],
    description:
      "A student grade calculator application developed using C++.",
    files: [
      {
        name: "student-grade-calculator.cpp",
        language: "C++",
        path: "/projects/student-calculator/student-grade-calculator.cpp",
      },
    ],
    github: "https://github.com/kurtbryllelordiosbaldonado-coder/baldonado-portfolio/tree/main/public/projects/student-calculator",
  },
  {
    number: "02",
    name: "The Coffee Cove",
    language: "Java",
    images: ["/projects/coffee-cove-game/screenshot-1.jpg"],
    description:
      "A coffee shop game developed using Java Swing. Players serve customers, manage orders, and earn points.",
    files: [
      "Main.java",
      "GamePanel.java",
      "Player.java",
      "Customer.java",
      "Order.java",
      "Drink.java",
      "Station.java",
      "TrashCan.java",
    ].map((file) => ({
      name: file,
      language: "Java",
      path: `/projects/coffee-cove-game/${file}`,
    })),
    github: "https://github.com/kurtbryllelordiosbaldonado-coder/baldonado-portfolio/tree/main/public/projects/coffee-cove-game",
  },
  {
    number: "03",
    name: "The Coffee Cove Website",
    language: "HTML / CSS / JavaScript",
    images: [
      "/projects/coffee-cove-website/screenshot-1.jpg",
      "/projects/coffee-cove-website/screenshot-2.jpg",
    ],
    description:
      "A menu website for The Coffee Cove café, built with HTML, CSS, and JavaScript. Visitors can browse drinks, specials, food, and a gallery using filter tabs.",
    files: [
      {
        name: "TheCoffeeCove.html",
        language: "HTML",
        path: "/projects/coffee-cove-website/TheCoffeeCove.html",
      },
      {
        name: "TheCoffeeCove.css",
        language: "CSS",
        path: "/projects/coffee-cove-website/TheCoffeeCove.css",
      },
      {
        name: "TheCoffeeCove.js",
        language: "JavaScript",
        path: "/projects/coffee-cove-website/TheCoffeeCove.js",
      },
    ],
    github: "https://github.com/kurtbryllelordiosbaldonado-coder/baldonado-portfolio/tree/main/public/projects/coffee-cove-website",
  },
];

// MY SKILLS
const skills = ["HTML", "CSS", "JavaScript", "Java", "C++"];

export default function Home() {
  const [selectedProject, setSelectedProject] = useState(null);
  const [activeImage, setActiveImage] = useState(0);
  const [activeFile, setActiveFile] = useState(0);
  const [codeCache, setCodeCache] = useState({});

  function openProject(project) {
    setSelectedProject(project);
    setActiveImage(0);
    setActiveFile(0);
  }

  function closeProject() {
    setSelectedProject(null);
  }

  const currentFile = selectedProject?.files[activeFile];

  // Load the selected file's source code
  useEffect(() => {
    if (!currentFile || codeCache[currentFile.path] !== undefined) return;

    fetch(currentFile.path)
      .then((response) => {
        if (!response.ok) throw new Error();
        return response.text();
      })
      .then((text) =>
        setCodeCache((cache) => ({ ...cache, [currentFile.path]: text }))
      )
      .catch(() =>
        setCodeCache((cache) => ({
          ...cache,
          [currentFile.path]: "// Could not load this file.",
        }))
      );
  }, [currentFile, codeCache]);

  // Close with Escape and stop the page behind from scrolling
  useEffect(() => {
    if (!selectedProject) return;

    function handleKey(event) {
      if (event.key === "Escape") closeProject();
    }

    document.addEventListener("keydown", handleKey);
    document.body.style.overflow = "hidden";

    return () => {
      document.removeEventListener("keydown", handleKey);
      document.body.style.overflow = "";
    };
  }, [selectedProject]);

  const currentCode = currentFile ? codeCache[currentFile.path] : undefined;

  return (
    <main>
      {/* NAVIGATION */}
      <nav className="navbar">
        <a href="#home" className="logo">
          KURT BRYLLE<span> BALDONADO</span>
        </a>

        <div className="nav-links">
          <a href="#home">Home</a>
          <a href="#about">About</a>
          <a href="#skills">Skills</a>
          <a href="#projects">Projects</a>
          <a href="#certifications">Certificates</a>
          <a href="#contact">Contact</a>
          <ThemeToggle />
        </div>
      </nav>

      {/* HOME */}
      <section className="hero" id="home">
        <div className="hero-content">
          <p className="section-label">
            WELCOME TO MY PORTFOLIO
          </p>

          <h1>
            Hi, I'm <span>Baldonado, Kurt Brylle Lordios M.</span>
          </h1>

          <h2>Information Technology Student</h2>

          <p className="hero-description">
            I am an IT student passionate about programming,
            technology, and creating entertaining application.
            I enjoy learning new skills and developing creative
            solutions for different problems.
          </p>

          <div className="hero-buttons">
            <a href="#projects" className="primary-btn">
              View all of my Projects
            </a>

            <a href="#contact" className="secondary-btn">
              Contact Me
            </a>
          </div>
        </div>

        <div className="hero-image">
          <img
            src="/profile.jpg"
            alt="My Profile Picture"
            className="profile-photo"
          />
        </div>
      </section>

      {/* ABOUT ME */}
      <section className="content-section" id="about">
        <p className="section-label">GET TO KNOW ME</p>
        <h2>About Me</h2>

        <div className="about-card">
          <p>
            Hello! I am an Information Technology student
            who enjoys learning programming, exploring new
            technologies, and developing creative solutions.
          </p>

          <p>
            I am currently developing my skills in web
            development and software programming. I enjoy
            working on projects that help me improve my
            knowledge and experience.
          </p>

          <p>
            My goal is to become a skilled IT professional
            and continue learning about the world of technology.
          </p>
        </div>
      </section>

      {/* SKILLS */}
      <section className="content-section" id="skills">
        <p className="section-label">WHAT I WORK WITH</p>
        <h2>My Technical Skills</h2>

        <div className="skills-container">
          {skills.map((skill) => (
            <div className="skill-card" key={skill}>
              <h3>{skill}</h3>
              <p>Programming Technology</p>
            </div>
          ))}
        </div>
      </section>

      {/* PROJECTS */}
      <section className="content-section" id="projects">
        <p className="section-label">MY RECENT WORK</p>
        <h2>My Projects</h2>

        <p className="section-description">
          Here are some of the projects I have created
          while learning programming.
          Click a project to explore its details.
        </p>

        <div className="projects-container">
          {projects.map((project) => (
            <button
              className="project-card"
              key={project.number}
              onClick={() => openProject(project)}
            >
              {project.images.length > 0 && (
                <img
                  src={project.images[0]}
                  alt=""
                  className="project-card-thumb"
                />
              )}

              <span className="project-number">
                PROJECT {project.number}
              </span>

              <h3>{project.name}</h3>

              <p>{project.description}</p>

              <span className="project-tech">
                {project.language}
              </span>

              <span className="click-project">
                View Project →
              </span>
            </button>
          ))}
        </div>
      </section>

      {/* PROJECT DETAILS POPUP */}
      {selectedProject && (
        <div className="project-overlay" onClick={closeProject}>
          <div
            className="project-modal"
            role="dialog"
            aria-modal="true"
            aria-label={selectedProject.name}
            onClick={(event) => event.stopPropagation()}
          >
            <button
              className="close-modal"
              onClick={closeProject}
              aria-label="Close project"
            >
              ×
            </button>

            <p className="section-label">
              PROJECT DETAILS
            </p>

            <h2>{selectedProject.name}</h2>

            <p className="modal-description">
              {selectedProject.description}
            </p>

            {/* SCREENSHOTS */}
            <h3>
              {selectedProject.images.length > 1
                ? "Project Screenshots"
                : "Project Screenshot"}
            </h3>

            {selectedProject.images.length > 0 ? (
              <>
                <a
                  href={selectedProject.images[activeImage]}
                  target="_blank"
                  rel="noopener noreferrer"
                  title="Open full size"
                >
                  <img
                    src={selectedProject.images[activeImage]}
                    alt={`${selectedProject.name} screenshot ${activeImage + 1}`}
                    className="project-screenshot"
                  />
                </a>

                {selectedProject.images.length > 1 && (
                  <div className="screenshot-thumbs">
                    {selectedProject.images.map((image, index) => (
                      <button
                        key={image}
                        className={
                          index === activeImage
                            ? "screenshot-thumb active"
                            : "screenshot-thumb"
                        }
                        onClick={() => setActiveImage(index)}
                        aria-label={`Show screenshot ${index + 1}`}
                      >
                        <img src={image} alt="" />
                      </button>
                    ))}
                  </div>
                )}
              </>
            ) : (
              <div className="screenshot-placeholder">
                Screenshot coming soon
              </div>
            )}

            {/* SOURCE CODE */}
            <div className="code-heading">
              <h3>Source Code</h3>
              <span>{currentFile?.language}</span>
            </div>

            {selectedProject.files.length > 1 && (
              <div className="code-tabs">
                {selectedProject.files.map((file, index) => (
                  <button
                    key={file.path}
                    className={
                      index === activeFile ? "code-tab active" : "code-tab"
                    }
                    onClick={() => setActiveFile(index)}
                  >
                    {file.name}
                  </button>
                ))}
              </div>
            )}

            {selectedProject.files.length === 1 && (
              <p className="code-file-name">{currentFile.name}</p>
            )}

            <pre className="code-preview">
              <code>
                {currentCode === undefined ? "Loading..." : currentCode}
              </code>
            </pre>

            <a
              href={selectedProject.github}
              target="_blank"
              rel="noopener noreferrer"
              className="github-btn"
            >
              View Full Source Code on GitHub →
            </a>
          </div>
        </div>
      )}

      {/* CERTIFICATIONS */}
      <section
        className="content-section"
        id="certifications"
      >
        <p className="section-label">MY ACHIEVEMENTS</p>
        <h2>Certifications</h2>

        <div className="certificate-card">
          <div className="certificate-info">
            <span className="project-number">
              CERTIFICATE 01
            </span>

            <h3>JavaScript Essentials 1</h3>

            <p>
              Statement of Achievement from Cisco Networking
              Academy in collaboration with the OpenEDG
              JavaScript Institute. Covers core JavaScript
              syntax, data types, flow control, error handling,
              and writing simple programs.
            </p>

            <p className="certificate-date">
              Issued on May 20, 2026
            </p>

            <a
              href="/certificates/cisco-certificate.png"
              target="_blank"
              rel="noopener noreferrer"
              className="github-btn"
            >
              View My Certificate →
            </a>
          </div>

          <div className="certificate-image-container">
            <img
              src="/certificates/cisco-certificate.png"
              alt="Cisco JavaScript Essentials 1 Statement of Achievement"
              className="certificate-image"
            />
          </div>
        </div>
      </section>

      {/* CONTACT */}
      <section className="content-section" id="contact">
        <p className="section-label">LET'S CONNECT</p>
        <h2>Contact Me</h2>

        <div className="contact-card">
          <h3>Thank you for visiting my portfolio!</h3>

          <p>
            Feel free to explore my projects and
            check out my programming work.
          </p>

          <div className="contact-details">
            <p>
              <strong>Email:</strong>{" "}
              <a href="mailto:kurtbryllelordios.baldonado@hcdc.edu.ph">
                kurtbryllelordios.baldonado@hcdc.edu.ph
              </a>
            </p>
          </div>

          <a
            href="https://github.com/kurtbryllelordiosbaldonado-coder"
            target="_blank"
            rel="noopener noreferrer"
            className="primary-btn"
          >
            Visit My GitHub
          </a>
        </div>
      </section>

      {/* FOOTER */}
      <footer className="footer">
        <p>
          © {new Date().getFullYear()} Kurt Brylle Baldonado.
          All Rights Reserved.
        </p>
        <p>Built with HTML, CSS, JavaScript and Next.js.</p>
      </footer>
    </main>
  );
}
