package Z20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum e implements Z20.d {
    UNKNOWN(new java.lang.String[0]),
    BMP("bmp", "dib"),
    DCX("dcx"),
    GIF("gif"),
    ICNS("icns"),
    ICO("ico"),
    JBIG2(new java.lang.String[0]),
    JPEG("jpg", "jpeg"),
    PAM("pam"),
    PSD("psd"),
    PBM("pbm"),
    PGM("pgm"),
    PNM("pnm"),
    PPM("ppm"),
    PCX("pcx", "pcc"),
    PNG(ds.C0726n0.e),
    RGBE("hdr", "pic"),
    TGA(new java.lang.String[0]),
    TIFF("tif", "tiff"),
    WBMP("wbmp"),
    XBM("xbm"),
    XPM("xpm");

    private final java.lang.String[] extensions;

    e(java.lang.String... strArr) {
        this.extensions = strArr;
    }

    @Override // Z20.d
    public java.lang.String getDefaultExtension() {
        java.lang.String[] strArr = this.extensions;
        if (strArr != null) {
            return strArr[0];
        }
        return null;
    }

    @Override // Z20.d
    public java.lang.String[] getExtensions() {
        return (java.lang.String[]) this.extensions.clone();
    }

    @Override // Z20.d
    public java.lang.String getName() {
        return name();
    }
}
