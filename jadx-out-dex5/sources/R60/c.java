package R60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface c {
    public static final java.lang.String W1 = "ROOT";

    void A(R60.h hVar, java.lang.String str, java.lang.Object obj, java.lang.Object obj2);

    void B(R60.h hVar, java.lang.String str, java.lang.Throwable th);

    void C(java.lang.String str, java.lang.Object obj);

    void D(java.lang.String str, java.lang.Object obj);

    void E(R60.h hVar, java.lang.String str, java.lang.Object obj);

    void F(java.lang.String str, java.lang.Object obj, java.lang.Object obj2);

    void G(java.lang.String str, java.lang.Object obj);

    void H(java.lang.String str, java.lang.Object obj);

    boolean I(R60.h hVar);

    @org.slf4j.helpers.e
    default T60.f J() {
        return f() ? v(S60.e.DEBUG) : T60.i.a();
    }

    boolean K(R60.h hVar);

    void M(java.lang.String str);

    void N(R60.h hVar, java.lang.String str, java.lang.Object... objArr);

    void O(java.lang.String str);

    void Q(R60.h hVar, java.lang.String str);

    void R(R60.h hVar, java.lang.String str, java.lang.Object obj, java.lang.Object obj2);

    void S(R60.h hVar, java.lang.String str, java.lang.Throwable th);

    void T(R60.h hVar, java.lang.String str, java.lang.Object obj);

    void U(R60.h hVar, java.lang.String str);

    @org.slf4j.helpers.e
    default T60.f V() {
        return a() ? v(S60.e.INFO) : T60.i.a();
    }

    @org.slf4j.helpers.e
    default T60.f W() {
        return e() ? v(S60.e.WARN) : T60.i.a();
    }

    void X(R60.h hVar, java.lang.String str, java.lang.Object... objArr);

    @org.slf4j.helpers.e
    default T60.f Y(S60.e eVar) {
        return Z(eVar) ? v(eVar) : T60.i.a();
    }

    default boolean Z(S60.e eVar) {
        int i = eVar.toInt();
        if (i == 0) {
            return g();
        }
        if (i == 10) {
            return f();
        }
        if (i == 20) {
            return a();
        }
        if (i == 30) {
            return e();
        }
        if (i == 40) {
            return c();
        }
        throw new java.lang.IllegalArgumentException("Level [" + eVar + "] not recognized.");
    }

    boolean a();

    void a0(R60.h hVar, java.lang.String str, java.lang.Throwable th);

    void b(java.lang.String str, java.lang.Throwable th);

    void b0(R60.h hVar, java.lang.String str, java.lang.Throwable th);

    boolean c();

    boolean c0(R60.h hVar);

    void d(java.lang.String str, java.lang.Throwable th);

    void d0(java.lang.String str, java.lang.Object... objArr);

    void debug(java.lang.String str, java.lang.Object... objArr);

    boolean e();

    @org.slf4j.helpers.e
    default T60.f e0() {
        return c() ? v(S60.e.ERROR) : T60.i.a();
    }

    void error(java.lang.String str, java.lang.Object... objArr);

    boolean f();

    void f0(java.lang.String str, java.lang.Object obj);

    boolean g();

    void g0(R60.h hVar, java.lang.String str);

    java.lang.String getName();

    void h(java.lang.String str);

    void h0(R60.h hVar, java.lang.String str, java.lang.Object... objArr);

    void i(java.lang.String str);

    @org.slf4j.helpers.e
    default T60.f i0() {
        return g() ? v(S60.e.TRACE) : T60.i.a();
    }

    void info(java.lang.String str, java.lang.Object... objArr);

    void j(R60.h hVar, java.lang.String str, java.lang.Object obj, java.lang.Object obj2);

    boolean j0(R60.h hVar);

    void k(java.lang.String str, java.lang.Object obj, java.lang.Object obj2);

    void k0(R60.h hVar, java.lang.String str, java.lang.Object obj);

    void l(java.lang.String str);

    void l0(R60.h hVar, java.lang.String str);

    void m(R60.h hVar, java.lang.String str, java.lang.Object obj, java.lang.Object obj2);

    void m0(R60.h hVar, java.lang.String str, java.lang.Object obj);

    void n(java.lang.String str, java.lang.Object obj, java.lang.Object obj2);

    void n0(R60.h hVar, java.lang.String str, java.lang.Throwable th);

    void o(java.lang.String str, java.lang.Object obj, java.lang.Object obj2);

    void p(R60.h hVar, java.lang.String str, java.lang.Object obj, java.lang.Object obj2);

    void q(R60.h hVar, java.lang.String str, java.lang.Object... objArr);

    void r(java.lang.String str, java.lang.Throwable th);

    void s(java.lang.String str, java.lang.Throwable th);

    void t(R60.h hVar, java.lang.String str, java.lang.Object... objArr);

    void u(java.lang.String str, java.lang.Throwable th);

    default T60.f v(S60.e eVar) {
        return new T60.b(this, eVar);
    }

    boolean w(R60.h hVar);

    void warn(java.lang.String str, java.lang.Object... objArr);

    void x(R60.h hVar, java.lang.String str);

    void y(R60.h hVar, java.lang.String str, java.lang.Object obj);

    void z(java.lang.String str, java.lang.Object obj, java.lang.Object obj2);
}
