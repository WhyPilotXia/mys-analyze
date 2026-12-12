package u60;

/* renamed from: u60.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1637b {
    public int a;
    public int b;
    public int c;
    public byte[][] d;
    public u60.C1637b.a e = new u60.C1637b.a(null, 0);

    /* renamed from: u60.b$a */
    public static class a {
        public int a;
        public int b;
        public byte[] c;
        public int d;

        public a(byte[] bArr, int i) {
            d(bArr, i);
        }

        public int a() {
            return this.a;
        }

        public boolean b() {
            return this.b < this.d;
        }

        public int c() {
            while (true) {
                int i = this.b;
                if (i >= this.d) {
                    return this.a;
                }
                int i2 = this.a * 31;
                byte[] bArr = this.c;
                this.b = i + 1;
                this.a = i2 + bArr[i];
            }
        }

        public void d(byte[] bArr, int i) {
            this.c = bArr;
            this.d = i;
            this.b = 0;
            this.a = 0;
        }

        public int e() {
            return this.b;
        }

        public int f() {
            byte[] bArr;
            int i;
            int i2;
            do {
                int i3 = this.a * 31;
                bArr = this.c;
                int i4 = this.b;
                i = i3 + bArr[i4];
                this.a = i;
                i2 = i4 + 1;
                this.b = i2;
                if (i2 == this.d) {
                    break;
                }
            } while (bArr[i2] != 47);
            return i;
        }

        public java.lang.String toString() {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            for (int i = 0; i < this.b; i++) {
                sb.append((char) this.c[i]);
            }
            sb.append(" | ");
            for (int i2 = this.b; i2 < this.d; i2++) {
                sb.append((char) this.c[i2]);
            }
            return sb.toString();
        }
    }

    public C1637b(int i) {
        h(1 << java.lang.Integer.highestOneBit((i * 2) - 1));
    }

    public static byte[] d(byte[] bArr, int i) {
        if (bArr.length == i) {
            return bArr;
        }
        byte[] bArr2 = new byte[i];
        java.lang.System.arraycopy(bArr, 0, bArr2, 0, i);
        return bArr2;
    }

    public static boolean e(byte[] bArr, byte[] bArr2, int i) {
        if (bArr.length != i || bArr2.length < i) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (bArr[i2] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    public byte[] a(byte[] bArr, int i, int i2) {
        int i3 = this.c;
        int i4 = i2 & i3;
        byte[][] bArr2 = this.d;
        while (true) {
            byte[] bArr3 = bArr2[i4];
            if (bArr3 == null) {
                byte[] bArrD = d(bArr, i);
                int i5 = this.a + 1;
                this.a = i5;
                if (i5 == this.b) {
                    g();
                    i(bArrD, i2);
                } else {
                    bArr2[i4] = bArrD;
                }
                return bArrD;
            }
            if (e(bArr3, bArr, i)) {
                return bArr3;
            }
            i4 = (i4 + 1) & i3;
        }
    }

    public final int b(byte[] bArr) {
        int iC = new u60.C1637b.a(bArr, bArr.length).c();
        int i = this.c;
        int i2 = iC & i;
        byte[][] bArr2 = this.d;
        int i3 = 0;
        while (true) {
            byte[] bArr3 = bArr2[i2];
            if (bArr3 == null) {
                return -1;
            }
            if (e(bArr3, bArr, bArr.length)) {
                return i3;
            }
            i2 = (i2 + 1) & i;
            i3++;
        }
    }

    public boolean c(byte[] bArr, int i, int i2) {
        return f(bArr, i, i2) != null;
    }

    public final byte[] f(byte[] bArr, int i, int i2) {
        int i3 = this.c;
        int i4 = i2 & i3;
        byte[][] bArr2 = this.d;
        while (true) {
            byte[] bArr3 = bArr2[i4];
            if (bArr3 == null) {
                return null;
            }
            if (e(bArr3, bArr, i)) {
                return bArr3;
            }
            i4 = (i4 + 1) & i3;
        }
    }

    public final void g() {
        byte[][] bArr = this.d;
        h(bArr.length << 1);
        for (byte[] bArr2 : bArr) {
            if (bArr2 != null) {
                this.e.d(bArr2, bArr2.length);
                i(bArr2, this.e.c());
            }
        }
    }

    public final void h(int i) {
        if (i < 2) {
            i = 2;
        }
        this.b = i >> 1;
        this.c = i - 1;
        this.d = new byte[i][];
    }

    public final void i(byte[] bArr, int i) {
        int i2 = this.c;
        int i3 = i & i2;
        byte[][] bArr2 = this.d;
        while (bArr2[i3] != null) {
            i3 = (i3 + 1) & i2;
        }
        bArr2[i3] = bArr;
    }

    public boolean j() {
        return this.a == 0;
    }

    public int k() {
        return this.a;
    }

    public byte[][] l() {
        byte[][] bArr = new byte[this.a][];
        int i = 0;
        for (byte[] bArr2 : this.d) {
            if (bArr2 != null) {
                bArr[i] = bArr2;
                i++;
            }
        }
        return bArr;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append('[');
        for (byte[] bArr : this.d) {
            if (bArr != null) {
                if (sb.length() > 1) {
                    sb.append(" , ");
                }
                sb.append('\"');
                sb.append(v60.O.h(bArr));
                sb.append('\"');
                sb.append('(');
                sb.append(b(bArr));
                sb.append(')');
            }
        }
        sb.append(']');
        return sb.toString();
    }
}
