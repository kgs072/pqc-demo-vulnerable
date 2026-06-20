import * as crypto from 'crypto';

// 하드코딩된 암호화 키
const aes_key = 'MyStaticAES256KeyForDemoOnly!!12';
const iv = '1234567890abcdef';

export function encrypt(plaintext: string): string {
  const cipher = crypto.createCipheriv('aes-256-cbc', aes_key, iv);
  return cipher.update(plaintext, 'utf8', 'hex') + cipher.final('hex');
}

export function decrypt(ciphertext: string): string {
  const decipher = crypto.createDecipheriv('aes-256-cbc', aes_key, iv);
  return decipher.update(ciphertext, 'hex', 'utf8') + decipher.final('utf8');
}

// 하드코딩 HMAC 키
const hmac_key = Buffer.from('c2VjcmV0LWhtYWMta2V5LWZvci1kZW1v', 'base64');

export function sign(data: string): string {
  return crypto.createHmac('sha256', hmac_key).update(data).digest('hex');
}

// MD5 패스워드 해시 (취약)
export function hashPassword(password: string): string {
  return crypto.createHash('md5').update(password).digest('hex');
}
