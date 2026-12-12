package S20;

/* renamed from: S20.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0324g extends S20.AbstractC0325h implements java.lang.Comparable {
    public final java.lang.String b;
    public final S20.q c;
    public final boolean d;

    public C0324g(S20.q qVar) {
        this.c = qVar;
        java.lang.String strC = qVar.c();
        this.b = strC;
        for (char c : strC.toCharArray()) {
            if (c <= '-') {
                this.d = true;
                return;
            }
        }
        this.d = false;
    }

    public int c() {
        return this.c.a();
    }

    @Override // java.lang.Comparable
    public int compareTo(java.lang.Object obj) {
        return this.b.compareTo(((S20.C0324g) obj).b);
    }

    public boolean d() {
        return this.d;
    }

    public java.lang.String toString() {
        return this.b;
    }
}
