def call() {
    gitlabCommitStatus('sast') {
        sh '''
        mkdir -p reports
        echo "пока что заглушка"
        '''
    }
}