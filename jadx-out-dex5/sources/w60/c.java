package w60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c extends java.io.InputStream {
    public final byte[] a;
    public final byte[] b;
    public final java.io.InputStream c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public final boolean i;
    public final boolean j;

    public static class a extends java.io.IOException {
        public static final long a = 1;
    }

    public enum b {
        DETECT_BINARY,
        ABORT_IF_BINARY,
        FOR_CHECKOUT;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static w60.c.b[] valuesCustom() {
            w60.c.b[] bVarArrValuesCustom = values();
            int length = bVarArrValuesCustom.length;
            w60.c.b[] bVarArr = new w60.c.b[length];
            java.lang.System.arraycopy(bVarArrValuesCustom, 0, bVarArr, 0, length);
            return bVarArr;
        }
    }

    public c(java.io.InputStream inputStream, java.util.Set<w60.c.b> set) {
        this.a = new byte[1];
        this.b = new byte[8192];
        this.c = inputStream;
        this.h = set != null && set.contains(w60.c.b.DETECT_BINARY);
        this.i = set != null && set.contains(w60.c.b.ABORT_IF_BINARY);
        this.j = set != null && set.contains(w60.c.b.FOR_CHECKOUT);
    }

    public static w60.c a(java.io.InputStream inputStream, w60.c.b... bVarArr) {
        if (bVarArr == null) {
            return new w60.c(inputStream, (java.util.Set<w60.c.b>) null);
        }
        java.util.EnumSet enumSetNoneOf = java.util.EnumSet.noneOf(w60.c.b.class);
        enumSetNoneOf.addAll(java.util.Arrays.asList(bVarArr));
        return new w60.c(inputStream, enumSetNoneOf);
    }

    public final boolean b() throws java.io.IOException {
        int i;
        this.d = 0;
        while (true) {
            int i2 = this.d;
            byte[] bArr = this.b;
            if (i2 >= bArr.length || (i = this.c.read(bArr, i2, bArr.length - i2)) < 0) {
                break;
            }
            this.d += i;
        }
        int i3 = this.d;
        if (i3 < 1) {
            this.d = -1;
            return false;
        }
        if (this.h) {
            boolean zK = F50.q.k(this.b, i3);
            this.g = zK;
            this.f = zK;
            this.h = false;
            if (zK && this.i) {
                throw new w60.c.a();
            }
            if (!zK && this.j) {
                this.f = F50.q.n(this.b, this.d);
            }
        }
        this.e = 0;
        return true;
    }

    public boolean c() {
        return this.g;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.c.close();
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        if (read(this.a, 0, 1) == 1) {
            return this.a[0] & v60.C1740a.b;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        int i3;
        if (i2 == 0) {
            return 0;
        }
        if (this.d == -1) {
            return -1;
        }
        int i4 = i2 + i;
        int i5 = i;
        while (true) {
            if (i5 >= i4 || (this.e == this.d && !b())) {
                break;
            }
            byte[] bArr2 = this.b;
            int i6 = this.e;
            int i7 = i6 + 1;
            this.e = i7;
            byte b2 = bArr2[i6];
            if (!this.f && b2 == 13) {
                if (i7 == this.d && !b()) {
                    bArr[i5] = 13;
                    i5++;
                    break;
                }
                byte[] bArr3 = this.b;
                int i8 = this.e;
                if (bArr3[i8] == 10) {
                    i3 = i5 + 1;
                    bArr[i5] = 10;
                    this.e = i8 + 1;
                } else {
                    i3 = i5 + 1;
                    bArr[i5] = 13;
                }
                i5 = i3;
            } else {
                bArr[i5] = b2;
                i5++;
            }
        }
        if (i5 == i) {
            return -1;
        }
        return i5 - i;
    }

    @java.lang.Deprecated
    public c(java.io.InputStream inputStream, boolean z) {
        this(inputStream, z, false);
    }

    @java.lang.Deprecated
    public c(java.io.InputStream inputStream, boolean z, boolean z2) {
        this.a = new byte[1];
        this.b = new byte[8192];
        this.c = inputStream;
        this.h = z;
        this.i = z2;
        this.j = false;
    }
}
