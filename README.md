# TaalPe - Indian Short Video Platform 🎵

TaalPe (ताल पे) is a Spring Boot backend application for a TikTok-like short video platform tailored for Indian audiences.

## Features

### Core Features
- User registration and authentication (JWT)
- Video upload and streaming (AWS S3)
- Video feed with recommendations
- Like, comment, and share functionality
- User following/followers system
- Real-time notifications (AWS SNS)

### AWS Services Integration
- **S3**: Video and thumbnail storage
- **RDS**: User and video metadata
- **DynamoDB**: Analytics and recommendations
- **SNS**: Push notifications
- **SQS**: Video processing queue
- **ElastiCache**: Caching for better performance
- **CloudWatch**: Monitoring and logging

## Project Structure

```
src/main/java/com/taalpe/
├── TaalPeApplication.java          # Main application class
├── controller/                     # REST controllers
│   ├── UserController.java
│   ├── VideoController.java
│   └── FeedController.java
├── model/                         # JPA entities
│   ├── User.java
│   ├── Video.java
│   ├── Like.java
│   └── Comment.java
├── service/                       # Business logic
│   ├── UserService.java
│   ├── VideoUploadService.java
│   └── NotificationService.java
├── repository/                    # Data access layer
├── config/                       # Configuration classes
└── security/                     # Security configurations
```

## Prerequisites

- Java 17+
- Maven 3.6+
- MySQL 8.0+
- AWS Account with configured credentials

## Getting Started

1. **Clone and setup**
   ```bash
   git clone <repository>
   cd taalpe-backend
   ```

2. **Configure AWS credentials**
   ```bash
   aws configure
   # OR set environment variables:
   # AWS_ACCESS_KEY_ID=your_access_key
   # AWS_SECRET_ACCESS_KEY=your_secret_key
   # AWS_DEFAULT_REGION=ap-south-1
   ```

3. **Update application.properties**
   - Database connection details
   - AWS S3 bucket names
   - JWT secret key

4. **Build and run**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

## API Endpoints

### Authentication
- POST `/taalpe/api/v1/auth/register` - User registration
- POST `/taalpe/api/v1/auth/login` - User login

### Users
- GET `/taalpe/api/v1/users/profile` - Get user profile
- PUT `/taalpe/api/v1/users/profile` - Update profile
- POST `/taalpe/api/v1/users/follow/{userId}` - Follow user

### Videos
- POST `/taalpe/api/v1/videos/upload` - Upload video
- GET `/taalpe/api/v1/videos/feed` - Get video feed
- POST `/taalpe/api/v1/videos/{id}/like` - Like video
- POST `/taalpe/api/v1/videos/{id}/comment` - Comment on video

## AWS Setup Required

1. **S3 Buckets**: Create buckets for videos, thumbnails, and profile pictures
2. **RDS Instance**: MySQL database for application data
3. **SNS Topic**: For push notifications
4. **SQS Queue**: For video processing tasks
5. **IAM Roles**: Proper permissions for S3, SNS, SQS access

## Contributing

1. Fork the repository
2. Create feature branch
3. Commit changes
4. Push to branch
5. Create Pull Request

## License

This project is for educational purposes.
