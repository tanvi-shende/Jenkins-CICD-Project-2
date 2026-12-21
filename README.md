# Jenkins CI/CD Project 2

## Automated Build and Deployment using Jenkins

### Project Overview
Designed and implemented an end-to-end CI/CD pipeline to automate the build, code analysis, artifact management and deployment of a Java web application.

### Technologies Used
- AWS EC2
- Linux
- Git and GitHub
- Jenkins
- Java
- Maven
- SonarQube
- JFrog Artifactory
- Apache Tomcat

### CI/CD Workflow
GitHub → Jenkins → Maven Build → SonarQube Analysis → JFrog Artifact Upload → Tomcat Deployment

### Pipeline Stages
1. GitHub source code checkout.
2. Java and Maven environment verification.
3. Application build and WAR packaging.
4. Code quality analysis using SonarQube.
5. WAR artifact upload to JFrog Artifactory.
6. Automated deployment to Apache Tomcat.

### Infrastructure
- Jenkins Master and Agent on AWS EC2.
- SonarQube and Tomcat hosted on AWS EC2.
- JFrog Artifactory hosted on a separate AWS EC2 instance.

### Key Learning Outcomes
- Configured Jenkins Master-Agent architecture.
- Integrated multiple DevOps tools into one CI/CD workflow.
- Managed credentials securely using Jenkins Credentials.
- Automated WAR deployment through Tomcat Manager API.

### Project Result
Successfully executed an end-to-end automated CI/CD pipeline.

### Repository Contents
- `src/` – Application source code
- `pom.xml` – Maven configuration
- `Jenkinsfile` – CI/CD pipeline definition
- `.gitignore` – Git ignore rules
