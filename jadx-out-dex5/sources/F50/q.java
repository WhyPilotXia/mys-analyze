package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class q extends F50.t {
    public static final F50.q c = new F50.q(new byte[0]);
    public static final int d = 8000;
    public final byte[] a;
    public final v60.B b;

    public q(byte[] bArr) {
        this(bArr, v60.O.s(bArr, 0, bArr.length));
    }

    public static boolean i(java.io.InputStream inputStream) throws java.io.IOException {
        byte[] bArr = new byte[8000];
        int i = 0;
        while (i < 8000) {
            int i2 = inputStream.read(bArr, i, 8000 - i);
            if (i2 == -1) {
                break;
            }
            i += i2;
        }
        return k(bArr, i);
    }

    public static boolean j(byte[] bArr) {
        return k(bArr, bArr.length);
    }

    public static boolean k(byte[] bArr, int i) {
        if (i > 8000) {
            i = 8000;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (bArr[i2] == 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean l(java.io.InputStream inputStream) throws java.io.IOException {
        byte[] bArr = new byte[8000];
        int i = 0;
        while (i < 8000) {
            int i2 = inputStream.read(bArr, i, 8000 - i);
            if (i2 == -1) {
                break;
            }
            i += i2;
        }
        return n(bArr, i);
    }

    public static boolean m(byte[] bArr) {
        return n(bArr, bArr.length);
    }

    public static boolean n(byte[] bArr, int i) {
        boolean z = false;
        for (int i2 = 0; i2 < i - 1; i2++) {
            byte b = bArr[i2];
            if (b == 0) {
                return false;
            }
            if (b == 13 && bArr[i2 + 1] == 10) {
                z = true;
            }
        }
        return z;
    }

    public static F50.q p(e60.U u, int i) throws H50.C0257s, H50.C0241b, java.io.IOException {
        long jG = u.g();
        if (jG > i) {
            throw new H50.C0241b();
        }
        if (jG <= 8000) {
            byte[] bArrF = u.f(8000);
            if (j(bArrF)) {
                throw new H50.C0241b();
            }
            return new F50.q(bArrF);
        }
        byte[] bArr = new byte[8000];
        try {
            e60.W wJ = u.j();
            int i2 = 8000;
            int i3 = 0;
            while (i2 > 0) {
                try {
                    int i4 = wJ.read(bArr, i3, i2);
                    if (i4 < 0) {
                        throw new java.io.EOFException();
                    }
                    i2 -= i4;
                    while (i4 > 0) {
                        if (bArr[i3] == 0) {
                            throw new H50.C0241b();
                        }
                        i3++;
                        i4--;
                    }
                } finally {
                }
            }
            int i5 = (int) jG;
            try {
                byte[] bArr2 = new byte[i5];
                java.lang.System.arraycopy(bArr, 0, bArr2, 0, 8000);
                v60.A.c(wJ, bArr2, i3, (int) (jG - i3));
                F50.q qVar = new F50.q(bArr2, v60.O.t(bArr2, 0, i5));
                if (wJ != null) {
                    wJ.close();
                }
                return qVar;
            } catch (java.lang.OutOfMemoryError e) {
                throw new H50.C0257s.c(e);
            }
        } finally {
        }
    }

    @Override // F50.t
    public int a() {
        return this.b.h() - 2;
    }

    public java.lang.String b(int i, int i2) {
        return v60.O.i(this.a, i, i2);
    }

    public final int c(int i) {
        return this.b.e(i + 2);
    }

    public java.lang.String d() {
        if (a() == 0) {
            return null;
        }
        int iC = c(0);
        byte[] bArr = this.a;
        if (bArr[iC - 1] != 10) {
            return null;
        }
        return (bArr.length <= 1 || iC <= 1 || bArr[iC + (-2)] != 13) ? b60.C0535b.h : L30.a.b;
    }

    public byte[] e() {
        return this.a;
    }

    public final int f(int i) {
        return this.b.e(i + 1);
    }

    public java.lang.String g(int i) {
        return h(i, i + 1, true);
    }

    public java.lang.String h(int i, int i2, boolean z) {
        if (i == i2) {
            return "";
        }
        int iF = f(i);
        int iC = c(i2 - 1);
        if (z && this.a[iC - 1] == 10) {
            iC--;
        }
        return b(iF, iC);
    }

    public boolean o() {
        v60.B b = this.b;
        int iE = b.e(b.h() - 1);
        return iE == 0 || this.a[iE - 1] != 10;
    }

    public void q(java.io.OutputStream outputStream, int i) throws java.io.IOException {
        int iF = f(i);
        int iC = c(i);
        byte[] bArr = this.a;
        if (bArr[iC - 1] == 10) {
            iC--;
        }
        outputStream.write(bArr, iF, iC - iF);
    }

    public q(byte[] bArr, v60.B b) {
        this.a = bArr;
        this.b = b;
    }

    public q(java.io.File file) throws java.io.IOException {
        this(v60.A.d(file));
    }
}
