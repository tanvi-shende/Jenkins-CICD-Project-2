
pipeline {
    agent {
        label 'jenkins-agent'
    }

    environment {
        JAVA_HOME = '/usr/lib/jvm/java-21-amazon-corretto.x86_64'
        PATH = "${JAVA_HOME}/bin:${env.PATH}"
    }

    stages {
        stage('GitHub Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/tanvi-shende/Jenkins-CICD-Project-2.git'
            }
        }

        stage('Java and Maven Verification') {
            steps {
                sh '''
                    java -version
                    mvn -version
                    javac -version
                '''
            }
        }

        stage('Maven Build') {
            steps {
                sh 'mvn clean package'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube-server') {
                    sh '''
                        mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.2.0.4988:sonar \
                        -Dsonar.projectKey=DevOps-Project-2DevOps-Project-2 \
                        -Dsonar.projectName=DevOps-Project-2
                    '''
                }
            }
        }

        stage('JFrog Artifact Upload') {
            steps {
                withCredentials([
                    usernamePassword(
                        credentialsId: 'jfrog-credentials',
                        usernameVariable: 'JFROG_USERNAME',
                        passwordVariable: 'JFROG_PASSWORD'
                    )
                ]) {
                    sh '''
                        curl --fail --silent --show-error \
                        --user "$JFROG_USERNAME:$JFROG_PASSWORD" \
                        --upload-file target/jenkins-cicd-project-2.war \
                        http://172.31.32.75:8081/artifactory/maven-devops-local/com/devops/jenkins-cicd-project-2/1.0-SNAPSHOT/jenkins-cicd-project-2-1.0-SNAPSHOT.war
                    '''
                }
            }
        }

        stage('Tomcat Deployment') {
            steps {
                withCredentials([
                    usernamePassword(
                        credentialsId: 'tomcat-credentials',
                        usernameVariable: 'TOMCAT_USERNAME',
                        passwordVariable: 'TOMCAT_PASSWORD'
                    )
                ]) {
                    sh '''
                        curl --fail --silent --show-error \
                        --user "$TOMCAT_USERNAME:$TOMCAT_PASSWORD" \
                        --upload-file target/jenkins-cicd-project-2.war \
                        "http://172.31.32.178:8080/manager/text/deploy?path=/jenkins-cicd-project-2&update=true"
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'Project 2 CI/CD pipeline completed successfully!'
        }

        failure {
            echo 'Project 2 CI/CD pipeline failed. Check Console Output.'
        }
    }
}
