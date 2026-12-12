package U20;

/* renamed from: U20.t, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0376t extends U20.D {
    public U20.C0363f p;
    public transient int q;
    public U20.C0375s r;
    public transient int s;
    public java.lang.String t;

    public AbstractC0376t(byte b, U20.C0363f c0363f, U20.C0375s c0375s, int i) {
        super(b, i);
        this.p = c0363f;
        this.r = c0375s;
        if (c0375s == null || c0363f == null) {
            throw new java.lang.NullPointerException("Null arguments are not allowed");
        }
    }

    @Override // U20.B
    public U20.B[] b() {
        return new U20.B[]{this.p, this.r};
    }

    @Override // U20.B
    public void d(U20.z zVar) {
        super.d(zVar);
        this.s = zVar.i(this.r);
        this.q = zVar.i(this.p);
    }

    @Override // U20.D, U20.B
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || hashCode() != obj.hashCode()) {
            return false;
        }
        U20.AbstractC0376t abstractC0376t = (U20.AbstractC0376t) obj;
        return this.p.equals(abstractC0376t.p) && this.r.equals(abstractC0376t.r);
    }

    @Override // U20.D
    public void h(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.q);
        dataOutputStream.writeShort(this.s);
    }

    @Override // U20.B
    public java.lang.String toString() {
        if (this.t == null) {
            this.t = (g() == 9 ? "FieldRef" : g() == 10 ? "MethoddRef" : g() == 11 ? "InterfaceMethodRef" : "unknown") + ": " + this.p + "#" + this.r;
        }
        return this.t;
    }
}
