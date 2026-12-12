package v40;

@Q30.c
/* renamed from: v40.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1661j extends v40.AbstractC1652a implements P30.w {
    public P30.L c;
    public P30.InterfaceC0313m d;
    public P30.J e;
    public java.util.Locale f;

    public C1661j(P30.L l, P30.J j, java.util.Locale locale) {
        if (l == null) {
            throw new java.lang.IllegalArgumentException("Status line may not be null.");
        }
        this.c = l;
        this.e = j;
        this.f = locale == null ? java.util.Locale.getDefault() : locale;
    }

    public java.lang.String D(int i) {
        P30.J j = this.e;
        if (j == null) {
            return null;
        }
        return j.a(i, this.f);
    }

    @Override // P30.s
    public P30.I a() {
        return this.c.a();
    }

    @Override // P30.w
    public void b(P30.InterfaceC0313m interfaceC0313m) {
        this.d = interfaceC0313m;
    }

    @Override // P30.w
    public P30.InterfaceC0313m c() {
        return this.d;
    }

    @Override // P30.w
    public void d(java.lang.String str) {
        if (str != null && (str.indexOf(10) >= 0 || str.indexOf(13) >= 0)) {
            throw new java.lang.IllegalArgumentException("Line break in reason phrase.");
        }
        this.c = new v40.C1667p(this.c.a(), this.c.getStatusCode(), str);
    }

    @Override // P30.w
    public java.util.Locale getLocale() {
        return this.f;
    }

    @Override // P30.w
    public void i(int i) {
        this.c = new v40.C1667p(this.c.a(), i, D(i));
    }

    @Override // P30.w
    public void n(P30.L l) {
        if (l == null) {
            throw new java.lang.IllegalArgumentException("Status line may not be null");
        }
        this.c = l;
    }

    @Override // P30.w
    public P30.L r() {
        return this.c;
    }

    @Override // P30.w
    public void setLocale(java.util.Locale locale) {
        if (locale == null) {
            throw new java.lang.IllegalArgumentException("Locale may not be null.");
        }
        this.f = locale;
        int statusCode = this.c.getStatusCode();
        this.c = new v40.C1667p(this.c.a(), statusCode, D(statusCode));
    }

    @Override // P30.w
    public void t(P30.I i, int i2, java.lang.String str) {
        this.c = new v40.C1667p(i, i2, str);
    }

    public java.lang.String toString() {
        return this.c + org.eclipse.jgit.transport.M.c + this.a;
    }

    @Override // P30.w
    public void x(P30.I i, int i2) {
        this.c = new v40.C1667p(i, i2, D(i2));
    }

    public C1661j(P30.L l) {
        this(l, (P30.J) null, (java.util.Locale) null);
    }

    public C1661j(P30.I i, int i2, java.lang.String str) {
        this(new v40.C1667p(i, i2, str), (P30.J) null, (java.util.Locale) null);
    }
}
