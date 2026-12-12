package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class I extends e60.AbstractC0782b {
    public I() {
    }

    public static int M0(int i, int i2, int i3) {
        int i4 = i3 & 255;
        if (i2 == 0) {
            return (i & X50.r.q) | (i4 << 24);
        }
        if (i2 == 1) {
            return (i & (-16711681)) | (i4 << 16);
        }
        if (i2 == 2) {
            return (i & (-65281)) | (i4 << 8);
        }
        if (i2 == 3) {
            return (i & (-256)) | i4;
        }
        throw new java.lang.ArrayIndexOutOfBoundsException();
    }

    public void H0(byte[] bArr, int i) {
        this.a = v60.I.c(bArr, i);
        this.b = v60.I.c(bArr, i + 4);
        this.c = v60.I.c(bArr, i + 8);
        this.d = v60.I.c(bArr, i + 12);
        this.e = v60.I.c(bArr, i + 16);
    }

    public void I0(int[] iArr) {
        J0(iArr, 0);
    }

    public void J0(int[] iArr, int i) {
        this.a = iArr[i];
        this.b = iArr[i + 1];
        this.c = iArr[i + 2];
        this.d = iArr[i + 3];
        this.e = iArr[i + 4];
    }

    public void K0(java.lang.String str) {
        if (str.length() != 40) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().R5, str));
        }
        m0(e60.C0805v.d(str), 0);
    }

    public void L0(byte[] bArr, int i) {
        m0(bArr, i);
    }

    public void N0(int i, int i2, int i3, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }

    public void O0(int i, int i2) {
        int i3 = i >> 2;
        if (i3 == 0) {
            this.a = M0(this.a, i & 3, i2);
            return;
        }
        if (i3 == 1) {
            this.b = M0(this.b, i & 3, i2);
            return;
        }
        if (i3 == 2) {
            this.c = M0(this.c, i & 3, i2);
        } else if (i3 == 3) {
            this.d = M0(this.d, i & 3, i2);
        } else {
            if (i3 != 4) {
                throw new java.lang.ArrayIndexOutOfBoundsException(i);
            }
            this.e = M0(this.e, i & 3, i2);
        }
    }

    @Override // e60.AbstractC0782b
    public e60.M a0() {
        return new e60.M(this);
    }

    public void l0() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
    }

    public final void m0(byte[] bArr, int i) {
        try {
            this.a = v60.O.D(bArr, i);
            this.b = v60.O.D(bArr, i + 8);
            this.c = v60.O.D(bArr, i + 16);
            this.d = v60.O.D(bArr, i + 24);
            this.e = v60.O.D(bArr, i + 32);
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            H50.C0256q c0256q = new H50.C0256q(bArr, i, 40);
            c0256q.initCause(e);
            throw c0256q;
        }
    }

    public void v0(e60.AbstractC0782b abstractC0782b) {
        this.a = abstractC0782b.a;
        this.b = abstractC0782b.b;
        this.c = abstractC0782b.c;
        this.d = abstractC0782b.d;
        this.e = abstractC0782b.e;
    }

    public void w0(byte[] bArr) {
        H0(bArr, 0);
    }

    public I(e60.I i) {
        v0(i);
    }
}
