package S20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class p extends S20.AbstractC0325h {
    public final java.lang.String b;
    public final S20.q c;

    public p(S20.q qVar) {
        this.c = qVar;
        this.b = qVar.c();
    }

    public int c() {
        return this.c.a();
    }

    @Override // java.lang.Comparable
    public int compareTo(java.lang.Object obj) {
        return this.b.compareTo(((S20.p) obj).b);
    }

    public java.lang.String toString() {
        return this.b;
    }
}
