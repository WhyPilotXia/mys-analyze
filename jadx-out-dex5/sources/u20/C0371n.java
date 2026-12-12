package U20;

/* renamed from: U20.n, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0371n extends U20.AbstractC0376t {
    public boolean u;
    public int v;

    public C0371n(U20.C0363f c0363f, U20.C0375s c0375s, int i) {
        super(U20.D.j, c0363f, c0375s, i);
    }

    private void i() {
        this.u = true;
        this.v = ((this.p.hashCode() + 31) * 31) + this.r.hashCode();
    }

    @Override // U20.D, U20.B
    public int hashCode() {
        if (!this.u) {
            i();
        }
        return this.v;
    }

    public int j() {
        return this.r.j();
    }
}
