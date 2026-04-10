def call() {
    sh '''
    . venv/bin/activate
    pytest --junit-xml=tests.xml test_app.py
    '''
}