package G50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d {
    public static final int m = 1414677829;
    public static volatile /* synthetic */ int[] q;
    public final java.io.File a;
    public G50.j[] b;
    public int c;
    public G50.m d;
    public U50.C0386e0 e;
    public U50.G f;
    public byte[] g;
    public byte[] h;
    public I50.d i;
    public e60.n0 j;
    public G50.d.b k;
    public static final byte[] l = {68, 73, X50.r.e, 67};
    public static final G50.j[] n = new G50.j[0];
    public static final byte[] o = new byte[0];
    public static final java.util.Comparator<G50.j> p = new java.util.Comparator() { // from class: G50.b
        @Override // java.util.Comparator
        public final int compare(java.lang.Object obj, java.lang.Object obj2) {
            return G50.d.w((G50.j) obj, (G50.j) obj2);
        }
    };

    public static class a {
        public final G50.d.b a;

        public a(e60.r rVar) {
            this.a = (G50.d.b) rVar.r(G50.d.b.valuesCustom(), e60.C0802s.B1, null, "version", rVar.p(e60.C0802s.z1, e60.C0802s.A1, false) ? G50.d.b.DIRC_VERSION_PATHCOMPRESS : G50.d.b.DIRC_VERSION_EXTENDED);
        }

        public G50.d.b a() {
            return this.a;
        }
    }

    public enum b implements e60.r.a {
        DIRC_VERSION_MINIMUM(2),
        DIRC_VERSION_EXTENDED(3),
        DIRC_VERSION_PATHCOMPRESS(4);

        private final int version;

        b(int i) {
            this.version = i;
        }

        public static G50.d.b fromInt(int i) {
            for (G50.d.b bVar : valuesCustom()) {
                if (i == bVar.getVersionCode()) {
                    return bVar;
                }
            }
            return null;
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static G50.d.b[] valuesCustom() {
            G50.d.b[] bVarArrValuesCustom = values();
            int length = bVarArrValuesCustom.length;
            G50.d.b[] bVarArr = new G50.d.b[length];
            java.lang.System.arraycopy(bVarArrValuesCustom, 0, bVarArr, 0, length);
            return bVarArr;
        }

        public int getVersionCode() {
            return this.version;
        }

        @Override // e60.r.a
        public boolean matchConfigValue(java.lang.String str) {
            return this.version == java.lang.Integer.parseInt(str);
        }

        @Override // e60.r.a
        public java.lang.String toConfigValue() {
            return java.lang.Integer.toString(this.version);
        }
    }

    public d(java.io.File file, v60.AbstractC1745f abstractC1745f) {
        this.a = file;
        d();
    }

    public static G50.d B() {
        return new G50.d(null, null);
    }

    public static G50.d E(e60.V v, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        G50.d dVarB = B();
        G50.f fVarC = dVarB.c();
        fVarC.l(null, 0, v, abstractC0782b);
        fVarC.e();
        return dVarB;
    }

    public static G50.d F(e60.n0 n0Var) throws java.io.IOException {
        G50.d dVarG = G(n0Var.a0(), n0Var.P());
        dVarG.j = n0Var;
        return dVarG;
    }

    public static G50.d G(java.io.File file, v60.AbstractC1745f abstractC1745f) throws java.io.IOException {
        G50.d dVar = new G50.d(file, abstractC1745f);
        dVar.H();
        return dVar;
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = q;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[G50.d.b.valuesCustom().length];
        try {
            iArr2[G50.d.b.DIRC_VERSION_EXTENDED.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[G50.d.b.DIRC_VERSION_MINIMUM.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[G50.d.b.DIRC_VERSION_PATHCOMPRESS.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        q = iArr2;
        return iArr2;
    }

    public static int e(G50.j jVar, G50.j jVar2) {
        byte[] bArr = jVar.c;
        return f(bArr, bArr.length, jVar2);
    }

    public static int f(byte[] bArr, int i, G50.j jVar) {
        byte[] bArr2 = jVar.c;
        return g(bArr, i, bArr2, bArr2.length);
    }

    public static int g(byte[] bArr, int i, byte[] bArr2, int i2) {
        for (int i3 = 0; i3 < i && i3 < i2; i3++) {
            int i4 = (bArr[i3] & v60.C1740a.b) - (bArr2[i3] & v60.C1740a.b);
            if (i4 != 0) {
                return i4;
            }
        }
        return i - i2;
    }

    public static java.lang.String m(byte[] bArr) {
        return "'" + new java.lang.String(bArr, 0, 4, java.nio.charset.StandardCharsets.ISO_8859_1) + "'";
    }

    public static boolean v(byte[] bArr) {
        if (bArr.length < l.length) {
            return false;
        }
        int i = 0;
        while (true) {
            byte[] bArr2 = l;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    public static /* synthetic */ int w(G50.j jVar, G50.j jVar2) {
        int iE = e(jVar, jVar2);
        return iE != 0 ? iE : jVar.s() - jVar2.s();
    }

    public static G50.d x(e60.n0 n0Var, I50.d dVar) throws java.io.IOException {
        G50.d dVarZ = z(n0Var.a0(), n0Var.P(), dVar);
        dVarZ.j = n0Var;
        return dVarZ;
    }

    public static G50.d y(java.io.File file, v60.AbstractC1745f abstractC1745f) throws java.io.IOException {
        G50.d dVar = new G50.d(file, abstractC1745f);
        if (!dVar.A()) {
            throw new H50.C0258t(file);
        }
        try {
            dVar.H();
            return dVar;
        } catch (java.io.IOException | java.lang.Error | java.lang.RuntimeException e) {
            dVar.O();
            throw e;
        }
    }

    public static G50.d z(java.io.File file, v60.AbstractC1745f abstractC1745f, I50.d dVar) throws java.io.IOException {
        G50.d dVarY = y(file, abstractC1745f);
        dVarY.J(dVar);
        return dVarY;
    }

    public boolean A() throws java.io.IOException {
        if (this.a == null) {
            throw new java.io.IOException(P50.a.d().m3);
        }
        U50.C0386e0 c0386e0 = new U50.C0386e0(this.a);
        if (!c0386e0.l()) {
            return false;
        }
        c0386e0.r(true);
        this.e = c0386e0;
        return true;
    }

    public int C(int i) {
        G50.j jVar = this.b[i];
        int i2 = i + 1;
        while (i2 < this.c) {
            G50.j jVar2 = this.b[i2];
            if (e(jVar, jVar2) != 0) {
                break;
            }
            i2++;
            jVar = jVar2;
        }
        return i2;
    }

    public int D(byte[] bArr, int i, int i2) {
        while (i2 < this.c && G50.m.p(bArr, this.b[i2].c, i)) {
            i2++;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void H() throws java.io.IOException {
        java.io.File file = this.a;
        if (file == null) {
            throw new java.io.IOException(P50.a.d().m3);
        }
        if (!file.exists()) {
            d();
            return;
        }
        U50.G g = this.f;
        if (g != null && !g.e(this.a)) {
            return;
        }
        java.lang.Throwable th = null;
        try {
            w60.q qVar = new w60.q(this.a);
            try {
                d();
                I(qVar);
                qVar.close();
                this.f = U50.G.n(this.a);
            } catch (java.lang.Throwable th2) {
                qVar.close();
                throw th2;
            }
        } catch (java.lang.Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null == th3) {
                throw null;
            }
            try {
                th.addSuppressed(th3);
                throw null;
            } catch (java.io.FileNotFoundException e) {
                if (!this.a.exists()) {
                }
            }
            if (!this.a.exists()) {
                throw new H50.C0254o(java.text.MessageFormat.format(P50.a.d().S0, this.a.getAbsolutePath(), e));
            }
            d();
        }
    }

    public final void I(java.io.InputStream inputStream) throws java.io.IOException {
        java.io.BufferedInputStream bufferedInputStream = new java.io.BufferedInputStream(inputStream);
        java.security.MessageDigest messageDigestF = e60.C0805v.f();
        int i = 20;
        byte[] bArr = new byte[20];
        int i2 = 0;
        v60.A.c(bufferedInputStream, bArr, 0, 12);
        messageDigestF.update(bArr, 0, 12);
        if (!v(bArr)) {
            throw new H50.C0247h(P50.a.d().Y7);
        }
        int i3 = 4;
        int iC = v60.I.c(bArr, 4);
        G50.d.b bVarFromInt = G50.d.b.fromInt(iC);
        if (bVarFromInt == null) {
            throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().Qc, java.lang.Integer.valueOf(iC)));
        }
        int i4 = a()[bVarFromInt.ordinal()];
        boolean z = true;
        if (i4 == 1) {
            z = false;
        } else if (i4 != 2 && i4 != 3) {
            throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().Qc, bVarFromInt));
        }
        this.k = bVarFromInt;
        int i5 = 8;
        int iC2 = v60.I.c(bArr, 8);
        this.c = iC2;
        if (iC2 < 0) {
            throw new H50.C0247h(P50.a.d().u3);
        }
        U50.G gN = U50.G.n(this.a);
        this.f = gN;
        java.time.Instant instantK = gN.k();
        int iN = G50.j.n(z);
        int i6 = this.c;
        byte[] bArr2 = new byte[iN * i6];
        this.b = new G50.j[i6];
        v60.H h = new v60.H();
        int i7 = 0;
        while (true) {
            if (i7 >= this.c) {
                break;
            }
            this.b[i7] = new G50.j(bArr2, h, bufferedInputStream, messageDigestF, instantK, this.k, i7 != 0 ? this.b[i7 - 1] : null);
            i7++;
            messageDigestF = messageDigestF;
            i5 = i5;
            i3 = i3;
            i2 = i2;
            bArr = bArr;
            i = i;
        }
        while (true) {
            bufferedInputStream.mark(21);
            v60.A.c(bufferedInputStream, bArr, i2, i);
            if (bufferedInputStream.read() < 0) {
                byte[] bArrDigest = messageDigestF.digest();
                this.g = bArrDigest;
                if (!java.util.Arrays.equals(bArrDigest, bArr)) {
                    throw new H50.C0247h(P50.a.d().p3);
                }
                return;
            }
            bufferedInputStream.reset();
            messageDigestF.update(bArr, i2, i5);
            v60.A.k(bufferedInputStream, 8L);
            long jG = v60.I.g(bArr, i3);
            if (v60.I.c(bArr, i2) != 1414677829) {
                byte b2 = bArr[i2];
                if (b2 < 65 || b2 > 90) {
                    break;
                } else {
                    M(bufferedInputStream, messageDigestF, bArr, jG);
                }
            } else {
                if (2147483647L < jG) {
                    throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().s3, m(bArr), java.lang.Long.valueOf(jG)));
                }
                int i8 = (int) jG;
                byte[] bArr3 = new byte[i8];
                v60.A.c(bufferedInputStream, bArr3, i2, i8);
                messageDigestF.update(bArr3, i2, i8);
                this.d = new G50.m(bArr3, new v60.H(), null);
            }
        }
        throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().t3, m(bArr)));
    }

    public final void J(I50.d dVar) {
        this.i = dVar;
    }

    public void K(G50.j[] jVarArr, int i) {
        this.b = jVarArr;
        this.c = i;
        this.d = null;
    }

    public final void L(U50.C0386e0 c0386e0) {
        if (this.a == null) {
            throw new java.lang.IllegalStateException(P50.a.d().o3);
        }
        if (c0386e0 == null) {
            throw new java.lang.IllegalStateException(java.text.MessageFormat.format(P50.a.d().n3, this.a.getAbsolutePath()));
        }
    }

    public final void M(java.io.InputStream inputStream, java.security.MessageDigest messageDigest, byte[] bArr, long j) throws java.io.IOException {
        byte[] bArr2 = new byte[4096];
        while (0 < j) {
            int i = inputStream.read(bArr2, 0, (int) java.lang.Math.min(4096, j));
            if (i < 0) {
                throw new java.io.EOFException(java.text.MessageFormat.format(P50.a.d().Sa, m(bArr), java.lang.Long.valueOf(j)));
            }
            messageDigest.update(bArr2, 0, i);
            j -= i;
        }
    }

    public void N(int i, G50.j[] jVarArr, int i2, int i3) {
        java.lang.System.arraycopy(this.b, i, jVarArr, i2, i3);
    }

    public void O() {
        U50.C0386e0 c0386e0 = this.e;
        if (c0386e0 != null) {
            this.e = null;
            c0386e0.s();
        }
    }

    public final void P() throws java.io.IOException {
        t60.C1598d c1598d;
        java.util.ArrayList arrayList = new java.util.ArrayList(128);
        try {
            t60.C1601g c1601g = new t60.C1601g(this.j);
            try {
                c1601g.Y1(t60.C1601g.a.CHECKIN_OP);
                for (int i = 0; i < this.c; i++) {
                    if (this.b[i].A()) {
                        arrayList.add(this.b[i].p());
                    }
                }
                if (arrayList.isEmpty()) {
                    c1601g.close();
                    return;
                }
                c1601g.Q1(u60.i.c(arrayList));
                G50.k kVar = new G50.k(this);
                t60.C1598d c1598d2 = new t60.C1598d(this.j);
                c1601g.b(kVar);
                c1601g.b(c1598d2);
                c1598d2.I0(c1601g, 0);
                c1601g.f2(true);
                while (c1601g.k1()) {
                    G50.k kVar2 = (G50.k) c1601g.v0(0, G50.k.class);
                    if (kVar2 != null && (c1598d = (t60.C1598d) c1601g.v0(1, t60.C1598d.class)) != null) {
                        G50.j jVarL = kVar2.L();
                        if (jVarL.A() && kVar2.y(c1598d)) {
                            jVarL.M(c1598d.d0());
                            jVarL.K(c1598d.c0());
                        }
                    }
                }
                c1601g.close();
            } catch (java.lang.Throwable th) {
                c1601g.close();
                throw th;
            }
        } finally {
        }
    }

    public void Q() throws java.lang.Throwable {
        U50.C0386e0 c0386e0 = this.e;
        L(c0386e0);
        java.lang.Throwable th = null;
        try {
            java.io.OutputStream outputStreamJ = c0386e0.j();
            try {
                java.io.BufferedOutputStream bufferedOutputStream = new java.io.BufferedOutputStream(outputStreamJ);
                try {
                    R(this.a.getParentFile(), bufferedOutputStream);
                    if (outputStreamJ != null) {
                        outputStreamJ.close();
                    }
                } finally {
                    bufferedOutputStream.close();
                }
            } finally {
            }
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null == th2) {
                throw null;
            }
            try {
                th.addSuppressed(th2);
            } catch (java.io.IOException e) {
                e = e;
                c0386e0.s();
                throw e;
            } catch (java.lang.Error e2) {
                e = e2;
                c0386e0.s();
                throw e;
            } catch (java.lang.RuntimeException e3) {
                e = e3;
                c0386e0.s();
                throw e;
            }
        }
    }

    public void R(java.io.File file, java.io.OutputStream outputStream) throws java.io.IOException {
        java.time.Instant instantK;
        e60.n0 n0Var;
        java.security.MessageDigest messageDigestF = e60.C0805v.f();
        java.security.DigestOutputStream digestOutputStream = new java.security.DigestOutputStream(outputStream, messageDigestF);
        if (this.k == null && (n0Var = this.j) != null) {
            this.k = ((G50.d.a) n0Var.z().l(new e60.r.b() { // from class: G50.c
                @Override // e60.r.b
                public final java.lang.Object a(e60.r rVar) {
                    return new G50.d.a(rVar);
                }
            })).a();
        }
        G50.d.b bVar = this.k;
        if (bVar == null || bVar == G50.d.b.DIRC_VERSION_MINIMUM) {
            this.k = G50.d.b.DIRC_VERSION_MINIMUM;
            int i = 0;
            while (true) {
                if (i >= this.c) {
                    break;
                }
                if (this.b[i].w()) {
                    this.k = G50.d.b.DIRC_VERSION_EXTENDED;
                    break;
                }
                i++;
            }
        }
        byte[] bArr = new byte[128];
        byte[] bArr2 = l;
        java.lang.System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        v60.I.k(bArr, 4, this.k.getVersionCode());
        v60.I.k(bArr, 8, this.c);
        digestOutputStream.write(bArr, 0, 12);
        U50.C0386e0 c0386e0 = this.e;
        if (c0386e0 != null) {
            c0386e0.e();
            U50.G gH = this.e.h();
            this.f = gH;
            instantK = gH.k();
        } else {
            instantK = java.time.Instant.EPOCH;
        }
        java.time.Instant instant = instantK;
        boolean z = this.d != null;
        if (this.j != null && this.c > 0) {
            P();
        }
        int i2 = 0;
        while (true) {
            G50.j jVar = null;
            if (i2 >= this.c) {
                break;
            }
            G50.j jVar2 = this.b[i2];
            if (jVar2.D(instant)) {
                jVar2.R();
            }
            G50.d.b bVar2 = this.k;
            if (i2 != 0) {
                jVar = this.b[i2 - 1];
            }
            jVar2.T(digestOutputStream, bVar2, jVar);
            i2++;
        }
        if (z) {
            v60.h0.e eVar = new v60.h0.e(file, 5242880);
            try {
                this.d.t(bArr, eVar);
                eVar.close();
                v60.I.k(bArr, 0, m);
                v60.I.k(bArr, 4, (int) eVar.f());
                digestOutputStream.write(bArr, 0, 8);
                eVar.B(digestOutputStream, null);
            } finally {
                eVar.b();
            }
        }
        byte[] bArrDigest = messageDigestF.digest();
        this.h = bArrDigest;
        outputStream.write(bArrDigest);
        outputStream.close();
    }

    public e60.M S(e60.T t) throws java.io.IOException {
        return n(true).u(this.b, 0, 0, t);
    }

    public G50.f c() {
        return new G50.f(this, this.c + 16);
    }

    public void d() {
        this.f = null;
        this.b = n;
        this.c = 0;
        this.d = null;
        this.g = o;
    }

    public boolean h() {
        U50.C0386e0 c0386e0 = this.e;
        L(c0386e0);
        this.e = null;
        if (!c0386e0.c()) {
            return false;
        }
        this.f = c0386e0.h();
        if (this.i != null && !java.util.Arrays.equals(this.g, this.h)) {
            this.i.a(new I50.c(true));
        }
        return true;
    }

    public G50.i i() {
        return new G50.i(this, this.c + 16);
    }

    public int j(int i, byte[] bArr, int i2) {
        int i3 = this.c;
        while (i < i3) {
            int i4 = (i + i3) >>> 1;
            int iF = f(bArr, i2, this.b[i4]);
            if (iF < 0) {
                i3 = i4;
            } else {
                if (iF == 0) {
                    while (i4 > 0 && f(bArr, i2, this.b[i4 - 1]) == 0) {
                        i4--;
                    }
                    return i4;
                }
                i = i4 + 1;
            }
        }
        return -(i + 1);
    }

    public int k(java.lang.String str) {
        byte[] bArrB = e60.C0805v.b(str);
        return l(bArrB, bArrB.length);
    }

    public int l(byte[] bArr, int i) {
        return j(0, bArr, i);
    }

    public G50.m n(boolean z) {
        if (z) {
            if (this.d == null) {
                this.d = new G50.m();
            }
            this.d.s(this.b, this.c, 0, 0);
        }
        return this.d;
    }

    public G50.j[] o(java.lang.String str) {
        if (str.length() == 0) {
            int i = this.c;
            G50.j[] jVarArr = new G50.j[i];
            java.lang.System.arraycopy(this.b, 0, jVarArr, 0, i);
            return jVarArr;
        }
        if (!str.endsWith(K50.c.r)) {
            str = str + K50.c.r;
        }
        byte[] bArrB = e60.C0805v.b(str);
        int length = bArrB.length;
        int iL = l(bArrB, length);
        if (iL < 0) {
            iL = -(iL + 1);
        }
        int iD = D(bArrB, length, iL) - iL;
        G50.j[] jVarArr2 = new G50.j[iD];
        java.lang.System.arraycopy(this.b, iL, jVarArr2, 0, iD);
        return jVarArr2;
    }

    public G50.j p(int i) {
        return this.b[i];
    }

    public G50.j q(java.lang.String str) {
        int iK = k(str);
        if (iK < 0) {
            return null;
        }
        return this.b[iK];
    }

    public int r() {
        return this.c;
    }

    public G50.d.b s() {
        return this.k;
    }

    public boolean t() {
        for (int i = 0; i < this.c; i++) {
            if (this.b[i].s() > 0) {
                return true;
            }
        }
        return false;
    }

    public boolean u() throws java.io.IOException {
        java.io.File file = this.a;
        if (file == null || !file.exists()) {
            return false;
        }
        U50.G g = this.f;
        return g == null || g.e(this.a);
    }
}
