pipeline {
    agent any
    environment {
        FORGEJO_CREDENTIALS = 'devops' 
    }

    stages {
        stage('Build (Jar)') {
            steps {
                echo 'Building Jar...'
                sh 'chmod +x ./gradlew'
                sh './gradlew clean build'
            }
        }
        stage('Build Docker Image') {
            steps {
                echo 'Building Docker Image using bootBuildImage...'
                sh './gradlew bootBuildImage --imageName=${JOB_BASE_NAME}'
            }
        }

        stage('Publish') {
            steps {
                echo 'Publishing to Forgejo Package Registry...'
                withCredentials([usernamePassword(credentialsId: env.FORGEJO_CREDENTIALS, 
                                                  usernameVariable: 'PUBLISH_USER', 
                                                  passwordVariable: 'PUBLISH_PASS')]) {
                    sh "./gradlew publish -PforgejoUser=${PUBLISH_USER} -PforgejoPassword=${PUBLISH_PASS}"
                }
            }
        }
    }
}