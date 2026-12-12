package U20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class r extends U20.AbstractC0376t {
    public boolean u;
    public int v;

    public r(U20.C0363f c0363f, U20.C0375s c0375s, int i) {
        super((byte) 10, c0363f, c0375s, i);
    }

    private void i() {
        this.u = true;
        this.v = ((this.p.hashCode() + 31) * 31) + this.r.hashCode();
    }

    @Override // U20.AbstractC0376t, U20.B
    public U20.B[] b() {
        return new U20.B[]{this.p, this.r};
    }

    @Override // U20.D, U20.B
    public int hashCode() {
        if (!this.u) {
            i();
        }
        return this.v;
    }
}
