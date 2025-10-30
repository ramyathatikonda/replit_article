# Medical Article Platform - Project Documentation

## Overview

This is a professional medical article platform built with Vue.js, designed for physicians to read expert analysis on journal articles and engage in discussions through comments.

**Purpose**: Provide a clean, academic interface for medical professionals to access expert article analysis and participate in professional discussions.

**Current State**: Fully functional standalone frontend application with responsive design for desktop and mobile devices.

## Recent Changes

### October 30, 2025
- Converted to standalone Vue.js frontend application
- Removed Spring Boot backend (no longer needed)
- Removed Q&A/quiz section as requested
- Moved all article and comment data to local JavaScript files
- Simplified architecture to pure frontend
- Updated workflows to only run frontend server

### October 28, 2025
- Initial project setup with Spring Boot 3.2.0 and Vue.js 3
- Created RESTful API with endpoints for articles, Q&A, and comments
- Implemented responsive frontend with professional medical design

## Project Architecture

### Frontend (Vue.js - Standalone)
- **Location**: `frontend/`
- **Framework**: Vue.js 3
- **Build Tool**: Vite
- **Server Port**: 5000 (development)
- **Architecture**: Component-based SPA with local data

**Key Components:**
- `App.vue` - Root component
- `Header.vue` - Navigation and branding
- `ArticlePage.vue` - Main article display
- `AuthorDisclosures.vue` - Author credentials display
- `CommentsSection.vue` - Comments display and submission
- `Breadcrumb.vue` - Navigation breadcrumb
- `Footer.vue` - Site footer with links

**Data Files:**
- `data/articleData.js` - Article content, authors, and comments data

### Data Storage
- **Current**: Local JavaScript data files
- **Future**: Can add backend API or database integration if needed

## Technology Decisions

### Why Vue.js Standalone?
- **Simplicity**: No backend complexity for a content display application
- **Performance**: Fast loading with local data
- **Portability**: Single-page application deployable anywhere
- **Modern**: Vue.js 3 with latest features

### Why Local Data?
- Simple content management in JavaScript files
- No database or server setup required
- Easy to modify article content directly
- Perfect for static content sites

### Design Philosophy
- Professional, academic aesthetic inspired by Medscape
- Mobile-first responsive design
- Clean typography using Roboto (sans-serif) and Merriweather (serif)
- Accessibility-focused with proper semantic HTML

## Running the Application

### Development Mode
The frontend workflow is configured and will start automatically:
- **Frontend**: `cd frontend && npm run dev` (port 5000)

### Access Points
- Frontend UI: http://localhost:5000

## Deployment

### For Production
1. Build frontend: `cd frontend && npm run build`
2. Deploy frontend `dist/` folder to any static web server or hosting platform (Netlify, Vercel, GitHub Pages, etc.)

## File Organization

```
medical-article-platform/
└── frontend/                    # Frontend application
    ├── src/
    │   ├── components/         # Vue components
    │   ├── data/              # Application data
    │   ├── App.vue
    │   ├── main.js
    │   └── style.css
    ├── index.html
    ├── package.json
    └── vite.config.js
```

## Future Enhancements

### Recommended Next Steps
1. **Backend Integration**: Add API backend for dynamic content
2. **Authentication**: Implement physician login and verification
3. **Admin Panel**: Content management system for articles
4. **Search**: Article search and filtering functionality
5. **Multiple Articles**: Add routing and multiple article pages

### Potential Improvements
- Email notifications for comment replies
- Article bookmarking and favorites
- CME credit tracking
- Multi-language support
- Real-time comment updates

## Maintenance Notes

### Dependencies
- Vue.js 3 is current, updates should be incremental
- Node.js LTS versions recommended
- Keep Vite updated for best performance

### Code Style
- Frontend: Vue.js style guide
- CSS: BEM-inspired naming

### Updating Content
- Edit `frontend/src/data/articleData.js` to modify article content
- Update `articleData` object for article information
- Update `commentsData` array to modify comments

## Known Limitations

1. **Data Storage**: Currently in local JavaScript files, comments lost on refresh
2. **Authentication**: No user authentication implemented
3. **Admin Tools**: No content management interface
4. **Single Article**: Only displays one article (can be expanded)
5. **Analytics**: No tracking or reporting

## Export Ready

This project contains NO Replit-specific dependencies or configuration. It can be exported and run on any environment with Node.js 20+. Deploy the built `dist/` folder to any static hosting platform.
