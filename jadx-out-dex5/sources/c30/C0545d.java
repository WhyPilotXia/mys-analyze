package c30;

/* renamed from: c30.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0545d extends c30.AbstractC0542a {
    public static final int f = 1024;
    public final java.io.InputStream b;
    public c30.C0545d.b c;
    public byte[] d;
    public long e;

    /* renamed from: c30.d$b */
    public class b {
        public final byte[] a;
        public c30.C0545d.b b;
        public boolean c;

        public b(byte[] bArr) {
            this.a = bArr;
        }

        public c30.C0545d.b a() throws java.io.IOException {
            c30.C0545d.b bVar = this.b;
            if (bVar != null) {
                return bVar;
            }
            if (this.c) {
                return null;
            }
            this.c = true;
            c30.C0545d.b bVarL = c30.C0545d.this.l();
            this.b = bVarL;
            return bVarL;
        }
    }

    public C0545d(java.io.InputStream inputStream, java.lang.String str) {
        super(str);
        this.e = -1L;
        this.b = new java.io.BufferedInputStream(inputStream);
    }

    @Override // c30.AbstractC0542a
    public byte[] a() throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        for (c30.C0545d.b bVarK = k(); bVarK != null; bVarK = bVarK.a()) {
            byteArrayOutputStream.write(bVarK.a);
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // c30.AbstractC0542a
    public byte[] c(long j, int i) throws java.io.IOException {
        if (j >= 0 && i >= 0) {
            long j2 = i + j;
            if (j2 >= 0 && j2 <= h()) {
                java.io.InputStream inputStreamF = f();
                b30.C0522d.x(inputStreamF, j);
                byte[] bArr = new byte[i];
                int i2 = 0;
                do {
                    int i3 = inputStreamF.read(bArr, i2, i - i2);
                    if (i3 < 1) {
                        throw new java.io.IOException("Could not read block.");
                    }
                    i2 += i3;
                } while (i2 < i);
                return bArr;
            }
        }
        throw new java.io.IOException("Could not read block (block start: " + j + ", block length: " + i + ", data length: " + this.e + ").");
    }

    @Override // c30.AbstractC0542a
    public java.lang.String d() {
        return "Inputstream: '" + e() + "'";
    }

    @Override // c30.AbstractC0542a
    public java.io.InputStream f() throws java.io.IOException {
        return new c30.C0545d.c();
    }

    @Override // c30.AbstractC0542a
    public long h() throws java.io.IOException {
        long j = this.e;
        if (j >= 0) {
            return j;
        }
        java.io.InputStream inputStreamF = f();
        long j2 = 0;
        while (true) {
            long jSkip = inputStreamF.skip(e60.r.e);
            if (jSkip <= 0) {
                this.e = j2;
                return j2;
            }
            j2 += jSkip;
        }
    }

    public final c30.C0545d.b k() throws java.io.IOException {
        if (this.c == null) {
            this.c = l();
        }
        return this.c;
    }

    public final c30.C0545d.b l() throws java.io.IOException {
        if (this.d == null) {
            this.d = new byte[1024];
        }
        int i = this.b.read(this.d);
        if (i < 1) {
            return null;
        }
        if (i < 1024) {
            byte[] bArr = new byte[i];
            java.lang.System.arraycopy(this.d, 0, bArr, 0, i);
            return new c30.C0545d.b(bArr);
        }
        byte[] bArr2 = this.d;
        this.d = null;
        return new c30.C0545d.b(bArr2);
    }

    /* renamed from: c30.d$c */
    public class c extends java.io.InputStream {
        public c30.C0545d.b a;
        public boolean b;
        public int c;

        public c() {
        }

        @Override // java.io.InputStream
        public int read() throws java.io.IOException {
            if (this.a == null) {
                if (this.b) {
                    return -1;
                }
                this.a = c30.C0545d.this.k();
                this.b = true;
            }
            c30.C0545d.b bVar = this.a;
            if (bVar != null && this.c >= bVar.a.length) {
                this.a = bVar.a();
                this.c = 0;
            }
            c30.C0545d.b bVar2 = this.a;
            if (bVar2 == null) {
                return -1;
            }
            int i = this.c;
            byte[] bArr = bVar2.a;
            if (i >= bArr.length) {
                return -1;
            }
            this.c = i + 1;
            return bArr[i] & v60.C1740a.b;
        }

        @Override // java.io.InputStream
        public long skip(long j) throws java.io.IOException {
            if (j <= 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                if (this.a == null) {
                    if (this.b) {
                        return -1L;
                    }
                    this.a = c30.C0545d.this.k();
                    this.b = true;
                }
                c30.C0545d.b bVar = this.a;
                if (bVar != null && this.c >= bVar.a.length) {
                    this.a = bVar.a();
                    this.c = 0;
                }
                c30.C0545d.b bVar2 = this.a;
                if (bVar2 == null || this.c >= bVar2.a.length) {
                    break;
                }
                int iMin = java.lang.Math.min((int) java.lang.Math.min(e60.r.e, j2), this.a.a.length - this.c);
                this.c += iMin;
                j2 -= iMin;
            }
            return j - j2;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
            int i3;
            java.util.Objects.requireNonNull(bArr, "array");
            if (i < 0 || i > bArr.length || i2 < 0 || (i3 = i + i2) > bArr.length || i3 < 0) {
                throw new java.lang.IndexOutOfBoundsException();
            }
            if (i2 == 0) {
                return 0;
            }
            if (this.a == null) {
                if (this.b) {
                    return -1;
                }
                this.a = c30.C0545d.this.k();
                this.b = true;
            }
            c30.C0545d.b bVar = this.a;
            if (bVar != null && this.c >= bVar.a.length) {
                this.a = bVar.a();
                this.c = 0;
            }
            c30.C0545d.b bVar2 = this.a;
            if (bVar2 == null) {
                return -1;
            }
            int i4 = this.c;
            byte[] bArr2 = bVar2.a;
            if (i4 >= bArr2.length) {
                return -1;
            }
            int iMin = java.lang.Math.min(i2, bArr2.length - i4);
            java.lang.System.arraycopy(this.a.a, this.c, bArr, i, iMin);
            this.c += iMin;
            return iMin;
        }
    }
}
