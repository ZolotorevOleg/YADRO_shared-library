def call() {
    gitlabCommitStatus('sast') {
        sh '''
            mkdir -p reports
            python3 -m venv venv
            . venv/bin/activate
            pip install bandit
            bandit -r main.py services utils infrastructure \
            -f json -o reports/bandit.json || true
            bandit -r main.py services utils infrastructure \
            -f txt -o reports/bandit.txt || true
        '''
    }
}