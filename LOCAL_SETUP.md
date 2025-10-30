# Local Development Setup (Mac)

This guide will help you run the Medical Article Platform on your local Mac computer.

## Prerequisites

### 1. Install Node.js

You need Node.js 20 or higher installed on your Mac.

**Check if you have Node.js:**
```bash
node --version
```

**If you don't have Node.js or need to update:**

Visit [nodejs.org](https://nodejs.org/) and download the LTS version for macOS, or use Homebrew:

```bash
# Install Homebrew if you don't have it
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"

# Install Node.js
brew install node
```

Verify installation:
```bash
node --version  # Should show v20.x.x or higher
npm --version   # Should show 10.x.x or higher
```

## Running the Application Locally

### 1. Download/Clone the Project

If you haven't already, get the project files on your Mac:

```bash
# If using git
git clone <your-repository-url>
cd medical-article-platform

# Or if you downloaded a zip file, extract it and navigate to the folder
cd path/to/medical-article-platform
```

### 2. Install Dependencies

Navigate to the frontend folder and install packages:

```bash
cd frontend
npm install
```

This will download all necessary packages (Vue.js, Vite, etc.) into a `node_modules` folder.

### 3. Start the Development Server

```bash
npm run dev
```

You should see output like:
```
VITE v5.4.21  ready in XXX ms

➜  Local:   http://localhost:5000/
➜  Network: http://192.168.x.x:5000/
```

Your browser should automatically open to `http://localhost:5000`. If not, manually navigate to that URL.

### 4. Stop the Server

Press `Ctrl + C` in the terminal to stop the development server.

## Other Useful Commands

### Build for Production

To create an optimized production build:

```bash
cd frontend
npm run build
```

This creates a `dist/` folder with optimized files ready for deployment to any web hosting service.

### Preview Production Build

To preview the production build locally:

```bash
npm run preview
```

## Editing Content

To modify the article content, comments, or author information:

1. Open `frontend/src/data/articleData.js` in any text editor
2. Edit the `articleData` or `commentsData` objects
3. Save the file
4. Changes will appear automatically in your browser (hot reload)

## Troubleshooting

### Port 5000 Already in Use

If port 5000 is already taken, you can change it:

**Option 1:** Edit `frontend/vite.config.js` and change the port number:
```javascript
server: {
  port: 3000,  // Change to any available port
  open: true
}
```

**Option 2:** Run with a different port temporarily:
```bash
npm run dev -- --port 3000
```

### "Command not found: npm"

Node.js is not installed or not in your PATH. Follow the Node.js installation steps above.

### Changes Not Appearing

1. Make sure the dev server is running (`npm run dev`)
2. Hard refresh your browser: `Cmd + Shift + R`
3. Clear browser cache

### Module not found errors

Try reinstalling dependencies:
```bash
rm -rf node_modules
npm install
```

## Project Structure

```
medical-article-platform/
└── frontend/
    ├── src/
    │   ├── components/        # Vue components
    │   ├── data/             # Article and comments data
    │   │   └── articleData.js  # Edit this to change content
    │   ├── App.vue           # Root component
    │   ├── main.js          # Entry point
    │   └── style.css        # Global styles
    ├── index.html           # HTML template
    ├── package.json         # Dependencies
    └── vite.config.js       # Vite configuration
```

## Deployment Options

Once you build the production version (`npm run build`), you can deploy the `dist/` folder to:

- **Netlify**: Drag and drop the `dist/` folder
- **Vercel**: Connect your git repository
- **GitHub Pages**: Upload to gh-pages branch
- **Any static hosting**: Upload `dist/` folder contents

## Questions?

For issues specific to the application code, refer to the main `README.md` file.
