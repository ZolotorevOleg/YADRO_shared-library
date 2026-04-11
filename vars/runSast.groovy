def call() {
    gitlabCommitStatus('sast') {
        sh '''
            mkdir -p reports
            python3 -m venv venv
            . venv/bin/activate
            pip install bandit
            bandit -r . -x test_app.py,venv,reports \
              -f json -o reports/bandit.json || true
            bandit -r . -x test_app.py,venv,reports \
              -f txt -o reports/bandit.txt || true
        '''
    }
}