package A30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum s {
    TIFF_DIRECTORY_IFD0(true, 0, "IFD0"),
    TIFF_DIRECTORY_IFD1(true, 1, "IFD1"),
    TIFF_DIRECTORY_IFD2(true, 2, "IFD2"),
    TIFF_DIRECTORY_IFD3(true, 3, "IFD3"),
    EXIF_DIRECTORY_INTEROP_IFD(false, -4, "Interop IFD"),
    EXIF_DIRECTORY_MAKER_NOTES(false, -5, "Maker Notes"),
    EXIF_DIRECTORY_EXIF_IFD(false, -2, "Exif IFD"),
    EXIF_DIRECTORY_GPS(false, -3, "GPS IFD");

    public static final A30.s EXIF_DIRECTORY_IFD0;
    public static final A30.s EXIF_DIRECTORY_IFD1;
    public static final A30.s EXIF_DIRECTORY_IFD2;
    public static final A30.s EXIF_DIRECTORY_IFD3;
    public static final A30.s EXIF_DIRECTORY_SUB_IFD;
    public static final A30.s EXIF_DIRECTORY_SUB_IFD1;
    public static final A30.s EXIF_DIRECTORY_SUB_IFD2;
    public static final A30.s EXIF_DIRECTORY_UNKNOWN;
    public static final A30.s TIFF_DIRECTORY_ROOT;
    public final int directoryType;
    private final boolean isImageDirectory;
    public final java.lang.String name;

    static {
        A30.s sVar = TIFF_DIRECTORY_IFD0;
        A30.s sVar2 = TIFF_DIRECTORY_IFD1;
        A30.s sVar3 = TIFF_DIRECTORY_IFD2;
        A30.s sVar4 = TIFF_DIRECTORY_IFD3;
        EXIF_DIRECTORY_IFD0 = sVar;
        TIFF_DIRECTORY_ROOT = sVar;
        EXIF_DIRECTORY_IFD1 = sVar2;
        EXIF_DIRECTORY_IFD2 = sVar3;
        EXIF_DIRECTORY_IFD3 = sVar4;
        EXIF_DIRECTORY_SUB_IFD = sVar2;
        EXIF_DIRECTORY_SUB_IFD1 = sVar3;
        EXIF_DIRECTORY_SUB_IFD2 = sVar4;
        EXIF_DIRECTORY_UNKNOWN = null;
    }

    s(boolean z, int i, java.lang.String str) {
        this.isImageDirectory = z;
        this.directoryType = i;
        this.name = str;
    }

    public static A30.s getExifDirectoryType(int i) {
        for (A30.s sVar : values()) {
            if (sVar.directoryType == i) {
                return sVar;
            }
        }
        return EXIF_DIRECTORY_UNKNOWN;
    }

    public boolean isImageDirectory() {
        return this.isImageDirectory;
    }
}
