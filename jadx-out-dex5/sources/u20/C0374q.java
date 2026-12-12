package U20;

/* renamed from: U20.q, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0374q extends U20.C0373p {
    public boolean i;
    public int j;

    public C0374q(U20.v vVar, U20.v vVar2, long j, java.util.List list) {
        super(vVar, vVar2, j, list);
    }

    public final void f() {
        this.i = true;
        this.j = ((this.e.hashCode() + 31) * 31) + this.g.hashCode();
    }

    @Override // U20.C0373p, U20.B
    public int hashCode() {
        if (!this.i) {
            f();
        }
        return this.j;
    }

    @Override // U20.C0373p, U20.B
    public java.lang.String toString() {
        return "Method: " + this.e + "(" + this.g + ")";
    }
}
