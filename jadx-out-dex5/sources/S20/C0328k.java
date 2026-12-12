package S20;

/* renamed from: S20.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0328k extends S20.AbstractC0325h {
    public final int b;

    public C0328k(int i) {
        this.b = i;
    }

    public int c() {
        return this.b;
    }

    @Override // java.lang.Comparable
    public int compareTo(java.lang.Object obj) {
        int i = this.b;
        int i2 = ((S20.C0328k) obj).b;
        if (i > i2) {
            return 1;
        }
        return i == i2 ? 0 : -1;
    }
}
