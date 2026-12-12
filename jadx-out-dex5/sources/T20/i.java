package T20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i extends T20.e {
    public byte[][] c;
    public int[] d;
    public java.lang.String[] e;
    public int[] f;
    public long[] g;
    public final java.lang.String[] h;
    public java.io.InputStream i;

    public i(T20.q qVar) {
        super(qVar);
        this.h = qVar.f().d0();
    }

    public byte[][] B() {
        return this.c;
    }

    public int[] C() {
        return this.d;
    }

    public java.lang.String[] D() {
        return this.e;
    }

    public int[] E() {
        return this.f;
    }

    public long[] F() {
        return this.g;
    }

    public void G() throws S20.G, java.io.IOException {
        int iY = this.b.y();
        this.c = new byte[iY][];
        for (int i = 0; i < iY; i++) {
            int i2 = (int) this.g[i];
            byte[] bArr = new byte[i2];
            this.c[i] = bArr;
            int i3 = this.i.read(bArr);
            if (i2 != 0 && i3 < i2) {
                throw new S20.G("Expected to read " + i2 + " bytes but read " + i3);
            }
        }
    }

    @Override // T20.e
    public void y(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        int iY = this.b.y();
        T20.u uVarZ = this.b.z();
        S20.C0320c c0320c = S20.u.j;
        this.e = w("file_name", inputStream, c0320c, iY, this.h);
        this.g = t("file_size", inputStream, iY, c0320c, uVarZ.i());
        if (uVarZ.g()) {
            this.d = a("file_modtime", inputStream, S20.u.f, iY);
        } else {
            this.d = new int[iY];
        }
        if (uVarZ.h()) {
            this.f = a("file_options", inputStream, c0320c, iY);
        } else {
            this.f = new int[iY];
        }
        this.i = inputStream;
    }

    @Override // T20.e
    public void z() {
    }
}
