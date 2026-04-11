def call(String imageName, String imageTag) {
    withCredentials([usernamePassword(
        credentialsId: 'dockerhub-creds',
        usernameVariable: 'DOCKER_USERNAME',
        passwordVariable: 'DOCKER_PASSWORD'
    )]) {
        sh """
            echo "\$DOCKER_PASSWORD" | docker login -u "\$DOCKER_USERNAME" --password-stdin
            docker tag currency-service:1.0.0 ${imageName}:${imageTag}
            docker push ${imageName}:${imageTag}
        """
    }
}