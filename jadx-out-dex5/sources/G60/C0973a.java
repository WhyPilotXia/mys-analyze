package g60;

/* renamed from: g60.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0973a {
    public static final g60.C0973a a = new g60.C0973a();
    public static final java.lang.ThreadLocal<java.util.List<g60.C0974b>> b = java.lang.ThreadLocal.withInitial(new R50.q());

    public static g60.C0973a d() {
        return a;
    }

    public void a(g60.C0974b c0974b) {
        b.get().add(c0974b);
    }

    public void b() {
        b.remove();
    }

    public java.util.List<g60.C0974b> c() {
        return java.util.Collections.unmodifiableList(b.get());
    }
}
