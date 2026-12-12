package j60;

/* renamed from: j60.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1053d extends j60.AbstractC1052c {
    public static final int e = 256;
    public j60.C1055f[] c;
    public int d;

    /* renamed from: j60.d$a */
    public class a implements java.util.Iterator<j60.C1055f> {
        public int a;

        public a() {
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public j60.C1055f next() {
            if (!hasNext()) {
                throw new java.util.NoSuchElementException();
            }
            j60.C1055f[] c1055fArr = j60.C1053d.this.c;
            int i = this.a;
            this.a = i + 1;
            return c1055fArr[i];
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < j60.C1053d.this.d;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public C1053d(int i) {
        super(i);
        this.c = new j60.C1055f[4];
    }

    @Override // j60.AbstractC1056g
    public int a(e60.AbstractC0782b abstractC0782b, e60.V v) throws java.io.IOException {
        return this.d;
    }

    @Override // j60.AbstractC1056g
    public j60.C1055f b(e60.AbstractC0782b abstractC0782b, e60.V v) {
        int iN = n(abstractC0782b);
        if (iN >= 0) {
            return this.c[iN];
        }
        return null;
    }

    @Override // j60.AbstractC1056g
    public e60.M c() {
        java.lang.Throwable th = null;
        try {
            e60.T.b bVar = new e60.T.b();
            try {
                return bVar.f(j());
            } finally {
                bVar.close();
            }
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null == th2) {
                throw null;
            }
            th.addSuppressed(th2);
            throw null;
        }
    }

    @Override // j60.AbstractC1056g
    public java.util.Iterator<j60.C1055f> d(e60.AbstractC0782b abstractC0782b, e60.V v) {
        return new j60.C1053d.a();
    }

    @Override // j60.AbstractC1056g
    public j60.AbstractC1052c e(e60.AbstractC0782b abstractC0782b, e60.AbstractC0782b abstractC0782b2, e60.V v) throws java.io.IOException {
        int iN = n(abstractC0782b);
        if (iN >= 0) {
            if (abstractC0782b2 != null) {
                this.c[iN].S0(abstractC0782b2.e());
                return this;
            }
            j60.C1055f[] c1055fArr = this.c;
            java.lang.System.arraycopy(c1055fArr, iN + 1, c1055fArr, iN, (this.d - iN) - 1);
            int i = this.d - 1;
            this.d = i;
            if (i > 0) {
                return this;
            }
            return null;
        }
        if (abstractC0782b2 != null) {
            if (o()) {
                return q().e(abstractC0782b, abstractC0782b2, v);
            }
            l();
            int i2 = -(iN + 1);
            int i3 = this.d;
            if (i2 < i3) {
                j60.C1055f[] c1055fArr2 = this.c;
                java.lang.System.arraycopy(c1055fArr2, i2, c1055fArr2, i2 + 1, i3 - i2);
            }
            this.c[i2] = new j60.C1055f(abstractC0782b, abstractC0782b2.e());
            this.d++;
        }
        return this;
    }

    @Override // j60.AbstractC1056g
    public e60.M f(e60.T t) throws java.io.IOException {
        return t.w(j());
    }

    @Override // j60.AbstractC1052c
    public j60.AbstractC1052c g(j60.C1055f c1055f) {
        if (o()) {
            return q().g(c1055f);
        }
        l();
        j60.C1055f[] c1055fArr = this.c;
        int i = this.d;
        this.d = i + 1;
        c1055fArr[i] = c1055f;
        return this;
    }

    public final e60.A0 j() {
        byte[] bArr = new byte[40];
        int i = 40 - this.a;
        e60.A0 a0 = new e60.A0(r(i));
        j60.C1054e c1054e = this.b;
        int i2 = 0;
        while (i2 < this.d) {
            j60.C1055f c1055f = this.c[i2];
            c1055f.s(bArr, 0);
            j60.C1054e c1054e2 = c1054e;
            while (c1054e2 != null && c1054e2.S0(bArr, this.a, i, e60.AbstractC0773A.l) < 0) {
                c1054e2.Q0(a0);
                c1054e2 = c1054e2.m;
            }
            a0.e(bArr, this.a, i, e60.AbstractC0773A.l, c1055f.Q0());
            i2++;
            c1054e = c1054e2;
        }
        while (c1054e != null) {
            c1054e.Q0(a0);
            c1054e = c1054e.m;
        }
        return a0;
    }

    public j60.C1055f k(int i) {
        return this.c[i];
    }

    public final void l() {
        j60.C1055f[] c1055fArr = this.c;
        int length = c1055fArr.length;
        int i = this.d;
        if (length == i) {
            j60.C1055f[] c1055fArr2 = new j60.C1055f[c1055fArr.length * 2];
            java.lang.System.arraycopy(c1055fArr, 0, c1055fArr2, 0, i);
            this.c = c1055fArr2;
        }
    }

    public void m(e60.AbstractC0782b abstractC0782b, e60.AbstractC0782b abstractC0782b2) {
        l();
        j60.C1055f[] c1055fArr = this.c;
        int i = this.d;
        this.d = i + 1;
        c1055fArr[i] = new j60.C1055f(abstractC0782b, abstractC0782b2.e());
    }

    public final int n(e60.AbstractC0782b abstractC0782b) {
        int i = this.d;
        int i2 = 0;
        while (i2 < i) {
            int i3 = (i2 + i) >>> 1;
            int iCompareTo = abstractC0782b.compareTo(this.c[i3]);
            if (iCompareTo < 0) {
                i = i3;
            } else {
                if (iCompareTo == 0) {
                    return i3;
                }
                i2 = i3 + 1;
            }
        }
        return -(i2 + 1);
    }

    public final boolean o() {
        return 256 <= this.d && this.a + 2 < 40;
    }

    public int p() {
        return this.d;
    }

    public j60.C1051b q() {
        j60.C1051b c1051b = new j60.C1051b(this.a);
        for (int i = 0; i < this.d; i++) {
            c1051b.g(this.c[i]);
        }
        c1051b.b = this.b;
        return c1051b;
    }

    public final int r(int i) {
        int iJ = this.d * e60.A0.j(e60.AbstractC0773A.l, i);
        for (j60.C1054e c1054e = this.b; c1054e != null; c1054e = c1054e.m) {
            iJ += c1054e.T0();
        }
        return iJ;
    }
}
