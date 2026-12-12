package o40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class p implements u40.g {
    public final u40.g a;
    public final o40.w b;
    public final java.lang.String c;

    public p(u40.g gVar, o40.w wVar, java.lang.String str) {
        this.a = gVar;
        this.b = wVar;
        this.c = str == null ? P30.C0303c.f.name() : str;
    }

    @Override // u40.g
    public void a(z40.C1928b c1928b) throws java.io.IOException {
        this.a.a(c1928b);
        if (this.b.a()) {
            this.b.j((new java.lang.String(c1928b.i(), 0, c1928b.s()) + L30.a.b).getBytes(this.c));
        }
    }

    @Override // u40.g
    public void b(java.lang.String str) throws java.io.IOException {
        this.a.b(str);
        if (this.b.a()) {
            this.b.j((str + L30.a.b).getBytes(this.c));
        }
    }

    @Override // u40.g
    public void flush() throws java.io.IOException {
        this.a.flush();
    }

    @Override // u40.g
    public u40.e getMetrics() {
        return this.a.getMetrics();
    }

    @Override // u40.g
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        this.a.write(bArr, i, i2);
        if (this.b.a()) {
            this.b.k(bArr, i, i2);
        }
    }

    @Override // u40.g
    public void write(int i) throws java.io.IOException {
        this.a.write(i);
        if (this.b.a()) {
            this.b.g(i);
        }
    }

    public p(u40.g gVar, o40.w wVar) {
        this(gVar, wVar, null);
    }

    @Override // u40.g
    public void write(byte[] bArr) throws java.io.IOException {
        this.a.write(bArr);
        if (this.b.a()) {
            this.b.j(bArr);
        }
    }
}
