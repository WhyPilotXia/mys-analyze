package org.slf4j.helpers;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class h extends org.slf4j.helpers.n implements R60.c {
    public static final long c = 9044267456635152283L;

    @Override // R60.c
    public void A(R60.h hVar, java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        z(str, obj, obj2);
    }

    @Override // R60.c
    public void B(R60.h hVar, java.lang.String str, java.lang.Throwable th) {
        b(str, th);
    }

    @Override // R60.c
    public void E(R60.h hVar, java.lang.String str, java.lang.Object obj) {
        C(str, obj);
    }

    @Override // R60.c
    public boolean I(R60.h hVar) {
        return g();
    }

    @Override // R60.c
    public boolean K(R60.h hVar) {
        return e();
    }

    @Override // R60.c
    public void N(R60.h hVar, java.lang.String str, java.lang.Object... objArr) {
        debug(str, objArr);
    }

    @Override // R60.c
    public void Q(R60.h hVar, java.lang.String str) {
        h(str);
    }

    @Override // R60.c
    public void R(R60.h hVar, java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        F(str, obj, obj2);
    }

    @Override // R60.c
    public void S(R60.h hVar, java.lang.String str, java.lang.Throwable th) {
        u(str, th);
    }

    @Override // R60.c
    public void T(R60.h hVar, java.lang.String str, java.lang.Object obj) {
        f0(str, obj);
    }

    @Override // R60.c
    public void U(R60.h hVar, java.lang.String str) {
        i(str);
    }

    @Override // R60.c
    public void X(R60.h hVar, java.lang.String str, java.lang.Object... objArr) {
        error(str, objArr);
    }

    @Override // R60.c
    public void a0(R60.h hVar, java.lang.String str, java.lang.Throwable th) {
        d(str, th);
    }

    @Override // R60.c
    public void b0(R60.h hVar, java.lang.String str, java.lang.Throwable th) {
        r(str, th);
    }

    @Override // R60.c
    public boolean c0(R60.h hVar) {
        return a();
    }

    @Override // R60.c
    public void g0(R60.h hVar, java.lang.String str) {
        M(str);
    }

    @Override // org.slf4j.helpers.n, R60.c
    public /* bridge */ /* synthetic */ java.lang.String getName() {
        return super.getName();
    }

    @Override // R60.c
    public void h0(R60.h hVar, java.lang.String str, java.lang.Object... objArr) {
        d0(str, objArr);
    }

    @Override // R60.c
    public void j(R60.h hVar, java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        k(str, obj, obj2);
    }

    @Override // R60.c
    public boolean j0(R60.h hVar) {
        return f();
    }

    @Override // R60.c
    public void k0(R60.h hVar, java.lang.String str, java.lang.Object obj) {
        G(str, obj);
    }

    @Override // R60.c
    public void l0(R60.h hVar, java.lang.String str) {
        O(str);
    }

    @Override // R60.c
    public void m(R60.h hVar, java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        n(str, obj, obj2);
    }

    @Override // R60.c
    public void m0(R60.h hVar, java.lang.String str, java.lang.Object obj) {
        D(str, obj);
    }

    @Override // R60.c
    public void n0(R60.h hVar, java.lang.String str, java.lang.Throwable th) {
        s(str, th);
    }

    @Override // R60.c
    public void p(R60.h hVar, java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        o(str, obj, obj2);
    }

    @Override // R60.c
    public void q(R60.h hVar, java.lang.String str, java.lang.Object... objArr) {
        warn(str, objArr);
    }

    @Override // R60.c
    public void t(R60.h hVar, java.lang.String str, java.lang.Object... objArr) {
        info(str, objArr);
    }

    public java.lang.String toString() {
        return getClass().getName() + "(" + getName() + ")";
    }

    @Override // R60.c
    public boolean w(R60.h hVar) {
        return c();
    }

    @Override // R60.c
    public void x(R60.h hVar, java.lang.String str) {
        l(str);
    }

    @Override // R60.c
    public void y(R60.h hVar, java.lang.String str, java.lang.Object obj) {
        H(str, obj);
    }
}
