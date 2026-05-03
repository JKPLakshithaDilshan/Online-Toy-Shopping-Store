# Online Shopping Store

A lightweight and efficient e-commerce platform built using **Java Servlets** and **JSP**. This project demonstrates a complete shopping ecosystem with multi-role access control and a custom file-based database system, making it easy to deploy without complex database configurations.

## 🚀 Features

### 👤 Customer Features
- **Product Discovery:** Browse a wide range of products on the homepage.
- **Detailed Views:** Access comprehensive product information and specifications.
- **Account Management:** Secure user registration and login functionality.
- **User Dashboard:** Manage profile and personal shopping data.

### 🏪 Seller Features
- **Seller Portal:** Dedicated login for sellers to manage their business.
- **Product Management:** Add, update, and manage product listings.

### 🛡️ Admin Features
- **Centralized Dashboard:** Overview of the entire system performance.
- **Seller Management:** Approve and manage seller accounts.
- **Secure Access:** Protected administrative interface.

## 🛠️ Technology Stack
- **Backend:** Java Servlets
- **Frontend:** JSP, HTML5, CSS3, JavaScript
- **Data Storage:** Custom File-based Database (`util.FileDatabase`)
- **Server:** Apache Tomcat (v9.0 or higher recommended)
- **IDE:** IntelliJ IDEA / Eclipse

## 📂 Project Structure
- `src/main/java`: Core logic including Servlets, Models, and Services.
- `src/main/webapp`: JSP files and frontend assets (CSS, JS, Images).
    - `/admin`: Administrative interface.
    - `/client`: Customer-facing storefront.
    - `/seller`: Seller-specific management tools.
- `data/`: Local storage for the file-based database.

## ⚙️ Setup Instructions

### Prerequisites
- **JDK 8 or higher** installed.
- **Apache Tomcat** (v9.0+) configured.
- An IDE like **IntelliJ IDEA** or **Eclipse**.

### Installation Steps
1. **Clone the repository:**
   ```bash
   git clone https://github.com/JKPLakshithaDilshan/Online-Shopping-Store-Servlet.git
   ```
2. **Configure the Data Path:**
   Open `src/main/java/util/FileDatabase.java` and update the `DATA_DIR` constant to point to your local `data/` directory.
   ```java
   private static final String DATA_DIR = "C:/path/to/your/project/data/";
   ```
3. **Deploy to Tomcat:**
   - Open the project in your IDE.
   - Configure the Tomcat Server and add the project as a deployment artifact.
   - Start the server.
4. **Access the Application:**
   - Customer Portal: `http://localhost:8080/Online-Shopping-Store/`
   - Admin Login: `http://localhost:8080/Online-Shopping-Store/admin/AdminLogin.jsp`
