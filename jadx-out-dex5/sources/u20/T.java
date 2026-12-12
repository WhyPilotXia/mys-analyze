package U20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class T extends U20.AbstractC0360c {
    public static U20.v g;
    public final U20.v e;
    public int f;

    public T(U20.v vVar) {
        super(g);
        this.e = vVar;
    }

    public static void l(U20.v vVar) {
        g = vVar;
    }

    @Override // U20.AbstractC0360c, U20.B
    public U20.B[] b() {
        return new U20.B[]{f(), this.e};
    }

    @Override // U20.AbstractC0360c, U20.B
    public void d(U20.z zVar) {
        super.d(zVar);
        this.f = zVar.i(this.e);
    }

    @Override // U20.AbstractC0360c, U20.B
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        U20.T t = (U20.T) obj;
        U20.v vVar = this.e;
        if (vVar == null) {
            if (t.e != null) {
                return false;
            }
        } else if (!vVar.equals(t.e)) {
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
        U20.v vVar = this.e;
        return iHashCode + (vVar == null ? 0 : vVar.hashCode());
    }

    @Override // U20.AbstractC0360c
    public boolean j() {
        return true;
    }

    @Override // U20.AbstractC0360c
    public void k(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.f);
    }

    @Override // U20.B
    public java.lang.String toString() {
        return "SourceFile: " + this.e;
    }
}
