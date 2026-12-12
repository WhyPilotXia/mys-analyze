package i50;

@Lw.m
@Mw.d("base::android")
/* renamed from: i50.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1025d implements i50.InterfaceC1034m {
    public static final /* synthetic */ boolean c = false;
    public final java.util.Map<java.lang.String, java.lang.Long> a = java.util.Collections.synchronizedMap(new java.util.HashMap());
    public java.util.Map<org.chromium.base.Callback<java.lang.String>, java.lang.Long> b;

    /* renamed from: i50.d$a */
    public interface a {
        void a(java.lang.String name, long millisSinceEvent);

        long[] b(java.lang.String name);

        void c(long snapshotPtr);

        long d(org.chromium.base.Callback<java.lang.String> callback);

        long e(java.lang.String name, long nativeHint, boolean sample);

        int f(java.lang.String name, long snapshotPtr);

        long g();

        int h(java.lang.String name, int sample, long snapshotPtr);

        void i(long callbackId);

        long j(java.lang.String name, long nativeHint, int sample);

        long k(java.lang.String name, long nativeHint, int sample, int min, int max, int numBuckets);

        long l(java.lang.String name, long nativeHint, int sample, int min, int max, int numBuckets);
    }

    @Override // i50.InterfaceC1034m
    public void a(java.lang.String name, long elapsedRealtimeMillis) {
        i50.C1026e.m().a(name, f50.U0.c() - elapsedRealtimeMillis);
    }

    @Override // i50.InterfaceC1034m
    public java.util.List<i50.C1023b> b(java.lang.String name) {
        long[] jArrB = i50.C1026e.m().b(name);
        java.util.ArrayList arrayList = new java.util.ArrayList(jArrB.length);
        for (int i = 0; i < jArrB.length; i += 3) {
            arrayList.add(new i50.C1023b((int) jArrB[i], jArrB[i + 1], (int) jArrB[i + 2]));
        }
        return arrayList;
    }

    @Override // i50.InterfaceC1034m
    public void c(org.chromium.base.Callback<java.lang.String> callback) {
        long jD = i50.C1026e.m().d(callback);
        if (this.b == null) {
            this.b = java.util.Collections.synchronizedMap(new java.util.HashMap());
        }
        this.b.put(callback, java.lang.Long.valueOf(jD));
    }

    @Override // i50.InterfaceC1034m
    public void d(org.chromium.base.Callback<java.lang.String> callback) {
        java.lang.Long lRemove;
        java.util.Map<org.chromium.base.Callback<java.lang.String>, java.lang.Long> map = this.b;
        if (map == null || (lRemove = map.remove(callback)) == null) {
            return;
        }
        i50.C1026e.m().i(lRemove.longValue());
    }

    @Override // i50.InterfaceC1034m
    public void e(java.lang.String name, int sample, int min, int max, int numBuckets) {
        long jK = k(name);
        l(name, jK, i50.C1026e.m().l(name, jK, sample, min, max, numBuckets));
    }

    @Override // i50.InterfaceC1034m
    public void f(java.lang.String name, int sample) {
        long jK = k(name);
        l(name, jK, i50.C1026e.m().j(name, jK, sample));
    }

    @Override // i50.InterfaceC1034m
    public int g(java.lang.String name) {
        return i50.C1026e.m().f(name, 0L);
    }

    @Override // i50.InterfaceC1034m
    public void h(java.lang.String name, boolean sample) {
        long jK = k(name);
        l(name, jK, i50.C1026e.m().e(name, jK, sample));
    }

    @Override // i50.InterfaceC1034m
    public void i(java.lang.String name, int sample, int min, int max, int numBuckets) {
        long jK = k(name);
        l(name, jK, i50.C1026e.m().k(name, jK, sample, min, max, numBuckets));
    }

    @Override // i50.InterfaceC1034m
    public int j(java.lang.String name, int sample) {
        return i50.C1026e.m().h(name, sample, 0L);
    }

    public final long k(java.lang.String name) {
        java.lang.Long l = this.a.get(name);
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    public final void l(java.lang.String name, long oldHint, long newHint) {
        if (oldHint != newHint) {
            this.a.put(name, java.lang.Long.valueOf(newHint));
        }
    }
}
