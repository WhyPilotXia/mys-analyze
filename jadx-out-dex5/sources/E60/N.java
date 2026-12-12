package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class N<V extends e60.N.b> implements java.lang.Iterable<V>, e60.Q {
    public static final int f = 1024;
    public static final int g = 11;
    public static final int h = 21;
    public V[][] a;
    public int b;
    public int d = 0;
    public int e = 0;
    public int c = g(0);

    public class a implements java.util.Iterator<V> {
        public int a;
        public int b;
        public int c;
        public V d;

        public a() {
        }

        public final V a(V v) {
            this.a++;
            this.d = (V) v.k;
            return v;
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public V next() {
            V v;
            V v2 = this.d;
            if (v2 != null) {
                return (V) a(v2);
            }
            while (true) {
                e60.N n = e60.N.this;
                V[][] vArr = n.a;
                int i = this.b;
                V[] vArr2 = vArr[i];
                if (this.c == vArr2.length) {
                    int i2 = i + 1;
                    this.b = i2;
                    if (i2 >= (1 << n.d)) {
                        throw new java.util.NoSuchElementException();
                    }
                    vArr2 = vArr[i2];
                    this.c = 0;
                }
                do {
                    int i3 = this.c;
                    if (i3 >= vArr2.length) {
                        break;
                    }
                    this.c = i3 + 1;
                    v = vArr2[i3];
                } while (v == null);
                return (V) a(v);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < e60.N.this.b;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public static abstract class b extends e60.M {
        public transient e60.N.b k;

        public b(e60.AbstractC0782b abstractC0782b) {
            super(abstractC0782b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public N() {
        V[][] vArr = (V[][]) new e60.N.b[1024][];
        this.a = vArr;
        vArr[0] = l();
    }

    public static final int g(int i) {
        return 1 << (i + 11);
    }

    public static final boolean h(e60.AbstractC0782b abstractC0782b, e60.AbstractC0782b abstractC0782b2) {
        return abstractC0782b.b == abstractC0782b2.b && abstractC0782b.c == abstractC0782b2.c && abstractC0782b.d == abstractC0782b2.d && abstractC0782b.e == abstractC0782b2.e && abstractC0782b.a == abstractC0782b2.a;
    }

    /* JADX WARN: Incorrect types in method signature: <Q:TV;>(TQ;)V */
    public void c(e60.N.b bVar) {
        int i = this.b + 1;
        this.b = i;
        if (i == this.c) {
            k();
        }
        int i2 = bVar.a;
        e60.N.b[] bVarArr = this.a[this.e & i2];
        int i3 = i2 >>> 21;
        bVar.k = bVarArr[i3];
        bVarArr[i3] = bVar;
    }

    public void clear() {
        this.b = 0;
        for (V[] vArr : this.a) {
            if (vArr == null) {
                return;
            }
            java.util.Arrays.fill(vArr, (java.lang.Object) null);
        }
    }

    /* JADX WARN: Incorrect types in method signature: <Q:TV;>(TQ;)TV; */
    public e60.N.b d(e60.N.b bVar) {
        int i = bVar.a;
        e60.N.b[] bVarArr = this.a[this.e & i];
        int i2 = i >>> 21;
        for (e60.N.b bVar2 = bVarArr[i2]; bVar2 != null; bVar2 = bVar2.k) {
            if (h(bVar2, bVar)) {
                return bVar2;
            }
        }
        bVar.k = bVarArr[i2];
        bVarArr[i2] = bVar;
        int i3 = this.b + 1;
        this.b = i3;
        if (i3 == this.c) {
            k();
        }
        return bVar;
    }

    public V i(e60.AbstractC0782b abstractC0782b) {
        if (abstractC0782b == null) {
            return null;
        }
        int i = abstractC0782b.a;
        for (V v = this.a[this.e & i][i >>> 21]; v != null; v = (V) v.k) {
            if (h(v, abstractC0782b)) {
                return v;
            }
        }
        return null;
    }

    public boolean isEmpty() {
        return this.b == 0;
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<V> iterator() {
        return new e60.N.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [e60.N$b] */
    /* JADX WARN: Type inference failed for: r1v3, types: [V extends e60.N$b[][]] */
    public final void k() {
        int i = this.d;
        int i2 = 1 << i;
        int i3 = 1 << i;
        int i4 = i + 1;
        this.d = i4;
        this.e = (1 << i4) - 1;
        this.c = g(i4);
        int i5 = 1 << this.d;
        V[][] vArr = this.a;
        if (vArr.length < i5) {
            V[][] vArr2 = (V[][]) new e60.N.b[i5 << 1][];
            java.lang.System.arraycopy(vArr, 0, vArr2, 0, i2);
            this.a = vArr2;
        }
        for (int i6 = 0; i6 < i2; i6++) {
            V[] vArr3 = this.a[i6];
            e60.N.b[] bVarArrL = l();
            for (int i7 = 0; i7 < vArr3.length; i7++) {
                V v = vArr3[i7];
                V v2 = null;
                V v3 = null;
                while (v != null) {
                    ?? r10 = v.k;
                    if ((v.a & i3) == 0) {
                        v.k = v2;
                        v2 = v;
                    } else {
                        v.k = v3;
                        v3 = v;
                    }
                    v = r10;
                }
                vArr3[i7] = v2;
                bVarArrL[i7] = v3;
            }
            this.a[i2 + i6] = bVarArrL;
        }
    }

    public final V[] l() {
        return (V[]) new e60.N.b[2048];
    }

    @Override // e60.Q
    public boolean o(e60.AbstractC0782b abstractC0782b) {
        return i(abstractC0782b) != null;
    }

    public int size() {
        return this.b;
    }
}
