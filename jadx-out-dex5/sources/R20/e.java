package r20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e implements m20.InterfaceC1118b, m20.InterfaceC1117a, m20.i, m20.h {
    public static final int b = 16;
    public static final byte c = 37;
    public static final java.util.BitSet d = new java.util.BitSet(256);
    public java.lang.String a;

    static {
        for (int i = 97; i <= 122; i++) {
            d.set(i);
        }
        for (int i2 = 65; i2 <= 90; i2++) {
            d.set(i2);
        }
        for (int i3 = 48; i3 <= 57; i3++) {
            d.set(i3);
        }
        java.util.BitSet bitSet = d;
        bitSet.set(45);
        bitSet.set(95);
        bitSet.set(46);
        bitSet.set(42);
        bitSet.set(32);
    }

    public e() {
        this("UTF-8");
    }

    public static final byte[] b(byte[] bArr) throws m20.C1121e {
        if (bArr == null) {
            return null;
        }
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        int i = 0;
        while (i < bArr.length) {
            byte b2 = bArr[i];
            if (b2 == 43) {
                byteArrayOutputStream.write(32);
            } else if (b2 == 37) {
                try {
                    int iA = r20.f.a(bArr[i + 1]);
                    i += 2;
                    byteArrayOutputStream.write((char) ((iA << 4) + r20.f.a(bArr[i])));
                } catch (java.lang.ArrayIndexOutOfBoundsException e) {
                    throw new m20.C1121e("Invalid URL encoding: ", e);
                }
            } else {
                byteArrayOutputStream.write(b2);
            }
            i++;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static final byte[] d(java.util.BitSet bitSet, byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bitSet == null) {
            bitSet = d;
        }
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = bArr[i];
            if (i2 < 0) {
                i2 += 256;
            }
            if (bitSet.get(i2)) {
                if (i2 == 32) {
                    i2 = 43;
                }
                byteArrayOutputStream.write(i2);
            } else {
                byteArrayOutputStream.write(37);
                char upperCase = java.lang.Character.toUpperCase(java.lang.Character.forDigit((i2 >> 4) & 15, 16));
                char upperCase2 = java.lang.Character.toUpperCase(java.lang.Character.forDigit(i2 & 15, 16));
                byteArrayOutputStream.write(upperCase);
                byteArrayOutputStream.write(upperCase2);
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public java.lang.String a(java.lang.String str, java.lang.String str2) throws m20.C1121e, java.io.UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        return new java.lang.String(decode(n20.l.c(str)), str2);
    }

    public java.lang.String c(java.lang.String str, java.lang.String str2) throws java.io.UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        return n20.l.k(encode(str.getBytes(str2)));
    }

    @Override // m20.InterfaceC1117a
    public byte[] decode(byte[] bArr) throws m20.C1121e {
        return b(bArr);
    }

    @Override // m20.i
    public java.lang.String e(java.lang.String str) throws m20.C1123g {
        if (str == null) {
            return null;
        }
        try {
            return c(str, f());
        } catch (java.io.UnsupportedEncodingException e) {
            throw new m20.C1123g(e.getMessage(), e);
        }
    }

    @Override // m20.InterfaceC1118b
    public byte[] encode(byte[] bArr) {
        return d(d, bArr);
    }

    public java.lang.String f() {
        return this.a;
    }

    public java.lang.String g() {
        return this.a;
    }

    public e(java.lang.String str) {
        this.a = str;
    }

    @Override // m20.h
    public java.lang.String decode(java.lang.String str) throws m20.C1121e {
        if (str == null) {
            return null;
        }
        try {
            return a(str, f());
        } catch (java.io.UnsupportedEncodingException e) {
            throw new m20.C1121e(e.getMessage(), e);
        }
    }

    @Override // m20.InterfaceC1122f
    public java.lang.Object encode(java.lang.Object obj) throws m20.C1123g {
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            return encode((byte[]) obj);
        }
        if (obj instanceof java.lang.String) {
            return e((java.lang.String) obj);
        }
        throw new m20.C1123g("Objects of type " + obj.getClass().getName() + " cannot be URL encoded");
    }

    @Override // m20.InterfaceC1120d
    public java.lang.Object decode(java.lang.Object obj) throws m20.C1121e {
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            return decode((byte[]) obj);
        }
        if (obj instanceof java.lang.String) {
            return decode((java.lang.String) obj);
        }
        throw new m20.C1121e("Objects of type " + obj.getClass().getName() + " cannot be URL decoded");
    }
}
