package S20;

/* renamed from: S20.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0327j extends S20.AbstractC0325h {
    public final float b;

    public C0327j(float f) {
        this.b = f;
    }

    public float c() {
        return this.b;
    }

    @Override // java.lang.Comparable
    public int compareTo(java.lang.Object obj) {
        return java.lang.Float.compare(this.b, ((S20.C0327j) obj).b);
    }
}
