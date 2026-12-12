package U20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class S extends U20.AbstractC0360c {
    public static U20.v g;
    public int e;
    public final U20.v f;

    public S(U20.v vVar) {
        super(g);
        this.f = vVar;
    }

    public static void l(U20.v vVar) {
        g = vVar;
    }

    @Override // U20.AbstractC0360c, U20.B
    public U20.B[] b() {
        return new U20.B[]{f(), this.f};
    }

    @Override // U20.AbstractC0360c, U20.B
    public void d(U20.z zVar) {
        super.d(zVar);
        this.f.d(zVar);
        this.e = zVar.i(this.f);
    }

    @Override // U20.AbstractC0360c
    public int g() {
        return 2;
    }

    @Override // U20.AbstractC0360c
    public void k(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.e);
    }

    @Override // U20.B
    public java.lang.String toString() {
        return "Signature: " + this.f;
    }
}
