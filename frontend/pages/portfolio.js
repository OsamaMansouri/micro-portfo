import Head from "next/head";
import { useEffect, useRef, useState } from "react";
import styles from "../styles/portfolio.module.css";

const heroStats = [
  { label: "Years", value: "5+" },
  { label: "Projects", value: "50+" },
  { label: "Uptime", value: "99.9%" },
];

const expertiseItems = [
  {
    name: "Full-Stack Development",
    icon: "zap",
    description:
      "Crafting end-to-end solutions with Spring Boot, Laravel, Node.js, React, and Angular.",
    tech: ["Spring Boot", "Laravel", "Node.js", "React", "Angular"],
  },
  {
    name: "DevOps & Cloud",
    icon: "cloud",
    description:
      "Orchestrating infrastructure with Docker, Kubernetes, and cloud platforms.",
    tech: ["Docker", "Kubernetes", "AWS", "Azure", "GitHub Actions"],
  },
  {
    name: "Quality & Testing",
    icon: "search",
    description:
      "Ensuring excellence through comprehensive testing strategies.",
    tech: ["JUnit", "JaCoCo", "JMeter", "SonarQube"],
  },
  {
    name: "Data Architecture",
    icon: "database",
    description:
      "Designing robust data solutions optimized for performance and scale.",
    tech: ["PostgreSQL", "MySQL", "MongoDB", "Redis", "Supabase"],
  },
  {
    name: "CI/CD Excellence",
    icon: "rocket",
    description:
      "Streamlining delivery pipelines that deploy in under 5 minutes.",
    tech: ["GitHub Actions", "AWS CodeBuild", "Prometheus"],
  },
  {
    name: "Innovation Stack",
    icon: "code",
    description:
      "Pushing boundaries with AI automation and modern API integrations.",
    tech: ["AI Automation", "SEO", "REST APIs", "GraphQL"],
  },
];

const projects = [
  {
    title: "KGM Maroc",
    category: "Official Website",
    year: "2025",
    description:
      "Moroccan website for KG Mobility (formerly SsangYong), a South Korean automotive manufacturer established in 1954. Launched in late 2025, marking their remarkable and aspirational entry into the Moroccan market with full SEO optimization.",
    highlights: [
      "Official Website",
      "SEO Optimized",
      "Market Entry",
      "Multilingual",
    ],
    color: "orange",
    url: "https://kg-mobility.ma/",
  },
  {
    title: "Biomedica",
    category: "E-commerce Store",
    year: "2025",
    description:
      "Medical supplies e-commerce experience with 200+ regulated products, live currency conversion, multilanguage UX, and SEO tuned to rank among the top healthcare stores in Morocco.",
    highlights: [
      "200+ Products",
      "Currency Exchange",
      "Multilanguage",
      "Top-tier SEO",
    ],
    color: "pink",
    url: "https://biomedica.ma",
  },
  {
    title: "Chainest",
    category: "E-commerce Platform",
    year: "2025",
    description:
      "Premium women's activewear e-commerce platform featuring workout sets, leggings, and tracksuits with seamless shopping experience, wishlist functionality, and Instagram integration.",
    highlights: [
      "E-commerce",
      "Product Catalog",
      "Shopping Cart",
      "Wishlist System",
    ],
    color: "pink",
    url: "https://www.chainestore.com/",
  },
  {
    title: "ChattiAI",
    category: "SaaS Platform",
    year: "2025",
    description:
      "Multi-tenant AI conversational agent platform with real-time tracking, secure storage, and credit-based system architecture.",
    highlights: [
      "Multi-tenant Architecture",
      "Real-time Analytics",
      "Credit System",
      "Secure Storage",
    ],
    color: "purple",
    url: "https://chattiai.com",
  },
  {
    title: "Marcomedge",
    category: "Agency Platform",
    year: "2025",
    description:
      "Award-winning communication agency platform (Agency of the Year 2024) showcasing integrated campaigns for Coca-Cola, P&G, Nestlé, Nike, Microsoft.",
    highlights: [
      "360° Communication",
      "Digital Marketing",
      "Event Management",
      "Award-Winning",
    ],
    color: "blue",
    url: "https://marcomedge.ma",
  },
  {
    title: "Marrakech Sweet Travel",
    category: "Tourism Platform",
    year: "2025",
    description:
      "Dynamic tour booking platform for activities and excursions from Marrakech with integrated reservation system and partner integrations.",
    highlights: [
      "Tour Booking",
      "Activity Management",
      "Partner Integration",
      "SEO Optimized",
    ],
    color: "blue",
    url: "https://www.marrakechsweettravel.com",
  },
  {
    title: "Soueast",
    category: "Automotive Platform",
    year: "2025",
    description:
      "Premium multilingual (FR/EN) automotive website with CRM integration for lead management, test drive requests, and client tracking.",
    highlights: [
      "Multilingual",
      "CRM Integration",
      "Lead Management",
      "Premium Design",
    ],
    color: "orange",
    url: "https://soueast.ma",
  },
  {
    title: "Barid Cash",
    category: "Financial Services",
    year: "2025",
    description:
      "Digital financial services platform for money transfers with interactive agency locator, fee calculator, and Western Union partnership integration.",
    highlights: [
      "Money Transfers",
      "Agency Locator",
      "Fee Calculator",
      "Partner Integration",
    ],
    color: "pink",
    url: "https://baridcash.ma",
  },
  {
    title: "Una",
    category: "Education Platform",
    year: "2024",
    description:
      "Modern educational platform promoting university enrollments for Atlantic Business School, Engineering School, and Executive Center.",
    highlights: [
      "Multi-School Platform",
      "Student Enrollment",
      "Responsive Design",
      "Video Integration",
    ],
    color: "blue",
    url: "https://una.ma",
  },
  {
    title: "Systemiks",
    category: "Big Data Solutions",
    year: "2024",
    description:
      "Big Data analytics platform helping businesses transform data into competitive advantages through advanced collection, analysis, and visualization.",
    highlights: [
      "Big Data Analytics",
      "Data Visualization",
      "Business Intelligence",
      "Custom Solutions",
    ],
    color: "green",
    url: "https://systemiks.ca/en/",
  },
  {
    title: "Sterifil",
    category: "Healthcare Platform",
    year: "2024",
    description:
      "Medical sterilization and device manufacturing platform with 37+ years of experience, GMP & ISO certified, serving international markets.",
    highlights: [
      "Medical Devices",
      "ISO Certified",
      "International",
      "220+ Products",
    ],
    color: "orange",
    url: "https://sterifil.com/",
  },
  {
    title: "PLV Performance",
    category: "PLV Solutions",
    year: "2024",
    description:
      "Custom point-of-sale display solutions for major brands including Coca-Cola, Crédit Agricole, and Carrefour.",
    highlights: [
      "Custom PLV",
      "Multi-Material",
      "Brand Solutions",
      "End-to-End",
    ],
    color: "pink",
    url: "https://performanceplv.ma/",
  },
  {
    title: "Trarem",
    category: "Office Furniture",
    year: "2024",
    description:
      "Professional office furniture and workspace design platform featuring partnerships with Herman Miller, Interstuhl, and Bene.",
    highlights: [
      "Office Design",
      "Premium Brands",
      "Showrooms",
      "Space Planning",
    ],
    color: "purple",
  },
  {
    title: "Mecomar Games",
    category: "Interactive Games",
    year: "2024",
    description:
      "Three engaging environmental games: Quiz, Memory Matching, and Wheel of Fortune with success/failure tracking and user management.",
    highlights: [
      "Quiz System",
      "Memory Game",
      "Wheel of Fortune",
      "User Tracking",
    ],
    color: "green",
  },
  {
    title: "Pesme de Marrakech",
    category: "Digital Chronicle",
    year: "2024",
    description:
      "Personal digital journal platform showcasing Moroccan culture through photobooks, videobooks, and personal reflections.",
    highlights: [
      "Content Management",
      "Media Gallery",
      "Personal Branding",
      "Cultural Focus",
    ],
    color: "orange",
  },
  {
    title: "Nooco",
    category: "E-commerce",
    year: "2024",
    description:
      "Vibrant chocolate brand e-commerce platform celebrating Moroccan chocolate with engaging visuals and immersive user experience.",
    highlights: [
      "E-commerce",
      "Brand Identity",
      "Interactive Design",
      "Product Showcase",
    ],
    color: "pink",
  },
  {
    title: "SOREC",
    category: "Heritage Platform",
    year: "2024",
    description:
      "Immersive platform promoting Moroccan equestrian heritage with detailed infrastructure mapping, multilingual support (FR/EN/AR), and event management.",
    highlights: [
      "Multilingual",
      "Heritage Mapping",
      "Event Platform",
      "Cultural Preservation",
    ],
    color: "purple",
  },
  {
    title: "M Travel & Mice",
    category: "Travel Platform",
    year: "2024",
    description:
      "Professional business travel and MICE platform specializing in conferences, seminars, team building, and luxury travel experiences.",
    highlights: [
      "MICE Solutions",
      "Business Travel",
      "Event Planning",
      "Luxury Experiences",
    ],
    color: "green",
  },
  {
    title: "OCP Visual Creation",
    category: "AI/ML Project",
    year: "2024",
    description:
      "Innovative AI-powered solution transforming facial images into unique anime-style artwork with precise face detection and background removal.",
    highlights: [
      "AI/ML",
      "Face Detection",
      "Style Transfer",
      "Image Processing",
    ],
    color: "orange",
  },
  {
    title: "Hygimar",
    category: "E-commerce & CMS",
    year: "2024",
    description:
      "Complete digital platform for cleaning solutions leader with modern public website and powerful backoffice for product, order, and user management.",
    highlights: [
      "E-commerce",
      "Backoffice",
      "Product Management",
      "Order Tracking",
    ],
    color: "pink",
    url: "https://hygimar.ma",
  },
  {
    title: "Creditexpert",
    category: "Financial Platform",
    year: "2024",
    description:
      "Personalized financial consulting platform simplifying credit research for individuals and businesses with free consultation tools.",
    highlights: [
      "Financial Services",
      "Credit Solutions",
      "Client Portal",
      "Consultation Tools",
    ],
    color: "purple",
    url: "https://creditexpert.ma",
  },
  {
    title: "Marché Dar Essalam",
    category: "Marketplace Platform",
    year: "2024",
    description:
      "Immersive digital experience for premium market showcasing shopping, gastronomy, culture, events, and RSE initiatives with interactive floor plan.",
    highlights: [
      "Interactive Map",
      "Multi-Section",
      "RSE Showcase",
      "Event Calendar",
    ],
    color: "green",
    url: "https://www.lemarchedaressalam.ma/",
  },
  {
    title: "HBS Morocco 2023",
    category: "Event Platform",
    year: "2023",
    description:
      "Elegant event management platform for HBS OPM30 class reunion in Marrakech with secure online payment integration via CMI.",
    highlights: [
      "Event Management",
      "Online Payment",
      "Room Booking",
      "Secure Transactions",
    ],
    color: "blue",
  },
];

