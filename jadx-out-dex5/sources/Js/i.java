package Js;

@kotlin.jvm.internal.r0({"SMAP\nJankDetectionEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JankDetectionEngine.kt\ncom/mihoyo/metrics/frame/jank/JankDetectionEngine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,348:1\n1#2:349\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class i {

    @D60.l
    public static final Js.i.a r = new Js.i.a(null);

    @D60.l
    public static final java.lang.String s = "JankDetectionEngine";

    @D60.l
    public final java.lang.String a;

    @D60.l
    public final java.lang.String b;

    @D60.l
    public final android.os.HandlerThread c;

    @D60.l
    public final android.os.Handler d;

    @D60.l
    public final android.os.Handler e;

    @D60.l
    public final java.util.concurrent.atomic.AtomicLong f;
    public long g;

    @D60.l
    public final Js.e h;

    @D60.l
    public final Js.e i;

    @D60.l
    public final java.util.concurrent.atomic.AtomicBoolean j;

    @D60.l
    public final java.util.concurrent.atomic.AtomicLong k;

    @D60.m
    public java.lang.Runnable l;

    @D60.l
    public final Js.e m;
    public boolean n;

    @D60.l
    public final java.util.concurrent.atomic.AtomicLong o;

    @D60.l
    public final java.util.concurrent.atomic.AtomicLong p;
    public long q;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public i(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "pageName");
        kotlin.jvm.internal.K.p(str2, "platform");
        this.a = str;
        this.b = str2;
        android.os.HandlerThread handlerThread = new android.os.HandlerThread("JankDetectionThread");
        handlerThread.start();
        this.c = handlerThread;
        this.d = new android.os.Handler(handlerThread.getLooper());
        this.e = new android.os.Handler(android.os.Looper.getMainLooper());
        this.f = new java.util.concurrent.atomic.AtomicLong(android.os.SystemClock.elapsedRealtime());
        this.h = new Js.e();
        this.i = new Js.e();
        this.j = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.k = new java.util.concurrent.atomic.AtomicLong(0L);
        this.m = new Js.e();
        this.o = new java.util.concurrent.atomic.AtomicLong(0L);
        this.p = new java.util.concurrent.atomic.AtomicLong(0L);
    }

    public static /* synthetic */ void d(Js.i iVar, Js.e eVar, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            eVar = null;
        }
        iVar.c(eVar);
    }

    public static final void e(com.mihoyo.metrics.bean.ContinuousJankMetricsData continuousJankMetricsData) {
        kotlin.jvm.internal.K.p(continuousJankMetricsData, "$continuousJankData");
        Hs.a.a.a(continuousJankMetricsData);
    }

    public static final void m(Js.i iVar, Js.k kVar, long j) {
        kotlin.jvm.internal.K.p(iVar, "this$0");
        kotlin.jvm.internal.K.p(kVar, "$jankRecord");
        iVar.n(kVar, j);
    }

    public final void c(Js.e eVar) {
        if (this.j.get()) {
            long jG = this.m.g();
            if (jG <= Js.f.a.c()) {
                p();
                return;
            }
            if (eVar != null) {
                eVar.k();
            }
            final com.mihoyo.metrics.bean.ContinuousJankMetricsData continuousJankMetricsDataJ = j(this.k.get(), android.os.SystemClock.elapsedRealtime(), jG, this.n);
            this.e.post(new java.lang.Runnable() { // from class: Js.g
                @Override // java.lang.Runnable
                public final void run() {
                    Js.i.e(continuousJankMetricsDataJ);
                }
            });
            p();
        }
    }

    public final void f(Js.k kVar) {
        Js.f fVar = Js.f.a;
        if (fVar.d() <= 0) {
            return;
        }
        long jI = kVar.i();
        if (!this.j.get()) {
            q(jI, kVar.j());
        } else if (jI - this.k.get() >= fVar.d()) {
            c(kVar.j() ? this.h : this.i);
        }
    }

    public final void g() {
        java.lang.Runnable runnable = this.l;
        if (runnable != null) {
            this.d.removeCallbacks(runnable);
        }
        this.c.quitSafely();
        this.o.set(0L);
        this.p.set(0L);
        this.h.j();
        this.i.j();
        this.m.j();
        this.j.set(false);
        this.k.set(0L);
        this.n = false;
        this.q = 0L;
    }

    public final void h() {
        if (this.j.get()) {
            d(this, null, 1, null);
        }
    }

    public final void i() {
        this.g = android.os.SystemClock.elapsedRealtime();
        if (this.j.get()) {
            h();
        }
        o(true);
        o(false);
    }

    public final com.mihoyo.metrics.bean.ContinuousJankMetricsData j(long j, long j2, long j3, boolean z) {
        return new com.mihoyo.metrics.bean.ContinuousJankMetricsData(j, j2, j3, this.m.e().get(), this.p.get(), this.m.i(), z, this.a, this.b, Js.f.a.a());
    }

    public final Js.j k(long j) {
        Js.f fVar = Js.f.a;
        if (j >= fVar.f()) {
            return Js.j.EXTREME;
        }
        if (j >= fVar.g()) {
            return Js.j.HEAVY;
        }
        if (j >= fVar.j()) {
            return Js.j.MEDIUM;
        }
        if (j >= fVar.i()) {
            return Js.j.LIGHT;
        }
        return null;
    }

    public final void l(long j) {
        this.o.incrementAndGet();
        long j2 = this.q;
        if (j2 == 0) {
            this.q = j;
            return;
        }
        this.q = j;
        final long j3 = (j - j2) / f50.U0.h;
        if (this.j.get()) {
            this.p.incrementAndGet();
        }
        final Js.k kVar = new Js.k(android.os.SystemClock.elapsedRealtime(), j3, k(j3), Is.b.a.b());
        this.d.post(new java.lang.Runnable() { // from class: Js.h
            @Override // java.lang.Runnable
            public final void run() {
                Js.i.m(this.a, kVar, j3);
            }
        });
    }

    public final void n(Js.k kVar, long j) {
        if (kVar.h() != null) {
            (kVar.j() ? this.h : this.i).l(kVar);
        }
        Js.f fVar = Js.f.a;
        if (j >= fVar.b()) {
            if (this.j.get() && fVar.d() > 0) {
                this.m.l(kVar);
                this.p.incrementAndGet();
            }
            f(kVar);
        }
    }

    public final void o(boolean z) {
        Js.e eVar = z ? this.h : this.i;
        long j = this.f.get();
        long j2 = this.g;
        int i = (int) this.o.get();
        int i2 = (int) eVar.i();
        int i3 = (int) eVar.d().get();
        int i4 = (int) eVar.f().get();
        int i5 = (int) eVar.c().get();
        int i6 = (int) eVar.b().get();
        int i7 = (int) eVar.a().get();
        java.lang.String str = this.a;
        java.lang.String str2 = this.b;
        Js.f fVar = Js.f.a;
        Hs.a.a.b(new com.mihoyo.metrics.bean.FrameJankMetricsData(j, j2, i, i2, i3, i4, i5, i6, i7, z, str, str2, fVar.h(), fVar.a()));
    }

    public final void p() {
        this.j.set(false);
        this.k.set(0L);
        this.p.set(0L);
        this.m.j();
    }

    public final void q(long j, boolean z) {
        if (this.j.get()) {
            h();
        }
        this.j.set(true);
        this.k.set(j);
        this.n = z;
        this.m.j();
    }
}
