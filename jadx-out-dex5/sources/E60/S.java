package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class S<V extends e60.M> implements java.lang.Iterable<V>, e60.Q {
    public static final int e = 2048;
    public int a;
    public int b;
    public int c;
    public V[] d;

    public class a implements java.util.Iterator<V> {
        public int a;
        public int b;

        public a() {
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public V next() {
            V v;
            do {
                int i = this.b;
                V[] vArr = e60.S.this.d;
                if (i >= vArr.length) {
                    throw new java.util.NoSuchElementException();
                }
                this.b = i + 1;
                v = vArr[i];
            } while (v == null);
            this.a++;
            return v;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < e60.S.this.a;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public S() {
        k(2048);
    }

    private void i() {
        V[] vArr = this.d;
        k(vArr.length << 1);
        for (V v : vArr) {
            if (v != null) {
                l(v);
            }
        }
    }

    /* JADX WARN: Incorrect types in method signature: <Q:TV;>(TQ;)V */
    public void c(e60.M m) {
        int i = this.a + 1;
        this.a = i;
        if (i == this.b) {
            i();
        }
        l(m);
    }

    public void clear() {
        this.a = 0;
        k(2048);
    }

    /* JADX WARN: Incorrect types in method signature: <Q:TV;>(TQ;)TV; */
    public e60.M d(e60.M m) {
        int i = this.c;
        int i2 = m.a & i;
        e60.M[] mArr = this.d;
        while (true) {
            e60.M m2 = mArr[i2];
            if (m2 == null) {
                int i3 = this.a + 1;
                this.a = i3;
                if (i3 == this.b) {
                    i();
                    l(m);
                } else {
                    mArr[i2] = m;
                }
                return m;
            }
            if (e60.AbstractC0782b.C(m2, m)) {
                return m2;
            }
            i2 = (i2 + 1) & i;
        }
    }

    public final V[] g(int i) {
        return (V[]) new e60.M[i];
    }

    public V h(e60.AbstractC0782b abstractC0782b) {
        int i = this.c;
        int i2 = abstractC0782b.a & i;
        V[] vArr = this.d;
        while (true) {
            V v = vArr[i2];
            if (v == null) {
                return null;
            }
            if (e60.AbstractC0782b.C(v, abstractC0782b)) {
                return v;
            }
            i2 = (i2 + 1) & i;
        }
    }

    public boolean isEmpty() {
        return this.a == 0;
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<V> iterator() {
        return new e60.S.a();
    }

    public final void k(int i) {
        this.b = i >> 1;
        this.c = i - 1;
        this.d = (V[]) g(i);
    }

    public final void l(V v) {
        int i = this.c;
        int i2 = v.a & i;
        V[] vArr = this.d;
        while (vArr[i2] != null) {
            i2 = (i2 + 1) & i;
        }
        vArr[i2] = v;
    }

    @Override // e60.Q
    public boolean o(e60.AbstractC0782b abstractC0782b) {
        return h(abstractC0782b) != null;
    }

    public int size() {
        return this.a;
    }
}
