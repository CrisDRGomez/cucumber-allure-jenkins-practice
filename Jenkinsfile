pipeline {
    agent { label 'PC' }
    parameters {
        choice(name: 'BROWSER', choices: ['chrome', 'firefox', 'edge'], description: 'Browser')
    }
    stages {
        stage('Start Selenium Grid') {
            steps {
                // Por si un build anterior dejó el contenedor vivo
                bat 'docker rm -f selenium-grid || exit 0'
                bat "docker run -d --name selenium-grid -p 4444:4444 --shm-size=2g selenium/standalone-${params.BROWSER}"
            }
        }
        stage('Wait for Grid') {
            steps {
                timeout(time: 2, unit: 'MINUTES') {
                    waitUntil {
                        script {
                            def status = powershell(returnStatus: true, script: '''
                                try {
                                    $r = Invoke-RestMethod http://localhost:4444/status
                                    if ($r.value.ready) { exit 0 } else { exit 1 }
                                } catch { exit 1 }
                            ''')
                            return status == 0
                        }
                    }
                }
            }
        }
        stage('Execute Tests') {
            steps {
                bat "mvn clean test -DbrowserName=${params.BROWSER}"
            }
        }
    }
    post {
        always {
            allure results: [[path: 'target/allure-results']]
            bat 'docker rm -f selenium-grid || exit 0'
        }
        success {
            echo 'Build succeeded! Chuck Norris approves.'
        }
        failure {
            echo 'Test failures detected. Inspect Allure report.'
        }
    }
}