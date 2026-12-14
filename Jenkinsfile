
pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven'
    }

    stages {

        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/vvce24cseaiml0104-web/employeemanagementSystem.git'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    bat '''
                    mvn org.sonarsource.scanner.maven:sonar-maven-plugin:3.11.0.3922:sonar ^
                    -Dsonar.projectKey=EmployeeManagementSystem ^
                    -Dsonar.projectName=EmployeeManagementSystem
                    '''
                }
            }
        }

        stage('Package') {
            steps {
                bat 'mvn package -DskipTests'
            }
        }

        stage('Docker Build') {
            steps {
                bat '''
                set "PATH=C:\\Users\\Madhu Priya\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin;%PATH%"
                docker --version
                docker build -t employee-management-system:latest .
                '''
            }
        }
    }
}
