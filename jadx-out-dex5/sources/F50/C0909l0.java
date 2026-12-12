package f50;

@Lw.m
/* renamed from: f50.l0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0909l0 {
    public static final int a = 7;
    public static final int b = 3;
    public static final int c = 6;
    public static final int d = 4;
    public static final int e = 2;
    public static final int f = 5;

    @Lw.a
    public static void A(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4, java.lang.Object param5, java.lang.Object param6, java.lang.Throwable t) {
        android.util.Log.i(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4, param5, param6), t);
    }

    @Lw.a
    public static void B(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4, java.lang.Object param5, java.lang.Throwable t) {
        android.util.Log.i(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4, param5), t);
    }

    @Lw.a
    public static void C(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4, java.lang.Throwable t) {
        android.util.Log.i(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4), t);
    }

    @Lw.a
    public static void D(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Throwable t) {
        android.util.Log.i(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3), t);
    }

    @Lw.a
    public static void E(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Throwable t) {
        android.util.Log.i(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2), t);
    }

    @Lw.a
    public static void F(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Throwable t) {
        android.util.Log.i(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1), t);
    }

    @Lw.a
    public static void G(java.lang.String tag, java.lang.String message, java.lang.Throwable t) {
        android.util.Log.i(J(tag), message, t);
    }

    public static void H(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object... args) {
        java.lang.Throwable thS = s(args);
        java.lang.String strQ = q(messageTemplate, thS, args);
        java.lang.String strJ = J(tag);
        if (thS != null) {
            android.util.Log.i(strJ, strQ, thS);
        } else {
            android.util.Log.i(strJ, strQ);
        }
    }

    @Lw.a
    public static boolean I(java.lang.String tag, int level) {
        return Kw.a.l || android.util.Log.isLoggable(tag, level);
    }

    @Lw.a
    public static java.lang.String J(java.lang.String tag) {
        return "cn_" + tag;
    }

    public static void K(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object... args) {
        if (I(tag, 2)) {
            java.lang.Throwable thS = s(args);
            java.lang.String strQ = q(messageTemplate, thS, args);
            java.lang.String strJ = J(tag);
            if (thS != null) {
                android.util.Log.v(strJ, strQ, thS);
            } else {
                android.util.Log.v(strJ, strQ);
            }
        }
    }

    @Lw.a
    public static void L(java.lang.String tag, java.lang.String message) {
        android.util.Log.w(J(tag), message);
    }

    @Lw.a
    public static void M(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1) {
        android.util.Log.w(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1));
    }

    @Lw.a
    public static void N(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2) {
        android.util.Log.w(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2));
    }

    @Lw.a
    public static void O(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3) {
        android.util.Log.w(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3));
    }

    @Lw.a
    public static void P(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4) {
        android.util.Log.w(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4));
    }

    @Lw.a
    public static void Q(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4, java.lang.Object param5) {
        android.util.Log.w(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4, param5));
    }

    @Lw.a
    public static void R(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4, java.lang.Object param5, java.lang.Object param6) {
        android.util.Log.w(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4, param5, param6));
    }

    @Lw.a
    public static void S(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4, java.lang.Object param5, java.lang.Object param6, java.lang.Throwable t) {
        android.util.Log.w(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4, param5, param6), t);
    }

    @Lw.a
    public static void T(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4, java.lang.Object param5, java.lang.Throwable t) {
        android.util.Log.w(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4, param5), t);
    }

    @Lw.a
    public static void U(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4, java.lang.Throwable t) {
        android.util.Log.w(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4), t);
    }

    @Lw.a
    public static void V(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Throwable t) {
        android.util.Log.w(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3), t);
    }

    @Lw.a
    public static void W(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Throwable t) {
        android.util.Log.w(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2), t);
    }

    @Lw.a
    public static void X(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Throwable t) {
        android.util.Log.w(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1), t);
    }

    @Lw.a
    public static void Y(java.lang.String tag, java.lang.String message, java.lang.Throwable t) {
        android.util.Log.w(J(tag), message, t);
    }

    public static void Z(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object... args) {
        java.lang.Throwable thS = s(args);
        java.lang.String strQ = q(messageTemplate, thS, args);
        java.lang.String strJ = J(tag);
        if (thS != null) {
            android.util.Log.w(strJ, strQ, thS);
        } else {
            android.util.Log.w(strJ, strQ);
        }
    }

    public static void a(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object... args) {
        if (I(tag, 3)) {
            java.lang.Throwable thS = s(args);
            java.lang.String strQ = q(messageTemplate, thS, args);
            java.lang.String strJ = J(tag);
            if (thS != null) {
                android.util.Log.d(strJ, strQ, thS);
            } else {
                android.util.Log.d(strJ, strQ);
            }
        }
    }

    @Lw.a
    public static void a0(java.lang.String tag, java.lang.String message) {
        android.util.Log.wtf(J(tag), message);
    }

    @Lw.a
    public static void b(java.lang.String tag, java.lang.String message) {
        android.util.Log.e(J(tag), message);
    }

    @Lw.a
    public static void b0(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1) {
        android.util.Log.wtf(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1));
    }

    @Lw.a
    public static void c(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1) {
        android.util.Log.e(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1));
    }

    @Lw.a
    public static void c0(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2) {
        android.util.Log.wtf(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2));
    }

    @Lw.a
    public static void d(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2) {
        android.util.Log.e(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2));
    }

    @Lw.a
    public static void d0(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3) {
        android.util.Log.wtf(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3));
    }

    @Lw.a
    public static void e(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3) {
        android.util.Log.e(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3));
    }

    @Lw.a
    public static void e0(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4) {
        android.util.Log.wtf(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4));
    }

    @Lw.a
    public static void f(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4) {
        android.util.Log.e(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4));
    }

    @Lw.a
    public static void f0(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4, java.lang.Object param5) {
        android.util.Log.wtf(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4, param5));
    }

    @Lw.a
    public static void g(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4, java.lang.Object param5) {
        android.util.Log.e(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4, param5));
    }

    @Lw.a
    public static void g0(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4, java.lang.Object param5, java.lang.Object param6) {
        android.util.Log.wtf(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4, param5, param6));
    }

    @Lw.a
    public static void h(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4, java.lang.Object param5, java.lang.Object param6) {
        android.util.Log.e(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4, param5, param6));
    }

    @Lw.a
    public static void h0(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4, java.lang.Object param5, java.lang.Object param6, java.lang.Throwable t) {
        android.util.Log.wtf(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4, param5, param6), t);
    }

    @Lw.a
    public static void i(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4, java.lang.Object param5, java.lang.Object param6, java.lang.Throwable t) {
        android.util.Log.e(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4, param5, param6), t);
    }

    @Lw.a
    public static void i0(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4, java.lang.Object param5, java.lang.Throwable t) {
        android.util.Log.wtf(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4, param5), t);
    }

    @Lw.a
    public static void j(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4, java.lang.Object param5, java.lang.Throwable t) {
        android.util.Log.e(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4, param5), t);
    }

    @Lw.a
    public static void j0(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4, java.lang.Throwable t) {
        android.util.Log.wtf(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4), t);
    }

    @Lw.a
    public static void k(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4, java.lang.Throwable t) {
        android.util.Log.e(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4), t);
    }

    @Lw.a
    public static void k0(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Throwable t) {
        android.util.Log.wtf(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3), t);
    }

    @Lw.a
    public static void l(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Throwable t) {
        android.util.Log.e(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3), t);
    }

    @Lw.a
    public static void l0(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Throwable t) {
        android.util.Log.wtf(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2), t);
    }

    @Lw.a
    public static void m(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Throwable t) {
        android.util.Log.e(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2), t);
    }

    @Lw.a
    public static void m0(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Throwable t) {
        android.util.Log.wtf(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1), t);
    }

    @Lw.a
    public static void n(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Throwable t) {
        android.util.Log.e(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1), t);
    }

    @Lw.a
    public static void n0(java.lang.String tag, java.lang.String message, java.lang.Throwable t) {
        android.util.Log.wtf(J(tag), message, t);
    }

    @Lw.a
    public static void o(java.lang.String tag, java.lang.String message, java.lang.Throwable t) {
        android.util.Log.e(J(tag), message, t);
    }

    public static void o0(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object... args) {
        java.lang.Throwable thS = s(args);
        java.lang.String strQ = q(messageTemplate, thS, args);
        java.lang.String strJ = J(tag);
        if (thS != null) {
            android.util.Log.wtf(strJ, strQ, thS);
        } else {
            android.util.Log.wtf(strJ, strQ);
        }
    }

    public static void p(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object... args) {
        java.lang.Throwable thS = s(args);
        java.lang.String strQ = q(messageTemplate, thS, args);
        java.lang.String strJ = J(tag);
        if (thS != null) {
            android.util.Log.e(strJ, strQ, thS);
        } else {
            android.util.Log.e(strJ, strQ);
        }
    }

    public static java.lang.String q(java.lang.String messageTemplate, java.lang.Throwable tr, java.lang.Object[] params) {
        return params != null ? ((tr != null || params.length <= 0) && params.length <= 1) ? messageTemplate : java.lang.String.format(java.util.Locale.US, messageTemplate, params) : messageTemplate;
    }

    public static java.lang.String r(java.lang.Throwable tr) {
        return android.util.Log.getStackTraceString(tr);
    }

    public static java.lang.Throwable s(java.lang.Object[] args) {
        if (args == null || args.length == 0) {
            return null;
        }
        java.lang.Object obj = args[args.length - 1];
        if (obj instanceof java.lang.Throwable) {
            return (java.lang.Throwable) obj;
        }
        return null;
    }

    @Lw.a
    public static void t(java.lang.String tag, java.lang.String message) {
        android.util.Log.i(J(tag), message);
    }

    @Lw.a
    public static void u(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1) {
        android.util.Log.i(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1));
    }

    @Lw.a
    public static void v(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2) {
        android.util.Log.i(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2));
    }

    @Lw.a
    public static void w(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3) {
        android.util.Log.i(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3));
    }

    @Lw.a
    public static void x(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4) {
        android.util.Log.i(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4));
    }

    @Lw.a
    public static void y(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4, java.lang.Object param5) {
        android.util.Log.i(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4, param5));
    }

    @Lw.a
    public static void z(java.lang.String tag, java.lang.String messageTemplate, java.lang.Object param1, java.lang.Object param2, java.lang.Object param3, java.lang.Object param4, java.lang.Object param5, java.lang.Object param6) {
        android.util.Log.i(J(tag), java.lang.String.format(java.util.Locale.US, messageTemplate, param1, param2, param3, param4, param5, param6));
    }
}
