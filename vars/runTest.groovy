def call() {
    gitlabCommitStatus('test') {
        sh '''
        . venv/bin/activate
        pytest --junit-xml=reports/tests.xml test_app.py
        '''
    }
}