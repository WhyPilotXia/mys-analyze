package r20;

/* renamed from: r20.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1513b extends r20.d implements m20.i, m20.h {
    public static final java.util.BitSet f;
    public static final byte g = 32;
    public static final byte h = 95;
    public final java.lang.String d;
    public boolean e;

    static {
        java.util.BitSet bitSet = new java.util.BitSet(256);
        f = bitSet;
        bitSet.set(32);
        bitSet.set(33);
        bitSet.set(34);
        bitSet.set(35);
        bitSet.set(36);
        bitSet.set(37);
        bitSet.set(38);
        bitSet.set(39);
        bitSet.set(40);
        bitSet.set(41);
        bitSet.set(42);
        bitSet.set(43);
        bitSet.set(44);
        bitSet.set(45);
        bitSet.set(46);
        bitSet.set(47);
        for (int i = 48; i <= 57; i++) {
            f.set(i);
        }
        java.util.BitSet bitSet2 = f;
        bitSet2.set(58);
        bitSet2.set(59);
        bitSet2.set(60);
        bitSet2.set(62);
        bitSet2.set(64);
        for (int i2 = 65; i2 <= 90; i2++) {
            f.set(i2);
        }
        java.util.BitSet bitSet3 = f;
        bitSet3.set(91);
        bitSet3.set(92);
        bitSet3.set(93);
        bitSet3.set(94);
        bitSet3.set(96);
        for (int i3 = 97; i3 <= 122; i3++) {
            f.set(i3);
        }
        java.util.BitSet bitSet4 = f;
        bitSet4.set(123);
        bitSet4.set(124);
        bitSet4.set(125);
        bitSet4.set(U50.C0402m0.m);
    }

    public C1513b() {
        this("UTF-8");
    }

    @Override // r20.d
    public byte[] b(byte[] bArr) throws m20.C1121e {
        if (bArr == null) {
            return null;
        }
        for (byte b : bArr) {
            if (b == 95) {
                byte[] bArr2 = new byte[bArr.length];
                for (int i = 0; i < bArr.length; i++) {
                    byte b2 = bArr[i];
                    if (b2 != 95) {
                        bArr2[i] = b2;
                    } else {
                        bArr2[i] = 32;
                    }
                }
                return r20.c.b(bArr2);
            }
        }
        return r20.c.b(bArr);
    }

    @Override // r20.d
    public byte[] c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArrF = r20.c.f(f, bArr);
        if (this.e) {
            for (int i = 0; i < bArrF.length; i++) {
                if (bArrF[i] == 32) {
                    bArrF[i] = h;
                }
            }
        }
        return bArrF;
    }

    @Override // m20.h
    public java.lang.String decode(java.lang.String str) throws m20.C1121e {
        if (str == null) {
            return null;
        }
        try {
            return a(str);
        } catch (java.io.UnsupportedEncodingException e) {
            throw new m20.C1121e(e.getMessage(), e);
        }
    }

    @Override // m20.i
    public java.lang.String e(java.lang.String str) throws m20.C1123g {
        if (str == null) {
            return null;
        }
        return g(str, h());
    }

    @Override // m20.InterfaceC1122f
    public java.lang.Object encode(java.lang.Object obj) throws m20.C1123g {
        if (obj == null) {
            return null;
        }
        if (obj instanceof java.lang.String) {
            return e((java.lang.String) obj);
        }
        throw new m20.C1123g("Objects of type " + obj.getClass().getName() + " cannot be encoded using Q codec");
    }

    @Override // r20.d
    public java.lang.String f() {
        return "Q";
    }

    public java.lang.String g(java.lang.String str, java.lang.String str2) throws m20.C1123g {
        if (str == null) {
            return null;
        }
        try {
            return d(str, str2);
        } catch (java.io.UnsupportedEncodingException e) {
            throw new m20.C1123g(e.getMessage(), e);
        }
    }

    public java.lang.String h() {
        return this.d;
    }

    public boolean i() {
        return this.e;
    }

    public void j(boolean z) {
        this.e = z;
    }

    public C1513b(java.lang.String str) {
        this.e = false;
        this.d = str;
    }

    @Override // m20.InterfaceC1120d
    public java.lang.Object decode(java.lang.Object obj) throws m20.C1121e {
        if (obj == null) {
            return null;
        }
        if (obj instanceof java.lang.String) {
            return decode((java.lang.String) obj);
        }
        throw new m20.C1121e("Objects of type " + obj.getClass().getName() + " cannot be decoded using Q codec");
    }
}
