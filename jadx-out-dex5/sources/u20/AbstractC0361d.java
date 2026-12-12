package U20;

/* renamed from: U20.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0361d extends U20.AbstractC0360c {
    public boolean e;

    public AbstractC0361d(U20.v vVar) {
        super(vVar);
    }

    @Override // U20.AbstractC0360c
    public abstract int g();

    @Override // U20.AbstractC0360c
    public boolean i() {
        return true;
    }

    @Override // U20.AbstractC0360c
    public abstract void k(java.io.DataOutputStream dataOutputStream) throws java.io.IOException;

    public abstract int[] l();

    public void m(java.util.List list) throws S20.G {
        if (this.e) {
            throw new java.lang.Error("Trying to renumber a line number table that has already been renumbered");
        }
        this.e = true;
        int[] iArrL = l();
        for (int i = 0; i < iArrL.length; i++) {
            iArrL[i] = ((java.lang.Integer) list.get(iArrL[i])).intValue();
        }
    }

    @Override // U20.B
    public abstract java.lang.String toString();
}
