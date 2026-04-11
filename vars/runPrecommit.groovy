def call() {
    gitlabCommitStatus('precommit') {
        sh '''
            mkdir -p reports
            python3 -m venv venv
            . venv/bin/activate
            pip install pre-commit detect-secrets
            pre-commit run --all-files | tee reports/precommit.txt
        '''
    }
}