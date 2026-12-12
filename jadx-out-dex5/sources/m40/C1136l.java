package m40;

/* renamed from: m40.l, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1136l implements m40.InterfaceC1134j {
    public static final int b = 1;
    public static final int c = 4;
    public static final int d = 16;
    public static final int e = 32;
    public static final int f = 128;
    public static final int g = 512;
    public static final int h = 4096;
    public static final int i = 8192;
    public static final int j = 32768;
    public static final int k = 524288;
    public static final int l = 33554432;
    public static final int m = 8388608;
    public static final int n = 536870912;
    public static final int o = 1073741824;
    public static final int p = Integer.MIN_VALUE;
    public static final java.security.SecureRandom q;
    public static final java.lang.String r = "ASCII";
    public static byte[] s;
    public java.lang.String a = "ASCII";

    /* renamed from: m40.l$b */
    public static class b {
        public byte[] a;
        public byte[] b;
        public java.security.MessageDigest c;

        public b(byte[] bArr) throws java.security.NoSuchAlgorithmException, m40.C1135k {
            try {
                java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("MD5");
                this.c = messageDigest;
                this.a = new byte[64];
                this.b = new byte[64];
                int length = bArr.length;
                if (length > 64) {
                    messageDigest.update(bArr);
                    bArr = this.c.digest();
                    length = bArr.length;
                }
                int i = 0;
                while (i < length) {
                    this.a[i] = (byte) (54 ^ bArr[i]);
                    this.b[i] = (byte) (92 ^ bArr[i]);
                    i++;
                }
                while (i < 64) {
                    this.a[i] = 54;
                    this.b[i] = 92;
                    i++;
                }
                this.c.reset();
                this.c.update(this.a);
            } catch (java.lang.Exception e) {
                throw new m40.C1135k("Error getting md5 message digest implementation: " + e.getMessage(), e);
            }
        }

        public byte[] a() {
            byte[] bArrDigest = this.c.digest();
            this.c.update(this.b);
            return this.c.digest(bArrDigest);
        }

        public void b(byte[] bArr) {
            this.c.update(bArr);
        }

        public void c(byte[] bArr, int i, int i2) {
            this.c.update(bArr, i, i2);
        }
    }

    /* renamed from: m40.l$c */
    public static class c {
        public int a = 1732584193;
        public int b = -271733879;
        public int c = -1732584194;
        public int d = 271733878;
        public long e = 0;
        public byte[] f = new byte[64];

        public byte[] a() {
            int i = (int) (this.e & 63);
            int i2 = i < 56 ? 56 - i : 120 - i;
            byte[] bArr = new byte[i2 + 8];
            bArr[0] = org.apache.commons.compress.archivers.zip.X.y;
            for (int i3 = 0; i3 < 8; i3++) {
                bArr[i2 + i3] = (byte) ((this.e * 8) >>> (i3 * 8));
            }
            f(bArr);
            byte[] bArr2 = new byte[16];
            m40.C1136l.V(bArr2, this.a, 0);
            m40.C1136l.V(bArr2, this.b, 4);
            m40.C1136l.V(bArr2, this.c, 8);
            m40.C1136l.V(bArr2, this.d, 12);
            return bArr2;
        }

        public void b() {
            int[] iArr = new int[16];
            for (int i = 0; i < 16; i++) {
                byte[] bArr = this.f;
                int i2 = i * 4;
                iArr[i] = (bArr[i2] & v60.C1740a.b) + ((bArr[i2 + 1] & v60.C1740a.b) << 8) + ((bArr[i2 + 2] & v60.C1740a.b) << 16) + ((bArr[i2 + 3] & v60.C1740a.b) << 24);
            }
            int i3 = this.a;
            int i4 = this.b;
            int i5 = this.c;
            int i6 = this.d;
            c(iArr);
            d(iArr);
            e(iArr);
            this.a += i3;
            this.b += i4;
            this.c += i5;
            this.d += i6;
        }

        public void c(int[] iArr) {
            int iS = m40.C1136l.S(this.a + m40.C1136l.c(this.b, this.c, this.d) + iArr[0], 3);
            this.a = iS;
            int iS2 = m40.C1136l.S(this.d + m40.C1136l.c(iS, this.b, this.c) + iArr[1], 7);
            this.d = iS2;
            int iS3 = m40.C1136l.S(this.c + m40.C1136l.c(iS2, this.a, this.b) + iArr[2], 11);
            this.c = iS3;
            int iS4 = m40.C1136l.S(this.b + m40.C1136l.c(iS3, this.d, this.a) + iArr[3], 19);
            this.b = iS4;
            int iS5 = m40.C1136l.S(this.a + m40.C1136l.c(iS4, this.c, this.d) + iArr[4], 3);
            this.a = iS5;
            int iS6 = m40.C1136l.S(this.d + m40.C1136l.c(iS5, this.b, this.c) + iArr[5], 7);
            this.d = iS6;
            int iS7 = m40.C1136l.S(this.c + m40.C1136l.c(iS6, this.a, this.b) + iArr[6], 11);
            this.c = iS7;
            int iS8 = m40.C1136l.S(this.b + m40.C1136l.c(iS7, this.d, this.a) + iArr[7], 19);
            this.b = iS8;
            int iS9 = m40.C1136l.S(this.a + m40.C1136l.c(iS8, this.c, this.d) + iArr[8], 3);
            this.a = iS9;
            int iS10 = m40.C1136l.S(this.d + m40.C1136l.c(iS9, this.b, this.c) + iArr[9], 7);
            this.d = iS10;
            int iS11 = m40.C1136l.S(this.c + m40.C1136l.c(iS10, this.a, this.b) + iArr[10], 11);
            this.c = iS11;
            int iS12 = m40.C1136l.S(this.b + m40.C1136l.c(iS11, this.d, this.a) + iArr[11], 19);
            this.b = iS12;
            int iS13 = m40.C1136l.S(this.a + m40.C1136l.c(iS12, this.c, this.d) + iArr[12], 3);
            this.a = iS13;
            int iS14 = m40.C1136l.S(this.d + m40.C1136l.c(iS13, this.b, this.c) + iArr[13], 7);
            this.d = iS14;
            int iS15 = m40.C1136l.S(this.c + m40.C1136l.c(iS14, this.a, this.b) + iArr[14], 11);
            this.c = iS15;
            this.b = m40.C1136l.S(this.b + m40.C1136l.c(iS15, this.d, this.a) + iArr[15], 19);
        }

        public void d(int[] iArr) {
            int iS = m40.C1136l.S(this.a + m40.C1136l.d(this.b, this.c, this.d) + iArr[0] + 1518500249, 3);
            this.a = iS;
            int iS2 = m40.C1136l.S(this.d + m40.C1136l.d(iS, this.b, this.c) + iArr[4] + 1518500249, 5);
            this.d = iS2;
            int iS3 = m40.C1136l.S(this.c + m40.C1136l.d(iS2, this.a, this.b) + iArr[8] + 1518500249, 9);
            this.c = iS3;
            int iS4 = m40.C1136l.S(this.b + m40.C1136l.d(iS3, this.d, this.a) + iArr[12] + 1518500249, 13);
            this.b = iS4;
            int iS5 = m40.C1136l.S(this.a + m40.C1136l.d(iS4, this.c, this.d) + iArr[1] + 1518500249, 3);
            this.a = iS5;
            int iS6 = m40.C1136l.S(this.d + m40.C1136l.d(iS5, this.b, this.c) + iArr[5] + 1518500249, 5);
            this.d = iS6;
            int iS7 = m40.C1136l.S(this.c + m40.C1136l.d(iS6, this.a, this.b) + iArr[9] + 1518500249, 9);
            this.c = iS7;
            int iS8 = m40.C1136l.S(this.b + m40.C1136l.d(iS7, this.d, this.a) + iArr[13] + 1518500249, 13);
            this.b = iS8;
            int iS9 = m40.C1136l.S(this.a + m40.C1136l.d(iS8, this.c, this.d) + iArr[2] + 1518500249, 3);
            this.a = iS9;
            int iS10 = m40.C1136l.S(this.d + m40.C1136l.d(iS9, this.b, this.c) + iArr[6] + 1518500249, 5);
            this.d = iS10;
            int iS11 = m40.C1136l.S(this.c + m40.C1136l.d(iS10, this.a, this.b) + iArr[10] + 1518500249, 9);
            this.c = iS11;
            int iS12 = m40.C1136l.S(this.b + m40.C1136l.d(iS11, this.d, this.a) + iArr[14] + 1518500249, 13);
            this.b = iS12;
            int iS13 = m40.C1136l.S(this.a + m40.C1136l.d(iS12, this.c, this.d) + iArr[3] + 1518500249, 3);
            this.a = iS13;
            int iS14 = m40.C1136l.S(this.d + m40.C1136l.d(iS13, this.b, this.c) + iArr[7] + 1518500249, 5);
            this.d = iS14;
            int iS15 = m40.C1136l.S(this.c + m40.C1136l.d(iS14, this.a, this.b) + iArr[11] + 1518500249, 9);
            this.c = iS15;
            this.b = m40.C1136l.S(this.b + m40.C1136l.d(iS15, this.d, this.a) + iArr[15] + 1518500249, 13);
        }

        public void e(int[] iArr) {
            int iS = m40.C1136l.S(this.a + m40.C1136l.e(this.b, this.c, this.d) + iArr[0] + 1859775393, 3);
            this.a = iS;
            int iS2 = m40.C1136l.S(this.d + m40.C1136l.e(iS, this.b, this.c) + iArr[8] + 1859775393, 9);
            this.d = iS2;
            int iS3 = m40.C1136l.S(this.c + m40.C1136l.e(iS2, this.a, this.b) + iArr[4] + 1859775393, 11);
            this.c = iS3;
            int iS4 = m40.C1136l.S(this.b + m40.C1136l.e(iS3, this.d, this.a) + iArr[12] + 1859775393, 15);
            this.b = iS4;
            int iS5 = m40.C1136l.S(this.a + m40.C1136l.e(iS4, this.c, this.d) + iArr[2] + 1859775393, 3);
            this.a = iS5;
            int iS6 = m40.C1136l.S(this.d + m40.C1136l.e(iS5, this.b, this.c) + iArr[10] + 1859775393, 9);
            this.d = iS6;
            int iS7 = m40.C1136l.S(this.c + m40.C1136l.e(iS6, this.a, this.b) + iArr[6] + 1859775393, 11);
            this.c = iS7;
            int iS8 = m40.C1136l.S(this.b + m40.C1136l.e(iS7, this.d, this.a) + iArr[14] + 1859775393, 15);
            this.b = iS8;
            int iS9 = m40.C1136l.S(this.a + m40.C1136l.e(iS8, this.c, this.d) + iArr[1] + 1859775393, 3);
            this.a = iS9;
            int iS10 = m40.C1136l.S(this.d + m40.C1136l.e(iS9, this.b, this.c) + iArr[9] + 1859775393, 9);
            this.d = iS10;
            int iS11 = m40.C1136l.S(this.c + m40.C1136l.e(iS10, this.a, this.b) + iArr[5] + 1859775393, 11);
            this.c = iS11;
            int iS12 = m40.C1136l.S(this.b + m40.C1136l.e(iS11, this.d, this.a) + iArr[13] + 1859775393, 15);
            this.b = iS12;
            int iS13 = m40.C1136l.S(this.a + m40.C1136l.e(iS12, this.c, this.d) + iArr[3] + 1859775393, 3);
            this.a = iS13;
            int iS14 = m40.C1136l.S(this.d + m40.C1136l.e(iS13, this.b, this.c) + iArr[11] + 1859775393, 9);
            this.d = iS14;
            int iS15 = m40.C1136l.S(this.c + m40.C1136l.e(iS14, this.a, this.b) + iArr[7] + 1859775393, 11);
            this.c = iS15;
            this.b = m40.C1136l.S(this.b + m40.C1136l.e(iS15, this.d, this.a) + iArr[15] + 1859775393, 15);
        }

        public void f(byte[] bArr) {
            byte[] bArr2;
            int i = (int) (this.e & 63);
            int i2 = 0;
            while (true) {
                int length = (bArr.length - i2) + i;
                bArr2 = this.f;
                if (length < bArr2.length) {
                    break;
                }
                int length2 = bArr2.length - i;
                java.lang.System.arraycopy(bArr, i2, bArr2, i, length2);
                this.e += length2;
                i2 += length2;
                b();
                i = 0;
            }
            if (i2 < bArr.length) {
                int length3 = bArr.length - i2;
                java.lang.System.arraycopy(bArr, i2, bArr2, i, length3);
                this.e += length3;
            }
        }
    }

    /* renamed from: m40.l$e */
    public static class e extends m40.C1136l.d {
        public byte[] c;
        public byte[] d;

        public e(java.lang.String str, java.lang.String str2) throws m40.C1135k {
            try {
                java.lang.String strX = m40.C1136l.x(str2);
                java.lang.String strW = m40.C1136l.w(str);
                this.c = strX != null ? strX.getBytes("ASCII") : null;
                this.d = strW != null ? strW.toUpperCase(java.util.Locale.US).getBytes("ASCII") : null;
            } catch (java.io.UnsupportedEncodingException e) {
                throw new m40.C1135k("Unicode unsupported: " + e.getMessage(), e);
            }
        }

        @Override // m40.C1136l.d
        public java.lang.String g() {
            h(40, 1);
            c(-1576500735);
            d(0);
            d(0);
            c(40);
            d(0);
            d(0);
            c(40);
            d(261);
            c(2600);
            d(3840);
            return super.g();
        }
    }

    /* renamed from: m40.l$f */
    public static class f extends m40.C1136l.d {
        public byte[] c;
        public java.lang.String d;
        public byte[] e;
        public int f;

        public f(java.lang.String str) throws m40.C1135k {
            super(str, 2);
            byte[] bArr = new byte[8];
            this.c = bArr;
            j(bArr, 24);
            int iL = l(20);
            this.f = iL;
            if ((iL & 1) == 0) {
                throw new m40.C1135k("NTLM type 2 message has flags that make no sense: " + java.lang.Integer.toString(this.f));
            }
            this.d = null;
            if (e() >= 20) {
                byte[] bArrK = k(12);
                if (bArrK.length != 0) {
                    try {
                        this.d = new java.lang.String(bArrK, "UnicodeLittleUnmarked");
                    } catch (java.io.UnsupportedEncodingException e) {
                        throw new m40.C1135k(e.getMessage(), e);
                    }
                }
            }
            this.e = null;
            if (e() >= 48) {
                byte[] bArrK2 = k(40);
                if (bArrK2.length != 0) {
                    this.e = bArrK2;
                }
            }
        }

        public byte[] n() {
            return this.c;
        }

        public int o() {
            return this.f;
        }

        public java.lang.String p() {
            return this.d;
        }

        public byte[] q() {
            return this.e;
        }
    }

    /* renamed from: m40.l$g */
    public static class g extends m40.C1136l.d {
        public int c;
        public byte[] d;
        public byte[] e;
        public byte[] f;
        public byte[] g;
        public byte[] h;
        public byte[] i;

        public g(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, byte[] bArr, int i, java.lang.String str5, byte[] bArr2) throws java.io.UnsupportedEncodingException, m40.C1135k {
            byte[] bArrI;
            byte[] bytes;
            this.c = i;
            java.lang.String strX = m40.C1136l.x(str2);
            java.lang.String strW = m40.C1136l.w(str);
            m40.C1136l.a aVar = new m40.C1136l.a(strW, str3, str4, bArr, str5, bArr2);
            try {
                if ((8388608 & i) != 0 && bArr2 != null && str5 != null) {
                    this.h = aVar.q();
                    this.g = aVar.h();
                    bArrI = (i & 128) != 0 ? aVar.i() : aVar.r();
                } else if ((524288 & i) != 0) {
                    this.h = aVar.j();
                    this.g = aVar.c();
                    bArrI = (i & 128) != 0 ? aVar.i() : aVar.k();
                } else {
                    this.h = aVar.m();
                    this.g = aVar.e();
                    bArrI = (i & 128) != 0 ? aVar.i() : aVar.n();
                }
            } catch (m40.C1135k unused) {
                this.h = new byte[0];
                this.g = aVar.e();
                bArrI = (i & 128) != 0 ? aVar.i() : aVar.f();
            }
            if ((i & 16) == 0) {
                this.i = null;
            } else if ((i & 1073741824) != 0) {
                this.i = m40.C1136l.f(aVar.s(), bArrI);
            } else {
                this.i = bArrI;
            }
            if (strX != null) {
                try {
                    bytes = strX.getBytes("UnicodeLittleUnmarked");
                } catch (java.io.UnsupportedEncodingException e) {
                    throw new m40.C1135k("Unicode not supported: " + e.getMessage(), e);
                }
            } else {
                bytes = null;
            }
            this.e = bytes;
            this.d = strW != null ? strW.toUpperCase(java.util.Locale.US).getBytes("UnicodeLittleUnmarked") : null;
            this.f = str3.getBytes("UnicodeLittleUnmarked");
        }

        @Override // m40.C1136l.d
        public java.lang.String g() {
            int length = this.h.length;
            int length2 = this.g.length;
            byte[] bArr = this.d;
            int length3 = bArr != null ? bArr.length : 0;
            byte[] bArr2 = this.e;
            int length4 = bArr2 != null ? bArr2.length : 0;
            int length5 = this.f.length;
            byte[] bArr3 = this.i;
            int length6 = bArr3 != null ? bArr3.length : 0;
            int i = length2 + 72;
            int i2 = i + length;
            int i3 = i2 + length3;
            int i4 = i3 + length5;
            int i5 = i4 + length4;
            h(i5 + length6, 3);
            d(length2);
            d(length2);
            c(72);
            d(length);
            d(length);
            c(i);
            d(length3);
            d(length3);
            c(i2);
            d(length5);
            d(length5);
            c(i3);
            d(length4);
            d(length4);
            c(i4);
            d(length6);
            d(length6);
            c(i5);
            int i6 = this.c;
            c((i6 & 4) | (524928 & i6) | 33554432 | (32768 & i6) | (i6 & 32) | (i6 & 16) | (536870912 & i6) | (Integer.MIN_VALUE & i6) | (1073741824 & i6) | (8388608 & i6) | (i6 & 1));
            d(261);
            c(2600);
            d(3840);
            b(this.g);
            b(this.h);
            b(this.d);
            b(this.f);
            b(this.e);
            byte[] bArr4 = this.i;
            if (bArr4 != null) {
                b(bArr4);
            }
            return super.g();
        }
    }

    static {
        java.security.SecureRandom secureRandom;
        try {
            secureRandom = java.security.SecureRandom.getInstance("SHA1PRNG");
        } catch (java.lang.Exception unused) {
            secureRandom = null;
        }
        q = secureRandom;
        byte[] bArrD = z40.C1929c.d("NTLMSSP", "ASCII");
        byte[] bArr = new byte[bArrD.length + 1];
        s = bArr;
        java.lang.System.arraycopy(bArrD, 0, bArr, 0, bArrD.length);
        s[bArrD.length] = 0;
    }

    public static byte[] E(byte[] bArr, byte[] bArr2) throws m40.C1135k {
        m40.C1136l.b bVar = new m40.C1136l.b(bArr2);
        bVar.b(bArr);
        return bVar.a();
    }

    public static byte[] F(java.lang.String str) throws javax.crypto.BadPaddingException, javax.crypto.NoSuchPaddingException, javax.crypto.IllegalBlockSizeException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.io.UnsupportedEncodingException, m40.C1135k {
        try {
            byte[] bytes = str.toUpperCase(java.util.Locale.US).getBytes("US-ASCII");
            byte[] bArr = new byte[14];
            java.lang.System.arraycopy(bytes, 0, bArr, 0, java.lang.Math.min(bytes.length, 14));
            java.security.Key keyZ = z(bArr, 0);
            java.security.Key keyZ2 = z(bArr, 7);
            byte[] bytes2 = "KGS!@#$%".getBytes("US-ASCII");
            javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("DES/ECB/NoPadding");
            cipher.init(1, keyZ);
            byte[] bArrDoFinal = cipher.doFinal(bytes2);
            cipher.init(1, keyZ2);
            byte[] bArrDoFinal2 = cipher.doFinal(bytes2);
            byte[] bArr2 = new byte[16];
            java.lang.System.arraycopy(bArrDoFinal, 0, bArr2, 0, 8);
            java.lang.System.arraycopy(bArrDoFinal2, 0, bArr2, 8, 8);
            return bArr2;
        } catch (java.lang.Exception e2) {
            throw new m40.C1135k(e2.getMessage(), e2);
        }
    }

    public static byte[] G(byte[] bArr, byte[] bArr2) throws javax.crypto.BadPaddingException, javax.crypto.NoSuchPaddingException, javax.crypto.IllegalBlockSizeException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, m40.C1135k {
        try {
            byte[] bArr3 = new byte[21];
            java.lang.System.arraycopy(bArr, 0, bArr3, 0, 16);
            java.security.Key keyZ = z(bArr3, 0);
            java.security.Key keyZ2 = z(bArr3, 7);
            java.security.Key keyZ3 = z(bArr3, 14);
            javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("DES/ECB/NoPadding");
            cipher.init(1, keyZ);
            byte[] bArrDoFinal = cipher.doFinal(bArr2);
            cipher.init(1, keyZ2);
            byte[] bArrDoFinal2 = cipher.doFinal(bArr2);
            cipher.init(1, keyZ3);
            byte[] bArrDoFinal3 = cipher.doFinal(bArr2);
            byte[] bArr4 = new byte[24];
            java.lang.System.arraycopy(bArrDoFinal, 0, bArr4, 0, 8);
            java.lang.System.arraycopy(bArrDoFinal2, 0, bArr4, 8, 8);
            java.lang.System.arraycopy(bArrDoFinal3, 0, bArr4, 16, 8);
            return bArr4;
        } catch (java.lang.Exception e2) {
            throw new m40.C1135k(e2.getMessage(), e2);
        }
    }

    public static byte[] H(java.lang.String str, java.lang.String str2, byte[] bArr) throws m40.C1135k {
        try {
            m40.C1136l.b bVar = new m40.C1136l.b(bArr);
            java.util.Locale locale = java.util.Locale.US;
            bVar.b(str2.toUpperCase(locale).getBytes("UnicodeLittleUnmarked"));
            if (str != null) {
                bVar.b(str.toUpperCase(locale).getBytes("UnicodeLittleUnmarked"));
            }
            return bVar.a();
        } catch (java.io.UnsupportedEncodingException e2) {
            throw new m40.C1135k("Unicode not supported! " + e2.getMessage(), e2);
        }
    }

    public static byte[] I(byte[] bArr, byte[] bArr2, byte[] bArr3) throws m40.C1135k {
        m40.C1136l.b bVar = new m40.C1136l.b(bArr);
        bVar.b(bArr2);
        bVar.b(bArr3);
        byte[] bArrA = bVar.a();
        byte[] bArr4 = new byte[bArrA.length + bArr3.length];
        java.lang.System.arraycopy(bArrA, 0, bArr4, 0, bArrA.length);
        java.lang.System.arraycopy(bArr3, 0, bArr4, bArrA.length, bArr3.length);
        return bArr4;
    }

    public static byte[] J() throws m40.C1135k {
        java.security.SecureRandom secureRandom = q;
        if (secureRandom == null) {
            throw new m40.C1135k("Random generator not available");
        }
        byte[] bArr = new byte[8];
        synchronized (secureRandom) {
            secureRandom.nextBytes(bArr);
        }
        return bArr;
    }

    public static byte[] K() throws m40.C1135k {
        java.security.SecureRandom secureRandom = q;
        if (secureRandom == null) {
            throw new m40.C1135k("Random generator not available");
        }
        byte[] bArr = new byte[16];
        synchronized (secureRandom) {
            secureRandom.nextBytes(bArr);
        }
        return bArr;
    }

    public static byte[] L(byte[] bArr, byte[] bArr2, byte[] bArr3) throws java.security.NoSuchAlgorithmException, m40.C1135k {
        try {
            java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("MD5");
            messageDigest.update(bArr2);
            messageDigest.update(bArr3);
            byte[] bArrDigest = messageDigest.digest();
            byte[] bArr4 = new byte[8];
            java.lang.System.arraycopy(bArrDigest, 0, bArr4, 0, 8);
            return G(bArr, bArr4);
        } catch (java.lang.Exception e2) {
            if (e2 instanceof m40.C1135k) {
                throw ((m40.C1135k) e2);
            }
            throw new m40.C1135k(e2.getMessage(), e2);
        }
    }

    public static byte[] M(java.lang.String str) throws java.io.UnsupportedEncodingException, m40.C1135k {
        try {
            byte[] bytes = str.getBytes("UnicodeLittleUnmarked");
            m40.C1136l.c cVar = new m40.C1136l.c();
            cVar.f(bytes);
            return cVar.a();
        } catch (java.io.UnsupportedEncodingException e2) {
            throw new m40.C1135k("Unicode not supported: " + e2.getMessage(), e2);
        }
    }

    public static byte[] N(java.lang.String str, java.lang.String str2, byte[] bArr) throws m40.C1135k {
        try {
            m40.C1136l.b bVar = new m40.C1136l.b(bArr);
            bVar.b(str2.toUpperCase(java.util.Locale.US).getBytes("UnicodeLittleUnmarked"));
            if (str != null) {
                bVar.b(str.getBytes("UnicodeLittleUnmarked"));
            }
            return bVar.a();
        } catch (java.io.UnsupportedEncodingException e2) {
            throw new m40.C1135k("Unicode not supported! " + e2.getMessage(), e2);
        }
    }

    public static void O(byte[] bArr) {
        for (int i2 = 0; i2 < bArr.length; i2++) {
            byte b2 = bArr[i2];
            if (((((((((b2 >>> 7) ^ (b2 >>> 6)) ^ (b2 >>> 5)) ^ (b2 >>> 4)) ^ (b2 >>> 3)) ^ (b2 >>> 2)) ^ (b2 >>> 1)) & 1) == 0) {
                bArr[i2] = (byte) (b2 | 1);
            } else {
                bArr[i2] = (byte) (b2 & (-2));
            }
        }
    }

    public static byte[] P(byte[] bArr, int i2) throws m40.C1135k {
        int iR = R(bArr, i2);
        int iQ = Q(bArr, i2 + 4);
        if (bArr.length < iQ + iR) {
            throw new m40.C1135k("NTLM authentication - buffer too small for data item");
        }
        byte[] bArr2 = new byte[iR];
        java.lang.System.arraycopy(bArr, iQ, bArr2, 0, iR);
        return bArr2;
    }

    public static int Q(byte[] bArr, int i2) throws m40.C1135k {
        if (bArr.length < i2 + 4) {
            throw new m40.C1135k("NTLM authentication - buffer too small for DWORD");
        }
        return ((bArr[i2 + 3] & v60.C1740a.b) << 24) | (bArr[i2] & v60.C1740a.b) | ((bArr[i2 + 1] & v60.C1740a.b) << 8) | ((bArr[i2 + 2] & v60.C1740a.b) << 16);
    }

    public static int R(byte[] bArr, int i2) throws m40.C1135k {
        if (bArr.length < i2 + 2) {
            throw new m40.C1135k("NTLM authentication - buffer too small for WORD");
        }
        return ((bArr[i2 + 1] & v60.C1740a.b) << 8) | (bArr[i2] & v60.C1740a.b);
    }

    public static int S(int i2, int i3) {
        return (i2 >>> (32 - i3)) | (i2 << i3);
    }

    public static java.lang.String U(java.lang.String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(".");
        return iIndexOf != -1 ? str.substring(0, iIndexOf) : str;
    }

    public static void V(byte[] bArr, int i2, int i3) {
        bArr[i3] = (byte) (i2 & 255);
        bArr[i3 + 1] = (byte) ((i2 >> 8) & 255);
        bArr[i3 + 2] = (byte) ((i2 >> 16) & 255);
        bArr[i3 + 3] = (byte) ((i2 >> 24) & 255);
    }

    public static int c(int i2, int i3, int i4) {
        return ((~i2) & i4) | (i3 & i2);
    }

    public static int d(int i2, int i3, int i4) {
        return (i2 & (i3 | i4)) | (i3 & i4);
    }

    public static int e(int i2, int i3, int i4) {
        return (i2 ^ i3) ^ i4;
    }

    public static byte[] f(byte[] bArr, byte[] bArr2) throws javax.crypto.NoSuchPaddingException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, m40.C1135k {
        try {
            javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("RC4");
            cipher.init(1, new javax.crypto.spec.SecretKeySpec(bArr2, "RC4"));
            return cipher.doFinal(bArr);
        } catch (java.lang.Exception e2) {
            throw new m40.C1135k(e2.getMessage(), e2);
        }
    }

    public static java.lang.String w(java.lang.String str) {
        return U(str);
    }

    public static java.lang.String x(java.lang.String str) {
        return U(str);
    }

    public static byte[] y(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = new byte[bArr3.length + 20 + bArr2.length + 4];
        java.lang.System.arraycopy(new byte[]{1, 1, 0, 0}, 0, bArr4, 0, 4);
        java.lang.System.arraycopy(new byte[]{0, 0, 0, 0}, 0, bArr4, 4, 4);
        java.lang.System.arraycopy(bArr3, 0, bArr4, 8, bArr3.length);
        int length = bArr3.length;
        java.lang.System.arraycopy(bArr, 0, bArr4, 8 + length, 8);
        java.lang.System.arraycopy(new byte[]{0, 0, 0, 0}, 0, bArr4, length + 16, 4);
        int i2 = length + 20;
        java.lang.System.arraycopy(bArr2, 0, bArr4, i2, bArr2.length);
        java.lang.System.arraycopy(new byte[]{0, 0, 0, 0}, 0, bArr4, i2 + bArr2.length, 4);
        return bArr4;
    }

    public static java.security.Key z(byte[] bArr, int i2) {
        byte[] bArr2 = new byte[7];
        java.lang.System.arraycopy(bArr, i2, bArr2, 0, 7);
        byte b2 = bArr2[0];
        byte b3 = bArr2[1];
        byte b4 = (byte) ((b2 << 7) | ((b3 & v60.C1740a.b) >>> 1));
        byte b5 = bArr2[2];
        byte b6 = (byte) ((b3 << 6) | ((b5 & v60.C1740a.b) >>> 2));
        byte b7 = bArr2[3];
        byte b8 = (byte) ((b5 << 5) | ((b7 & v60.C1740a.b) >>> 3));
        byte b9 = bArr2[4];
        byte b10 = (byte) ((b7 << 4) | ((b9 & v60.C1740a.b) >>> 4));
        byte b11 = bArr2[5];
        byte b12 = (byte) (((b11 & v60.C1740a.b) >>> 5) | (b9 << 3));
        byte b13 = bArr2[6];
        byte[] bArr3 = {b2, b4, b6, b8, b10, b12, (byte) ((b11 << 2) | ((b13 & v60.C1740a.b) >>> 6)), (byte) (b13 << 1)};
        O(bArr3);
        return new javax.crypto.spec.SecretKeySpec(bArr3, "DES");
    }

    public java.lang.String A() {
        return this.a;
    }

    public final java.lang.String B(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5) throws m40.C1135k {
        if (str == null || str.trim().equals("")) {
            return C(str4, str5);
        }
        m40.C1136l.f fVar = new m40.C1136l.f(str);
        return D(str2, str3, str4, str5, fVar.n(), fVar.o(), fVar.p(), fVar.q());
    }

    public java.lang.String C(java.lang.String str, java.lang.String str2) throws m40.C1135k {
        return new m40.C1136l.e(str2, str).g();
    }

    public java.lang.String D(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, byte[] bArr, int i2, java.lang.String str5, byte[] bArr2) throws m40.C1135k {
        return new m40.C1136l.g(str4, str3, str, str2, bArr, i2, str5, bArr2).g();
    }

    public void T(java.lang.String str) {
        this.a = str;
    }

    @Override // m40.InterfaceC1134j
    public java.lang.String a(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5) throws m40.C1135k {
        m40.C1136l.f fVar = new m40.C1136l.f(str5);
        return D(str, str2, str4, str3, fVar.n(), fVar.o(), fVar.p(), fVar.q());
    }

    @Override // m40.InterfaceC1134j
    public java.lang.String b(java.lang.String str, java.lang.String str2) throws m40.C1135k {
        return C(str2, str);
    }

    /* renamed from: m40.l$d */
    public static class d {
        public byte[] a;
        public int b;

        public d() {
            this.a = null;
            this.b = 0;
        }

        public void a(byte b) {
            byte[] bArr = this.a;
            int i = this.b;
            bArr[i] = b;
            this.b = i + 1;
        }

        public void b(byte[] bArr) {
            if (bArr == null) {
                return;
            }
            for (byte b : bArr) {
                byte[] bArr2 = this.a;
                int i = this.b;
                bArr2[i] = b;
                this.b = i + 1;
            }
        }

        public void c(int i) {
            a((byte) (i & 255));
            a((byte) ((i >> 8) & 255));
            a((byte) ((i >> 16) & 255));
            a((byte) ((i >> 24) & 255));
        }

        public void d(int i) {
            a((byte) (i & 255));
            a((byte) ((i >> 8) & 255));
        }

        public int e() {
            return this.b;
        }

        public int f() {
            return m40.C1136l.s.length + 4;
        }

        public java.lang.String g() {
            byte[] bArr = this.a;
            int length = bArr.length;
            int i = this.b;
            if (length > i) {
                bArr = new byte[i];
                for (int i2 = 0; i2 < this.b; i2++) {
                    bArr[i2] = this.a[i2];
                }
            }
            return z40.C1929c.b(n20.C1169d.w(bArr));
        }

        public void h(int i, int i2) {
            this.a = new byte[i];
            this.b = 0;
            b(m40.C1136l.s);
            c(i2);
        }

        public byte i(int i) throws m40.C1135k {
            byte[] bArr = this.a;
            if (bArr.length >= i + 1) {
                return bArr[i];
            }
            throw new m40.C1135k("NTLM: Message too short");
        }

        public void j(byte[] bArr, int i) throws m40.C1135k {
            byte[] bArr2 = this.a;
            if (bArr2.length < bArr.length + i) {
                throw new m40.C1135k("NTLM: Message too short");
            }
            java.lang.System.arraycopy(bArr2, i, bArr, 0, bArr.length);
        }

        public byte[] k(int i) throws m40.C1135k {
            return m40.C1136l.P(this.a, i);
        }

        public int l(int i) throws m40.C1135k {
            return m40.C1136l.Q(this.a, i);
        }

        public int m(int i) throws m40.C1135k {
            return m40.C1136l.R(this.a, i);
        }

        public d(java.lang.String str, int i) throws m40.C1135k {
            this.a = null;
            this.b = 0;
            byte[] bArrU = n20.C1169d.u(z40.C1929c.d(str, "ASCII"));
            this.a = bArrU;
            if (bArrU.length >= m40.C1136l.s.length) {
                for (int i2 = 0; i2 < m40.C1136l.s.length; i2++) {
                    if (this.a[i2] != m40.C1136l.s[i2]) {
                        throw new m40.C1135k("NTLM message expected - instead got unrecognized bytes");
                    }
                }
                int iL = l(m40.C1136l.s.length);
                if (iL == i) {
                    this.b = this.a.length;
                    return;
                }
                throw new m40.C1135k("NTLM type " + java.lang.Integer.toString(i) + " message expected - instead got type " + java.lang.Integer.toString(iL));
            }
            throw new m40.C1135k("NTLM message decoding error - packet too short");
        }
    }

    /* renamed from: m40.l$a */
    public static class a {
        public final java.lang.String a;
        public final java.lang.String b;
        public final java.lang.String c;
        public final byte[] d;
        public final java.lang.String e;
        public final byte[] f;
        public byte[] g;
        public byte[] h;
        public byte[] i;
        public byte[] j;
        public byte[] k;
        public byte[] l;
        public byte[] m;
        public byte[] n;
        public byte[] o;
        public byte[] p;
        public byte[] q;
        public byte[] r;
        public byte[] s;
        public byte[] t;
        public byte[] u;
        public byte[] v;
        public byte[] w;
        public byte[] x;
        public byte[] y;
        public byte[] z;

        public a(java.lang.String str, java.lang.String str2, java.lang.String str3, byte[] bArr, java.lang.String str4, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) {
            this.k = null;
            this.l = null;
            this.m = null;
            this.n = null;
            this.o = null;
            this.p = null;
            this.q = null;
            this.r = null;
            this.s = null;
            this.t = null;
            this.u = null;
            this.v = null;
            this.w = null;
            this.x = null;
            this.y = null;
            this.z = null;
            this.a = str;
            this.e = str4;
            this.b = str2;
            this.c = str3;
            this.d = bArr;
            this.f = bArr2;
            this.g = bArr3;
            this.h = bArr4;
            this.i = bArr5;
            this.j = bArr6;
        }

        public byte[] a() throws m40.C1135k {
            if (this.g == null) {
                this.g = m40.C1136l.J();
            }
            return this.g;
        }

        public byte[] b() throws m40.C1135k {
            if (this.h == null) {
                this.h = m40.C1136l.J();
            }
            return this.h;
        }

        public byte[] c() throws m40.C1135k {
            if (this.u == null) {
                byte[] bArrA = a();
                byte[] bArr = new byte[24];
                this.u = bArr;
                java.lang.System.arraycopy(bArrA, 0, bArr, 0, bArrA.length);
                byte[] bArr2 = this.u;
                java.util.Arrays.fill(bArr2, bArrA.length, bArr2.length, (byte) 0);
            }
            return this.u;
        }

        public byte[] d() throws m40.C1135k {
            if (this.k == null) {
                this.k = m40.C1136l.F(this.c);
            }
            return this.k;
        }

        public byte[] e() throws m40.C1135k {
            if (this.l == null) {
                this.l = m40.C1136l.G(d(), this.d);
            }
            return this.l;
        }

        public byte[] f() throws m40.C1135k {
            if (this.v == null) {
                byte[] bArrD = d();
                byte[] bArr = new byte[16];
                this.v = bArr;
                java.lang.System.arraycopy(bArrD, 0, bArr, 0, 8);
                java.util.Arrays.fill(this.v, 8, 16, (byte) 0);
            }
            return this.v;
        }

        public byte[] g() throws m40.C1135k {
            if (this.p == null) {
                this.p = m40.C1136l.H(this.a, this.b, l());
            }
            return this.p;
        }

        public byte[] h() throws m40.C1135k {
            if (this.q == null) {
                this.q = m40.C1136l.I(g(), this.d, a());
            }
            return this.q;
        }

        public byte[] i() throws javax.crypto.BadPaddingException, javax.crypto.NoSuchPaddingException, javax.crypto.IllegalBlockSizeException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, m40.C1135k {
            if (this.z == null) {
                byte[] bArrD = d();
                byte[] bArrE = e();
                try {
                    byte[] bArr = new byte[14];
                    java.lang.System.arraycopy(bArrD, 0, bArr, 0, 8);
                    java.util.Arrays.fill(bArr, 8, 14, (byte) -67);
                    java.security.Key keyZ = m40.C1136l.z(bArr, 0);
                    java.security.Key keyZ2 = m40.C1136l.z(bArr, 7);
                    byte[] bArr2 = new byte[8];
                    java.lang.System.arraycopy(bArrE, 0, bArr2, 0, 8);
                    javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("DES/ECB/NoPadding");
                    cipher.init(1, keyZ);
                    byte[] bArrDoFinal = cipher.doFinal(bArr2);
                    javax.crypto.Cipher cipher2 = javax.crypto.Cipher.getInstance("DES/ECB/NoPadding");
                    cipher2.init(1, keyZ2);
                    byte[] bArrDoFinal2 = cipher2.doFinal(bArr2);
                    byte[] bArr3 = new byte[16];
                    this.z = bArr3;
                    java.lang.System.arraycopy(bArrDoFinal, 0, bArr3, 0, bArrDoFinal.length);
                    java.lang.System.arraycopy(bArrDoFinal2, 0, this.z, bArrDoFinal.length, bArrDoFinal2.length);
                } catch (java.lang.Exception e) {
                    throw new m40.C1135k(e.getMessage(), e);
                }
            }
            return this.z;
        }

        public byte[] j() throws m40.C1135k {
            if (this.t == null) {
                this.t = m40.C1136l.L(l(), this.d, a());
            }
            return this.t;
        }

        public byte[] k() throws m40.C1135k {
            if (this.y == null) {
                byte[] bArrN = n();
                byte[] bArrC = c();
                byte[] bArr = this.d;
                byte[] bArr2 = new byte[bArr.length + bArrC.length];
                java.lang.System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                java.lang.System.arraycopy(bArrC, 0, bArr2, this.d.length, bArrC.length);
                this.y = m40.C1136l.E(bArr2, bArrN);
            }
            return this.y;
        }

        public byte[] l() throws m40.C1135k {
            if (this.m == null) {
                this.m = m40.C1136l.M(this.c);
            }
            return this.m;
        }

        public byte[] m() throws m40.C1135k {
            if (this.n == null) {
                this.n = m40.C1136l.G(l(), this.d);
            }
            return this.n;
        }

        public byte[] n() throws m40.C1135k {
            if (this.w == null) {
                byte[] bArrL = l();
                m40.C1136l.c cVar = new m40.C1136l.c();
                cVar.f(bArrL);
                this.w = cVar.a();
            }
            return this.w;
        }

        public byte[] o() throws m40.C1135k {
            if (this.r == null) {
                this.r = m40.C1136l.y(b(), this.f, t());
            }
            return this.r;
        }

        public byte[] p() throws m40.C1135k {
            if (this.o == null) {
                this.o = m40.C1136l.N(this.a, this.b, l());
            }
            return this.o;
        }

        public byte[] q() throws m40.C1135k {
            if (this.s == null) {
                this.s = m40.C1136l.I(p(), this.d, o());
            }
            return this.s;
        }

        public byte[] r() throws m40.C1135k {
            if (this.x == null) {
                byte[] bArrP = p();
                byte[] bArr = new byte[16];
                java.lang.System.arraycopy(q(), 0, bArr, 0, 16);
                this.x = m40.C1136l.E(bArr, bArrP);
            }
            return this.x;
        }

        public byte[] s() throws m40.C1135k {
            if (this.i == null) {
                this.i = m40.C1136l.K();
            }
            return this.i;
        }

        public byte[] t() {
            if (this.j == null) {
                long jCurrentTimeMillis = (java.lang.System.currentTimeMillis() + 11644473600000L) * 10000;
                this.j = new byte[8];
                for (int i = 0; i < 8; i++) {
                    this.j[i] = (byte) jCurrentTimeMillis;
                    jCurrentTimeMillis >>>= 8;
                }
            }
            return this.j;
        }

        public a(java.lang.String str, java.lang.String str2, java.lang.String str3, byte[] bArr, java.lang.String str4, byte[] bArr2) {
            this(str, str2, str3, bArr, str4, bArr2, null, null, null, null);
        }
    }
}
