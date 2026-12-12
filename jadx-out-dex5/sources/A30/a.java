package A30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {
    public static final F30.p a;
    public static final F30.C0236h b;
    public static final F30.o c;
    public static final F30.o d;
    public static final F30.B e;
    public static final int f = 0;
    public static final int g = 1;
    public static final F30.B h;
    public static final int i = 0;
    public static final int j = 1;
    public static final F30.C0231c k;
    public static final java.util.List<F30.C0229a> l;

    static {
        A30.s sVar = A30.s.EXIF_DIRECTORY_UNKNOWN;
        F30.p pVar = new F30.p("SubIFDs", 330, -1, sVar, true);
        a = pVar;
        F30.C0236h c0236h = new F30.C0236h("ClipPath", 343, -1, sVar);
        b = c0236h;
        F30.o oVar = new F30.o("XClipPathUnits", 344, sVar);
        c = oVar;
        F30.o oVar2 = new F30.o("YClipPathUnits", 345, sVar);
        d = oVar2;
        F30.B b2 = new F30.B("Indexed", 346, sVar);
        e = b2;
        F30.B b3 = new F30.B("OPIProxy", 351, sVar);
        h = b3;
        F30.C0231c c0231c = new F30.C0231c("ImageID", 32781, -1, sVar);
        k = c0231c;
        l = java.util.Collections.unmodifiableList(java.util.Arrays.asList(pVar, c0236h, oVar, oVar2, b2, b3, c0231c));
    }
}
