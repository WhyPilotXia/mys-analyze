package U20;

/* renamed from: U20.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0368k extends U20.D {
    public U20.C0363f p;
    public transient int q;
    public final U20.C0375s r;
    public transient int s;
    public boolean t;
    public int u;

    public C0368k(U20.C0363f c0363f, U20.C0375s c0375s, int i) {
        super((byte) 9, i);
        this.p = c0363f;
        this.r = c0375s;
    }

    private void i() {
        this.t = true;
        U20.C0363f c0363f = this.p;
        int iHashCode = ((c0363f == null ? 0 : c0363f.hashCode()) + 31) * 31;
        U20.C0375s c0375s = this.r;
        this.u = iHashCode + (c0375s != null ? c0375s.hashCode() : 0);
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
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        U20.C0368k c0368k = (U20.C0368k) obj;
        U20.C0363f c0363f = this.p;
        if (c0363f == null) {
            if (c0368k.p != null) {
                return false;
            }
        } else if (!c0363f.equals(c0368k.p)) {
            return false;
        }
        U20.C0375s c0375s = this.r;
        if (c0375s == null) {
            if (c0368k.r != null) {
                return false;
            }
        } else if (!c0375s.equals(c0368k.r)) {
            return false;
        }
        return true;
    }

    @Override // U20.D
    public void h(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.q);
        dataOutputStream.writeShort(this.s);
    }

    @Override // U20.D, U20.B
    public int hashCode() {
        if (!this.t) {
            i();
        }
        return this.u;
    }

    @Override // U20.B
    public java.lang.String toString() {
        return "FieldRef: " + this.p + "#" + this.r;
    }
}
