package O30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a implements N30.a {
    public static org.apache.avalon.framework.logger.Logger b;
    public transient org.apache.avalon.framework.logger.Logger a;

    public a(org.apache.avalon.framework.logger.Logger logger) {
        this.a = logger;
    }

    public static void d(org.apache.avalon.framework.logger.Logger logger) {
        b = logger;
    }

    @Override // N30.a
    public boolean a() {
        return b().isInfoEnabled();
    }

    public org.apache.avalon.framework.logger.Logger b() {
        return this.a;
    }

    @Override // N30.a
    public boolean c() {
        return b().isErrorEnabled();
    }

    @Override // N30.a
    public boolean e() {
        return b().isWarnEnabled();
    }

    @Override // N30.a
    public void error(java.lang.Object obj) {
        if (b().isErrorEnabled()) {
            b().error(java.lang.String.valueOf(obj));
        }
    }

    @Override // N30.a
    public boolean f() {
        return b().isDebugEnabled();
    }

    @Override // N30.a
    public boolean g() {
        return b().isDebugEnabled();
    }

    @Override // N30.a
    public void h(java.lang.Object obj, java.lang.Throwable th) {
        if (b().isErrorEnabled()) {
            b().error(java.lang.String.valueOf(obj), th);
        }
    }

    @Override // N30.a
    public void i(java.lang.Object obj, java.lang.Throwable th) {
        if (b().isFatalErrorEnabled()) {
            b().fatalError(java.lang.String.valueOf(obj), th);
        }
    }

    @Override // N30.a
    public boolean j() {
        return b().isFatalErrorEnabled();
    }

    @Override // N30.a
    public void k(java.lang.Object obj, java.lang.Throwable th) {
        if (b().isDebugEnabled()) {
            b().debug(java.lang.String.valueOf(obj), th);
        }
    }

    @Override // N30.a
    public void l(java.lang.Object obj, java.lang.Throwable th) {
        if (b().isWarnEnabled()) {
            b().warn(java.lang.String.valueOf(obj), th);
        }
    }

    @Override // N30.a
    public void m(java.lang.Object obj) {
        if (b().isFatalErrorEnabled()) {
            b().fatalError(java.lang.String.valueOf(obj));
        }
    }

    @Override // N30.a
    public void n(java.lang.Object obj) {
        if (b().isWarnEnabled()) {
            b().warn(java.lang.String.valueOf(obj));
        }
    }

    @Override // N30.a
    public void o(java.lang.Object obj) {
        if (b().isDebugEnabled()) {
            b().debug(java.lang.String.valueOf(obj));
        }
    }

    @Override // N30.a
    public void p(java.lang.Object obj) {
        if (b().isInfoEnabled()) {
            b().info(java.lang.String.valueOf(obj));
        }
    }

    @Override // N30.a
    public void q(java.lang.Object obj, java.lang.Throwable th) {
        if (b().isInfoEnabled()) {
            b().info(java.lang.String.valueOf(obj), th);
        }
    }

    @Override // N30.a
    public void r(java.lang.Object obj, java.lang.Throwable th) {
        if (b().isDebugEnabled()) {
            b().debug(java.lang.String.valueOf(obj), th);
        }
    }

    @Override // N30.a
    public void s(java.lang.Object obj) {
        if (b().isDebugEnabled()) {
            b().debug(java.lang.String.valueOf(obj));
        }
    }

    public a(java.lang.String str) {
        this.a = null;
        org.apache.avalon.framework.logger.Logger logger = b;
        if (logger != null) {
            this.a = logger.getChildLogger(str);
            return;
        }
        throw new java.lang.NullPointerException("default logger has to be specified if this constructor is used!");
    }
}
