package Rt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface b {

    public static final class a {
        public static void a(@D60.l Rt.b bVar, @D60.l Ut.a aVar, @D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.m Rt.c cVar, @D60.l Rt.d dVar) {
            kotlin.jvm.internal.K.p(bVar, "this");
            kotlin.jvm.internal.K.p(aVar, "payChannel");
            kotlin.jvm.internal.K.p(activity, "activity");
            kotlin.jvm.internal.K.p(str, "payInfo");
            kotlin.jvm.internal.K.p(dVar, "payResultCallback");
            bVar.a(aVar.ordinal(), activity, str, cVar, dVar);
        }
    }

    void a(int i, @D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.m Rt.c cVar, @D60.l Rt.d dVar);

    void b(@D60.l Ut.a aVar, @D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.m Rt.c cVar, @D60.l Rt.d dVar);
}
