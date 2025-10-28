# Medical Article Platform

A professional medical article platform designed for physicians to read expert analysis on journal articles and engage in discussions through comments and Q&A sections.

## Features

- **Professional Article Display**: Clean, academic design for medical content
- **Author Disclosures**: Transparent display of author credentials and financial relationships
- **Interactive Q&A Section**: Quiz-style questions with immediate feedback and explanations
- **Comments System**: Professional discussion forum for verified medical professionals
- **Fully Responsive**: Optimized for desktop, tablet, and mobile devices
- **Modern Stack**: Spring Boot backend with Vue.js frontend

## Technology Stack

### Backend
- Java 17+
- Spring Boot 3.2.0
- Maven
- RESTful API architecture

### Frontend
- Vue.js 3
- Vite
- Axios for API communication
- Modern CSS3 with responsive design

## Quick Start

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- Node.js 20+
- npm 8+

### Installation

1. **Clone the repository:**
   ```bash
   git clone <repository-url>
   cd medical-article-platform
   ```

2. **Start the Backend:**
   ```bash
   mvn spring-boot:run
   ```
   Backend will run on `http://localhost:8080`

3. **Start the Frontend:**
   ```bash
   cd frontend
   npm install
npm run dev
   ```
   Frontend will run on `http://localhost:5000`

4. **Access the Application:**
   Open your browser and navigate to `http://localhost:5000`

## Project Structure

```
medical-article-platform/
├── src/main/
│   ├── java/com/medical/article/
│   │   ├── ArticleApplication.java       # Main Spring Boot application
│   │   ├── config/                       # Configuration classes
│   │   │   └── CorsConfig.java           # CORS configuration
│   │   ├── controller/                   # REST API controllers
│   │   │   └── ArticleController.java    # Article API endpoints
│   │   └── model/                        # Data models
│   │       ├── Article.java              # Article model
│   │       ├── Author.java               # Author model
│   │       ├── Comment.java              # Comment model
│   │       └── Question.java             # Q&A model
│   └── resources/
│       └── application.properties        # Application configuration
├── frontend/
│   ├── src/
│   │   ├── components/                   # Vue components
│   │   │   ├── Header.vue                # Site header
│   │   │   ├── ArticlePage.vue           # Main article display
│   │   │   ├── AuthorDisclosures.vue     # Author information
│   │   │   ├── QASection.vue             # Quiz component
│   │   │   ├── CommentsSection.vue       # Comments display
│   │   │   ├── Breadcrumb.vue            # Navigation breadcrumb
│   │   │   └── Footer.vue                # Site footer
│   │   ├── App.vue                       # Root component
│   │   ├── main.js                       # Application entry point
│   │   └── style.css                     # Global styles
│   ├── index.html                        # HTML template
│   ├── package.json                      # Dependencies
│   └── vite.config.js                    # Vite configuration
└── pom.xml                               # Maven configuration
```

## API Endpoints

### Article Endpoints

- `GET /api/article` - Retrieve article details
- `GET /api/questions` - Retrieve Q&A questions
- `GET /api/comments` - Retrieve all comments
- `POST /api/comments` - Add a new comment

## Development

### Backend Development

The backend uses Spring Boot with in-memory data storage. To add database persistence:

1. Add database dependency to `pom.xml`
2. Update models with JPA annotations
3. Create repository interfaces
4. Configure database connection in `application.properties`

### Frontend Development

The frontend uses Vue.js 3 with Composition API and Vite for build tooling.

Key features:
- Component-based architecture
- Responsive CSS using mobile-first approach
- Professional medical design inspired by Medscape
- Real-time API integration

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
- Article data is currently mocked in `ArticleController.java`
- Replace with database queries for production use

## Production Deployment

See [GITLAB_EXPORT.md](GITLAB_EXPORT.md) for detailed deployment and GitLab export instructions.

### Build for Production

**Backend:**
```bash
mvn clean package
java -jar target/article-platform-1.0.0.jar
```

**Frontend:**
```bash
cd frontend
npm run build
```

Deploy the `frontend/dist/` directory to your web server.

## Contributing

This is a private project. For contributions, please follow the standard Git workflow:
1. Create a feature branch
2. Make your changes
3. Submit a pull request for review

## License

Proprietary - All rights reserved

## Support

For technical support or questions, contact your development team lead.
