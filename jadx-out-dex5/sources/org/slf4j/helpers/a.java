package org.slf4j.helpers;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class a implements R60.c, java.io.Serializable {
    public static final long b = -2529255052481744503L;
    public java.lang.String a;

    @Override // R60.c
    public void A(R60.h hVar, java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        if (c0(hVar)) {
            q0(S60.e.INFO, hVar, str, obj, obj2);
        }
    }

    @Override // R60.c
    public void B(R60.h hVar, java.lang.String str, java.lang.Throwable th) {
        if (w(hVar)) {
            t0(S60.e.ERROR, hVar, str, th);
        }
    }

    @Override // R60.c
    public void C(java.lang.String str, java.lang.Object obj) {
        if (a()) {
            u0(S60.e.INFO, null, str, obj);
        }
    }

    @Override // R60.c
    public void D(java.lang.String str, java.lang.Object obj) {
        if (e()) {
            u0(S60.e.WARN, null, str, obj);
        }
    }

    @Override // R60.c
    public void E(R60.h hVar, java.lang.String str, java.lang.Object obj) {
        if (c0(hVar)) {
            u0(S60.e.INFO, hVar, str, obj);
        }
    }

    @Override // R60.c
    public void F(java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        if (c()) {
            q0(S60.e.ERROR, null, str, obj, obj2);
        }
    }

    @Override // R60.c
    public void G(java.lang.String str, java.lang.Object obj) {
        if (f()) {
            u0(S60.e.DEBUG, null, str, obj);
        }
    }

    @Override // R60.c
    public void H(java.lang.String str, java.lang.Object obj) {
        if (c()) {
            u0(S60.e.ERROR, null, str, obj);
        }
    }

    @Override // R60.c
    public void M(java.lang.String str) {
        if (a()) {
            t0(S60.e.INFO, null, str, null);
        }
    }

    @Override // R60.c
    public void N(R60.h hVar, java.lang.String str, java.lang.Object... objArr) {
        if (j0(hVar)) {
            r0(S60.e.DEBUG, hVar, str, objArr);
        }
    }

    @Override // R60.c
    public void O(java.lang.String str) {
        if (g()) {
            t0(S60.e.TRACE, null, str, null);
        }
    }

    @Override // R60.c
    public void Q(R60.h hVar, java.lang.String str) {
        if (j0(hVar)) {
            t0(S60.e.DEBUG, hVar, str, null);
        }
    }

    @Override // R60.c
    public void R(R60.h hVar, java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        if (w(hVar)) {
            q0(S60.e.ERROR, hVar, str, obj, obj2);
        }
    }

    @Override // R60.c
    public void S(R60.h hVar, java.lang.String str, java.lang.Throwable th) {
        if (I(hVar)) {
            t0(S60.e.TRACE, hVar, str, th);
        }
    }

    @Override // R60.c
    public void T(R60.h hVar, java.lang.String str, java.lang.Object obj) {
        if (I(hVar)) {
            u0(S60.e.TRACE, hVar, str, obj);
        }
    }

    @Override // R60.c
    public void U(R60.h hVar, java.lang.String str) {
        if (K(hVar)) {
            t0(S60.e.WARN, hVar, str, null);
        }
    }

    @Override // R60.c
    public void X(R60.h hVar, java.lang.String str, java.lang.Object... objArr) {
        if (w(hVar)) {
            r0(S60.e.ERROR, hVar, str, objArr);
        }
    }

    @Override // R60.c
    public void a0(R60.h hVar, java.lang.String str, java.lang.Throwable th) {
        if (j0(hVar)) {
            t0(S60.e.DEBUG, hVar, str, th);
        }
    }

    @Override // R60.c
    public void b(java.lang.String str, java.lang.Throwable th) {
        if (c()) {
            t0(S60.e.ERROR, null, str, th);
        }
    }

    @Override // R60.c
    public void b0(R60.h hVar, java.lang.String str, java.lang.Throwable th) {
        if (c0(hVar)) {
            t0(S60.e.INFO, hVar, str, th);
        }
    }

    @Override // R60.c
    public void d(java.lang.String str, java.lang.Throwable th) {
        if (f()) {
            t0(S60.e.DEBUG, null, str, th);
        }
    }

    @Override // R60.c
    public void d0(java.lang.String str, java.lang.Object... objArr) {
        if (g()) {
            r0(S60.e.TRACE, null, str, objArr);
        }
    }

    @Override // R60.c
    public void debug(java.lang.String str, java.lang.Object... objArr) {
        if (f()) {
            r0(S60.e.DEBUG, null, str, objArr);
        }
    }

    @Override // R60.c
    public void error(java.lang.String str, java.lang.Object... objArr) {
        if (c()) {
            r0(S60.e.ERROR, null, str, objArr);
        }
    }

    @Override // R60.c
    public void f0(java.lang.String str, java.lang.Object obj) {
        if (g()) {
            u0(S60.e.TRACE, null, str, obj);
        }
    }

    @Override // R60.c
    public void g0(R60.h hVar, java.lang.String str) {
        if (c0(hVar)) {
            t0(S60.e.INFO, hVar, str, null);
        }
    }

    @Override // R60.c
    public java.lang.String getName() {
        return this.a;
    }

    @Override // R60.c
    public void h(java.lang.String str) {
        if (f()) {
            t0(S60.e.DEBUG, null, str, null);
        }
    }

    @Override // R60.c
    public void h0(R60.h hVar, java.lang.String str, java.lang.Object... objArr) {
        if (I(hVar)) {
            r0(S60.e.TRACE, hVar, str, objArr);
        }
    }

    @Override // R60.c
    public void i(java.lang.String str) {
        if (e()) {
            t0(S60.e.WARN, null, str, null);
        }
    }

    @Override // R60.c
    public void info(java.lang.String str, java.lang.Object... objArr) {
        if (a()) {
            r0(S60.e.INFO, null, str, objArr);
        }
    }

    @Override // R60.c
    public void j(R60.h hVar, java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        if (j0(hVar)) {
            q0(S60.e.DEBUG, hVar, str, obj, obj2);
        }
    }

    @Override // R60.c
    public void k(java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        if (f()) {
            q0(S60.e.DEBUG, null, str, obj, obj2);
        }
    }

    @Override // R60.c
    public void k0(R60.h hVar, java.lang.String str, java.lang.Object obj) {
        if (j0(hVar)) {
            u0(S60.e.DEBUG, hVar, str, obj);
        }
    }

    @Override // R60.c
    public void l(java.lang.String str) {
        if (c()) {
            t0(S60.e.ERROR, null, str, null);
        }
    }

    @Override // R60.c
    public void l0(R60.h hVar, java.lang.String str) {
        if (I(hVar)) {
            t0(S60.e.TRACE, hVar, str, null);
        }
    }

    @Override // R60.c
    public void m(R60.h hVar, java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        if (I(hVar)) {
            q0(S60.e.TRACE, hVar, str, obj, obj2);
        }
    }

    @Override // R60.c
    public void m0(R60.h hVar, java.lang.String str, java.lang.Object obj) {
        if (K(hVar)) {
            u0(S60.e.WARN, hVar, str, obj);
        }
    }

    @Override // R60.c
    public void n(java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        if (g()) {
            q0(S60.e.TRACE, null, str, obj, obj2);
        }
    }

    @Override // R60.c
    public void n0(R60.h hVar, java.lang.String str, java.lang.Throwable th) {
        if (K(hVar)) {
            t0(S60.e.WARN, hVar, str, th);
        }
    }

    @Override // R60.c
    public void o(java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        if (e()) {
            q0(S60.e.WARN, null, str, obj, obj2);
        }
    }

    public abstract java.lang.String o0();

    @Override // R60.c
    public void p(R60.h hVar, java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        if (K(hVar)) {
            q0(S60.e.WARN, hVar, str, obj, obj2);
        }
    }

    @Override // R60.c
    public void q(R60.h hVar, java.lang.String str, java.lang.Object... objArr) {
        if (K(hVar)) {
            r0(S60.e.WARN, hVar, str, objArr);
        }
    }

    public final void q0(S60.e eVar, R60.h hVar, java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        if (obj2 instanceof java.lang.Throwable) {
            s0(eVar, hVar, str, new java.lang.Object[]{obj}, (java.lang.Throwable) obj2);
        } else {
            s0(eVar, hVar, str, new java.lang.Object[]{obj, obj2}, null);
        }
    }

    @Override // R60.c
    public void r(java.lang.String str, java.lang.Throwable th) {
        if (a()) {
            t0(S60.e.INFO, null, str, th);
        }
    }

    public final void r0(S60.e eVar, R60.h hVar, java.lang.String str, java.lang.Object[] objArr) {
        java.lang.Throwable thM = org.slf4j.helpers.i.m(objArr);
        if (thM != null) {
            s0(eVar, hVar, str, org.slf4j.helpers.i.u(objArr), thM);
        } else {
            s0(eVar, hVar, str, objArr, null);
        }
    }

    @Override // R60.c
    public void s(java.lang.String str, java.lang.Throwable th) {
        if (e()) {
            t0(S60.e.WARN, null, str, th);
        }
    }

    public abstract void s0(S60.e eVar, R60.h hVar, java.lang.String str, java.lang.Object[] objArr, java.lang.Throwable th);

    @Override // R60.c
    public void t(R60.h hVar, java.lang.String str, java.lang.Object... objArr) {
        if (c0(hVar)) {
            r0(S60.e.INFO, hVar, str, objArr);
        }
    }

    public final void t0(S60.e eVar, R60.h hVar, java.lang.String str, java.lang.Throwable th) {
        s0(eVar, hVar, str, null, th);
    }

    @Override // R60.c
    public void u(java.lang.String str, java.lang.Throwable th) {
        if (g()) {
            t0(S60.e.TRACE, null, str, th);
        }
    }

    public final void u0(S60.e eVar, R60.h hVar, java.lang.String str, java.lang.Object obj) {
        s0(eVar, hVar, str, new java.lang.Object[]{obj}, null);
    }

    public java.lang.Object v0() throws java.io.ObjectStreamException {
        return R60.e.m(getName());
    }

    @Override // R60.c
    public void warn(java.lang.String str, java.lang.Object... objArr) {
        if (e()) {
            r0(S60.e.WARN, null, str, objArr);
        }
    }

    @Override // R60.c
    public void x(R60.h hVar, java.lang.String str) {
        if (w(hVar)) {
            t0(S60.e.ERROR, hVar, str, null);
        }
    }

    @Override // R60.c
    public void y(R60.h hVar, java.lang.String str, java.lang.Object obj) {
        if (w(hVar)) {
            u0(S60.e.ERROR, hVar, str, obj);
        }
    }

    @Override // R60.c
    public void z(java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        if (a()) {
            q0(S60.e.INFO, null, str, obj, obj2);
        }
    }
}
