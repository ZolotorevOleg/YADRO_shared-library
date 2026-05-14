def call(String imageTag) {
    gitlabCommitStatus('build') {
        checkout scm
        withCredentials([
            string(credentialsId: 'AUTHOR', variable: 'AUTHOR'),
            string(credentialsId: 'VERSION', variable: 'VERSION'),
            string(credentialsId: 'PORT', variable: 'PORT')
        ]) {
            sh """
            cat > .env <<EOF
VERSION=$VERSION
AUTHOR=$AUTHOR
PORT=$PORT
EOF
            export IMAGE_TAG=${imageTag}
            docker compose build currency-service
        """
        }
    }
}