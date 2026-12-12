package v60;

/* renamed from: v60.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1741b<T> extends java.util.AbstractList<T> {
    public static final int f = 10;
    public static final int g = 1024;
    public static final int h = 1023;
    public T[][] a;
    public int b;
    public int c;
    public int d;
    public T[] e;

    /* JADX WARN: Multi-variable type inference failed */
    public C1741b() {
        T[][] tArr = (T[][]) h(256);
        this.a = tArr;
        tArr[0] = g();
        this.e = this.a[0];
    }

    public static <T> T[] g() {
        return (T[]) new java.lang.Object[1024];
    }

    public static <T> T[][] h(int i) {
        return (T[][]) new java.lang.Object[i][];
    }

    public static final int k(int i) {
        return i & 1023;
    }

    public static final int l(int i) {
        return i >>> 10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(T t) {
        int i = this.d;
        if (i < 1024) {
            this.e[i] = t;
            this.d = i + 1;
            this.b++;
            return true;
        }
        int i2 = this.c + 1;
        this.c = i2;
        T[][] tArr = this.a;
        if (i2 == tArr.length) {
            T[][] tArr2 = (T[][]) h(tArr.length << 1);
            T[][] tArr3 = this.a;
            java.lang.System.arraycopy(tArr3, 0, tArr2, 0, tArr3.length);
            this.a = tArr2;
        }
        T[] tArr4 = this.a[this.c];
        if (tArr4 == null) {
            tArr4 = (T[]) g();
            this.a[this.c] = tArr4;
        }
        tArr4[0] = t;
        this.e = tArr4;
        this.d = 1;
        this.b++;
        return true;
    }

    public void c(v60.C1741b<T> c1741b) {
        if (c1741b.b == 0) {
            return;
        }
        for (int i = 0; i < c1741b.c; i++) {
            d(c1741b.a[i], 0, 1024);
        }
        int i2 = c1741b.d;
        if (i2 != 0) {
            d(c1741b.e, 0, i2);
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        for (T[] tArr : this.a) {
            if (tArr != null) {
                java.util.Arrays.fill(tArr, (java.lang.Object) null);
            }
        }
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = this.a[0];
    }

    public void d(T[] tArr, int i, int i2) {
        while (i2 > 0) {
            int i3 = this.d;
            int iMin = java.lang.Math.min(i2, 1024 - i3);
            if (iMin == 0) {
                add(tArr[i]);
                i2--;
                i++;
            } else {
                java.lang.System.arraycopy(tArr, i, this.e, i3, iMin);
                this.d += iMin;
                this.b += iMin;
                i += iMin;
                i2 -= iMin;
            }
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i) {
        if (i < 0 || this.b <= i) {
            throw new java.lang.IndexOutOfBoundsException(java.lang.String.valueOf(i));
        }
        return this.a[l(i)][k(i)];
    }

    public final void i() {
        this.c = l(this.b);
        this.d = k(this.b);
        this.e = this.a[this.c];
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public java.util.Iterator<T> iterator() {
        return new v60.C1741b.a(this, null);
    }

    @Override // java.util.AbstractList, java.util.List
    public T remove(int i) {
        int i2 = this.b;
        if (i == i2 - 1) {
            T[] tArr = this.a[l(i)];
            int iK = k(i);
            T t = tArr[iK];
            tArr[iK] = null;
            this.b--;
            int i3 = this.d;
            if (i3 > 0) {
                this.d = i3 - 1;
            } else {
                i();
            }
            return t;
        }
        if (i < 0 || i2 <= i) {
            throw new java.lang.IndexOutOfBoundsException(java.lang.String.valueOf(i));
        }
        T t2 = get(i);
        while (true) {
            int i4 = this.b;
            if (i >= i4 - 1) {
                set(i4 - 1, null);
                this.b--;
                i();
                return t2;
            }
            int i5 = i + 1;
            set(i, get(i5));
            i = i5;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public T set(int i, T t) {
        if (i < 0 || this.b <= i) {
            throw new java.lang.IndexOutOfBoundsException(java.lang.String.valueOf(i));
        }
        T[] tArr = this.a[l(i)];
        int iK = k(i);
        T t2 = tArr[iK];
        tArr[iK] = t;
        return t2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.b;
    }

    /* renamed from: v60.b$a */
    public class a implements java.util.Iterator<T> {
        public int a;
        public int b;
        public int c;
        public T[] d;

        public a() {
            this.d = v60.C1741b.this.a[0];
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < v60.C1741b.this.b;
        }

        @Override // java.util.Iterator
        public T next() {
            v60.C1741b c1741b = v60.C1741b.this;
            int i = c1741b.b;
            int i2 = this.a;
            if (i <= i2) {
                throw new java.util.NoSuchElementException();
            }
            T[] tArr = this.d;
            int i3 = this.c;
            T t = tArr[i3];
            int i4 = i3 + 1;
            this.c = i4;
            if (i4 == 1024) {
                int i5 = this.b + 1;
                this.b = i5;
                T[][] tArr2 = c1741b.a;
                if (i5 < tArr2.length) {
                    this.d = tArr2[i5];
                } else {
                    this.d = null;
                }
                this.c = 0;
            }
            this.a = i2 + 1;
            return t;
        }

        @Override // java.util.Iterator
        public void remove() {
            int i = this.a;
            if (i == 0) {
                throw new java.lang.IllegalStateException();
            }
            v60.C1741b c1741b = v60.C1741b.this;
            int i2 = i - 1;
            this.a = i2;
            c1741b.remove(i2);
            this.b = v60.C1741b.l(this.a);
            this.c = v60.C1741b.k(this.a);
            this.d = v60.C1741b.this.a[this.b];
        }

        public /* synthetic */ a(v60.C1741b c1741b, v60.C1741b.a aVar) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1741b(int i) {
        int iL = l(i);
        T[][] tArr = (T[][]) h(((i & 1023) != 0 || iL == 0) ? iL + 1 : iL);
        this.a = tArr;
        tArr[0] = g();
        this.e = this.a[0];
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, T t) {
        int i2 = this.b;
        if (i == i2) {
            add(t);
            return;
        }
        if (i >= 0 && i2 >= i) {
            add(null);
            for (int i3 = this.b - 2; i <= i3; i3--) {
                set(i3 + 1, get(i3));
            }
            set(i, t);
            return;
        }
        throw new java.lang.IndexOutOfBoundsException(java.lang.String.valueOf(i));
    }
}
