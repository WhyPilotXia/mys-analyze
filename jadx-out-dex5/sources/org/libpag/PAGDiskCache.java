package org.libpag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class PAGDiskCache {
    static {
        B60.a.e("pag");
    }

    private static java.lang.String GetCacheDir() {
        android.content.Context contextA = B60.a.a();
        if (contextA == null) {
            return "";
        }
        java.io.File externalCacheDir = ("mounted".equals(android.os.Environment.getExternalStorageState()) || !android.os.Environment.isExternalStorageRemovable()) ? contextA.getExternalCacheDir() : null;
        if (externalCacheDir == null) {
            externalCacheDir = contextA.getCacheDir();
        }
        return externalCacheDir == null ? "" : externalCacheDir.getPath();
    }

    public static native long MaxDiskSize();

    public static native byte[] ReadFile(java.lang.String str);

    public static native void RemoveAll();

    public static native void SetMaxDiskSize(long j);

    public static native boolean WriteFile(java.lang.String str, byte[] bArr);
}
