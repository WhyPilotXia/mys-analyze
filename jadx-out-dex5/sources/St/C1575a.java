package st;

/* renamed from: st.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1575a {

    @D60.l
    public static final st.C1575a a = new st.C1575a();

    @D60.l
    public static final java.lang.String b = "HoYoRouter";

    public final void a(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        nt.C1213b c1213bA = nt.C1215d.a.a();
        if (c1213bA == null || !c1213bA.b()) {
            return;
        }
        android.util.Log.d(b, str);
    }

    public final void b(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        nt.C1213b c1213bA = nt.C1215d.a.a();
        if (c1213bA == null || !c1213bA.b()) {
            return;
        }
        android.util.Log.e(b, str);
    }

    public final void c(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        nt.C1213b c1213bA = nt.C1215d.a.a();
        if (c1213bA == null || !c1213bA.b()) {
            return;
        }
        android.util.Log.i(b, str);
    }

    public final void d(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        nt.C1213b c1213bA = nt.C1215d.a.a();
        if (c1213bA == null || !c1213bA.b()) {
            return;
        }
        android.util.Log.v(b, str);
    }

    public final void e(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        nt.C1213b c1213bA = nt.C1215d.a.a();
        if (c1213bA == null || !c1213bA.b()) {
            return;
        }
        android.util.Log.w(b, str);
    }

    public final void f(kotlin.jvm.functions.Function0<Ky.N0> function0) {
        nt.C1213b c1213bA = nt.C1215d.a.a();
        if (c1213bA == null || !c1213bA.b()) {
            return;
        }
        function0.invoke();
    }
}
