package Y20;

/* renamed from: Y20.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0465a {
    public static final int a = 255;

    public static boolean a(byte[] bArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (bArr[i2] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean b(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4) {
        return c(bArr, i, i2, bArr2, i3, i4, false);
    }

    public static boolean c(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4, boolean z) {
        int i5 = i2 < i4 ? i2 : i4;
        for (int i6 = 0; i6 < i5; i6++) {
            if (bArr[i + i6] != bArr2[i3 + i6]) {
                return false;
            }
        }
        if (i2 == i4) {
            return true;
        }
        if (!z) {
            return false;
        }
        if (i2 > i4) {
            while (i4 < i2) {
                if (bArr[i + i4] != 0) {
                    return false;
                }
                i4++;
            }
        } else {
            while (i2 < i4) {
                if (bArr2[i3 + i2] != 0) {
                    return false;
                }
                i2++;
            }
        }
        return true;
    }

    public static boolean d(byte[] bArr, byte[] bArr2) {
        return c(bArr, 0, bArr.length, bArr2, 0, bArr2.length, false);
    }

    public static boolean e(byte[] bArr, byte[] bArr2, boolean z) {
        return c(bArr, 0, bArr.length, bArr2, 0, bArr2.length, z);
    }

    public static boolean f(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4) {
        return c(bArr, i, i2, bArr2, i3, i4, true);
    }

    public static boolean g(java.lang.String str, byte[] bArr) {
        return h(str, bArr, 0, bArr.length);
    }

    public static boolean h(java.lang.String str, byte[] bArr, int i, int i2) {
        byte[] bytes = str.getBytes(java.nio.charset.StandardCharsets.US_ASCII);
        return c(bytes, 0, bytes.length, bArr, i, i2, false);
    }

    public static java.lang.String i(java.lang.String str) {
        java.lang.Character.UnicodeBlock unicodeBlockOf;
        char[] charArray = str.toCharArray();
        char[] cArrCopyOf = charArray.length <= 255 ? charArray : java.util.Arrays.copyOf(charArray, 255);
        if (charArray.length > 255) {
            for (int i = N20.h.m; i < 255; i++) {
                cArrCopyOf[i] = '.';
            }
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (char c : cArrCopyOf) {
            if (java.lang.Character.isISOControl(c) || (unicodeBlockOf = java.lang.Character.UnicodeBlock.of(c)) == null || unicodeBlockOf == java.lang.Character.UnicodeBlock.SPECIALS) {
                sb.append('?');
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static byte[] j(java.lang.String str) {
        return str.getBytes(java.nio.charset.StandardCharsets.US_ASCII);
    }

    public static java.lang.String k(byte[] bArr) {
        return new java.lang.String(bArr, java.nio.charset.StandardCharsets.US_ASCII);
    }

    public static java.lang.String l(byte[] bArr, int i, int i2) {
        return new java.lang.String(bArr, i, i2, java.nio.charset.StandardCharsets.US_ASCII);
    }

    public static java.lang.String m(t20.InterfaceC1576a interfaceC1576a) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(interfaceC1576a.isDirectory() ? 'd' : Y30.f.h);
        java.lang.String string = java.lang.Long.toString(interfaceC1576a.getSize());
        sb.append(' ');
        for (int i = 7; i > string.length(); i--) {
            sb.append(' ');
        }
        sb.append(string);
        sb.append(' ');
        sb.append(interfaceC1576a.getName());
        return sb.toString();
    }
}
