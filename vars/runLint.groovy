def call(String hadolintImage) {
    gitlabCommitStatus('lint') {
        sh '''
        mkdir -p reports
        python3 -m venv venv
        . venv/bin/activate
        pip install -r requirements.txt

        flake8 main.py test_app.py services utils infrastructure | tee reports/flake8.txt

        docker run -i --rm ${hadolintImage} < Dockerfile | tee reports/hadolint.txt
        '''
    }
}