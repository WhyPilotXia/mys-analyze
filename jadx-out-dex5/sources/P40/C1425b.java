package p40;

@java.lang.Deprecated
/* renamed from: p40.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1425b extends o40.AbstractC1232b {
    public final long f;
    public long g;
    public long h;
    public long i;

    public C1425b(a40.InterfaceC0497e interfaceC0497e, c40.C0547b c0547b, java.lang.ref.ReferenceQueue<java.lang.Object> referenceQueue) {
        super(interfaceC0497e, c0547b);
        if (c0547b == null) {
            throw new java.lang.IllegalArgumentException("HTTP route may not be null");
        }
        this.f = java.lang.System.currentTimeMillis();
        this.h = Long.MAX_VALUE;
        this.i = Long.MAX_VALUE;
    }

    @Override // o40.AbstractC1232b
    public void e() {
        super.e();
    }

    public final a40.s h() {
        return this.b;
    }

    public long i() {
        return this.f;
    }

    public long j() {
        return this.i;
    }

    public final c40.C0547b k() {
        return this.c;
    }

    public long l() {
        return this.g;
    }

    public long m() {
        return this.h;
    }

    public final p40.C1426c n() {
        return null;
    }

    public boolean o(long j) {
        return j >= this.i;
    }

    public void p(long j, java.util.concurrent.TimeUnit timeUnit) {
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        this.g = jCurrentTimeMillis;
        this.i = java.lang.Math.min(this.h, j > 0 ? jCurrentTimeMillis + timeUnit.toMillis(j) : Long.MAX_VALUE);
    }

    public C1425b(a40.InterfaceC0497e interfaceC0497e, c40.C0547b c0547b) {
        this(interfaceC0497e, c0547b, -1L, java.util.concurrent.TimeUnit.MILLISECONDS);
    }

    public C1425b(a40.InterfaceC0497e interfaceC0497e, c40.C0547b c0547b, long j, java.util.concurrent.TimeUnit timeUnit) {
        super(interfaceC0497e, c0547b);
        if (c0547b != null) {
            long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
            this.f = jCurrentTimeMillis;
            if (j > 0) {
                this.h = jCurrentTimeMillis + timeUnit.toMillis(j);
            } else {
                this.h = Long.MAX_VALUE;
            }
            this.i = this.h;
            return;
        }
        throw new java.lang.IllegalArgumentException("HTTP route may not be null");
    }
}
