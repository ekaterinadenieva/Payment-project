import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
    scenarios: {
        write: {
            executor: 'constant-arrival-rate',
            rate: 200,
            timeUnit: '1s',
            duration: '30s',
            preAllocatedVUs: 50,
            maxVUs: 200,
            exec: 'writePayment',
        },
        read: {
            executor: 'constant-arrival-rate',
            rate: 200,
            timeUnit: '1s',
            duration: '30s',
            preAllocatedVUs: 50,
            maxVUs: 200,
            exec: 'readPayments',
            startTime: '0s',
        },
    },
    thresholds: {
        'http_req_duration': ['p(95)<500'],
        'http_req_failed': ['rate<0.01'],
    },
};

export function writePayment() {
    const url = 'http://host.docker.internal:8081/payments/fetch';  // ← ИСПРАВЛЕНО

    const response = http.post(url, null, {
        headers: {
            'Content-Type': 'application/json',
        },
    });

    check(response, {
        'write status is 200': (r) => r.status === 200,
        'write response has id': (r) => JSON.parse(r.body).id !== undefined,
    });

    sleep(0.01);
}

export function readPayments() {
    const url = 'http://host.docker.internal:8081/payments/latest';  // ← ИСПРАВЛЕНО

    const response = http.get(url, {
        headers: {
            'Content-Type': 'application/json',
        },
    });

    check(response, {
        'read status is 200': (r) => r.status === 200,
        'read returns array': (r) => Array.isArray(JSON.parse(r.body)),
    });

    sleep(0.01);
}

export function handleSummary(data) {
    console.log(`=== РЕЗУЛЬТАТЫ ТЕСТА ===`);
    console.log(`Всего запросов: ${data.metrics.http_reqs.values.count}`);
    console.log(`Среднее время ответа: ${data.metrics.http_req_duration.values.avg}ms`);
    console.log(`95-й перцентиль: ${data.metrics.http_req_duration.values['p(95)']}ms`);
    console.log(`Ошибки: ${data.metrics.http_req_failed.values.rate * 100}%`);

    return {
        'summary.json': JSON.stringify(data, null, 2),
    };
}