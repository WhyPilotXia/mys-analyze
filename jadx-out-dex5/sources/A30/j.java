package A30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class j {
    public static final F30.o a;
    public static final F30.C0231c b;
    public static final F30.o c;
    public static final F30.C0231c d;
    public static final java.util.List<F30.C0229a> e;

    static {
        A30.s sVar = A30.s.EXIF_DIRECTORY_UNKNOWN;
        F30.o oVar = new F30.o("FaxRecvParams", 34908, sVar);
        a = oVar;
        F30.C0231c c0231c = new F30.C0231c("FaxSubAddress", 34909, -1, sVar);
        b = c0231c;
        F30.o oVar2 = new F30.o("FaxRecvTime", 34910, sVar);
        c = oVar2;
        F30.C0231c c0231c2 = new F30.C0231c("FaxDCS", 34911, -1, sVar);
        d = c0231c2;
        e = java.util.Collections.unmodifiableList(java.util.Arrays.asList(oVar, c0231c, oVar2, c0231c2));
    }
}
