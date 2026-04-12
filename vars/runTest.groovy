def call(String venvPath) {
    gitlabCommitStatus('test') {
        sh """
        . ${venvPath}
        pytest --junit-xml=reports/tests.xml test_app.py
        """
    }
}