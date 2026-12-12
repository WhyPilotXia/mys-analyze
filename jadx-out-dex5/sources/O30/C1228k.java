package o30;

/* renamed from: o30.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1228k extends o30.AbstractC1227j {
    public static final java.util.logging.Logger j = java.util.logging.Logger.getLogger(o30.C1228k.class.getName());
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final o30.C1228k.a[] i;

    /* renamed from: o30.k$a */
    public static class a {
        public final int a;
        public final int b;
        public final int c;
        public final int d;

        public a(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }
    }

    public C1228k(int i, byte[] bArr) throws Z20.h, java.io.IOException {
        this(i, bArr.length, new java.io.ByteArrayInputStream(bArr));
    }

    @Override // o30.AbstractC1227j
    public java.lang.String getDescription() {
        return "SOFN (SOF" + (this.c - k30.C1073a.p) + ") (" + p() + ")";
    }

    public o30.C1228k.a q(int i) {
        return this.i[i];
    }

    public o30.C1228k.a[] r() {
        return (o30.C1228k.a[]) this.i.clone();
    }

    public C1228k(int i, int i2, java.io.InputStream inputStream) throws Z20.h, java.io.IOException {
        super(i, i2);
        java.util.logging.Logger logger = j;
        if (logger.isLoggable(java.util.logging.Level.FINEST)) {
            logger.finest("SOF0Segment marker_length: " + i2);
        }
        this.h = b30.C0522d.r("Data_precision", inputStream, "Not a Valid JPEG File");
        this.f = b30.C0522d.m("Image_height", inputStream, "Not a Valid JPEG File", j());
        this.e = b30.C0522d.m("Image_Width", inputStream, "Not a Valid JPEG File", j());
        int iR = b30.C0522d.r("Number_of_components", inputStream, "Not a Valid JPEG File");
        this.g = iR;
        if (iR < 0) {
            throw new Z20.h("The number of components in a SOF0Segment cannot be less than 0!");
        }
        this.i = new o30.C1228k.a[iR];
        for (int i3 = 0; i3 < this.g; i3++) {
            byte bR = b30.C0522d.r("ComponentIdentifier", inputStream, "Not a Valid JPEG File");
            byte bR2 = b30.C0522d.r("SamplingFactors", inputStream, "Not a Valid JPEG File");
            this.i[i3] = new o30.C1228k.a(bR, (bR2 >> 4) & 15, bR2 & 15, b30.C0522d.r("QuantTabDestSel", inputStream, "Not a Valid JPEG File"));
        }
    }
}
