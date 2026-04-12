def call(String hadolintImage, String venvPath) {
    gitlabCommitStatus('lint') {
        sh """
        mkdir -p reports
        python3 -m venv venv
        . ${venvPath}

        flake8 main.py test_app.py services utils infrastructure | tee reports/flake8.txt

        docker run -i --rm ${hadolintImage} < Dockerfile | tee reports/hadolint.txt
        """
    }
}