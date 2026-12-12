package x60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a {
    public static final R60.c l = R60.e.l(x60.a.class);
    public static final boolean m;
    public final x60.a.C0188a a;
    public final int[] b;
    public final byte[] c;
    public long d;
    public boolean e;
    public boolean f;
    public final int[] g;
    public final x60.a.C0188a h;
    public final x60.a.C0188a i;
    public final x60.a.C0188a j;
    public final x60.a.C0188a k;

    /* renamed from: x60.a$a, reason: collision with other inner class name */
    public static final class C0188a {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;

        public C0188a() {
        }

        public final void a() {
            b(1732584193, -271733879, -1732584194, 271733878, -1009589776);
        }

        public final void b(int i, int i2, int i3, int i4, int i5) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
        }

        public e60.M c() {
            return new e60.M(this.a, this.b, this.c, this.d, this.e);
        }

        public /* synthetic */ C0188a(x60.a.C0188a c0188a) {
            this();
        }
    }

    static {
        java.lang.String strM = v60.g0.i().m("org.eclipse.jgit.util.sha1.detectCollision");
        m = strM != null ? java.lang.Boolean.parseBoolean(strM) : true;
    }

    public a() {
        x60.a.C0188a c0188a = null;
        x60.a.C0188a c0188a2 = new x60.a.C0188a(c0188a);
        this.a = c0188a2;
        this.b = new int[80];
        this.c = new byte[64];
        this.e = m;
        this.g = new int[80];
        this.h = new x60.a.C0188a(c0188a);
        this.i = new x60.a.C0188a(c0188a);
        this.j = new x60.a.C0188a(c0188a);
        this.k = new x60.a.C0188a(c0188a);
        c0188a2.a();
    }

    public static boolean e(x60.a.C0188a c0188a, x60.a.C0188a c0188a2) {
        return c0188a.a == c0188a2.a && c0188a.b == c0188a2.b && c0188a.c == c0188a2.c && c0188a.d == c0188a2.d && c0188a.e == c0188a2.e;
    }

    public static x60.a i() {
        return new x60.a();
    }

    public static int l(int i, int i2, int i3, int i4, int i5) {
        return java.lang.Integer.rotateLeft(i, 5) + (((~i2) & i4) | (i3 & i2)) + 1518500249 + i5;
    }

    public static int m(int i, int i2, int i3, int i4, int i5) {
        return java.lang.Integer.rotateLeft(i, 5) + ((i2 ^ i3) ^ i4) + 1859775393 + i5;
    }

    public static int n(int i, int i2, int i3, int i4, int i5) {
        return ((java.lang.Integer.rotateLeft(i, 5) + ((i2 & (i3 | i4)) | (i3 & i4))) - 1894007588) + i5;
    }

    public static int o(int i, int i2, int i3, int i4, int i5) {
        return ((java.lang.Integer.rotateLeft(i, 5) + ((i2 ^ i3) ^ i4)) - 899497514) + i5;
    }

    public final void a() {
        x60.a.C0188a c0188a = this.a;
        int i = c0188a.a;
        int i2 = c0188a.b;
        int i3 = c0188a.c;
        int i4 = c0188a.d;
        int iL = c0188a.e + l(i, i2, i3, i4, this.b[0]);
        int iRotateLeft = java.lang.Integer.rotateLeft(i2, 30);
        int iL2 = i4 + l(iL, i, iRotateLeft, i3, this.b[1]);
        int iRotateLeft2 = java.lang.Integer.rotateLeft(i, 30);
        int iL3 = i3 + l(iL2, iL, iRotateLeft2, iRotateLeft, this.b[2]);
        int iRotateLeft3 = java.lang.Integer.rotateLeft(iL, 30);
        int iL4 = iRotateLeft + l(iL3, iL2, iRotateLeft3, iRotateLeft2, this.b[3]);
        int iRotateLeft4 = java.lang.Integer.rotateLeft(iL2, 30);
        int iL5 = iRotateLeft2 + l(iL4, iL3, iRotateLeft4, iRotateLeft3, this.b[4]);
        int iRotateLeft5 = java.lang.Integer.rotateLeft(iL3, 30);
        int iL6 = iRotateLeft3 + l(iL5, iL4, iRotateLeft5, iRotateLeft4, this.b[5]);
        int iRotateLeft6 = java.lang.Integer.rotateLeft(iL4, 30);
        int iL7 = iRotateLeft4 + l(iL6, iL5, iRotateLeft6, iRotateLeft5, this.b[6]);
        int iRotateLeft7 = java.lang.Integer.rotateLeft(iL5, 30);
        int iL8 = iRotateLeft5 + l(iL7, iL6, iRotateLeft7, iRotateLeft6, this.b[7]);
        int iRotateLeft8 = java.lang.Integer.rotateLeft(iL6, 30);
        int iL9 = iRotateLeft6 + l(iL8, iL7, iRotateLeft8, iRotateLeft7, this.b[8]);
        int iRotateLeft9 = java.lang.Integer.rotateLeft(iL7, 30);
        int iL10 = iRotateLeft7 + l(iL9, iL8, iRotateLeft9, iRotateLeft8, this.b[9]);
        int iRotateLeft10 = java.lang.Integer.rotateLeft(iL8, 30);
        int iL11 = iRotateLeft8 + l(iL10, iL9, iRotateLeft10, iRotateLeft9, this.b[10]);
        int iRotateLeft11 = java.lang.Integer.rotateLeft(iL9, 30);
        int iL12 = iRotateLeft9 + l(iL11, iL10, iRotateLeft11, iRotateLeft10, this.b[11]);
        int iRotateLeft12 = java.lang.Integer.rotateLeft(iL10, 30);
        int iL13 = iRotateLeft10 + l(iL12, iL11, iRotateLeft12, iRotateLeft11, this.b[12]);
        int iRotateLeft13 = java.lang.Integer.rotateLeft(iL11, 30);
        int iL14 = iRotateLeft11 + l(iL13, iL12, iRotateLeft13, iRotateLeft12, this.b[13]);
        int iRotateLeft14 = java.lang.Integer.rotateLeft(iL12, 30);
        int iL15 = iRotateLeft12 + l(iL14, iL13, iRotateLeft14, iRotateLeft13, this.b[14]);
        int iRotateLeft15 = java.lang.Integer.rotateLeft(iL13, 30);
        int iL16 = iRotateLeft13 + l(iL15, iL14, iRotateLeft15, iRotateLeft14, this.b[15]);
        int iRotateLeft16 = java.lang.Integer.rotateLeft(iL14, 30);
        int iL17 = iRotateLeft14 + l(iL16, iL15, iRotateLeft16, iRotateLeft15, this.b[16]);
        int iRotateLeft17 = java.lang.Integer.rotateLeft(iL15, 30);
        int iL18 = iRotateLeft15 + l(iL17, iL16, iRotateLeft17, iRotateLeft16, this.b[17]);
        int iRotateLeft18 = java.lang.Integer.rotateLeft(iL16, 30);
        int iL19 = iRotateLeft16 + l(iL18, iL17, iRotateLeft18, iRotateLeft17, this.b[18]);
        int iRotateLeft19 = java.lang.Integer.rotateLeft(iL17, 30);
        int iL20 = iRotateLeft17 + l(iL19, iL18, iRotateLeft19, iRotateLeft18, this.b[19]);
        int iRotateLeft20 = java.lang.Integer.rotateLeft(iL18, 30);
        int iM = iRotateLeft18 + m(iL20, iL19, iRotateLeft20, iRotateLeft19, this.b[20]);
        int iRotateLeft21 = java.lang.Integer.rotateLeft(iL19, 30);
        int iM2 = iRotateLeft19 + m(iM, iL20, iRotateLeft21, iRotateLeft20, this.b[21]);
        int iRotateLeft22 = java.lang.Integer.rotateLeft(iL20, 30);
        int iM3 = iRotateLeft20 + m(iM2, iM, iRotateLeft22, iRotateLeft21, this.b[22]);
        int iRotateLeft23 = java.lang.Integer.rotateLeft(iM, 30);
        int iM4 = iRotateLeft21 + m(iM3, iM2, iRotateLeft23, iRotateLeft22, this.b[23]);
        int iRotateLeft24 = java.lang.Integer.rotateLeft(iM2, 30);
        int iM5 = iRotateLeft22 + m(iM4, iM3, iRotateLeft24, iRotateLeft23, this.b[24]);
        int iRotateLeft25 = java.lang.Integer.rotateLeft(iM3, 30);
        int iM6 = iRotateLeft23 + m(iM5, iM4, iRotateLeft25, iRotateLeft24, this.b[25]);
        int iRotateLeft26 = java.lang.Integer.rotateLeft(iM4, 30);
        int iM7 = iRotateLeft24 + m(iM6, iM5, iRotateLeft26, iRotateLeft25, this.b[26]);
        int iRotateLeft27 = java.lang.Integer.rotateLeft(iM5, 30);
        int iM8 = iRotateLeft25 + m(iM7, iM6, iRotateLeft27, iRotateLeft26, this.b[27]);
        int iRotateLeft28 = java.lang.Integer.rotateLeft(iM6, 30);
        int iM9 = iRotateLeft26 + m(iM8, iM7, iRotateLeft28, iRotateLeft27, this.b[28]);
        int iRotateLeft29 = java.lang.Integer.rotateLeft(iM7, 30);
        int iM10 = iRotateLeft27 + m(iM9, iM8, iRotateLeft29, iRotateLeft28, this.b[29]);
        int iRotateLeft30 = java.lang.Integer.rotateLeft(iM8, 30);
        int iM11 = iRotateLeft28 + m(iM10, iM9, iRotateLeft30, iRotateLeft29, this.b[30]);
        int iRotateLeft31 = java.lang.Integer.rotateLeft(iM9, 30);
        int iM12 = iRotateLeft29 + m(iM11, iM10, iRotateLeft31, iRotateLeft30, this.b[31]);
        int iRotateLeft32 = java.lang.Integer.rotateLeft(iM10, 30);
        int iM13 = iRotateLeft30 + m(iM12, iM11, iRotateLeft32, iRotateLeft31, this.b[32]);
        int iRotateLeft33 = java.lang.Integer.rotateLeft(iM11, 30);
        int iM14 = iRotateLeft31 + m(iM13, iM12, iRotateLeft33, iRotateLeft32, this.b[33]);
        int iRotateLeft34 = java.lang.Integer.rotateLeft(iM12, 30);
        int iM15 = iRotateLeft32 + m(iM14, iM13, iRotateLeft34, iRotateLeft33, this.b[34]);
        int iRotateLeft35 = java.lang.Integer.rotateLeft(iM13, 30);
        int iM16 = iRotateLeft33 + m(iM15, iM14, iRotateLeft35, iRotateLeft34, this.b[35]);
        int iRotateLeft36 = java.lang.Integer.rotateLeft(iM14, 30);
        int iM17 = iRotateLeft34 + m(iM16, iM15, iRotateLeft36, iRotateLeft35, this.b[36]);
        int iRotateLeft37 = java.lang.Integer.rotateLeft(iM15, 30);
        int iM18 = iRotateLeft35 + m(iM17, iM16, iRotateLeft37, iRotateLeft36, this.b[37]);
        int iRotateLeft38 = java.lang.Integer.rotateLeft(iM16, 30);
        int iM19 = iRotateLeft36 + m(iM18, iM17, iRotateLeft38, iRotateLeft37, this.b[38]);
        int iRotateLeft39 = java.lang.Integer.rotateLeft(iM17, 30);
        int iM20 = iRotateLeft37 + m(iM19, iM18, iRotateLeft39, iRotateLeft38, this.b[39]);
        int iRotateLeft40 = java.lang.Integer.rotateLeft(iM18, 30);
        int iN = iRotateLeft38 + n(iM20, iM19, iRotateLeft40, iRotateLeft39, this.b[40]);
        int iRotateLeft41 = java.lang.Integer.rotateLeft(iM19, 30);
        int iN2 = iRotateLeft39 + n(iN, iM20, iRotateLeft41, iRotateLeft40, this.b[41]);
        int iRotateLeft42 = java.lang.Integer.rotateLeft(iM20, 30);
        int iN3 = iRotateLeft40 + n(iN2, iN, iRotateLeft42, iRotateLeft41, this.b[42]);
        int iRotateLeft43 = java.lang.Integer.rotateLeft(iN, 30);
        int iN4 = iRotateLeft41 + n(iN3, iN2, iRotateLeft43, iRotateLeft42, this.b[43]);
        int iRotateLeft44 = java.lang.Integer.rotateLeft(iN2, 30);
        int iN5 = iRotateLeft42 + n(iN4, iN3, iRotateLeft44, iRotateLeft43, this.b[44]);
        int iRotateLeft45 = java.lang.Integer.rotateLeft(iN3, 30);
        int iN6 = iRotateLeft43 + n(iN5, iN4, iRotateLeft45, iRotateLeft44, this.b[45]);
        int iRotateLeft46 = java.lang.Integer.rotateLeft(iN4, 30);
        int iN7 = iRotateLeft44 + n(iN6, iN5, iRotateLeft46, iRotateLeft45, this.b[46]);
        int iRotateLeft47 = java.lang.Integer.rotateLeft(iN5, 30);
        int iN8 = iRotateLeft45 + n(iN7, iN6, iRotateLeft47, iRotateLeft46, this.b[47]);
        int iRotateLeft48 = java.lang.Integer.rotateLeft(iN6, 30);
        int iN9 = iRotateLeft46 + n(iN8, iN7, iRotateLeft48, iRotateLeft47, this.b[48]);
        int iRotateLeft49 = java.lang.Integer.rotateLeft(iN7, 30);
        int iN10 = iRotateLeft47 + n(iN9, iN8, iRotateLeft49, iRotateLeft48, this.b[49]);
        int iRotateLeft50 = java.lang.Integer.rotateLeft(iN8, 30);
        int iN11 = iRotateLeft48 + n(iN10, iN9, iRotateLeft50, iRotateLeft49, this.b[50]);
        int iRotateLeft51 = java.lang.Integer.rotateLeft(iN9, 30);
        int iN12 = iRotateLeft49 + n(iN11, iN10, iRotateLeft51, iRotateLeft50, this.b[51]);
        int iRotateLeft52 = java.lang.Integer.rotateLeft(iN10, 30);
        int iN13 = iRotateLeft50 + n(iN12, iN11, iRotateLeft52, iRotateLeft51, this.b[52]);
        int iRotateLeft53 = java.lang.Integer.rotateLeft(iN11, 30);
        int iN14 = iRotateLeft51 + n(iN13, iN12, iRotateLeft53, iRotateLeft52, this.b[53]);
        int iRotateLeft54 = java.lang.Integer.rotateLeft(iN12, 30);
        int iN15 = iRotateLeft52 + n(iN14, iN13, iRotateLeft54, iRotateLeft53, this.b[54]);
        int iRotateLeft55 = java.lang.Integer.rotateLeft(iN13, 30);
        int iN16 = iRotateLeft53 + n(iN15, iN14, iRotateLeft55, iRotateLeft54, this.b[55]);
        int iRotateLeft56 = java.lang.Integer.rotateLeft(iN14, 30);
        int iN17 = iRotateLeft54 + n(iN16, iN15, iRotateLeft56, iRotateLeft55, this.b[56]);
        int iRotateLeft57 = java.lang.Integer.rotateLeft(iN15, 30);
        int iN18 = iRotateLeft55 + n(iN17, iN16, iRotateLeft57, iRotateLeft56, this.b[57]);
        int iRotateLeft58 = java.lang.Integer.rotateLeft(iN16, 30);
        this.h.b(iRotateLeft57, iRotateLeft56, iN18, iN17, iRotateLeft58);
        int iN19 = iRotateLeft56 + n(iN18, iN17, iRotateLeft58, iRotateLeft57, this.b[58]);
        int iRotateLeft59 = java.lang.Integer.rotateLeft(iN17, 30);
        int iN20 = iRotateLeft57 + n(iN19, iN18, iRotateLeft59, iRotateLeft58, this.b[59]);
        int iRotateLeft60 = java.lang.Integer.rotateLeft(iN18, 30);
        int iO = iRotateLeft58 + o(iN20, iN19, iRotateLeft60, iRotateLeft59, this.b[60]);
        int iRotateLeft61 = java.lang.Integer.rotateLeft(iN19, 30);
        int iO2 = iRotateLeft59 + o(iO, iN20, iRotateLeft61, iRotateLeft60, this.b[61]);
        int iRotateLeft62 = java.lang.Integer.rotateLeft(iN20, 30);
        int iO3 = iRotateLeft60 + o(iO2, iO, iRotateLeft62, iRotateLeft61, this.b[62]);
        int iRotateLeft63 = java.lang.Integer.rotateLeft(iO, 30);
        int iO4 = iRotateLeft61 + o(iO3, iO2, iRotateLeft63, iRotateLeft62, this.b[63]);
        int iRotateLeft64 = java.lang.Integer.rotateLeft(iO2, 30);
        int iO5 = iRotateLeft62 + o(iO4, iO3, iRotateLeft64, iRotateLeft63, this.b[64]);
        int iRotateLeft65 = java.lang.Integer.rotateLeft(iO3, 30);
        this.i.b(iO5, iO4, iRotateLeft65, iRotateLeft64, iRotateLeft63);
        int iO6 = iRotateLeft63 + o(iO5, iO4, iRotateLeft65, iRotateLeft64, this.b[65]);
        int iRotateLeft66 = java.lang.Integer.rotateLeft(iO4, 30);
        int iO7 = iRotateLeft64 + o(iO6, iO5, iRotateLeft66, iRotateLeft65, this.b[66]);
        int iRotateLeft67 = java.lang.Integer.rotateLeft(iO5, 30);
        int iO8 = iRotateLeft65 + o(iO7, iO6, iRotateLeft67, iRotateLeft66, this.b[67]);
        int iRotateLeft68 = java.lang.Integer.rotateLeft(iO6, 30);
        int iO9 = iRotateLeft66 + o(iO8, iO7, iRotateLeft68, iRotateLeft67, this.b[68]);
        int iRotateLeft69 = java.lang.Integer.rotateLeft(iO7, 30);
        int iO10 = iRotateLeft67 + o(iO9, iO8, iRotateLeft69, iRotateLeft68, this.b[69]);
        int iRotateLeft70 = java.lang.Integer.rotateLeft(iO8, 30);
        int iO11 = iRotateLeft68 + o(iO10, iO9, iRotateLeft70, iRotateLeft69, this.b[70]);
        int iRotateLeft71 = java.lang.Integer.rotateLeft(iO9, 30);
        int iO12 = iRotateLeft69 + o(iO11, iO10, iRotateLeft71, iRotateLeft70, this.b[71]);
        int iRotateLeft72 = java.lang.Integer.rotateLeft(iO10, 30);
        int iO13 = iRotateLeft70 + o(iO12, iO11, iRotateLeft72, iRotateLeft71, this.b[72]);
        int iRotateLeft73 = java.lang.Integer.rotateLeft(iO11, 30);
        int iO14 = iRotateLeft71 + o(iO13, iO12, iRotateLeft73, iRotateLeft72, this.b[73]);
        int iRotateLeft74 = java.lang.Integer.rotateLeft(iO12, 30);
        int iO15 = iRotateLeft72 + o(iO14, iO13, iRotateLeft74, iRotateLeft73, this.b[74]);
        int iRotateLeft75 = java.lang.Integer.rotateLeft(iO13, 30);
        int iO16 = iRotateLeft73 + o(iO15, iO14, iRotateLeft75, iRotateLeft74, this.b[75]);
        int iRotateLeft76 = java.lang.Integer.rotateLeft(iO14, 30);
        int iO17 = iRotateLeft74 + o(iO16, iO15, iRotateLeft76, iRotateLeft75, this.b[76]);
        int iRotateLeft77 = java.lang.Integer.rotateLeft(iO15, 30);
        int iO18 = iRotateLeft75 + o(iO17, iO16, iRotateLeft77, iRotateLeft76, this.b[77]);
        int iRotateLeft78 = java.lang.Integer.rotateLeft(iO16, 30);
        int iO19 = iRotateLeft76 + o(iO18, iO17, iRotateLeft78, iRotateLeft77, this.b[78]);
        int iRotateLeft79 = java.lang.Integer.rotateLeft(iO17, 30);
        int iO20 = iRotateLeft77 + o(iO19, iO18, iRotateLeft79, iRotateLeft78, this.b[79]);
        int iRotateLeft80 = java.lang.Integer.rotateLeft(iO18, 30);
        x60.a.C0188a c0188a2 = this.a;
        c0188a2.b(c0188a2.a + iO20, c0188a2.b + iO19, c0188a2.c + iRotateLeft80, c0188a2.d + iRotateLeft79, c0188a2.e + iRotateLeft78);
    }

    public final void b(byte[] bArr, int i) {
        h(bArr, i);
        int iA = this.e ? x60.c.a(this.b) : 0;
        a();
        while (iA != 0) {
            int iNumberOfTrailingZeros = java.lang.Integer.numberOfTrailingZeros(java.lang.Integer.lowestOneBit(iA));
            x60.c.a aVar = x60.c.G[iNumberOfTrailingZeros];
            for (int i2 = 0; i2 < 80; i2++) {
                this.g[i2] = this.b[i2] ^ aVar.c[i2];
            }
            j(aVar.a);
            if (e(this.k, this.a)) {
                this.f = true;
                return;
            }
            iA &= ~(1 << iNumberOfTrailingZeros);
        }
    }

    public void c(e60.I i) throws x60.b {
        f();
        x60.a.C0188a c0188a = this.a;
        i.N0(c0188a.a, c0188a.b, c0188a.c, c0188a.d, c0188a.e);
    }

    public byte[] d() throws x60.b {
        f();
        byte[] bArr = new byte[20];
        v60.I.k(bArr, 0, this.a.a);
        v60.I.k(bArr, 4, this.a.b);
        v60.I.k(bArr, 8, this.a.c);
        v60.I.k(bArr, 12, this.a.d);
        v60.I.k(bArr, 16, this.a.e);
        return bArr;
    }

    public final void f() {
        int i = (int) (this.d & 63);
        if (i > 55) {
            byte[] bArr = this.c;
            bArr[i] = org.apache.commons.compress.archivers.zip.X.y;
            java.util.Arrays.fill(bArr, i + 1, 64, (byte) 0);
            b(this.c, 0);
            java.util.Arrays.fill(this.c, 0, 56, (byte) 0);
        } else {
            byte[] bArr2 = this.c;
            bArr2[i] = org.apache.commons.compress.archivers.zip.X.y;
            java.util.Arrays.fill(bArr2, i + 1, 56, (byte) 0);
        }
        v60.I.k(this.c, 56, (int) (this.d >>> 29));
        v60.I.k(this.c, 60, (int) (this.d << 3));
        b(this.c, 0);
        if (this.f) {
            e60.M mC = this.a.c();
            l.i(java.text.MessageFormat.format(P50.a.d().Na, mC.Q()));
            throw new x60.b(mC);
        }
    }

    public boolean g() {
        return this.f;
    }

    public final void h(byte[] bArr, int i) {
        int i2;
        int i3 = 0;
        while (true) {
            if (i3 >= 16) {
                break;
            }
            this.b[i3] = v60.I.c(bArr, (i3 << 2) + i);
            i3++;
        }
        for (i2 = 16; i2 < 80; i2++) {
            int[] iArr = this.b;
            iArr[i2] = java.lang.Integer.rotateLeft(((iArr[i2 - 3] ^ iArr[i2 - 8]) ^ iArr[i2 - 14]) ^ iArr[i2 - 16], 1);
        }
    }

    public final void j(int i) {
        x60.a.C0188a c0188a;
        if (i == 58) {
            c0188a = this.h;
        } else {
            if (i != 65) {
                throw new java.lang.IllegalStateException();
            }
            c0188a = this.i;
        }
        int iN = c0188a.a;
        int iN2 = c0188a.b;
        int iRotateRight = c0188a.c;
        int iRotateRight2 = c0188a.d;
        int iO = c0188a.e;
        if (i == 65) {
            int iRotateRight3 = java.lang.Integer.rotateRight(iRotateRight, 30);
            int iO2 = iN - o(iN2, iRotateRight3, iRotateRight2, iO, this.g[64]);
            int iRotateRight4 = java.lang.Integer.rotateRight(iRotateRight2, 30);
            int iO3 = iN2 - o(iRotateRight3, iRotateRight4, iO, iO2, this.g[63]);
            int iRotateRight5 = java.lang.Integer.rotateRight(iO, 30);
            int iO4 = iRotateRight3 - o(iRotateRight4, iRotateRight5, iO2, iO3, this.g[62]);
            int iRotateRight6 = java.lang.Integer.rotateRight(iO2, 30);
            int iO5 = iRotateRight4 - o(iRotateRight5, iRotateRight6, iO3, iO4, this.g[61]);
            int iRotateRight7 = java.lang.Integer.rotateRight(iO3, 30);
            iO = iRotateRight5 - o(iRotateRight6, iRotateRight7, iO4, iO5, this.g[60]);
            iRotateRight = java.lang.Integer.rotateRight(iO4, 30);
            iN = iRotateRight6 - n(iRotateRight7, iRotateRight, iO5, iO, this.g[59]);
            iRotateRight2 = java.lang.Integer.rotateRight(iO5, 30);
            iN2 = iRotateRight7 - n(iRotateRight, iRotateRight2, iO, iN, this.g[58]);
        }
        int iRotateRight8 = java.lang.Integer.rotateRight(iO, 30);
        int iN3 = iRotateRight - n(iRotateRight2, iRotateRight8, iN, iN2, this.g[57]);
        int iRotateRight9 = java.lang.Integer.rotateRight(iN, 30);
        int iN4 = iRotateRight2 - n(iRotateRight8, iRotateRight9, iN2, iN3, this.g[56]);
        int iRotateRight10 = java.lang.Integer.rotateRight(iN2, 30);
        int iN5 = iRotateRight8 - n(iRotateRight9, iRotateRight10, iN3, iN4, this.g[55]);
        int iRotateRight11 = java.lang.Integer.rotateRight(iN3, 30);
        int iN6 = iRotateRight9 - n(iRotateRight10, iRotateRight11, iN4, iN5, this.g[54]);
        int iRotateRight12 = java.lang.Integer.rotateRight(iN4, 30);
        int iN7 = iRotateRight10 - n(iRotateRight11, iRotateRight12, iN5, iN6, this.g[53]);
        int iRotateRight13 = java.lang.Integer.rotateRight(iN5, 30);
        int iN8 = iRotateRight11 - n(iRotateRight12, iRotateRight13, iN6, iN7, this.g[52]);
        int iRotateRight14 = java.lang.Integer.rotateRight(iN6, 30);
        int iN9 = iRotateRight12 - n(iRotateRight13, iRotateRight14, iN7, iN8, this.g[51]);
        int iRotateRight15 = java.lang.Integer.rotateRight(iN7, 30);
        int iN10 = iRotateRight13 - n(iRotateRight14, iRotateRight15, iN8, iN9, this.g[50]);
        int iRotateRight16 = java.lang.Integer.rotateRight(iN8, 30);
        int iN11 = iRotateRight14 - n(iRotateRight15, iRotateRight16, iN9, iN10, this.g[49]);
        int iRotateRight17 = java.lang.Integer.rotateRight(iN9, 30);
        int iN12 = iRotateRight15 - n(iRotateRight16, iRotateRight17, iN10, iN11, this.g[48]);
        int iRotateRight18 = java.lang.Integer.rotateRight(iN10, 30);
        int iN13 = iRotateRight16 - n(iRotateRight17, iRotateRight18, iN11, iN12, this.g[47]);
        int iRotateRight19 = java.lang.Integer.rotateRight(iN11, 30);
        int iN14 = iRotateRight17 - n(iRotateRight18, iRotateRight19, iN12, iN13, this.g[46]);
        int iRotateRight20 = java.lang.Integer.rotateRight(iN12, 30);
        int iN15 = iRotateRight18 - n(iRotateRight19, iRotateRight20, iN13, iN14, this.g[45]);
        int iRotateRight21 = java.lang.Integer.rotateRight(iN13, 30);
        int iN16 = iRotateRight19 - n(iRotateRight20, iRotateRight21, iN14, iN15, this.g[44]);
        int iRotateRight22 = java.lang.Integer.rotateRight(iN14, 30);
        int iN17 = iRotateRight20 - n(iRotateRight21, iRotateRight22, iN15, iN16, this.g[43]);
        int iRotateRight23 = java.lang.Integer.rotateRight(iN15, 30);
        int iN18 = iRotateRight21 - n(iRotateRight22, iRotateRight23, iN16, iN17, this.g[42]);
        int iRotateRight24 = java.lang.Integer.rotateRight(iN16, 30);
        int iN19 = iRotateRight22 - n(iRotateRight23, iRotateRight24, iN17, iN18, this.g[41]);
        int iRotateRight25 = java.lang.Integer.rotateRight(iN17, 30);
        int iN20 = iRotateRight23 - n(iRotateRight24, iRotateRight25, iN18, iN19, this.g[40]);
        int iRotateRight26 = java.lang.Integer.rotateRight(iN18, 30);
        int iM = iRotateRight24 - m(iRotateRight25, iRotateRight26, iN19, iN20, this.g[39]);
        int iRotateRight27 = java.lang.Integer.rotateRight(iN19, 30);
        int iM2 = iRotateRight25 - m(iRotateRight26, iRotateRight27, iN20, iM, this.g[38]);
        int iRotateRight28 = java.lang.Integer.rotateRight(iN20, 30);
        int iM3 = iRotateRight26 - m(iRotateRight27, iRotateRight28, iM, iM2, this.g[37]);
        int iRotateRight29 = java.lang.Integer.rotateRight(iM, 30);
        int iM4 = iRotateRight27 - m(iRotateRight28, iRotateRight29, iM2, iM3, this.g[36]);
        int iRotateRight30 = java.lang.Integer.rotateRight(iM2, 30);
        int iM5 = iRotateRight28 - m(iRotateRight29, iRotateRight30, iM3, iM4, this.g[35]);
        int iRotateRight31 = java.lang.Integer.rotateRight(iM3, 30);
        int iM6 = iRotateRight29 - m(iRotateRight30, iRotateRight31, iM4, iM5, this.g[34]);
        int iRotateRight32 = java.lang.Integer.rotateRight(iM4, 30);
        int iM7 = iRotateRight30 - m(iRotateRight31, iRotateRight32, iM5, iM6, this.g[33]);
        int iRotateRight33 = java.lang.Integer.rotateRight(iM5, 30);
        int iM8 = iRotateRight31 - m(iRotateRight32, iRotateRight33, iM6, iM7, this.g[32]);
        int iRotateRight34 = java.lang.Integer.rotateRight(iM6, 30);
        int iM9 = iRotateRight32 - m(iRotateRight33, iRotateRight34, iM7, iM8, this.g[31]);
        int iRotateRight35 = java.lang.Integer.rotateRight(iM7, 30);
        int iM10 = iRotateRight33 - m(iRotateRight34, iRotateRight35, iM8, iM9, this.g[30]);
        int iRotateRight36 = java.lang.Integer.rotateRight(iM8, 30);
        int iM11 = iRotateRight34 - m(iRotateRight35, iRotateRight36, iM9, iM10, this.g[29]);
        int iRotateRight37 = java.lang.Integer.rotateRight(iM9, 30);
        int iM12 = iRotateRight35 - m(iRotateRight36, iRotateRight37, iM10, iM11, this.g[28]);
        int iRotateRight38 = java.lang.Integer.rotateRight(iM10, 30);
        int iM13 = iRotateRight36 - m(iRotateRight37, iRotateRight38, iM11, iM12, this.g[27]);
        int iRotateRight39 = java.lang.Integer.rotateRight(iM11, 30);
        int iM14 = iRotateRight37 - m(iRotateRight38, iRotateRight39, iM12, iM13, this.g[26]);
        int iRotateRight40 = java.lang.Integer.rotateRight(iM12, 30);
        int iM15 = iRotateRight38 - m(iRotateRight39, iRotateRight40, iM13, iM14, this.g[25]);
        int iRotateRight41 = java.lang.Integer.rotateRight(iM13, 30);
        int iM16 = iRotateRight39 - m(iRotateRight40, iRotateRight41, iM14, iM15, this.g[24]);
        int iRotateRight42 = java.lang.Integer.rotateRight(iM14, 30);
        int iM17 = iRotateRight40 - m(iRotateRight41, iRotateRight42, iM15, iM16, this.g[23]);
        int iRotateRight43 = java.lang.Integer.rotateRight(iM15, 30);
        int iM18 = iRotateRight41 - m(iRotateRight42, iRotateRight43, iM16, iM17, this.g[22]);
        int iRotateRight44 = java.lang.Integer.rotateRight(iM16, 30);
        int iM19 = iRotateRight42 - m(iRotateRight43, iRotateRight44, iM17, iM18, this.g[21]);
        int iRotateRight45 = java.lang.Integer.rotateRight(iM17, 30);
        int iM20 = iRotateRight43 - m(iRotateRight44, iRotateRight45, iM18, iM19, this.g[20]);
        int iRotateRight46 = java.lang.Integer.rotateRight(iM18, 30);
        int iL = iRotateRight44 - l(iRotateRight45, iRotateRight46, iM19, iM20, this.g[19]);
        int iRotateRight47 = java.lang.Integer.rotateRight(iM19, 30);
        int iL2 = iRotateRight45 - l(iRotateRight46, iRotateRight47, iM20, iL, this.g[18]);
        int iRotateRight48 = java.lang.Integer.rotateRight(iM20, 30);
        int iL3 = iRotateRight46 - l(iRotateRight47, iRotateRight48, iL, iL2, this.g[17]);
        int iRotateRight49 = java.lang.Integer.rotateRight(iL, 30);
        int iL4 = iRotateRight47 - l(iRotateRight48, iRotateRight49, iL2, iL3, this.g[16]);
        int iRotateRight50 = java.lang.Integer.rotateRight(iL2, 30);
        int iL5 = iRotateRight48 - l(iRotateRight49, iRotateRight50, iL3, iL4, this.g[15]);
        int iRotateRight51 = java.lang.Integer.rotateRight(iL3, 30);
        int iL6 = iRotateRight49 - l(iRotateRight50, iRotateRight51, iL4, iL5, this.g[14]);
        int iRotateRight52 = java.lang.Integer.rotateRight(iL4, 30);
        int iL7 = iRotateRight50 - l(iRotateRight51, iRotateRight52, iL5, iL6, this.g[13]);
        int iRotateRight53 = java.lang.Integer.rotateRight(iL5, 30);
        int iL8 = iRotateRight51 - l(iRotateRight52, iRotateRight53, iL6, iL7, this.g[12]);
        int iRotateRight54 = java.lang.Integer.rotateRight(iL6, 30);
        int iL9 = iRotateRight52 - l(iRotateRight53, iRotateRight54, iL7, iL8, this.g[11]);
        int iRotateRight55 = java.lang.Integer.rotateRight(iL7, 30);
        int iL10 = iRotateRight53 - l(iRotateRight54, iRotateRight55, iL8, iL9, this.g[10]);
        int iRotateRight56 = java.lang.Integer.rotateRight(iL8, 30);
        int iL11 = iRotateRight54 - l(iRotateRight55, iRotateRight56, iL9, iL10, this.g[9]);
        int iRotateRight57 = java.lang.Integer.rotateRight(iL9, 30);
        int iL12 = iRotateRight55 - l(iRotateRight56, iRotateRight57, iL10, iL11, this.g[8]);
        int iRotateRight58 = java.lang.Integer.rotateRight(iL10, 30);
        int iL13 = iRotateRight56 - l(iRotateRight57, iRotateRight58, iL11, iL12, this.g[7]);
        int iRotateRight59 = java.lang.Integer.rotateRight(iL11, 30);
        int iL14 = iRotateRight57 - l(iRotateRight58, iRotateRight59, iL12, iL13, this.g[6]);
        int iRotateRight60 = java.lang.Integer.rotateRight(iL12, 30);
        int iL15 = iRotateRight58 - l(iRotateRight59, iRotateRight60, iL13, iL14, this.g[5]);
        int iRotateRight61 = java.lang.Integer.rotateRight(iL13, 30);
        int iL16 = iRotateRight59 - l(iRotateRight60, iRotateRight61, iL14, iL15, this.g[4]);
        int iRotateRight62 = java.lang.Integer.rotateRight(iL14, 30);
        int iL17 = iRotateRight60 - l(iRotateRight61, iRotateRight62, iL15, iL16, this.g[3]);
        int iRotateRight63 = java.lang.Integer.rotateRight(iL15, 30);
        int iL18 = iRotateRight61 - l(iRotateRight62, iRotateRight63, iL16, iL17, this.g[2]);
        int iRotateRight64 = java.lang.Integer.rotateRight(iL16, 30);
        int iL19 = iRotateRight62 - l(iRotateRight63, iRotateRight64, iL17, iL18, this.g[1]);
        int iRotateRight65 = java.lang.Integer.rotateRight(iL17, 30);
        this.j.b(iRotateRight64, iRotateRight65, iL18, iL19, iRotateRight63 - l(iRotateRight64, iRotateRight65, iL18, iL19, this.g[0]));
        int iO6 = c0188a.a;
        int iO7 = c0188a.b;
        int iRotateLeft = c0188a.c;
        int iRotateLeft2 = c0188a.d;
        int iRotateLeft3 = c0188a.e;
        if (i == 58) {
            int iN21 = iO7 + n(iRotateLeft, iRotateLeft2, iRotateLeft3, iO6, this.g[58]);
            int iRotateLeft4 = java.lang.Integer.rotateLeft(iRotateLeft2, 30);
            int iN22 = iO6 + n(iN21, iRotateLeft, iRotateLeft4, iRotateLeft3, this.g[59]);
            int iRotateLeft5 = java.lang.Integer.rotateLeft(iRotateLeft, 30);
            int iO8 = iRotateLeft3 + o(iN22, iN21, iRotateLeft5, iRotateLeft4, this.g[60]);
            int iRotateLeft6 = java.lang.Integer.rotateLeft(iN21, 30);
            int iO9 = iRotateLeft4 + o(iO8, iN22, iRotateLeft6, iRotateLeft5, this.g[61]);
            int iRotateLeft7 = java.lang.Integer.rotateLeft(iN22, 30);
            int iO10 = iRotateLeft5 + o(iO9, iO8, iRotateLeft7, iRotateLeft6, this.g[62]);
            iRotateLeft3 = java.lang.Integer.rotateLeft(iO8, 30);
            iO7 = iRotateLeft6 + o(iO10, iO9, iRotateLeft3, iRotateLeft7, this.g[63]);
            iRotateLeft2 = java.lang.Integer.rotateLeft(iO9, 30);
            iO6 = iRotateLeft7 + o(iO7, iO10, iRotateLeft2, iRotateLeft3, this.g[64]);
            iRotateLeft = java.lang.Integer.rotateLeft(iO10, 30);
        }
        int iO11 = iRotateLeft3 + o(iO6, iO7, iRotateLeft, iRotateLeft2, this.g[65]);
        int iRotateLeft8 = java.lang.Integer.rotateLeft(iO7, 30);
        int iO12 = iRotateLeft2 + o(iO11, iO6, iRotateLeft8, iRotateLeft, this.g[66]);
        int iRotateLeft9 = java.lang.Integer.rotateLeft(iO6, 30);
        int iO13 = iRotateLeft + o(iO12, iO11, iRotateLeft9, iRotateLeft8, this.g[67]);
        int iRotateLeft10 = java.lang.Integer.rotateLeft(iO11, 30);
        int iO14 = iRotateLeft8 + o(iO13, iO12, iRotateLeft10, iRotateLeft9, this.g[68]);
        int iRotateLeft11 = java.lang.Integer.rotateLeft(iO12, 30);
        int iO15 = iRotateLeft9 + o(iO14, iO13, iRotateLeft11, iRotateLeft10, this.g[69]);
        int iRotateLeft12 = java.lang.Integer.rotateLeft(iO13, 30);
        int iO16 = iRotateLeft10 + o(iO15, iO14, iRotateLeft12, iRotateLeft11, this.g[70]);
        int iRotateLeft13 = java.lang.Integer.rotateLeft(iO14, 30);
        int iO17 = iRotateLeft11 + o(iO16, iO15, iRotateLeft13, iRotateLeft12, this.g[71]);
        int iRotateLeft14 = java.lang.Integer.rotateLeft(iO15, 30);
        int iO18 = iRotateLeft12 + o(iO17, iO16, iRotateLeft14, iRotateLeft13, this.g[72]);
        int iRotateLeft15 = java.lang.Integer.rotateLeft(iO16, 30);
        int iO19 = iRotateLeft13 + o(iO18, iO17, iRotateLeft15, iRotateLeft14, this.g[73]);
        int iRotateLeft16 = java.lang.Integer.rotateLeft(iO17, 30);
        int iO20 = iRotateLeft14 + o(iO19, iO18, iRotateLeft16, iRotateLeft15, this.g[74]);
        int iRotateLeft17 = java.lang.Integer.rotateLeft(iO18, 30);
        int iO21 = iRotateLeft15 + o(iO20, iO19, iRotateLeft17, iRotateLeft16, this.g[75]);
        int iRotateLeft18 = java.lang.Integer.rotateLeft(iO19, 30);
        int iO22 = iRotateLeft16 + o(iO21, iO20, iRotateLeft18, iRotateLeft17, this.g[76]);
        int iRotateLeft19 = java.lang.Integer.rotateLeft(iO20, 30);
        int iO23 = iRotateLeft17 + o(iO22, iO21, iRotateLeft19, iRotateLeft18, this.g[77]);
        int iRotateLeft20 = java.lang.Integer.rotateLeft(iO21, 30);
        int iO24 = iRotateLeft18 + o(iO23, iO22, iRotateLeft20, iRotateLeft19, this.g[78]);
        int iRotateLeft21 = java.lang.Integer.rotateLeft(iO22, 30);
        int iO25 = iRotateLeft19 + o(iO24, iO23, iRotateLeft21, iRotateLeft20, this.g[79]);
        int iRotateLeft22 = java.lang.Integer.rotateLeft(iO23, 30);
        x60.a.C0188a c0188a2 = this.k;
        x60.a.C0188a c0188a3 = this.j;
        c0188a2.b(iO25 + c0188a3.a, c0188a3.b + iO24, c0188a3.c + iRotateLeft22, c0188a3.d + iRotateLeft21, c0188a3.e + iRotateLeft20);
    }

    public x60.a k() {
        this.a.a();
        this.d = 0L;
        this.f = false;
        return this;
    }

    public x60.a p(boolean z) {
        this.e = z;
        return this;
    }

    public e60.M q() throws x60.b {
        f();
        return this.a.c();
    }

    public void r(byte b) {
        long j = this.d;
        int i = (int) (63 & j);
        this.d = j + 1;
        byte[] bArr = this.c;
        bArr[i] = b;
        if (i == 63) {
            b(bArr, 0);
        }
    }

    public void s(byte[] bArr) {
        t(bArr, 0, bArr.length);
    }

    public void t(byte[] bArr, int i, int i2) {
        long j = this.d;
        int i3 = (int) (63 & j);
        this.d = j + i2;
        if (i3 > 0) {
            int iMin = java.lang.Math.min(64 - i3, i2);
            java.lang.System.arraycopy(bArr, i, this.c, i3, iMin);
            i += iMin;
            i2 -= iMin;
            if (i3 + iMin < 64) {
                return;
            } else {
                b(this.c, 0);
            }
        }
        while (i2 >= 64) {
            b(bArr, i);
            i += 64;
            i2 -= 64;
        }
        if (i2 > 0) {
            java.lang.System.arraycopy(bArr, i, this.c, 0, i2);
        }
    }
}
