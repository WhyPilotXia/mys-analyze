package at;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class f {

    @D60.l
    public static final at.f a = new at.f();
    public static boolean b;

    @D60.m
    public static at.f.a c;

    public interface a {
        boolean a(@D60.l java.lang.String str, @D60.l java.lang.String str2);

        boolean logD(@D60.l java.lang.String str, @D60.l java.lang.String str2);
    }

    public final void a(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, e60.C0805v.i);
        kotlin.jvm.internal.K.p(str2, "message");
        at.f.a aVar = c;
        if ((aVar == null || !aVar.logD(str, str2)) && b) {
            android.util.Log.d(str, str2);
        }
    }

    public final void b(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, e60.C0805v.i);
        kotlin.jvm.internal.K.p(str2, "message");
        at.f.a aVar = c;
        if ((aVar == null || !aVar.a(str, str2)) && b) {
            android.util.Log.e(str, str2);
        }
    }

    public final void c(boolean z) {
        b = z;
    }

    public final void d(@D60.l at.f.a aVar) {
        kotlin.jvm.internal.K.p(aVar, "logInterface");
        c = aVar;
    }
}
