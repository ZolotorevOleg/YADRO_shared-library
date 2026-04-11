def call(String targetUrl, String zapImage) {
    gitlabCommitStatus('dast') {
        sh """
            mkdir -p reports
            docker run --rm -t \
              -u \$(id -u):\$(id -g) \
              -v "\$PWD/reports:/zap/wrk" \
              ${zapImage} \
              zap-baseline.py -t ${targetUrl} -J zap-report.json -r zap-report.html || true
        """
    }
}