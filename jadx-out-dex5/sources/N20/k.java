package n20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k implements m20.InterfaceC1118b, m20.InterfaceC1117a {
    public static final java.lang.String b = "UTF-8";
    public static final char[] c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final java.lang.String a;

    public k() {
        this.a = "UTF-8";
    }

    public static byte[] a(char[] cArr) throws m20.C1121e {
        int length = cArr.length;
        if ((length & 1) != 0) {
            throw new m20.C1121e("Odd number of characters.");
        }
        byte[] bArr = new byte[length >> 1];
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            int iH = (h(cArr[i], i) << 4) | h(cArr[i3], i3);
            i += 2;
            bArr[i2] = (byte) (iH & 255);
            i2++;
        }
        return bArr;
    }

    public static char[] b(byte[] bArr) {
        return c(bArr, true);
    }

    public static char[] c(byte[] bArr, boolean z) {
        return d(bArr, z ? c : d);
    }

    public static char[] d(byte[] bArr, char[] cArr) {
        char[] cArr2 = new char[bArr.length << 1];
        int i = 0;
        for (byte b2 : bArr) {
            int i2 = i + 1;
            cArr2[i] = cArr[(b2 & 240) >>> 4];
            i += 2;
            cArr2[i2] = cArr[b2 & 15];
        }
        return cArr2;
    }

    public static java.lang.String f(byte[] bArr) {
        return new java.lang.String(b(bArr));
    }

    public static int h(char c2, int i) throws m20.C1121e {
        int iDigit = java.lang.Character.digit(c2, 16);
        if (iDigit != -1) {
            return iDigit;
        }
        throw new m20.C1121e("Illegal hexadecimal character " + c2 + " at index " + i);
    }

    @Override // m20.InterfaceC1117a
    public byte[] decode(byte[] bArr) throws m20.C1121e {
        try {
            return a(new java.lang.String(bArr, g()).toCharArray());
        } catch (java.io.UnsupportedEncodingException e) {
            throw new m20.C1121e(e.getMessage(), e);
        }
    }

    @Override // m20.InterfaceC1118b
    public byte[] encode(byte[] bArr) {
        return n20.l.b(f(bArr), g());
    }

    public java.lang.String g() {
        return this.a;
    }

    public java.lang.String toString() {
        return super.toString() + "[charsetName=" + this.a + "]";
    }

    @Override // m20.InterfaceC1122f
    public java.lang.Object encode(java.lang.Object obj) throws m20.C1123g {
        try {
            return b(obj instanceof java.lang.String ? ((java.lang.String) obj).getBytes(g()) : (byte[]) obj);
        } catch (java.io.UnsupportedEncodingException e) {
            throw new m20.C1123g(e.getMessage(), e);
        } catch (java.lang.ClassCastException e2) {
            throw new m20.C1123g(e2.getMessage(), e2);
        }
    }

    public k(java.lang.String str) {
        this.a = str;
    }

    @Override // m20.InterfaceC1120d
    public java.lang.Object decode(java.lang.Object obj) throws m20.C1121e {
        try {
            return a(obj instanceof java.lang.String ? ((java.lang.String) obj).toCharArray() : (char[]) obj);
        } catch (java.lang.ClassCastException e) {
            throw new m20.C1121e(e.getMessage(), e);
        }
    }
}
