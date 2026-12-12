package A20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k {
    public static final int a = 255;
    public static final org.apache.commons.compress.archivers.zip.Y b = org.apache.commons.compress.archivers.zip.Z.a(null);
    public static final org.apache.commons.compress.archivers.zip.Y c = new A20.k.a();

    public static class a implements org.apache.commons.compress.archivers.zip.Y {
        @Override // org.apache.commons.compress.archivers.zip.Y
        public boolean a(java.lang.String str) {
            return true;
        }

        @Override // org.apache.commons.compress.archivers.zip.Y
        public java.lang.String decode(byte[] bArr) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(bArr.length);
            for (byte b : bArr) {
                if (b == 0) {
                    break;
                }
                sb.append((char) (b & v60.C1740a.b));
            }
            return sb.toString();
        }

        @Override // org.apache.commons.compress.archivers.zip.Y
        public java.nio.ByteBuffer e(java.lang.String str) {
            int length = str.length();
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr[i] = (byte) str.charAt(i);
            }
            return java.nio.ByteBuffer.wrap(bArr);
        }
    }

    public static boolean A(byte[] bArr) {
        long jR = r(bArr, A20.i.m0, 8);
        long j = 0;
        long j2 = 0;
        for (int i = 0; i < bArr.length; i++) {
            byte b2 = bArr[i];
            if (148 <= i && i < 156) {
                b2 = 32;
            }
            j += b2 & v60.C1740a.b;
            j2 += b2;
        }
        return jR == j || jR == j2;
    }

    public static long a(byte[] bArr) {
        long j = 0;
        for (byte b2 : bArr) {
            j += b2 & v60.C1740a.b;
        }
        return j;
    }

    public static java.lang.String b(byte[] bArr, int i, int i2, int i3, byte b2) {
        return "Invalid byte " + ((int) b2) + " at offset " + (i3 - i) + " in '" + new java.lang.String(bArr, i, i2).replace("\u0000", "{NUL}") + "' len=" + i2;
    }

    public static void c(long j, byte[] bArr, int i, int i2, boolean z) {
        byte[] byteArray = java.math.BigInteger.valueOf(j).toByteArray();
        int length = byteArray.length;
        if (length > i2 - 1) {
            throw new java.lang.IllegalArgumentException("Value " + j + " is too large for " + i2 + " byte field.");
        }
        int i3 = (i2 + i) - length;
        java.lang.System.arraycopy(byteArray, 0, bArr, i3, length);
        byte b2 = (byte) (z ? 255 : 0);
        while (true) {
            i++;
            if (i >= i3) {
                return;
            } else {
                bArr[i] = b2;
            }
        }
    }

    public static int d(long j, byte[] bArr, int i, int i2) {
        int i3 = i2 - 2;
        k(j, bArr, i, i3);
        bArr[i3 + i] = 0;
        bArr[(i2 - 1) + i] = 32;
        return i + i2;
    }

    public static void e(long j, byte[] bArr, int i, int i2, boolean z) {
        int i3 = (i2 - 1) * 8;
        long j2 = 1 << i3;
        long jAbs = java.lang.Math.abs(j);
        if (jAbs < 0 || jAbs >= j2) {
            throw new java.lang.IllegalArgumentException("Value " + j + " is too large for " + i2 + " byte field.");
        }
        if (z) {
            jAbs = ((jAbs ^ (j2 - 1)) + 1) | (255 << i3);
        }
        for (int i4 = (i2 + i) - 1; i4 >= i; i4--) {
            bArr[i4] = (byte) jAbs;
            jAbs >>= 8;
        }
    }

    public static int f(long j, byte[] bArr, int i, int i2) {
        int i3 = i2 - 1;
        k(j, bArr, i, i3);
        bArr[i3 + i] = 32;
        return i + i2;
    }

    public static int g(long j, byte[] bArr, int i, int i2) {
        long j2 = i2 == 8 ? A20.i.j0 : A20.i.o0;
        boolean z = j < 0;
        if (!z && j <= j2) {
            return f(j, bArr, i, i2);
        }
        if (i2 < 9) {
            e(j, bArr, i, i2, z);
        } else {
            c(j, bArr, i, i2, z);
        }
        bArr[i] = (byte) (z ? 255 : 128);
        return i + i2;
    }

    public static int h(java.lang.String str, byte[] bArr, int i, int i2) {
        try {
            try {
                return i(str, bArr, i, i2, b);
            } catch (java.io.IOException unused) {
                return i(str, bArr, i, i2, c);
            }
        } catch (java.io.IOException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    public static int i(java.lang.String str, byte[] bArr, int i, int i2, org.apache.commons.compress.archivers.zip.Y y) throws java.io.IOException {
        int length = str.length();
        java.nio.ByteBuffer byteBufferE = y.e(str);
        while (byteBufferE.limit() > i2 && length > 0) {
            length--;
            byteBufferE = y.e(str.substring(0, length));
        }
        int iLimit = byteBufferE.limit() - byteBufferE.position();
        java.lang.System.arraycopy(byteBufferE.array(), byteBufferE.arrayOffset(), bArr, i, iLimit);
        while (iLimit < i2) {
            bArr[i + iLimit] = 0;
            iLimit++;
        }
        return i + i2;
    }

    public static int j(long j, byte[] bArr, int i, int i2) {
        int i3 = i2 - 2;
        k(j, bArr, i, i3);
        bArr[i3 + i] = 32;
        bArr[(i2 - 1) + i] = 0;
        return i + i2;
    }

    public static void k(long j, byte[] bArr, int i, int i2) {
        int i3;
        int i4 = i2 - 1;
        if (j == 0) {
            i3 = i2 - 2;
            bArr[i4 + i] = A20.i.Q0;
        } else {
            long j2 = j;
            while (i4 >= 0 && j2 != 0) {
                bArr[i + i4] = (byte) (((byte) (7 & j2)) + A20.i.Q0);
                j2 >>>= 3;
                i4--;
            }
            if (j2 != 0) {
                throw new java.lang.IllegalArgumentException(j + "=" + java.lang.Long.toOctalString(j) + " will not fit in octal number buffer of length " + i2);
            }
            i3 = i4;
        }
        while (i3 >= 0) {
            bArr[i + i3] = A20.i.Q0;
            i3--;
        }
    }

    public static long l(byte[] bArr, int i, int i2, boolean z) {
        int i3 = i2 - 1;
        byte[] bArr2 = new byte[i3];
        java.lang.System.arraycopy(bArr, i + 1, bArr2, 0, i3);
        java.math.BigInteger bigInteger = new java.math.BigInteger(bArr2);
        if (z) {
            bigInteger = bigInteger.add(java.math.BigInteger.valueOf(-1L)).not();
        }
        if (bigInteger.bitLength() <= 63) {
            long jLongValue = bigInteger.longValue();
            return z ? -jLongValue : jLongValue;
        }
        throw new java.lang.IllegalArgumentException("At offset " + i + org.slf4j.helpers.c.f + i2 + " byte binary number exceeds maximum signed long value");
    }

    public static long m(byte[] bArr, int i, int i2, boolean z) {
        if (i2 >= 9) {
            throw new java.lang.IllegalArgumentException("At offset " + i + org.slf4j.helpers.c.f + i2 + " byte binary number exceeds maximum signed long value");
        }
        long jPow = 0;
        for (int i3 = 1; i3 < i2; i3++) {
            jPow = (jPow << 8) + (bArr[i + i3] & v60.C1740a.b);
        }
        if (z) {
            jPow = (jPow - 1) ^ (((long) java.lang.Math.pow(2.0d, (i2 - 1) * 8.0d)) - 1);
        }
        return z ? -jPow : jPow;
    }

    public static boolean n(byte[] bArr, int i) {
        return bArr[i] == 1;
    }

    public static java.util.List<A20.h> o(java.lang.String str) throws java.lang.NumberFormatException, java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.lang.String[] strArrSplit = str.split(",");
        if (strArrSplit.length % 2 == 1) {
            throw new java.io.IOException("Corrupted TAR archive. Bad format in GNU.sparse.map PAX Header");
        }
        for (int i = 0; i < strArrSplit.length; i += 2) {
            try {
                long j = java.lang.Long.parseLong(strArrSplit[i]);
                if (j < 0) {
                    throw new java.io.IOException("Corrupted TAR archive. Sparse struct offset contains negative value");
                }
                try {
                    long j2 = java.lang.Long.parseLong(strArrSplit[i + 1]);
                    if (j2 < 0) {
                        throw new java.io.IOException("Corrupted TAR archive. Sparse struct numbytes contains negative value");
                    }
                    arrayList.add(new A20.h(j, j2));
                } catch (java.lang.NumberFormatException unused) {
                    throw new java.io.IOException("Corrupted TAR archive. Sparse struct numbytes contains a non-numeric value");
                }
            } catch (java.lang.NumberFormatException unused2) {
                throw new java.io.IOException("Corrupted TAR archive. Sparse struct offset contains a non-numeric value");
            }
        }
        return java.util.Collections.unmodifiableList(arrayList);
    }

    public static java.lang.String p(byte[] bArr, int i, int i2) {
        try {
            try {
                return q(bArr, i, i2, b);
            } catch (java.io.IOException unused) {
                return q(bArr, i, i2, c);
            }
        } catch (java.io.IOException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    public static java.lang.String q(byte[] bArr, int i, int i2, org.apache.commons.compress.archivers.zip.Y y) throws java.io.IOException {
        int i3 = 0;
        for (int i4 = i; i3 < i2 && bArr[i4] != 0; i4++) {
            i3++;
        }
        if (i3 <= 0) {
            return "";
        }
        byte[] bArr2 = new byte[i3];
        java.lang.System.arraycopy(bArr, i, bArr2, 0, i3);
        return y.decode(bArr2);
    }

    public static long r(byte[] bArr, int i, int i2) {
        int i3 = i + i2;
        if (i2 < 2) {
            throw new java.lang.IllegalArgumentException("Length " + i2 + " must be at least 2");
        }
        long j = 0;
        if (bArr[i] == 0) {
            return 0L;
        }
        int i4 = i;
        while (i4 < i3 && bArr[i4] == 32) {
            i4++;
        }
        byte b2 = bArr[i3 - 1];
        while (i4 < i3 && (b2 == 0 || b2 == 32)) {
            b2 = bArr[i3 - 2];
            i3--;
        }
        while (i4 < i3) {
            byte b3 = bArr[i4];
            if (b3 < 48 || b3 > 55) {
                throw new java.lang.IllegalArgumentException(b(bArr, i, i2, i4, b3));
            }
            j = (j << 3) + (b3 - 48);
            i4++;
        }
        return j;
    }

    public static long s(byte[] bArr, int i, int i2) {
        byte b2 = bArr[i];
        if ((b2 & org.apache.commons.compress.archivers.zip.X.y) == 0) {
            return r(bArr, i, i2);
        }
        boolean z = b2 == -1;
        return i2 < 9 ? m(bArr, i, i2, z) : l(bArr, i, i2, z);
    }

    public static java.util.List<A20.h> t(java.lang.String str) {
        try {
            return o(str);
        } catch (java.io.IOException e) {
            throw new java.lang.RuntimeException(e.getMessage(), e);
        }
    }

    public static java.util.List<A20.h> u(java.io.InputStream inputStream, int i) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        long[] jArrY = y(inputStream);
        long j = jArrY[0];
        if (j < 0) {
            throw new java.io.IOException("Corrupted TAR archive. Negative value in sparse headers block");
        }
        long j2 = jArrY[1];
        while (true) {
            long j3 = j - 1;
            if (j <= 0) {
                long j4 = i;
                Y20.r.m(inputStream, j4 - (j2 % j4));
                return arrayList;
            }
            long[] jArrY2 = y(inputStream);
            long j5 = jArrY2[0];
            if (j5 < 0) {
                throw new java.io.IOException("Corrupted TAR archive. Sparse header block offset contains negative value");
            }
            long j6 = j2 + jArrY2[1];
            long[] jArrY3 = y(inputStream);
            long j7 = jArrY3[0];
            if (j7 < 0) {
                throw new java.io.IOException("Corrupted TAR archive. Sparse header block numbytes contains negative value");
            }
            j2 = j6 + jArrY3[1];
            arrayList.add(new A20.h(j5, j7));
            j = j3;
        }
    }

    @java.lang.Deprecated
    public static java.util.Map<java.lang.String, java.lang.String> v(java.io.InputStream inputStream, java.util.List<A20.h> list, java.util.Map<java.lang.String, java.lang.String> map) throws java.io.IOException {
        return w(inputStream, list, map, -1L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0159, code lost:
    
        throw new java.io.IOException("Failed to read Paxheader. Encountered a non-number while reading length");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static java.util.Map<java.lang.String, java.lang.String> w(java.io.InputStream inputStream, java.util.List<A20.h> list, java.util.Map<java.lang.String, java.lang.String> map, long j) throws java.io.IOException, java.lang.NumberFormatException {
        int i;
        int i2;
        int i3;
        long j2;
        java.util.HashMap map2 = new java.util.HashMap(map);
        int i4 = 0;
        int i5 = 0;
        java.lang.Long lValueOf = null;
        loop0: while (true) {
            int i6 = i4;
            int i7 = i6;
            while (true) {
                i = inputStream.read();
                int i8 = -1;
                long j3 = 0;
                if (i == -1) {
                    break;
                }
                i6++;
                i5++;
                if (i == 10) {
                    i2 = -1;
                    break;
                }
                if (i == 32) {
                    java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
                    while (true) {
                        i3 = inputStream.read();
                        if (i3 == i8) {
                            break;
                        }
                        i6++;
                        i5++;
                        if (i5 < 0 || (j >= j3 && i5 >= j)) {
                            break;
                        }
                        if (i3 == 61) {
                            java.lang.String string = byteArrayOutputStream.toString("UTF-8");
                            int i9 = i7 - i6;
                            if (i9 <= 1) {
                                map2.remove(string);
                            } else {
                                if (j >= j3 && i9 > j - i5) {
                                    throw new java.io.IOException("Paxheader value size " + i9 + " exceeds size of header record");
                                }
                                byte[] bArrK = Y20.r.k(inputStream, i9);
                                int length = bArrK.length;
                                if (length != i9) {
                                    throw new java.io.IOException("Failed to read Paxheader. Expected " + i9 + " bytes, read " + length);
                                }
                                i5 += i9;
                                int i10 = i9 - 1;
                                if (bArrK[i10] != 10) {
                                    throw new java.io.IOException("Failed to read Paxheader.Value should end with a newline");
                                }
                                java.lang.String str = new java.lang.String(bArrK, i4, i10, java.nio.charset.StandardCharsets.UTF_8);
                                map2.put(string, str);
                                if (string.equals("GNU.sparse.offset")) {
                                    if (lValueOf != null) {
                                        j2 = 0;
                                        list.add(new A20.h(lValueOf.longValue(), 0L));
                                    } else {
                                        j2 = 0;
                                    }
                                    try {
                                        lValueOf = java.lang.Long.valueOf(str);
                                        if (lValueOf.longValue() < j2) {
                                            throw new java.io.IOException("Failed to read Paxheader.GNU.sparse.offset contains negative value");
                                        }
                                    } catch (java.lang.NumberFormatException unused) {
                                        throw new java.io.IOException("Failed to read Paxheader.GNU.sparse.offset contains a non-numeric value");
                                    }
                                }
                                if (string.equals("GNU.sparse.numbytes")) {
                                    if (lValueOf == null) {
                                        throw new java.io.IOException("Failed to read Paxheader.GNU.sparse.offset is expected before GNU.sparse.numbytes shows up.");
                                    }
                                    try {
                                        long j4 = java.lang.Long.parseLong(str);
                                        if (j4 < 0) {
                                            throw new java.io.IOException("Failed to read Paxheader.GNU.sparse.numbytes contains negative value");
                                        }
                                        list.add(new A20.h(lValueOf.longValue(), j4));
                                        lValueOf = null;
                                    } catch (java.lang.NumberFormatException unused2) {
                                        throw new java.io.IOException("Failed to read Paxheader.GNU.sparse.numbytes contains a non-numeric value.");
                                    }
                                }
                            }
                        } else {
                            byteArrayOutputStream.write((byte) i3);
                            i4 = 0;
                            i8 = -1;
                            j3 = 0;
                        }
                    }
                    i = i3;
                } else {
                    if (i < 48 || i > 57) {
                        break loop0;
                    }
                    i7 = (i7 * 10) + (i - 48);
                    i4 = 0;
                }
            }
            i2 = -1;
            if (i == i2) {
                if (lValueOf != null) {
                    list.add(new A20.h(lValueOf.longValue(), 0L));
                }
                return map2;
            }
            i4 = 0;
        }
    }

    public static A20.h x(byte[] bArr, int i) {
        return new A20.h(s(bArr, i, 12), s(bArr, i + 12, 12));
    }

    public static long[] y(java.io.InputStream inputStream) throws java.io.IOException {
        long j = 0;
        long j2 = 0;
        while (true) {
            int i = inputStream.read();
            if (i == 10) {
                return new long[]{j2, j + 1};
            }
            j++;
            if (i == -1) {
                throw new java.io.IOException("Unexpected EOF when reading parse information of 1.X PAX format");
            }
            if (i < 48 || i > 57) {
                break;
            }
            j2 = (j2 * 10) + (i - 48);
        }
        throw new java.io.IOException("Corrupted TAR archive. Non-numeric value in sparse headers block");
    }

    public static java.util.List<A20.h> z(byte[] bArr, int i, int i2) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i3 = 0; i3 < i2; i3++) {
            try {
                A20.h hVarX = x(bArr, (i3 * 24) + i);
                if (hVarX.b() < 0) {
                    throw new java.io.IOException("Corrupted TAR archive, sparse entry with negative offset");
                }
                if (hVarX.a() < 0) {
                    throw new java.io.IOException("Corrupted TAR archive, sparse entry with negative numbytes");
                }
                arrayList.add(hVarX);
            } catch (java.lang.IllegalArgumentException e) {
                throw new java.io.IOException("Corrupted TAR archive, sparse entry is invalid", e);
            }
        }
        return java.util.Collections.unmodifiableList(arrayList);
    }
}
