package n40;

@Q30.c
/* renamed from: n40.H, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1191H extends v40.AbstractC1652a implements V30.l {
    public final P30.t c;
    public java.net.URI d;
    public java.lang.String e;
    public P30.I f;
    public int g;

    public C1191H(P30.t tVar) throws P30.H {
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        this.c = tVar;
        u(tVar.getParams());
        f(tVar.C());
        if (tVar instanceof V30.l) {
            V30.l lVar = (V30.l) tVar;
            this.d = lVar.k();
            this.e = lVar.getMethod();
            this.f = null;
        } else {
            P30.K kZ = tVar.z();
            try {
                this.d = new java.net.URI(kZ.getUri());
                this.e = kZ.getMethod();
                this.f = tVar.a();
            } catch (java.net.URISyntaxException e) {
                throw new P30.H("Invalid request URI: " + kZ.getUri(), e);
            }
        }
        this.g = 0;
    }

    public int D() {
        return this.g;
    }

    public P30.t E() {
        return this.c;
    }

    public void F() {
        this.g++;
    }

    public boolean G() {
        return true;
    }

    public void H() {
        this.a.b();
        f(this.c.C());
    }

    public void I(java.lang.String str) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Method name may not be null");
        }
        this.e = str;
    }

    public void J(P30.I i) {
        this.f = i;
    }

    public void K(java.net.URI uri) {
        this.d = uri;
    }

    @Override // P30.s
    public P30.I a() {
        if (this.f == null) {
            this.f = w40.l.f(getParams());
        }
        return this.f;
    }

    @Override // V30.l, V30.a
    public void abort() throws java.lang.UnsupportedOperationException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // V30.l
    public boolean g() {
        return false;
    }

    @Override // V30.l
    public java.lang.String getMethod() {
        return this.e;
    }

    @Override // V30.l
    public java.net.URI k() {
        return this.d;
    }

    @Override // P30.t
    public P30.K z() {
        java.lang.String method = getMethod();
        P30.I iA = a();
        java.net.URI uri = this.d;
        java.lang.String aSCIIString = uri != null ? uri.toASCIIString() : null;
        if (aSCIIString == null || aSCIIString.length() == 0) {
            aSCIIString = K50.c.r;
        }
        return new v40.C1666o(method, aSCIIString, iA);
    }
}
