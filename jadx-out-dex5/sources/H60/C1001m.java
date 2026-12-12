package h60;

/* renamed from: h60.m, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1001m {
    public v60.C1760v a = new v60.C1760v(v60.C1760v.a.DEFAULT);

    public java.lang.String a(java.util.List<m60.F> list, e60.InterfaceC0783b0 interfaceC0783b0) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("Squashed commit of the following:\n");
        for (m60.F f : list) {
            sb.append("\ncommit ");
            sb.append(f.getName());
            sb.append(b60.C0535b.h);
            sb.append(b(f.k1()));
            sb.append("\n\t");
            sb.append(f.y1());
            sb.append(b60.C0535b.h);
        }
        return sb.toString();
    }

    public final java.lang.String b(e60.X x) {
        return "Author: " + x.getName() + " <" + x.c() + ">\nDate:   " + this.a.b(x) + b60.C0535b.h;
    }
}
