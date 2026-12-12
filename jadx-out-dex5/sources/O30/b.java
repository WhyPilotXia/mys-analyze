package O30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b implements N30.a, java.io.Serializable {
    public static final java.util.logging.Level f = java.util.logging.Level.FINE;
    public transient java.util.logging.Logger a;
    public java.lang.String b;
    public java.lang.String c = "unknown";
    public java.lang.String d = "unknown";
    public boolean e = false;

    public b(java.lang.String str) {
        this.a = null;
        this.b = str;
        this.a = d();
    }

    @Override // N30.a
    public boolean a() {
        return d().isLoggable(java.util.logging.Level.INFO);
    }

    public final void b() {
        try {
            java.lang.Throwable th = new java.lang.Throwable();
            th.fillInStackTrace();
            java.io.StringWriter stringWriter = new java.io.StringWriter();
            th.printStackTrace(new java.io.PrintWriter(stringWriter));
            java.util.StringTokenizer stringTokenizer = new java.util.StringTokenizer(stringWriter.getBuffer().toString(), b60.C0535b.h);
            stringTokenizer.nextToken();
            java.lang.String strNextToken = stringTokenizer.nextToken();
            while (strNextToken.indexOf(getClass().getName()) == -1) {
                strNextToken = stringTokenizer.nextToken();
            }
            while (strNextToken.indexOf(getClass().getName()) >= 0) {
                strNextToken = stringTokenizer.nextToken();
            }
            java.lang.String strSubstring = strNextToken.substring(strNextToken.indexOf("at ") + 3, strNextToken.indexOf(40));
            int iLastIndexOf = strSubstring.lastIndexOf(46);
            this.c = strSubstring.substring(0, iLastIndexOf);
            this.d = strSubstring.substring(iLastIndexOf + 1);
        } catch (java.lang.Exception unused) {
        }
        this.e = true;
    }

    @Override // N30.a
    public boolean c() {
        return d().isLoggable(java.util.logging.Level.SEVERE);
    }

    public java.util.logging.Logger d() {
        if (this.a == null) {
            this.a = java.util.logging.Logger.getLogger(this.b);
        }
        return this.a;
    }

    @Override // N30.a
    public boolean e() {
        return d().isLoggable(java.util.logging.Level.WARNING);
    }

    @Override // N30.a
    public void error(java.lang.Object obj) {
        t(java.util.logging.Level.SEVERE, java.lang.String.valueOf(obj), null);
    }

    @Override // N30.a
    public boolean f() {
        return d().isLoggable(java.util.logging.Level.FINE);
    }

    @Override // N30.a
    public boolean g() {
        return d().isLoggable(java.util.logging.Level.FINEST);
    }

    @Override // N30.a
    public void h(java.lang.Object obj, java.lang.Throwable th) {
        t(java.util.logging.Level.SEVERE, java.lang.String.valueOf(obj), th);
    }

    @Override // N30.a
    public void i(java.lang.Object obj, java.lang.Throwable th) {
        t(java.util.logging.Level.SEVERE, java.lang.String.valueOf(obj), th);
    }

    @Override // N30.a
    public boolean j() {
        return d().isLoggable(java.util.logging.Level.SEVERE);
    }

    @Override // N30.a
    public void k(java.lang.Object obj, java.lang.Throwable th) {
        t(java.util.logging.Level.FINE, java.lang.String.valueOf(obj), th);
    }

    @Override // N30.a
    public void l(java.lang.Object obj, java.lang.Throwable th) {
        t(java.util.logging.Level.WARNING, java.lang.String.valueOf(obj), th);
    }

    @Override // N30.a
    public void m(java.lang.Object obj) {
        t(java.util.logging.Level.SEVERE, java.lang.String.valueOf(obj), null);
    }

    @Override // N30.a
    public void n(java.lang.Object obj) {
        t(java.util.logging.Level.WARNING, java.lang.String.valueOf(obj), null);
    }

    @Override // N30.a
    public void o(java.lang.Object obj) {
        t(java.util.logging.Level.FINE, java.lang.String.valueOf(obj), null);
    }

    @Override // N30.a
    public void p(java.lang.Object obj) {
        t(java.util.logging.Level.INFO, java.lang.String.valueOf(obj), null);
    }

    @Override // N30.a
    public void q(java.lang.Object obj, java.lang.Throwable th) {
        t(java.util.logging.Level.INFO, java.lang.String.valueOf(obj), th);
    }

    @Override // N30.a
    public void r(java.lang.Object obj, java.lang.Throwable th) {
        t(java.util.logging.Level.FINEST, java.lang.String.valueOf(obj), th);
    }

    @Override // N30.a
    public void s(java.lang.Object obj) {
        t(java.util.logging.Level.FINEST, java.lang.String.valueOf(obj), null);
    }

    public final void t(java.util.logging.Level level, java.lang.String str, java.lang.Throwable th) {
        if (d().isLoggable(level)) {
            java.util.logging.LogRecord logRecord = new java.util.logging.LogRecord(level, str);
            if (!this.e) {
                b();
            }
            logRecord.setSourceClassName(this.c);
            logRecord.setSourceMethodName(this.d);
            if (th != null) {
                logRecord.setThrown(th);
            }
            d().log(logRecord);
        }
    }
}
