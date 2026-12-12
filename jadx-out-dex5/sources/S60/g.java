package S60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g implements S60.f {
    public S60.e a;
    public java.util.List<R60.h> b;
    public java.lang.String c;
    public org.slf4j.helpers.r d;
    public java.lang.String e;
    public java.lang.String f;
    public java.lang.Object[] g;
    public java.util.List<S60.d> h;
    public long i;
    public java.lang.Throwable j;

    public void a(R60.h hVar) {
        if (hVar == null) {
            return;
        }
        if (this.b == null) {
            this.b = new java.util.ArrayList(2);
        }
        this.b.add(hVar);
    }

    public org.slf4j.helpers.r b() {
        return this.d;
    }

    @Override // S60.f
    public java.util.List<java.lang.Object> c() {
        java.lang.Object[] objArr = this.g;
        if (objArr == null) {
            return null;
        }
        return java.util.Arrays.asList(objArr);
    }

    @Override // S60.f
    public java.lang.Object[] d() {
        return this.g;
    }

    @Override // S60.f
    public java.util.List<R60.h> f() {
        return this.b;
    }

    @Override // S60.f
    public java.lang.String g() {
        return this.e;
    }

    @Override // S60.f
    public S60.e getLevel() {
        return this.a;
    }

    @Override // S60.f
    public java.lang.String getMessage() {
        return this.f;
    }

    @Override // S60.f
    public java.util.List<S60.d> h() {
        return this.h;
    }

    @Override // S60.f
    public long i() {
        return this.i;
    }

    @Override // S60.f
    public java.lang.String j() {
        return this.c;
    }

    @Override // S60.f
    public java.lang.Throwable k() {
        return this.j;
    }

    public void l(java.lang.Object[] objArr) {
        this.g = objArr;
    }

    public void m(S60.e eVar) {
        this.a = eVar;
    }

    public void n(org.slf4j.helpers.r rVar) {
        this.d = rVar;
    }

    public void o(java.lang.String str) {
        this.c = str;
    }

    public void p(java.lang.String str) {
        this.f = str;
    }

    public void q(java.lang.String str) {
        this.e = str;
    }

    public void r(java.lang.Throwable th) {
        this.j = th;
    }

    public void s(long j) {
        this.i = j;
    }
}