const achievements = [
  {
    title: "Rapid Deployment",
    description:
      "Infrastructure that deploys in under 5 minutes, reducing time-to-market by 60%",
  },
  {
    title: "High Performance",
    description:
      "Sub-200ms response times ensuring seamless user experiences across all platforms",
  },
  {
    title: "Enterprise Reliability",
    description: "99.9% uptime with automated monitoring and failover systems",
  },
  {
    title: "Scalable Architecture",
    description:
      "Built to handle millions of requests with auto-scaling and load balancing",
  },
  {
    title: "Security First",
    description:
      "End-to-end encryption, secure authentication, and compliance with industry standards",
  },
  {
    title: "Quality Assurance",
    description:
      "100% automated testing coverage with CI/CD pipelines ensuring zero-downtime deployments",
  },
];

const technologies = [
  { name: "React", iconClass: "devicon-react-original colored" },
  { name: "Next.js", iconClass: "devicon-nextjs-plain colored" },
  { name: "TypeScript", iconClass: "devicon-typescript-plain colored" },
  { name: "JavaScript", iconClass: "devicon-javascript-plain colored" },
  { name: "Node.js", iconClass: "devicon-nodejs-plain colored" },
  { name: "Express", iconClass: "devicon-express-original colored" },
  { name: "AWS", iconClass: "devicon-amazonwebservices-plain colored" },
  { name: "Docker", iconClass: "devicon-docker-plain colored" },
  { name: "Kubernetes", iconClass: "devicon-kubernetes-plain colored" },
  { name: "Spring Boot", iconClass: "devicon-spring-original colored" },
  { name: "Laravel", iconClass: "devicon-laravel-plain colored" },
  { name: "WordPress", iconClass: "devicon-wordpress-plain colored" },
  { name: "Angular", iconClass: "devicon-angularjs-plain colored" },
  { name: "HTML/CSS", iconClass: "devicon-html5-plain colored" },
  { name: "PostgreSQL", iconClass: "devicon-postgresql-plain colored" },
  { name: "MySQL", iconClass: "devicon-mysql-plain colored" },
  { name: "MongoDB", iconClass: "devicon-mongodb-plain colored" },
  { name: "Redis", iconClass: "devicon-redis-plain colored" },
  { name: "Supabase", iconClass: "" },
  { name: "GitHub Actions", iconClass: "devicon-github-original colored" },
  { name: "Jenkins", iconClass: "devicon-jenkins-line colored" },
  { name: "Ansible", iconClass: "devicon-ansible-plain" },
  { name: "Terraform", iconClass: "devicon-terraform-plain colored" },
  { name: "Git", iconClass: "devicon-git-plain colored" },
  { name: "Jira", iconClass: "devicon-jira-plain colored" },
  { name: "Slack", iconClass: "devicon-slack-plain colored" },
  { name: "Linux", iconClass: "devicon-linux-plain colored" },
  { name: "Nginx", iconClass: "devicon-nginx-original colored" },
  { name: "PHP", iconClass: "devicon-php-plain colored" },
  { name: "Java", iconClass: "devicon-java-plain colored" },
  { name: "ASP.NET", iconClass: "devicon-dotnetcore-plain colored" },
  { name: "Azure", iconClass: "devicon-azure-plain colored" },
  { name: "JUnit", iconClass: "devicon-java-plain" },
  { name: "JMeter", iconClass: "devicon-apache-plain colored" },
  { name: "Selenium", iconClass: "devicon-selenium-original colored" },
  { name: "SonarQube", iconClass: "devicon-sonarqube-original colored" },
  { name: "Prometheus", iconClass: "devicon-prometheus-original colored" },
  { name: "REST APIs", iconClass: "" },
  { name: "GraphQL", iconClass: "devicon-graphql-plain colored" },
];

const interests = [
  {
    name: "Artificial Intelligence",
    icon: (
      <svg
        width="24"
        height="24"
        viewBox="0 0 24 24"
        fill="none"
        stroke="currentColor"
        strokeWidth="2"
      >
        <path d="M12 2L2 7l10 5 10-5-10-5z"></path>
        <path d="M2 17l10 5 10-5M2 12l10 5 10-5"></path>
      </svg>
    ),
  },
  {
    name: "Extended Reality",
    icon: (
      <svg
        width="24"
        height="24"
        viewBox="0 0 24 24"
        fill="none"
        stroke="currentColor"
        strokeWidth="2"
      >
        <rect x="2" y="3" width="20" height="14" rx="2" ry="2"></rect>
        <line x1="8" y1="21" x2="16" y2="21"></line>
        <line x1="12" y1="17" x2="12" y2="21"></line>
      </svg>
    ),
  },
  {
    name: "DevSecOps",
    icon: (
      <svg
        width="24"
        height="24"
        viewBox="0 0 24 24"
        fill="none"
        stroke="currentColor"
        strokeWidth="2"
      >
        <rect x="3" y="11" width="18" height="11" rx="2" ry="2"></rect>
        <path d="M7 11V7a5 5 0 0 1 10 0v4"></path>
      </svg>
    ),
  },
  {
    name: "Data Engineering",
    icon: (
      <svg
        width="24"
        height="24"
        viewBox="0 0 24 24"
        fill="none"
        stroke="currentColor"
        strokeWidth="2"
      >
        <line x1="18" y1="20" x2="18" y2="10"></line>
        <line x1="12" y1="20" x2="12" y2="4"></line>
        <line x1="6" y1="20" x2="6" y2="14"></line>
      </svg>
    ),
  },
  {
    name: "Cloud Computing",
    icon: (
      <svg
        width="24"
        height="24"
        viewBox="0 0 24 24"
        fill="none"
        stroke="currentColor"
        strokeWidth="2"
      >
        <path d="M18 10h-1.26A8 8 0 1 0 9 20h9a5 5 0 0 0 0-10z"></path>
      </svg>
    ),
  },
  {
    name: "E-commerce",
    icon: (
      <svg
        width="24"
        height="24"
        viewBox="0 0 24 24"
        fill="none"
        stroke="currentColor"
        strokeWidth="2"
      >
        <circle cx="9" cy="21" r="1"></circle>
        <circle cx="20" cy="21" r="1"></circle>
        <path d="M1 1h4l2.68 13.39a2 2 0 0 0 2 1.61h9.72a2 2 0 0 0 2-1.61L23 6H6"></path>
      </svg>
    ),
  },
  {
    name: "SaaS",
    icon: (
      <svg
        width="24"
        height="24"
        viewBox="0 0 24 24"
        fill="none"
        stroke="currentColor"
        strokeWidth="2"
      >
        <rect x="3" y="3" width="18" height="18" rx="2" ry="2"></rect>
        <line x1="3" y1="9" x2="21" y2="9"></line>
        <line x1="9" y1="21" x2="9" y2="9"></line>
      </svg>
    ),
  },
];

