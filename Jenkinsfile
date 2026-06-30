pipeline {
    agent any

    triggers {
        cron('H/5 * * * *')
    }

    environment {
        DOCKER_HUB_USER = 'haravinashivaprasad1'
        IMAGE_NAME = 'devops-cie2-q2'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build Artifact') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Docker Build') {
            steps {
                sh "docker build -t ${DOCKER_HUB_USER}/${IMAGE_NAME}:latest ."
            }
        }

        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'docker-hub-credentials',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_PASS'
                )]) {
                    sh 'docker login -u ${DOCKER_USER} -p ${DOCKER_PASS}'
                    sh "docker push ${DOCKER_HUB_USER}/${IMAGE_NAME}:latest"
                }
            }
        }

        stage('Deploy to Docker Swarm') {
            steps {
                sh 'docker swarm init 2>/dev/null || true'
                sh 'docker stack deploy -c swarm-stack.yaml devops-stack --with-registry-auth'
            }
        }
    }
}
