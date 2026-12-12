package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b0<K, V> {
    public volatile int c;
    public int d;
    public java.util.concurrent.locks.Lock a = new java.util.concurrent.locks.ReentrantLock();
    public java.util.Map<K, v60.b0.a<K, V>> b = new java.util.concurrent.ConcurrentHashMap();
    public volatile long e = 0;

    public static class a<K, V> {
        public final K a;
        public final V b;
        public volatile long c;
        public long d;

        public a(K k, V v, long j) {
            this.a = k;
            this.b = v;
            this.c = j;
        }

        public void e() {
            this.d = this.c;
        }

        public java.lang.String toString() {
            return "Entry [lastAccessed=" + this.c + ", key=" + this.a + ", value=" + this.b + "]";
        }
    }

    public b0(int i, float f) {
        b(f);
        this.c = i;
        this.d = g(i, f);
    }

    public static void b(float f) {
        if (f <= 0.0f || f >= 1.0f) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().h6, java.lang.Float.valueOf(f)));
        }
    }

    public static /* synthetic */ long e(v60.b0.a aVar) {
        return -aVar.d;
    }

    public static int g(int i, float f) {
        return (int) ((1.0f - f) * i);
    }

    public void c(int i, float f) {
        this.a.lock();
        try {
            b(f);
            this.c = i;
            this.d = g(i, f);
            if (this.b.size() >= this.c) {
                f();
            }
        } finally {
            this.a.unlock();
        }
    }

    public V d(java.lang.Object obj) {
        v60.b0.a<K, V> aVar = this.b.get(obj);
        if (aVar == null) {
            return null;
        }
        aVar.c = j();
        return (V) aVar.b;
    }

    public final void f() {
        if (this.a.tryLock()) {
            try {
                java.util.ArrayList arrayList = new java.util.ArrayList(this.b.values());
                java.util.Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((v60.b0.a) it.next()).e();
                }
                java.util.Collections.sort(arrayList, java.util.Comparator.comparingLong(new java.util.function.ToLongFunction() { // from class: v60.a0
                    @Override // java.util.function.ToLongFunction
                    public final long applyAsLong(java.lang.Object obj) {
                        return v60.b0.e((v60.b0.a) obj);
                    }
                }));
                for (int i = this.d; i < arrayList.size(); i++) {
                    this.b.remove(((v60.b0.a) arrayList.get(i)).a);
                }
                this.a.unlock();
            } catch (java.lang.Throwable th) {
                this.a.unlock();
                throw th;
            }
        }
    }

    public V h(@A50.a K k, @A50.a V v) {
        this.b.put(k, new v60.b0.a<>(k, v, j()));
        if (this.b.size() > this.c) {
            f();
        }
        return v;
    }

    public int i() {
        return this.b.size();
    }

    public final long j() {
        long j = this.e + 1;
        this.e = j;
        return j;
    }
}
