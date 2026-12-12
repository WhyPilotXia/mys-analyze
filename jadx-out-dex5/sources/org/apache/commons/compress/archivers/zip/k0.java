package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class k0 {
    public static final byte[] a = org.apache.commons.compress.archivers.zip.f0.b(8448);

    public static long a(int i) {
        return i < 0 ? i + org.apache.commons.compress.archivers.zip.U.y : i;
    }

    public static long b(java.math.BigInteger bigInteger) {
        if (bigInteger.bitLength() <= 63) {
            return bigInteger.longValue();
        }
        throw new java.lang.NumberFormatException("The BigInteger cannot fit inside a 64 bit java long: [" + bigInteger + "]");
    }

    public static boolean c(org.apache.commons.compress.archivers.zip.P p) {
        return n(p) && o(p);
    }

    public static void d(org.apache.commons.compress.archivers.zip.P p) throws org.apache.commons.compress.archivers.zip.D {
        if (!n(p)) {
            throw new org.apache.commons.compress.archivers.zip.D(org.apache.commons.compress.archivers.zip.D.a.c, p);
        }
        if (o(p)) {
            return;
        }
        org.apache.commons.compress.archivers.zip.g0 methodByCode = org.apache.commons.compress.archivers.zip.g0.getMethodByCode(p.getMethod());
        if (methodByCode != null) {
            throw new org.apache.commons.compress.archivers.zip.D(methodByCode, p);
        }
        throw new org.apache.commons.compress.archivers.zip.D(org.apache.commons.compress.archivers.zip.D.a.d, p);
    }

    public static void e(byte[] bArr, byte[] bArr2, int i) {
        if (bArr != null) {
            java.lang.System.arraycopy(bArr, 0, bArr2, i, bArr.length);
        }
    }

    public static byte[] f(byte[] bArr) {
        if (bArr != null) {
            return java.util.Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    public static long g(long j) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.set(1, ((int) ((j >> 25) & 127)) + 1980);
        calendar.set(2, ((int) ((j >> 21) & 15)) - 1);
        calendar.set(5, ((int) (j >> 16)) & 31);
        calendar.set(11, ((int) (j >> 11)) & 31);
        calendar.set(12, ((int) (j >> 5)) & 63);
        calendar.set(13, ((int) (j << 1)) & 62);
        calendar.set(14, 0);
        return calendar.getTime().getTime();
    }

    public static java.util.Date h(org.apache.commons.compress.archivers.zip.f0 f0Var) {
        return new java.util.Date(g(f0Var.d()));
    }

    public static java.lang.String i(org.apache.commons.compress.archivers.zip.AbstractC1254a abstractC1254a, byte[] bArr) {
        if (abstractC1254a == null) {
            return null;
        }
        java.util.zip.CRC32 crc32 = new java.util.zip.CRC32();
        crc32.update(bArr);
        if (crc32.getValue() != abstractC1254a.i()) {
            return null;
        }
        try {
            return org.apache.commons.compress.archivers.zip.Z.b.decode(abstractC1254a.j());
        } catch (java.io.IOException unused) {
            return null;
        }
    }

    public static java.math.BigInteger j(long j) {
        if (j >= -2147483648L) {
            if (j < 0 && j >= -2147483648L) {
                j = a((int) j);
            }
            return java.math.BigInteger.valueOf(j);
        }
        throw new java.lang.IllegalArgumentException("Negative longs < -2^31 not permitted: [" + j + "]");
    }

    public static byte[] k(byte[] bArr) {
        int length = bArr.length - 1;
        for (int i = 0; i < bArr.length / 2; i++) {
            byte b = bArr[i];
            int i2 = length - i;
            bArr[i] = bArr[i2];
            bArr[i2] = b;
        }
        return bArr;
    }

    public static void l(org.apache.commons.compress.archivers.zip.P p, byte[] bArr, byte[] bArr2) {
        org.apache.commons.compress.archivers.zip.a0 a0VarP = p.p(org.apache.commons.compress.archivers.zip.C1276x.d);
        java.lang.String strI = i(a0VarP instanceof org.apache.commons.compress.archivers.zip.C1276x ? (org.apache.commons.compress.archivers.zip.C1276x) a0VarP : null, bArr);
        if (strI != null) {
            p.Y(strI);
            p.a0(org.apache.commons.compress.archivers.zip.P.d.UNICODE_EXTRA_FIELD);
        }
        if (bArr2 == null || bArr2.length <= 0) {
            return;
        }
        org.apache.commons.compress.archivers.zip.a0 a0VarP2 = p.p(org.apache.commons.compress.archivers.zip.C1275w.d);
        java.lang.String strI2 = i(a0VarP2 instanceof org.apache.commons.compress.archivers.zip.C1275w ? (org.apache.commons.compress.archivers.zip.C1275w) a0VarP2 : null, bArr2);
        if (strI2 != null) {
            p.setComment(strI2);
            p.P(org.apache.commons.compress.archivers.zip.P.b.UNICODE_EXTRA_FIELD);
        }
    }

    public static int m(byte b) {
        return b >= 0 ? b : b + 256;
    }

    public static boolean n(org.apache.commons.compress.archivers.zip.P p) {
        return !p.t().k();
    }

    public static boolean o(org.apache.commons.compress.archivers.zip.P p) {
        return p.getMethod() == 0 || p.getMethod() == org.apache.commons.compress.archivers.zip.g0.UNSHRINKING.getCode() || p.getMethod() == org.apache.commons.compress.archivers.zip.g0.IMPLODING.getCode() || p.getMethod() == 8 || p.getMethod() == org.apache.commons.compress.archivers.zip.g0.ENHANCED_DEFLATED.getCode() || p.getMethod() == org.apache.commons.compress.archivers.zip.g0.BZIP2.getCode();
    }

    public static org.apache.commons.compress.archivers.zip.f0 p(java.util.Date date) {
        return new org.apache.commons.compress.archivers.zip.f0(s(date.getTime()));
    }

    public static void q(long j, byte[] bArr, int i) {
        r(java.util.Calendar.getInstance(), j, bArr, i);
    }

    public static void r(java.util.Calendar calendar, long j, byte[] bArr, int i) {
        calendar.setTimeInMillis(j);
        if (calendar.get(1) < 1980) {
            e(a, bArr, i);
        } else {
            org.apache.commons.compress.archivers.zip.f0.g((calendar.get(13) >> 1) | ((r5 - 1980) << 25) | ((calendar.get(2) + 1) << 21) | (calendar.get(5) << 16) | (calendar.get(11) << 11) | (calendar.get(12) << 5), bArr, i);
        }
    }

    public static byte[] s(long j) {
        byte[] bArr = new byte[4];
        q(j, bArr, 0);
        return bArr;
    }

    public static byte t(int i) {
        if (i <= 255 && i >= 0) {
            return i < 128 ? (byte) i : (byte) (i - 256);
        }
        throw new java.lang.IllegalArgumentException("Can only convert non-negative integers between [0,255] to byte: [" + i + "]");
    }
}
