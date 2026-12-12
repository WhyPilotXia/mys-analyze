package Js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e {

    @D60.l
    public final java.util.concurrent.atomic.AtomicLong a = new java.util.concurrent.atomic.AtomicLong(0);

    @D60.l
    public final java.util.concurrent.atomic.AtomicLong b = new java.util.concurrent.atomic.AtomicLong(0);

    @D60.l
    public final java.util.concurrent.atomic.AtomicLong c = new java.util.concurrent.atomic.AtomicLong(0);

    @D60.l
    public final java.util.concurrent.atomic.AtomicLong d = new java.util.concurrent.atomic.AtomicLong(0);

    @D60.l
    public final java.util.concurrent.atomic.AtomicLong e = new java.util.concurrent.atomic.AtomicLong(0);

    @D60.l
    public final java.util.concurrent.atomic.AtomicLong f = new java.util.concurrent.atomic.AtomicLong(0);

    @D60.l
    public final java.util.concurrent.atomic.AtomicLong g = new java.util.concurrent.atomic.AtomicLong(0);

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Js.j.values().length];
            try {
                iArr[Js.j.LIGHT.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[Js.j.MEDIUM.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[Js.j.HEAVY.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[Js.j.EXTREME.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    @D60.l
    public final java.util.concurrent.atomic.AtomicLong a() {
        return this.e;
    }

    @D60.l
    public final java.util.concurrent.atomic.AtomicLong b() {
        return this.d;
    }

    @D60.l
    public final java.util.concurrent.atomic.AtomicLong c() {
        return this.c;
    }

    @D60.l
    public final java.util.concurrent.atomic.AtomicLong d() {
        return this.a;
    }

    @D60.l
    public final java.util.concurrent.atomic.AtomicLong e() {
        return this.f;
    }

    @D60.l
    public final java.util.concurrent.atomic.AtomicLong f() {
        return this.b;
    }

    public final long g() {
        return this.g.get();
    }

    @D60.l
    public final java.util.concurrent.atomic.AtomicLong h() {
        return this.g;
    }

    public final long i() {
        return this.a.get() + this.b.get() + this.c.get() + this.d.get();
    }

    public final void j() {
        this.a.set(0L);
        this.b.set(0L);
        this.c.set(0L);
        this.d.set(0L);
        this.e.set(0L);
        this.g.set(0L);
    }

    public final void k() {
        this.e.incrementAndGet();
    }

    public final void l(@D60.l Js.k kVar) {
        kotlin.jvm.internal.K.p(kVar, "jankRecord");
        Js.j jVarH = kVar.h();
        int i = jVarH == null ? -1 : Js.e.a.a[jVarH.ordinal()];
        if (i == 1) {
            this.a.incrementAndGet();
        } else if (i == 2) {
            this.b.incrementAndGet();
        } else if (i == 3) {
            this.c.incrementAndGet();
        } else if (i == 4) {
            this.d.incrementAndGet();
        }
        long jG = kVar.g() - Js.f.a.b();
        if (jG > 0) {
            this.g.addAndGet(jG);
            java.util.concurrent.atomic.AtomicLong atomicLong = this.f;
            atomicLong.set(java.lang.Math.max(jG, atomicLong.get()));
        }
    }
}
