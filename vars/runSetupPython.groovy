def call(String venvPath) {
    gitlabCommitStatus('Setup Python') {
        sh """
        python3 -m venv ${venvPath}
        . ${venvPath}/bin/activate
        pip install -r requirements.txt
        """
    }
}