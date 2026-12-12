package b60;

/* renamed from: b60.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0536c {
    public static b60.C0536c b;
    public final v60.C<java.nio.file.Path, b60.C0535b> a;

    public C0536c(org.eclipse.jgit.transport.N n) {
        this.a = new v60.C<>(n.g(), n.g());
    }

    public static b60.C0536c b(org.eclipse.jgit.transport.N n) {
        b60.C0536c c0536c = b;
        return c0536c == null ? new b60.C0536c(n) : c0536c;
    }

    public b60.C0535b a(java.nio.file.Path path) {
        if (!this.a.containsKey(path)) {
            synchronized (b60.C0536c.class) {
                try {
                    if (!this.a.containsKey(path)) {
                        this.a.put(path, new b60.C0535b(path));
                    }
                } finally {
                }
            }
        }
        return this.a.get(path);
    }
}
