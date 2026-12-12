package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e0 {
    public static final char[] a = new char[91];

    static {
        char c = 0;
        while (true) {
            char[] cArr = a;
            if (c >= cArr.length) {
                break;
            }
            cArr[c] = c;
            c = (char) (c + 1);
        }
        for (char c2 = 'A'; c2 <= 'Z'; c2 = (char) (c2 + 1)) {
            a[c2] = (char) (c2 + ' ');
        }
    }

    public static java.lang.String a(java.lang.String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return str;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(length);
        sb.append(java.lang.Character.toTitleCase(str.charAt(0)));
        sb.append(str.substring(1));
        return sb.toString();
    }

    public static int b(java.lang.String str, java.lang.String str2) {
        for (int i = 0; i < str.length() && i < str2.length(); i++) {
            int iK = k(str.charAt(i)) - k(str2.charAt(i));
            if (iK != 0) {
                return iK;
            }
        }
        return str.length() - str2.length();
    }

    public static int c(java.lang.String str, java.lang.String str2) {
        for (int i = 0; i < str.length() && i < str2.length(); i++) {
            int iCharAt = str.charAt(i) - str2.charAt(i);
            if (iCharAt != 0) {
                return iCharAt;
            }
        }
        return str.length() - str2.length();
    }

    public static boolean d(java.lang.String str, java.lang.String str2) {
        if (v60.Y.a(str, str2)) {
            return true;
        }
        if (str.length() != str2.length()) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (k(str.charAt(i)) != k(str2.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static boolean e(java.lang.String str) {
        return str == null || str.length() == 0;
    }

    public static java.lang.String f(java.util.Collection<java.lang.String> collection, java.lang.String str) {
        return g(collection, str, str);
    }

    public static java.lang.String g(java.util.Collection<java.lang.String> collection, java.lang.String str, java.lang.String str2) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int size = collection.size();
        int i = size - 1;
        java.util.Iterator<java.lang.String> it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            sb.append(it.next());
            if (i2 == size - 2) {
                sb.append(str2);
            } else if (i2 != i) {
                sb.append(str);
            }
            i2++;
        }
        return sb.toString();
    }

    public static java.lang.String h(java.lang.String str) {
        int i;
        int length = str.length();
        char[] cArr = new char[length];
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '\n') {
                if (cCharAt != '\r') {
                    cArr[i3] = cCharAt;
                    i3++;
                } else {
                    int i4 = i2 + 1;
                    if (i4 >= length || str.charAt(i4) != '\n') {
                        i = i3 + 1;
                        cArr[i3] = ' ';
                    } else {
                        cArr[i3] = ' ';
                        i3++;
                        i2 = i4;
                    }
                }
                i2++;
            } else {
                i = i3 + 1;
                cArr[i3] = ' ';
            }
            i3 = i;
            i2++;
        }
        return new java.lang.String(cArr, 0, i3);
    }

    public static boolean i(java.lang.String str) {
        if (str == null) {
            throw new java.lang.NullPointerException(P50.a.d().p4);
        }
        java.lang.Boolean boolJ = j(str);
        if (boolJ != null) {
            return boolJ.booleanValue();
        }
        throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().W7, str));
    }

    public static java.lang.Boolean j(java.lang.String str) {
        if (str == null) {
            return null;
        }
        if (d(org.eclipse.jgit.transport.C1336h1.K, str) || d("true", str) || d("1", str) || d(org.eclipse.jgit.transport.C1336h1.L, str)) {
            return java.lang.Boolean.TRUE;
        }
        if (d(org.eclipse.jgit.transport.C1336h1.N, str) || d("false", str) || d("0", str) || d(org.eclipse.jgit.transport.C1336h1.O, str)) {
            return java.lang.Boolean.FALSE;
        }
        return null;
    }

    public static char k(char c) {
        return c <= 'Z' ? a[c] : c;
    }

    public static java.lang.String l(java.lang.String str) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(k(str.charAt(i)));
        }
        return sb.toString();
    }
}
