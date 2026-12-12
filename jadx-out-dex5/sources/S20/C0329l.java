package S20;

/* renamed from: S20.l, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0329l extends S20.AbstractC0325h {
    public final long b;

    public C0329l(long j) {
        this.b = j;
    }

    public long c() {
        return this.b;
    }

    @Override // java.lang.Comparable
    public int compareTo(java.lang.Object obj) {
        long j = this.b;
        long j2 = ((S20.C0329l) obj).b;
        if (j > j2) {
            return 1;
        }
        return j == j2 ? 0 : -1;
    }

    public java.lang.String toString() {
        return "" + this.b;
    }
}
