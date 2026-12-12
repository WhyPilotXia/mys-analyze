package w20;

/* renamed from: w20.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1769a implements w20.d, t20.InterfaceC1576a {
    public final short a;
    public final int b;
    public final int c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public java.lang.String l;
    public long m;
    public long n;
    public long o;
    public long p;

    public C1769a(short s) {
        if (s == 1 || s == 2) {
            this.b = 110;
            this.c = 4;
        } else if (s == 4) {
            this.b = 76;
            this.c = 0;
        } else {
            if (s != 8) {
                throw new java.lang.IllegalArgumentException("Unknown header type");
            }
            this.b = 26;
            this.c = 2;
        }
        this.a = s;
    }

    public boolean A() {
        return w20.e.b(this.j) == 4096;
    }

    public boolean B() {
        return w20.e.b(this.j) == 32768;
    }

    public boolean C() {
        return w20.e.b(this.j) == 49152;
    }

    public boolean D() {
        return w20.e.b(this.j) == 40960;
    }

    public void E(long j) {
        a();
        this.d = j & 4294967295L;
    }

    public void F(long j) {
        c();
        this.i = j;
    }

    public void G(long j) {
        a();
        this.h = j;
    }

    public void H(long j) {
        a();
        this.i = j;
    }

    public void I(long j) {
        this.f = j;
    }

    public void J(long j) {
        this.g = j;
    }

    public void K(long j) {
        long j2 = 61440 & j;
        switch ((int) j2) {
            case 4096:
            case 8192:
            case 16384:
            case 24576:
            case 32768:
            case w20.d.X4 /* 36864 */:
            case 40960:
            case w20.d.U4 /* 49152 */:
                this.j = j;
                return;
            default:
                throw new java.lang.IllegalArgumentException("Unknown mode. Full: " + java.lang.Long.toHexString(j) + " Masked: " + java.lang.Long.toHexString(j2));
        }
    }

    public void L(java.lang.String str) {
        this.l = str;
    }

    public void M(long j) {
        this.m = j;
    }

    public void N(long j) {
        c();
        this.o = j;
    }

    public void O(long j) {
        a();
        this.n = j;
    }

    public void P(long j) {
        a();
        this.o = j;
    }

    public void Q(long j) {
        if (j >= 0 && j <= 4294967295L) {
            this.e = j;
            return;
        }
        throw new java.lang.IllegalArgumentException("Invalid entry size <" + j + ">");
    }

    public void R(long j) {
        this.k = j;
    }

    public void S(java.nio.file.attribute.FileTime fileTime) {
        this.k = fileTime.to(java.util.concurrent.TimeUnit.SECONDS);
    }

    public void T(long j) {
        this.p = j;
    }

    public final void a() {
        if ((this.a & 3) == 0) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    @Override // t20.InterfaceC1576a
    public java.util.Date b() {
        return new java.util.Date(v() * 1000);
    }

    public final void c() {
        if ((this.a & 12) == 0) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public int d() {
        return this.c;
    }

    public long e() {
        a();
        return this.d & 4294967295L;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        w20.C1769a c1769a = (w20.C1769a) obj;
        java.lang.String str = this.l;
        return str == null ? c1769a.l == null : str.equals(c1769a.l);
    }

    public int f() {
        int i;
        int i2 = this.c;
        if (i2 != 0 && (i = (int) (this.e % i2)) > 0) {
            return i2 - i;
        }
        return 0;
    }

    public long g() {
        c();
        return this.i;
    }

    @Override // t20.InterfaceC1576a
    public java.lang.String getName() {
        return this.l;
    }

    @Override // t20.InterfaceC1576a
    public long getSize() {
        return this.e;
    }

    public long h() {
        a();
        return this.h;
    }

    public int hashCode() {
        return java.util.Objects.hash(this.l);
    }

    public long i() {
        a();
        return this.i;
    }

    @Override // t20.InterfaceC1576a
    public boolean isDirectory() {
        return w20.e.b(this.j) == 16384;
    }

    public short j() {
        return this.a;
    }

    public long k() {
        return this.f;
    }

    @java.lang.Deprecated
    public int l() {
        return n(null);
    }

    public int m(long j) {
        int i = this.c;
        if (i == 0) {
            return 0;
        }
        int i2 = this.b + 1;
        if (this.l != null) {
            i2 = (int) (i2 + j);
        }
        int i3 = i2 % i;
        if (i3 > 0) {
            return i - i3;
        }
        return 0;
    }

    public int n(java.nio.charset.Charset charset) {
        if (this.l == null) {
            return 0;
        }
        return charset == null ? m(r0.length()) : m(r0.getBytes(charset).length);
    }

    public int o() {
        return this.b;
    }

    public long p() {
        return this.g;
    }

    public long q() {
        if (this.j != 0 || w20.d.p5.equals(this.l)) {
            return this.j;
        }
        return 32768L;
    }

    public long r() {
        long j = this.m;
        return j == 0 ? isDirectory() ? 2L : 1L : j;
    }

    public long s() {
        c();
        return this.o;
    }

    public long t() {
        a();
        return this.n;
    }

    public long u() {
        a();
        return this.o;
    }

    public long v() {
        return this.k;
    }

    public long w() {
        return this.p;
    }

    public boolean x() {
        return w20.e.b(this.j) == 24576;
    }

    public boolean y() {
        return w20.e.b(this.j) == 8192;
    }

    public boolean z() {
        return w20.e.b(this.j) == 36864;
    }

    public C1769a(java.lang.String str) {
        this((short) 1, str);
    }

    public C1769a(short s, java.lang.String str) {
        this(s);
        this.l = str;
    }

    public C1769a(java.lang.String str, long j) {
        this(str);
        Q(j);
    }

    public C1769a(short s, java.lang.String str, long j) {
        this(s, str);
        Q(j);
    }

    public C1769a(java.io.File file, java.lang.String str) {
        this((short) 1, file, str);
    }

    public C1769a(java.nio.file.Path path, java.lang.String str, java.nio.file.LinkOption... linkOptionArr) throws java.io.IOException {
        this((short) 1, path, str, linkOptionArr);
    }

    public C1769a(short s, java.io.File file, java.lang.String str) {
        this(s, str, file.isFile() ? file.length() : 0L);
        if (file.isDirectory()) {
            K(16384L);
        } else if (file.isFile()) {
            K(32768L);
        } else {
            throw new java.lang.IllegalArgumentException("Cannot determine type of file " + file.getName());
        }
        R(file.lastModified() / 1000);
    }

    public C1769a(short s, java.nio.file.Path path, java.lang.String str, java.nio.file.LinkOption... linkOptionArr) throws java.io.IOException {
        this(s, str, java.nio.file.Files.isRegularFile(path, linkOptionArr) ? java.nio.file.Files.size(path) : 0L);
        if (java.nio.file.Files.isDirectory(path, linkOptionArr)) {
            K(16384L);
        } else if (java.nio.file.Files.isRegularFile(path, linkOptionArr)) {
            K(32768L);
        } else {
            throw new java.lang.IllegalArgumentException("Cannot determine type of file " + path);
        }
        S(java.nio.file.Files.getLastModifiedTime(path, linkOptionArr));
    }
}
