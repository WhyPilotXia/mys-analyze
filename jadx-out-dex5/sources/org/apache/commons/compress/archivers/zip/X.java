package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class X implements java.io.Serializable {
    public static final long b = 1;
    public static final int c = 1;
    public static final int d = 65280;
    public static final int e = 8;
    public static final int f = 2;
    public static final int g = 16711680;
    public static final int h = 16;
    public static final int i = 3;
    public static final long j = 4278190080L;
    public static final int k = 24;
    public static final int l = 4;
    public static final long m = 1095216660480L;
    public static final int n = 32;
    public static final int o = 5;
    public static final long p = 280375465082880L;
    public static final int q = 40;
    public static final int r = 6;
    public static final long s = 71776119061217280L;
    public static final int t = 48;
    public static final int u = 7;
    public static final long v = 9151314442816847872L;
    public static final int w = 56;
    public static final int x = 63;
    public static final byte y = -128;
    public static final org.apache.commons.compress.archivers.zip.X z = new org.apache.commons.compress.archivers.zip.X(0);
    public final java.math.BigInteger a;

    public X(long j2) {
        this(java.math.BigInteger.valueOf(j2));
    }

    public static byte[] b(long j2) {
        return c(java.math.BigInteger.valueOf(j2));
    }

    public static byte[] c(java.math.BigInteger bigInteger) {
        long jLongValue = bigInteger.longValue();
        byte[] bArr = {(byte) (255 & jLongValue), (byte) ((65280 & jLongValue) >> 8), (byte) ((16711680 & jLongValue) >> 16), (byte) ((j & jLongValue) >> 24), (byte) ((m & jLongValue) >> 32), (byte) ((p & jLongValue) >> 40), (byte) ((s & jLongValue) >> 48), (byte) ((jLongValue & v) >> 56)};
        if (bigInteger.testBit(63)) {
            bArr[7] = (byte) (bArr[7] | y);
        }
        return bArr;
    }

    public static long e(byte[] bArr) {
        return f(bArr, 0);
    }

    public static long f(byte[] bArr, int i2) {
        return i(bArr, i2).longValue();
    }

    public static java.math.BigInteger h(byte[] bArr) {
        return i(bArr, 0);
    }

    public static java.math.BigInteger i(byte[] bArr, int i2) {
        int i3 = i2 + 7;
        java.math.BigInteger bigIntegerValueOf = java.math.BigInteger.valueOf(((bArr[i3] << 56) & v) + ((bArr[i2 + 6] << 48) & s) + ((bArr[i2 + 5] << 40) & p) + ((bArr[i2 + 4] << 32) & m) + ((bArr[i2 + 3] << 24) & j) + ((bArr[i2 + 2] << 16) & 16711680) + ((bArr[i2 + 1] << 8) & 65280) + (bArr[i2] & 255));
        return (bArr[i3] & y) == -128 ? bigIntegerValueOf.setBit(63) : bigIntegerValueOf;
    }

    public byte[] a() {
        return c(this.a);
    }

    public long d() {
        return this.a.longValue();
    }

    public boolean equals(java.lang.Object obj) {
        if (obj instanceof org.apache.commons.compress.archivers.zip.X) {
            return this.a.equals(((org.apache.commons.compress.archivers.zip.X) obj).g());
        }
        return false;
    }

    public java.math.BigInteger g() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public java.lang.String toString() {
        return "ZipEightByteInteger value: " + this.a;
    }

    public X(java.math.BigInteger bigInteger) {
        this.a = bigInteger;
    }

    public X(byte[] bArr) {
        this(bArr, 0);
    }

    public X(byte[] bArr, int i2) {
        this.a = i(bArr, i2);
    }
}
