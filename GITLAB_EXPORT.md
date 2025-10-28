# GitLab Export Instructions

This document provides step-by-step instructions for exporting this Medical Article Platform to your self-hosted GitLab instance.

## Prerequisites

- Git installed on your local machine
- Access credentials for your GitLab datacenter instance
- GitLab repository created (or permission to create one)

## Export Steps

### 1. Initialize Git Repository (if not already initialized)

```bash
git init
git add .
git commit -m "Initial commit: Medical Article Platform"
```

### 2. Add Your GitLab Remote

Replace the placeholders with your actual GitLab details:

```bash
git remote add origin https://your-gitlab-instance.com/your-username/medical-article-platform.git
```

For SSH (recommended for datacenter instances):

```bash
git remote add origin git@your-gitlab-instance.com:your-username/medical-article-platform.git
```

### 3. Push to GitLab

```bash
git branch -M main
git push -u origin main
```

### 4. Verify the Push

Log into your GitLab instance and verify all files are present in your repository.

## Project Structure

```
medical-article-platform/
├── src/main/java/com/medical/article/     # Spring Boot backend
│   ├── ArticleApplication.java            # Main application class
│   ├── config/                            # Configuration files
│   ├── controller/                        # REST API controllers
│   └── model/                             # Data models
├── src/main/resources/                     # Application properties
├── frontend/                               # Vue.js frontend
│   ├── src/                               # Vue components
│   │   ├── components/                    # UI components
│   │   ├── App.vue                        # Main Vue app
│   │   ├── main.js                        # Entry point
│   │   └── style.css                      # Global styles
│   ├── index.html                         # HTML template
│   ├── package.json                       # Frontend dependencies
│   └── vite.config.js                     # Vite configuration
├── pom.xml                                 # Maven configuration
└── .gitignore                             # Git ignore rules
```

## Running the Application

### Backend (Spring Boot)

```bash
# Build and run
mvn clean install
mvn spring-boot:run
```

The backend API will be available at `http://localhost:8080`

### Frontend (Vue.js)

```bash
# Install dependencies
cd frontend
npm install

# Run development server
npm run dev
```

The frontend will be available at `http://localhost:5000`

### Production Build

For frontend production build:

```bash
cd frontend
npm run build
```

The build output will be in `frontend/dist/`

## Configuration

### Backend Configuration

Edit `src/main/resources/application.properties`:

```properties
server.port=8080
spring.application.name=medical-article-platform

# CORS configuration
spring.web.cors.allowed-origins=http://localhost:5000,https://your-production-domain.com
spring.web.cors.allowed-methods=GET,POST,PUT,DELETE,OPTIONS
spring.web.cors.allowed-headers=*
```

### Frontend Configuration

Edit `frontend/vite.config.js` for production settings:

```javascript
export default defineConfig({
  plugins: [vue()],
  server: {
    proxy: {
      '/api': {
        target: 'http://your-backend-url:8080',
        changeOrigin: true
      }
    }
  }
})
```

## Deployment Considerations

### For Production Deployment:

1. **Backend:**
   - Build the Spring Boot JAR: `mvn clean package`
   - Deploy to your application server (Tomcat, etc.)
   - Or run as standalone: `java -jar target/article-platform-1.0.0.jar`

2. **Frontend:**
   - Build for production: `npm run build`
   - Deploy the `dist/` folder to your web server (Nginx, Apache)
   - Configure reverse proxy to backend API

3. **Database Integration:**
   - The current implementation uses in-memory data
   - For production, add database dependency in `pom.xml`
   - Update models to use JPA entities
   - Configure database connection in `application.properties`

## Environment Variables

For production deployment, consider using environment variables for:

- Database connection strings
- CORS allowed origins
- API URLs
- Port numbers

## Troubleshooting

### Common Issues:

1. **Port Already in Use:**
   - Change the port in `application.properties` (backend)
   - Change the port in `vite.config.js` (frontend)

2. **CORS Errors:**
   - Verify CORS configuration in `CorsConfig.java`
   - Update allowed origins for your production domain

3. **API Not Found (404):**
   - Ensure backend is running on port 8080
   - Check proxy configuration in `vite.config.js`

## Support

For issues specific to your datacenter GitLab instance, consult your IT department or GitLab administrator.

## License

This project is proprietary. All rights reserved.
