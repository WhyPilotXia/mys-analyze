package com.mihoyo.platform.utilities;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class APKUtils {

    @D60.l
    public static final com.mihoyo.platform.utilities.APKUtils INSTANCE = new com.mihoyo.platform.utilities.APKUtils();

    @D60.l
    private static final java.lang.String TAG = "APKUtils";

    private APKUtils() {
    }

    private final java.lang.String bytes2MD5(byte[] bArr) throws java.security.NoSuchAlgorithmException {
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        try {
            java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            kotlin.jvm.internal.K.o(bArrDigest, "messageDigest.digest()");
            for (byte b : bArrDigest) {
                int i = b & v60.C1740a.b;
                if (java.lang.Integer.toHexString(i).length() == 1) {
                    stringBuffer.append("0");
                    stringBuffer.append(java.lang.Integer.toHexString(i));
                } else {
                    stringBuffer.append(java.lang.Integer.toHexString(i));
                }
            }
        } catch (java.lang.Exception e) {
            android.util.Log.w(TAG, Ky.q.i(e));
        }
        java.lang.String string = stringBuffer.toString();
        kotlin.jvm.internal.K.o(string, "md5StrBuff.toString()");
        return string;
    }

    @D60.l
    public final java.lang.String getAppName(@D60.l android.content.Context context) throws android.content.pm.PackageManager.NameNotFoundException {
        kotlin.jvm.internal.K.p(context, "context");
        try {
            android.content.pm.PackageManager packageManager = context.getPackageManager();
            android.content.pm.ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
            kotlin.jvm.internal.K.o(applicationInfo, "packageManager.getApplic…o(context.packageName, 0)");
            return packageManager.getApplicationLabel(applicationInfo).toString();
        } catch (java.lang.Exception e) {
            android.util.Log.i(TAG, Ky.q.i(e));
            return "unknown";
        }
    }

    @D60.l
    public final java.lang.String getPackageName(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        java.lang.String packageName = context.getPackageName();
        kotlin.jvm.internal.K.o(packageName, "context.packageName");
        return packageName;
    }

    @D60.m
    public final java.lang.String getSignature(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        try {
            android.content.pm.SigningInfo signingInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), x60.c.B).signingInfo;
            android.content.pm.Signature[] apkContentsSigners = signingInfo != null ? signingInfo.getApkContentsSigners() : null;
            if (apkContentsSigners == null) {
                return "";
            }
            byte[] byteArray = apkContentsSigners[0].toByteArray();
            kotlin.jvm.internal.K.o(byteArray, "signature[0].toByteArray()");
            return bytes2MD5(byteArray);
        } catch (java.lang.Exception e) {
            android.util.Log.w(TAG, Ky.q.i(e));
            return "";
        }
    }

    public final int getVersionCode(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        int i = 0;
        try {
            i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (java.lang.Exception e) {
            android.util.Log.i(TAG, Ky.q.i(e));
        }
        if (i == 0) {
            return -99;
        }
        return i;
    }

    @D60.l
    public final java.lang.String getVersionName(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        java.lang.String str = "";
        try {
            java.lang.String str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            if (str2 != null) {
                str = str2;
            }
        } catch (java.lang.Exception e) {
            android.util.Log.i(TAG, Ky.q.i(e));
        }
        return android.text.TextUtils.isEmpty(str) ? "unknown" : str;
    }
}
