package O30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c implements N30.a, java.io.Serializable {
    public static final java.util.logging.Level c = java.util.logging.Level.FINE;
    public transient java.util.logging.Logger a;
    public java.lang.String b;

    public c(java.lang.String str) {
        this.a = null;
        this.b = str;
        this.a = b();
    }

    private void d(java.util.logging.Level level, java.lang.String str, java.lang.Throwable th) {
        java.lang.String className;
        java.lang.String methodName;
        java.util.logging.Logger loggerB = b();
        if (loggerB.isLoggable(level)) {
            java.lang.StackTraceElement[] stackTrace = new java.lang.Throwable().getStackTrace();
            if (stackTrace == null || stackTrace.length <= 2) {
                className = "unknown";
                methodName = className;
            } else {
                java.lang.StackTraceElement stackTraceElement = stackTrace[2];
                className = stackTraceElement.getClassName();
                methodName = stackTraceElement.getMethodName();
            }
            if (th == null) {
                loggerB.logp(level, className, methodName, str);
            } else {
                loggerB.logp(level, className, methodName, str, th);
            }
        }
    }

    @Override // N30.a
    public boolean a() {
        return b().isLoggable(java.util.logging.Level.INFO);
    }

    public java.util.logging.Logger b() {
        if (this.a == null) {
            this.a = java.util.logging.Logger.getLogger(this.b);
        }
        return this.a;
    }

    @Override // N30.a
    public boolean c() {
        return b().isLoggable(java.util.logging.Level.SEVERE);
    }

    @Override // N30.a
    public boolean e() {
        return b().isLoggable(java.util.logging.Level.WARNING);
    }

    @Override // N30.a
    public void error(java.lang.Object obj) {
        d(java.util.logging.Level.SEVERE, java.lang.String.valueOf(obj), null);
    }

    @Override // N30.a
    public boolean f() {
        return b().isLoggable(java.util.logging.Level.FINE);
    }

    @Override // N30.a
    public boolean g() {
        return b().isLoggable(java.util.logging.Level.FINEST);
    }

    @Override // N30.a
    public void h(java.lang.Object obj, java.lang.Throwable th) {
        d(java.util.logging.Level.SEVERE, java.lang.String.valueOf(obj), th);
    }

    @Override // N30.a
    public void i(java.lang.Object obj, java.lang.Throwable th) {
        d(java.util.logging.Level.SEVERE, java.lang.String.valueOf(obj), th);
    }

    @Override // N30.a
    public boolean j() {
        return b().isLoggable(java.util.logging.Level.SEVERE);
    }

    @Override // N30.a
    public void k(java.lang.Object obj, java.lang.Throwable th) {
        d(java.util.logging.Level.FINE, java.lang.String.valueOf(obj), th);
    }

    @Override // N30.a
    public void l(java.lang.Object obj, java.lang.Throwable th) {
        d(java.util.logging.Level.WARNING, java.lang.String.valueOf(obj), th);
    }

    @Override // N30.a
    public void m(java.lang.Object obj) {
        d(java.util.logging.Level.SEVERE, java.lang.String.valueOf(obj), null);
    }

    @Override // N30.a
    public void n(java.lang.Object obj) {
        d(java.util.logging.Level.WARNING, java.lang.String.valueOf(obj), null);
    }

    @Override // N30.a
    public void o(java.lang.Object obj) {
        d(java.util.logging.Level.FINE, java.lang.String.valueOf(obj), null);
    }

    @Override // N30.a
    public void p(java.lang.Object obj) {
        d(java.util.logging.Level.INFO, java.lang.String.valueOf(obj), null);
    }

    @Override // N30.a
    public void q(java.lang.Object obj, java.lang.Throwable th) {
        d(java.util.logging.Level.INFO, java.lang.String.valueOf(obj), th);
    }

    @Override // N30.a
    public void r(java.lang.Object obj, java.lang.Throwable th) {
        d(java.util.logging.Level.FINEST, java.lang.String.valueOf(obj), th);
    }

    @Override // N30.a
    public void s(java.lang.Object obj) {
        d(java.util.logging.Level.FINEST, java.lang.String.valueOf(obj), null);
    }
}
