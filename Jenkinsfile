pipeline {
    agent { label 'PC' }
    parameters {
        choice(name: 'BROWSER', choices: ['chrome', 'firefox', 'edge'], description: 'Browser')
    }
    stages {
        stage('Execute Tests') {
            steps {
                bat "mvn clean test -DbrowserName=${params.BROWSER}"
            }
        }
    }
    post {
        always {
            allure results: [[path: 'target/allure-results']]
        }
        success {
            echo 'Build succeeded! Chuck Norris approves.'
        }
        failure {
            echo 'Test failures detected. Inspect Allure report.'
        }
    }
}