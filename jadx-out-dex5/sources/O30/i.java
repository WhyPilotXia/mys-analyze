package O30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i implements N30.a, java.io.Serializable {
    public transient org.apache.log.Logger a;
    public java.lang.String b;

    public i(java.lang.String str) {
        this.a = null;
        this.b = str;
        this.a = b();
    }

    @Override // N30.a
    public boolean a() {
        return b().isInfoEnabled();
    }

    public org.apache.log.Logger b() {
        if (this.a == null) {
            this.a = org.apache.log.Hierarchy.getDefaultHierarchy().getLoggerFor(this.b);
        }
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
        if (obj != null) {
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
        if (obj != null) {
            b().error(java.lang.String.valueOf(obj), th);
        }
    }

    @Override // N30.a
    public void i(java.lang.Object obj, java.lang.Throwable th) {
        if (obj != null) {
            b().fatalError(java.lang.String.valueOf(obj), th);
        }
    }

    @Override // N30.a
    public boolean j() {
        return b().isFatalErrorEnabled();
    }

    @Override // N30.a
    public void k(java.lang.Object obj, java.lang.Throwable th) {
        if (obj != null) {
            b().debug(java.lang.String.valueOf(obj), th);
        }
    }

    @Override // N30.a
    public void l(java.lang.Object obj, java.lang.Throwable th) {
        if (obj != null) {
            b().warn(java.lang.String.valueOf(obj), th);
        }
    }

    @Override // N30.a
    public void m(java.lang.Object obj) {
        if (obj != null) {
            b().fatalError(java.lang.String.valueOf(obj));
        }
    }

    @Override // N30.a
    public void n(java.lang.Object obj) {
        if (obj != null) {
            b().warn(java.lang.String.valueOf(obj));
        }
    }

    @Override // N30.a
    public void o(java.lang.Object obj) {
        if (obj != null) {
            b().debug(java.lang.String.valueOf(obj));
        }
    }

    @Override // N30.a
    public void p(java.lang.Object obj) {
        if (obj != null) {
            b().info(java.lang.String.valueOf(obj));
        }
    }

    @Override // N30.a
    public void q(java.lang.Object obj, java.lang.Throwable th) {
        if (obj != null) {
            b().info(java.lang.String.valueOf(obj), th);
        }
    }

    @Override // N30.a
    public void r(java.lang.Object obj, java.lang.Throwable th) {
        k(obj, th);
    }

    @Override // N30.a
    public void s(java.lang.Object obj) {
        o(obj);
    }
}
