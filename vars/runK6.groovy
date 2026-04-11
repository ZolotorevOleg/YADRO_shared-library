def call(String targetUrl, String k6Image) {
    gitlabCommitStatus('load-test') {
        sh """
            mkdir -p reports
            cat > reports/k6-script.js <<'EOF'
import http from 'k6/http';
import { check } from 'k6';

export const options = {
  vus: 10,
  duration: '30s',
  thresholds: {
    http_req_failed: ['rate<0.01'],
    http_req_duration: ['p(95)<500'],
  },
};

export default function () {
  const r1 = http.get('${targetUrl}/info');
  check(r1, { 'info status 200': (r) => r.status === 200 });

  const r2 = http.get('${targetUrl}/info/currency');
  check(r2, { 'currency status 200': (r) => r.status === 200 });
}
EOF
            docker run --rm \
              -v "\$PWD/reports:/work" \
              -w /work \
              ${k6Image} \
              run k6-script.js | tee reports/k6.txt
        """
    }
}