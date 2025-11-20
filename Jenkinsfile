pipeline {
    agent any

    tools {
        maven 'Maven'
        jdk 'JDK17'
    }

    // Schedule to run every hour
    triggers {
        cron('0 * * * *')  // Every hour at minute 0
    }

    stages {
        stage('Checkout') {
            steps {
                echo '📥 Checking out code...'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo '🔨 Building project...'
                bat 'mvn clean compile'
            }
        }

        stage('Run Speed Test') {
            steps {
                echo '⚡ Running internet speed test...'
                catchError(buildResult: 'UNSTABLE', stageResult: 'FAILURE') {
                    bat 'mvn test'
                }
            }
        }

        stage('Check Speed Threshold') {
            steps {
                echo '📊 Analyzing speed test results...'
                script {
                    // Parse test results and check if speed is below threshold
                    def testResults = readFile('target/surefire-reports/testng-results.xml')
                //    def testResults = readFile('test-output/testng-results.xml')
                    if (testResults.contains('FAILED')) {
                        currentBuild.result = 'UNSTABLE'
                        echo '⚠️ Speed is below threshold!'
                    } else {
                        echo '✅ Speed meets requirements'
                    }
                }
            }
        }
    }

    post {
        always {
            echo '📊 Publishing test reports...'

            // Publish TestNG results
            junit allowEmptyResults: true, testResults: '**/target/surefire-reports/*.xml'

            // Archive screenshots
            archiveArtifacts artifacts: 'test-output/screenshots/**/*.png', allowEmptyArchive: true

            // Archive test reports
            archiveArtifacts artifacts: 'test-output/**/*', allowEmptyArchive: true
        }

        success {
            echo '✅ Speed test completed successfully!'
        }

        failure {
            echo '❌ Speed test failed!'
        }

        unstable {
            echo '⚠️ Speed is below acceptable threshold'
            // Add email notification here if needed
        }
    }
}