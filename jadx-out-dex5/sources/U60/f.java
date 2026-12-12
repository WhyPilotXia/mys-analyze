package u60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f extends u60.l {
    public final u60.l c;

    public f(u60.l lVar) {
        this.c = lVar;
    }

    public static u60.l f(u60.l lVar) {
        return new u60.f(lVar);
    }

    @Override // u60.l
    /* renamed from: a */
    public u60.l clone() {
        u60.l lVarClone = this.c.clone();
        return lVarClone == this.c ? this : new u60.f(lVarClone);
    }

    @Override // u60.l
    public boolean b(t60.C1601g c1601g) throws java.io.IOException {
        return c(c1601g) == 0;
    }

    @Override // u60.l
    public int c(t60.C1601g c1601g) throws java.io.IOException {
        int iC = this.c.c(c1601g);
        if (iC == 0) {
            return 1;
        }
        return iC == 1 ? 0 : -1;
    }

    @Override // u60.l
    public u60.l d() {
        return this.c;
    }

    @Override // u60.l
    public boolean e() {
        return this.c.e();
    }

    @Override // u60.l
    public java.lang.String toString() {
        return "NOT " + this.c.toString();
    }
}
