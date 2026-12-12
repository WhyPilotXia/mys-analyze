package I30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a extends Z20.g<I30.b> {
    public static final java.lang.String d;
    public static final java.lang.String[] e;

    public static class b {
        public final int a;
        public final int b;
        public int c;
        public int d;

        public b(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }

        public void a(java.io.PrintWriter printWriter) {
            printWriter.println("XbmHeader");
            printWriter.println("Width: " + this.a);
            printWriter.println("Height: " + this.b);
            if (this.c == -1 || this.d == -1) {
                return;
            }
            printWriter.println("X hot: " + this.c);
            printWriter.println("Y hot: " + this.d);
        }
    }

    public static class c {
        public I30.a.b a;
        public b30.C0519a b;

        public c() {
        }
    }

    static {
        Z20.e eVar = Z20.e.XBM;
        d = eVar.getDefaultExtension();
        e = eVar.getExtensions();
    }

    public static int c1(java.lang.String str) {
        if (!str.startsWith("0")) {
            return java.lang.Integer.parseInt(str);
        }
        if (str.length() >= 2) {
            return (str.charAt(1) == 'x' || str.charAt(1) == 'X') ? java.lang.Integer.parseInt(str.substring(2), 16) : java.lang.Integer.parseInt(str.substring(1), 8);
        }
        return 0;
    }

    public static java.lang.String e1() {
        java.util.UUID uuidRandomUUID = java.util.UUID.randomUUID();
        java.lang.StringBuilder sb = new java.lang.StringBuilder("a");
        long mostSignificantBits = uuidRandomUUID.getMostSignificantBits();
        for (int i = 56; i >= 0; i -= 8) {
            sb.append(java.lang.Integer.toHexString((int) (255 & (mostSignificantBits >> i))));
        }
        long leastSignificantBits = uuidRandomUUID.getLeastSignificantBits();
        for (int i2 = 56; i2 >= 0; i2 -= 8) {
            sb.append(java.lang.Integer.toHexString((int) ((leastSignificantBits >> i2) & 255)));
        }
        return sb.toString();
    }

    public static java.lang.String h1(int i) {
        java.lang.String hexString = java.lang.Integer.toHexString(i & 255);
        if (hexString.length() == 2) {
            return "0x" + hexString;
        }
        return "0x0" + hexString;
    }

    @Override // Z20.g
    public java.lang.String S() {
        return d;
    }

    @Override // Z20.g
    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    public final java.awt.image.BufferedImage C(c30.AbstractC0542a abstractC0542a, I30.b bVar) throws Z20.h, java.io.IOException {
        I30.a.c cVarD1 = d1(abstractC0542a);
        return g1(cVarD1.a, cVarD1.b);
    }

    @Override // Z20.g
    /* renamed from: X0, reason: merged with bridge method [inline-methods] */
    public I30.b V() {
        return new I30.b();
    }

    @Override // Z20.g
    /* renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public byte[] l0(c30.AbstractC0542a abstractC0542a, I30.b bVar) throws Z20.h, java.io.IOException {
        return null;
    }

    @Override // Z20.g
    /* renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public Z20.f H0(c30.AbstractC0542a abstractC0542a, I30.b bVar) throws Z20.h, java.io.IOException {
        I30.a.b bVarF1 = f1(abstractC0542a);
        return new Z20.f("XBM", 1, new java.util.ArrayList(), Z20.e.XBM, "X BitMap", bVarF1.b, "image/x-xbitmap", 1, 0, 0.0f, 0, 0.0f, bVarF1.a, false, false, false, Z20.f.a.BW, Z20.f.b.NONE);
    }

    @Override // Z20.g
    /* renamed from: a1, reason: merged with bridge method [inline-methods] */
    public java.awt.Dimension K0(c30.AbstractC0542a abstractC0542a, I30.b bVar) throws Z20.h, java.io.IOException {
        I30.a.b bVarF1 = f1(abstractC0542a);
        return new java.awt.Dimension(bVarF1.a, bVarF1.b);
    }

    @Override // Z20.g
    /* renamed from: b1, reason: merged with bridge method [inline-methods] */
    public b30.k Q0(c30.AbstractC0542a abstractC0542a, I30.b bVar) throws Z20.h, java.io.IOException {
        return null;
    }

    public final I30.a.c d1(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            java.util.HashMap map = new java.util.HashMap();
            java.io.ByteArrayOutputStream byteArrayOutputStreamB = b30.C0519a.b(inputStreamF, null, map);
            int iC1 = -1;
            int iC12 = -1;
            int iC13 = -1;
            int iC14 = -1;
            for (java.util.Map.Entry entry : map.entrySet()) {
                java.lang.String str = (java.lang.String) entry.getKey();
                if (str.endsWith("_width")) {
                    iC1 = c1((java.lang.String) entry.getValue());
                } else if (str.endsWith("_height")) {
                    iC12 = c1((java.lang.String) entry.getValue());
                } else if (str.endsWith("_x_hot")) {
                    iC13 = c1((java.lang.String) entry.getValue());
                } else if (str.endsWith("_y_hot")) {
                    iC14 = c1((java.lang.String) entry.getValue());
                }
            }
            if (iC1 == -1) {
                throw new Z20.h("width not found");
            }
            if (iC12 == -1) {
                throw new Z20.h("height not found");
            }
            I30.a.c cVar = new I30.a.c();
            cVar.b = new b30.C0519a(new java.io.ByteArrayInputStream(byteArrayOutputStreamB.toByteArray()));
            cVar.a = new I30.a.b(iC1, iC12, iC13, iC14);
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return cVar;
        } catch (java.lang.Throwable th) {
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final I30.a.b f1(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        return d1(abstractC0542a).a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.awt.image.BufferedImage g1(I30.a.b bVar, b30.C0519a c0519a) throws Z20.h, java.io.IOException {
        int i;
        int i2;
        int i3;
        java.lang.String strA;
        if (!"static".equals(c0519a.a())) {
            throw new Z20.h("Parsing XBM file failed, no 'static' token");
        }
        java.lang.String strA2 = c0519a.a();
        if (strA2 == null) {
            throw new Z20.h("Parsing XBM file failed, no 'unsigned' or 'char' or 'short' token");
        }
        if ("unsigned".equals(strA2)) {
            strA2 = c0519a.a();
        }
        if ("char".equals(strA2)) {
            i = 4;
            i2 = 8;
        } else {
            if (!"short".equals(strA2)) {
                throw new Z20.h("Parsing XBM file failed, no 'char' or 'short' token");
            }
            i = 6;
            i2 = 16;
        }
        java.lang.String strA3 = c0519a.a();
        if (strA3 == null) {
            throw new Z20.h("Parsing XBM file failed, no variable name");
        }
        if (strA3.charAt(0) != '_' && !java.lang.Character.isLetter(strA3.charAt(0))) {
            throw new Z20.h("Parsing XBM file failed, variable name doesn't start with letter or underscore");
        }
        for (int i4 = 0; i4 < strA3.length(); i4++) {
            char cCharAt = strA3.charAt(i4);
            if (!java.lang.Character.isLetterOrDigit(cCharAt) && cCharAt != '_') {
                throw new Z20.h("Parsing XBM file failed, variable name contains non-letter non-digit non-underscore");
            }
        }
        if (!"[".equals(c0519a.a())) {
            throw new Z20.h("Parsing XBM file failed, no '[' token");
        }
        if (!"]".equals(c0519a.a())) {
            throw new Z20.h("Parsing XBM file failed, no ']' token");
        }
        if (!"=".equals(c0519a.a())) {
            throw new Z20.h("Parsing XBM file failed, no '=' token");
        }
        if (!"{".equals(c0519a.a())) {
            throw new Z20.h("Parsing XBM file failed, no '{' token");
        }
        int i5 = ((bVar.a + 7) / 8) * bVar.b;
        byte[] bArr = new byte[i5];
        int i6 = 0;
        for (int i7 = 0; i7 < bVar.b; i7++) {
            for (int i8 = 0; i8 < bVar.a; i8 += i2) {
                java.lang.String strA4 = c0519a.a();
                if (strA4 == null || !strA4.startsWith("0x")) {
                    throw new Z20.h("Parsing XBM file failed, hex value missing");
                }
                if (strA4.length() > i) {
                    throw new Z20.h("Parsing XBM file failed, hex value too long");
                }
                int iReverse = java.lang.Integer.reverse(java.lang.Integer.parseInt(strA4.substring(2), 16)) >>> (32 - i2);
                if (i2 == 16) {
                    i3 = i6 + 1;
                    bArr[i6] = (byte) (iReverse >>> 8);
                    if (i8 + 8 < bVar.a) {
                        i6 += 2;
                        bArr[i3] = (byte) iReverse;
                    }
                    strA = c0519a.a();
                    if (strA != null) {
                        throw new Z20.h("Parsing XBM file failed, premature end of file");
                    }
                    if (!",".equals(strA) && (i6 < i5 || !"}".equals(strA))) {
                        throw new Z20.h("Parsing XBM file failed, punctuation error");
                    }
                } else {
                    i3 = i6 + 1;
                    bArr[i6] = (byte) iReverse;
                }
                i6 = i3;
                strA = c0519a.a();
                if (strA != null) {
                }
            }
        }
        java.awt.image.IndexColorModel indexColorModel = new java.awt.image.IndexColorModel(1, 2, new int[]{X50.r.q, 0}, 0, false, -1, 0);
        return new java.awt.image.BufferedImage(indexColorModel, java.awt.image.Raster.createPackedRaster(new java.awt.image.DataBufferByte(bArr, i5), bVar.a, bVar.b, 1, (java.awt.Point) null), indexColorModel.isAlphaPremultiplied(), new java.util.Properties());
    }

    @Override // Z20.g
    public java.lang.String getName() {
        return "X BitMap";
    }

    @Override // Z20.g
    /* renamed from: i1, reason: merged with bridge method [inline-methods] */
    public void V0(java.awt.image.BufferedImage bufferedImage, java.io.OutputStream outputStream, I30.b bVar) throws Z20.i, java.io.IOException {
        java.lang.String strE1 = e1();
        java.lang.String str = "#define " + strE1 + "_width " + bufferedImage.getWidth() + b60.C0535b.h;
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.US_ASCII;
        outputStream.write(str.getBytes(charset));
        outputStream.write(("#define " + strE1 + "_height " + bufferedImage.getHeight() + b60.C0535b.h).getBytes(charset));
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("static unsigned char ");
        sb.append(strE1);
        sb.append("_bits[] = {");
        outputStream.write(sb.toString().getBytes(charset));
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        java.lang.String str2 = "\n  ";
        for (int i4 = 0; i4 < bufferedImage.getHeight(); i4++) {
            for (int i5 = 0; i5 < bufferedImage.getWidth(); i5++) {
                int rgb = bufferedImage.getRGB(i5, i4);
                i |= (((((rgb >> 16) & 255) + ((rgb >> 8) & 255)) + (rgb & 255)) / 3 > 127 ? 0 : 1) << i2;
                i2++;
                if (i2 == 8) {
                    java.nio.charset.Charset charset2 = java.nio.charset.StandardCharsets.US_ASCII;
                    outputStream.write(str2.getBytes(charset2));
                    if (i3 == 12) {
                        outputStream.write("\n  ".getBytes(charset2));
                        i3 = 0;
                    }
                    outputStream.write(h1(i).getBytes(charset2));
                    i3++;
                    i = 0;
                    i2 = 0;
                    str2 = ",";
                }
            }
            if (i2 != 0) {
                java.nio.charset.Charset charset3 = java.nio.charset.StandardCharsets.US_ASCII;
                outputStream.write(str2.getBytes(charset3));
                if (i3 == 12) {
                    outputStream.write("\n  ".getBytes(charset3));
                    i3 = 0;
                }
                outputStream.write(h1(i).getBytes(charset3));
                i3++;
                i = 0;
                i2 = 0;
                str2 = ",";
            }
        }
        outputStream.write("\n};\n".getBytes(java.nio.charset.StandardCharsets.US_ASCII));
    }

    @Override // Z20.g
    public boolean v(java.io.PrintWriter printWriter, c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        f1(abstractC0542a).a(printWriter);
        return true;
    }

    @Override // Z20.g
    public java.lang.String[] w() {
        return e;
    }

    @Override // Z20.g
    public Z20.d[] x() {
        return new Z20.d[]{Z20.e.XBM};
    }
}
