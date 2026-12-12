package O50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e {
    public static final java.lang.String b = "\\p{javaDigit}\\p{javaLetter}";
    public static final java.util.List<java.lang.String> a = java.util.Arrays.asList("alnum", "alpha", "blank", "cntrl", "digit", "graph", "lower", "print", "punct", "space", "upper", "xdigit", "word");
    public static final java.util.List<java.lang.String> c = java.util.Arrays.asList("\\p{Alnum}", "\\p{javaLetter}", "\\p{Blank}", "\\p{Cntrl}", "\\p{javaDigit}", "[\\p{Graph}\\p{javaDigit}\\p{javaLetter}]", "\\p{Ll}", "[\\p{Print}\\p{javaDigit}\\p{javaLetter}]", "\\p{Punct}", "\\p{Space}", "\\p{Lu}", "\\p{XDigit}", "[\\p{javaDigit}\\p{javaLetter}_]");
    public static final java.util.regex.Pattern d = java.util.regex.Pattern.compile("\\[\\[[.=]\\w+[.=]\\]\\]");

    public enum a {
        LEADING_ASTERISK_ONLY,
        TRAILING_ASTERISK_ONLY,
        COMPLEX,
        NONE;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static O50.e.a[] valuesCustom() {
            O50.e.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            O50.e.a[] aVarArr = new O50.e.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public static java.lang.String a(char[] cArr) {
        int i = 0;
        while (true) {
            java.util.List<java.lang.String> list = a;
            if (i >= list.size()) {
                return null;
            }
            java.lang.String str = list.get(i);
            for (int i2 = 0; i2 < str.length(); i2++) {
                if (cArr[i2] != str.charAt(i2)) {
                    break;
                }
            }
            return c.get(i);
            i++;
        }
    }

    public static O50.e.a b(java.lang.String str) {
        if (h(str)) {
            return O50.e.a.COMPLEX;
        }
        int iIndexOf = str.indexOf(42);
        return iIndexOf < 0 ? O50.e.a.NONE : iIndexOf == str.length() + (-1) ? O50.e.a.TRAILING_ASTERISK_ONLY : str.lastIndexOf(42) == 0 ? O50.e.a.LEADING_ASTERISK_ONLY : O50.e.a.COMPLEX;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0167 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static java.util.regex.Pattern c(java.lang.String str) throws H50.r {
        if (d.matcher(str).find()) {
            throw new H50.r("Collating symbols [[.a.]] or equivalence class expressions [[=a=]] are not supported", str);
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str.length());
        char[] cArr = new char[6];
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '!') {
                if (cCharAt == '$') {
                    if (z || i > 0) {
                        sb.append(cCharAt);
                    } else {
                        sb.append('\\');
                        sb.append(cCharAt);
                    }
                } else if (cCharAt == ':') {
                    if (i > 0 && l(sb) == '[' && java.lang.Character.isLetter(k(str, i2))) {
                        z2 = true;
                    }
                    sb.append(f40.C0860a.d);
                } else if (cCharAt != '?') {
                    if (cCharAt != '-') {
                        if (cCharAt != '.') {
                            switch (cCharAt) {
                                case '(':
                                case ')':
                                case '+':
                                    break;
                                case '*':
                                    if (z || i > 0) {
                                        sb.append(cCharAt);
                                        break;
                                    } else {
                                        sb.append('.');
                                        sb.append(cCharAt);
                                        break;
                                    }
                                default:
                                    switch (cCharAt) {
                                        case '[':
                                            if (i > 0) {
                                                if (!z) {
                                                    sb.append('\\');
                                                }
                                                sb.append('[');
                                                z3 = true;
                                                break;
                                            } else {
                                                if (!z) {
                                                    i++;
                                                    z3 = false;
                                                }
                                                sb.append('[');
                                                break;
                                            }
                                        case '\\':
                                            if (i > 0) {
                                                char cK = k(str, i2);
                                                if (cK == ']' || cK == '[') {
                                                    z3 = true;
                                                }
                                            } else {
                                                char cK2 = k(str, i2);
                                                if (cK2 == '\\' || cK2 == '[' || cK2 == '?' || cK2 == '*' || cK2 == ' ' || l(sb) == '\\') {
                                                }
                                            }
                                            sb.append(cCharAt);
                                            break;
                                        case A30.f.z1 /* 93 */:
                                            if (z) {
                                                sb.append(']');
                                            } else if (i <= 0) {
                                                sb.append('\\');
                                                sb.append(']');
                                            } else {
                                                char cL = l(sb);
                                                if ((cL != '[' || z3) && cL != '^') {
                                                    if (z2) {
                                                        java.lang.String strA = a(cArr);
                                                        if (strA != null) {
                                                            sb.setLength(sb.length() - 4);
                                                            sb.append(strA);
                                                        }
                                                        m(cArr);
                                                        z2 = false;
                                                    } else {
                                                        i--;
                                                        sb.append(']');
                                                    }
                                                    z3 = false;
                                                    break;
                                                } else {
                                                    sb.append('\\');
                                                    sb.append(']');
                                                }
                                            }
                                            z3 = true;
                                            break;
                                        default:
                                            switch (cCharAt) {
                                                case '{':
                                                case '|':
                                                case '}':
                                                    break;
                                                default:
                                                    if (z2) {
                                                        n(cArr, cCharAt);
                                                        break;
                                                    } else {
                                                        sb.append(cCharAt);
                                                        break;
                                                    }
                                            }
                                        case F20.a.g /* 94 */:
                                            break;
                                    }
                            }
                        } else if (z) {
                            sb.append(cCharAt);
                        } else {
                            sb.append('\\');
                            sb.append('.');
                        }
                    } else if (i <= 0) {
                        sb.append(Y30.f.h);
                    } else if (k(str, i2) == ']') {
                        sb.append('\\');
                        sb.append(cCharAt);
                    } else {
                        sb.append(cCharAt);
                    }
                } else if (z || i > 0) {
                    sb.append(cCharAt);
                } else {
                    sb.append('.');
                }
            } else if (i <= 0 || l(sb) != '[') {
                sb.append(cCharAt);
            } else {
                sb.append('^');
            }
            z = cCharAt == '\\';
        }
        if (i > 0) {
            throw new H50.r("Not closed bracket?", str);
        }
        try {
            return java.util.regex.Pattern.compile(sb.toString(), 32);
        } catch (java.util.regex.PatternSyntaxException e) {
            throw new H50.r(java.text.MessageFormat.format(P50.a.d().V5, str), str, e);
        }
    }

    public static int d(java.lang.String str, char c2, boolean z) {
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int iIndexOf = str.indexOf(c2, i);
            if (iIndexOf == -1) {
                break;
            }
            if (!z || (iIndexOf != 0 && iIndexOf != length - 1)) {
                i2++;
            }
            i = iIndexOf + 1;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static java.lang.String e(java.lang.String str) {
        if (str.indexOf(92) < 0) {
            return str;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str.length());
        int i = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\\') {
                sb.append(cCharAt);
            } else {
                int i2 = i + 1;
                if (i2 != str.length()) {
                    char cCharAt2 = str.charAt(i2);
                    if (cCharAt2 == '\\') {
                        sb.append(cCharAt);
                        i = i2;
                    } else if (!f(cCharAt2)) {
                    }
                }
            }
            i++;
        }
        return sb.toString();
    }

    public static boolean f(char c2) {
        return c2 == '?' || c2 == '*' || c2 == '[';
    }

    public static char g(java.lang.Character ch) {
        if (ch == null) {
            return '/';
        }
        return ch.charValue();
    }

    public static boolean h(java.lang.String str) {
        int i;
        if (str.indexOf(91) != -1 || str.indexOf(63) != -1) {
            return true;
        }
        int iIndexOf = str.indexOf(92);
        return iIndexOf >= 0 && str.length() != (i = iIndexOf + 1) && f(str.charAt(i));
    }

    public static boolean i(java.lang.String str) {
        for (int length = str.length() - 1; length >= 0; length--) {
            char cCharAt = str.charAt(length);
            if (!java.lang.Character.isWhitespace(cCharAt)) {
                return cCharAt == '/';
            }
        }
        return false;
    }

    public static boolean j(java.lang.String str) {
        return str.indexOf(42) != -1 || h(str);
    }

    public static char k(java.lang.String str, int i) {
        int i2 = i + 1;
        if (i2 >= str.length()) {
            return (char) 0;
        }
        return str.charAt(i2);
    }

    public static char l(java.lang.StringBuilder sb) {
        if (sb.length() > 0) {
            return sb.charAt(sb.length() - 1);
        }
        return (char) 0;
    }

    public static void m(char[] cArr) {
        for (int i = 0; i < cArr.length; i++) {
            cArr[i] = 0;
        }
    }

    public static void n(char[] cArr, char c2) {
        for (int i = 0; i < cArr.length; i++) {
            if (cArr[i] == 0) {
                cArr[i] = c2;
                return;
            }
        }
    }

    public static java.util.List<java.lang.String> o(java.lang.String str, char c2) {
        int iD = d(str, c2, true);
        if (iD < 1) {
            throw new java.lang.IllegalStateException("Pattern must have at least two segments: " + str);
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(iD);
        int i = 0;
        while (true) {
            int iIndexOf = str.indexOf(c2, i);
            if (iIndexOf == -1) {
                break;
            }
            if (iIndexOf - i > 0) {
                if (i == 1) {
                    arrayList.add(str.substring(i - 1, iIndexOf));
                } else if (iIndexOf == str.length() - 1) {
                    arrayList.add(str.substring(i, iIndexOf + 1));
                } else {
                    arrayList.add(str.substring(i, iIndexOf));
                }
            }
            i = iIndexOf + 1;
        }
        if (i < str.length()) {
            arrayList.add(str.substring(i));
        }
        return arrayList;
    }

    public static java.lang.String p(java.lang.String str, char c2) {
        int length = str.length() - 1;
        while (length >= 0) {
            if (str.charAt(length) != c2) {
                return length == str.length() + (-1) ? str : str.substring(0, length + 1);
            }
            length--;
        }
        return "";
    }

    public static java.lang.String q(java.lang.String str) {
        int length = str.length() - 1;
        while (length >= 0) {
            if (!java.lang.Character.isWhitespace(str.charAt(length))) {
                return length == str.length() + (-1) ? str : str.substring(0, length + 1);
            }
            length--;
        }
        return "";
    }
}
