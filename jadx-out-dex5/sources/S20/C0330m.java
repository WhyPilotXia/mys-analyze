package S20;

/* renamed from: S20.m, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0330m extends S20.w implements java.lang.Comparable {
    public final S20.C0324g b;
    public final S20.C0331n c;
    public int d = -1;
    public int e = -1;

    public C0330m(S20.C0324g c0324g, S20.C0331n c0331n) {
        this.b = c0324g;
        this.c = c0331n;
    }

    public int c() {
        return this.b.a();
    }

    @Override // java.lang.Comparable
    public int compareTo(java.lang.Object obj) {
        if (!(obj instanceof S20.C0330m)) {
            return 0;
        }
        S20.C0330m c0330m = (S20.C0330m) obj;
        int iCompareTo = this.b.compareTo(c0330m.b);
        return iCompareTo == 0 ? this.c.compareTo(c0330m.c) : iCompareTo;
    }

    public S20.C0324g d() {
        return this.b;
    }

    public S20.C0331n e() {
        return this.c;
    }

    public int f() {
        return this.c.a();
    }

    public int j() {
        return this.d;
    }

    public int n() {
        return this.e;
    }

    public void o(int i) {
        this.d = i;
    }

    public void p(int i) {
        this.e = i;
    }

    public java.lang.String toString() {
        return this.b + ": " + this.c;
    }
}
