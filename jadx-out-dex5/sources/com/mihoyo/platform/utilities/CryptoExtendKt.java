package com.mihoyo.platform.utilities;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CryptoExtendKt {

    /* renamed from: com.mihoyo.platform.utilities.CryptoExtendKt$md5$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Byte, java.lang.CharSequence> {
        public static final com.mihoyo.platform.utilities.CryptoExtendKt.AnonymousClass1 INSTANCE = new com.mihoyo.platform.utilities.CryptoExtendKt.AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @D60.l
        public final java.lang.CharSequence invoke(byte b) {
            java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Byte.valueOf(b)}, 1));
            kotlin.jvm.internal.K.o(str, "format(this, *args)");
            return str;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            return invoke(((java.lang.Number) obj).byteValue());
        }
    }

    @D60.l
    public static final byte[] fromBase64(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<this>");
        byte[] bArrDecode = android.util.Base64.decode(str, 2);
        kotlin.jvm.internal.K.o(bArrDecode, "decode(this, Base64.NO_WRAP)");
        return bArrDecode;
    }

    @D60.l
    public static final java.lang.String md5(@D60.l java.lang.String str) throws java.security.NoSuchAlgorithmException {
        kotlin.jvm.internal.K.p(str, "<this>");
        if (str.length() == 0) {
            return "";
        }
        java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("MD5");
        byte[] bytes = str.getBytes(JA.g.b);
        kotlin.jvm.internal.K.o(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        kotlin.jvm.internal.K.o(bArrDigest, "bytes");
        return Ny.A.oh(bArrDigest, "", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, com.mihoyo.platform.utilities.CryptoExtendKt.AnonymousClass1.INSTANCE, 30, (java.lang.Object) null);
    }

    @D60.l
    public static final java.lang.String toBase64String(@D60.l byte[] bArr) {
        kotlin.jvm.internal.K.p(bArr, "<this>");
        java.lang.String strEncodeToString = android.util.Base64.encodeToString(bArr, 2);
        kotlin.jvm.internal.K.o(strEncodeToString, "encodeToString(this, Base64.NO_WRAP)");
        return strEncodeToString;
    }
}
