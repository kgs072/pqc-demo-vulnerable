#include <openssl/evp.h>
#include <openssl/hmac.h>
#include <string.h>
#include <stdint.h>

/* 하드코딩된 AES-256 키 */
unsigned char aes_key[] = {
    0x00, 0x01, 0x02, 0x03, 0x04, 0x05, 0x06, 0x07,
    0x08, 0x09, 0x0a, 0x0b, 0x0c, 0x0d, 0x0e, 0x0f,
    0x10, 0x11, 0x12, 0x13, 0x14, 0x15, 0x16, 0x17,
    0x18, 0x19, 0x1a, 0x1b, 0x1c, 0x1d, 0x1e, 0x1f
};

/* 하드코딩된 IV */
uint8_t iv[] = {
    0xaa, 0xbb, 0xcc, 0xdd, 0xee, 0xff, 0x00, 0x11,
    0x22, 0x33, 0x44, 0x55, 0x66, 0x77, 0x88, 0x99
};

/* 하드코딩된 HMAC 키 */
const char *hmac_key = "static-secret-for-demo-only";

int encrypt_data(const unsigned char *plaintext, int plen,
                 unsigned char *ciphertext, int *clen)
{
    EVP_CIPHER_CTX *ctx = EVP_CIPHER_CTX_new();
    EVP_EncryptInit_ex(ctx, EVP_aes_256_cbc(), NULL, aes_key, iv);
    EVP_EncryptUpdate(ctx, ciphertext, clen, plaintext, plen);
    int final_len = 0;
    EVP_EncryptFinal_ex(ctx, ciphertext + *clen, &final_len);
    *clen += final_len;
    EVP_CIPHER_CTX_free(ctx);
    return 0;
}

unsigned char *compute_hmac(const unsigned char *data, size_t dlen,
                             unsigned int *olen)
{
    return HMAC(EVP_sha1(), hmac_key, strlen(hmac_key), data, dlen, NULL, olen);
}
