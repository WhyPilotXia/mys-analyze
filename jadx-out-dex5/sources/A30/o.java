package A30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class o {
    public static final F30.C0234f A;
    public static final F30.s B;
    public static final F30.F C;
    public static final F30.q D;
    public static final F30.C E;
    public static final java.util.List<F30.C0229a> F;
    public static final F30.C a;
    public static final F30.B b;
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;
    public static final F30.C f;
    public static final F30.C0237i g;
    public static final F30.o h;
    public static final int i = 0;
    public static final int j = 1;
    public static final F30.C0234f k;
    public static final int l = 0;
    public static final int m = 1;
    public static final int n = 2;
    public static final int o = 3;
    public static final int p = 4;
    public static final int q = 5;
    public static final int r = 6;
    public static final F30.o s;
    public static final int t = 2;
    public static final int u = 4;
    public static final int v = 8;
    public static final int w = 16;
    public static final int x = 32;
    public static final int y = 64;
    public static final F30.C0236h z;

    static {
        A30.s sVar = A30.s.EXIF_DIRECTORY_UNKNOWN;
        F30.C c2 = new F30.C("BadFaxLines", 326, 1, sVar);
        a = c2;
        F30.B b2 = new F30.B("CleanFaxData", 327, sVar);
        b = b2;
        F30.C c3 = new F30.C("ConsecutiveBadFaxLines", 328, 1, sVar);
        f = c3;
        F30.C0237i c0237i = new F30.C0237i("GlobalParametersIFD", P30.A.s, sVar);
        g = c0237i;
        F30.o oVar = new F30.o("ProfileType", 401, sVar);
        h = oVar;
        F30.C0234f c0234f = new F30.C0234f("FaxProfile", P30.A.u, sVar);
        k = c0234f;
        F30.o oVar2 = new F30.o("CodingMethods", 403, sVar);
        s = oVar2;
        F30.C0236h c0236h = new F30.C0236h("VersionYear", 404, 4, sVar);
        z = c0236h;
        F30.C0234f c0234f2 = new F30.C0234f("ModeNumber", P30.A.x, sVar);
        A = c0234f2;
        F30.s sVar2 = new F30.s("Decode", 433, -1, sVar);
        B = sVar2;
        F30.F f2 = new F30.F("DefaultImageColor", 434, -1, sVar);
        C = f2;
        F30.q qVar = new F30.q("StripRowCounts", 559, -1, sVar);
        D = qVar;
        F30.C c4 = new F30.C("ImageLayer", 34732, 2, sVar);
        E = c4;
        F = java.util.Collections.unmodifiableList(java.util.Arrays.asList(c2, b2, c3, c0237i, oVar, c0234f, oVar2, c0236h, c0234f2, sVar2, f2, qVar, c4));
    }
}
