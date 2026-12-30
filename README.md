# CMS API Automation

A beginner-friendly Java API automation project for practising Git and GitHub workflows. It uses Java 17, Maven, Rest Assured and TestNG.

## Project structure

```text
cms-api-automation
├── src
│   ├── main
│   │   └── java
│   │       └── com/cms/config/ApiConfig.java
│   └── test
│       └── java
│           └── tests
│               ├── AuthTest.java
│               ├── CustomerTest.java
│               └── CardTest.java
├── pom.xml
├── testng.xml
└── README.md
```

## Prerequisites

- JDK 17
- Maven 3.8+
- Git

## Run the starter tests

```bash
mvn clean test
```

The three TestNG classes currently contain passing starter placeholders. They do not call a real API yet. Replace the TODO sections with Rest Assured requests after confirming your CMS API endpoints, authentication method and test data.

To override the base URL when you add API requests:

```bash
mvn clean test -Dbase.url=http://localhost:8080
```

## Git practice

```bash
git status
git add .
git commit -m "Initial CMS API automation project"
git branch
git checkout -b feature/customer-api-tests
git push -u origin feature/customer-api-tests
```

Create a GitHub repository named `cms-api-automation`, then connect it to this local project:

```bash
git remote add origin https://github.com/YOUR-USERNAME/cms-api-automation.git
git branch -M main
git push -u origin main
```

Replace `YOUR-USERNAME` with your GitHub username. Do not commit passwords, access tokens or other secrets.
