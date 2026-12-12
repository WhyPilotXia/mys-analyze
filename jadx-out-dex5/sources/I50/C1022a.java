package i50;

@Lw.m
/* renamed from: i50.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1022a implements i50.InterfaceC1034m {
    public static final java.lang.String h = "CachingUmaRecorder";
    public static final int i = 256;

    @i.n0
    public static final int j = 256;
    public static final /* synthetic */ boolean k = false;
    public final java.util.concurrent.locks.ReentrantReadWriteLock a = new java.util.concurrent.locks.ReentrantReadWriteLock(false);

    @javax.annotation.concurrent.GuardedBy("mRwLock")
    public java.util.Map<java.lang.String, i50.C1022a.C0135a> b = new java.util.HashMap();
    public final java.util.concurrent.atomic.AtomicInteger c = new java.util.concurrent.atomic.AtomicInteger();

    @javax.annotation.concurrent.GuardedBy("mRwLock")
    public java.util.List<i50.C1022a.b> d = new java.util.ArrayList();

    @javax.annotation.concurrent.GuardedBy("mRwLock")
    public int e;

    @javax.annotation.concurrent.GuardedBy("mRwLock")
    public i50.InterfaceC1034m f;

    @javax.annotation.concurrent.GuardedBy("mRwLock")
    public java.util.List<org.chromium.base.Callback<java.lang.String>> g;

    @i.n0
    /* renamed from: i50.a$a, reason: collision with other inner class name */
    public static class C0135a {

        @i.n0
        public static final int g = 256;
        public static final /* synthetic */ boolean h = false;
        public final int a;
        public final java.lang.String b;
        public final int c;
        public final int d;
        public final int e;

        @javax.annotation.concurrent.GuardedBy("this")
        public final java.util.List<java.lang.Integer> f = new java.util.ArrayList(1);

        @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
        /* renamed from: i50.a$a$a, reason: collision with other inner class name */
        public @interface InterfaceC0136a {
            public static final int l1 = 1;
            public static final int m1 = 2;
            public static final int n1 = 3;
            public static final int o1 = 4;
        }

        public C0135a(int type, java.lang.String name, int min, int max, int numBuckets) {
            this.a = type;
            this.b = name;
            this.c = min;
            this.d = max;
            this.e = numBuckets;
        }

        public synchronized boolean b(int type, java.lang.String name, int sample, int min, int max, int numBuckets) {
            if (this.f.size() >= 256) {
                return false;
            }
            this.f.add(java.lang.Integer.valueOf(sample));
            return true;
        }

        public synchronized int c(i50.InterfaceC1034m recorder) {
            int size;
            try {
                int i = this.a;
                int i2 = 0;
                if (i == 1) {
                    for (int i3 = 0; i3 < this.f.size(); i3++) {
                        recorder.h(this.b, this.f.get(i3).intValue() != 0);
                    }
                } else if (i == 2) {
                    while (i2 < this.f.size()) {
                        recorder.i(this.b, this.f.get(i2).intValue(), this.c, this.d, this.e);
                        i2++;
                    }
                } else if (i == 3) {
                    while (i2 < this.f.size()) {
                        recorder.e(this.b, this.f.get(i2).intValue(), this.c, this.d, this.e);
                        i2++;
                    }
                } else if (i == 4) {
                    while (i2 < this.f.size()) {
                        recorder.f(this.b, this.f.get(i2).intValue());
                        i2++;
                    }
                }
                size = this.f.size();
                this.f.clear();
            } catch (java.lang.Throwable th) {
                throw th;
            }
            return size;
        }
    }

    /* renamed from: i50.a$b */
    public static class b {
        public final java.lang.String a;
        public final long b;

        public b(java.lang.String name, long elapsedRealtimeMillis) {
            this.a = name;
            this.b = elapsedRealtimeMillis;
        }

        public void a(i50.InterfaceC1034m recorder) {
            recorder.a(this.a, this.b);
        }
    }

    @Override // i50.InterfaceC1034m
    public void a(java.lang.String name, long elapsedRealtimeMillis) {
        this.a.readLock().lock();
        try {
            i50.InterfaceC1034m interfaceC1034m = this.f;
            if (interfaceC1034m != null) {
                interfaceC1034m.a(name, elapsedRealtimeMillis);
                return;
            }
            this.a.readLock().unlock();
            this.a.writeLock().lock();
            try {
                if (this.f != null) {
                    this.a.readLock().lock();
                    this.a.writeLock().unlock();
                    try {
                        this.f.a(name, elapsedRealtimeMillis);
                        return;
                    } finally {
                    }
                }
                if (this.d.size() < 256) {
                    this.d.add(new i50.C1022a.b(name, elapsedRealtimeMillis));
                } else {
                    this.e++;
                }
                if (this.g != null) {
                    for (int i2 = 0; i2 < this.g.size(); i2++) {
                        this.g.get(i2).d(name);
                    }
                }
                this.a.writeLock().unlock();
            } catch (java.lang.Throwable th) {
                this.a.writeLock().unlock();
                throw th;
            }
        } finally {
        }
    }

    @Override // i50.InterfaceC1034m
    @i.n0
    public java.util.List<i50.C1023b> b(java.lang.String name) {
        java.lang.Integer[] numArr;
        java.util.List<i50.C1023b> arrayList;
        this.a.readLock().lock();
        try {
            i50.InterfaceC1034m interfaceC1034m = this.f;
            if (interfaceC1034m != null) {
                arrayList = interfaceC1034m.b(name);
            } else {
                i50.C1022a.C0135a c0135a = this.b.get(name);
                if (c0135a == null) {
                    arrayList = java.util.Collections.emptyList();
                } else {
                    synchronized (c0135a) {
                        numArr = (java.lang.Integer[]) c0135a.f.toArray(new java.lang.Integer[0]);
                    }
                    java.util.Arrays.sort(numArr);
                    arrayList = new java.util.ArrayList<>();
                    int i2 = 0;
                    while (i2 < numArr.length) {
                        int iIntValue = numArr[i2].intValue();
                        int i3 = 0;
                        do {
                            i3++;
                            i2++;
                            if (i2 < numArr.length) {
                            }
                            arrayList.add(new i50.C1023b(iIntValue, iIntValue + 1, i3));
                        } while (numArr[i2].intValue() == iIntValue);
                        arrayList.add(new i50.C1023b(iIntValue, iIntValue + 1, i3));
                    }
                }
            }
            return arrayList;
        } finally {
            this.a.readLock().unlock();
        }
    }

    @Override // i50.InterfaceC1034m
    @i.n0
    public void c(org.chromium.base.Callback<java.lang.String> callback) {
        this.a.writeLock().lock();
        try {
            if (this.g == null) {
                this.g = new java.util.ArrayList();
            }
            this.g.add(callback);
            i50.InterfaceC1034m interfaceC1034m = this.f;
            if (interfaceC1034m != null) {
                interfaceC1034m.c(callback);
            }
            this.a.writeLock().unlock();
        } catch (java.lang.Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    @Override // i50.InterfaceC1034m
    @i.n0
    public void d(org.chromium.base.Callback<java.lang.String> callback) {
        this.a.writeLock().lock();
        try {
            java.util.List<org.chromium.base.Callback<java.lang.String>> list = this.g;
            if (list == null) {
                return;
            }
            list.remove(callback);
            i50.InterfaceC1034m interfaceC1034m = this.f;
            if (interfaceC1034m != null) {
                interfaceC1034m.d(callback);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }

    @Override // i50.InterfaceC1034m
    public void e(java.lang.String name, int sample, int min, int max, int numBuckets) {
        l(3, name, sample, min, max, numBuckets);
    }

    @Override // i50.InterfaceC1034m
    public void f(java.lang.String name, int sample) {
        l(4, name, sample, 0, 0, 0);
    }

    @Override // i50.InterfaceC1034m
    @i.n0
    public int g(java.lang.String name) {
        int size;
        this.a.readLock().lock();
        try {
            i50.InterfaceC1034m interfaceC1034m = this.f;
            if (interfaceC1034m != null) {
                return interfaceC1034m.g(name);
            }
            i50.C1022a.C0135a c0135a = this.b.get(name);
            if (c0135a == null) {
                this.a.readLock().unlock();
                return 0;
            }
            synchronized (c0135a) {
                size = c0135a.f.size();
            }
            return size;
        } finally {
            this.a.readLock().unlock();
        }
    }

    @Override // i50.InterfaceC1034m
    public void h(java.lang.String str, boolean z) {
        l(1, str, z ? 1 : 0, 0, 0, 0);
    }

    @Override // i50.InterfaceC1034m
    public void i(java.lang.String name, int sample, int min, int max, int numBuckets) {
        l(2, name, sample, min, max, numBuckets);
    }

    @Override // i50.InterfaceC1034m
    @i.n0
    public int j(java.lang.String name, int sample) {
        int i2;
        this.a.readLock().lock();
        try {
            i50.InterfaceC1034m interfaceC1034m = this.f;
            if (interfaceC1034m != null) {
                return interfaceC1034m.j(name, sample);
            }
            i50.C1022a.C0135a c0135a = this.b.get(name);
            if (c0135a == null) {
                return 0;
            }
            synchronized (c0135a) {
                i2 = 0;
                for (int i3 = 0; i3 < c0135a.f.size(); i3++) {
                    try {
                        if (((java.lang.Integer) c0135a.f.get(i3)).intValue() == sample) {
                            i2++;
                        }
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                }
            }
            return i2;
        } finally {
            this.a.readLock().unlock();
        }
    }

    @javax.annotation.concurrent.GuardedBy("mRwLock")
    public final void k(int type, java.lang.String name, int sample, int min, int max, int numBuckets) {
        i50.C1022a.C0135a c0135a = this.b.get(name);
        if (c0135a == null) {
            if (this.b.size() >= 256) {
                this.c.incrementAndGet();
                return;
            } else {
                i50.C1022a.C0135a c0135a2 = new i50.C1022a.C0135a(type, name, min, max, numBuckets);
                this.b.put(name, c0135a2);
                c0135a = c0135a2;
            }
        }
        if (c0135a.b(type, name, sample, min, max, numBuckets)) {
            return;
        }
        this.c.incrementAndGet();
    }

    public final void l(int type, java.lang.String name, int sample, int min, int max, int numBuckets) {
        if (r(type, name, sample, min, max, numBuckets)) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.f == null) {
                k(type, name, sample, min, max, numBuckets);
                return;
            }
            this.a.readLock().lock();
            try {
                o(type, name, sample, min, max, numBuckets);
            } finally {
                this.a.readLock().unlock();
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }

    @javax.annotation.concurrent.GuardedBy("mRwLock")
    public final void m(java.util.Map<java.lang.String, i50.C1022a.C0135a> cache, int droppedHistogramSampleCount) {
        int size = cache.size();
        java.util.Iterator<i50.C1022a.C0135a> it = cache.values().iterator();
        int iC = 0;
        while (it.hasNext()) {
            iC += it.next().c(this.f);
        }
        f50.C0909l0.w(h, "Flushed %d samples from %d histograms, %d samples were dropped.", java.lang.Integer.valueOf(iC), java.lang.Integer.valueOf(size), java.lang.Integer.valueOf(droppedHistogramSampleCount));
    }

    public final void n(java.util.List<i50.C1022a.b> cache, int droppedUserActionCount) {
        java.util.Iterator<i50.C1022a.b> it = cache.iterator();
        while (it.hasNext()) {
            it.next().a(this.f);
        }
        f50.C0909l0.v(h, "Flushed %d user action samples, %d samples were dropped.", java.lang.Integer.valueOf(cache.size()), java.lang.Integer.valueOf(droppedUserActionCount));
    }

    @javax.annotation.concurrent.GuardedBy("mRwLock")
    public final void o(int type, java.lang.String name, int sample, int min, int max, int numBuckets) {
        if (type == 1) {
            this.f.h(name, sample != 0);
            return;
        }
        if (type == 2) {
            this.f.i(name, sample, min, max, numBuckets);
            return;
        }
        if (type == 3) {
            this.f.e(name, sample, min, max, numBuckets);
        } else {
            if (type == 4) {
                this.f.f(name, sample);
                return;
            }
            throw new java.lang.UnsupportedOperationException("Unknown histogram type " + type);
        }
    }

    public i50.InterfaceC1034m p(final i50.InterfaceC1034m recorder) {
        java.util.Map<java.lang.String, i50.C1022a.C0135a> map;
        int andSet;
        this.a.writeLock().lock();
        try {
            i50.InterfaceC1034m interfaceC1034m = this.f;
            this.f = recorder;
            if (Kw.a.h) {
                q(interfaceC1034m, recorder);
            }
            if (recorder == null) {
                return interfaceC1034m;
            }
            java.util.List<i50.C1022a.b> list = null;
            int i2 = 0;
            if (this.b.isEmpty()) {
                map = null;
                andSet = 0;
            } else {
                map = this.b;
                this.b = new java.util.HashMap();
                andSet = this.c.getAndSet(0);
            }
            if (!this.d.isEmpty()) {
                list = this.d;
                this.d = new java.util.ArrayList();
                int i3 = this.e;
                this.e = 0;
                i2 = i3;
            }
            this.a.readLock().lock();
            if (map != null) {
                try {
                    m(map, andSet);
                } catch (java.lang.Throwable th) {
                    this.a.readLock().unlock();
                    throw th;
                }
            }
            if (list != null) {
                n(list, i2);
            }
            this.a.readLock().unlock();
            return interfaceC1034m;
        } finally {
            this.a.writeLock().unlock();
        }
    }

    @javax.annotation.concurrent.GuardedBy("mRwLock")
    @android.annotation.SuppressLint({"VisibleForTests"})
    public final void q(i50.InterfaceC1034m previousRecorder, i50.InterfaceC1034m newRecorder) {
        if (this.g == null) {
            return;
        }
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            if (previousRecorder != null) {
                previousRecorder.d(this.g.get(i2));
            }
            if (newRecorder != null) {
                newRecorder.c(this.g.get(i2));
            }
        }
    }

    public final boolean r(int type, java.lang.String name, int sample, int min, int max, int numBuckets) {
        this.a.readLock().lock();
        try {
            if (this.f != null) {
                o(type, name, sample, min, max, numBuckets);
            } else {
                i50.C1022a.C0135a c0135a = this.b.get(name);
                if (c0135a == null) {
                    this.a.readLock().unlock();
                    return false;
                }
                if (!c0135a.b(type, name, sample, min, max, numBuckets)) {
                    this.c.incrementAndGet();
                }
            }
            return true;
        } finally {
            this.a.readLock().unlock();
        }
    }
}
