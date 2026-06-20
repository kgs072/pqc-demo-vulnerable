# pqc-demo-vulnerable

> **⚠️ 데모 전용 레포지터리입니다. 의도적으로 암호화 취약점을 포함하고 있습니다.**  
> 실제 서비스에서 이 코드를 사용하지 마세요.

이 레포는 **BlockQuard + Argus RedTeam** PQC 보안 플랫폼 데모용으로 제작되었습니다.  
Argus RedTeam의 SAST 스캐너와 AI 분석이 아래 취약점들을 탐지합니다.

## 포함된 취약점

| 파일 | 취약점 | 심각도 |
|------|--------|--------|
| `src/crypto_utils.py` | 하드코딩 AES 키/IV, RSA-1024, MD5 | CRITICAL |
| `src/AuthService.java` | 하드코딩 SecretKeySpec, ECDSA | CRITICAL |
| `src/tls_client.go` | 하드코딩 AES 키, ECDSA P-256, TLS 1.0 | CRITICAL |
| `src/auth.ts` | 하드코딩 AES 키/IV, MD5 | CRITICAL |
| `src/crypto.c` | 하드코딩 키 배열, SHA-1 HMAC | HIGH |
| `config/secrets.env` | 평문 API 키, DB 패스워드, AWS 자격증명 | HIGH |
| `keys/server.key` | 평문 RSA 개인키 파일 | CRITICAL |

## 데모 목적

- **Argus RedTeam**: 위 취약점을 semgrep + AI 분석으로 자동 탐지
- **BlockQuard KMS**: PQC 알고리즘(ML-KEM-768, ML-DSA-65)으로 키 교체 안내
- **자동 연동**: 평문 파일 탐지 시 BlockQuard 파일 암호화 자동 트리거
