package nt;

/* renamed from: nt.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1215d {

    @D60.l
    public static final nt.C1215d a = new nt.C1215d();

    @D60.l
    public static final kotlin.Lazy b = Ky.G.c(nt.C1215d.a.d);

    @D60.m
    public static nt.C1213b c;

    /* renamed from: nt.d$a */
    public static final class a extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<nt.C1216e> {
        public static final nt.C1215d.a d = new nt.C1215d.a();

        public a() {
            super(0);
        }

        @D60.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final nt.C1216e invoke() {
            return new nt.C1216e();
        }
    }

    public static /* synthetic */ void d(nt.C1215d c1215d, android.app.Application application, nt.C1213b c1213b, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            c1213b = null;
        }
        c1215d.c(application, c1213b);
    }

    @D60.m
    public final nt.C1213b a() {
        return c;
    }

    public final nt.C1216e b() {
        return (nt.C1216e) b.getValue();
    }

    public final void c(@D60.l android.app.Application application, @D60.m nt.C1213b c1213b) {
        kotlin.jvm.internal.K.p(application, "app");
        c = c1213b;
        kt.C1093b c1093b = kt.C1093b.a;
        c1093b.q(a.b());
        c1093b.g(application);
        c1093b.l(application);
    }

    public final void e(@D60.m nt.C1213b c1213b) {
        c = c1213b;
    }
}
