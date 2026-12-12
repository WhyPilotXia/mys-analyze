package H50;

/* renamed from: H50.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0243d extends java.io.IOException {
    public static final long b = 1;
    public final java.lang.String[] a;

    public C0243d(java.lang.String str) {
        super(java.text.MessageFormat.format(P50.a.d().k1, str));
        this.a = new java.lang.String[]{str};
    }

    public static java.lang.String a(java.lang.String[] strArr) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (java.lang.String str : strArr) {
            sb.append(b60.C0535b.h);
            sb.append(str);
        }
        return sb.toString();
    }

    public java.lang.String[] b() {
        return this.a;
    }

    public C0243d(java.lang.String[] strArr) {
        super(java.text.MessageFormat.format(P50.a.d().l1, a(strArr)));
        this.a = strArr;
    }
}
