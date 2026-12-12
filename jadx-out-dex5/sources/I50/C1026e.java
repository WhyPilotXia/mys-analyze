package i50;

@Mw.b("crbug.com/993421")
@Nw.a
/* renamed from: i50.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1026e implements i50.C1025d.a {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static i50.C1025d.a m() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new i50.C1026e() : (i50.C1025d.a) obj;
    }

    public static void n(i50.C1025d.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // i50.C1025d.a
    public void a(java.lang.String name, long millisSinceEvent) {
        Mw.c.R0(name, millisSinceEvent);
    }

    @Override // i50.C1025d.a
    public long[] b(java.lang.String name) {
        return (long[]) Mw.c.K0(name);
    }

    @Override // i50.C1025d.a
    public void c(long snapshotPtr) {
        Mw.c.J0(snapshotPtr);
    }

    @Override // i50.C1025d.a
    public long d(org.chromium.base.Callback callback) {
        return Mw.c.H0(callback);
    }

    @Override // i50.C1025d.a
    public long e(java.lang.String name, long nativeHint, boolean sample) {
        return Mw.c.N0(name, nativeHint, sample);
    }

    @Override // i50.C1025d.a
    public int f(java.lang.String name, long snapshotPtr) {
        return Mw.c.L0(name, snapshotPtr);
    }

    @Override // i50.C1025d.a
    public long g() {
        return Mw.c.I0();
    }

    @Override // i50.C1025d.a
    public int h(java.lang.String name, int sample, long snapshotPtr) {
        return Mw.c.M0(name, sample, snapshotPtr);
    }

    @Override // i50.C1025d.a
    public void i(long callbackId) {
        Mw.c.S0(callbackId);
    }

    @Override // i50.C1025d.a
    public long j(java.lang.String name, long nativeHint, int sample) {
        return Mw.c.Q0(name, nativeHint, sample);
    }

    @Override // i50.C1025d.a
    public long k(java.lang.String name, long nativeHint, int sample, int min, int max, int numBuckets) {
        return Mw.c.O0(name, nativeHint, sample, min, max, numBuckets);
    }

    @Override // i50.C1025d.a
    public long l(java.lang.String name, long nativeHint, int sample, int min, int max, int numBuckets) {
        return Mw.c.P0(name, nativeHint, sample, min, max, numBuckets);
    }
}
