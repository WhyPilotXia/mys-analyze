package S20;

/* renamed from: S20.o, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0332o extends S20.w implements java.lang.Comparable {
    public final S20.q b;
    public final java.util.List c;
    public final java.lang.String d;
    public final boolean e;

    public C0332o(java.lang.String str, S20.q qVar, java.util.List list) {
        this.d = str;
        this.b = qVar;
        this.c = list;
        this.e = qVar.toString().startsWith("(");
    }

    public java.util.List c() {
        return this.c;
    }

    @Override // java.lang.Comparable
    public int compareTo(java.lang.Object obj) {
        S20.C0332o c0332o = (S20.C0332o) obj;
        if (this.d.equals(c0332o.d)) {
            return 0;
        }
        boolean z = this.e;
        if (z && !c0332o.e) {
            return 1;
        }
        if (c0332o.e && !z) {
            return -1;
        }
        if (this.c.size() - c0332o.c.size() != 0) {
            return this.c.size() - c0332o.c.size();
        }
        if (this.c.size() > 0) {
            for (int size = this.c.size() - 1; size >= 0; size--) {
                int iCompareTo = ((S20.C0324g) this.c.get(size)).compareTo((S20.C0324g) c0332o.c.get(size));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
        }
        return this.d.compareTo(c0332o.d);
    }

    public int d() {
        return this.b.a();
    }

    public S20.q e() {
        return this.b;
    }

    public java.lang.String f() {
        return this.d;
    }

    public java.lang.String toString() {
        return this.d;
    }
}
