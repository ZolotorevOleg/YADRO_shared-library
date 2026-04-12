def call(String venvPath) {
    gitlabCommitStatus('precommit') {
        sh """
            mkdir -p reports
            . ${venvPath}
            pre-commit run --all-files | tee reports/precommit.txt
        """
    }
}