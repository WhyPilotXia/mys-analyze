package U20;

/* renamed from: U20.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0363f extends U20.D {
    public int p;
    public java.lang.String q;
    public final U20.v r;
    public boolean s;
    public int t;

    public C0363f(U20.v vVar, int i) {
        super((byte) 7, i);
        if (vVar == null) {
            throw new java.lang.NullPointerException("Null arguments are not allowed");
        }
        this.q = vVar.k();
        this.r = vVar;
    }

    private void i() {
        this.s = true;
        this.t = this.r.hashCode();
    }

    @Override // U20.B
    public U20.B[] b() {
        return new U20.B[]{this.r};
    }

    @Override // U20.B
    public void d(U20.z zVar) {
        super.d(zVar);
        this.p = zVar.i(this.r);
    }

    @Override // U20.D, U20.B
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return this.r.equals(((U20.C0363f) obj).r);
        }
        return false;
    }

    @Override // U20.D
    public void h(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.p);
    }

    @Override // U20.D, U20.B
    public int hashCode() {
        if (!this.s) {
            i();
        }
        return this.t;
    }

    public java.lang.String j() {
        return this.q;
    }

    @Override // U20.B
    public java.lang.String toString() {
        return "Class: " + j();
    }
}
