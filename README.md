# ContentMonetize: RBAC Subscription System

A full-stack web application designed to manage and monetize digital content using a tier-based subscription model. This project demonstrates secure user authentication, Role-Based Access Control (RBAC), and real-time payment processing to grant users access to premium financial data.

## 🚀 Features

* **Role-Based Access Control (RBAC):** Distinct access levels for standard registered users (`ROLE_USER`) and paid subscribers (`ROLE_SUBSCRIBER`).
* **Secure Authentication:** Robust user registration and login system utilizing Spring Security with BCrypt password hashing.
* **Payment Gateway Integration:** Fully integrated with the Stripe API to handle secure mock subscription checkouts.
* **Automated Privilege Escalation:** Users are automatically upgraded to "Subscriber" status in the database immediately upon successful payment validation.
* **Dynamic Content Rendering:** Server-side rendering using JSP and JSTL to conditionally display free vs. premium articles based on the active user's session rights.
* **Responsive UI:** Clean, modern, and custom-styled frontend using pure CSS.

## 🛠️ Tech Stack

* **Backend:** Java 17, Spring Boot 3, Spring MVC, Spring Security
* **Database:** MySQL, Spring Data JPA, Hibernate (ORM)
* **Frontend:** JSP (JavaServer Pages), JSTL, HTML5, Custom CSS3
* **Integrations:** Stripe Java SDK
* **Build Tool:** Maven

## ⚙️ Local Setup & Installation

### Prerequisites

* Java Development Kit (JDK) 17 or higher
* MySQL Server (e.g., via XAMPP)
* Maven

### 1. Database Setup

Ensure your MySQL server is running and create a new database:

```sql
CREATE DATABASE financial_data_db;
```

### 2. Clone the Repository

```bash
git clone https://github.com/yczdev/financial-content-paywall.git
cd financial-content-paywall
```

### 3. Configure Application Properties

Open `src/main/resources/application.properties` and configure your local environment variables:

```properties
# MySQL Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/financial_data_db
spring.datasource.username=root
spring.datasource.password=your_mysql_password

# Stripe Configuration
stripe.secret.key=your_stripe_test_secret_key
```

### 4. Run the Application

You can run the application directly from your IDE (like IntelliJ or Eclipse) by executing the `FinancialDataPaywallApplication.java` file, or via the terminal using Maven:

```bash
./mvnw spring-boot:run
```

### 5. Access the Platform

Navigate to `http://localhost:8080` in your web browser.

---

## 📝 Usage Guide

**Explore:** Browse the homepage to view publicly available financial articles.

**Register:** Create a new user account via the registration portal.

**Paywall Block:** Attempt to access "Premium Content" to see the Spring Security authorization block in action.

**Subscribe:** Click "Subscribe Now" and use the Stripe test card (`4242 4242 4242 4242`) to complete a mock checkout.

**Unlock:** Return to the premium section to view exclusive content automatically unlocked by your new subscriber role.
