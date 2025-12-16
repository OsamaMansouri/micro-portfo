# Marcom Edge - Next.js Website

A modern Next.js website for Marcom Edge, an award-winning communication agency in Morocco.

## Getting Started

### Prerequisites

- Node.js (version 16 or higher)
- npm or yarn

### Installation

1. Install dependencies:

```bash
npm install
```

2. Start the development server:

```bash
npm run dev
```

3. Open your browser and navigate to `http://localhost:3000`

### Available Scripts

- `npm run dev` - Start the Next.js development server
- `npm run build` - Build the app for production
- `npm run start` - Start the production server
- `npm run lint` - Run ESLint

## Project Structure

```
marcom/
├── pages/
│   ├── _app.js          # App wrapper with providers
│   ├── _document.js     # Custom document with SEO meta tags
│   ├── index.js          # Home page
│   └── campaigns.js      # Campaigns page
├── public/              # Static assets
├── src/
│   ├── components/       # React components
│   ├── contexts/         # React contexts (Language)
│   ├── translations.js   # Translation data
│   ├── index.css         # Global styles
│   └── App.css           # App styles
├── next.config.js        # Next.js configuration
└── package.json          # Project dependencies
```

## Technologies Used

- Next.js 14
- React 18
- Modern ES6+ JavaScript
- CSS3 with custom properties

## Features

- Modern UI with smooth animations
- Bilingual support (French/English)
- SEO optimized with meta tags and structured data
- Fully responsive design
- Campaigns portfolio page
- Contact form with validation

## Deployment

The site is ready for deployment on platforms like:

- Vercel (recommended for Next.js)
- Netlify
- Any Node.js hosting service

Build for production:

```bash
npm run build
npm run start
```
