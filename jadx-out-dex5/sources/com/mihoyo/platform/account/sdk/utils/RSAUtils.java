package com.mihoyo.platform.account.sdk.utils;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RSAUtils {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.utils.RSAUtils INSTANCE = new com.mihoyo.platform.account.sdk.utils.RSAUtils();

    @D60.l
    private static final java.lang.String RSA_PUBLIC_KEY = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDDvekdPMHN3AYhm/vktJT+YJr7cI5DcsNKqdsx5DZX0gDuWFuIjzdwButrIYPNmRJ1G8ybDIF7oDW2eEpm5sMbL9zs\n9ExXCdvqrn51qELbqj0XxtMTIpaCHFSI50PfPpTFV9Xt/hmyVwokoOXFlAEgCn+Q\nCgGs52bFoYMtyi+xEQIDAQAB\n";

    @D60.l
    private static final java.lang.String TRANSFORMATION = "RSA/None/PKCS1Padding";

    private RSAUtils() {
    }

    private final byte[] decryptByPrivateKey(byte[] bArr, byte[] bArr2) throws java.lang.Exception {
        java.security.PrivateKey privateKeyGeneratePrivate = java.security.KeyFactory.getInstance("RSA").generatePrivate(new java.security.spec.PKCS8EncodedKeySpec(bArr2));
        javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance(TRANSFORMATION);
        cipher.init(2, privateKeyGeneratePrivate);
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        kotlin.jvm.internal.K.o(bArrDoFinal, "cp.doFinal(encrypted)");
        return bArrDoFinal;
    }

    @D60.l
    public final java.lang.String encryptByPublicKey(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "data");
        try {
            byte[] bytes = str.getBytes(JA.g.b);
            kotlin.jvm.internal.K.o(bytes, "this as java.lang.String).getBytes(charset)");
            return com.mihoyo.platform.utilities.CryptoExtendKt.toBase64String(encryptByPublicKey(bytes, com.mihoyo.platform.utilities.CryptoExtendKt.fromBase64(RSA_PUBLIC_KEY)));
        } catch (java.lang.Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private final byte[] encryptByPublicKey(byte[] bArr, byte[] bArr2) throws java.lang.Exception {
        java.security.spec.X509EncodedKeySpec x509EncodedKeySpec = new java.security.spec.X509EncodedKeySpec(bArr2);
        java.security.KeyFactory keyFactory = java.security.KeyFactory.getInstance("RSA");
        kotlin.jvm.internal.K.o(keyFactory, "{\n            KeyFactory…orithmException\n        }");
        java.security.PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(x509EncodedKeySpec);
        javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance(TRANSFORMATION);
        cipher.init(1, publicKeyGeneratePublic);
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        kotlin.jvm.internal.K.o(bArrDoFinal, "cp.doFinal(data)");
        return bArrDoFinal;
    }
}
