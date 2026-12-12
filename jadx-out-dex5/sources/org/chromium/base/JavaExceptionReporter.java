package org.chromium.base;

@Lw.m
@Mw.d("base::android")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class JavaExceptionReporter implements java.lang.Thread.UncaughtExceptionHandler {
    public static final /* synthetic */ boolean d = false;
    public final java.lang.Thread.UncaughtExceptionHandler a;
    public final boolean b;
    public boolean c;

    public interface a {
        void a(boolean crashAfterReport, java.lang.Throwable e);

        void b(java.lang.String stackTrace);
    }

    public JavaExceptionReporter(java.lang.Thread.UncaughtExceptionHandler parent, boolean crashAfterReport) {
        this.a = parent;
        this.b = crashAfterReport;
    }

    @i.m0
    public static void a(java.lang.Throwable exception) {
        org.chromium.base.f.c().a(false, exception);
    }

    @i.m0
    public static void b(java.lang.String stackTrace) {
        org.chromium.base.f.c().b(f50.D0.k(stackTrace));
    }

    public static boolean c(java.lang.Throwable e) {
        return !(e instanceof android.os.DeadSystemException);
    }

    @internal.org.jni_zero.CalledByNative
    public static void installHandler(boolean crashAfterReport) {
        java.lang.Thread.setDefaultUncaughtExceptionHandler(new org.chromium.base.JavaExceptionReporter(java.lang.Thread.getDefaultUncaughtExceptionHandler(), crashAfterReport));
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(java.lang.Thread t, java.lang.Throwable e) {
        if (!this.c && c(e)) {
            this.c = true;
            org.chromium.base.f.c().a(this.b, e instanceof org.chromium.base.JniAndroid.a ? e.getCause() : e);
        }
        java.lang.Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(t, e);
        }
    }
}
