package e60;

/* renamed from: e60.E, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0777E {
    public static final R60.c a = R60.e.l(e60.AbstractC0777E.class);
    public static e60.AbstractC0777E b = c();

    public static e60.AbstractC0777E b() {
        return b;
    }

    public static e60.AbstractC0777E c() {
        try {
            java.util.Iterator it = java.util.ServiceLoader.load(e60.AbstractC0777E.class).iterator();
            if (it.hasNext()) {
                return (e60.AbstractC0777E) it.next();
            }
            return null;
        } catch (java.util.ServiceConfigurationError e) {
            a.b(e.getMessage(), e);
            return null;
        }
    }

    public static void d(e60.AbstractC0777E abstractC0777E) {
        b = abstractC0777E;
    }

    public abstract boolean a(@A50.b java.lang.String str, @A50.a e60.X x, org.eclipse.jgit.transport.AbstractC1369t abstractC1369t) throws C50.C0221b;

    public abstract void e(@A50.a e60.C0801q c0801q, @A50.b java.lang.String str, @A50.a e60.X x, org.eclipse.jgit.transport.AbstractC1369t abstractC1369t) throws C50.C0221b;
}
