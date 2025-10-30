# Medical Article Platform

A professional medical article platform designed for physicians to read expert analysis on journal articles and engage in discussions through comments.

## Features

- **Professional Article Display**: Clean, academic design for medical content
- **Author Disclosures**: Transparent display of author credentials and financial relationships
- **Comments System**: Professional discussion forum for verified medical professionals
- **Fully Responsive**: Optimized for desktop, tablet, and mobile devices
- **Standalone Frontend**: Pure Vue.js application with no backend required

## Technology Stack

- Vue.js 3
- Vite
- Modern CSS3 with responsive design

## Quick Start

### Prerequisites
- Node.js 20+
- npm 8+

### Installation

1. **Clone the repository:**
   ```bash
   git clone <repository-url>
   cd medical-article-platform
   ```

2. **Install and run:**
   ```bash
   cd frontend
   npm install
   npm run dev
   ```
   Application will run on `http://localhost:5000`

3. **Access the Application:**
   Open your browser and navigate to `http://localhost:5000`

## Project Structure

```
medical-article-platform/
└── frontend/
    ├── src/
    │   ├── components/                   # Vue components
    │   │   ├── Header.vue                # Site header
    │   │   ├── ArticlePage.vue           # Main article display
    │   │   ├── AuthorDisclosures.vue     # Author information
    │   │   ├── CommentsSection.vue       # Comments display
    │   │   ├── Breadcrumb.vue            # Navigation breadcrumb
    │   │   └── Footer.vue                # Site footer
    │   ├── data/                         # Application data
    │   │   └── articleData.js            # Article and comments data
    │   ├── App.vue                       # Root component
    │   ├── main.js                       # Application entry point
    │   └── style.css                     # Global styles
    ├── index.html                        # HTML template
    ├── package.json                      # Dependencies
    └── vite.config.js                    # Vite configuration
```

## Development

The application uses Vue.js 3 with Vite for build tooling.

Key features:
- Component-based architecture
- Responsive CSS using mobile-first approach
- Professional medical design inspired by Medscape
- All data stored locally in JavaScript files

## Responsive Design

The application is fully responsive with breakpoints at:
- Desktop: 1200px+
- Tablet: 768px - 1199px
- Mobile: < 768px

## Customization

### Styling
- Colors and fonts can be customized in `frontend/src/style.css`
- CSS variables are defined in the `:root` selector

### Content
- Article data can be modified in `frontend/src/data/articleData.js`
- Edit the `articleData` and `commentsData` objects to change content

## Production Deployment

### Build for Production

```bash
cd frontend
npm run build
```

Deploy the `frontend/dist/` directory to your web server or hosting platform.

## Contributing

This is a private project. For contributions, please follow the standard Git workflow:
1. Create a feature branch
2. Make your changes
3. Submit a pull request for review

## License

Proprietary - All rights reserved

## Support

For technical support or questions, contact your development team lead.
