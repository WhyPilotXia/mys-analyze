package t60;

/* renamed from: t60.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1597c extends t60.AbstractC1595a {
    public C1597c() {
    }

    @Override // t60.AbstractC1595a
    public boolean B() {
        t60.AbstractC1595a abstractC1595a = this.a;
        return abstractC1595a != null && abstractC1595a.B();
    }

    @Override // t60.AbstractC1595a
    public void C(int i) throws H50.C0247h {
    }

    @Override // t60.AbstractC1595a
    public void H() {
    }

    @Override // t60.AbstractC1595a
    public void K() {
        t60.AbstractC1595a abstractC1595a = this.a;
        if (abstractC1595a != null) {
            abstractC1595a.K();
        }
    }

    @Override // t60.AbstractC1595a
    public void b(int i) throws H50.C0247h {
    }

    @Override // t60.AbstractC1595a
    public t60.AbstractC1595a d(e60.V v) throws java.io.IOException {
        return new t60.C1597c(this);
    }

    @Override // t60.AbstractC1595a
    public boolean g() {
        return true;
    }

    @Override // t60.AbstractC1595a
    public boolean j() {
        return true;
    }

    @Override // t60.AbstractC1595a
    public e60.M l() {
        return e60.M.P0();
    }

    @Override // t60.AbstractC1595a
    public boolean w() {
        return false;
    }

    @Override // t60.AbstractC1595a
    public byte[] x() {
        return t60.AbstractC1595a.j;
    }

    @Override // t60.AbstractC1595a
    public int z() {
        return 0;
    }

    public C1597c(t60.AbstractC1595a abstractC1595a) {
        super(abstractC1595a);
        this.h = this.g;
    }

    public C1597c(t60.AbstractC1595a abstractC1595a, byte[] bArr, int i) {
        super(abstractC1595a, bArr, i);
        this.h = i - 1;
    }
}
