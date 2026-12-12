package S60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c extends org.slf4j.helpers.g {
    public static final long g = -176083308134819629L;
    public static final boolean h = true;
    public java.lang.String d;
    public org.slf4j.helpers.r e;
    public java.util.Queue<S60.g> f;

    public c(org.slf4j.helpers.r rVar, java.util.Queue<S60.g> queue) {
        this.e = rVar;
        this.d = rVar.getName();
        this.f = queue;
    }

    @Override // R60.c
    public boolean a() {
        return true;
    }

    @Override // R60.c
    public boolean c() {
        return true;
    }

    @Override // R60.c
    public boolean e() {
        return true;
    }

    @Override // R60.c
    public boolean f() {
        return true;
    }

    @Override // R60.c
    public boolean g() {
        return true;
    }

    @Override // org.slf4j.helpers.a, R60.c
    public java.lang.String getName() {
        return this.d;
    }

    @Override // org.slf4j.helpers.a
    public java.lang.String o0() {
        return null;
    }

    @Override // org.slf4j.helpers.a
    public void s0(S60.e eVar, R60.h hVar, java.lang.String str, java.lang.Object[] objArr, java.lang.Throwable th) {
        S60.g gVar = new S60.g();
        gVar.s(java.lang.System.currentTimeMillis());
        gVar.m(eVar);
        gVar.n(this.e);
        gVar.o(this.d);
        if (hVar != null) {
            gVar.a(hVar);
        }
        gVar.p(str);
        gVar.q(java.lang.Thread.currentThread().getName());
        gVar.l(objArr);
        gVar.r(th);
        this.f.add(gVar);
    }
}
