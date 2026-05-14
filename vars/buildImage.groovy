def call(String imageTag) {
    gitlabCommitStatus('build') {
        sh """
        pwd
        ls -la
        export IMAGE_TAG=${imageTag}
        docker-compose build currency-service
        """
    }
}