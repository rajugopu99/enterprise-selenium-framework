pipeline {

    agent any

    options {
        timestamps()
        buildDiscarder(logRotator(numToKeepStr: '15'))
    }

    parameters {
        choice(name: 'BROWSER', choices: ['chrome','edge'], description: 'Select Browser')
        string(name: 'TAGS', defaultValue: '@smoke', description: 'Cucumber Tags')
        booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Headless Mode')
    }

    tools {
        maven 'Maven-3.9'
        jdk 'JDK-17'
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Execute Tests') {
            steps {
                bat "mvn test -Dbrowser=%BROWSER% -Dcucumber.filter.tags=%TAGS% -Dheadless=%HEADLESS%"
            }
        }

        stage('Archive Reports') {
            steps {
                archiveArtifacts artifacts: 'reports/**', allowEmptyArchive: true
            }
        }

        stage('Publish Report') {
            steps {
                publishHTML(target: [
                    reportDir: 'reports',
                    reportFiles: 'cucumber.html',
                    reportName: 'Automation Report'
                ])
            }
        }
    }

    post {
        always {
            junit 'target/surefire-reports/*.xml'
        }
        failure {
            echo 'Build Failed'
        }
    }
}