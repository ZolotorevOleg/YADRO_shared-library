def call(String imageTag) {
    gitlabCommitStatus('build') {
        sh """
        export IMAGE_TAG=${imageTag}
        docker-compose build currency-service
        """
    }
}