package o40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class o implements u40.f, u40.InterfaceC1617b {
    public final u40.f a;
    public final u40.InterfaceC1617b b;
    public final o40.w c;
    public final java.lang.String d;

    public o(u40.f fVar, o40.w wVar, java.lang.String str) {
        this.a = fVar;
        this.b = fVar instanceof u40.InterfaceC1617b ? (u40.InterfaceC1617b) fVar : null;
        this.c = wVar;
        this.d = str == null ? P30.C0303c.f.name() : str;
    }

    @Override // u40.f
    public int a(z40.C1928b c1928b) throws java.io.IOException {
        int iA = this.a.a(c1928b);
        if (this.c.a() && iA >= 0) {
            this.c.e((new java.lang.String(c1928b.i(), c1928b.s() - iA, iA) + L30.a.b).getBytes(this.d));
        }
        return iA;
    }

    @Override // u40.f
    public boolean b(int i) throws java.io.IOException {
        return this.a.b(i);
    }

    @Override // u40.InterfaceC1617b
    public boolean d() {
        u40.InterfaceC1617b interfaceC1617b = this.b;
        if (interfaceC1617b != null) {
            return interfaceC1617b.d();
        }
        return false;
    }

    @Override // u40.f
    public u40.e getMetrics() {
        return this.a.getMetrics();
    }

    @Override // u40.f
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        int i3 = this.a.read(bArr, i, i2);
        if (this.c.a() && i3 > 0) {
            this.c.f(bArr, i, i3);
        }
        return i3;
    }

    @Override // u40.f
    public java.lang.String readLine() throws java.io.IOException {
        java.lang.String line = this.a.readLine();
        if (this.c.a() && line != null) {
            this.c.e((line + L30.a.b).getBytes(this.d));
        }
        return line;
    }

    @Override // u40.f
    public int read() throws java.io.IOException {
        int i = this.a.read();
        if (this.c.a() && i != -1) {
            this.c.b(i);
        }
        return i;
    }

    public o(u40.f fVar, o40.w wVar) {
        this(fVar, wVar, null);
    }

    @Override // u40.f
    public int read(byte[] bArr) throws java.io.IOException {
        int i = this.a.read(bArr);
        if (this.c.a() && i > 0) {
            this.c.f(bArr, 0, i);
        }
        return i;
    }
}
