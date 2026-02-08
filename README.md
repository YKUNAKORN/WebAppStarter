# WebApp Starter

A ready-to-use web application template with user authentication and modern tools.

## What is This?

This project is a **starter template** for building web applications. It includes everything you need to start a new project quickly:

- User login and registration system
- Database ready to use
- Modern frontend design
- Docker support for easy setup

## Technology Stack

### Backend (Server)
- **Java 17** - Programming language
- **Spring Boot 3.2.1** - Framework for building the server
- **PostgreSQL 15** - Database for storing information
- **JWT** - Secure user authentication

### Frontend (User Interface)
- **React 18** - Modern JavaScript library
- **TypeScript** - JavaScript with better error checking
- **Vite** - Fast development tool
- **Tailwind CSS** - Easy styling framework

### Tools
- **Docker** - Runs everything in containers (easy setup)
- **Maven** - Builds the backend code
- **npm** - Manages frontend packages

## Features

**User Authentication**
- Register new users
- Login with email and password
- Secure password storage
- JWT token system

**Database Ready**
- Automatic setup with Docker
- Sample data included
- Easy to add more tables

**Modern Design**
- Clean user interface
- Works on mobile and desktop
- Fast and responsive

**Development Tools**
- Hot reload (see changes instantly)
- Docker support (no complex setup)
- Good code organization

## Quick Start

### Requirements

Before you start, install these programs:

- [Docker Desktop](https://www.docker.com/products/docker-desktop) (for containers)
- [Java 17](https://adoptium.net/) (for backend development)
- [Node.js 18+](https://nodejs.org/) (for frontend development)
- [Git](https://git-scm.com/) (for version control)

### Setup Steps

#### 1. Download the Project

```bash
git clone <your-repository-url>
cd WebAppStarter
```

#### 2. Setup Environment Variables

```bash
# Copy the example file
cp .env.example .env

# Edit the file and change passwords
notepad .env  # Windows
nano .env     # Linux/Mac
```

**Important**: Change these values in `.env`:
- `POSTGRES_PASSWORD` - Your database password
- `JWT_SECRET` - A long random text (64+ characters)
- `PGADMIN_DEFAULT_PASSWORD` - Password for database admin tool

#### 3. Start with Docker (Easiest Way)

```bash
# Start all services
docker-compose up -d

# Check if everything is running
docker-compose ps
```

Wait for 1-2 minutes for everything to start.

#### 4. Access the Application

- **Frontend**: http://localhost:3000
- **Backend API**: http://localhost:8080
- **Database Admin**: http://localhost:5050

### Test User Accounts

After Docker starts, you can login with these test accounts:

| Email | Password | Role |
|-------|----------|------|
| admin@webapp.com | password123 | Admin |
| user@webapp.com | password123 | User |

**Note**: Change these passwords in production!

## Development Mode

### Run Backend (Without Docker)

```bash
# Go to backend folder
cd backend

# Install dependencies and run
./mvnw spring-boot:run

# Backend runs at http://localhost:8080
```

### Run Frontend (Without Docker)

```bash
# Go to frontend folder
cd frontend

# Install packages
npm install

# Start development server
npm run dev

# Frontend runs at http://localhost:5173
```

## Project Structure

```
WebAppStarter/
├── backend/              # Java Spring Boot server
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/    # Java code files
│   │   │   └── resources/  # Configuration files
│   └── pom.xml          # Maven configuration
│
├── frontend/            # React TypeScript app
│   ├── src/
│   │   ├── components/  # UI components
│   │   ├── pages/       # Page components
│   │   └── services/    # API calls
│   └── package.json     # npm configuration
│
├── database/            # Database setup
│   └── init/           # Auto-setup scripts
│
├── docker-compose.yml   # Docker configuration
├── .env.example        # Environment template
└── README.md           # This file
```

## API Documentation

### Authentication Endpoints

**Register New User**
```
POST http://localhost:8080/api/auth/register
Content-Type: application/json

{
  "email": "user@example.com",
  "password": "password123",
  "fullName": "John Doe"
}
```

**Login**
```
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "email": "user@example.com",
  "password": "password123"
}
```

**Get Current User**
```
GET http://localhost:8080/api/auth/me
Authorization: Bearer <your-token>
```

## Useful Commands

### Docker Commands

```bash
# Start services
docker-compose up -d

# Stop services
docker-compose down

# View logs
docker-compose logs -f

# Restart a service
docker-compose restart backend

# Remove everything (including database data)
docker-compose down -v
```

### Database Commands

```bash
# Connect to database
docker exec -it webapp_db psql -U postgres -d webapp_starter

# Inside database:
\dt              # List tables
\d users         # Show table structure
SELECT * FROM users;  # View all users
\q               # Exit
```

## Documentation

For more detailed information, see these guides:

- [SECURITY.md](SECURITY.md) - Security best practices
- [DOCKER_GUIDE.md](DOCKER_GUIDE.md) - Complete Docker setup guide
- [DATABASE_INITIALIZATION.md](database/DATABASE_INITIALIZATION.md) - Database setup
- [PRE_COMMIT_CHECKLIST.md](PRE_COMMIT_CHECKLIST.md) - Before pushing to Git
- [GIT_SETUP_GUIDE.md](GIT_SETUP_GUIDE.md) - Git repository setup

## Common Problems

### Problem: Port already in use

**Solution**: Change ports in `.env` file:
```env
BACKEND_PORT=8081
FRONTEND_PORT=3001
DATABASE_PORT=5433
```

### Problem: Database connection failed

**Solution**: Wait 30 seconds after starting Docker, then restart backend:
```bash
docker-compose restart backend
```

### Problem: Frontend can't connect to backend

**Solution**: Check CORS settings in backend and API URL in frontend `.env`:
```env
VITE_API_URL=http://localhost:8080/api
```

## Security Notes

**Important for Production:**

1. Change all default passwords
2. Use strong JWT secret (64+ characters)
3. Enable HTTPS
4. Set `SPRING_JPA_HIBERNATE_DDL_AUTO=validate`
5. Never commit `.env` file to Git
6. Use environment variables for all secrets

## Contributing

1. Create a new branch for your feature
2. Make your changes
3. Test everything works
4. Create a pull request

## License

This project is open source. You can use it for your own projects.

## Support

If you have questions:

1. Check the documentation files
2. Look at the code comments
3. Search for similar issues
4. Create a new issue with details

## What's Next?

After setting up, you can:

- Add more pages to the frontend
- Create new API endpoints in the backend
- Add more database tables
- Customize the design
- Add new features like:
  - Password reset
  - Email verification
  - User profiles
  - File uploads
  - And more!

---

**Happy coding!**
