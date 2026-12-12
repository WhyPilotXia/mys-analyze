package U20;

/* renamed from: U20.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0360c extends U20.B {
    public final U20.v c;
    public int d;

    public AbstractC0360c(U20.v vVar) {
        this.c = vVar;
    }

    @Override // U20.B
    public void a(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.d);
        dataOutputStream.writeInt(g());
        k(dataOutputStream);
    }

    @Override // U20.B
    public U20.B[] b() {
        return new U20.B[]{f()};
    }

    @Override // U20.B
    public void d(U20.z zVar) {
        super.d(zVar);
        this.d = zVar.i(this.c);
    }

    @Override // U20.B
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        U20.AbstractC0360c abstractC0360c = (U20.AbstractC0360c) obj;
        U20.v vVar = this.c;
        if (vVar == null) {
            if (abstractC0360c.c != null) {
                return false;
            }
        } else if (!vVar.equals(abstractC0360c.c)) {
            return false;
        }
        return true;
    }

    public U20.v f() {
        return this.c;
    }

    public abstract int g();

    public int h() {
        return g() + 6;
    }

    @Override // U20.B
    public int hashCode() {
        U20.v vVar = this.c;
        return 31 + (vVar == null ? 0 : vVar.hashCode());
    }

    public boolean i() {
        return false;
    }

    public boolean j() {
        return false;
    }

    public abstract void k(java.io.DataOutputStream dataOutputStream) throws java.io.IOException;
}
