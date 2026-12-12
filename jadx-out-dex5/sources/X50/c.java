package X50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c {
    public final byte a;
    public final byte b;
    public final java.util.List<X50.c.b> c;
    public final int d;
    public final int e;
    public int f;
    public int g;

    public static class a extends X50.c.b {
        public a(java.lang.String str, long j) {
            super(X50.c.d.h(str, j));
        }

        @Override // X50.c.b
        public byte a() {
            return (byte) 103;
        }

        @Override // X50.c.b
        public int d() {
            return 0;
        }

        @Override // X50.c.b
        public int e() {
            return 0;
        }

        @Override // X50.c.b
        public void g(X50.t tVar) {
        }
    }

    public static abstract class b {
        public final byte[] a;
        public int b;
        public boolean c;

        public b(byte[] bArr) {
            this.a = bArr;
        }

        public static int b(X50.c.b bVar, X50.c.b bVar2) {
            byte[] bArr = bVar.a;
            byte[] bArr2 = bVar2.a;
            return X50.c.d(bArr, 0, bArr.length, bArr2, 0, bArr2.length);
        }

        public abstract byte a();

        public int c() {
            return X50.t.d(this.b) + X50.t.d(X50.c.h(r0, e())) + (this.a.length - this.b) + d();
        }

        public abstract int d();

        public abstract int e();

        public void f(X50.t tVar) {
            int length = this.a.length;
            int i = this.b;
            tVar.P(i);
            tVar.P(X50.c.h(r0, e()));
            tVar.write(this.a, this.b, length - i);
        }

        public abstract void g(X50.t tVar) throws java.io.IOException;
    }

    /* renamed from: X50.c$c, reason: collision with other inner class name */
    public static class C0079c extends X50.c.b {
        public final long d;

        public C0079c(byte[] bArr, long j) {
            super(bArr);
            this.d = j;
        }

        @Override // X50.c.b
        public byte a() {
            return X50.r.i;
        }

        @Override // X50.c.b
        public int d() {
            return X50.t.d(this.d);
        }

        @Override // X50.c.b
        public int e() {
            return 0;
        }

        @Override // X50.c.b
        public void g(X50.t tVar) {
            tVar.P(this.d);
        }
    }

    public static class d extends X50.c.b {
        public final e60.M d;
        public final e60.M e;
        public final long f;
        public final short g;
        public final byte[] h;
        public final byte[] i;
        public final byte[] j;

        public d(java.lang.String str, long j, e60.X x, e60.M m, e60.M m2, java.lang.String str2) {
            super(h(str, j));
            this.d = m;
            this.e = m2;
            this.f = x.g().getTime() / 1000;
            this.g = (short) x.f();
            java.lang.String name = x.getName();
            java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.UTF_8;
            this.h = name.getBytes(charset);
            this.i = x.c().getBytes(charset);
            this.j = str2.getBytes(charset);
        }

        public static byte[] h(java.lang.String str, long j) {
            byte[] bytes = str.getBytes(java.nio.charset.StandardCharsets.UTF_8);
            byte[] bArrCopyOf = java.util.Arrays.copyOf(bytes, bytes.length + 9);
            v60.I.l(bArrCopyOf, bArrCopyOf.length - 8, X50.r.b(j));
            return bArrCopyOf;
        }

        @Override // X50.c.b
        public byte a() {
            return (byte) 103;
        }

        @Override // X50.c.b
        public int d() {
            return X50.t.d(this.h.length) + 40 + this.h.length + X50.t.d(this.i.length) + this.i.length + X50.t.d(this.f) + 2 + X50.t.d(this.j.length) + this.j.length;
        }

        @Override // X50.c.b
        public int e() {
            return 1;
        }

        @Override // X50.c.b
        public void g(X50.t tVar) {
            tVar.x(this.d);
            tVar.x(this.e);
            tVar.R(this.h);
            tVar.R(this.i);
            tVar.P(this.f);
            tVar.z(this.g);
            tVar.R(this.j);
        }
    }

    public static class e extends X50.c.b {
        public final v60.E d;

        public e(int i, e60.M m, v60.E e) {
            super(h(i, m));
            this.d = e;
        }

        public static byte[] h(int i, e60.M m) {
            byte[] bArr = new byte[20];
            m.n(bArr, 0);
            return i < 20 ? java.util.Arrays.copyOf(bArr, i) : bArr;
        }

        @Override // X50.c.b
        public byte a() {
            return X50.r.g;
        }

        @Override // X50.c.b
        public int d() {
            int iH = this.d.h();
            if (iH == 0) {
                return X50.t.d(0L);
            }
            int iD = (iH > 7 ? X50.t.d(iH) : 0) + X50.t.d(this.d.e(0));
            for (int i = 1; i < iH; i++) {
                iD += X50.t.d(this.d.e(i) - this.d.e(i - 1));
            }
            return iD;
        }

        @Override // X50.c.b
        public int e() {
            int iH = this.d.h();
            if (iH == 0 || iH > 7) {
                return 0;
            }
            return iH;
        }

        @Override // X50.c.b
        public void g(X50.t tVar) throws java.io.IOException {
            int iH = this.d.h();
            if (iH == 0) {
                tVar.P(0L);
                return;
            }
            if (iH > 7) {
                tVar.P(iH);
            }
            tVar.P(this.d.e(0));
            for (int i = 1; i < iH; i++) {
                tVar.P(this.d.e(i) - this.d.e(i - 1));
            }
        }

        public void i() {
            this.d.b();
        }
    }

    public static class f extends X50.c.b {
        public final e60.InterfaceC0783b0 d;
        public final long e;

        public f(e60.InterfaceC0783b0 interfaceC0783b0, long j) {
            super(h(interfaceC0783b0));
            this.d = interfaceC0783b0;
            this.e = j;
        }

        public static byte[] h(e60.InterfaceC0783b0 interfaceC0783b0) {
            return interfaceC0783b0.getName().getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        @Override // X50.c.b
        public byte a() {
            return X50.r.f;
        }

        @Override // X50.c.b
        public int d() {
            int iD = X50.t.d(this.e);
            int iE = e();
            if (iE == 0) {
                return iD;
            }
            if (iE == 1) {
                return iD + 20;
            }
            if (iE == 2) {
                return iD + 40;
            }
            if (iE != 3 || !this.d.i()) {
                throw new java.lang.IllegalStateException();
            }
            int length = h(this.d.getTarget()).length;
            return iD + X50.t.d(length) + length;
        }

        @Override // X50.c.b
        public int e() {
            if (this.d.i()) {
                return 3;
            }
            if (this.d.c() == e60.InterfaceC0783b0.a.NEW && this.d.a() == null) {
                return 0;
            }
            return this.d.d() != null ? 2 : 1;
        }

        @Override // X50.c.b
        public void g(X50.t tVar) throws java.io.IOException {
            tVar.P(this.e);
            int iE = e();
            if (iE != 0) {
                if (iE == 1) {
                    e60.M mA = this.d.a();
                    if (!this.d.e()) {
                        throw new java.io.IOException(P50.a.d().Z8);
                    }
                    if (mA == null) {
                        throw new java.io.IOException(P50.a.d().S5);
                    }
                    tVar.x(mA);
                    return;
                }
                if (iE != 2) {
                    if (iE != 3 || !this.d.i()) {
                        throw new java.lang.IllegalStateException();
                    }
                    tVar.Q(this.d.getTarget().getName());
                    return;
                }
                e60.M mA2 = this.d.a();
                e60.M mD = this.d.d();
                if (!this.d.e()) {
                    throw new java.io.IOException(P50.a.d().Z8);
                }
                if (mA2 == null || mD == null) {
                    throw new java.io.IOException(P50.a.d().S5);
                }
                tVar.x(mA2);
                tVar.x(mD);
            }
        }
    }

    public c(byte b2, byte b3, int i, int i2) {
        this.a = b2;
        this.b = b3;
        this.d = i;
        this.e = i2;
        this.c = new java.util.ArrayList(i(b2, b3, i));
    }

    public static int c(byte[] bArr, int i, byte[] bArr2) {
        int iMin = java.lang.Math.min(i, java.lang.Math.min(bArr.length, bArr2.length));
        for (int i2 = 0; i2 < iMin; i2++) {
            if (bArr[i2] != bArr2[i2]) {
                return i2;
            }
        }
        return iMin;
    }

    public static int d(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4) {
        int i5 = i + i2;
        int i6 = i3 + i4;
        while (i < i5 && i3 < i6) {
            int i7 = i + 1;
            int i8 = i3 + 1;
            int i9 = (bArr[i] & v60.C1740a.b) - (bArr2[i3] & v60.C1740a.b);
            if (i9 != 0) {
                return i9;
            }
            i = i7;
            i3 = i8;
        }
        return i2 - i4;
    }

    public static int e(int i, int i2) {
        return i + 4 + (i2 * 3) + 2;
    }

    public static int h(int i, int i2) {
        return (i << 3) | i2;
    }

    public static int i(byte b2, byte b3, int i) {
        return java.lang.Math.min((int) java.lang.Math.ceil(i / (b2 != 103 ? b2 != 105 ? b2 != 111 ? 35.31d : 4.19d : b3 != 111 ? 27.44d : 11.57d : 101.14d)), 4096);
    }

    public static boolean n(byte b2) {
        return b2 == 114 || b2 == 111;
    }

    public final X50.b a(X50.c.b bVar) {
        return new X50.b(e(bVar.c(), 1) + 24);
    }

    public byte b() {
        return this.a;
    }

    public final int f(int i, boolean z) {
        return e(this.f + i, this.g + (z ? 1 : 0));
    }

    public int g() {
        return f(0, false);
    }

    public byte[] j() {
        return this.c.get(r0.size() - 1).a;
    }

    public void k(X50.c.b bVar) throws X50.b {
        if (!p(bVar, true)) {
            throw a(bVar);
        }
    }

    public final boolean l() {
        int size = this.c.size();
        return (size == 0 || (size + 1) % this.e == 0) && this.g < 65535;
    }

    public boolean m() {
        if (n(this.a)) {
            return true;
        }
        return this.a == 105 && n(this.b);
    }

    public boolean o(X50.c.b bVar) {
        if ((bVar instanceof X50.c.e) && e(bVar.c(), 1) > this.d) {
            ((X50.c.e) bVar).i();
        }
        if (p(bVar, true)) {
            return true;
        }
        if (l()) {
            return p(bVar, false);
        }
        return false;
    }

    public final boolean p(X50.c.b bVar, boolean z) {
        int iC;
        byte[] bArr = bVar.a;
        boolean z2 = z && l();
        if (z2) {
            iC = 0;
        } else {
            java.util.List<X50.c.b> list = this.c;
            byte[] bArr2 = list.get(list.size() - 1).a;
            iC = c(bArr2, bArr2.length, bArr);
            if (iC <= 5 && this.b == 114) {
                z2 = true;
                iC = 0;
            } else if (iC == 0) {
                z2 = true;
            }
        }
        bVar.c = z2;
        bVar.b = iC;
        int iC2 = bVar.c();
        if (f(iC2, z2) > this.d) {
            return false;
        }
        this.f += iC2;
        this.c.add(bVar);
        if (z2) {
            this.g++;
        }
        return true;
    }

    public void q(X50.t tVar) throws java.io.IOException {
        tVar.a(this.a);
        v60.B b2 = new v60.B(this.g);
        for (X50.c.b bVar : this.c) {
            if (bVar.c) {
                b2.a(tVar.c());
            }
            bVar.f(tVar);
            bVar.g(tVar);
        }
        if (b2.h() == 0 || b2.h() > 65535) {
            throw new java.lang.IllegalStateException();
        }
        for (int i = 0; i < b2.h(); i++) {
            tVar.B(b2.e(i));
        }
        tVar.z(b2.h());
        tVar.j();
    }
}
