package m40;

/* renamed from: m40.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1130f extends m40.AbstractC1125a {
    public final N30.a b;
    public final n20.C1169d c;
    public final boolean d;
    public m40.AbstractC1130f.b e;
    public byte[] f;

    /* renamed from: m40.f$a */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[m40.AbstractC1130f.b.values().length];
            a = iArr;
            try {
                iArr[m40.AbstractC1130f.b.UNINITIATED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[m40.AbstractC1130f.b.FAILED.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[m40.AbstractC1130f.b.CHALLENGE_RECEIVED.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                a[m40.AbstractC1130f.b.TOKEN_GENERATED.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: m40.f$b */
    public enum b {
        UNINITIATED,
        CHALLENGE_RECEIVED,
        TOKEN_GENERATED,
        FAILED
    }

    public AbstractC1130f(boolean z) {
        this.b = N30.i.q(getClass());
        this.c = new n20.C1169d(0);
        this.d = z;
        this.e = m40.AbstractC1130f.b.UNINITIATED;
    }

    @Override // R30.d
    public boolean b() {
        m40.AbstractC1130f.b bVar = this.e;
        return bVar == m40.AbstractC1130f.b.TOKEN_GENERATED || bVar == m40.AbstractC1130f.b.FAILED;
    }

    @Override // R30.d
    @java.lang.Deprecated
    public P30.InterfaceC0306f e(R30.m mVar, P30.t tVar) throws R30.i {
        return f(mVar, tVar, null);
    }

    @Override // m40.AbstractC1125a, R30.l
    public P30.InterfaceC0306f f(R30.m mVar, P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws R30.i {
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        int i = m40.AbstractC1130f.a.a[this.e.ordinal()];
        if (i == 1) {
            throw new R30.i(d() + " authentication has not been initiated");
        }
        if (i == 2) {
            throw new R30.i(d() + " authentication has failed");
        }
        if (i == 3) {
            try {
                P30.q qVar = (P30.q) interfaceC1890f.b(j() ? y40.InterfaceC1888d.e : y40.InterfaceC1888d.d);
                if (qVar == null) {
                    throw new R30.i("Authentication host is not set in the execution context");
                }
                java.lang.String strA = (this.d || qVar.b() <= 0) ? qVar.a() : qVar.d();
                if (this.b.f()) {
                    this.b.o("init " + strA);
                }
                this.f = m(this.f, strA);
                this.e = m40.AbstractC1130f.b.TOKEN_GENERATED;
            } catch (org.ietf.jgss.GSSException e) {
                this.e = m40.AbstractC1130f.b.FAILED;
                if (e.getMajor() == 9 || e.getMajor() == 8) {
                    throw new R30.n(e.getMessage(), e);
                }
                if (e.getMajor() == 13) {
                    throw new R30.n(e.getMessage(), e);
                }
                if (e.getMajor() == 10 || e.getMajor() == 19 || e.getMajor() == 20) {
                    throw new R30.i(e.getMessage(), e);
                }
                throw new R30.i(e.getMessage());
            }
        } else if (i != 4) {
            throw new java.lang.IllegalStateException("Illegal state: " + this.e);
        }
        java.lang.String str = new java.lang.String(this.c.encode(this.f));
        if (this.b.f()) {
            this.b.o("Sending response '" + str + "' back to the auth server");
        }
        z40.C1928b c1928b = new z40.C1928b(32);
        if (j()) {
            c1928b.c("Proxy-Authorization");
        } else {
            c1928b.c("Authorization");
        }
        c1928b.c(": Negotiate ");
        c1928b.c(str);
        return new v40.C1669r(c1928b);
    }

    @Override // m40.AbstractC1125a
    public void k(z40.C1928b c1928b, int i, int i2) throws R30.o {
        java.lang.String strV = c1928b.v(i, i2);
        if (this.b.f()) {
            this.b.o("Received challenge '" + strV + "' from the auth server");
        }
        if (this.e == m40.AbstractC1130f.b.UNINITIATED) {
            this.f = n20.C1169d.u(strV.getBytes());
            this.e = m40.AbstractC1130f.b.CHALLENGE_RECEIVED;
        } else {
            this.b.o("Authentication already attempted");
            this.e = m40.AbstractC1130f.b.FAILED;
        }
    }

    public byte[] l(byte[] bArr, org.ietf.jgss.Oid oid, java.lang.String str) throws org.ietf.jgss.GSSException {
        if (bArr == null) {
            bArr = new byte[0];
        }
        org.ietf.jgss.GSSManager gSSManagerN = n();
        org.ietf.jgss.GSSContext gSSContextCreateContext = gSSManagerN.createContext(gSSManagerN.createName("HTTP@" + str, org.ietf.jgss.GSSName.NT_HOSTBASED_SERVICE).canonicalize(oid), oid, (org.ietf.jgss.GSSCredential) null, 0);
        gSSContextCreateContext.requestMutualAuth(true);
        gSSContextCreateContext.requestCredDeleg(true);
        return gSSContextCreateContext.initSecContext(bArr, 0, bArr.length);
    }

    public abstract byte[] m(byte[] bArr, java.lang.String str) throws org.ietf.jgss.GSSException;

    public org.ietf.jgss.GSSManager n() {
        return org.ietf.jgss.GSSManager.getInstance();
    }

    public AbstractC1130f() {
        this(false);
    }
}
