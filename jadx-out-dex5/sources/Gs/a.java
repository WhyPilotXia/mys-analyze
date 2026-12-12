package Gs;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {

    @D60.l
    public static final Gs.a a = new Gs.a();

    @D60.m
    public static kotlin.jvm.functions.Function2<? super java.lang.String, ? super com.mihoyo.metrics.bean.MetricsResult, Ky.N0> b;

    @D60.m
    public static Ls.a c;

    @D60.m
    public final Ls.a a() {
        return c;
    }

    @D60.m
    public final kotlin.jvm.functions.Function2<java.lang.String, com.mihoyo.metrics.bean.MetricsResult, Ky.N0> b() {
        return b;
    }

    public final void c(boolean z, int i, long j, long j2, long j3, long j4, int i2, long j5, long j6, long j7) {
        Js.f fVar = Js.f.a;
        fVar.o(z);
        fVar.r(i);
        fVar.s(j);
        fVar.t(j2);
        fVar.q(j3);
        fVar.p(j4);
        fVar.k(i2);
        fVar.l(j5);
        fVar.n(j6);
        fVar.m(j7);
    }

    public final void e(@D60.l Ls.a aVar) {
        kotlin.jvm.internal.K.p(aVar, "logInterface");
        c = aVar;
    }

    public final void f(@D60.l kotlin.jvm.functions.Function2<? super java.lang.String, ? super com.mihoyo.metrics.bean.MetricsResult, Ky.N0> function2) {
        kotlin.jvm.internal.K.p(function2, Mt.a.b);
        b = function2;
    }

    public final void g(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, e60.C0805v.i);
        kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        Ls.a aVar = c;
        if (aVar != null) {
            aVar.logD(str, str2);
        }
    }

    public final void h(@D60.m kotlin.jvm.functions.Function2<? super java.lang.String, ? super com.mihoyo.metrics.bean.MetricsResult, Ky.N0> function2) {
        b = function2;
    }
}
