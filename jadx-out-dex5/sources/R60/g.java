package R60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g {
    public static final java.lang.String a = "http://www.slf4j.org/codes.html#null_MDCA";
    public static final java.lang.String b = "MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA";
    public static final java.lang.String c = "http://www.slf4j.org/codes.html#no_static_mdc_binder";
    public static T60.g d;

    public static class b implements java.io.Closeable {
        public final java.lang.String a;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.lang.IllegalArgumentException {
            R60.g.l(this.a);
        }

        public b(java.lang.String str) {
            this.a = str;
        }
    }

    public static void a() {
        if (f() == null) {
            throw new java.lang.IllegalStateException(b);
        }
        f().clear();
    }

    public static void b(T60.j jVar) {
        if (jVar instanceof org.slf4j.helpers.t) {
            org.slf4j.helpers.p.f("Temporary mdcAdapter given by SubstituteServiceProvider.");
            org.slf4j.helpers.p.f("This mdcAdapter will be replaced after backend initialization has completed.");
        }
    }

    public static java.lang.String c(java.lang.String str) throws java.lang.IllegalArgumentException {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("key parameter cannot be null");
        }
        if (f() != null) {
            return f().get(str);
        }
        throw new java.lang.IllegalStateException(b);
    }

    public static java.util.Map<java.lang.String, java.lang.String> d() {
        if (f() != null) {
            return f().d();
        }
        throw new java.lang.IllegalStateException(b);
    }

    public static T60.g f() {
        if (d == null) {
            d = g();
        }
        return d;
    }

    public static T60.g g() {
        T60.j jVarN = R60.e.n();
        if (jVarN != null) {
            T60.g gVarC = jVarN.c();
            b(jVarN);
            return gVarC;
        }
        org.slf4j.helpers.p.b("Failed to find provider.");
        org.slf4j.helpers.p.b("Defaulting to no-operation MDCAdapter implementation.");
        return new org.slf4j.helpers.l();
    }

    public static java.lang.String h(java.lang.String str) {
        if (f() != null) {
            return f().a(str);
        }
        throw new java.lang.IllegalStateException(b);
    }

    public static void i(java.lang.String str, java.lang.String str2) {
        if (f() == null) {
            throw new java.lang.IllegalStateException(b);
        }
        f().c(str, str2);
    }

    public static void j(java.lang.String str, java.lang.String str2) throws java.lang.IllegalArgumentException {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("key parameter cannot be null");
        }
        if (f() == null) {
            throw new java.lang.IllegalStateException(b);
        }
        f().b(str, str2);
    }

    public static R60.g.b k(java.lang.String str, java.lang.String str2) throws java.lang.IllegalArgumentException {
        j(str, str2);
        return new R60.g.b(str);
    }

    public static void l(java.lang.String str) throws java.lang.IllegalArgumentException {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("key parameter cannot be null");
        }
        if (f() == null) {
            throw new java.lang.IllegalStateException(b);
        }
        f().remove(str);
    }

    public static void m(java.util.Map<java.lang.String, java.lang.String> map) {
        if (f() == null) {
            throw new java.lang.IllegalStateException(b);
        }
        f().e(map);
    }

    public static void n(T60.g gVar) {
        if (gVar == null) {
            throw new java.lang.IllegalStateException(b);
        }
        d = gVar;
    }

    public java.util.Deque<java.lang.String> e(java.lang.String str) {
        if (f() != null) {
            return f().f(str);
        }
        throw new java.lang.IllegalStateException(b);
    }
}
