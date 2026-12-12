package Vs;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {

    @D60.l
    public static final Vs.b a = new Vs.b();

    public final void a(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, e60.C0805v.i);
        kotlin.jvm.internal.K.p(str2, "message");
        et.C0843B c0843b = et.C0843B.a;
        if (c0843b.i(str, str2) || !c0843b.h()) {
            return;
        }
        android.util.Log.d(str, str2);
    }

    public final void b(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, e60.C0805v.i);
        kotlin.jvm.internal.K.p(str2, "message");
        et.C0843B c0843b = et.C0843B.a;
        if (c0843b.i(str, str2) || !c0843b.h()) {
            return;
        }
        android.util.Log.e(str, str2);
    }
}
