package com.taalpe.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    
    @GetMapping("/hello")
    public String hello() {
        return "Welcome to TaalPe - ताल पे! 🎵";
    }

    @GetMapping("/")
    public String home() {
        return """
            <!DOCTYPE html>
            <html>
            <head>
                <title>TaalPe - Video Platform API</title>
                <style>
                    body {
                        font-family: Arial, sans-serif;
                        max-width: 800px;
                        margin: 50px auto;
                        padding: 20px;
                        background-color: #f5f5f5;
                    }
                    .container {
                        background: white;
                        padding: 30px;
                        border-radius: 10px;
                        box-shadow: 0 2px 10px rgba(0,0,0,0.1);
                    }
                    h1 {
                        color: #333;
                        text-align: center;
                        margin-bottom: 30px;
                    }
                    .link-section {
                        margin: 20px 0;
                        padding: 15px;
                        border: 1px solid #ddd;
                        border-radius: 5px;
                    }
                    .link-section h3 {
                        margin-top: 0;
                        color: #555;
                    }
                    a {
                        color: #007bff;
                        text-decoration: none;
                        font-weight: bold;
                    }
                    a:hover {
                        text-decoration: underline;
                    }
                    .api-info {
                        background-color: #e7f3ff;
                        padding: 15px;
                        border-radius: 5px;
                        margin: 20px 0;
                    }
                    .status {
                        color: #28a745;
                        font-weight: bold;
                    }
                </style>
            </head>
            <body>
                <div class="container">
                    <h1>🎬 TaalPe Video Platform</h1>
                    
                    <div class="api-info">
                        <p><span class="status">✅ API Status: Running</span></p>
                        <p>Welcome to TaalPe Backend API! The application is successfully running.</p>
                    </div>

                    <div class="link-section">
                        <h3>📚 API Documentation</h3>
                        <p>Explore and test the API endpoints using Swagger UI:</p>
                        <p><a href="/taalpe/swagger-ui/index.html" target="_blank">Open Swagger UI</a></p>
                    </div>

                    <div class="link-section">
                        <h3>🗄️ Database Console</h3>
                        <p>Access the H2 in-memory database console:</p>
                        <p><a href="/taalpe/h2-console" target="_blank">Open H2 Console</a></p>
                        <p><small>
                            <strong>Connection Settings:</strong><br>
                            JDBC URL: jdbc:h2:mem:taalpe_db<br>
                            User Name: sa<br>
                            Password: (leave empty)
                        </small></p>
                    </div>

                    <div class="link-section">
                        <h3>🔧 API Endpoints</h3>
                        <p>Main API endpoints available:</p>
                        <ul>
                            <li><strong>Users:</strong> <a href="/taalpe/api/v1/users" target="_blank">/api/v1/users</a></li>
                            <li><strong>Videos:</strong> <a href="/taalpe/api/v1/videos" target="_blank">/api/v1/videos</a></li>
                        </ul>
                    </div>

                    <div class="link-section">
                        <h3>🔒 Authentication</h3>
                        <p><span style="color: #ffc107;">⚠️ Authentication is currently DISABLED for testing</span></p>
                        <p>All endpoints are accessible without authentication.</p>
                    </div>
                </div>
            </body>
            </html>
            """;
    }
}
