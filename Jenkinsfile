pipeline {
    agent any

    environment {
        IMAGE_NAME = "raisahmed/rsform-backend"
        IMAGE_TAG  = "v${BUILD_NUMBER}"
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main',
                    credentialsId: 'github-creds',
                    url: 'https://github.com/raisahmed004/rsform-backend.git'
            }
        }

        stage('Build') {
            steps {
                sh 'chmod +x ./mvnw && ./mvnw clean package -DskipTests'
            }
        }

        stage('Test') {
            steps {
                echo "Skipping DB-dependent contextLoads test until H2/test profile is configured"
                // sh './mvnw test'
            }
        }

        stage('Docker Build') {
            steps {
                sh "docker build -t ${IMAGE_NAME}:${IMAGE_TAG} ."
            }
        }

        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-creds',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_PASS'
                )]) {
                    sh 'echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin'
                    sh "docker push ${IMAGE_NAME}:${IMAGE_TAG}"
                }
            }
        }

        stage('Deploy') {
            steps {
                withCredentials([file(credentialsId: 'kubeconfig-creds', variable: 'KUBECONFIG')]) {
                    sh "kubectl set image deployment/rsform-api-deployment rsform-api=${IMAGE_NAME}:${IMAGE_TAG} -n dev"
                    sh "kubectl rollout status deployment/rsform-api-deployment -n dev --timeout=180s"
                }
            }
        }
    }

    post {
        success {
            echo "Pipeline successful! Image pushed: ${IMAGE_NAME}:${IMAGE_TAG}"
        }
        failure {
            echo "Pipeline failed! Console logs check karo."
        }
    }
}
