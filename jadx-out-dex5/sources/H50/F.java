package H50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class F extends H50.T {
    public static final long b = 1;

    public F(org.eclipse.jgit.transport.G1 g1, java.lang.String str) {
        super(g1 + ": " + str);
    }

    public F(org.eclipse.jgit.transport.G1 g1, java.lang.String str, java.lang.Throwable th) {
        this(g1 + ": " + str, th);
    }

    public F(java.lang.String str) {
        super(str);
    }

    public F(java.lang.String str, java.lang.Throwable th) {
        super(str);
        initCause(th);
    }
}
