package J20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c {
    public static final J20.c.b n = new J20.c.d();
    public static final int o = 3;
    public static final int p = -1;
    public static final int q = 32768;
    public static final int r = 32767;
    public static final int s = 5;
    public final J20.d a;
    public final J20.c.InterfaceC0036c b;
    public final byte[] c;
    public final int[] d;
    public final int[] e;
    public final int f;
    public boolean g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l = -1;
    public int m;

    public static final class a extends J20.c.b {
        public final int a;
        public final int b;

        public a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // J20.c.b
        public J20.c.b.a a() {
            return J20.c.b.a.BACK_REFERENCE;
        }

        public int b() {
            return this.b;
        }

        public int c() {
            return this.a;
        }

        public java.lang.String toString() {
            return "BackReference with offset " + this.a + " and length " + this.b;
        }
    }

    public static abstract class b {

        public enum a {
            LITERAL,
            BACK_REFERENCE,
            EOD
        }

        public abstract J20.c.b.a a();
    }

    /* renamed from: J20.c$c, reason: collision with other inner class name */
    public interface InterfaceC0036c {
        void a(J20.c.b bVar) throws java.io.IOException;
    }

    public static final class d extends J20.c.b {
        @Override // J20.c.b
        public J20.c.b.a a() {
            return J20.c.b.a.EOD;
        }
    }

    public static final class e extends J20.c.b {
        public final byte[] a;
        public final int b;
        public final int c;

        public e(byte[] bArr, int i, int i2) {
            this.a = bArr;
            this.b = i;
            this.c = i2;
        }

        @Override // J20.c.b
        public J20.c.b.a a() {
            return J20.c.b.a.LITERAL;
        }

        public byte[] b() {
            return this.a;
        }

        public int c() {
            return this.c;
        }

        public int d() {
            return this.b;
        }

        public java.lang.String toString() {
            return "LiteralBlock starting at " + this.b + " with length " + this.c;
        }
    }

    public c(J20.d dVar, J20.c.InterfaceC0036c interfaceC0036c) {
        java.util.Objects.requireNonNull(dVar, ht.c.e);
        java.util.Objects.requireNonNull(interfaceC0036c, Mt.a.b);
        this.a = dVar;
        this.b = interfaceC0036c;
        int iK = dVar.k();
        this.c = new byte[iK * 2];
        this.f = iK - 1;
        int[] iArr = new int[32768];
        this.d = iArr;
        java.util.Arrays.fill(iArr, -1);
        this.e = new int[iK];
    }

    public final void a() {
        while (true) {
            int i = this.m;
            if (i <= 0) {
                return;
            }
            int i2 = this.h;
            this.m = i - 1;
            j(i2 - i);
        }
    }

    public final void b() throws java.io.IOException {
        int iL;
        int i = this.a.i();
        boolean zC = this.a.c();
        int iD = this.a.d();
        while (this.i >= i) {
            a();
            int iJ = j(this.h);
            if (iJ == -1 || iJ - this.h > this.a.h()) {
                iL = 0;
            } else {
                iL = l(iJ);
                if (zC && iL <= iD && this.i > i) {
                    iL = m(iL);
                }
            }
            if (iL >= i) {
                if (this.k != this.h) {
                    h();
                    this.k = -1;
                }
                g(iL);
                k(iL);
                this.i -= iL;
                int i2 = this.h + iL;
                this.h = i2;
                this.k = i2;
            } else {
                this.i--;
                int i3 = this.h + 1;
                this.h = i3;
                if (i3 - this.k >= this.a.g()) {
                    h();
                    this.k = this.h;
                }
            }
        }
    }

    public void c(byte[] bArr) throws java.io.IOException {
        d(bArr, 0, bArr.length);
    }

    public void d(byte[] bArr, int i, int i2) throws java.io.IOException {
        int iK = this.a.k();
        while (i2 > iK) {
            e(bArr, i, iK);
            i += iK;
            i2 -= iK;
        }
        if (i2 > 0) {
            e(bArr, i, i2);
        }
    }

    public final void e(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 > (this.c.length - this.h) - this.i) {
            p();
        }
        java.lang.System.arraycopy(bArr, i, this.c, this.h + this.i, i2);
        int i3 = this.i + i2;
        this.i = i3;
        if (!this.g && i3 >= this.a.i()) {
            i();
        }
        if (this.g) {
            b();
        }
    }

    public void f() throws java.io.IOException {
        int i = this.k;
        int i2 = this.h;
        if (i != i2 || this.i > 0) {
            this.h = i2 + this.i;
            h();
        }
        this.b.a(n);
    }

    public final void g(int i) throws java.io.IOException {
        this.b.a(new J20.c.a(this.h - this.l, i));
    }

    public final void h() throws java.io.IOException {
        J20.c.InterfaceC0036c interfaceC0036c = this.b;
        byte[] bArr = this.c;
        int i = this.k;
        interfaceC0036c.a(new J20.c.e(bArr, i, this.h - i));
    }

    public final void i() {
        for (int i = 0; i < 2; i++) {
            this.j = n(this.j, this.c[i]);
        }
        this.g = true;
    }

    public final int j(int i) {
        int iN = n(this.j, this.c[i + 2]);
        this.j = iN;
        int[] iArr = this.d;
        int i2 = iArr[iN];
        this.e[this.f & i] = i2;
        iArr[iN] = i;
        return i2;
    }

    public final void k(int i) {
        int iMin = java.lang.Math.min(i - 1, this.i - 3);
        for (int i2 = 1; i2 <= iMin; i2++) {
            j(this.h + i2);
        }
        this.m = (i - iMin) - 1;
    }

    public final int l(int i) {
        int i2 = this.a.i() - 1;
        int iMin = java.lang.Math.min(this.a.e(), this.i);
        int iMax = java.lang.Math.max(0, this.h - this.a.h());
        int iMin2 = java.lang.Math.min(iMin, this.a.j());
        int iF = this.a.f();
        for (int i3 = 0; i3 < iF && i >= iMax; i3++) {
            int i4 = 0;
            for (int i5 = 0; i5 < iMin; i5++) {
                byte[] bArr = this.c;
                if (bArr[i + i5] != bArr[this.h + i5]) {
                    break;
                }
                i4++;
            }
            if (i4 > i2) {
                this.l = i;
                i2 = i4;
                if (i4 >= iMin2) {
                    break;
                }
            }
            i = this.e[i & this.f];
        }
        return i2;
    }

    public final int m(int i) {
        int i2 = this.l;
        int i3 = this.j;
        this.i--;
        int i4 = this.h + 1;
        this.h = i4;
        int iJ = j(i4);
        int i5 = this.e[this.h & this.f];
        int iL = l(iJ);
        if (iL > i) {
            return iL;
        }
        this.l = i2;
        this.d[this.j] = i5;
        this.j = i3;
        this.h--;
        this.i++;
        return i;
    }

    public final int n(int i, byte b2) {
        return ((i << 5) ^ (b2 & v60.C1740a.b)) & 32767;
    }

    public void o(byte[] bArr) {
        if (this.h != 0 || this.i != 0) {
            throw new java.lang.IllegalStateException("The compressor has already started to accept data, can't prefill anymore");
        }
        int iMin = java.lang.Math.min(this.a.k(), bArr.length);
        java.lang.System.arraycopy(bArr, bArr.length - iMin, this.c, 0, iMin);
        if (iMin >= 3) {
            i();
            int i = iMin - 2;
            for (int i2 = 0; i2 < i; i2++) {
                j(i2);
            }
            this.m = 2;
        } else {
            this.m = iMin;
        }
        this.h = iMin;
        this.k = iMin;
    }

    public final void p() throws java.io.IOException {
        int iK = this.a.k();
        int i = this.k;
        if (i != this.h && i < iK) {
            h();
            this.k = this.h;
        }
        byte[] bArr = this.c;
        java.lang.System.arraycopy(bArr, iK, bArr, 0, iK);
        this.h -= iK;
        this.l -= iK;
        this.k -= iK;
        int i2 = 0;
        while (true) {
            int i3 = -1;
            if (i2 >= 32768) {
                break;
            }
            int[] iArr = this.d;
            int i4 = iArr[i2];
            if (i4 >= iK) {
                i3 = i4 - iK;
            }
            iArr[i2] = i3;
            i2++;
        }
        for (int i5 = 0; i5 < iK; i5++) {
            int[] iArr2 = this.e;
            int i6 = iArr2[i5];
            iArr2[i5] = i6 >= iK ? i6 - iK : -1;
        }
    }
}
