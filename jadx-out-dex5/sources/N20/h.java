package N20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h extends C20.c {
    public static final int f = 60;
    public static final int g = 256;
    public static final int h = 65536;
    public static final int i = 16777216;
    public static final int j = 240;
    public static final int k = 244;
    public static final int l = 248;
    public static final int m = 252;
    public static final int n = 4;
    public static final int o = 11;
    public static final int p = 1024;
    public static final int q = 32768;
    public static final int r = 1;
    public static final int s = 2;
    public static final int t = 3;
    public static final int u = 4;
    public static final int v = 64;
    public final J20.c a;
    public final java.io.OutputStream b;
    public final Y20.f.a c;
    public final byte[] d;
    public boolean e;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[J20.c.b.a.values().length];
            a = iArr;
            try {
                iArr[J20.c.b.a.LITERAL.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[J20.c.b.a.BACK_REFERENCE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[J20.c.b.a.EOD.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
        }
    }

    public h(java.io.OutputStream outputStream, long j2) throws java.io.IOException {
        this(outputStream, j2, 32768);
    }

    public static J20.d.b b(int i2) {
        return J20.d.b(i2).j(4).f(64).i(i2).g(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(J20.c.b bVar) throws java.io.IOException {
        int i2 = N20.h.a.a[bVar.a().ordinal()];
        if (i2 == 1) {
            r((J20.c.e) bVar);
        } else {
            if (i2 != 2) {
                return;
            }
            e((J20.c.a) bVar);
        }
    }

    public final void B(J20.c.e eVar, int i2) throws java.io.IOException {
        P(k, 2, i2, eVar);
    }

    public final void P(int i2, int i3, int i4, J20.c.e eVar) throws java.io.IOException {
        this.b.write(i2);
        Q(i3, i4 - 1);
        this.b.write(eVar.b(), eVar.d(), i4);
    }

    public final void Q(int i2, int i3) throws java.io.IOException {
        Y20.f.g(this.c, i3, i2);
    }

    public final void R(long j2) throws java.io.IOException {
        boolean z;
        do {
            int i2 = (int) (127 & j2);
            z = j2 > ((long) i2);
            if (z) {
                i2 |= 128;
            }
            this.b.write(i2);
            j2 >>= 7;
        } while (z);
    }

    public void c() throws java.io.IOException {
        if (this.e) {
            return;
        }
        this.a.f();
        this.e = true;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        try {
            c();
        } finally {
            this.b.close();
        }
    }

    public final void e(J20.c.a aVar) throws java.io.IOException {
        int iB = aVar.b();
        int iC = aVar.c();
        if (iB >= 4 && iB <= 11 && iC <= 1024) {
            j(iB, iC);
        } else if (iC < 32768) {
            o(iB, iC);
        } else {
            f(iB, iC);
        }
    }

    public final void f(int i2, int i3) throws java.io.IOException {
        g(3, 4, i2, i3);
    }

    public final void g(int i2, int i3, int i4, int i5) throws java.io.IOException {
        this.b.write(i2 | ((i4 - 1) << 2));
        Q(i3, i5);
    }

    public final void j(int i2, int i3) throws java.io.IOException {
        this.b.write(((i2 - 4) << 2) | 1 | ((i3 & N20.e.i) >> 3));
        this.b.write(i3 & 255);
    }

    public final void o(int i2, int i3) throws java.io.IOException {
        g(2, 2, i2, i3);
    }

    public final void r(J20.c.e eVar) throws java.io.IOException {
        int iC = eVar.c();
        if (iC <= 60) {
            w(eVar, iC);
            return;
        }
        if (iC <= 256) {
            x(eVar, iC);
            return;
        }
        if (iC <= 65536) {
            B(eVar, iC);
        } else if (iC <= 16777216) {
            z(eVar, iC);
        } else {
            s(eVar, iC);
        }
    }

    public final void s(J20.c.e eVar, int i2) throws java.io.IOException {
        P(m, 4, i2, eVar);
    }

    public final void w(J20.c.e eVar, int i2) throws java.io.IOException {
        P((i2 - 1) << 2, 0, i2, eVar);
    }

    @Override // java.io.OutputStream
    public void write(int i2) throws java.io.IOException {
        byte[] bArr = this.d;
        bArr[0] = (byte) (i2 & 255);
        write(bArr);
    }

    public final void x(J20.c.e eVar, int i2) throws java.io.IOException {
        P(240, 1, i2, eVar);
    }

    public final void z(J20.c.e eVar, int i2) throws java.io.IOException {
        P(l, 3, i2, eVar);
    }

    public h(java.io.OutputStream outputStream, long j2, int i2) throws java.io.IOException {
        this(outputStream, j2, b(i2).a());
    }

    public h(java.io.OutputStream outputStream, long j2, J20.d dVar) throws java.io.IOException {
        this.d = new byte[1];
        this.b = outputStream;
        this.c = new Y20.f.d(outputStream);
        this.a = new J20.c(dVar, new J20.c.InterfaceC0036c() { // from class: N20.g
            @Override // J20.c.InterfaceC0036c
            public final void a(J20.c.b bVar) throws java.io.IOException {
                this.a.d(bVar);
            }
        });
        R(j2);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i2, int i3) throws java.io.IOException {
        this.a.d(bArr, i2, i3);
    }
}
