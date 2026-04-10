def call() {
    gitlabCommitStatus('build') {
        sh 'docker-compose build'
    }
}