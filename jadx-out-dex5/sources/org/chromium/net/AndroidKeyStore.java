package org.chromium.net;

@Lw.m
@Mw.d("net::android")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class AndroidKeyStore {
    public static final java.lang.String a = "AndroidKeyStore";

    @internal.org.jni_zero.CalledByNative
    public static byte[] encryptWithPrivateKey(java.security.PrivateKey privateKey, java.lang.String algorithm, byte[] message) throws javax.crypto.NoSuchPaddingException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException {
        try {
            javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance(algorithm);
            try {
                cipher.init(1, privateKey);
                return cipher.doFinal(message);
            } catch (java.lang.Exception e) {
                f50.C0909l0.b(a, "Exception while encrypting input with " + algorithm + " and " + privateKey.getAlgorithm() + " private key (" + privateKey.getClass().getName() + "): " + java.lang.String.valueOf(e));
                return null;
            }
        } catch (java.security.NoSuchAlgorithmException | javax.crypto.NoSuchPaddingException e2) {
            f50.C0909l0.b(a, "Cipher " + algorithm + " not supported: " + java.lang.String.valueOf(e2));
            return null;
        }
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String getPrivateKeyClassName(java.security.PrivateKey privateKey) {
        return privateKey.getClass().getName();
    }

    @internal.org.jni_zero.CalledByNative
    public static boolean privateKeySupportsCipher(java.security.PrivateKey privateKey, java.lang.String algorithm) throws java.security.InvalidKeyException {
        try {
            javax.crypto.Cipher.getInstance(algorithm).init(1, privateKey);
            return true;
        } catch (java.security.InvalidKeyException | java.security.NoSuchAlgorithmException | javax.crypto.NoSuchPaddingException unused) {
            return false;
        } catch (java.lang.Exception e) {
            f50.C0909l0.b(a, "Exception while checking support for " + algorithm + ": " + java.lang.String.valueOf(e));
            return false;
        }
    }

    @internal.org.jni_zero.CalledByNative
    public static boolean privateKeySupportsSignature(java.security.PrivateKey privateKey, java.lang.String algorithm) throws java.security.InvalidKeyException {
        try {
            java.security.Signature.getInstance(algorithm).initSign(privateKey);
            return true;
        } catch (java.security.InvalidKeyException | java.security.NoSuchAlgorithmException unused) {
            return false;
        } catch (java.lang.Exception e) {
            f50.C0909l0.b(a, "Exception while checking support for " + algorithm + ": " + java.lang.String.valueOf(e));
            return false;
        }
    }

    @internal.org.jni_zero.CalledByNative
    public static byte[] signWithPrivateKey(java.security.PrivateKey privateKey, java.lang.String algorithm, byte[] message) throws java.security.NoSuchAlgorithmException, java.security.SignatureException, java.security.InvalidKeyException {
        try {
            java.security.Signature signature = java.security.Signature.getInstance(algorithm);
            try {
                signature.initSign(privateKey);
                signature.update(message);
                return signature.sign();
            } catch (java.lang.Exception e) {
                f50.C0909l0.b(a, "Exception while signing message with " + algorithm + " and " + privateKey.getAlgorithm() + " private key (" + privateKey.getClass().getName() + "): " + java.lang.String.valueOf(e));
                return null;
            }
        } catch (java.security.NoSuchAlgorithmException e2) {
            f50.C0909l0.b(a, "Signature algorithm " + algorithm + " not supported: " + java.lang.String.valueOf(e2));
            return null;
        }
    }
}
