package Z20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f {
    public static final java.util.logging.Logger s = java.util.logging.Logger.getLogger(Z20.f.class.getName());
    public final java.lang.String a;
    public final int b;
    public final java.util.List<java.lang.String> c;
    public final Z20.d d;
    public final java.lang.String e;
    public final int f;
    public final java.lang.String g;
    public final int h;
    public final int i;
    public final float j;
    public final int k;
    public final float l;
    public final int m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final Z20.f.a q;
    public final Z20.f.b r;

    public enum a {
        BW("Black and White"),
        GRAYSCALE("Grayscale"),
        RGB("RGB"),
        CMYK("CMYK"),
        YCbCr("YCbCr"),
        YCCK("YCCK"),
        YCC("YCC"),
        OTHER("Other"),
        UNKNOWN("Unknown");

        private final java.lang.String description;

        a(java.lang.String str) {
            this.description = str;
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
            return this.description;
        }
    }

    public enum b {
        UNKNOWN("Unknown"),
        NONE("None"),
        LZW("LZW"),
        PACKBITS("PackBits"),
        JPEG("JPEG"),
        RLE("RLE: Run-Length Encoding"),
        ADAPTIVE_RLE("Adaptive RLE"),
        PSD("Photoshop"),
        PNG_FILTER("PNG Filter"),
        CCITT_GROUP_3("CCITT Group 3 1-Dimensional Modified Huffman run-length encoding."),
        CCITT_GROUP_4("CCITT Group 4"),
        CCITT_1D("CCITT 1D");

        private final java.lang.String description;

        b(java.lang.String str) {
            this.description = str;
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
            return this.description;
        }
    }

    public f(java.lang.String str, int i, java.util.List<java.lang.String> list, Z20.d dVar, java.lang.String str2, int i2, java.lang.String str3, int i3, int i4, float f, int i5, float f2, int i6, boolean z, boolean z2, boolean z3, Z20.f.a aVar, Z20.f.b bVar) {
        this.a = str;
        this.b = i;
        this.c = list == null ? java.util.Collections.emptyList() : java.util.Collections.unmodifiableList(list);
        this.d = dVar;
        this.e = str2;
        this.f = i2;
        this.g = str3;
        this.h = i3;
        this.i = i4;
        this.j = f;
        this.k = i5;
        this.l = f2;
        this.m = i6;
        this.n = z;
        this.o = z2;
        this.p = z3;
        this.q = aVar;
        this.r = bVar;
    }

    public void a() {
        s.fine(toString());
    }

    public int b() {
        return this.b;
    }

    public Z20.f.a c() {
        return this.q;
    }

    public java.util.List<java.lang.String> d() {
        return new java.util.ArrayList(this.c);
    }

    public Z20.f.b e() {
        return this.r;
    }

    public Z20.d f() {
        return this.d;
    }

    public java.lang.String g() {
        return this.a;
    }

    public java.lang.String h() {
        return this.e;
    }

    public int i() {
        return this.f;
    }

    public java.lang.String j() {
        return this.g;
    }

    public int k() {
        return this.h;
    }

    public int l() {
        return this.i;
    }

    public float m() {
        return this.j;
    }

    public int n() {
        return this.k;
    }

    public float o() {
        return this.l;
    }

    public int p() {
        return this.m;
    }

    public boolean q() {
        return this.n;
    }

    public boolean r() {
        return this.o;
    }

    public void s(java.io.PrintWriter printWriter, java.lang.String str) {
        printWriter.println("Format Details: " + this.a);
        printWriter.println("Bits Per Pixel: " + this.b);
        printWriter.println("Comments: " + this.c.size());
        for (int i = 0; i < this.c.size(); i++) {
            printWriter.println(b60.C0535b.g + i + ": '" + this.c.get(i) + "'");
        }
        printWriter.println("Format: " + this.d.getName());
        printWriter.println("Format Name: " + this.e);
        printWriter.println("Compression Algorithm: " + this.r);
        printWriter.println("Height: " + this.f);
        printWriter.println("MimeType: " + this.g);
        printWriter.println("Number Of Images: " + this.h);
        printWriter.println("Physical Height Dpi: " + this.i);
        printWriter.println("Physical Height Inch: " + this.j);
        printWriter.println("Physical Width Dpi: " + this.k);
        printWriter.println("Physical Width Inch: " + this.l);
        printWriter.println("Width: " + this.m);
        printWriter.println("Is Progressive: " + this.n);
        printWriter.println("Is Transparent: " + this.o);
        printWriter.println("Color Type: " + this.q.toString());
        printWriter.println("Uses Palette: " + this.p);
        printWriter.flush();
    }

    public boolean t() {
        return this.p;
    }

    public java.lang.String toString() {
        try {
            java.io.StringWriter stringWriter = new java.io.StringWriter();
            java.io.PrintWriter printWriter = new java.io.PrintWriter(stringWriter);
            s(printWriter, "");
            printWriter.flush();
            return stringWriter.toString();
        } catch (java.lang.Exception unused) {
            return "Image Data: Error";
        }
    }
}
