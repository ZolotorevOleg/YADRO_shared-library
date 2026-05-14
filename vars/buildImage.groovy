def call(String imageTag) {
    gitlabCommitStatus('build') {
        sh """
        checkout scm
        export IMAGE_TAG=${imageTag}
        docker-compose build currency-service
        """
    }
}