const certifications = [
  {
    name: "IBM Java Developer",
    issuer: "IBM",
    date: "2025",
    badge: "IBM",
    category: "Programming",
  },
  {
    name: "Foundations of Digital Marketing and E-commerce",
    issuer: "Google",
    date: "2025",
    badge: "Google",
    category: "Marketing",
  },
  {
    name: "Make the Sale: Build, Launch, and Manage E-commerce Stores",
    issuer: "Google",
    date: "2025",
    badge: "Google",
    category: "E-commerce",
  },
  {
    name: "Introduction to Cloud Computing",
    issuer: "IBM",
    date: "2025",
    badge: "IBM",
    category: "Cloud",
  },
  {
    name: "Virtual Networks in Azure",
    issuer: "Whizlabs",
    date: "2025",
    badge: "Azure",
    category: "Cloud",
  },
  {
    name: "Introduction to Containers w/ Docker, Kubernetes & OpenShift",
    issuer: "IBM",
    date: "2025",
    badge: "IBM",
    category: "DevOps",
  },
  {
    name: "React Basics",
    issuer: "Meta",
    date: "2025",
    badge: "Meta",
    category: "Frontend",
  },
  {
    name: "Introduction to Java and Object-Oriented Programming",
    issuer: "University of Pennsylvania",
    date: "2025",
    badge: "UPenn",
    category: "Programming",
  },
  {
    name: "Building Scalable Java Microservices with Spring Boot and Spring Cloud",
    issuer: "Coursera",
    date: "2025",
    badge: "Java",
    category: "Backend",
  },
  {
    name: "Advanced Spring Cloud Microservices & Deployment with Docker",
    issuer: "Coursera",
    date: "2025",
    badge: "Java",
    category: "DevOps",
  },
  {
    name: "Spring, JPA, Testing, and Legacy Microservices",
    issuer: "Coursera",
    date: "2025",
    badge: "Java",
    category: "Backend",
  },
];

const clientLogos = [
  "imgi_10_cq5dam.web_.1280.1280.png",
  "imgi_11_logo-3.png",
  "imgi_12_Logo-Performance-PLV-1.png",
  "imgi_13_logo-AMIA.png",
  "imgi_14_logo-1-1.png",
  "imgi_15_Screenshot-2023-09-21-161212.png",
  "imgi_16_Untitled-design-24.png",
  "imgi_17_logopng.png",
  "imgi_18_sterifil-logo-removebg-preview-2.png",
  "imgi_19_Screenshot_2023-04-19_102918-removebg-preview-2.png",
  "imgi_2_logo.png",
  "imgi_20_Logo-UNA-1-Copy.png",
  "imgi_21_OCP_Group-removebg-preview.png",
  "imgi_22_beach-mama.png",
  "imgi_23_1630580900945-removebg-preview.png",
  "imgi_24_DISENOMLOGO-02.png",
  "imgi_25_channels4_profile-removebg-preview.png",
  "imgi_26_logo.png",
  "imgi_27_2560px-Yves_Rocher_logo.svg.png",
  "imgi_28_logo-flormar-noir.png",
  "imgi_3_5b3eb5d3-871b-4123-8763-fb54c11f5fec_logo.png",
  "imgi_4_logo__2_-removebg-preview.png",
  "imgi_5_planet-sport-logo-1657626409.png",
  "imgi_6_logo-1.png",
  "imgi_7_logo-marocpme-fr-color-reduit-p77fr6a1l682u54jzkvb7zu4n42rw23o994vz7irkc-removebg-preview.png",
  "imgi_8_logohotellom.5a3653df.png",
  "imgi_9_logo-CAT-Assurance.png",
  "logo_nextgen.png",
  "logo-D5yeVstv.webp",
  "logobiomedica-2-e1635689411911-removebg-preview.png",
];

const excellenceBackgrounds = {
  "--excellence-bg-1": "url('/excellence/imgi_2_25.png')",
  "--excellence-bg-2": "url('/excellence/imgi_5_25.png')",
  "--excellence-bg-3": "url('/excellence/imgi_26_restaking.png')",
  "--excellence-bg-4": "url('/excellence/imgi_44_h8-10-2.png')",
  "--excellence-bg-5": "url('/excellence/imgi_19_24.png')",
  "--excellence-bg-6": "url('/excellence/imgi_43_h8-10-1.png')",
  "--excellence-bg-7": "url('/excellence/imgi_45_h8-10-3.png')",
  "--excellence-bg-8":
    "url('/excellence/imgi_3_cf161a5e093ebab689efbe3c732d9801.png')",
};

const CertificationBadgeIcon = () => (
  <svg
    width="32"
    height="32"
    viewBox="0 0 24 24"
    fill="none"
    stroke="currentColor"
    strokeWidth="2"
  >
    <path d="M12 2L2 7l10 5 10-5-10-5z"></path>
    <path d="M2 17l10 5 10-5M2 12l10 5 10-5"></path>
  </svg>
);

const iconRenderers = {
  zap: (size) => (
    <svg
      width={size}
      height={size}
      viewBox="0 0 24 24"
      fill="none"
      stroke="currentColor"
      strokeWidth="2"
    >
      <polygon points="13 2 3 14 12 14 11 22 21 10 12 10 13 2"></polygon>
    </svg>
  ),
  cloud: (size) => (
    <svg
      width={size}
      height={size}
      viewBox="0 0 24 24"
      fill="none"
      stroke="currentColor"
      strokeWidth="2"
    >
      <path d="M18 10h-1.26A8 8 0 1 0 9 20h9a5 5 0 0 0 0-10z"></path>
    </svg>
  ),
  search: (size) => (
    <svg
      width={size}
      height={size}
      viewBox="0 0 24 24"
      fill="none"
      stroke="currentColor"
      strokeWidth="2"
    >
      <circle cx="11" cy="11" r="8"></circle>
      <path d="m21 21-4.35-4.35"></path>
    </svg>
  ),
  database: (size) => (
    <svg
      width={size}
      height={size}
      viewBox="0 0 24 24"
      fill="none"
      stroke="currentColor"
      strokeWidth="2"
    >
      <ellipse cx="12" cy="5" rx="9" ry="3"></ellipse>
      <path d="M21 12c0 1.66-4 3-9 3s-9-1.34-9-3"></path>
      <path d="M3 5v14c0 1.66 4 3 9 3s9-1.34 9-3V5"></path>
    </svg>
  ),
  rocket: (size) => (
    <svg
      width={size}
      height={size}
      viewBox="0 0 24 24"
      fill="none"
      stroke="currentColor"
      strokeWidth="2"
    >
      <path d="M4.5 16.5c-1.5 1.26-2 5-2 5s3.74-.5 5-2c.71-.84.7-2.13-.09-2.91a2.18 2.18 0 0 0-2.91-.09z"></path>
      <path d="m12 15-3-3a22 22 0 0 1 2-3.95A12.88 12.88 0 0 1 22 2c0 2.72-.78 7.5-6 11a22.35 22.35 0 0 1-4 2z"></path>
      <path d="M9 12H4s.55-3.03 2-4c1.62-1.08 5 0 5 0"></path>
      <path d="M12 15v5s3.03-.55 4-2c1.08-1.62 0-5 0-5"></path>
    </svg>
  ),
  code: (size) => (
    <svg
      width={size}
      height={size}
      viewBox="0 0 24 24"
      fill="none"
      stroke="currentColor"
      strokeWidth="2"
    >
      <polyline points="16 18 22 12 16 6"></polyline>
      <polyline points="8 6 2 12 8 18"></polyline>
    </svg>
  ),
};

