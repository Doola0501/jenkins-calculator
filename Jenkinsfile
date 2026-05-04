pipeline {
    agent any

    tools {
        maven 'Maven-3.9'
        jdk   'JDK-25'
    }

    environment {
        REPO_URL = 'https://github.com/Doola0501/jenkins-calculator.git'
    }

    stages {

        stage('Clone Repository') {
            steps {
                echo '>>> Cloning repository from GitHub...'
                git branch: 'main', url: "${REPO_URL}"
            }
        }

        stage('Build') {
            steps {
                echo '>>> Compiling source code with Maven...'
                bat 'mvn clean compile -B'
            }
        }

        stage('Run Unit Tests') {
            steps {
                echo '>>> Running JUnit 5 unit tests...'
                bat 'mvn test -B'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

    }

    post {
        success {
            echo 'All stages passed – pipeline completed successfully!'
        }
        failure {
            echo 'Pipeline failed. Check the Test Results tab for details.'
        }
    }
}