def call(String imageTag) {
    gitlabCommitStatus('build') {
        checkout scm
        sh """
        export IMAGE_TAG=${imageTag}
        docker-compose build currency-service
        """
    }
}