package S60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a implements S60.f {
    public R60.c a;
    public S60.e b;
    public java.lang.String c;
    public java.util.List<R60.h> d;
    public java.util.List<java.lang.Object> e;
    public java.util.List<S60.d> f;
    public java.lang.Throwable g;
    public java.lang.String h;
    public long i;
    public java.lang.String j;

    public a(S60.e eVar, R60.c cVar) {
        this.a = cVar;
        this.b = eVar;
    }

    public void a(java.lang.Object obj) {
        n().add(obj);
    }

    public void b(java.lang.Object... objArr) {
        n().addAll(java.util.Arrays.asList(objArr));
    }

    @Override // S60.f
    public java.util.List<java.lang.Object> c() {
        return this.e;
    }

    @Override // S60.f
    public java.lang.Object[] d() {
        java.util.List<java.lang.Object> list = this.e;
        if (list == null) {
            return null;
        }
        return list.toArray();
    }

    @Override // S60.f
    public java.lang.String e() {
        return this.j;
    }

    @Override // S60.f
    public java.util.List<R60.h> f() {
        return this.d;
    }

    @Override // S60.f
    public java.lang.String g() {
        return this.h;
    }

    @Override // S60.f
    public S60.e getLevel() {
        return this.b;
    }

    @Override // S60.f
    public java.lang.String getMessage() {
        return this.c;
    }

    @Override // S60.f
    public java.util.List<S60.d> h() {
        return this.f;
    }

    @Override // S60.f
    public long i() {
        return this.i;
    }

    @Override // S60.f
    public java.lang.String j() {
        return this.a.getName();
    }

    @Override // S60.f
    public java.lang.Throwable k() {
        return this.g;
    }

    public void l(java.lang.String str, java.lang.Object obj) {
        o().add(new S60.d(str, obj));
    }

    public void m(R60.h hVar) {
        if (this.d == null) {
            this.d = new java.util.ArrayList(2);
        }
        this.d.add(hVar);
    }

    public final java.util.List<java.lang.Object> n() {
        if (this.e == null) {
            this.e = new java.util.ArrayList(3);
        }
        return this.e;
    }

    public final java.util.List<S60.d> o() {
        if (this.f == null) {
            this.f = new java.util.ArrayList(4);
        }
        return this.f;
    }

    public void p(java.lang.String str) {
        this.j = str;
    }

    public void q(java.lang.String str) {
        this.c = str;
    }

    public void r(java.lang.Throwable th) {
        this.g = th;
    }

    public void s(long j) {
        this.i = j;
    }
}
