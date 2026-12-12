package H50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class T extends java.io.IOException {
    public static final long a = 1;

    public T(org.eclipse.jgit.transport.G1 g1, java.lang.String str) {
        super(g1.q(null) + ": " + str);
    }

    public T(org.eclipse.jgit.transport.G1 g1, java.lang.String str, java.lang.Throwable th) {
        this(g1.q(null) + ": " + str, th);
    }

    public T(java.lang.String str) {
        super(str);
    }

    public T(java.lang.String str, java.lang.Throwable th) {
        super(str);
        initCause(th);
    }
}
