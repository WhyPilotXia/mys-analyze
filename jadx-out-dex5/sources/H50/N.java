package H50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class N extends H50.T {
    public static final long b = 1;

    public N(long j) {
        super(java.text.MessageFormat.format(P50.a.d().B9, java.lang.Long.valueOf(j)));
    }

    public N(long j, long j2) {
        super(java.text.MessageFormat.format(P50.a.d().C9, java.lang.Long.valueOf(j), java.lang.Long.valueOf(j2)));
    }

    public N(org.eclipse.jgit.transport.G1 g1, java.lang.String str) {
        super(g1.q(null) + ": " + str);
    }
}
