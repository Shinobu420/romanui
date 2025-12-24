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

        stage('Push to Registry') {
            steps {
                script {
                    docker.withRegistry('http://devops0303.intern.mi.hs-rm.de:3000', env.FORGEJO_CREDENTIALS) {
                        sh "docker tag ${JOB_BASE_NAME}:latest devops0303.intern.mi.hs-rm.de:3000/devops/${JOB_BASE_NAME}:latest"
                        docker.image("devops0303.intern.mi.hs-rm.de:3000/devops/${JOB_BASE_NAME}:latest").push()
                    }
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