package vs;

@x0.v(parameters = 1)
/* renamed from: vs.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1765a implements Au.b {
    public static final int a = 0;

    @D60.l
    public Au.b.a a(@D60.l yu.h hVar, @D60.l java.lang.String str, @D60.l zu.e eVar) {
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(str, "jSJsonParams");
        kotlin.jvm.internal.K.p(eVar, "method");
        return b(hVar, com.mihoyo.hyperion.web2.bean.JSParams.Companion.parse(str), eVar);
    }

    @D60.l
    public abstract Au.b.a b(@D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams, @D60.l zu.e eVar);
}
