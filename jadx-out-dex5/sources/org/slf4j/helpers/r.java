package org.slf4j.helpers;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class r implements R60.c {
    public final java.lang.String a;
    public volatile R60.c b;
    public java.lang.Boolean c;
    public java.lang.reflect.Method d;
    public S60.c e;
    public final java.util.Queue<S60.g> f;
    public final boolean g;

    public r(java.lang.String str, java.util.Queue<S60.g> queue, boolean z) {
        this.a = str;
        this.f = queue;
        this.g = z;
    }

    @Override // R60.c
    public void A(R60.h hVar, java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        P().A(hVar, str, obj, obj2);
    }

    @Override // R60.c
    public void B(R60.h hVar, java.lang.String str, java.lang.Throwable th) {
        P().B(hVar, str, th);
    }

    @Override // R60.c
    public void C(java.lang.String str, java.lang.Object obj) {
        P().C(str, obj);
    }

    @Override // R60.c
    public void D(java.lang.String str, java.lang.Object obj) {
        P().D(str, obj);
    }

    @Override // R60.c
    public void E(R60.h hVar, java.lang.String str, java.lang.Object obj) {
        P().E(hVar, str, obj);
    }

    @Override // R60.c
    public void F(java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        P().F(str, obj, obj2);
    }

    @Override // R60.c
    public void G(java.lang.String str, java.lang.Object obj) {
        P().G(str, obj);
    }

    @Override // R60.c
    public void H(java.lang.String str, java.lang.Object obj) {
        P().H(str, obj);
    }

    @Override // R60.c
    public boolean I(R60.h hVar) {
        return P().I(hVar);
    }

    @Override // R60.c
    public T60.f J() {
        return P().J();
    }

    @Override // R60.c
    public boolean K(R60.h hVar) {
        return P().K(hVar);
    }

    @Override // R60.c
    public void M(java.lang.String str) {
        P().M(str);
    }

    @Override // R60.c
    public void N(R60.h hVar, java.lang.String str, java.lang.Object... objArr) {
        P().N(hVar, str, objArr);
    }

    @Override // R60.c
    public void O(java.lang.String str) {
        P().O(str);
    }

    public R60.c P() {
        return this.b != null ? this.b : this.g ? org.slf4j.helpers.j.d : o0();
    }

    @Override // R60.c
    public void Q(R60.h hVar, java.lang.String str) {
        P().Q(hVar, str);
    }

    @Override // R60.c
    public void R(R60.h hVar, java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        P().R(hVar, str, obj, obj2);
    }

    @Override // R60.c
    public void S(R60.h hVar, java.lang.String str, java.lang.Throwable th) {
        P().S(hVar, str, th);
    }

    @Override // R60.c
    public void T(R60.h hVar, java.lang.String str, java.lang.Object obj) {
        P().T(hVar, str, obj);
    }

    @Override // R60.c
    public void U(R60.h hVar, java.lang.String str) {
        P().U(hVar, str);
    }

    @Override // R60.c
    public T60.f V() {
        return P().V();
    }

    @Override // R60.c
    public T60.f W() {
        return P().W();
    }

    @Override // R60.c
    public void X(R60.h hVar, java.lang.String str, java.lang.Object... objArr) {
        P().X(hVar, str, objArr);
    }

    @Override // R60.c
    public T60.f Y(S60.e eVar) {
        return P().Y(eVar);
    }

    @Override // R60.c
    public boolean Z(S60.e eVar) {
        return P().Z(eVar);
    }

    @Override // R60.c
    public boolean a() {
        return P().a();
    }

    @Override // R60.c
    public void a0(R60.h hVar, java.lang.String str, java.lang.Throwable th) {
        P().a0(hVar, str, th);
    }

    @Override // R60.c
    public void b(java.lang.String str, java.lang.Throwable th) {
        P().b(str, th);
    }

    @Override // R60.c
    public void b0(R60.h hVar, java.lang.String str, java.lang.Throwable th) {
        P().b0(hVar, str, th);
    }

    @Override // R60.c
    public boolean c() {
        return P().c();
    }

    @Override // R60.c
    public boolean c0(R60.h hVar) {
        return P().c0(hVar);
    }

    @Override // R60.c
    public void d(java.lang.String str, java.lang.Throwable th) {
        P().d(str, th);
    }

    @Override // R60.c
    public void d0(java.lang.String str, java.lang.Object... objArr) {
        P().d0(str, objArr);
    }

    @Override // R60.c
    public void debug(java.lang.String str, java.lang.Object... objArr) {
        P().debug(str, objArr);
    }

    @Override // R60.c
    public boolean e() {
        return P().e();
    }

    @Override // R60.c
    public T60.f e0() {
        return P().e0();
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.a.equals(((org.slf4j.helpers.r) obj).a);
    }

    @Override // R60.c
    public void error(java.lang.String str, java.lang.Object... objArr) {
        P().error(str, objArr);
    }

    @Override // R60.c
    public boolean f() {
        return P().f();
    }

    @Override // R60.c
    public void f0(java.lang.String str, java.lang.Object obj) {
        P().f0(str, obj);
    }

    @Override // R60.c
    public boolean g() {
        return P().g();
    }

    @Override // R60.c
    public void g0(R60.h hVar, java.lang.String str) {
        P().g0(hVar, str);
    }

    @Override // R60.c
    public java.lang.String getName() {
        return this.a;
    }

    @Override // R60.c
    public void h(java.lang.String str) {
        P().h(str);
    }

    @Override // R60.c
    public void h0(R60.h hVar, java.lang.String str, java.lang.Object... objArr) {
        P().h0(hVar, str, objArr);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // R60.c
    public void i(java.lang.String str) {
        P().i(str);
    }

    @Override // R60.c
    public T60.f i0() {
        return P().i0();
    }

    @Override // R60.c
    public void info(java.lang.String str, java.lang.Object... objArr) {
        P().info(str, objArr);
    }

    @Override // R60.c
    public void j(R60.h hVar, java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        P().j(hVar, str, obj, obj2);
    }

    @Override // R60.c
    public boolean j0(R60.h hVar) {
        return P().j0(hVar);
    }

    @Override // R60.c
    public void k(java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        P().k(str, obj, obj2);
    }

    @Override // R60.c
    public void k0(R60.h hVar, java.lang.String str, java.lang.Object obj) {
        P().k0(hVar, str, obj);
    }

    @Override // R60.c
    public void l(java.lang.String str) {
        P().l(str);
    }

    @Override // R60.c
    public void l0(R60.h hVar, java.lang.String str) {
        P().l0(hVar, str);
    }

    @Override // R60.c
    public void m(R60.h hVar, java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        P().m(hVar, str, obj, obj2);
    }

    @Override // R60.c
    public void m0(R60.h hVar, java.lang.String str, java.lang.Object obj) {
        P().m0(hVar, str, obj);
    }

    @Override // R60.c
    public void n(java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        P().n(str, obj, obj2);
    }

    @Override // R60.c
    public void n0(R60.h hVar, java.lang.String str, java.lang.Throwable th) {
        P().n0(hVar, str, th);
    }

    @Override // R60.c
    public void o(java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        P().o(str, obj, obj2);
    }

    public final R60.c o0() {
        if (this.e == null) {
            this.e = new S60.c(this, this.f);
        }
        return this.e;
    }

    @Override // R60.c
    public void p(R60.h hVar, java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        P().p(hVar, str, obj, obj2);
    }

    public boolean p0() {
        java.lang.Boolean bool = this.c;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.d = this.b.getClass().getMethod("log", S60.f.class);
            this.c = java.lang.Boolean.TRUE;
        } catch (java.lang.NoSuchMethodException unused) {
            this.c = java.lang.Boolean.FALSE;
        }
        return this.c.booleanValue();
    }

    @Override // R60.c
    public void q(R60.h hVar, java.lang.String str, java.lang.Object... objArr) {
        P().q(hVar, str, objArr);
    }

    public boolean q0() {
        return this.b instanceof org.slf4j.helpers.j;
    }

    @Override // R60.c
    public void r(java.lang.String str, java.lang.Throwable th) {
        P().r(str, th);
    }

    public boolean r0() {
        return this.b == null;
    }

    @Override // R60.c
    public void s(java.lang.String str, java.lang.Throwable th) {
        P().s(str, th);
    }

    public void s0(S60.f fVar) {
        if (p0()) {
            try {
                this.d.invoke(this.b, fVar);
            } catch (java.lang.IllegalAccessException | java.lang.IllegalArgumentException | java.lang.reflect.InvocationTargetException unused) {
            }
        }
    }

    @Override // R60.c
    public void t(R60.h hVar, java.lang.String str, java.lang.Object... objArr) {
        P().t(hVar, str, objArr);
    }

    public void t0(R60.c cVar) {
        this.b = cVar;
    }

    @Override // R60.c
    public void u(java.lang.String str, java.lang.Throwable th) {
        P().u(str, th);
    }

    @Override // R60.c
    public T60.f v(S60.e eVar) {
        return P().v(eVar);
    }

    @Override // R60.c
    public boolean w(R60.h hVar) {
        return P().w(hVar);
    }

    @Override // R60.c
    public void warn(java.lang.String str, java.lang.Object... objArr) {
        P().warn(str, objArr);
    }

    @Override // R60.c
    public void x(R60.h hVar, java.lang.String str) {
        P().x(hVar, str);
    }

    @Override // R60.c
    public void y(R60.h hVar, java.lang.String str, java.lang.Object obj) {
        P().y(hVar, str, obj);
    }

    @Override // R60.c
    public void z(java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        P().z(str, obj, obj2);
    }
}
