package S20;

/* renamed from: S20.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0326i extends S20.AbstractC0325h {
    public final double b;

    public C0326i(double d) {
        this.b = d;
    }

    public double c() {
        return this.b;
    }

    @Override // java.lang.Comparable
    public int compareTo(java.lang.Object obj) {
        return java.lang.Double.compare(this.b, ((S20.C0326i) obj).b);
    }
}
