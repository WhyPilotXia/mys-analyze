package A30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class h {
    public static final F30.C0239k a;
    public static final F30.C0239k b;
    public static final F30.C0239k c;
    public static final F30.C0239k d;
    public static final F30.F e;
    public static final F30.C0239k f;
    public static final F30.C0231c g;
    public static final java.util.List<F30.C0229a> h;

    static {
        A30.s sVar = A30.s.EXIF_DIRECTORY_UNKNOWN;
        F30.C0239k c0239k = new F30.C0239k("ModelPixelScaleTag", 33550, 3, sVar);
        a = c0239k;
        F30.C0239k c0239k2 = new F30.C0239k("IntergraphMatrixTag", 33920, -1, sVar);
        b = c0239k2;
        F30.C0239k c0239k3 = new F30.C0239k("ModelTiepointTag", 33922, -1, sVar);
        c = c0239k3;
        F30.C0239k c0239k4 = new F30.C0239k("ModelTransformationTag", 34264, 16, sVar);
        d = c0239k4;
        F30.F f2 = new F30.F("GeoKeyDirectoryTag", 34735, -1, sVar);
        e = f2;
        F30.C0239k c0239k5 = new F30.C0239k("GeoDoubleParamsTag", 34736, -1, sVar);
        f = c0239k5;
        F30.C0231c c0231c = new F30.C0231c("GeoAsciiParamsTag", 34737, -1, sVar);
        g = c0231c;
        h = java.util.Collections.unmodifiableList(java.util.Arrays.asList(c0239k, c0239k2, c0239k3, c0239k4, f2, c0239k5, c0231c));
    }
}
