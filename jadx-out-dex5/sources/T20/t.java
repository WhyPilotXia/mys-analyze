package T20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class t {
    public static final int[] C = {P30.A.f, 254, 208, 13};
    public final T20.q A;
    public int B;
    public int a;
    public int b;
    public long c;
    public long d;
    public int e;
    public java.io.InputStream f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public T20.u z;

    public t(T20.q qVar) {
        this.A = qVar;
    }

    public int A() {
        return this.y;
    }

    public final void B(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        if (this.z.b()) {
            S20.C0320c c0320c = S20.u.j;
            K((a("archive_size_hi", inputStream, c0320c) << 32) | a("archive_size_lo", inputStream, c0320c));
            this.B = inputStream.available();
            N(a("archive_next_count", inputStream, c0320c));
            J(a("archive_modtime", inputStream, c0320c));
            this.x = a("file_count", inputStream, c0320c);
        }
    }

    public final void C(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        if (z().k()) {
            this.g = a("band_headers_size", inputStream, S20.u.j);
            L(a("attr_definition_count", inputStream, r0));
        }
    }

    public final void D(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        S20.C0320c c0320c = S20.u.j;
        this.w = a("ic_count", inputStream, c0320c);
        this.v = a("default_class_minver", inputStream, c0320c);
        this.u = a("default_class_majver", inputStream, c0320c);
        this.h = a("class_count", inputStream, c0320c);
    }

    public final void E(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        S20.C0320c c0320c = S20.u.j;
        this.t = a("cp_Utf8_count", inputStream, c0320c);
        if (z().c()) {
            this.o = a("cp_Int_count", inputStream, c0320c);
            this.m = a("cp_Float_count", inputStream, c0320c);
            this.p = a("cp_Long_count", inputStream, c0320c);
            this.k = a("cp_Double_count", inputStream, c0320c);
        }
        this.s = a("cp_String_count", inputStream, c0320c);
        this.i = a("cp_Class_count", inputStream, c0320c);
        this.r = a("cp_Signature_count", inputStream, c0320c);
        this.j = a("cp_Descr_count", inputStream, c0320c);
        this.l = a("cp_Field_count", inputStream, c0320c);
        this.q = a("cp_Method_count", inputStream, c0320c);
        this.n = a("cp_Imethod_count", inputStream, c0320c);
    }

    public void F(java.io.InputStream inputStream) throws S20.G, java.lang.Error, java.io.IOException {
        int[] iArrB = b("archive_magic_word", inputStream, S20.u.d, C.length);
        int i = 0;
        while (true) {
            int[] iArr = C;
            if (i >= iArr.length) {
                S20.C0320c c0320c = S20.u.j;
                I(a("archive_minver", inputStream, c0320c));
                H(a("archive_majver", inputStream, c0320c));
                this.z = new T20.u(a("archive_options", inputStream, c0320c));
                B(inputStream);
                C(inputStream);
                E(inputStream);
                D(inputStream);
                if (h() > 0) {
                    byte[] bArr = new byte[h()];
                    G(inputStream, bArr);
                    M(bArr);
                }
                this.B -= inputStream.available();
                return;
            }
            if (iArrB[i] != iArr[i]) {
                throw new java.lang.Error("Bad header");
            }
            i++;
        }
    }

    public final void G(java.io.InputStream inputStream, byte[] bArr) throws S20.G, java.io.IOException {
        int i = inputStream.read(bArr);
        if (i == -1) {
            throw new java.io.EOFException("Failed to read any data from input stream");
        }
        while (i < bArr.length) {
            int i2 = inputStream.read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new java.io.EOFException("Failed to read some data from input stream");
            }
            i += i2;
        }
    }

    public final void H(int i) throws S20.G {
        if (i == 150) {
            this.a = i;
            return;
        }
        throw new S20.G("Invalid segment major version: " + i);
    }

    public final void I(int i) throws S20.G {
        if (i != 7) {
            throw new S20.G("Invalid segment minor version");
        }
        this.b = i;
    }

    public void J(long j) {
        this.c = j;
    }

    public void K(long j) {
        this.d = j;
    }

    public final void L(long j) {
        this.e = (int) j;
    }

    public final void M(byte[] bArr) {
        this.f = new java.io.ByteArrayInputStream(bArr);
    }

    public void N(long j) {
        this.y = (int) j;
    }

    public void O() {
    }

    public final int a(java.lang.String str, java.io.InputStream inputStream, S20.C0320c c0320c) throws S20.G, java.io.IOException {
        int iA = c0320c.a(inputStream);
        this.A.i(2, "Parsed #" + str + " as " + iA);
        return iA;
    }

    public final int[] b(java.lang.String str, java.io.InputStream inputStream, S20.C0320c c0320c, int i) throws S20.G, java.io.IOException {
        this.A.i(2, "Parsed #" + str + " (" + i + ")");
        return c0320c.c(i, inputStream);
    }

    public long c() {
        return this.c;
    }

    public long d() {
        return this.d;
    }

    public int e() {
        return this.B;
    }

    public int f() {
        return this.e;
    }

    public java.io.InputStream g() {
        if (this.f == null) {
            this.f = new java.io.ByteArrayInputStream(new byte[0]);
        }
        return this.f;
    }

    public int h() {
        return this.g;
    }

    public int i() {
        return this.h;
    }

    public int j() {
        return this.i;
    }

    public int k() {
        return this.j;
    }

    public int l() {
        return this.k;
    }

    public int m() {
        return this.l;
    }

    public int n() {
        return this.m;
    }

    public int o() {
        return this.n;
    }

    public int p() {
        return this.o;
    }

    public int q() {
        return this.p;
    }

    public int r() {
        return this.q;
    }

    public int s() {
        return this.r;
    }

    public int t() {
        return this.s;
    }

    public int u() {
        return this.t;
    }

    public int v() {
        return this.u;
    }

    public int w() {
        return this.v;
    }

    public int x() {
        return this.w;
    }

    public int y() {
        return this.x;
    }

    public T20.u z() {
        return this.z;
    }
}
