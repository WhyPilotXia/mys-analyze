package U20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class u extends U20.AbstractC0364g {
    public transient int q;
    public final U20.v r;
    public boolean s;
    public int t;

    public u(U20.v vVar, int i) {
        super((byte) 8, vVar, i);
        this.r = vVar;
    }

    private void j() {
        this.s = true;
        this.t = 31 + this.r.hashCode();
    }

    @Override // U20.B
    public U20.B[] b() {
        return new U20.B[]{this.r};
    }

    @Override // U20.B
    public void d(U20.z zVar) {
        super.d(zVar);
        this.q = zVar.i(this.r);
    }

    @Override // U20.D
    public void h(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.q);
    }

    @Override // U20.AbstractC0364g, U20.D, U20.B
    public int hashCode() {
        if (!this.s) {
            j();
        }
        return this.t;
    }

    @Override // U20.B
    public java.lang.String toString() {
        return "String: " + i();
    }
}
