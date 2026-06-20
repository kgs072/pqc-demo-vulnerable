import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.*;

public class AuthService {

    // 하드코딩된 AES 키
    private static final byte[] SECRET_KEY = "MyHardcodedKey16".getBytes();
    private static final byte[] INIT_VECTOR = "RandomInitVector".getBytes();

    public static byte[] encrypt(byte[] data) throws Exception {
        SecretKeySpec keySpec = new SecretKeySpec(SECRET_KEY, "AES");
        IvParameterSpec ivSpec = new IvParameterSpec(INIT_VECTOR);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, keySpec, ivSpec);
        return cipher.doFinal(data);
    }

    // ECDSA 서명 (양자 취약)
    public static byte[] sign(byte[] data) throws Exception {
        KeyPairGenerator gen = KeyPairGenerator.getInstance("EC");
        gen.initialize(256);
        KeyPair kp = gen.generateKeyPair();
        Signature sig = Signature.getInstance("SHA256withECDSA");
        sig.initSign(kp.getPrivate());
        sig.update(data);
        return sig.sign();
    }

    // RSA-2048 서명 (양자 취약)
    public static byte[] signRSA(byte[] data) throws Exception {
        KeyPairGenerator gen = KeyPairGenerator.getInstance("RSA");
        gen.initialize(2048);
        KeyPair kp = gen.generateKeyPair();
        Signature sig = Signature.getInstance("SHA256withRSA");
        sig.initSign(kp.getPrivate());
        sig.update(data);
        return sig.sign();
    }

    // 하드코딩 패스워드 PBE
    public static javax.crypto.SecretKey deriveKey() throws Exception {
        javax.crypto.SecretKeyFactory factory =
            javax.crypto.SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
        javax.crypto.spec.PBEKeySpec spec =
            new javax.crypto.spec.PBEKeySpec("hardcoded_password".toCharArray(),
                new byte[]{1,2,3,4,5,6,7,8}, 1000, 128);
        return factory.generateSecret(spec);
    }
}
