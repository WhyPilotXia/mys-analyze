package H50;

/* renamed from: H50.u, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0259u extends H50.T {
    public static final long b = 1;

    public C0259u(org.eclipse.jgit.transport.G1 g1, java.util.Map<e60.M, java.lang.String> map) {
        super(g1, a(map));
    }

    public static java.lang.String a(java.util.Map<e60.M, java.lang.String> map) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(P50.a.d().u7);
        for (java.util.Map.Entry<e60.M, java.lang.String> entry : map.entrySet()) {
            sb.append("\n  ");
            sb.append(entry.getKey().Q());
            if (entry.getValue() != null) {
                sb.append(org.eclipse.jgit.transport.M.c);
                sb.append(entry.getValue());
            }
        }
        return sb.toString();
    }
}
