package main

import (
	"crypto/aes"
	"crypto/ecdsa"
	"crypto/elliptic"
	"crypto/hmac"
	"crypto/rand"
	"crypto/sha1"
	"crypto/tls"
	"net/http"
)

// 하드코딩된 AES 키
var aesKey = []byte("hardcoded-key-32bytes-for-demo!!")

// 하드코딩된 HMAC 키
var hmacKey = []byte("static-hmac-secret")

func NewAESCipher() (interface{}, error) {
	return aes.NewCipher(aesKey)
}

func ComputeHMAC(data []byte) []byte {
	mac := hmac.New(sha1.New, hmacKey)
	mac.Write(data)
	return mac.Sum(nil)
}

// ECDSA P-256 키 생성 (양자 취약)
func GenerateSigningKey() (*ecdsa.PrivateKey, error) {
	return ecdsa.GenerateKey(elliptic.P256(), rand.Reader)
}

// TLS 1.0 허용 (취약한 설정)
func InsecureHTTPClient() *http.Client {
	return &http.Client{
		Transport: &http.Transport{
			TLSClientConfig: &tls.Config{
				MinVersion: tls.VersionTLS10,
				InsecureSkipVerify: true,
			},
		},
	}
}

func main() {}
