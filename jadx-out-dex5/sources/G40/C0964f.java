package g40;

@Q30.b
/* renamed from: g40.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0964f implements java.io.Serializable, java.util.Comparator<g40.InterfaceC0960b> {
    public static final long a = 7523645369616405818L;

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(g40.InterfaceC0960b interfaceC0960b, g40.InterfaceC0960b interfaceC0960b2) {
        java.lang.String strB = b(interfaceC0960b);
        java.lang.String strB2 = b(interfaceC0960b2);
        if (strB.equals(strB2)) {
            return 0;
        }
        if (strB.startsWith(strB2)) {
            return -1;
        }
        return strB2.startsWith(strB) ? 1 : 0;
    }

    public final java.lang.String b(g40.InterfaceC0960b interfaceC0960b) {
        java.lang.String path = interfaceC0960b.getPath();
        if (path == null) {
            path = K50.c.r;
        }
        if (path.endsWith(K50.c.r)) {
            return path;
        }
        return path + '/';
    }
}
