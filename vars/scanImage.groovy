def call(String imageRef) {
    sh """
        mkdir -p reports
        trivy image \
          --severity HIGH,CRITICAL \
          --ignore-unfixed \
          --format json \
          --output reports/trivy-image.json \
          --exit-code 1 \
          ${imageRef}
    """
}