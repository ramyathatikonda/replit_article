# Medical Article Platform - Project Documentation

## Overview

This is a professional medical article platform built with Spring Boot and Vue.js, designed for physicians to read expert analysis on journal articles and engage in discussions through comments and Q&A sections.

**Purpose**: Provide a clean, academic interface for medical professionals to access expert article analysis, complete knowledge quizzes, and participate in professional discussions.

**Current State**: Fully functional MVP with responsive design for desktop and mobile devices.

## Recent Changes

### October 28, 2025
- Initial project setup with Spring Boot 3.2.0 and Vue.js 3
- Created RESTful API with endpoints for articles, Q&A, and comments
- Implemented responsive frontend with professional medical design
- Added interactive Q&A section with immediate feedback
- Created comments system with professional moderation notice
- Configured workflows for backend (port 8080) and frontend (port 5000)
- Added GitLab export documentation

## Project Architecture

### Backend (Spring Boot)
- **Location**: `src/main/java/com/medical/article/`
- **Framework**: Spring Boot 3.2.0 with Java 17
- **Build Tool**: Maven
- **Server Port**: 8080
- **Architecture**: RESTful API with controller-model pattern

**Key Components:**
- `ArticleApplication.java` - Main application entry point
- `ArticleController.java` - REST API endpoints for all data
- Models: `Article`, `Author`, `Comment`, `Question`
- `CorsConfig.java` - CORS configuration for frontend communication

### Frontend (Vue.js)
- **Location**: `frontend/`
- **Framework**: Vue.js 3
- **Build Tool**: Vite
- **Server Port**: 5000 (development)
- **Architecture**: Component-based SPA

**Key Components:**
- `App.vue` - Root component
- `Header.vue` - Navigation and branding
- `ArticlePage.vue` - Main article display with API integration
- `AuthorDisclosures.vue` - Author credentials display
- `QASection.vue` - Interactive quiz with feedback
- `CommentsSection.vue` - Comments display and submission
- `Footer.vue` - Site footer with links

### Data Storage
- **Current**: In-memory mock data in `ArticleController.java`
- **Future**: Database integration recommended for production

## Technology Decisions

### Why Spring Boot + Vue.js?
- **Separation of Concerns**: Clean API/UI separation
- **Scalability**: Backend can scale independently
- **Modern**: Latest stable versions of both frameworks
- **Portable**: Easy to export to any infrastructure

### Why Mock Data?
- Faster initial development
- No database setup required for demo
- Easy to replace with real database later

### Design Philosophy
- Professional, academic aesthetic inspired by Medscape
- Mobile-first responsive design
- Clean typography using Roboto (sans-serif) and Merriweather (serif)
- Accessibility-focused with proper semantic HTML

## API Endpoints

```
GET  /api/article    - Retrieve article with authors and content
GET  /api/questions  - Retrieve Q&A quiz questions
GET  /api/comments   - Retrieve all comments
POST /api/comments   - Submit a new comment
```

## Running the Application

### Development Mode
Both workflows are configured and will start automatically:
- **Backend**: `mvn spring-boot:run` (port 8080)
- **Frontend**: `cd frontend && npm run dev` (port 5000)

### Access Points
- Frontend UI: http://localhost:5000
- Backend API: http://localhost:8080/api/*

## Deployment

### For Production
1. Build backend: `mvn clean package`
2. Build frontend: `cd frontend && npm run build`
3. Deploy backend JAR to application server
4. Deploy frontend `dist/` folder to web server
5. Configure reverse proxy for API calls

### GitLab Export
See `GITLAB_EXPORT.md` for complete export instructions to self-hosted GitLab instance.

## File Organization

```
medical-article-platform/
├── src/main/                    # Backend source code
├── frontend/                    # Frontend application
├── pom.xml                      # Maven dependencies
├── README.md                    # Project overview
├── GITLAB_EXPORT.md            # Export instructions
└── .gitignore                   # Git ignore rules
```

## Future Enhancements

### Recommended Next Steps
1. **Database Integration**: Add PostgreSQL/MySQL for persistent storage
2. **Authentication**: Implement physician login and verification
3. **Admin Panel**: Content management system for articles
4. **Search**: Article search and filtering functionality
5. **Analytics**: Track article views and user engagement

### Potential Improvements
- Email notifications for comment replies
- Article bookmarking and favorites
- CME credit tracking
- Multi-language support
- Advanced quiz analytics

## Maintenance Notes

### Dependencies
- Spring Boot updates should maintain 3.x compatibility
- Vue.js 3 is current, updates should be incremental
- Node.js LTS versions recommended

### Code Style
- Backend: Standard Java conventions
- Frontend: Vue.js style guide
- CSS: BEM-inspired naming

## Known Limitations

1. **Data Storage**: Currently in-memory, lost on restart
2. **Authentication**: No user authentication implemented
3. **Admin Tools**: No content management interface
4. **Email**: No notification system
5. **Analytics**: No tracking or reporting

## Export Ready

This project contains NO Replit-specific dependencies or configuration. It can be exported and run on any environment with Java 17+ and Node.js 20+.
