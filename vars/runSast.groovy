def call(String venvPath) {
    gitlabCommitStatus('sast') {
        sh """
            mkdir -p reports
            . ${venvPath}/bin/activate
            bandit -r main.py services utils infrastructure \
            -f json -o reports/bandit.json || true
            bandit -r main.py services utils infrastructure \
            -f txt -o reports/bandit.txt || true
        """
    }
}