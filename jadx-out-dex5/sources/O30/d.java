package O30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d implements N30.a, java.io.Serializable {
    public static final java.lang.String c;
    public static org.apache.log4j.Priority d;
    public static /* synthetic */ java.lang.Class e;
    public static /* synthetic */ java.lang.Class f;
    public static /* synthetic */ java.lang.Class g;
    public transient org.apache.log4j.Logger a;
    public java.lang.String b;

    static {
        java.lang.Class clsB = e;
        if (clsB == null) {
            clsB = b(O30.h.C);
            e = clsB;
        }
        c = clsB.getName();
        java.lang.Class clsB2 = g;
        if (clsB2 == null) {
            clsB2 = b("org.apache.log4j.Priority");
            g = clsB2;
        }
        java.lang.Class<?> clsB3 = f;
        if (clsB3 == null) {
            clsB3 = b("org.apache.log4j.Level");
            f = clsB3;
        }
        if (!clsB2.isAssignableFrom(clsB3)) {
            throw new java.lang.InstantiationError("Log4J 1.2 not available");
        }
        try {
            java.lang.Class clsB4 = f;
            if (clsB4 == null) {
                clsB4 = b("org.apache.log4j.Level");
                f = clsB4;
            }
            d = (org.apache.log4j.Priority) clsB4.getDeclaredField(V30.k.h).get(null);
        } catch (java.lang.Exception unused) {
            d = org.apache.log4j.Priority.DEBUG;
        }
    }

    public d() {
        this.a = null;
        this.b = null;
    }

    public static /* synthetic */ java.lang.Class b(java.lang.String str) {
        try {
            return java.lang.Class.forName(str);
        } catch (java.lang.ClassNotFoundException e2) {
            throw new java.lang.NoClassDefFoundError(e2.getMessage());
        }
    }

    @Override // N30.a
    public boolean a() {
        return d().isInfoEnabled();
    }

    @Override // N30.a
    public boolean c() {
        return d().isEnabledFor(org.apache.log4j.Priority.ERROR);
    }

    public org.apache.log4j.Logger d() {
        if (this.a == null) {
            this.a = org.apache.log4j.Logger.getLogger(this.b);
        }
        return this.a;
    }

    @Override // N30.a
    public boolean e() {
        return d().isEnabledFor(org.apache.log4j.Priority.WARN);
    }

    @Override // N30.a
    public void error(java.lang.Object obj) {
        d().log(c, org.apache.log4j.Priority.ERROR, obj, (java.lang.Throwable) null);
    }

    @Override // N30.a
    public boolean f() {
        return d().isDebugEnabled();
    }

    @Override // N30.a
    public boolean g() {
        return d().isEnabledFor(d);
    }

    @Override // N30.a
    public void h(java.lang.Object obj, java.lang.Throwable th) {
        d().log(c, org.apache.log4j.Priority.ERROR, obj, th);
    }

    @Override // N30.a
    public void i(java.lang.Object obj, java.lang.Throwable th) {
        d().log(c, org.apache.log4j.Priority.FATAL, obj, th);
    }

    @Override // N30.a
    public boolean j() {
        return d().isEnabledFor(org.apache.log4j.Priority.FATAL);
    }

    @Override // N30.a
    public void k(java.lang.Object obj, java.lang.Throwable th) {
        d().log(c, org.apache.log4j.Priority.DEBUG, obj, th);
    }

    @Override // N30.a
    public void l(java.lang.Object obj, java.lang.Throwable th) {
        d().log(c, org.apache.log4j.Priority.WARN, obj, th);
    }

    @Override // N30.a
    public void m(java.lang.Object obj) {
        d().log(c, org.apache.log4j.Priority.FATAL, obj, (java.lang.Throwable) null);
    }

    @Override // N30.a
    public void n(java.lang.Object obj) {
        d().log(c, org.apache.log4j.Priority.WARN, obj, (java.lang.Throwable) null);
    }

    @Override // N30.a
    public void o(java.lang.Object obj) {
        d().log(c, org.apache.log4j.Priority.DEBUG, obj, (java.lang.Throwable) null);
    }

    @Override // N30.a
    public void p(java.lang.Object obj) {
        d().log(c, org.apache.log4j.Priority.INFO, obj, (java.lang.Throwable) null);
    }

    @Override // N30.a
    public void q(java.lang.Object obj, java.lang.Throwable th) {
        d().log(c, org.apache.log4j.Priority.INFO, obj, th);
    }

    @Override // N30.a
    public void r(java.lang.Object obj, java.lang.Throwable th) {
        d().log(c, d, obj, th);
    }

    @Override // N30.a
    public void s(java.lang.Object obj) {
        d().log(c, d, obj, (java.lang.Throwable) null);
    }

    public d(java.lang.String str) {
        this.a = null;
        this.b = str;
        this.a = d();
    }

    public d(org.apache.log4j.Logger logger) {
        this.a = null;
        this.b = null;
        if (logger != null) {
            this.b = logger.getName();
            this.a = logger;
            return;
        }
        throw new java.lang.IllegalArgumentException("Warning - null logger in constructor; possible log4j misconfiguration.");
    }
}
