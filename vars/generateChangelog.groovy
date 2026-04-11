def call() {
    gitlabCommitStatus('changelog') {
        sh '''
            mkdir -p reports
            git log --pretty=format:"- %h %s" -n 20 > reports/changelog.md
        '''
    }
}