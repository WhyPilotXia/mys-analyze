package o30;

/* renamed from: o30.l, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1229l extends o30.AbstractC1227j {
    public static final java.util.logging.Logger k = java.util.logging.Logger.getLogger(o30.C1229l.class.getName());
    public final int e;
    public final o30.C1229l.a[] f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;

    /* renamed from: o30.l$a */
    public static class a {
        public final int a;
        public final int b;
        public final int c;

        public a(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    public C1229l(int i, byte[] bArr) throws java.io.IOException {
        this(i, bArr.length, new java.io.ByteArrayInputStream(bArr));
    }

    @Override // o30.AbstractC1227j
    public java.lang.String getDescription() {
        return "SOS (" + p() + ")";
    }

    public o30.C1229l.a q(int i) {
        return this.f[i];
    }

    public o30.C1229l.a[] r() {
        return (o30.C1229l.a[]) this.f.clone();
    }

    public C1229l(int i, int i2, java.io.InputStream inputStream) throws java.io.IOException {
        super(i, i2);
        java.util.logging.Logger logger = k;
        if (logger.isLoggable(java.util.logging.Level.FINEST)) {
            logger.finest("SosSegment marker_length: " + i2);
        }
        int iR = b30.C0522d.r("number_of_components_in_scan", inputStream, "Not a Valid JPEG File");
        this.e = iR;
        this.f = new o30.C1229l.a[iR];
        for (int i3 = 0; i3 < this.e; i3++) {
            byte bR = b30.C0522d.r("scanComponentSelector", inputStream, "Not a Valid JPEG File");
            byte bR2 = b30.C0522d.r("acDcEntropyCodingTableSelector", inputStream, "Not a Valid JPEG File");
            this.f[i3] = new o30.C1229l.a(bR, (bR2 >> 4) & 15, bR2 & 15);
        }
        this.g = b30.C0522d.r("start_of_spectral_selection", inputStream, "Not a Valid JPEG File");
        this.h = b30.C0522d.r("end_of_spectral_selection", inputStream, "Not a Valid JPEG File");
        byte bR3 = b30.C0522d.r("successive_approximation_bit_position", inputStream, "Not a Valid JPEG File");
        this.i = (bR3 >> 4) & 15;
        this.j = bR3 & 15;
    }
}
