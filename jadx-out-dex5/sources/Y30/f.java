package Y30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f implements Y30.c {
    public static final int a = 36;
    public static final int b = 1;
    public static final int c = 26;
    public static final int d = 38;
    public static final int e = 700;
    public static final int f = 72;
    public static final int g = 128;
    public static final char h = '-';
    public static final java.lang.String i = "xn--";

    @Override // Y30.c
    public java.lang.String a(java.lang.String str) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str.length());
        java.util.StringTokenizer stringTokenizer = new java.util.StringTokenizer(str, ".");
        while (stringTokenizer.hasMoreTokens()) {
            java.lang.String strNextToken = stringTokenizer.nextToken();
            if (sb.length() > 0) {
                sb.append('.');
            }
            if (strNextToken.startsWith(i)) {
                strNextToken = c(strNextToken.substring(4));
            }
            sb.append(strNextToken);
        }
        return sb.toString();
    }

    public final int b(int i2, int i3, boolean z) {
        int i4 = z ? i2 / e : i2 / 2;
        int i5 = i4 + (i4 / i3);
        int i6 = 0;
        while (i5 > 455) {
            i5 /= 35;
            i6 += 36;
        }
        return i6 + ((i5 * 36) / (i5 + 38));
    }

    public java.lang.String c(java.lang.String str) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str.length());
        int iLastIndexOf = str.lastIndexOf(45);
        int length = 128;
        int iB = 72;
        if (iLastIndexOf != -1) {
            sb.append(str.subSequence(0, iLastIndexOf));
            str = str.substring(iLastIndexOf + 1);
        }
        int i2 = 0;
        while (str.length() > 0) {
            int i3 = 36;
            int i4 = i2;
            int i5 = 1;
            while (str.length() != 0) {
                char cCharAt = str.charAt(0);
                str = str.substring(1);
                int iD = d(cCharAt);
                i4 += iD * i5;
                int i6 = i3 <= iB + 1 ? 1 : i3 >= iB + 26 ? 26 : i3 - iB;
                if (iD < i6) {
                    break;
                }
                i5 *= 36 - i6;
                i3 += 36;
            }
            iB = b(i4 - i2, sb.length() + 1, i2 == 0);
            length += i4 / (sb.length() + 1);
            int length2 = i4 % (sb.length() + 1);
            sb.insert(length2, (char) length);
            i2 = length2 + 1;
        }
        return sb.toString();
    }

    public final int d(char c2) {
        if (c2 >= 'A' && c2 <= 'Z') {
            return c2 - 'A';
        }
        if (c2 >= 'a' && c2 <= 'z') {
            return c2 - 'a';
        }
        if (c2 >= '0' && c2 <= '9') {
            return c2 - 22;
        }
        throw new java.lang.IllegalArgumentException("illegal digit: " + c2);
    }
}
