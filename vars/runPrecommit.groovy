def call(String venvPath) {
    gitlabCommitStatus('precommit') {
        sh """
            mkdir -p reports
            . ${venvPath}/bin/activate
            pre-commit run --all-files | tee reports/precommit.txt
        """
    }
}