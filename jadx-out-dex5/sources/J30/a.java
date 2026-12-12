package J30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a extends Z20.g<J30.b> {
    public static final java.lang.String d;
    public static final java.lang.String[] e;
    public static java.util.Map<java.lang.String, java.lang.Integer> f;
    public static final char[] g;

    public static class b {
        public int a;
        public boolean b;
        public int c;
        public boolean d;
        public int e;
        public boolean f;
        public int g;
        public boolean h;
        public int i;

        public b() {
            this.b = false;
            this.d = false;
            this.f = false;
            this.h = false;
        }

        public int a() {
            if (this.b) {
                return this.c;
            }
            if (this.d) {
                return this.e;
            }
            if (this.f) {
                return this.g;
            }
            if (this.h) {
                return this.i;
            }
            return 0;
        }
    }

    public static class c {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public int e;
        public int f;
        public final boolean g;
        public final java.util.Map<java.lang.Object, J30.a.b> h = new java.util.HashMap();

        public c(int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
            this.e = -1;
            this.f = -1;
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
            this.g = z;
        }

        public void a(java.io.PrintWriter printWriter) {
            printWriter.println("XpmHeader");
            printWriter.println("Width: " + this.a);
            printWriter.println("Height: " + this.b);
            printWriter.println("NumColors: " + this.c);
            printWriter.println("NumCharsPerPixel: " + this.d);
            if (this.e != -1 && this.f != -1) {
                printWriter.println("X hotspot: " + this.e);
                printWriter.println("Y hotspot: " + this.f);
            }
            printWriter.println("XpmExt: " + this.g);
        }
    }

    public static class d {
        public J30.a.c a;
        public b30.C0519a b;

        public d() {
        }
    }

    static {
        Z20.e eVar = Z20.e.XPM;
        d = eVar.getDefaultExtension();
        e = eVar.getExtensions();
        g = new char[]{' ', '.', 'X', 'o', 'O', '+', '@', '#', '$', '%', '&', '*', '=', Y30.f.h, v40.C1658g.b, f40.C0860a.d, '>', v40.C1658g.c, '<', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', 'q', 'w', 'e', 'r', 't', 'y', 'u', 'i', 'p', 'a', 's', 'd', 'f', 'g', 'h', 'j', 'k', 'l', 'z', 'x', 'c', 'v', 'b', 'n', 'm', 'M', 'N', 'B', 'V', 'C', 'Z', 'A', 'S', 'D', 'F', 'G', 'H', 'J', 'K', 'L', 'P', 'I', 'U', 'Y', 'T', 'R', 'E', 'W', 'Q', '!', '~', '^', '/', '(', ')', '_', '`', '\'', ']', '[', org.slf4j.helpers.i.a, org.slf4j.helpers.i.b, '|'};
    }

    public static void c1() throws Z20.h {
        synchronized (J30.a.class) {
            if (f != null) {
                return;
            }
            try {
                java.io.InputStream resourceAsStream = J30.a.class.getResourceAsStream("rgb.txt");
                if (resourceAsStream == null) {
                    throw new Z20.h("Couldn't find rgb.txt in our resources");
                }
                java.util.HashMap map = new java.util.HashMap();
                java.io.InputStreamReader inputStreamReader = new java.io.InputStreamReader(resourceAsStream, java.nio.charset.StandardCharsets.US_ASCII);
                try {
                    java.io.BufferedReader bufferedReader = new java.io.BufferedReader(inputStreamReader);
                    while (true) {
                        try {
                            java.lang.String line = bufferedReader.readLine();
                            if (line == null) {
                                bufferedReader.close();
                                inputStreamReader.close();
                                f = map;
                                return;
                            } else if (line.charAt(0) != '!') {
                                try {
                                    int i = java.lang.Integer.parseInt(line.substring(0, 3).trim());
                                    int i2 = java.lang.Integer.parseInt(line.substring(4, 7).trim());
                                    map.put(line.substring(11).trim().toLowerCase(java.util.Locale.ENGLISH), java.lang.Integer.valueOf((i << 16) | (-16777216) | (i2 << 8) | java.lang.Integer.parseInt(line.substring(8, 11).trim())));
                                } catch (java.lang.NumberFormatException e2) {
                                    throw new Z20.h("Couldn't parse color in rgb.txt", e2);
                                }
                            }
                        } finally {
                        }
                    }
                } catch (java.lang.Throwable th) {
                    try {
                        inputStreamReader.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (java.io.IOException e3) {
                throw new Z20.h("Could not parse rgb.txt", e3);
            }
        }
    }

    private java.lang.String l1() {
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

    @Override // Z20.g
    public java.lang.String S() {
        return d;
    }

    @Override // Z20.g
    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    public final java.awt.image.BufferedImage C(c30.AbstractC0542a abstractC0542a, J30.b bVar) throws Z20.h, java.io.IOException {
        J30.a.d dVarH1 = h1(abstractC0542a);
        return n1(dVarH1.a, dVarH1.b);
    }

    @Override // Z20.g
    /* renamed from: X0, reason: merged with bridge method [inline-methods] */
    public J30.b V() {
        return new J30.b();
    }

    @Override // Z20.g
    /* renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public byte[] l0(c30.AbstractC0542a abstractC0542a, J30.b bVar) throws Z20.h, java.io.IOException {
        return null;
    }

    @Override // Z20.g
    /* renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public Z20.f H0(c30.AbstractC0542a abstractC0542a, J30.b bVar) throws Z20.h, java.io.IOException {
        J30.a.c cVarM1 = m1(abstractC0542a);
        Z20.f.a aVar = Z20.f.a.BW;
        java.util.Iterator<java.util.Map.Entry<java.lang.Object, J30.a.b>> it = cVarM1.h.entrySet().iterator();
        boolean z = false;
        while (it.hasNext()) {
            J30.a.b value = it.next().getValue();
            if ((value.a() & (-16777216)) != -16777216) {
                z = true;
            }
            if (value.b) {
                aVar = Z20.f.a.RGB;
            } else if (aVar != Z20.f.a.RGB && (value.d || value.f)) {
                aVar = Z20.f.a.GRAYSCALE;
            }
        }
        return new Z20.f("XPM version 3", cVarM1.d * 8, new java.util.ArrayList(), Z20.e.XPM, "X PixMap", cVarM1.b, "image/x-xpixmap", 1, 0, 0.0f, 0, 0.0f, cVarM1.a, false, z, true, aVar, Z20.f.b.NONE);
    }

    @Override // Z20.g
    /* renamed from: a1, reason: merged with bridge method [inline-methods] */
    public java.awt.Dimension K0(c30.AbstractC0542a abstractC0542a, J30.b bVar) throws Z20.h, java.io.IOException {
        J30.a.c cVarM1 = m1(abstractC0542a);
        return new java.awt.Dimension(cVarM1.a, cVarM1.b);
    }

    @Override // Z20.g
    /* renamed from: b1, reason: merged with bridge method [inline-methods] */
    public b30.k Q0(c30.AbstractC0542a abstractC0542a, J30.b bVar) throws Z20.h, java.io.IOException {
        return null;
    }

    public final int d1(java.lang.String str) throws Z20.h, java.lang.NumberFormatException {
        if (str.charAt(0) != '#') {
            if (str.charAt(0) == '%') {
                throw new Z20.h("HSV colors are not implemented even in the XPM specification!");
            }
            if ("None".equals(str)) {
                return 0;
            }
            c1();
            java.lang.String lowerCase = str.toLowerCase(java.util.Locale.ENGLISH);
            if (f.containsKey(lowerCase)) {
                return f.get(lowerCase).intValue();
            }
            return 0;
        }
        java.lang.String strSubstring = str.substring(1);
        if (strSubstring.length() == 3) {
            int i = java.lang.Integer.parseInt(strSubstring.substring(0, 1), 16);
            int i2 = java.lang.Integer.parseInt(strSubstring.substring(1, 2), 16);
            return (java.lang.Integer.parseInt(strSubstring.substring(2, 3), 16) << 4) | (i << 20) | (-16777216) | (i2 << 12);
        }
        if (strSubstring.length() == 6) {
            return java.lang.Integer.parseInt(strSubstring, 16) | (-16777216);
        }
        if (strSubstring.length() == 9) {
            return java.lang.Integer.parseInt(strSubstring.substring(6, 7), 16) | (java.lang.Integer.parseInt(strSubstring.substring(0, 1), 16) << 16) | (-16777216) | (java.lang.Integer.parseInt(strSubstring.substring(3, 4), 16) << 8);
        }
        if (strSubstring.length() == 12) {
            return java.lang.Integer.parseInt(strSubstring.substring(8, 9), 16) | (java.lang.Integer.parseInt(strSubstring.substring(0, 1), 16) << 16) | (-16777216) | (java.lang.Integer.parseInt(strSubstring.substring(4, 5), 16) << 8);
        }
        if (strSubstring.length() != 24) {
            return 0;
        }
        return java.lang.Integer.parseInt(strSubstring.substring(16, 17), 16) | (java.lang.Integer.parseInt(strSubstring.substring(0, 1), 16) << 16) | (-16777216) | (java.lang.Integer.parseInt(strSubstring.substring(8, 9), 16) << 8);
    }

    public final boolean e1(b30.C0519a c0519a, java.lang.StringBuilder sb) throws Z20.h, java.io.IOException {
        java.lang.String strA;
        sb.setLength(0);
        java.lang.String strA2 = c0519a.a();
        if (strA2.charAt(0) != '\"') {
            throw new Z20.h("Parsing XPM file failed, no string found where expected");
        }
        b30.C0519a.d(sb, strA2);
        while (true) {
            strA = c0519a.a();
            if (strA.charAt(0) != '\"') {
                break;
            }
            b30.C0519a.d(sb, strA);
        }
        if (",".equals(strA)) {
            return true;
        }
        if ("}".equals(strA)) {
            return false;
        }
        throw new Z20.h("Parsing XPM file failed, no ',' or '}' found where expected");
    }

    public final void f1(J30.a.c cVar, b30.C0519a c0519a) throws Z20.h, java.io.IOException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i = 0; i < cVar.c; i++) {
            sb.setLength(0);
            if (!e1(c0519a, sb)) {
                throw new Z20.h("Parsing XPM file failed, file ended while reading palette");
            }
            java.lang.String strSubstring = sb.substring(0, cVar.d);
            java.lang.String[] strArrC = b30.C0519a.c(sb.substring(cVar.d));
            J30.a.b bVar = new J30.a.b();
            bVar.a = i;
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
            int i2 = Integer.MIN_VALUE;
            for (int i3 = 0; i3 < strArrC.length; i3++) {
                java.lang.String str = strArrC[i3];
                if ((i2 < i3 - 1 && "m".equals(str)) || "g4".equals(str) || "g".equals(str) || "c".equals(str) || org.chromium.net.AbstractC1305s.a.equals(str)) {
                    if (i2 >= 0) {
                        java.lang.String str2 = strArrC[i2];
                        java.lang.String string = sb2.toString();
                        sb2.setLength(0);
                        k1(bVar, str2, string);
                    }
                    i2 = i3;
                } else {
                    if (i2 < 0) {
                        break;
                    }
                    if (sb2.length() > 0) {
                        sb2.append(' ');
                    }
                    sb2.append(str);
                }
            }
            if (i2 >= 0 && sb2.length() > 0) {
                java.lang.String str3 = strArrC[i2];
                java.lang.String string2 = sb2.toString();
                sb2.setLength(0);
                k1(bVar, str3, string2);
            }
            cVar.h.put(strSubstring, bVar);
        }
    }

    public final J30.a.c g1(b30.C0519a c0519a) throws Z20.h, java.io.IOException, java.lang.NumberFormatException {
        if (!"static".equals(c0519a.a())) {
            throw new Z20.h("Parsing XPM file failed, no 'static' token");
        }
        if (!"char".equals(c0519a.a())) {
            throw new Z20.h("Parsing XPM file failed, no 'char' token");
        }
        if (!R60.h.X1.equals(c0519a.a())) {
            throw new Z20.h("Parsing XPM file failed, no '*' token");
        }
        java.lang.String strA = c0519a.a();
        if (strA == null) {
            throw new Z20.h("Parsing XPM file failed, no variable name");
        }
        if (strA.charAt(0) != '_' && !java.lang.Character.isLetter(strA.charAt(0))) {
            throw new Z20.h("Parsing XPM file failed, variable name doesn't start with letter or underscore");
        }
        for (int i = 0; i < strA.length(); i++) {
            char cCharAt = strA.charAt(i);
            if (!java.lang.Character.isLetterOrDigit(cCharAt) && cCharAt != '_') {
                throw new Z20.h("Parsing XPM file failed, variable name contains non-letter non-digit non-underscore");
            }
        }
        if (!"[".equals(c0519a.a())) {
            throw new Z20.h("Parsing XPM file failed, no '[' token");
        }
        if (!"]".equals(c0519a.a())) {
            throw new Z20.h("Parsing XPM file failed, no ']' token");
        }
        if (!"=".equals(c0519a.a())) {
            throw new Z20.h("Parsing XPM file failed, no '=' token");
        }
        if (!"{".equals(c0519a.a())) {
            throw new Z20.h("Parsing XPM file failed, no '{' token");
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (!e1(c0519a, sb)) {
            throw new Z20.h("Parsing XPM file failed, file too short");
        }
        J30.a.c cVarI1 = i1(sb.toString());
        f1(cVarI1, c0519a);
        return cVarI1;
    }

    @Override // Z20.g
    public java.lang.String getName() {
        return "X PixMap";
    }

    public final J30.a.d h1(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            java.io.ByteArrayOutputStream byteArrayOutputStreamB = b30.C0519a.b(inputStreamF, sb, null);
            if (!"XPM".equals(sb.toString().trim())) {
                throw new Z20.h("Parsing XPM file failed, signature isn't '/* XPM */'");
            }
            J30.a.d dVar = new J30.a.d();
            b30.C0519a c0519a = new b30.C0519a(new java.io.ByteArrayInputStream(byteArrayOutputStreamB.toByteArray()));
            dVar.b = c0519a;
            dVar.a = g1(c0519a);
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return dVar;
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

    public final J30.a.c i1(java.lang.String str) throws Z20.h, java.lang.NumberFormatException {
        int i;
        int i2;
        boolean z;
        java.lang.String[] strArrC = b30.C0519a.c(str);
        if (strArrC.length < 4 || strArrC.length > 7) {
            throw new Z20.h("Parsing XPM file failed, <Values> section has incorrect tokens");
        }
        try {
            int i3 = java.lang.Integer.parseInt(strArrC[0]);
            int i4 = java.lang.Integer.parseInt(strArrC[1]);
            int i5 = java.lang.Integer.parseInt(strArrC[2]);
            int i6 = java.lang.Integer.parseInt(strArrC[3]);
            if (strArrC.length >= 6) {
                i2 = java.lang.Integer.parseInt(strArrC[4]);
                i = java.lang.Integer.parseInt(strArrC[5]);
            } else {
                i = -1;
                i2 = -1;
            }
            if (strArrC.length != 5 && strArrC.length != 7) {
                z = false;
            } else {
                if (!"XPMEXT".equals(strArrC[strArrC.length - 1])) {
                    throw new Z20.h("Parsing XPM file failed, can't parse <Values> section XPMEXT");
                }
                z = true;
            }
            return new J30.a.c(i3, i4, i5, i6, i2, i, z);
        } catch (java.lang.NumberFormatException e2) {
            throw new Z20.h("Parsing XPM file failed, error parsing <Values> section", e2);
        }
    }

    public final java.lang.String j1(int i, int i2) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int length = 1;
        for (int i3 = 1; i3 < i2; i3++) {
            length *= g.length;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i / length;
            i -= i5 * length;
            char[] cArr = g;
            length /= cArr.length;
            sb.append(cArr[i5]);
        }
        return sb.toString();
    }

    public final void k1(J30.a.b bVar, java.lang.String str, java.lang.String str2) throws Z20.h {
        if ("m".equals(str)) {
            bVar.i = d1(str2);
            bVar.h = true;
            return;
        }
        if ("g4".equals(str)) {
            bVar.g = d1(str2);
            bVar.f = true;
            return;
        }
        if ("g".equals(str)) {
            bVar.e = d1(str2);
            bVar.d = true;
        } else if (org.chromium.net.AbstractC1305s.a.equals(str)) {
            bVar.c = d1(str2);
            bVar.b = true;
        } else if ("c".equals(str)) {
            bVar.c = d1(str2);
            bVar.b = true;
        }
    }

    public final J30.a.c m1(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        return h1(abstractC0542a).a;
    }

    public final java.awt.image.BufferedImage n1(J30.a.c cVar, b30.C0519a c0519a) throws Z20.h, java.io.IOException {
        java.awt.image.IndexColorModel directColorModel;
        java.awt.image.WritableRaster writableRasterCreatePackedRaster;
        char c2;
        if (cVar.h.size() <= 256) {
            int[] iArr = new int[cVar.h.size()];
            java.util.Iterator<java.util.Map.Entry<java.lang.Object, J30.a.b>> it = cVar.h.entrySet().iterator();
            while (it.hasNext()) {
                J30.a.b value = it.next().getValue();
                iArr[value.a] = value.a();
            }
            directColorModel = new java.awt.image.IndexColorModel(8, cVar.h.size(), iArr, 0, true, -1, 0);
            writableRasterCreatePackedRaster = java.awt.image.Raster.createInterleavedRaster(0, cVar.a, cVar.b, 1, (java.awt.Point) null);
            c2 = '\b';
        } else if (cVar.h.size() <= 65536) {
            int[] iArr2 = new int[cVar.h.size()];
            java.util.Iterator<java.util.Map.Entry<java.lang.Object, J30.a.b>> it2 = cVar.h.entrySet().iterator();
            while (it2.hasNext()) {
                J30.a.b value2 = it2.next().getValue();
                iArr2[value2.a] = value2.a();
            }
            directColorModel = new java.awt.image.IndexColorModel(16, cVar.h.size(), iArr2, 0, true, -1, 1);
            writableRasterCreatePackedRaster = java.awt.image.Raster.createInterleavedRaster(1, cVar.a, cVar.b, 1, (java.awt.Point) null);
            c2 = 16;
        } else {
            directColorModel = new java.awt.image.DirectColorModel(32, org.apache.commons.compress.archivers.zip.X.g, org.apache.commons.compress.archivers.zip.X.d, 255, -16777216);
            writableRasterCreatePackedRaster = java.awt.image.Raster.createPackedRaster(3, cVar.a, cVar.b, new int[]{org.apache.commons.compress.archivers.zip.X.g, org.apache.commons.compress.archivers.zip.X.d, 255, -16777216}, (java.awt.Point) null);
            c2 = ' ';
        }
        java.awt.image.BufferedImage bufferedImage = new java.awt.image.BufferedImage(directColorModel, writableRasterCreatePackedRaster, directColorModel.isAlphaPremultiplied(), new java.util.Properties());
        java.awt.image.DataBuffer dataBuffer = writableRasterCreatePackedRaster.getDataBuffer();
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        boolean zE1 = true;
        for (int i = 0; i < cVar.b; i++) {
            sb.setLength(0);
            zE1 = e1(c0519a, sb);
            if (i < cVar.b - 1 && !zE1) {
                throw new Z20.h("Parsing XPM file failed, insufficient image rows in file");
            }
            int i2 = cVar.a * i;
            int i3 = 0;
            while (i3 < cVar.a) {
                int i4 = cVar.d;
                int i5 = i3 + 1;
                java.lang.String strSubstring = sb.substring(i3 * i4, i4 * i5);
                J30.a.b bVar = cVar.h.get(strSubstring);
                if (bVar == null) {
                    throw new Z20.h("No palette entry was defined for " + strSubstring);
                }
                if (c2 <= 16) {
                    dataBuffer.setElem(i3 + i2, bVar.a);
                } else {
                    dataBuffer.setElem(i3 + i2, bVar.a());
                }
                i3 = i5;
            }
        }
        while (zE1) {
            sb.setLength(0);
            zE1 = e1(c0519a, sb);
        }
        if (";".equals(c0519a.a())) {
            return bufferedImage;
        }
        throw new Z20.h("Last token wasn't ';'");
    }

    public final java.lang.String o1(int i) {
        java.lang.String hexString = java.lang.Integer.toHexString(i);
        if (hexString.length() >= 6) {
            return "#" + hexString;
        }
        char[] cArr = new char[6 - hexString.length()];
        java.util.Arrays.fill(cArr, '0');
        return "#" + new java.lang.String(cArr) + hexString;
    }

    @Override // Z20.g
    /* renamed from: p1, reason: merged with bridge method [inline-methods] */
    public void V0(java.awt.image.BufferedImage bufferedImage, java.io.OutputStream outputStream, J30.b bVar) throws Z20.i, java.io.IOException {
        M30.o oVar = new M30.o();
        int i = 1;
        boolean zI = oVar.i(bufferedImage, 1);
        int length = g.length;
        M30.q qVarL = null;
        while (qVarL == null) {
            qVarL = oVar.l(bufferedImage, zI ? length - 1 : length);
            char[] cArr = g;
            int i2 = i + 1;
            long j = i2;
            if (cArr.length * length > 2147483647L) {
                throw new Z20.i("Xpm: Can't write images with more than Integer.MAX_VALUE colors.");
            }
            if (j > 2147483647L) {
                throw new Z20.i("Xpm: Can't write images with more than Integer.MAX_VALUE chars per pixel.");
            }
            if (qVarL == null) {
                length *= cArr.length;
                i = i2;
            }
        }
        int length2 = qVarL.length();
        if (zI) {
            length2++;
        }
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.US_ASCII;
        outputStream.write("/* XPM */\n".getBytes(charset));
        outputStream.write(("static char *" + l1() + "[] = {\n").getBytes(charset));
        outputStream.write((q20.g.g + bufferedImage.getWidth() + org.eclipse.jgit.transport.M.c + bufferedImage.getHeight() + org.eclipse.jgit.transport.M.c + length2 + org.eclipse.jgit.transport.M.c + i + "\",\n").getBytes(charset));
        int i3 = 0;
        while (i3 < length2) {
            outputStream.write((q20.g.g + j1(i3, i) + " c " + (i3 < qVarL.length() ? o1(qVarL.getEntry(i3)) : "None") + "\",\n").getBytes(java.nio.charset.StandardCharsets.US_ASCII));
            i3++;
        }
        java.lang.String str = "";
        int i4 = 0;
        while (i4 < bufferedImage.getHeight()) {
            java.nio.charset.Charset charset2 = java.nio.charset.StandardCharsets.US_ASCII;
            outputStream.write(str.getBytes(charset2));
            outputStream.write(q20.g.g.getBytes(charset2));
            for (int i5 = 0; i5 < bufferedImage.getWidth(); i5++) {
                int rgb = bufferedImage.getRGB(i5, i4);
                outputStream.write((((-16777216) & rgb) == 0 ? j1(qVarL.length(), i) : j1(qVarL.a(rgb & X50.r.q), i)).getBytes(java.nio.charset.StandardCharsets.US_ASCII));
            }
            outputStream.write(q20.g.g.getBytes(java.nio.charset.StandardCharsets.US_ASCII));
            i4++;
            str = ",\n";
        }
        outputStream.write("\n};\n".getBytes(java.nio.charset.StandardCharsets.US_ASCII));
    }

    @Override // Z20.g
    public boolean v(java.io.PrintWriter printWriter, c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        m1(abstractC0542a).a(printWriter);
        return true;
    }

    @Override // Z20.g
    public java.lang.String[] w() {
        return e;
    }

    @Override // Z20.g
    public Z20.d[] x() {
        return new Z20.d[]{Z20.e.XPM};
    }
}
