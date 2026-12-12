package org.chromium.base;

@Lw.m
@Mw.d("base::android")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class ApkAssets {
    public static final java.lang.String a = "ApkAssets";
    public static java.lang.String b;

    public static boolean a(java.lang.String apkSubpath) throws java.io.IOException {
        try {
            android.content.res.AssetFileDescriptor assetFileDescriptorOpenNonAssetFd = f50.C0869I.f().getAssets().openNonAssetFd(b(apkSubpath));
            if (assetFileDescriptorOpenNonAssetFd == null) {
                return true;
            }
            assetFileDescriptorOpenNonAssetFd.close();
            return true;
        } catch (java.io.IOException unused) {
            return false;
        }
    }

    public static java.lang.String b(java.lang.String apkSubpath) {
        if (Kw.a.n == null || java.util.Arrays.binarySearch(Kw.a.m, apkSubpath) < 0) {
            return apkSubpath;
        }
        return apkSubpath + Kw.a.n;
    }

    @internal.org.jni_zero.CalledByNative
    public static long[] open(java.lang.String apkSubpath, java.lang.String splitName) throws java.io.IOException {
        java.lang.String strB = b(apkSubpath);
        android.content.res.AssetFileDescriptor assetFileDescriptorOpenNonAssetFd = null;
        b = null;
        try {
            try {
                android.content.Context contextF = f50.C0869I.f();
                if (!android.text.TextUtils.isEmpty(splitName) && org.chromium.base.BundleUtils.o(splitName)) {
                    contextF = org.chromium.base.BundleUtils.i(splitName);
                }
                assetFileDescriptorOpenNonAssetFd = contextF.getAssets().openNonAssetFd(strB);
                long[] jArr = {assetFileDescriptorOpenNonAssetFd.getParcelFileDescriptor().detachFd(), assetFileDescriptorOpenNonAssetFd.getStartOffset(), assetFileDescriptorOpenNonAssetFd.getLength()};
                try {
                    assetFileDescriptorOpenNonAssetFd.close();
                } catch (java.io.IOException e) {
                    f50.C0909l0.o(a, "Unable to close AssetFileDescriptor", e);
                }
                return jArr;
            } catch (java.io.IOException e2) {
                b = "Error while loading asset " + strB + " from " + splitName + ": " + java.lang.String.valueOf(e2);
                if (!android.text.TextUtils.isEmpty(e2.getMessage()) && !e2.getMessage().equals(strB)) {
                    f50.C0909l0.b(a, b);
                }
                long[] jArr2 = {-1, -1, -1};
                if (assetFileDescriptorOpenNonAssetFd != null) {
                    try {
                        assetFileDescriptorOpenNonAssetFd.close();
                    } catch (java.io.IOException e3) {
                        f50.C0909l0.o(a, "Unable to close AssetFileDescriptor", e3);
                    }
                }
                return jArr2;
            }
        } catch (java.lang.Throwable th) {
            if (assetFileDescriptorOpenNonAssetFd != null) {
                try {
                    assetFileDescriptorOpenNonAssetFd.close();
                } catch (java.io.IOException e4) {
                    f50.C0909l0.o(a, "Unable to close AssetFileDescriptor", e4);
                }
            }
            throw th;
        }
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String takeLastErrorString() {
        java.lang.String str = b;
        b = null;
        return str;
    }
}
