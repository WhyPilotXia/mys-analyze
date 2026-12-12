package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class J {
    public static int a(byte[] bArr, int i, int i2, int i3, byte[] bArr2, int i4, int i5, int i6) {
        int iC = c(bArr, i, i2, i3, bArr2, i4, i5, i6);
        return iC == 0 ? d(i3) - d(i6) : iC;
    }

    public static int b(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4, int i5) {
        return c(bArr, i, i2, 16384, bArr2, i3, i4, i5);
    }

    public static int c(byte[] bArr, int i, int i2, int i3, byte[] bArr2, int i4, int i5, int i6) {
        int iD;
        int iD2;
        while (i < i2 && i4 < i5) {
            int i7 = i + 1;
            int i8 = i4 + 1;
            int i9 = (bArr[i] & v60.C1740a.b) - (bArr2[i4] & v60.C1740a.b);
            if (i9 != 0) {
                return i9;
            }
            i = i7;
            i4 = i8;
        }
        if (i < i2) {
            iD = bArr[i] & v60.C1740a.b;
            iD2 = d(i6);
        } else {
            if (i4 >= i5) {
                return 0;
            }
            iD = d(i3);
            iD2 = bArr2[i4] & v60.C1740a.b;
        }
        return iD - iD2;
    }

    public static int d(int i) {
        return (i & 61440) == 16384 ? 47 : 0;
    }

    public static java.lang.String e(java.lang.String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        int length = str.length();
        if (str.charAt(str.length() - 1) != '/') {
            return str;
        }
        while (true) {
            int i = length - 1;
            if (str.charAt(length - 2) != '/') {
                return str.substring(0, i);
            }
            length = i;
        }
    }
}
