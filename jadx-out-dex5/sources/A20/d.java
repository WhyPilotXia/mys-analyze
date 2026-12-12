package A20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d extends t20.AbstractC1578c {
    public static final int t = 256;
    public final byte[] d;
    public final int e;
    public final byte[] f;
    public final int g;
    public boolean h;
    public long i;
    public long j;
    public final java.io.InputStream k;
    public java.util.List<java.io.InputStream> l;
    public int m;
    public A20.c n;
    public final org.apache.commons.compress.archivers.zip.Y o;
    public final java.lang.String p;
    public java.util.Map<java.lang.String, java.lang.String> q;
    public final java.util.List<A20.h> r;
    public final boolean s;

    public d(java.io.InputStream inputStream) {
        this(inputStream, 10240, 512);
    }

    private boolean V() {
        A20.c cVar = this.n;
        return cVar != null && cVar.isDirectory();
    }

    public static boolean a0(byte[] bArr, int i) {
        if (i < 265) {
            return false;
        }
        if (Y20.C0465a.h("ustar\u0000", bArr, A20.i.p0, 6) && Y20.C0465a.h(A20.i.h1, bArr, A20.i.r0, 2)) {
            return true;
        }
        if (Y20.C0465a.h(A20.i.i1, bArr, A20.i.p0, 6) && (Y20.C0465a.h(A20.i.j1, bArr, A20.i.r0, 2) || Y20.C0465a.h(A20.i.l1, bArr, A20.i.r0, 2))) {
            return true;
        }
        return Y20.C0465a.h("ustar\u0000", bArr, A20.i.p0, 6) && Y20.C0465a.h(A20.i.n1, bArr, A20.i.r0, 2);
    }

    public A20.c B() throws java.io.IOException {
        if (R()) {
            return null;
        }
        if (this.n != null) {
            Y20.r.m(this, Long.MAX_VALUE);
            F0();
        }
        byte[] bArrP = P();
        if (bArrP == null) {
            this.n = null;
            return null;
        }
        try {
            A20.c cVar = new A20.c(bArrP, this.o, this.s);
            this.n = cVar;
            this.j = 0L;
            this.i = cVar.getSize();
            if (this.n.L()) {
                byte[] bArrZ = z();
                if (bArrZ == null) {
                    return null;
                }
                this.n.p0(this.o.decode(bArrZ));
            }
            if (this.n.M()) {
                byte[] bArrZ2 = z();
                if (bArrZ2 == null) {
                    return null;
                }
                java.lang.String strDecode = this.o.decode(bArrZ2);
                this.n.u0(strDecode);
                if (this.n.isDirectory() && !strDecode.endsWith(K50.c.r)) {
                    this.n.u0(strDecode + K50.c.r);
                }
            }
            if (this.n.O()) {
                l0();
            }
            try {
                if (this.n.T()) {
                    k0();
                } else if (!this.q.isEmpty()) {
                    o(this.q, this.r);
                }
                if (this.n.Q()) {
                    m0();
                }
                this.i = this.n.getSize();
                return this.n;
            } catch (java.lang.NumberFormatException e) {
                throw new java.io.IOException("Error detected parsing the pax header", e);
            }
        } catch (java.lang.IllegalArgumentException e2) {
            throw new java.io.IOException("Error detected parsing the header", e2);
        }
    }

    public final void F0() throws java.io.IOException {
        if (V()) {
            return;
        }
        long j = this.i;
        if (j <= 0 || j % this.e == 0) {
            return;
        }
        long jAvailable = this.k.available();
        long j2 = this.i;
        int i = this.e;
        long j3 = (((j2 / i) + 1) * i) - j2;
        e(w(jAvailable, Y20.r.m(this.k, j3), j3));
    }

    public final long I0(long j) throws java.io.IOException {
        java.util.List<java.io.InputStream> list = this.l;
        if (list == null || list.isEmpty()) {
            return this.k.skip(j);
        }
        long jSkip = 0;
        while (jSkip < j && this.m < this.l.size()) {
            jSkip += this.l.get(this.m).skip(j - jSkip);
            if (jSkip < j) {
                this.m++;
            }
        }
        return jSkip;
    }

    public final void M0() throws java.io.IOException {
        boolean zMarkSupported = this.k.markSupported();
        if (zMarkSupported) {
            this.k.mark(this.e);
        }
        try {
            if (X(o0()) || !zMarkSupported) {
            }
        } finally {
            if (zMarkSupported) {
                j(this.e);
                this.k.reset();
            }
        }
    }

    public final byte[] P() throws java.io.IOException {
        byte[] bArrO0 = o0();
        v0(X(bArrO0));
        if (!R() || bArrO0 == null) {
            return bArrO0;
        }
        M0();
        s();
        return null;
    }

    public int Q() {
        return this.e;
    }

    public final boolean R() {
        return this.h;
    }

    public boolean X(byte[] bArr) {
        return bArr == null || Y20.C0465a.a(bArr, this.e);
    }

    @Override // java.io.InputStream
    public int available() throws java.io.IOException {
        if (V()) {
            return 0;
        }
        if (this.n.A() - this.j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) (this.n.A() - this.j);
    }

    @Override // t20.AbstractC1578c
    public boolean c(t20.InterfaceC1576a interfaceC1576a) {
        return interfaceC1576a instanceof A20.c;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        java.util.List<java.io.InputStream> list = this.l;
        if (list != null) {
            java.util.Iterator<java.io.InputStream> it = list.iterator();
            while (it.hasNext()) {
                it.next().close();
            }
        }
        this.k.close();
    }

    @Override // t20.AbstractC1578c
    public t20.InterfaceC1576a g() throws java.io.IOException {
        return B();
    }

    public final void k0() throws java.io.IOException, java.lang.NumberFormatException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Map<java.lang.String, java.lang.String> mapW = A20.k.w(this, arrayList, this.q, this.i);
        if (mapW.containsKey("GNU.sparse.map")) {
            arrayList = new java.util.ArrayList(A20.k.o(mapW.get("GNU.sparse.map")));
        }
        g();
        if (this.n == null) {
            throw new java.io.IOException("premature end of tar archive. Didn't find any entry after PAX header.");
        }
        o(mapW, arrayList);
        if (this.n.R()) {
            this.n.x0(A20.k.u(this.k, this.e));
        }
        r();
    }

    public final void l0() throws java.io.IOException {
        this.q = A20.k.w(this, this.r, this.q, this.i);
        g();
        if (this.n == null) {
            throw new java.io.IOException("Error detected parsing the pax header");
        }
    }

    public final void m0() throws java.io.IOException {
        A20.f fVar;
        if (this.n.I()) {
            do {
                byte[] bArrP = P();
                if (bArrP == null) {
                    throw new java.io.IOException("premature end of tar archive. Didn't find extended_header after header with extended flag.");
                }
                fVar = new A20.f(bArrP);
                this.n.B().addAll(fVar.a());
            } while (fVar.b());
        }
        r();
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i) {
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    public final void o(java.util.Map<java.lang.String, java.lang.String> map, java.util.List<A20.h> list) throws java.io.IOException, java.lang.NumberFormatException {
        this.n.B0(map);
        this.n.x0(list);
    }

    public byte[] o0() throws java.io.IOException {
        int iH = Y20.r.h(this.k, this.f);
        d(iH);
        if (iH != this.e) {
            return null;
        }
        return this.f;
    }

    public final int p0(byte[] bArr, int i, int i2) throws java.io.IOException {
        java.util.List<java.io.InputStream> list = this.l;
        if (list == null || list.isEmpty()) {
            return this.k.read(bArr, i, i2);
        }
        if (this.m >= this.l.size()) {
            return -1;
        }
        int i3 = this.l.get(this.m).read(bArr, i, i2);
        if (this.m == this.l.size() - 1) {
            return i3;
        }
        if (i3 == -1) {
            this.m++;
            return p0(bArr, i, i2);
        }
        if (i3 >= i2) {
            return i3;
        }
        this.m++;
        int iP0 = p0(bArr, i + i3, i2 - i3);
        return iP0 == -1 ? i3 : i3 + iP0;
    }

    public final void r() throws java.io.IOException {
        this.m = -1;
        this.l = new java.util.ArrayList();
        java.util.List<A20.h> listY = this.n.y();
        A20.g gVar = new A20.g();
        long jB = 0;
        for (A20.h hVar : listY) {
            long jB2 = hVar.b() - jB;
            if (jB2 < 0) {
                throw new java.io.IOException("Corrupted struct sparse detected");
            }
            if (jB2 > 0) {
                this.l.add(new Y20.d(gVar, hVar.b() - jB));
            }
            if (hVar.a() > 0) {
                this.l.add(new Y20.d(this.k, hVar.a()));
            }
            jB = hVar.b() + hVar.a();
        }
        if (this.l.isEmpty()) {
            return;
        }
        this.m = 0;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 == 0) {
            return 0;
        }
        if (R() || V()) {
            return -1;
        }
        A20.c cVar = this.n;
        if (cVar == null) {
            throw new java.lang.IllegalStateException("No current tar entry");
        }
        if (this.j >= cVar.A()) {
            return -1;
        }
        int iMin = java.lang.Math.min(i2, available());
        int iP0 = this.n.U() ? p0(bArr, i, iMin) : this.k.read(bArr, i, iMin);
        if (iP0 != -1) {
            d(iP0);
            this.j += iP0;
        } else {
            if (iMin > 0) {
                throw new java.io.IOException("Truncated TAR archive");
            }
            v0(true);
        }
        return iP0;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
    }

    public final void s() throws java.io.IOException {
        long jF = f();
        int i = this.g;
        long j = jF % i;
        if (j > 0) {
            e(Y20.r.m(this.k, i - j));
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) throws java.io.IOException {
        if (j <= 0 || V()) {
            return 0L;
        }
        long jAvailable = this.k.available();
        long jMin = java.lang.Math.min(j, this.n.A() - this.j);
        long jW = !this.n.U() ? w(jAvailable, Y20.r.m(this.k, jMin), jMin) : I0(jMin);
        e(jW);
        this.j += jW;
        return jW;
    }

    public final void v0(boolean z) {
        this.h = z;
    }

    public final long w(long j, long j2, long j3) throws java.io.IOException {
        if (this.k instanceof java.io.FileInputStream) {
            j2 = java.lang.Math.min(j2, j);
        }
        if (j2 == j3) {
            return j2;
        }
        throw new java.io.IOException("Truncated TAR archive");
    }

    public final void w0(A20.c cVar) {
        this.n = cVar;
    }

    public A20.c x() {
        return this.n;
    }

    public byte[] z() throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        while (true) {
            int i = read(this.d);
            if (i < 0) {
                break;
            }
            byteArrayOutputStream.write(this.d, 0, i);
        }
        g();
        if (this.n == null) {
            return null;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int length = byteArray.length;
        while (length > 0 && byteArray[length - 1] == 0) {
            length--;
        }
        if (length == byteArray.length) {
            return byteArray;
        }
        byte[] bArr = new byte[length];
        java.lang.System.arraycopy(byteArray, 0, bArr, 0, length);
        return bArr;
    }

    public d(java.io.InputStream inputStream, boolean z) {
        this(inputStream, 10240, 512, null, z);
    }

    public d(java.io.InputStream inputStream, java.lang.String str) {
        this(inputStream, 10240, 512, str);
    }

    public d(java.io.InputStream inputStream, int i) {
        this(inputStream, i, 512);
    }

    public d(java.io.InputStream inputStream, int i, java.lang.String str) {
        this(inputStream, i, 512, str);
    }

    public d(java.io.InputStream inputStream, int i, int i2) {
        this(inputStream, i, i2, null);
    }

    public d(java.io.InputStream inputStream, int i, int i2, java.lang.String str) {
        this(inputStream, i, i2, str, false);
    }

    public d(java.io.InputStream inputStream, int i, int i2, java.lang.String str, boolean z) {
        this.d = new byte[256];
        this.q = new java.util.HashMap();
        this.r = new java.util.ArrayList();
        this.k = inputStream;
        this.h = false;
        this.p = str;
        this.o = org.apache.commons.compress.archivers.zip.Z.a(str);
        this.e = i2;
        this.f = new byte[i2];
        this.g = i;
        this.s = z;
    }
}
