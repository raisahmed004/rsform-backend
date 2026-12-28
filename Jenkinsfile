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
        echo "Skipping DB-dependent contextLoads test in Jenkins container"
        // Baad mein H2 in-memory DB ya Testcontainers add karne ke baad enable karenge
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
                echo "Ready to push ${IMAGE_NAME}:${IMAGE_TAG} (Jenkins credentials add karne ke baad uncomment karenge)"
                // withCredentials([usernamePassword(credentialsId: 'dockerhub-creds', usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
                //     sh 'echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin'
                //     sh "docker push ${IMAGE_NAME}:${IMAGE_TAG}"
                // }
            }
        }

        stage('Deploy') {
            steps {
                echo "Safe mode: Running Kubernetes app/DB ko abhi touch nahi kar rahe."
                // sh "kubectl set image deployment/rsform-api rsform-api=${IMAGE_NAME}:${IMAGE_TAG} -n dev"
            }
        }
    }

    post {
        success {
            echo "Pipeline successful! Image built: ${IMAGE_NAME}:${IMAGE_TAG}"
        }
        failure {
            echo "Pipeline failed! Console logs check karo."
        }
    }
}
