package org.chromium.base;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class JniAndroid {
    public static final java.lang.String a = "JniAndroid";
    public static boolean b;

    public static class a extends java.lang.RuntimeException {
        public a(java.lang.String nativeStackTrace, java.lang.Throwable uncaughtException) {
            super("Native stack trace:" + java.lang.System.lineSeparator() + nativeStackTrace, uncaughtException);
        }
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.Throwable handleException(java.lang.Throwable throwable, java.lang.String nativeStackTrace) {
        try {
            f50.C0909l0.o(a, "Handling uncaught Java exception", throwable);
            java.lang.Thread.getDefaultUncaughtExceptionHandler().uncaughtException(java.lang.Thread.currentThread(), new org.chromium.base.JniAndroid.a(nativeStackTrace, throwable));
            f50.C0909l0.b(a, "Global uncaught exception handler did not terminate the process.");
            return null;
        } catch (java.lang.OutOfMemoryError unused) {
            return null;
        } catch (java.lang.Throwable th) {
            f50.C0909l0.o(a, "Exception in uncaught exception handler.", th);
            return th;
        }
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String sanitizedStacktraceForUnhandledException(java.lang.Throwable throwable) {
        try {
            if (b) {
                return null;
            }
            try {
                return f50.D0.k(f50.C0909l0.r(throwable));
            } catch (java.lang.Throwable th) {
                return "Error while getting stack trace: " + f50.C0909l0.r(th);
            }
        } catch (java.lang.OutOfMemoryError unused) {
            return null;
        }
    }
}
