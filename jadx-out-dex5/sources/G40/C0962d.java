package g40;

@Q30.b
/* renamed from: g40.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0962d implements java.io.Serializable, java.util.Comparator<g40.InterfaceC0960b> {
    public static final long a = 4466565437490631532L;

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(g40.InterfaceC0960b interfaceC0960b, g40.InterfaceC0960b interfaceC0960b2) {
        int iCompareTo = interfaceC0960b.getName().compareTo(interfaceC0960b2.getName());
        if (iCompareTo == 0) {
            java.lang.String strI = interfaceC0960b.i();
            java.lang.String str = "";
            if (strI == null) {
                strI = "";
            } else if (strI.indexOf(46) == -1) {
                strI = strI + ".local";
            }
            java.lang.String strI2 = interfaceC0960b2.i();
            if (strI2 != null) {
                if (strI2.indexOf(46) == -1) {
                    str = strI2 + ".local";
                } else {
                    str = strI2;
                }
            }
            iCompareTo = strI.compareToIgnoreCase(str);
        }
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        java.lang.String path = interfaceC0960b.getPath();
        java.lang.String str2 = K50.c.r;
        if (path == null) {
            path = K50.c.r;
        }
        java.lang.String path2 = interfaceC0960b2.getPath();
        if (path2 != null) {
            str2 = path2;
        }
        return path.compareTo(str2);
    }
}
