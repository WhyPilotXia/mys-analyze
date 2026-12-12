package org.greenrobot.greendao;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class DaoLog {
    public static final int ASSERT = 7;
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    private static final java.lang.String TAG = "greenDAO";
    public static final int VERBOSE = 2;
    public static final int WARN = 5;

    public static int d(java.lang.String str) {
        return android.util.Log.d(TAG, str);
    }

    public static int e(java.lang.String str) {
        return android.util.Log.w(TAG, str);
    }

    public static java.lang.String getStackTraceString(java.lang.Throwable th) {
        return android.util.Log.getStackTraceString(th);
    }

    public static int i(java.lang.String str) {
        return android.util.Log.i(TAG, str);
    }

    public static boolean isLoggable(int i) {
        return android.util.Log.isLoggable(TAG, i);
    }

    public static int println(int i, java.lang.String str) {
        return android.util.Log.println(i, TAG, str);
    }

    public static int v(java.lang.String str) {
        return android.util.Log.v(TAG, str);
    }

    public static int w(java.lang.String str) {
        return android.util.Log.w(TAG, str);
    }

    public static int d(java.lang.String str, java.lang.Throwable th) {
        return android.util.Log.d(TAG, str, th);
    }

    public static int e(java.lang.String str, java.lang.Throwable th) {
        return android.util.Log.e(TAG, str, th);
    }

    public static int i(java.lang.String str, java.lang.Throwable th) {
        return android.util.Log.i(TAG, str, th);
    }

    public static int v(java.lang.String str, java.lang.Throwable th) {
        return android.util.Log.v(TAG, str, th);
    }

    public static int w(java.lang.String str, java.lang.Throwable th) {
        return android.util.Log.w(TAG, str, th);
    }

    public static int w(java.lang.Throwable th) {
        return android.util.Log.w(TAG, th);
    }
}
