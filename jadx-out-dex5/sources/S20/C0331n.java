package S20;

/* renamed from: S20.n, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0331n extends S20.w implements java.lang.Comparable {
    public final S20.q b;
    public final S20.C0332o c;

    public C0331n(S20.q qVar, S20.C0332o c0332o) {
        this.b = qVar;
        this.c = c0332o;
    }

    public int c() {
        return this.b.a();
    }

    @Override // java.lang.Comparable
    public int compareTo(java.lang.Object obj) {
        if (!(obj instanceof S20.C0331n)) {
            return 0;
        }
        S20.C0331n c0331n = (S20.C0331n) obj;
        int iCompareTo = this.c.compareTo(c0331n.c);
        return iCompareTo == 0 ? this.b.compareTo(c0331n.b) : iCompareTo;
    }

    public int d() {
        return this.c.a();
    }

    public java.lang.String getName() {
        return this.b.c();
    }

    public java.lang.String toString() {
        return this.b + ":" + this.c;
    }
}
