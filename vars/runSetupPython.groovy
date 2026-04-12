def call(String venvPath) {
    gitlabCommitStatus('Setup Python') {
        sh """
        python3 -m venv venv
        . ${venvPath}
        pip install -r requirements.txt
        """
    }
}