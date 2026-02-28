pipeline {
    agent any
    stages {
        stage('Checkout') {
            steps { git 'https://github.com/yourrepo.git' }
        }
        stage('Build & Test') {
            steps { sh 'mvn clean test' }
        }
        stage('Archive Reports') {
            steps { archiveArtifacts artifacts: 'reports/**' }
        }
    }
}