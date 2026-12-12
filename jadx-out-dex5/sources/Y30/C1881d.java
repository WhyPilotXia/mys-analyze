package y30;

/* renamed from: y30.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1881d implements java.io.Closeable {
    public static final byte[] e = {35, 63, X50.r.e, 65, 68, 73, 65, 78, 67, 69};
    public static final java.util.regex.Pattern f = java.util.regex.Pattern.compile("-Y (\\d+) \\+X (\\d+)");
    public static final byte[] g = {2, 2};
    public final java.io.InputStream a;
    public b30.i b;
    public int c = -1;
    public int d = -1;

    public C1881d(c30.AbstractC0542a abstractC0542a) throws java.io.IOException {
        this.a = abstractC0542a.f();
    }

    public static void a(java.io.InputStream inputStream, byte[] bArr) throws Z20.h, java.io.IOException {
        int length = bArr.length;
        int i = 0;
        while (i < length) {
            int i2 = inputStream.read();
            if (i2 < 0) {
                throw new Z20.h("Error decompressing RGBE file");
            }
            if (i2 > 128) {
                int i3 = inputStream.read();
                int i4 = 0;
                while (i4 < (i2 & 127)) {
                    bArr[i] = (byte) i3;
                    i4++;
                    i++;
                }
            } else {
                int i5 = 0;
                while (i5 < i2) {
                    bArr[i] = (byte) inputStream.read();
                    i5++;
                    i++;
                }
            }
        }
    }

    public b30.k b() throws Z20.h, java.io.IOException {
        if (this.b == null) {
            e();
        }
        return this.b;
    }

    public float[][] c() throws Z20.h, java.io.IOException {
        int i;
        float[][] fArr;
        int height = getHeight();
        int width = getWidth();
        if (width >= 32768) {
            throw new Z20.h("Scan lines must be less than 32768 bytes long");
        }
        byte[] bArrJ = b30.g.j((short) width, java.nio.ByteOrder.BIG_ENDIAN);
        byte[] bArr = new byte[width * 4];
        int i2 = 0;
        int i3 = 3;
        float[][] fArr2 = (float[][]) java.lang.reflect.Array.newInstance((java.lang.Class<?>) java.lang.Float.TYPE, 3, width * height);
        int i4 = 0;
        while (i4 < height) {
            b30.C0522d.q(this.a, g, "Scan line " + i4 + " expected to start with 0x2 0x2");
            b30.C0522d.q(this.a, bArrJ, "Scan line " + i4 + " length expected");
            a(this.a, bArr);
            int i5 = i2;
            while (i5 < i3) {
                int i6 = i5 * width;
                int i7 = width * 3;
                int i8 = i2;
                while (i8 < width) {
                    int i9 = (i4 * width) + i8;
                    if ((bArr[i8 + i7] & v60.C1740a.b) == 0) {
                        fArr2[i5][i9] = 0.0f;
                        fArr = fArr2;
                        i = i4;
                    } else {
                        i = i4;
                        fArr = fArr2;
                        fArr[i5][i9] = ((bArr[i8 + i6] & v60.C1740a.b) + 0.5f) * ((float) java.lang.Math.pow(2.0d, r13 + org.chromium.net.M.M4));
                    }
                    i8++;
                    i4 = i;
                    fArr2 = fArr;
                }
                i5++;
                i2 = 0;
                i3 = 3;
            }
            i4++;
            i2 = 0;
            i3 = 3;
        }
        return fArr2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.a.close();
    }

    public final void d() throws Z20.h, java.io.IOException {
        b();
        java.lang.String strB = new y30.C1878a(this.a).b();
        java.util.regex.Matcher matcher = f.matcher(strB);
        if (matcher.matches()) {
            this.d = java.lang.Integer.parseInt(matcher.group(1));
            this.c = java.lang.Integer.parseInt(matcher.group(2));
        } else {
            throw new Z20.h("Invalid HDR resolution string. Only \"-Y N +X M\" is supported. Found \"" + strB + q20.g.g);
        }
    }

    public final void e() throws Z20.h, java.io.IOException {
        b30.C0522d.q(this.a, e, "Not a valid HDR: Incorrect Header");
        y30.C1878a c1878a = new y30.C1878a(this.a);
        if (!c1878a.b().isEmpty()) {
            throw new Z20.h("Not a valid HDR: Incorrect Header");
        }
        this.b = new b30.i();
        for (java.lang.String strB = c1878a.b(); !strB.isEmpty(); strB = c1878a.b()) {
            int iIndexOf = strB.indexOf(61);
            if (iIndexOf > 0) {
                java.lang.String strSubstring = strB.substring(0, iIndexOf);
                java.lang.String strSubstring2 = strB.substring(iIndexOf + 1);
                if ("FORMAT".equals(strSubstring2) && !"32-bit_rle_rgbe".equals(strSubstring2)) {
                    throw new Z20.h("Only 32-bit_rle_rgbe images are supported, trying to read " + strSubstring2);
                }
                this.b.c(strSubstring, strSubstring2);
            } else {
                this.b.c("<command>", strB);
            }
        }
    }

    public int getHeight() throws Z20.h, java.io.IOException {
        if (-1 == this.d) {
            d();
        }
        return this.d;
    }

    public int getWidth() throws Z20.h, java.io.IOException {
        if (-1 == this.c) {
            d();
        }
        return this.c;
    }
}
