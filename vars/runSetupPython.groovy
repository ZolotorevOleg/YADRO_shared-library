def call(String envName, String venvPath) {
    sh """
    echo "Setting up Python environment for ${envName}"

    python3 -m venv venv
    . ${venvPath}
    pip install -r requirements.txt
    """
}