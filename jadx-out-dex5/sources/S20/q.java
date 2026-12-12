package S20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class q extends S20.w implements java.lang.Comparable {
    public final java.lang.String b;

    public q(java.lang.String str) {
        this.b = str;
    }

    public java.lang.String c() {
        return this.b;
    }

    @Override // java.lang.Comparable
    public int compareTo(java.lang.Object obj) {
        return this.b.compareTo(((S20.q) obj).b);
    }

    public java.lang.String toString() {
        return this.b;
    }
}
