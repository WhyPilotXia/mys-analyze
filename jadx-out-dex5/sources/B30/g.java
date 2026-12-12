package b30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class g {
    public static float[] A(byte[] bArr, int i, int i2, java.nio.ByteOrder byteOrder) {
        int i3 = i2 / 4;
        float[] fArr = new float[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr[i4] = y(bArr, (i4 * 4) + i, byteOrder);
        }
        return fArr;
    }

    public static float[] B(byte[] bArr, java.nio.ByteOrder byteOrder) {
        return A(bArr, 0, bArr.length, byteOrder);
    }

    public static int C(byte[] bArr, int i, java.nio.ByteOrder byteOrder) {
        int i2 = bArr[i] & v60.C1740a.b;
        int i3 = bArr[i + 1] & v60.C1740a.b;
        int i4 = bArr[i + 2] & v60.C1740a.b;
        int i5 = bArr[i + 3] & v60.C1740a.b;
        return byteOrder == java.nio.ByteOrder.BIG_ENDIAN ? i5 | (i2 << 24) | (i3 << 16) | (i4 << 8) : (i5 << 24) | (i4 << 16) | (i3 << 8) | i2;
    }

    public static int D(byte[] bArr, java.nio.ByteOrder byteOrder) {
        return C(bArr, 0, byteOrder);
    }

    public static int[] E(byte[] bArr, int i, int i2, java.nio.ByteOrder byteOrder) {
        int i3 = i2 / 4;
        int[] iArr = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            iArr[i4] = C(bArr, (i4 * 4) + i, byteOrder);
        }
        return iArr;
    }

    public static int[] F(byte[] bArr, java.nio.ByteOrder byteOrder) {
        return E(bArr, 0, bArr.length, byteOrder);
    }

    public static b30.m G(byte[] bArr, int i, java.nio.ByteOrder byteOrder, boolean z) {
        int i2;
        int i3;
        int i4 = bArr[i] & v60.C1740a.b;
        int i5 = bArr[i + 1] & v60.C1740a.b;
        int i6 = bArr[i + 2] & v60.C1740a.b;
        int i7 = bArr[i + 3] & v60.C1740a.b;
        int i8 = bArr[i + 4] & v60.C1740a.b;
        int i9 = bArr[i + 5] & v60.C1740a.b;
        int i10 = bArr[i + 6] & v60.C1740a.b;
        int i11 = bArr[i + 7] & v60.C1740a.b;
        if (byteOrder == java.nio.ByteOrder.BIG_ENDIAN) {
            i2 = (i4 << 24) | (i5 << 16) | (i6 << 8) | i7;
            i3 = i11 | (i8 << 24) | (i9 << 16) | (i10 << 8);
        } else {
            i2 = (i7 << 24) | (i6 << 16) | (i5 << 8) | i4;
            i3 = (i11 << 24) | (i10 << 16) | (i9 << 8) | i8;
        }
        return new b30.m(i2, i3, z);
    }

    public static b30.m H(byte[] bArr, java.nio.ByteOrder byteOrder, boolean z) {
        return G(bArr, 0, byteOrder, z);
    }

    public static b30.m[] I(byte[] bArr, int i, int i2, java.nio.ByteOrder byteOrder, boolean z) {
        int i3 = i2 / 8;
        b30.m[] mVarArr = new b30.m[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            mVarArr[i4] = G(bArr, (i4 * 8) + i, byteOrder, z);
        }
        return mVarArr;
    }

    public static b30.m[] J(byte[] bArr, java.nio.ByteOrder byteOrder, boolean z) {
        return I(bArr, 0, bArr.length, byteOrder, z);
    }

    public static short K(byte[] bArr, int i, java.nio.ByteOrder byteOrder) {
        return (short) O(bArr, i, byteOrder);
    }

    public static short L(byte[] bArr, java.nio.ByteOrder byteOrder) {
        return K(bArr, 0, byteOrder);
    }

    public static short[] M(byte[] bArr, int i, int i2, java.nio.ByteOrder byteOrder) {
        int i3 = i2 / 2;
        short[] sArr = new short[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            sArr[i4] = K(bArr, (i4 * 2) + i, byteOrder);
        }
        return sArr;
    }

    public static short[] N(byte[] bArr, java.nio.ByteOrder byteOrder) {
        return M(bArr, 0, bArr.length, byteOrder);
    }

    public static int O(byte[] bArr, int i, java.nio.ByteOrder byteOrder) {
        int i2 = bArr[i] & v60.C1740a.b;
        int i3 = bArr[i + 1] & v60.C1740a.b;
        return byteOrder == java.nio.ByteOrder.BIG_ENDIAN ? i3 | (i2 << 8) : (i3 << 8) | i2;
    }

    public static int P(byte[] bArr, java.nio.ByteOrder byteOrder) {
        return O(bArr, 0, byteOrder);
    }

    public static int[] Q(byte[] bArr, int i, int i2, java.nio.ByteOrder byteOrder) {
        int i3 = i2 / 2;
        int[] iArr = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            iArr[i4] = O(bArr, (i4 * 2) + i, byteOrder);
        }
        return iArr;
    }

    public static int[] R(byte[] bArr, java.nio.ByteOrder byteOrder) {
        return Q(bArr, 0, bArr.length, byteOrder);
    }

    public static void a(double d, java.nio.ByteOrder byteOrder, byte[] bArr, int i) {
        long jDoubleToRawLongBits = java.lang.Double.doubleToRawLongBits(d);
        if (byteOrder == java.nio.ByteOrder.LITTLE_ENDIAN) {
            bArr[i] = (byte) (jDoubleToRawLongBits & 255);
            bArr[i + 1] = (byte) ((jDoubleToRawLongBits >> 8) & 255);
            bArr[i + 2] = (byte) ((jDoubleToRawLongBits >> 16) & 255);
            bArr[i + 3] = (byte) ((jDoubleToRawLongBits >> 24) & 255);
            bArr[i + 4] = (byte) ((jDoubleToRawLongBits >> 32) & 255);
            bArr[i + 5] = (byte) ((jDoubleToRawLongBits >> 40) & 255);
            bArr[i + 6] = (byte) ((jDoubleToRawLongBits >> 48) & 255);
            bArr[i + 7] = (byte) ((jDoubleToRawLongBits >> 56) & 255);
            return;
        }
        bArr[i + 7] = (byte) (jDoubleToRawLongBits & 255);
        bArr[i + 6] = (byte) ((jDoubleToRawLongBits >> 8) & 255);
        bArr[i + 5] = (byte) ((jDoubleToRawLongBits >> 16) & 255);
        bArr[i + 4] = (byte) ((jDoubleToRawLongBits >> 24) & 255);
        bArr[i + 3] = (byte) ((jDoubleToRawLongBits >> 32) & 255);
        bArr[i + 2] = (byte) ((jDoubleToRawLongBits >> 40) & 255);
        bArr[i + 1] = (byte) ((jDoubleToRawLongBits >> 48) & 255);
        bArr[i] = (byte) ((jDoubleToRawLongBits >> 56) & 255);
    }

    public static void b(float f, java.nio.ByteOrder byteOrder, byte[] bArr, int i) {
        int iFloatToRawIntBits = java.lang.Float.floatToRawIntBits(f);
        if (byteOrder == java.nio.ByteOrder.LITTLE_ENDIAN) {
            bArr[i] = (byte) (iFloatToRawIntBits & 255);
            bArr[i + 1] = (byte) ((iFloatToRawIntBits >> 8) & 255);
            bArr[i + 2] = (byte) ((iFloatToRawIntBits >> 16) & 255);
            bArr[i + 3] = (byte) ((iFloatToRawIntBits >> 24) & 255);
            return;
        }
        bArr[i + 3] = (byte) (iFloatToRawIntBits & 255);
        bArr[i + 2] = (byte) ((iFloatToRawIntBits >> 8) & 255);
        bArr[i + 1] = (byte) ((iFloatToRawIntBits >> 16) & 255);
        bArr[i] = (byte) ((iFloatToRawIntBits >> 24) & 255);
    }

    public static void c(int i, java.nio.ByteOrder byteOrder, byte[] bArr, int i2) {
        if (byteOrder == java.nio.ByteOrder.BIG_ENDIAN) {
            bArr[i2] = (byte) (i >> 24);
            bArr[i2 + 1] = (byte) (i >> 16);
            bArr[i2 + 2] = (byte) (i >> 8);
            bArr[i2 + 3] = (byte) i;
            return;
        }
        bArr[i2 + 3] = (byte) (i >> 24);
        bArr[i2 + 2] = (byte) (i >> 16);
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2] = (byte) i;
    }

    public static void d(b30.m mVar, java.nio.ByteOrder byteOrder, byte[] bArr, int i) {
        if (byteOrder == java.nio.ByteOrder.BIG_ENDIAN) {
            long j = mVar.a;
            bArr[i] = (byte) (j >> 24);
            bArr[i + 1] = (byte) (j >> 16);
            bArr[i + 2] = (byte) (j >> 8);
            bArr[i + 3] = (byte) j;
            long j2 = mVar.b;
            bArr[i + 4] = (byte) (j2 >> 24);
            bArr[i + 5] = (byte) (j2 >> 16);
            bArr[i + 6] = (byte) (j2 >> 8);
            bArr[i + 7] = (byte) j2;
            return;
        }
        long j3 = mVar.a;
        bArr[i + 3] = (byte) (j3 >> 24);
        bArr[i + 2] = (byte) (j3 >> 16);
        bArr[i + 1] = (byte) (j3 >> 8);
        bArr[i] = (byte) j3;
        long j4 = mVar.b;
        bArr[i + 7] = (byte) (j4 >> 24);
        bArr[i + 6] = (byte) (j4 >> 16);
        bArr[i + 5] = (byte) (j4 >> 8);
        bArr[i + 4] = (byte) j4;
    }

    public static void e(short s, java.nio.ByteOrder byteOrder, byte[] bArr, int i) {
        if (byteOrder == java.nio.ByteOrder.BIG_ENDIAN) {
            bArr[i] = (byte) (s >> 8);
            bArr[i + 1] = (byte) s;
        } else {
            bArr[i + 1] = (byte) (s >> 8);
            bArr[i] = (byte) s;
        }
    }

    public static byte[] f(double d, java.nio.ByteOrder byteOrder) {
        byte[] bArr = new byte[8];
        a(d, byteOrder, bArr, 0);
        return bArr;
    }

    public static byte[] g(float f, java.nio.ByteOrder byteOrder) {
        byte[] bArr = new byte[4];
        b(f, byteOrder, bArr, 0);
        return bArr;
    }

    public static byte[] h(int i, java.nio.ByteOrder byteOrder) {
        byte[] bArr = new byte[4];
        c(i, byteOrder, bArr, 0);
        return bArr;
    }

    public static byte[] i(b30.m mVar, java.nio.ByteOrder byteOrder) {
        byte[] bArr = new byte[8];
        d(mVar, byteOrder, bArr, 0);
        return bArr;
    }

    public static byte[] j(short s, java.nio.ByteOrder byteOrder) {
        byte[] bArr = new byte[2];
        e(s, byteOrder, bArr, 0);
        return bArr;
    }

    public static byte[] k(double[] dArr, int i, int i2, java.nio.ByteOrder byteOrder) {
        byte[] bArr = new byte[i2 * 8];
        for (int i3 = 0; i3 < i2; i3++) {
            a(dArr[i + i3], byteOrder, bArr, i3 * 8);
        }
        return bArr;
    }

    public static byte[] l(double[] dArr, java.nio.ByteOrder byteOrder) {
        return k(dArr, 0, dArr.length, byteOrder);
    }

    public static byte[] m(float[] fArr, int i, int i2, java.nio.ByteOrder byteOrder) {
        byte[] bArr = new byte[i2 * 4];
        for (int i3 = 0; i3 < i2; i3++) {
            b(fArr[i + i3], byteOrder, bArr, i3 * 4);
        }
        return bArr;
    }

    public static byte[] n(float[] fArr, java.nio.ByteOrder byteOrder) {
        return m(fArr, 0, fArr.length, byteOrder);
    }

    public static byte[] o(int[] iArr, int i, int i2, java.nio.ByteOrder byteOrder) {
        byte[] bArr = new byte[i2 * 4];
        for (int i3 = 0; i3 < i2; i3++) {
            c(iArr[i + i3], byteOrder, bArr, i3 * 4);
        }
        return bArr;
    }

    public static byte[] p(int[] iArr, java.nio.ByteOrder byteOrder) {
        return o(iArr, 0, iArr.length, byteOrder);
    }

    public static byte[] q(b30.m[] mVarArr, int i, int i2, java.nio.ByteOrder byteOrder) {
        byte[] bArr = new byte[i2 * 8];
        for (int i3 = 0; i3 < i2; i3++) {
            d(mVarArr[i + i3], byteOrder, bArr, i3 * 8);
        }
        return bArr;
    }

    public static byte[] r(b30.m[] mVarArr, java.nio.ByteOrder byteOrder) {
        return q(mVarArr, 0, mVarArr.length, byteOrder);
    }

    public static byte[] s(short[] sArr, int i, int i2, java.nio.ByteOrder byteOrder) {
        byte[] bArr = new byte[i2 * 2];
        for (int i3 = 0; i3 < i2; i3++) {
            e(sArr[i + i3], byteOrder, bArr, i3 * 2);
        }
        return bArr;
    }

    public static byte[] t(short[] sArr, java.nio.ByteOrder byteOrder) {
        return s(sArr, 0, sArr.length, byteOrder);
    }

    public static double u(byte[] bArr, int i, java.nio.ByteOrder byteOrder) {
        long j = bArr[i] & 255;
        long j2 = bArr[i + 1] & 255;
        long j3 = bArr[i + 2] & 255;
        long j4 = bArr[i + 3] & 255;
        long j5 = bArr[i + 4] & 255;
        long j6 = bArr[i + 5] & 255;
        long j7 = bArr[i + 6] & 255;
        long j8 = 255 & bArr[i + 7];
        return java.lang.Double.longBitsToDouble(byteOrder == java.nio.ByteOrder.BIG_ENDIAN ? (j << 56) | (j2 << 48) | (j3 << 40) | (j4 << 32) | (j5 << 24) | (j6 << 16) | (j7 << 8) | j8 : j | (j8 << 56) | (j7 << 48) | (j6 << 40) | (j5 << 32) | (j4 << 24) | (j3 << 16) | (j2 << 8));
    }

    public static double v(byte[] bArr, java.nio.ByteOrder byteOrder) {
        return u(bArr, 0, byteOrder);
    }

    public static double[] w(byte[] bArr, int i, int i2, java.nio.ByteOrder byteOrder) {
        int i3 = i2 / 8;
        double[] dArr = new double[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            dArr[i4] = u(bArr, (i4 * 8) + i, byteOrder);
        }
        return dArr;
    }

    public static double[] x(byte[] bArr, java.nio.ByteOrder byteOrder) {
        return w(bArr, 0, bArr.length, byteOrder);
    }

    public static float y(byte[] bArr, int i, java.nio.ByteOrder byteOrder) {
        int i2 = bArr[i] & v60.C1740a.b;
        int i3 = bArr[i + 1] & v60.C1740a.b;
        int i4 = bArr[i + 2] & v60.C1740a.b;
        int i5 = bArr[i + 3] & v60.C1740a.b;
        return java.lang.Float.intBitsToFloat(byteOrder == java.nio.ByteOrder.BIG_ENDIAN ? i5 | (i2 << 24) | (i3 << 16) | (i4 << 8) : (i5 << 24) | (i4 << 16) | (i3 << 8) | i2);
    }

    public static float z(byte[] bArr, java.nio.ByteOrder byteOrder) {
        return y(bArr, 0, byteOrder);
    }
}
