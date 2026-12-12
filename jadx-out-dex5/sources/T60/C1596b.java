package t60;

/* renamed from: t60.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1596b extends t60.AbstractC1595a {
    public static final byte[] o = new byte[0];
    public static final byte[] p = e60.C0805v.b(e60.C0805v.o0);
    public byte[] k;
    public int l;
    public int m;
    public int n;

    public C1596b() {
        W(o);
    }

    public static D50.d R(e60.V v, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        D50.d dVar = new D50.d();
        try {
            e60.W wJ = v.X(abstractC0782b, 3).j();
            try {
                dVar.c(wJ);
                return dVar.b().isEmpty() ? T() : dVar;
            } finally {
                if (wJ != null) {
                    wJ.close();
                }
            }
        } finally {
        }
    }

    public static D50.d T() {
        return new D50.d(java.util.Collections.emptyList());
    }

    private void U() {
        int i;
        int i2 = this.m;
        int i3 = i2 + 1;
        int i4 = this.k[i2] - 48;
        while (true) {
            i = i3 + 1;
            byte b = this.k[i3];
            if (32 == b) {
                break;
            }
            i4 = (i4 << 3) + (b - 48);
            i3 = i;
        }
        this.e = i4;
        int i5 = this.g;
        while (true) {
            int i6 = i + 1;
            byte b2 = this.k[i];
            if (b2 == 0) {
                this.h = i5;
                this.n = i + 21;
                return;
            } else {
                if (i5 >= this.f.length) {
                    v(i5);
                }
                this.f[i5] = b2;
                i5++;
                i = i6;
            }
        }
    }

    @Override // t60.AbstractC1595a
    public void C(int i) {
        if (i == 1) {
            this.l = this.m;
            this.m = this.n;
            if (g()) {
                return;
            }
            U();
            return;
        }
        int length = this.k.length;
        int i2 = this.n;
        while (true) {
            i--;
            if (i <= 0 || i2 == length) {
                break;
            }
            this.l = i2;
            while (this.k[i2] != 0) {
                i2++;
            }
            i2 += 21;
        }
        if (i != 0) {
            throw new java.lang.ArrayIndexOutOfBoundsException(i);
        }
        this.m = i2;
        if (g()) {
            return;
        }
        U();
    }

    @Override // t60.AbstractC1595a
    public void H() {
        if (j()) {
            return;
        }
        W(this.k);
    }

    @Override // t60.AbstractC1595a
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public t60.C1596b d(e60.V v) throws java.io.IOException {
        return e(v, new e60.I());
    }

    @Override // t60.AbstractC1595a
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public t60.C1596b e(e60.V v, e60.I i) throws java.io.IOException {
        i.H0(x(), z());
        if (e60.AbstractC0773A.j.d(this.e)) {
            return N(v, i);
        }
        throw new H50.C0253n(i.a0(), e60.C0805v.h);
    }

    public final t60.C1596b N(e60.V v, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        t60.C1596b c1596b = new t60.C1596b(this);
        c1596b.V(v, abstractC0782b);
        return c1596b;
    }

    public final D50.d O(e60.V v) throws java.io.IOException {
        t60.C1596b c1596b = new t60.C1596b();
        c1596b.W(this.k);
        return c1596b.i(p) ? R(v, c1596b.l()) : T();
    }

    public D50.d P(e60.V v) throws java.io.IOException {
        if (this.c == null) {
            this.c = O(v);
        }
        if (this.c.b().isEmpty()) {
            return null;
        }
        return this.c;
    }

    @java.lang.Deprecated
    public t60.C1596b Q() {
        return (t60.C1596b) this.a;
    }

    public t60.C1596b S() {
        t60.C1596b c1596b = this;
        while (true) {
            int i = c1596b.n;
            if (i != c1596b.k.length) {
                c1596b.l = c1596b.m;
                c1596b.m = i;
                c1596b.U();
                return c1596b;
            }
            t60.AbstractC1595a abstractC1595a = c1596b.a;
            if (abstractC1595a == null) {
                c1596b.m = i;
                return c1596b;
            }
            c1596b = (t60.C1596b) abstractC1595a;
        }
    }

    public void V(e60.V v, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        W(v.X(abstractC0782b, 2).e());
    }

    public void W(byte[] bArr) {
        this.c = null;
        this.k = bArr;
        this.l = -1;
        this.m = 0;
        if (g()) {
            this.n = 0;
        } else {
            U();
        }
    }

    public t60.C1596b X(e60.V v, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        t60.C1596b c1596b = this;
        while (true) {
            t60.AbstractC1595a abstractC1595a = c1596b.a;
            if (abstractC1595a == null) {
                c1596b.V(v, abstractC0782b);
                return c1596b;
            }
            c1596b = (t60.C1596b) abstractC1595a;
        }
    }

    @Override // t60.AbstractC1595a
    public void b(int i) {
        int i2;
        if (i == 1 && (i2 = this.l) >= 0) {
            this.m = i2;
            this.l = -1;
            if (g()) {
                return;
            }
            U();
            return;
        }
        if (i <= 0) {
            throw new java.lang.ArrayIndexOutOfBoundsException(i);
        }
        int[] iArr = new int[i + 1];
        java.util.Arrays.fill(iArr, -1);
        int i3 = 0;
        while (i3 != this.m) {
            java.lang.System.arraycopy(iArr, 1, iArr, 0, i);
            iArr[i] = i3;
            while (this.k[i3] != 0) {
                i3++;
            }
            i3 += 21;
        }
        int i4 = iArr[1];
        if (i4 == -1) {
            throw new java.lang.ArrayIndexOutOfBoundsException(i);
        }
        this.l = iArr[0];
        this.m = i4;
        U();
    }

    @Override // t60.AbstractC1595a
    public boolean g() {
        return this.m == this.k.length;
    }

    @Override // t60.AbstractC1595a
    public boolean j() {
        return this.m == 0;
    }

    @Override // t60.AbstractC1595a
    public boolean w() {
        return true;
    }

    @Override // t60.AbstractC1595a
    public byte[] x() {
        return this.k;
    }

    @Override // t60.AbstractC1595a
    public int z() {
        return this.n - 20;
    }

    public C1596b(byte[] bArr, e60.V v, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        super(bArr);
        V(v, abstractC0782b);
    }

    public C1596b(t60.C1596b c1596b) {
        super(c1596b);
    }
}
