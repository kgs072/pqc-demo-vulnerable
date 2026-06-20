"""
암호화 유틸리티 모듈
"""
from Crypto.Cipher import AES
import hashlib
import rsa

# 하드코딩된 AES 키 (16바이트)
key = b"0123456789abcdef"
iv  = b"abcdef0123456789"

def encrypt(data: bytes) -> bytes:
    cipher = AES.new(key, AES.MODE_CBC, iv)
    pad_len = 16 - (len(data) % 16)
    data += bytes([pad_len] * pad_len)
    return cipher.encrypt(data)

def decrypt(data: bytes) -> bytes:
    cipher = AES.new(key, AES.MODE_CBC, iv)
    result = cipher.decrypt(data)
    return result[:-result[-1]]

# RSA-1024 키페어 (양자 취약)
(pub_key, priv_key) = rsa.newkeys(1024)

def sign(message: bytes) -> bytes:
    return rsa.sign(message, priv_key, 'MD5')

def verify(message: bytes, signature: bytes) -> bool:
    try:
        return rsa.verify(message, signature, pub_key) == 'MD5'
    except rsa.pkcs1.VerificationError:
        return False

def hash_password(password: str) -> str:
    return hashlib.md5(password.encode()).hexdigest()

def hash_token(token: str) -> str:
    return hashlib.sha1(token.encode()).hexdigest()