const ExpertiseIcon = ({ name, size = 40 }) =>
  iconRenderers[name]?.(size) ?? null;

export default function Portfolio() {
  const sectionRefs = useRef([]);
  const projectsCarouselRef = useRef(null);
  const clientsGridRef = useRef(null);
  const projectsAnimationRef = useRef(null);
  const heroSectionRef = useRef(null);
  const [projectsPaused, setProjectsPaused] = useState(false);
  const [isMobile, setIsMobile] = useState(false);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [isDarkMode, setIsDarkMode] = useState(true);
  const [clientItemsPerRow, setClientItemsPerRow] = useState(6);
  const [visibleClientRows, setVisibleClientRows] = useState(3);
  const [showHeader, setShowHeader] = useState(false);
  const [mobileMenuOpen, setMobileMenuOpen] = useState(false);
  const [formData, setFormData] = useState({
    name: "",
    email: "",
    company: "",
    message: "",
  });

  useEffect(() => {
    const storedTheme =
      typeof window !== "undefined" ? localStorage.getItem("theme") : null;
    if (storedTheme) {
      setIsDarkMode(storedTheme === "dark");
    }
  }, []);

  useEffect(() => {
    if (typeof document === "undefined") return;
    document.documentElement.setAttribute(
      "data-theme",
      isDarkMode ? "dark" : "light"
    );
    localStorage.setItem("theme", isDarkMode ? "dark" : "light");
  }, [isDarkMode]);

  useEffect(() => {
    const handleResize = () => {
      setIsMobile(window.innerWidth <= 768);
    };
    handleResize();
    window.addEventListener("resize", handleResize);
    return () => window.removeEventListener("resize", handleResize);
  }, []);

  useEffect(() => {
    if (typeof IntersectionObserver === "undefined") return undefined;
    const observer = new IntersectionObserver(
      (entries) => {
        entries.forEach((entry) => {
          if (entry.isIntersecting) {
            entry.target.classList.add(styles.visible);
          }
        });
      },
      { threshold: 0.1, rootMargin: "0px 0px -100px 0px" }
    );
    sectionRefs.current.forEach(
      (section) => section && observer.observe(section)
    );
    return () => {
      sectionRefs.current.forEach(
        (section) => section && observer.unobserve(section)
      );
    };
  }, []);

  useEffect(() => {
    const handleScroll = () => {
      if (typeof window === "undefined") return;
      const heroSection = heroSectionRef.current;
      if (!heroSection) return;
      
      const heroBottom = heroSection.offsetTop + heroSection.offsetHeight;
      const scrollPosition = window.scrollY + 100; // Offset for smooth transition
      
      setShowHeader(scrollPosition > heroBottom);
    };

    window.addEventListener("scroll", handleScroll, { passive: true });
    handleScroll(); // Check initial position
    
    return () => window.removeEventListener("scroll", handleScroll);
  }, []);

  useEffect(() => {
    const handleClickOutside = (e) => {
      if (mobileMenuOpen && !e.target.closest(`.${styles.headerNav}`) && !e.target.closest(`.${styles.mobileMenuToggle}`)) {
        setMobileMenuOpen(false);
      }
    };

    if (mobileMenuOpen) {
      document.addEventListener('click', handleClickOutside);
      document.body.style.overflow = 'hidden';
    } else {
      document.body.style.overflow = '';
    }

    return () => {
      document.removeEventListener('click', handleClickOutside);
      document.body.style.overflow = '';
    };
  }, [mobileMenuOpen]);

  useEffect(() => {
    const container = projectsCarouselRef.current;
    if (!container || isMobile) {
      if (projectsAnimationRef.current) {
        cancelAnimationFrame(projectsAnimationRef.current);
      }
      return undefined;
    }
    let scrollLeft = container.scrollLeft || 0;
    const animate = () => {
      if (!projectsPaused && container) {
        const maxScroll = container.scrollWidth - container.clientWidth;
        if (scrollLeft >= maxScroll) {
          scrollLeft = 0;
          container.scrollTo({ left: 0, behavior: "auto" });
        } else {
          scrollLeft += 0.5;
          container.scrollTo({ left: scrollLeft, behavior: "auto" });
        }
      }
      projectsAnimationRef.current = requestAnimationFrame(animate);
    };
    projectsAnimationRef.current = requestAnimationFrame(animate);
    return () => {
      if (projectsAnimationRef.current) {
        cancelAnimationFrame(projectsAnimationRef.current);
      }
    };
  }, [projectsPaused, isMobile]);

  useEffect(() => {
    if (typeof window === "undefined") return undefined;
    const computeItemsPerRow = () => {
      if (typeof window === "undefined") return;
      if (window.innerWidth <= 480) {
        setClientItemsPerRow(3);
        return;
      }
      if (window.innerWidth <= 768) {
        setClientItemsPerRow(4);
        return;
      }
      if (clientsGridRef.current) {
        const width = clientsGridRef.current.offsetWidth;
        const minWidth = 200;
        const calculated = Math.max(3, Math.floor(width / minWidth));
        setClientItemsPerRow(calculated);
      } else {
        setClientItemsPerRow(5);
      }
    };
    computeItemsPerRow();
    window.addEventListener("resize", computeItemsPerRow);
    let resizeObserver;
    if (typeof ResizeObserver !== "undefined" && clientsGridRef.current) {
      resizeObserver = new ResizeObserver(computeItemsPerRow);
      resizeObserver.observe(clientsGridRef.current);
    }
    return () => {
      window.removeEventListener("resize", computeItemsPerRow);
      if (resizeObserver) resizeObserver.disconnect();
    };
  }, []);

  useEffect(() => {
    setVisibleClientRows((prev) =>
      Math.min(prev, Math.ceil(clientLogos.length / clientItemsPerRow))
    );
  }, [clientItemsPerRow]);

  const handleThemeToggle = () => setIsDarkMode((prev) => !prev);

  const handleFormSubmit = (event) => {
    event.preventDefault();
    const subject = `Project Inquiry from ${formData.name}`;
    const body = `Name: ${formData.name}\nEmail: ${formData.email}\nCompany: ${
      formData.company || "N/A"
    }\n\nMessage:\n${formData.message}`;
    window.location.href = `mailto:mansouri.osama@gmail.com?subject=${encodeURIComponent(
      subject
    )}&body=${encodeURIComponent(body)}`;
  };

  const handleFormChange = (field, value) => {
    setFormData((prev) => ({ ...prev, [field]: value }));
  };

  const scrollCarousel = (ref, direction = 1) => {
    const container = ref.current;
    if (!container) return;
    const amount = container.clientWidth * 0.8 * direction;
    container.scrollBy({ left: amount, behavior: "smooth" });
  };

  const visibleClientLogos = clientLogos.slice(
    0,
    Math.min(clientLogos.length, visibleClientRows * clientItemsPerRow)
  );
  const canShowMoreClients = visibleClientLogos.length < clientLogos.length;
  const handleShowMoreClients = () => {
    const maxRows = Math.ceil(clientLogos.length / clientItemsPerRow);
    setVisibleClientRows((prev) => Math.min(prev + 2, maxRows));
  };

  return (
    <>
      <Head>
        <title>
          Osama Mansouri — Full-Stack, QA &amp; DevOps Engineer | Portfolio
        </title>
        <meta
          name="title"
          content="Osama Mansouri — Full-Stack, QA & DevOps Engineer | Portfolio"
        />
        <meta
          name="description"
          content="Full-Stack, QA & DevOps Engineer specializing in scalable applications, quality automation, and enterprise DevOps. 5+ years experience, 50+ projects delivered, 99.9% uptime. Expert in Spring Boot, Laravel, React, Node.js, AWS, Docker, Kubernetes."
        />
        <meta
          name="keywords"
          content="Full-Stack Developer, DevOps Engineer, Software Architect, Spring Boot, Laravel, React, Node.js, AWS, Docker, Kubernetes, Microservices, SaaS Development, Enterprise Solutions, Morocco Developer, Remote Developer"
        />
        <meta name="author" content="Osama Mansouri" />
        <meta
          name="robots"
          content="index, follow, max-image-preview:large, max-snippet:-1, max-video-preview:-1"
        />
        <meta name="language" content="English" />
        <meta name="revisit-after" content="7 days" />
        <meta name="rating" content="general" />
        <link rel="canonical" href="https://osamansouri.me/" />
        <meta property="og:type" content="website" />
        <meta property="og:url" content="https://osamansouri.me/" />
        <meta
          property="og:title"
          content="Osama Mansouri — Full-Stack, QA & DevOps Engineer"
        />
        <meta
          property="og:description"
          content="Full-Stack, QA & DevOps Engineer specializing in scalable applications, quality automation, and enterprise DevOps."
        />
        <meta property="og:image" content="https://osamansouri.me/me.jpg" />
        <meta property="og:image:width" content="1200" />
        <meta property="og:image:height" content="630" />
        <meta
          property="og:image:alt"
          content="Osama Mansouri - Full-Stack, QA & DevOps Engineer"
        />
        <meta property="og:site_name" content="Osama Mansouri Portfolio" />
        <meta property="og:locale" content="en_US" />
        <meta name="twitter:card" content="summary_large_image" />
        <meta name="twitter:url" content="https://osamansouri.me/" />
        <meta
          name="twitter:title"
          content="Osama Mansouri — Full-Stack, QA & DevOps Engineer"
        />
        <meta
          name="twitter:description"
          content="Full-Stack, QA & DevOps Engineer specializing in scalable applications, advanced QA automation, and DevOps excellence."
        />
        <meta name="twitter:image" content="https://osamansouri.me/me.jpg" />
        <meta
          name="twitter:image:alt"
          content="Osama Mansouri - Full-Stack, QA & DevOps Engineer"
        />
        <meta name="twitter:creator" content="@osamansouri" />
        <meta name="geo.region" content="MA" />
        <meta name="geo.placename" content="Morocco" />
        <meta name="theme-color" content="#000000" />
        <meta name="apple-mobile-web-app-capable" content="yes" />
        <meta
          name="apple-mobile-web-app-status-bar-style"
          content="black-translucent"
        />
        <meta name="apple-mobile-web-app-title" content="Osama Mansouri" />
        <meta
          name="viewport"
          content="width=device-width, initial-scale=1.0, maximum-scale=5.0"
        />
        <link rel="icon" type="image/png" sizes="512x512" href="/favv.png" />
        <link rel="apple-touch-icon" sizes="180x180" href="/favv.png" />
        <script
          type="application/ld+json"
          dangerouslySetInnerHTML={{
            __html: JSON.stringify({
              "@context": "https://schema.org",
              "@type": "Person",
              name: "Osama Mansouri",
              alternateName: "Osama Mansouri",
              url: "https://osamansouri.me",
              image: "https://osamansouri.me/me.jpg",
              jobTitle: "Full-Stack, QA & DevOps Engineer",
              worksFor: { "@type": "Organization", name: "Freelance" },
              email: "mansouri.osama@gmail.com",
              telephone: "+212618263059",
              address: {
                "@type": "PostalAddress",
                addressCountry: "MA",
                addressLocality: "Morocco",
              },
              sameAs: [
                "https://github.com/OsamaMansouri",
                "https://www.linkedin.com/in/mansouri-osama/",
                "https://dribbble.com/mansouri-osama",
                "https://www.instagram.com/osamansouri",
                "https://www.facebook.com/oussama.ase",
              ],
              knowsAbout: [
                "Full-Stack Development",
                "DevOps",
                "Cloud Computing",
                "Software Architecture",
                "Microservices",
                "Spring Boot",
                "Laravel",
                "React",
                "Node.js",
                "AWS",
                "Docker",
                "Kubernetes",
              ],
              alumniOf: {
                "@type": "EducationalOrganization",
                name: "Software Engineering",
              },
            }),
          }}
        />
        <script
          type="application/ld+json"
          dangerouslySetInnerHTML={{
            __html: JSON.stringify({
              "@context": "https://schema.org",
              "@type": "WebSite",
              name: "Osama Mansouri Portfolio",
              url: "https://osamansouri.me",
              author: { "@type": "Person", name: "Osama Mansouri" },
              description:
                "Portfolio website of Osama Mansouri - Full-Stack, QA & DevOps Engineer",
              potentialAction: {
                "@type": "SearchAction",
                target: "https://osamansouri.me/?s={search_term_string}",
                "query-input": "required name=search_term_string",
              },
            }),
          }}
        />
        <script
          type="application/ld+json"
          dangerouslySetInnerHTML={{
            __html: JSON.stringify({
              "@context": "https://schema.org",
              "@type": "ProfessionalService",
              name: "Osama Mansouri - Full-Stack Development & DevOps Services",
              description:
                "Professional software development and DevOps consulting services",
              url: "https://osamansouri.me",
              areaServed: "Worldwide",
              serviceType: [
                "Full-Stack Development",
                "DevOps Consulting",
                "Cloud Architecture",
                "Software Architecture",
                "CI/CD Implementation",
              ],
              provider: {
                "@type": "Person",
                name: "Osama Mansouri",
                email: "mansouri.osama@gmail.com",
                telephone: "+212618263059",
              },
            }),
          }}
        />
      </Head>

      <div className={styles.portfolioPage} style={excellenceBackgrounds}>
        <header
          className={`${styles.mainHeader} ${showHeader ? styles.headerVisible : ""}`}
        >
          <div className={styles.headerContent}>
            <a href="#" className={styles.headerLogo} onClick={(e) => { e.preventDefault(); window.scrollTo({ top: 0, behavior: 'smooth' }); setMobileMenuOpen(false); }}>
              <img src="/favv.png" alt="Osama Mansouri" className={styles.logoImage} />
            </a>
            <button
              className={styles.mobileMenuToggle}
              onClick={() => setMobileMenuOpen(!mobileMenuOpen)}
              aria-label="Toggle menu"
              aria-expanded={mobileMenuOpen}
            >
              <span className={`${styles.hamburgerLine} ${mobileMenuOpen ? styles.hamburgerOpen1 : ""}`}></span>
              <span className={`${styles.hamburgerLine} ${mobileMenuOpen ? styles.hamburgerOpen2 : ""}`}></span>
              <span className={`${styles.hamburgerLine} ${mobileMenuOpen ? styles.hamburgerOpen3 : ""}`}></span>
            </button>
            <nav 
              className={`${styles.headerNav} ${mobileMenuOpen ? styles.mobileNavOpen : ""}`}
              onClick={(e) => e.stopPropagation()}
            >
              {isMobile && (
                <button
                  className={styles.mobileMenuClose}
                  onClick={() => setMobileMenuOpen(false)}
                  aria-label="Close menu"
                >
                  <svg
                    width="20"
                    height="20"
                    viewBox="0 0 24 24"
                    fill="none"
                    stroke="#000000"
                    strokeWidth="3"
                    strokeLinecap="round"
                    strokeLinejoin="round"
                  >
                    <line x1="18" y1="6" x2="6" y2="18"></line>
                    <line x1="6" y1="6" x2="18" y2="18"></line>
                  </svg>
                </button>
              )}
              <a 
                href="#expertise" 
                className={styles.navLink}
                onClick={(e) => {
                  e.preventDefault();
                  e.stopPropagation();
                  document.getElementById('expertise')?.scrollIntoView({ behavior: 'smooth', block: 'start' });
                  setMobileMenuOpen(false);
                }}
              >
                Expertise
              </a>
              <a 
                href="#projects" 
                className={styles.navLink}
                onClick={(e) => {
                  e.preventDefault();
                  document.getElementById('projects')?.scrollIntoView({ behavior: 'smooth', block: 'start' });
                  setMobileMenuOpen(false);
                }}
              >
                Projects
              </a>
              <a 
                href="#technologies" 
                className={styles.navLink}
                onClick={(e) => {
                  e.preventDefault();
                  document.getElementById('technologies')?.scrollIntoView({ behavior: 'smooth', block: 'start' });
                  setMobileMenuOpen(false);
                }}
              >
                Technologies
              </a>
              <a 
                href="#certifications" 
                className={styles.navLink}
                onClick={(e) => {
                  e.preventDefault();
                  document.getElementById('certifications')?.scrollIntoView({ behavior: 'smooth', block: 'start' });
                  setMobileMenuOpen(false);
                }}
              >
                Certifications
              </a>
              <a 
                href="#clients" 
                className={styles.navLink}
                onClick={(e) => {
                  e.preventDefault();
                  document.getElementById('clients')?.scrollIntoView({ behavior: 'smooth', block: 'start' });
                  setMobileMenuOpen(false);
                }}
              >
                Clients
              </a>
              <button
                className={styles.navCTA}
                onClick={() => {
                  setIsModalOpen(true);
                  setMobileMenuOpen(false);
                }}
              >
                Get in Touch
              </button>
            </nav>
          </div>
        </header>

        <button
          className={styles.themeToggle}
          onClick={handleThemeToggle}
          aria-label={
            isDarkMode ? "Switch to light mode" : "Switch to dark mode"
          }
          title={isDarkMode ? "Switch to light mode" : "Switch to dark mode"}
        >
          <div className={styles.themeToggleIcon}>
            {isDarkMode ? (
              <svg
                width="20"
                height="20"
                viewBox="0 0 24 24"
                fill="none"
                stroke="currentColor"
                strokeWidth="2"
              >
                <circle cx="12" cy="12" r="5"></circle>
                <line x1="12" y1="1" x2="12" y2="3"></line>
                <line x1="12" y1="21" x2="12" y2="23"></line>
                <line x1="4.22" y1="4.22" x2="5.64" y2="5.64"></line>
                <line x1="18.36" y1="18.36" x2="19.78" y2="19.78"></line>
                <line x1="1" y1="12" x2="3" y2="12"></line>
                <line x1="21" y1="12" x2="23" y2="12"></line>
                <line x1="4.22" y1="19.78" x2="5.64" y2="18.36"></line>
                <line x1="18.36" y1="5.64" x2="19.78" y2="4.22"></line>
              </svg>
            ) : (
              <svg
                width="20"
                height="20"
                viewBox="0 0 24 24"
                fill="none"
                stroke="currentColor"
                strokeWidth="2"
              >
                <path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"></path>
              </svg>
            )}
          </div>
        </button>

        <section ref={heroSectionRef} className={styles.heroSection}>
          <div className={styles.heroBackgroundImage} />
          <div className={styles.heroContainer}>
            <div className={styles.heroContent}>
              <div className={styles.heroImageWrapper}>
                <div className={styles.heroImageContainer}>
                  <img
                    src="/me.jpg"
                    alt="Osama Mansouri - Full-Stack, QA & DevOps Engineer"
                    className={styles.heroImage}
                    width={400}
                    height={400}
                    loading="lazy"
                    decoding="async"
                    itemProp="image"
                  />
                  <div className={styles.imageGlow} />
                  <div className={styles.imageBorder} />
                </div>
              </div>
              <div className={styles.heroGreeting}>Hello, I'm</div>
              <h1 className={styles.heroName} itemProp="name">
                <span>Osama</span>
                <span>Mansouri</span>
              </h1>
              <div className={styles.heroRole} itemProp="jobTitle">
                Full-Stack, QA &amp; DevOps Engineer
              </div>
              <p className={styles.heroDescription}>
                I craft <strong>performant, scalable applications</strong> and
                automate infrastructure that deploys in minutes. From AI-powered
                SaaS platforms to enterprise solutions, I turn complex
                challenges into elegant code.
              </p>
              <div className={styles.heroStats}>
                {heroStats.map((stat) => (
                  <div key={stat.label} className={styles.statItem}>
                    <div className={styles.statNumber}>{stat.value}</div>
                    <div className={styles.statLabel}>{stat.label}</div>
                  </div>
                ))}
              </div>
            </div>
          </div>
        </section>

        <section
          ref={(el) => (sectionRefs.current[0] = el)}
          id="expertise"
          className={styles.expertiseSection}
        >
          <div className={styles.sectionHeader}>
            <div className={styles.sectionBadge}>Expertise</div>
            <h2 className={styles.sectionTitle}>
              Built for <span className={styles.gradientText}>Scale</span> &amp;{" "}
              <span className={styles.gradientText}>Performance</span>
            </h2>
            <p className={styles.sectionSubtitle}>
              A comprehensive toolkit for building modern, scalable applications
            </p>
          </div>
          <div className={styles.expertiseGrid}>
            {expertiseItems.map((item, index) => (
              <div
                key={item.name}
                className={styles.expertiseCard}
                style={{ "--delay": `${index * 0.1}s` }}
              >
                <div className={styles.cardIcon}>
                  <ExpertiseIcon name={item.icon} />
                </div>
                <h3 className={styles.cardTitle}>{item.name}</h3>
                <p className={styles.cardDescription}>{item.description}</p>
                <div className={styles.techTags}>
                  {item.tech.map((tech) => (
                    <span key={tech} className={styles.techTag}>
                      {tech}
                    </span>
                  ))}
                </div>
                <div className={styles.cardGlow} />
              </div>
            ))}
          </div>
        </section>

        <section
          ref={(el) => (sectionRefs.current[1] = el)}
          className={styles.projectsSection}
          id="projects"
        >
          <div className={styles.sectionHeader}>
            <div className={styles.sectionBadge}>Projects</div>
            <h2 className={styles.sectionTitle}>
              Crafting{" "}
              <span className={styles.gradientText}>Digital Experiences</span>{" "}
              That Matter
            </h2>
            <p className={styles.sectionSubtitle}>
              Real-world solutions that deliver measurable impact
            </p>
          </div>
          <div
            className={styles.projectsContainer}
            onMouseEnter={() => setProjectsPaused(true)}
            onMouseLeave={() => setProjectsPaused(false)}
          >
            <button
              className={styles.scrollArrowLeft}
              aria-label="Scroll left"
              onClick={() => scrollCarousel(projectsCarouselRef, -1)}
            >
              <svg
                width="24"
                height="24"
                viewBox="0 0 24 24"
                fill="none"
                stroke="currentColor"
                strokeWidth="2"
              >
                <polyline points="15 18 9 12 15 6"></polyline>
              </svg>
            </button>
            <div className={styles.projectsGridWrapper}>
              <div ref={projectsCarouselRef} className={styles.projectsGrid}>
                {projects.map((project, index) => (
                  <div
                    key={project.title}
                    className={`${styles.projectCard} ${
                      styles[`project${project.color}`] || ""
                    }`}
                    style={{ "--delay": `${index * 0.05}s` }}
                  >
                    <div className={styles.projectHeader}>
                      <div className={styles.projectMeta}>
                        <span className={styles.projectCategory}>
                          {project.category}
                        </span>
                        <span className={styles.projectYear}>
                          {project.year}
                        </span>
                      </div>
                      <h3 className={styles.projectTitle}>{project.title}</h3>
                    </div>
                    <p className={styles.projectDescription}>
                      {project.description}
                    </p>
                    <div className={styles.projectHighlights}>
                      {project.highlights.map((highlight) => (
                        <span key={highlight} className={styles.highlightTag}>
                          <span className={styles.highlightDot}></span>
                          <span>{highlight}</span>
                        </span>
                      ))}
                    </div>
                    {project.url && (
                      <a
                        href={project.url}
                        target="_blank"
                        rel="noopener noreferrer nofollow"
                        className={styles.projectCTA}
                        aria-label={`Visit ${project.title} website`}
                      >
                        <span>Visit Website</span>
                        <svg
                          width="16"
                          height="16"
                          viewBox="0 0 24 24"
                          fill="none"
                          stroke="currentColor"
                          strokeWidth="2"
                        >
                          <line x1="7" y1="17" x2="17" y2="7"></line>
                          <polyline points="7 7 17 7 17 17"></polyline>
                        </svg>
                      </a>
                    )}
                    <div className={styles.projectGradient} />
                  </div>
                ))}
              </div>
              <div className={styles.fadeOverlayRight} />
            </div>
            <button
              className={styles.scrollArrowRight}
              aria-label="Scroll right"
              onClick={() => scrollCarousel(projectsCarouselRef, 1)}
            >
              <svg
                width="24"
                height="24"
                viewBox="0 0 24 24"
                fill="none"
                stroke="currentColor"
                strokeWidth="2"
              >
                <polyline points="9 18 15 12 9 6"></polyline>
              </svg>
            </button>
          </div>
        </section>

        <section
          ref={(el) => (sectionRefs.current[2] = el)}
          className={styles.achievementsSection}
        >
          <div className={styles.sectionHeader}>
            <div className={styles.sectionBadge}>Excellence</div>
            <h2 className={styles.sectionTitle}>
              Engineering{" "}
              <span className={styles.gradientText}>Excellence</span> That
              Delivers
            </h2>
            <p className={styles.sectionSubtitle}>
              Building robust, scalable solutions with a focus on performance,
              security, and reliability
            </p>
          </div>
          <div className={styles.achievementsGrid}>
            {achievements.map((item, index) => (
              <div
                key={item.title}
                className={styles.achievementCard}
                style={{ "--delay": `${index * 0.08}s` }}
              >
                <h3 className={styles.achievementTitle}>{item.title}</h3>
                <p className={styles.achievementDescription}>
                  {item.description}
                </p>
                <div className={styles.achievementGlow} />
              </div>
            ))}
          </div>
        </section>

        <section
          ref={(el) => (sectionRefs.current[3] = el)}
          id="technologies"
          className={styles.technologiesSection}
        >
          <div className={styles.sectionHeader}>
            <div className={styles.sectionBadge}>Tech Stack</div>
            <h2 className={styles.sectionTitle}>
              Technologies I{" "}
              <span className={styles.gradientText}>Work With</span>
            </h2>
            <p className={styles.sectionSubtitle}>
              A comprehensive toolkit for building modern, scalable solutions
            </p>
          </div>
          <div className={styles.technologiesGrid}>
            {technologies.map((tech, index) => (
              <div
                key={tech.name}
                className={styles.techItem}
                style={{ "--delay": `${index * 0.03}s` }}
              >
                {tech.iconClass ? (
                  <i className={tech.iconClass} />
                ) : tech.name === "Supabase" ? (
                  <svg
                    width="48"
                    height="48"
                    viewBox="0 0 24 24"
                    fill="none"
                    xmlns="http://www.w3.org/2000/svg"
                    className={styles.techIconSvg}
                  >
                    <path
                      d="M21.362 9.354H12V.396a.396.396 0 0 0-.716-.233L2.203 12.424l-.401.562a1.04 1.04 0 0 0 .836 1.659H12v8.959a.396.396 0 0 0 .716.233l9.081-12.261.401-.562a1.04 1.04 0 0 0-.836-1.66z"
                      fill="#3ECF8E"
                    />
                  </svg>
                ) : tech.name === "REST APIs" ? (
                  <svg
                    width="48"
                    height="48"
                    viewBox="0 0 24 24"
                    fill="none"
                    xmlns="http://www.w3.org/2000/svg"
                    className={styles.techIconSvg}
                  >
                    <path
                      d="M12 2L2 7l10 5 10-5-10-5zM2 17l10 5 10-5M2 12l10 5 10-5"
                      stroke="currentColor"
                      strokeWidth="2"
                      strokeLinecap="round"
                      strokeLinejoin="round"
                      fill="none"
                    />
                    <circle cx="12" cy="7" r="1.5" fill="currentColor" />
                    <circle cx="12" cy="12" r="1.5" fill="currentColor" />
                    <circle cx="12" cy="17" r="1.5" fill="currentColor" />
                  </svg>
                ) : (
                  <div className={styles.techIconPlaceholder}>{tech.name.charAt(0)}</div>
                )}
                <span className={styles.techName}>{tech.name}</span>
              </div>
            ))}
          </div>
        </section>

        <section
          ref={(el) => (sectionRefs.current[4] = el)}
          className={styles.interestsSection}
        >
          <div className={styles.interestsBgImageLeft} />
          <div className={styles.sectionHeader}>
            <div className={styles.sectionBadge}>Interests</div>
            <h2 className={styles.sectionTitle}>
              Always <span className={styles.gradientText}>Learning</span>,
              Always <span className={styles.gradientText}>Exploring</span>
            </h2>
            <p className={styles.sectionSubtitle}>
              Technologies and trends that fuel my curiosity
            </p>
          </div>
          <div className={styles.interestsList}>
            {interests.map((interest, index) => (
              <div
                key={interest.name}
                className={styles.interestItem}
                style={{ "--delay": `${index * 0.1}s` }}
              >
                <div className={styles.interestIcon}>{interest.icon}</div>
                <span className={styles.interestName}>{interest.name}</span>
              </div>
            ))}
          </div>
        </section>

        <section
          ref={(el) => (sectionRefs.current[5] = el)}
          id="certifications"
          className={styles.certificationsSection}
        >
          <div className={styles.sectionHeader}>
            <div className={styles.sectionBadge}>Certifications</div>
            <h2 className={styles.sectionTitle}>
              <span className={styles.gradientText}>Certifications</span>
            </h2>
            <p className={styles.sectionSubtitle}>
              Validated expertise in cutting-edge technologies and platforms
            </p>
          </div>
          <div className={styles.certificationsGrid}>
            {certifications.map((cert, index) => (
              <div
                key={cert.name}
                className={styles.certificationCard}
                style={{ "--delay": `${index * 0.1}s` }}
              >
                <div className={styles.certificationBadge}>
                  <div className={styles.certificationBadgeIcon}>
                    <CertificationBadgeIcon />
                  </div>
                  <span className={styles.certificationBadgeText}>
                    {cert.badge}
                  </span>
                </div>
                <div className={styles.certificationContent}>
                  <h3 className={styles.certificationName}>{cert.name}</h3>
                  <p className={styles.certificationIssuer}>{cert.issuer}</p>
                  <div className={styles.certificationMeta}>
                    <span className={styles.certificationDate}>
                      {cert.date}
                    </span>
                    <span className={styles.certificationCategory}>
                      {cert.category}
                    </span>
                  </div>
                </div>
                <div className={styles.certificationGlow} />
              </div>
            ))}
          </div>
        </section>

        <section
          ref={(el) => (sectionRefs.current[6] = el)}
          id="clients"
          className={styles.clientsSection}
        >
          <div className={styles.sectionHeader}>
            <div className={styles.sectionBadge}>Clients</div>
            <h2 className={styles.sectionTitle}>
              Companies That{" "}
              <span className={styles.gradientText}>Trust Me</span>
            </h2>
            <p className={styles.sectionSubtitle}>
              Building lasting partnerships with industry leaders
            </p>
          </div>
          <div className={styles.clientsCarouselWrapper}>
            <div ref={clientsGridRef} className={styles.clientsCarousel}>
              {visibleClientLogos.map((logo, index) => (
                <div
                  key={`${logo}-${index}`}
                  className={styles.clientLogo}
                  style={{ "--delay": `${index * 0.03}s` }}
                >
                  <img
                    src={`/clients/${logo}`}
                    alt={`Client ${index + 1}`}
                    loading="lazy"
                    decoding="async"
                  />
                </div>
              ))}
            </div>
            {canShowMoreClients && (
              <div className={styles.clientsCTAWrapper}>
                <button
                  type="button"
                  className={`${styles.ctaButtonSecondary} ${styles.clientsShowMoreButton}`}
                  onClick={handleShowMoreClients}
                >
                  <span>Show More Clients</span>
                </button>
              </div>
            )}
          </div>
        </section>

        <section
          ref={(el) => (sectionRefs.current[7] = el)}
          className={styles.ctaSection}
        >
          <div className={styles.ctaContent}>
            <h2 className={styles.ctaTitle}>
              Let&apos;s Build Something Amazing
            </h2>
            <p className={styles.ctaDescription}>
              Have a project in mind? Let&apos;s discuss how we can bring your
              vision to life.
            </p>
            <div className={styles.ctaButtons}>
              <button
                type="button"
                className={styles.ctaButtonPrimary}
                onClick={() => setIsModalOpen(true)}
              >
                Get in Touch
              </button>
              <a href="#projects" className={styles.ctaButtonSecondary}>
                View Projects
              </a>
            </div>
            <div className={styles.socialLinks}>
              <a
                href="https://github.com/OsamaMansouri"
                target="_blank"
                rel="noopener noreferrer"
                className={styles.socialLink}
                aria-label="GitHub"
              >
                <svg
                  width="24"
                  height="24"
                  viewBox="0 0 24 24"
                  fill="none"
                  stroke="currentColor"
                  strokeWidth="2"
                >
                  <path d="M9 19c-5 1.5-5-2.5-7-3m14 6v-3.87a3.37 3.37 0 0 0-.94-2.61c3.14-.35 6.44-1.54 6.44-7A5.44 5.44 0 0 0 20 4.77 5.07 5.07 0 0 0 19.91 1S18.73.65 16 2.48a13.38 13.38 0 0 0-7 0C6.27.65 5.09 1 5.09 1A5.07 5.07 0 0 0 5 4.77a5.44 5.44 0 0 0-1.5 3.78c0 5.42 3.3 6.61 6.44 7A3.37 3.37 0 0 0 9 18.13V22"></path>
                </svg>
              </a>
              <a
                href="https://www.linkedin.com/in/mansouri-osama/"
                target="_blank"
                rel="noopener noreferrer me"
                className={styles.socialLink}
                aria-label="Follow Osama Mansouri on LinkedIn"
              >
                <svg
                  width="24"
                  height="24"
                  viewBox="0 0 24 24"
                  fill="none"
                  stroke="currentColor"
                  strokeWidth="2"
                >
                  <path d="M16 8a6 6 0 0 1 6 6v7h-4v-7a2 2 0 0 0-2-2 2 2 0 0 0-2 2v7h-4v-7a6 6 0 0 1 6-6z"></path>
                  <rect x="2" y="9" width="4" height="12"></rect>
                  <circle cx="4" cy="4" r="2"></circle>
                </svg>
              </a>
              <a
                href="https://dribbble.com/mansouri-osama"
                target="_blank"
                rel="noopener noreferrer me"
                className={styles.socialLink}
                aria-label="Follow Osama Mansouri on Dribbble"
              >
                <svg
                  width="24"
                  height="24"
                  viewBox="0 0 24 24"
                  fill="none"
                  stroke="currentColor"
                  strokeWidth="2"
                >
                  <circle cx="12" cy="12" r="10"></circle>
                  <path d="M8.56 2.75c4.37 6.03 6.02 9.42 8.03 17.72m2.54-15.38c-3.72 4.35-8.94 5.66-16.88 5.85m19.5 1.9c-3.5-.93-6.63-.82-8.94 0-2.58.92-5.01 2.86-7.44 6.32"></path>
                </svg>
              </a>
              <a
                href="https://www.instagram.com/osamansouri"
                target="_blank"
                rel="noopener noreferrer me"
                className={styles.socialLink}
                aria-label="Follow Osama Mansouri on Instagram"
              >
                <svg
                  width="24"
                  height="24"
                  viewBox="0 0 24 24"
                  fill="none"
                  stroke="currentColor"
                  strokeWidth="2"
                >
                  <rect x="2" y="2" width="20" height="20" rx="5" ry="5"></rect>
                  <path d="M16 11.37A4 4 0 1 1 12.63 8 4 4 0 0 1 16 11.37z"></path>
                  <line x1="17.5" y1="6.5" x2="17.51" y2="6.5"></line>
                </svg>
              </a>
              <a
                href="https://www.facebook.com/oussama.ase"
                target="_blank"
                rel="noopener noreferrer me"
                className={styles.socialLink}
                aria-label="Follow Osama Mansouri on Facebook"
              >
                <svg
                  width="24"
                  height="24"
                  viewBox="0 0 24 24"
                  fill="none"
                  stroke="currentColor"
                  strokeWidth="2"
                >
                  <path d="M18 2h-3a5 5 0 0 0-5 5v3H7v4h3v8h4v-8h3l1-4h-4V7a1 1 0 0 1 1-1h3z"></path>
                </svg>
              </a>
            </div>
            <div className={styles.ctaContactInfo}>
              <a
                href="mailto:mansouri.osama@gmail.com"
                className={styles.ctaContactLink}
                itemProp="email"
              >
                mansouri.osama@gmail.com
              </a>
              <a
                href="tel:+212618263059"
                className={styles.ctaContactLink}
                itemProp="telephone"
              >
                +212 618263059
              </a>
            </div>
          </div>
        </section>

        <footer className={styles.footer}>
          <div className={styles.footerContent}>
            <div className={styles.footerInfo} />
            <div className={styles.footerCopyright}>
              <p>
                © {new Date().getFullYear()} Osama Mansouri. All rights
                reserved.
              </p>
            </div>
          </div>
        </footer>

        <button
          className={styles.stickyCTA}
          onClick={() => setIsModalOpen(true)}
          aria-label="Hire Me"
        >
          <span className={styles.stickyCTAText}>Hire Me</span>
          <svg
            width="20"
            height="20"
            viewBox="0 0 24 24"
            fill="none"
            stroke="currentColor"
            strokeWidth="2"
          >
            <line x1="12" y1="5" x2="12" y2="19"></line>
            <polyline points="19 12 12 19 5 12"></polyline>
          </svg>
        </button>

        {isModalOpen && (
          <div
            className={styles.modalOverlay}
            onClick={() => setIsModalOpen(false)}
          >
            <div
              className={styles.modalContent}
              onClick={(event) => event.stopPropagation()}
            >
              <button
                className={styles.modalClose}
                onClick={() => setIsModalOpen(false)}
                aria-label="Close"
              >
                <svg
                  width="24"
                  height="24"
                  viewBox="0 0 24 24"
                  fill="none"
                  stroke="currentColor"
                  strokeWidth="2"
                >
                  <line x1="18" y1="6" x2="6" y2="18"></line>
                  <line x1="6" y1="6" x2="18" y2="18"></line>
                </svg>
              </button>
              <div className={styles.modalLayout}>
                <div className={styles.modalShowcase}>
                  <div className={styles.modalShowcaseHeader}>
                    <span className={styles.modalBadge}>Hire Osama</span>
                    <h2 className={styles.modalTitle}>Let’s talk business.</h2>
                    <p className={styles.modalSubtitle}>
                      I stay hands-on from architecture to release—hardening
                      infra, automating quality, and keeping every deployment
                      calm.
                    </p>
                  </div>
                  <div className={styles.modalContactRow}>
                    <a
                      href="mailto:mansouri.osama@gmail.com"
                      className={styles.modalContactLink}
                    >
                      <span>Email</span>
                      <strong>mansouri.osama@gmail.com</strong>
                    </a>
                    <a
                      href="tel:+212618263059"
                      className={styles.modalContactLink}
                    >
                      <span>WhatsApp / Call</span>
                      <strong>+212 618 263 059</strong>
                    </a>
                  </div>
                  <p className={styles.modalResponseNote}>
                    Direct line. Responses within 24h. Available for global
                    engagements.
                  </p>
                </div>
                <form className={styles.modalForm} onSubmit={handleFormSubmit}>
                  <div className={styles.formGroup}>
                    <input
                      type="text"
                      id="name"
                      value={formData.name}
                      onChange={(event) =>
                        handleFormChange("name", event.target.value)
                      }
                      placeholder="What's your name?"
                      required
                    />
                  </div>
                  <div className={styles.formGroup}>
                    <input
                      type="email"
                      id="email"
                      value={formData.email}
                      onChange={(event) =>
                        handleFormChange("email", event.target.value)
                      }
                      placeholder="Your email address"
                      required
                    />
                  </div>
                  <div className={styles.formGroup}>
                    <input
                      type="text"
                      id="company"
                      value={formData.company}
                      onChange={(event) =>
                        handleFormChange("company", event.target.value)
                      }
                      placeholder="Company or brand name"
                    />
                  </div>
                  <div className={styles.formGroup}>
                    <textarea
                      id="message"
                      rows="6"
                      value={formData.message}
                      onChange={(event) =>
                        handleFormChange("message", event.target.value)
                      }
                      placeholder="Tell me about the challenge, desired outcomes, timeline, and tech stack preferences..."
                      required
                    />
                  </div>
                  <button type="submit" className={styles.formSubmit}>
                    <span>Send Message</span>
                    <svg
                      width="20"
                      height="20"
                      viewBox="0 0 24 24"
                      fill="none"
                      stroke="currentColor"
                      strokeWidth="2"
                    >
                      <line x1="22" y1="2" x2="11" y2="13"></line>
                      <polygon points="22 2 15 22 11 13 2 9 22 2"></polygon>
                    </svg>
                  </button>
                </form>
              </div>
            </div>
          </div>
        )}
      </div>
    </>
  );
}
