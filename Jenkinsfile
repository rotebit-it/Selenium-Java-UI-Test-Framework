// DAY 10: CI/CD Integration - Jenkins
// Declarative pipeline mirroring the GitHub Actions workflow: checkout,
// build, run the hybrid suite headlessly, and publish Extent/Allure
// reports as Jenkins build artifacts. Set up as a Jenkins "Pipeline" job
// pointing at this repository, or paste this into a Pipeline job's script box.

pipeline {
    agent any

    tools {
        maven 'Maven-3.9'   // configure under Jenkins > Global Tool Configuration
        jdk 'JDK-11'
    }

    triggers {
        githubPush()                 // run on every push (via webhook)
        cron('H 2 * * *')            // and once nightly for full regression
    }

    parameters {
        choice(name: 'ENVIRONMENT', choices: ['qa', 'prod-smoke'], description: 'Target environment/profile')
        booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Run Chrome headless')
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/<your-org>/selenium-hybrid-framework.git'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn -B clean compile'
            }
        }

        stage('Run UI Automation Suite') {
            steps {
                sh "mvn -B test -P${params.ENVIRONMENT} -Dheadless=${params.HEADLESS}"
            }
        }

        stage('Publish Reports') {
            steps {
                junit 'target/surefire-reports/*.xml'

                publishHTML(target: [
                    reportName : 'Extent Report',
                    reportDir  : 'test-output',
                    reportFiles: 'ExtentReport.html',
                    keepAll    : true,
                    alwaysLinkToLastBuild: true
                ])

                archiveArtifacts artifacts: 'target/allure-results/**', allowEmptyArchive: true
                archiveArtifacts artifacts: 'test-output/screenshots/**', allowEmptyArchive: true
            }
        }
    }

    post {
        always {
            echo 'Pipeline finished - Extent and Allure reports published as build artifacts.'
        }
        failure {
            echo 'Build failed - check the Full Regression Suite results and failure screenshots above.'
        }
    }
}
