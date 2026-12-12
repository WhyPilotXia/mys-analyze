package H50;

/* renamed from: H50.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0245f extends java.lang.Exception {
    public static final long b = 1;
    public final java.util.List<java.lang.Throwable> a;

    public C0245f(java.util.Collection<java.lang.Throwable> collection) {
        super(a(collection));
        this.a = java.util.Collections.unmodifiableList(new java.util.ArrayList(collection));
    }

    public static java.lang.String a(java.util.Collection<java.lang.Throwable> collection) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(P50.a.d().E4);
        for (java.lang.Throwable th : collection) {
            sb.append("  ");
            sb.append(th.getMessage());
            sb.append(b60.C0535b.h);
        }
        return sb.toString();
    }

    public java.util.List<java.lang.Throwable> b() {
        return this.a;
    }
}
