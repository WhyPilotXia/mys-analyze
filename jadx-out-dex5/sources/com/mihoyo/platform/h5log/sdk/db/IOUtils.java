package com.mihoyo.platform.h5log.sdk.db;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class IOUtils {
    private IOUtils() {
    }

    public static void closeQuietly(java.io.Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (java.lang.Throwable unused) {
            }
        }
    }

    public static void closeQuietly(android.database.Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (java.lang.Throwable unused) {
            }
        }
    }
}
