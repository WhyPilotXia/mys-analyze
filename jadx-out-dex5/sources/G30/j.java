package G30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j {
    public static final java.lang.String h = java.lang.System.getProperty("line.separator");
    public final int a;
    public final F30.C0229a b;
    public final C30.a c;
    public final int d;
    public byte[] e;
    public final G30.k.a f;
    public int g;

    public j(F30.C0229a c0229a, C30.a aVar, int i, byte[] bArr) {
        this(c0229a.b, c0229a, aVar, i, bArr);
    }

    public static G30.j b(F30.C0229a c0229a, java.nio.ByteOrder byteOrder) throws Z20.i {
        C30.f fVar = C30.a.g;
        return new G30.j(c0229a, fVar, 1, fVar.f(0, byteOrder));
    }

    public boolean a(byte[] bArr) {
        return java.util.Arrays.equals(this.e, bArr);
    }

    public G30.k c() {
        return this.f;
    }

    public int d() {
        return this.g;
    }

    public final boolean e() {
        return this.e.length <= 4;
    }

    public void f(byte[] bArr) throws Z20.i {
        if (this.e.length != bArr.length) {
            throw new Z20.i("Cannot change size of value.");
        }
        this.e = bArr;
        G30.k.a aVar = this.f;
        if (aVar != null) {
            aVar.f(bArr);
        }
    }

    public void g(int i) {
        this.g = i;
    }

    public java.lang.String h(java.lang.String str) {
        if (str == null) {
            str = "";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(str);
        sb.append(this.b);
        java.lang.String str2 = h;
        sb.append(str2);
        sb.append(str);
        sb.append("count: ");
        sb.append(this.d);
        sb.append(str2);
        sb.append(str);
        sb.append(this.c);
        sb.append(str2);
        return sb.toString();
    }

    public void i(b30.e eVar) throws Z20.i, java.io.IOException {
        eVar.d(this.a);
        eVar.d(this.c.d());
        eVar.f(this.d);
        if (!e()) {
            G30.k.a aVar = this.f;
            if (aVar == null) {
                throw new Z20.i("Missing separate value item.");
            }
            eVar.f((int) aVar.c());
            return;
        }
        if (this.f != null) {
            throw new Z20.i("Unexpected separate value item.");
        }
        byte[] bArr = this.e;
        if (bArr.length > 4) {
            throw new Z20.i("Local value has invalid length: " + this.e.length);
        }
        eVar.write(bArr);
        int length = 4 - this.e.length;
        for (int i = 0; i < length; i++) {
            eVar.write(0);
        }
    }

    public java.lang.String toString() {
        return h(null);
    }

    public j(int i, F30.C0229a c0229a, C30.a aVar, int i2, byte[] bArr) {
        this.g = -1;
        this.a = i;
        this.b = c0229a;
        this.c = aVar;
        this.d = i2;
        this.e = bArr;
        if (e()) {
            this.f = null;
            return;
        }
        this.f = new G30.k.a("Field Separate value (" + c0229a.b() + ")", bArr);
    }
}
