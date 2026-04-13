def call(String venvPath) {
    gitlabCommitStatus('test') {
        sh """
        mkdir -p reports
        . ${venvPath}/bin/activate
        pytest --junit-xml=reports/tests.xml test_app.py
        """
    }
    junit 'reports/tests.xml'
}