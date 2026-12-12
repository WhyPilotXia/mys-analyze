package z20;

/* renamed from: z20.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1909b {
    public long a;
    public java.util.BitSet c;
    public long[] d;
    public z20.w f;
    public z20.v h;
    public long[] b = new long[0];
    public z20.C1917j[] e = z20.C1917j.j;
    public z20.C1921n[] g = z20.C1921n.s;

    public static java.lang.String a(long[] jArr) {
        return jArr == null ? "(null)" : java.lang.String.valueOf(jArr.length);
    }

    public static java.lang.String b(java.lang.Object[] objArr) {
        return objArr == null ? "(null)" : java.lang.String.valueOf(objArr.length);
    }

    public java.lang.String toString() {
        return "Archive with packed streams starting at offset " + this.a + org.slf4j.helpers.c.f + a(this.b) + " pack sizes, " + a(this.d) + " CRCs, " + b(this.e) + " folders, " + b(this.g) + " files and " + this.h;
    }
}
