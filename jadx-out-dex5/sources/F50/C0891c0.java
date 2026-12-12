package f50;

@Lw.m
@Mw.d("base::android")
/* renamed from: f50.c0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0891c0 {
    public static boolean a;

    /* renamed from: f50.c0$a */
    public interface a {
        boolean a();

        boolean b();

        boolean c();

        void d(boolean after);

        void e();

        boolean f();

        void g(java.lang.Object view);
    }

    public static boolean a() {
        return f50.C0893d0.h().f();
    }

    public static boolean b() {
        return f50.C0893d0.h().b();
    }

    public static boolean c() {
        return f50.C0893d0.h().a();
    }

    public static boolean d() {
        return f50.C0893d0.h().c();
    }

    public static void e() {
        f50.C0893d0.h().e();
    }

    public static void f(boolean allow) {
        a = allow;
    }

    public static void g(boolean after) {
        f50.C0893d0.h().d(after);
    }

    public static void h(android.view.View view) {
        if (a || android.os.Build.VERSION.SDK_INT >= 35) {
            f50.C0893d0.h().g(view);
        }
    }

    public static void i() {
        f50.C0893d0.h().g(new java.lang.Object());
    }
}
