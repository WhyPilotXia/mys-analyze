package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class O {

    @java.lang.Deprecated
    public static final java.nio.charset.Charset a = java.nio.charset.StandardCharsets.UTF_8;
    public static final byte[] b;
    public static final byte[] c;
    public static final byte[] d;
    public static final java.util.Map<java.lang.String, java.nio.charset.Charset> e;
    public static final byte[] f;

    static {
        java.util.HashMap map = new java.util.HashMap();
        e = map;
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.ISO_8859_1;
        map.put("latin-1", charset);
        map.put("iso-latin-1", charset);
        byte[] bArr = new byte[58];
        b = bArr;
        java.util.Arrays.fill(bArr, (byte) -1);
        for (char c2 = '0'; c2 <= '9'; c2 = (char) (c2 + 1)) {
            b[c2] = (byte) (c2 - '0');
        }
        byte[] bArr2 = new byte[103];
        c = bArr2;
        java.util.Arrays.fill(bArr2, (byte) -1);
        for (char c3 = '0'; c3 <= '9'; c3 = (char) (c3 + 1)) {
            c[c3] = (byte) (c3 - '0');
        }
        for (char c4 = 'a'; c4 <= 'f'; c4 = (char) (c4 + 1)) {
            c[c4] = (byte) (c4 - 'W');
        }
        for (char c5 = 'A'; c5 <= 'F'; c5 = (char) (c5 + 1)) {
            c[c5] = (byte) (c5 - '7');
        }
        byte[] bArr3 = new byte[123];
        d = bArr3;
        bArr3[45] = 1;
        for (char c6 = '0'; c6 <= '9'; c6 = (char) (c6 + 1)) {
            d[c6] = 1;
        }
        for (char c7 = 'A'; c7 <= 'Z'; c7 = (char) (c7 + 1)) {
            d[c7] = 1;
        }
        for (char c8 = 'a'; c8 <= 'z'; c8 = (char) (c8 + 1)) {
            d[c8] = 1;
        }
        f = new byte[]{A20.i.Q0, 49, 50, 51, 52, 53, 54, 55, 56, 57};
    }

    public static java.nio.charset.Charset A(byte[] bArr) {
        java.lang.String strB = B(bArr);
        if (strB == null) {
            return java.nio.charset.StandardCharsets.UTF_8;
        }
        java.lang.String strTrim = strB.trim();
        try {
            return java.nio.charset.Charset.forName(strTrim);
        } catch (java.nio.charset.IllegalCharsetNameException | java.nio.charset.UnsupportedCharsetException e2) {
            java.nio.charset.Charset charsetB = b(strTrim);
            if (charsetB != null) {
                return charsetB;
            }
            throw e2;
        }
    }

    @A50.b
    public static java.lang.String B(byte[] bArr) {
        int iK = k(bArr, 0);
        if (iK < 0) {
            return null;
        }
        return g(java.nio.charset.StandardCharsets.UTF_8, bArr, iK, x(bArr, iK) - 1);
    }

    public static final int C(byte[] bArr, int i) {
        byte[] bArr2 = c;
        int i2 = bArr2[bArr[i + 3]] | (((((bArr2[bArr[i]] << 4) | bArr2[bArr[i + 1]]) << 4) | bArr2[bArr[i + 2]]) << 4);
        if (i2 >= 0) {
            return i2;
        }
        throw new java.lang.ArrayIndexOutOfBoundsException();
    }

    public static final int D(byte[] bArr, int i) {
        byte[] bArr2 = c;
        int i2 = (((((((((((bArr2[bArr[i]] << 4) | bArr2[bArr[i + 1]]) << 4) | bArr2[bArr[i + 2]]) << 4) | bArr2[bArr[i + 3]]) << 4) | bArr2[bArr[i + 4]]) << 4) | bArr2[bArr[i + 5]]) << 4) | bArr2[bArr[i + 6]];
        byte b2 = bArr2[bArr[i + 7]];
        if (i2 < 0 || b2 < 0) {
            throw new java.lang.ArrayIndexOutOfBoundsException();
        }
        return b2 | (i2 << 4);
    }

    public static final int E(byte b2) {
        byte b3 = c[b2];
        if (b3 >= 0) {
            return b3;
        }
        throw new java.lang.ArrayIndexOutOfBoundsException();
    }

    public static final long F(byte[] bArr, int i) {
        long j = (((((((((((((((((((((((((((r0[bArr[i]] << 4) | r0[bArr[i + 1]]) << 4) | r0[bArr[i + 2]]) << 4) | r0[bArr[i + 3]]) << 4) | r0[bArr[i + 4]]) << 4) | r0[bArr[i + 5]]) << 4) | r0[bArr[i + 6]]) << 4) | r0[bArr[i + 7]]) << 4) | r0[bArr[i + 8]]) << 4) | r0[bArr[i + 9]]) << 4) | r0[bArr[i + 10]]) << 4) | r0[bArr[i + 11]]) << 4) | r0[bArr[i + 12]]) << 4) | r0[bArr[i + 13]]) << 4) | r0[bArr[i + 14]];
        byte b2 = c[bArr[i + 15]];
        if (j < 0 || b2 < 0) {
            throw new java.lang.ArrayIndexOutOfBoundsException();
        }
        return b2 | (j << 4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0021, code lost:
    
        r8 = r8 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long G(byte[] bArr, int i, v60.H h) {
        int length;
        long j = 0;
        char c2 = 0;
        try {
            length = bArr.length;
            while (i < length && bArr[i] == 32) {
                i++;
            }
        } catch (java.lang.ArrayIndexOutOfBoundsException unused) {
        }
        if (i >= length) {
            return 0L;
        }
        byte b2 = bArr[i];
        if (b2 != 43) {
            if (b2 == 45) {
                i++;
                c2 = 65535;
            }
            while (i < length) {
                byte b3 = b[bArr[i]];
                if (b3 < 0) {
                    break;
                }
                j = (j * 10) + b3;
            }
            if (h != null) {
                h.a = i;
            }
            return c2 < 0 ? -j : j;
        }
        i++;
    }

    public static e60.X H(java.lang.String str) {
        return I(e60.C0805v.b(str), 0);
    }

    public static e60.X I(byte[] bArr, int i) {
        java.nio.charset.Charset charsetA;
        int iMax;
        try {
            charsetA = A(bArr);
        } catch (java.nio.charset.IllegalCharsetNameException | java.nio.charset.UnsupportedCharsetException unused) {
            charsetA = java.nio.charset.StandardCharsets.UTF_8;
        }
        int iY = y(bArr, i, '<');
        int iY2 = y(bArr, iY, '>');
        if (iY >= bArr.length || bArr[iY] == 10 || (iY2 >= bArr.length - 1 && bArr[iY2 - 1] != 62)) {
            return null;
        }
        int i2 = iY - 2;
        if (i2 < i || bArr[i2] != 32) {
            i2 = iY - 1;
        }
        java.lang.String strG = g(charsetA, bArr, i, i2);
        java.lang.String strG2 = g(charsetA, bArr, iY, iY2 - 1);
        int iR = r(bArr, ' ', x(bArr, r13) - 2);
        int i3 = iR + 1;
        if (i3 > iY2 && (iMax = java.lang.Math.max(iY2, r(bArr, ' ', iR) + 1)) < iR) {
            return new e60.X(strG, strG2, G(bArr, iMax, null) * 1000, K(bArr, i3));
        }
        return new e60.X(strG, strG2, 0L, 0);
    }

    public static e60.X J(byte[] bArr, int i) {
        long jG;
        int iK;
        int iX = x(bArr, i);
        int iY = y(bArr, i, '<');
        int iY2 = y(bArr, iY, '>');
        java.lang.String strI = iY2 < iX ? i(bArr, iY, iY2 - 1) : "invalid";
        java.lang.String strI2 = iY < iX ? i(bArr, i, iY - 2) : i(bArr, i, iX);
        v60.H h = new v60.H();
        if (iY2 < iX) {
            jG = G(bArr, iY2 + 1, h);
            iK = K(bArr, h.a);
        } else {
            jG = 0;
            iK = 0;
        }
        return new e60.X(strI2, strI, jG * 1000, iK);
    }

    public static final int K(byte[] bArr, int i) {
        return L(bArr, i, null);
    }

    public static final int L(byte[] bArr, int i, v60.H h) {
        int iZ = z(bArr, i, h);
        return ((iZ / 100) * 60) + (iZ % 100);
    }

    public static final int M(byte[] bArr, int i, char c2) {
        if (i == bArr.length) {
            i--;
        }
        while (i >= 0) {
            int i2 = i - 1;
            if (bArr[i] == c2) {
                return i2;
            }
            i = i2;
        }
        return i;
    }

    public static final int N(byte[] bArr, int i) {
        return M(bArr, i, '\n');
    }

    public static final int O(byte[] bArr, int i, char c2) {
        if (i == bArr.length) {
            i--;
        }
        while (i >= 0) {
            int i2 = i - 1;
            char c3 = bArr[i];
            if (c3 == c2 || c3 == '\n') {
                return i2;
            }
            i = i2;
        }
        return i;
    }

    public static final int P(byte[] bArr, int i) {
        int length = bArr.length;
        if (i == 0) {
            i += 48;
        }
        while (i < length && bArr[i] != 10) {
            i = x(bArr, i);
        }
        if (i >= length || bArr[i] != 10) {
            return -1;
        }
        return i + 1;
    }

    public static final int Q(byte[] bArr, int i) {
        int length = bArr.length;
        if (i == 0) {
            i += 48;
        }
        while (i < length && bArr[i] != 10) {
            int iV = v(bArr, i, e60.K.q);
            if (iV >= 0) {
                return iV;
            }
            i = x(bArr, i);
        }
        return -1;
    }

    public static final int a(byte[] bArr, int i) {
        int length = bArr.length;
        if (i == 0) {
            i += 46;
        }
        while (i < length && bArr[i] == 112) {
            i += 48;
        }
        return v(bArr, i, e60.K.k);
    }

    public static java.nio.charset.Charset b(java.lang.String str) {
        return e.get(v60.e0.l(str));
    }

    public static final int c(byte[] bArr, int i) {
        int length = bArr.length;
        if (i == 0) {
            i += 46;
        }
        while (i < length && bArr[i] == 112) {
            i += 48;
        }
        return P(bArr, i);
    }

    public static final int d(byte[] bArr, int i) {
        int length = bArr.length;
        if (i == 0) {
            i += 46;
        }
        while (i < length && bArr[i] == 112) {
            i += 48;
        }
        if (i < length && bArr[i] == 97) {
            i = x(bArr, i);
        }
        return v(bArr, i, e60.K.l);
    }

    public static java.lang.String e(java.nio.ByteBuffer byteBuffer, java.nio.charset.Charset charset) throws java.nio.charset.CharacterCodingException {
        java.nio.charset.CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        java.nio.charset.CodingErrorAction codingErrorAction = java.nio.charset.CodingErrorAction.REPORT;
        charsetDecoderNewDecoder.onMalformedInput(codingErrorAction);
        charsetDecoderNewDecoder.onUnmappableCharacter(codingErrorAction);
        return charsetDecoderNewDecoder.decode(byteBuffer).toString();
    }

    public static java.lang.String f(java.nio.charset.Charset charset, byte[] bArr) {
        return g(charset, bArr, 0, bArr.length);
    }

    public static java.lang.String g(java.nio.charset.Charset charset, byte[] bArr, int i, int i2) {
        try {
            return j(charset, bArr, i, i2);
        } catch (java.nio.charset.CharacterCodingException unused) {
            return n(bArr, i, i2);
        }
    }

    public static java.lang.String h(byte[] bArr) {
        return i(bArr, 0, bArr.length);
    }

    public static java.lang.String i(byte[] bArr, int i, int i2) {
        return g(java.nio.charset.StandardCharsets.UTF_8, bArr, i, i2);
    }

    public static java.lang.String j(java.nio.charset.Charset charset, byte[] bArr, int i, int i2) throws java.nio.charset.CharacterCodingException {
        java.nio.charset.Charset charsetDefaultCharset;
        java.nio.ByteBuffer byteBufferWrap = java.nio.ByteBuffer.wrap(bArr, i, i2 - i);
        byteBufferWrap.mark();
        try {
            return e(byteBufferWrap, java.nio.charset.StandardCharsets.UTF_8);
        } catch (java.nio.charset.CharacterCodingException unused) {
            byteBufferWrap.reset();
            if (!charset.equals(java.nio.charset.StandardCharsets.UTF_8)) {
                try {
                    return e(byteBufferWrap, charset);
                } catch (java.nio.charset.CharacterCodingException unused2) {
                    byteBufferWrap.reset();
                    charsetDefaultCharset = java.nio.charset.Charset.defaultCharset();
                    if (!charsetDefaultCharset.equals(charset) && !charsetDefaultCharset.equals(java.nio.charset.StandardCharsets.UTF_8)) {
                        try {
                            return e(byteBufferWrap, charsetDefaultCharset);
                        } catch (java.nio.charset.CharacterCodingException unused3) {
                            byteBufferWrap.reset();
                            throw new java.nio.charset.CharacterCodingException();
                        }
                    }
                    throw new java.nio.charset.CharacterCodingException();
                }
            }
            charsetDefaultCharset = java.nio.charset.Charset.defaultCharset();
            if (!charsetDefaultCharset.equals(charset)) {
                return e(byteBufferWrap, charsetDefaultCharset);
            }
            throw new java.nio.charset.CharacterCodingException();
        }
    }

    public static final int k(byte[] bArr, int i) {
        int length = bArr.length;
        while (i < length) {
            byte b2 = bArr[i];
            if (b2 == 10) {
                return -1;
            }
            if (b2 == 101) {
                break;
            }
            i = x(bArr, i);
        }
        return v(bArr, i, e60.K.m);
    }

    public static int l(byte[] bArr, int i) {
        byte b2;
        while (true) {
            try {
                b2 = bArr[i];
                if (d[b2] == 0) {
                    break;
                }
                i++;
            } catch (java.lang.ArrayIndexOutOfBoundsException unused) {
                return -1;
            }
        }
        if (b2 == 58) {
            return i;
        }
        return -1;
    }

    public static final int m(byte[] bArr, int i) {
        byte b2;
        int length = bArr.length;
        int iX = i;
        while (iX < length && (b2 = bArr[iX]) != 10 && b2 != 13) {
            iX = x(bArr, iX);
        }
        if (iX > i && bArr[iX - 1] == 10) {
            iX--;
        }
        return (iX <= i || bArr[iX + (-1)] != 13) ? iX : iX - 1;
    }

    public static java.lang.String n(byte[] bArr, int i, int i2) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(i2 - i);
        while (i < i2) {
            sb.append((char) (bArr[i] & v60.C1740a.b));
            i++;
        }
        return sb.toString();
    }

    public static int o(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            int i3 = i - 1;
            bArr[i3] = A20.i.Q0;
            return i3;
        }
        boolean z = i2 < 0;
        if (z) {
            i2 = -i2;
        }
        while (i2 != 0) {
            i--;
            bArr[i] = f[i2 % 10];
            i2 /= 10;
        }
        if (!z) {
            return i;
        }
        int i4 = i - 1;
        bArr[i4] = 45;
        return i4;
    }

    public static final int p(byte[] bArr, int i) {
        int length = bArr.length;
        while (i < length) {
            int i2 = i + 1;
            if (bArr[i] == 10 && (i2 == length || bArr[i2] != 32)) {
                return i;
            }
            i = i2;
        }
        return i - 1;
    }

    public static final int q(byte[] bArr, byte[] bArr2, int i) {
        if (i != 0) {
            i = x(bArr2, i - 1);
        }
        while (true) {
            boolean z = true;
            if (i >= bArr2.length - (bArr.length + 1)) {
                return -1;
            }
            int length = bArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                int i3 = i + 1;
                if (bArr[i2] != bArr2[i]) {
                    z = false;
                    i = i3;
                    break;
                }
                i2++;
                i = i3;
            }
            if (z) {
                int i4 = i + 1;
                if (bArr2[i] == 32) {
                    return i4;
                }
                i = i4;
            }
            i = x(bArr2, i);
        }
    }

    public static int r(byte[] bArr, char c2, int i) {
        while (i >= 0 && bArr[i] == 32) {
            i--;
        }
        while (i >= 0 && bArr[i] != c2) {
            i--;
        }
        return i;
    }

    public static final v60.B s(byte[] bArr, int i, int i2) {
        v60.B b2 = new v60.B((i2 - i) / 36);
        b2.d(1, Integer.MIN_VALUE);
        while (i < i2) {
            b2.a(i);
            i = x(bArr, i);
        }
        b2.a(i2);
        return b2;
    }

    public static final v60.B t(byte[] bArr, int i, int i2) throws H50.C0241b {
        v60.B bU = u(bArr, i, i2);
        if (bU != null) {
            return bU;
        }
        throw new H50.C0241b();
    }

    @A50.b
    public static v60.B u(byte[] bArr, int i, int i2) {
        v60.B b2 = new v60.B((i2 - i) / 36);
        b2.a(Integer.MIN_VALUE);
        boolean z = true;
        while (i < i2) {
            if (z) {
                b2.a(i);
            }
            byte b3 = bArr[i];
            if (b3 == 0) {
                return null;
            }
            z = b3 == 10;
            i++;
        }
        b2.a(i2);
        return b2;
    }

    public static final int v(byte[] bArr, int i, byte[] bArr2) {
        if (bArr2.length + i > bArr.length) {
            return -1;
        }
        int i2 = 0;
        while (i2 < bArr2.length) {
            if (bArr[i] != bArr2[i2]) {
                return -1;
            }
            i2++;
            i++;
        }
        return i;
    }

    public static final int w(byte[] bArr, int i, char c2) {
        int length = bArr.length;
        while (i < length) {
            int i2 = i + 1;
            if (bArr[i] == c2) {
                return i2;
            }
            i = i2;
        }
        return i;
    }

    public static final int x(byte[] bArr, int i) {
        return w(bArr, i, '\n');
    }

    public static final int y(byte[] bArr, int i, char c2) {
        int length = bArr.length;
        while (i < length) {
            int i2 = i + 1;
            char c3 = bArr[i];
            if (c3 == c2 || c3 == '\n') {
                return i2;
            }
            i = i2;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0028 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int z(byte[] bArr, int i, v60.H h) {
        char c2;
        int length;
        int i2 = 0;
        try {
            length = bArr.length;
            while (i < length && bArr[i] == 32) {
                i++;
            }
        } catch (java.lang.ArrayIndexOutOfBoundsException unused) {
            c2 = 0;
        }
        if (i >= length) {
            return 0;
        }
        byte b2 = bArr[i];
        if (b2 != 43) {
            if (b2 == 45) {
                i++;
                c2 = 65535;
            }
            while (i < length) {
                try {
                    byte b3 = b[bArr[i]];
                    if (b3 < 0) {
                        break;
                    }
                    i2 = (i2 * 10) + b3;
                    i++;
                } catch (java.lang.ArrayIndexOutOfBoundsException unused2) {
                }
            }
            if (h != null) {
                h.a = i;
            }
            return c2 >= 0 ? -i2 : i2;
        }
        i++;
        c2 = 0;
        while (i < length) {
        }
        if (h != null) {
        }
        if (c2 >= 0) {
        }
    }
}
