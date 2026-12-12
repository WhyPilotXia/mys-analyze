package U20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class E extends U20.AbstractC0360c {
    public static U20.v g;
    public int e;
    public final U20.B f;

    public E(U20.B b) {
        super(g);
        b.getClass();
        this.f = b;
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

    @Override // U20.AbstractC0360c, U20.B
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        U20.E e = (U20.E) obj;
        U20.B b = this.f;
        if (b == null) {
            if (e.f != null) {
                return false;
            }
        } else if (!b.equals(e.f)) {
            return false;
        }
        return true;
    }

    @Override // U20.AbstractC0360c
    public int g() {
        return 2;
    }

    @Override // U20.AbstractC0360c, U20.B
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        U20.B b = this.f;
        return iHashCode + (b == null ? 0 : b.hashCode());
    }

    @Override // U20.AbstractC0360c
    public void k(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.e);
    }

    @Override // U20.B
    public java.lang.String toString() {
        return "Constant:" + this.f;
    }
}
