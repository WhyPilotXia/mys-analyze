package com.mihoyo.platform.utilities;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class AESUtils {
    public static java.lang.String decrypt(android.content.Context context, java.lang.String str) throws java.lang.Exception {
        return android.text.TextUtils.isEmpty(str) ? str : com.combosdk.support.base.utils.CryptoUtils.AESDecrypt(str);
    }

    public static java.lang.String encrypt(android.content.Context context, java.lang.String str) throws java.lang.Exception {
        return android.text.TextUtils.isEmpty(str) ? str : com.combosdk.support.base.utils.CryptoUtils.AESEncrypt(str);
    }

    public static java.lang.String decrypt(java.lang.String str) throws java.lang.Exception {
        return android.text.TextUtils.isEmpty(str) ? str : com.combosdk.support.base.utils.CryptoUtils.AESDecrypt(str);
    }

    public static java.lang.String encrypt(java.lang.String str) throws java.lang.Exception {
        return android.text.TextUtils.isEmpty(str) ? str : com.combosdk.support.base.utils.CryptoUtils.AESEncrypt(str);
    }
}
