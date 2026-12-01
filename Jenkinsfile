pipeline {
    agent any
    options { skipDefaultCheckout() }
    stages {
        stage('Checkout') {
            steps {
                checkout scm
                echo 'Source code checkout completed'
            }
        }
        stage('Verify Environment') {
            steps {
                sh 'java -version'
                sh 'javac -version'
                sh 'git --version'
                sh 'mvn -version'
            }
        }
        stage('Build') {
            steps { sh 'mvn clean compile' }
        }
        stage('Test') {
            steps { sh 'mvn test' }
            post {
                always { junit 'target/surefire-reports/TEST-*.xml' }
            }
        }
        stage('Package') {
            steps {
                sh 'mvn package -DskipTests'
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }
    }
    post {
        success { echo 'CI Pipeline completed successfully!' }
        failure { echo 'CI Pipeline failed. Check logs.' }
        always { echo 'Pipeline execution finished.' }
    }
}
