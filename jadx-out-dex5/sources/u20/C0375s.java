package U20;

/* renamed from: U20.s, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0375s extends U20.D {
    public U20.v p;
    public transient int q;
    public U20.v r;
    public transient int s;
    public boolean t;
    public int u;

    public C0375s(U20.v vVar, U20.v vVar2, int i) {
        super(U20.D.m, i);
        this.r = vVar;
        this.p = vVar2;
        if (vVar == null || vVar2 == null) {
            throw new java.lang.NullPointerException("Null arguments are not allowed");
        }
    }

    private void i() {
        this.t = true;
        this.u = ((this.p.hashCode() + 31) * 31) + this.r.hashCode();
    }

    @Override // U20.B
    public U20.B[] b() {
        return new U20.B[]{this.r, this.p};
    }

    @Override // U20.B
    public void d(U20.z zVar) {
        super.d(zVar);
        this.q = zVar.i(this.p);
        this.s = zVar.i(this.r);
    }

    @Override // U20.D, U20.B
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        U20.C0375s c0375s = (U20.C0375s) obj;
        return this.p.equals(c0375s.p) && this.r.equals(c0375s.r);
    }

    @Override // U20.D
    public void h(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.s);
        dataOutputStream.writeShort(this.q);
    }

    @Override // U20.D, U20.B
    public int hashCode() {
        if (!this.t) {
            i();
        }
        return this.u;
    }

    public int j() {
        return T20.v.f(this.p.k()) + 1;
    }

    @Override // U20.B
    public java.lang.String toString() {
        return "NameAndType: " + this.r + "(" + this.p + ")";
    }
}
