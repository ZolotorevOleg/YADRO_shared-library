def call(String venvPath) {
    gitlabCommitStatus('test') {
        sh """
        . ${venvPath}/bin/activate
        pytest --junit-xml=reports/tests.xml test_app.py
        """
    }
}