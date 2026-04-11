def call(String imageName, String trivyImage) {
    gitlabCommitStatus('sca-image') {
        sh """
            mkdir -p reports
            docker run --rm \
              -v /var/run/docker.sock:/var/run/docker.sock \
              -v "\$PWD/reports:/reports" \
              ${trivyImage} image \
              --severity HIGH,CRITICAL \
              --ignore-unfixed \
              --format json \
              --output /reports/trivy-image.json \
              --exit-code 1 \
              ${imageName} || true
        """
    }
}