package o60;

/* renamed from: o60.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1253a extends e60.u0 {
    public static final R60.c q = R60.e.l(o60.C1253a.class);
    public final java.io.File l;
    public final v60.AbstractC1745f m;
    public boolean n;
    public volatile U50.G o;
    public volatile e60.M p;

    public C1253a(java.io.File file, v60.AbstractC1745f abstractC1745f) {
        this(null, file, abstractC1745f);
    }

    public static e60.M l0(byte[] bArr) {
        return e60.M.v0(e60.C0805v.f().digest(bArr));
    }

    @Override // e60.r
    public boolean O() {
        return false;
    }

    @Override // e60.r
    public byte[] P(java.lang.String str) throws H50.C0246g {
        java.io.File fileP;
        if (str.startsWith("~/")) {
            v60.AbstractC1745f abstractC1745f = this.m;
            fileP = abstractC1745f.P(abstractC1745f.l0(), str.substring(2));
        } else {
            fileP = this.m.P(this.l.getParentFile(), str);
        }
        if (!fileP.exists()) {
            return null;
        }
        try {
            return v60.A.d(fileP);
        } catch (java.io.IOException e) {
            throw new H50.C0246g(java.text.MessageFormat.format(P50.a.d().Q0, str), e);
        }
    }

    @Override // e60.u0, e60.r
    public void d() {
        this.p = l0(new byte[0]);
        super.d();
    }

    @Override // e60.u0
    public void i0() throws H50.C0246g, java.io.IOException {
        java.lang.String strH;
        int i = 20;
        int i2 = 0;
        while (true) {
            U50.G g = this.o;
            U50.G gP = U50.G.p(k0());
            try {
                byte[] bArrD = v60.A.d(k0());
                e60.M mL0 = l0(bArrD);
                if (this.p.w(mL0)) {
                    if (g.a(gP)) {
                        g.q(gP);
                        return;
                    } else {
                        this.o = gP;
                        return;
                    }
                }
                if (L(bArrD)) {
                    strH = v60.O.g(java.nio.charset.StandardCharsets.UTF_8, bArrD, 3, bArrD.length);
                    this.n = true;
                } else {
                    strH = v60.O.h(bArrD);
                }
                j(strH);
                this.o = gP;
                this.p = mL0;
                return;
            } catch (H50.C0246g e) {
                throw new H50.C0246g(java.text.MessageFormat.format(P50.a.d().Q0, k0()), e);
            } catch (java.io.FileNotFoundException e2) {
                if (i2 >= 5 || !this.l.exists()) {
                    if (this.l.exists()) {
                        throw e2;
                    }
                    d();
                    this.o = gP;
                    return;
                }
                R60.c cVar = q;
                if (cVar.f()) {
                    cVar.d(java.text.MessageFormat.format(P50.a.d().E1, java.lang.Integer.valueOf(i2)), e2);
                }
                try {
                    java.lang.Thread.sleep(i);
                } catch (java.lang.InterruptedException unused) {
                    java.lang.Thread.currentThread().interrupt();
                }
                i2++;
                i *= 2;
            } catch (java.io.IOException e3) {
                if (!v60.C1758t.r(e3) || i2 >= 5) {
                    throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().Q0, k0()), e3);
                }
                R60.c cVar2 = q;
                if (cVar2.f()) {
                    cVar2.d(java.text.MessageFormat.format(P50.a.d().D1, java.lang.Integer.valueOf(i2)), e3);
                }
                i2++;
            }
        }
    }

    @Override // e60.u0
    public void j0() throws java.io.IOException {
        byte[] bArrB;
        java.lang.String strC0 = c0();
        if (this.n) {
            java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
            byteArrayOutputStream.write(239);
            byteArrayOutputStream.write(187);
            byteArrayOutputStream.write(191);
            byteArrayOutputStream.write(strC0.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            bArrB = byteArrayOutputStream.toByteArray();
        } else {
            bArrB = e60.C0805v.b(strC0);
        }
        U50.C0386e0 c0386e0 = new U50.C0386e0(k0());
        if (!c0386e0.l()) {
            throw new H50.C0258t(k0());
        }
        try {
            c0386e0.q(true);
            c0386e0.w(bArrB);
            if (!c0386e0.c()) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().g0, k0()));
            }
            c0386e0.s();
            this.o = c0386e0.h();
            this.p = l0(bArrB);
            i();
        } catch (java.lang.Throwable th) {
            c0386e0.s();
            throw th;
        }
    }

    public final java.io.File k0() {
        return this.l;
    }

    public boolean m0() {
        return this.o.e(k0());
    }

    public java.lang.String toString() {
        return getClass().getSimpleName() + "[" + k0().getPath() + "]";
    }

    public C1253a(e60.r rVar, java.io.File file, v60.AbstractC1745f abstractC1745f) {
        super(rVar);
        this.l = file;
        this.m = abstractC1745f;
        this.o = U50.G.s;
        this.p = e60.M.P0();
    }
}
