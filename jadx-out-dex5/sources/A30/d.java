package A30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d {
    public static final F30.C0231c a;
    public static final F30.C b;
    public static final F30.C c;
    public static final F30.B d;
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 65535;
    public static final java.util.List<F30.C0229a> h;

    static {
        A30.s sVar = A30.s.EXIF_DIRECTORY_INTEROP_IFD;
        F30.C0231c c0231c = new F30.C0231c("RelatedImageFileFormat", 4096, -1, sVar);
        a = c0231c;
        F30.C c2 = new F30.C("RelatedImageWidth", 4097, 1, sVar);
        b = c2;
        F30.C c3 = new F30.C("RelatedImageLength", 4098, 1, sVar);
        c = c3;
        F30.B b2 = new F30.B("ColorSpace", 40961, A30.s.EXIF_DIRECTORY_EXIF_IFD);
        d = b2;
        h = java.util.Collections.unmodifiableList(java.util.Arrays.asList(c0231c, c2, c3, b2));
    }
}
