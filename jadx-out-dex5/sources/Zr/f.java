package Zr;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class f {
    public static boolean c;
    public static boolean d;

    @D60.l
    public static final Zr.f a = new Zr.f();
    public static boolean b = true;

    @D60.l
    public static java.lang.String e = Zr.i.a.e();
    public static float f = 1.0f;

    @D60.l
    public static java.util.ArrayList<java.lang.Float> g = Ny.H.s(new java.lang.Float[]{java.lang.Float.valueOf(0.75f), java.lang.Float.valueOf(1.0f), java.lang.Float.valueOf(1.25f), java.lang.Float.valueOf(1.5f), java.lang.Float.valueOf(2.0f)});
    public static final int h = 8;

    public final boolean a() {
        Re.l0 l0Var = Re.l0.a;
        l0Var.d();
        if (!l0Var.k()) {
            return false;
        }
        if (l0Var.o()) {
            if (Zr.i.a.b() == Zr.d.NONE) {
                return false;
            }
        } else if (Zr.i.a.b() != Zr.d.ALL) {
            return false;
        }
        return true;
    }

    @D60.l
    public final java.lang.String b() {
        return e;
    }

    public final boolean c() {
        return Zr.i.a.h();
    }

    public final boolean d() {
        return c;
    }

    @D60.l
    public final java.util.ArrayList<java.lang.Float> e() {
        return g;
    }

    public final boolean f() {
        return d;
    }

    @D60.l
    public final java.io.File g() {
        java.io.File file = new java.io.File(Re.p.b().getCacheDir(), "MiHoYoVideoCache/");
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            java.io.File file2 = new java.io.File(android.os.Environment.getExternalStorageDirectory() + "/MiHoYoVideoCache/");
            if (file2.exists()) {
                fz.s.c0(file2);
            }
        } catch (java.lang.Exception e2) {
            e2.printStackTrace();
        }
        return file;
    }

    public final float h() {
        return f;
    }

    public final boolean i() {
        return b;
    }

    public final void j(boolean z) {
        b = z;
    }

    public final void k(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "value");
        e = str;
        Zr.i.a.j(str);
    }

    public final void l(boolean z) {
        c = z;
    }

    public final void m(@D60.l java.util.ArrayList<java.lang.Float> arrayList) {
        kotlin.jvm.internal.K.p(arrayList, "<set-?>");
        g = arrayList;
    }

    public final void n(boolean z) {
        d = z;
    }

    public final void o(float f2) {
        f = f2;
    }
}
