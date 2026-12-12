package p20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g implements m20.i {
    public static final java.lang.String b = "AEIOU";
    public static final java.lang.String c = "EIY";
    public static final java.lang.String d = "CSPTG";
    public int a = 4;

    public int a() {
        return this.a;
    }

    public final boolean b(int i, int i2) {
        return i2 + 1 == i;
    }

    public boolean c(java.lang.String str, java.lang.String str2) {
        return h(str).equals(h(str2));
    }

    public final boolean d(java.lang.StringBuffer stringBuffer, int i, char c2) {
        return i >= 0 && i < stringBuffer.length() - 1 && stringBuffer.charAt(i + 1) == c2;
    }

    @Override // m20.i
    public java.lang.String e(java.lang.String str) {
        return h(str);
    }

    @Override // m20.InterfaceC1122f
    public java.lang.Object encode(java.lang.Object obj) throws m20.C1123g {
        if (obj instanceof java.lang.String) {
            return h((java.lang.String) obj);
        }
        throw new m20.C1123g("Parameter supplied to Metaphone encode is not of type java.lang.String");
    }

    public final boolean f(java.lang.StringBuffer stringBuffer, int i, char c2) {
        return i > 0 && i < stringBuffer.length() && stringBuffer.charAt(i - 1) == c2;
    }

    public final boolean g(java.lang.StringBuffer stringBuffer, int i) {
        return b.indexOf(stringBuffer.charAt(i)) >= 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x020b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public java.lang.String h(java.lang.String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        if (str.length() == 1) {
            return str.toUpperCase(java.util.Locale.ENGLISH);
        }
        char[] charArray = str.toUpperCase(java.util.Locale.ENGLISH).toCharArray();
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer(40);
        java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer(10);
        int i = 0;
        char c2 = charArray[0];
        if (c2 != 'A') {
            if (c2 == 'G' || c2 == 'K' || c2 == 'P') {
                if (charArray[1] == 'N') {
                    stringBuffer.append(charArray, 1, charArray.length - 1);
                } else {
                    stringBuffer.append(charArray);
                }
            } else if (c2 == 'W') {
                char c3 = charArray[1];
                if (c3 == 'R') {
                    stringBuffer.append(charArray, 1, charArray.length - 1);
                } else if (c3 == 'H') {
                    stringBuffer.append(charArray, 1, charArray.length - 1);
                    stringBuffer.setCharAt(0, 'W');
                } else {
                    stringBuffer.append(charArray);
                }
            } else if (c2 != 'X') {
                stringBuffer.append(charArray);
            } else {
                charArray[0] = 'S';
                stringBuffer.append(charArray);
            }
        } else if (charArray[1] == 'E') {
            stringBuffer.append(charArray, 1, charArray.length - 1);
        } else {
            stringBuffer.append(charArray);
        }
        int length = stringBuffer.length();
        while (stringBuffer2.length() < a() && i < length) {
            char cCharAt = stringBuffer.charAt(i);
            if (cCharAt == 'C' || !f(stringBuffer, i, cCharAt)) {
                switch (cCharAt) {
                    case 'A':
                    case A30.f.r1 /* 69 */:
                    case A30.f.t1 /* 73 */:
                    case A30.f.v1 /* 79 */:
                    case 'U':
                        if (i == 0) {
                            stringBuffer2.append(cCharAt);
                            break;
                        }
                        break;
                    case M60.a.h /* 66 */:
                        if (!f(stringBuffer, i, 'M') || !b(length, i)) {
                            stringBuffer2.append(cCharAt);
                            break;
                        }
                        break;
                    case M60.a.i /* 67 */:
                        if (!f(stringBuffer, i, 'S') || b(length, i) || c.indexOf(stringBuffer.charAt(i + 1)) < 0) {
                            if (!i(stringBuffer, i, "CIA")) {
                                if (!b(length, i) && c.indexOf(stringBuffer.charAt(i + 1)) >= 0) {
                                    stringBuffer2.append('S');
                                    break;
                                } else if ((f(stringBuffer, i, 'S') && d(stringBuffer, i, 'H')) || !d(stringBuffer, i, 'H')) {
                                    stringBuffer2.append('K');
                                    break;
                                } else if (i != 0 || length < 3 || !g(stringBuffer, 2)) {
                                    stringBuffer2.append('X');
                                    break;
                                } else {
                                    stringBuffer2.append('K');
                                    break;
                                }
                            } else {
                                stringBuffer2.append('X');
                                break;
                            }
                        }
                        break;
                    case 'D':
                        if (b(length, i + 1) || !d(stringBuffer, i, 'G')) {
                            stringBuffer2.append('T');
                            break;
                        } else {
                            int i2 = i + 2;
                            if (c.indexOf(stringBuffer.charAt(i2)) >= 0) {
                                stringBuffer2.append('J');
                                i = i2;
                                break;
                            }
                        }
                        break;
                    case 'F':
                    case 'J':
                    case n20.AbstractC1172g.l /* 76 */:
                    case A30.f.u1 /* 77 */:
                    case 'N':
                    case 'R':
                        stringBuffer2.append(cCharAt);
                        break;
                    case A30.f.s1 /* 71 */:
                        int i3 = i + 1;
                        if ((!b(length, i3) || !d(stringBuffer, i, 'H')) && ((b(length, i3) || !d(stringBuffer, i, 'H') || g(stringBuffer, i + 2)) && (i <= 0 || (!i(stringBuffer, i, "GN") && !i(stringBuffer, i, "GNED"))))) {
                            boolean zF = f(stringBuffer, i, 'G');
                            if (!b(length, i) && c.indexOf(stringBuffer.charAt(i3)) >= 0 && !zF) {
                                stringBuffer2.append('J');
                                break;
                            } else {
                                stringBuffer2.append('K');
                                break;
                            }
                        }
                        break;
                    case 'H':
                        if (!b(length, i) && ((i <= 0 || d.indexOf(stringBuffer.charAt(i - 1)) < 0) && g(stringBuffer, i + 1))) {
                            stringBuffer2.append('H');
                            break;
                        }
                        break;
                    case 'K':
                        if (i <= 0 || !f(stringBuffer, i, 'C')) {
                            stringBuffer2.append(cCharAt);
                            break;
                        }
                        break;
                    case A30.f.w1 /* 80 */:
                        if (!d(stringBuffer, i, 'H')) {
                            stringBuffer2.append(cCharAt);
                            break;
                        } else {
                            stringBuffer2.append('F');
                            break;
                        }
                    case 'Q':
                        stringBuffer2.append('K');
                        break;
                    case 'S':
                        if (!i(stringBuffer, i, "SH") && !i(stringBuffer, i, "SIO") && !i(stringBuffer, i, "SIA")) {
                            stringBuffer2.append('S');
                            break;
                        } else {
                            stringBuffer2.append('X');
                            break;
                        }
                        break;
                    case 'T':
                        if (!i(stringBuffer, i, "TIA") && !i(stringBuffer, i, "TIO")) {
                            if (!i(stringBuffer, i, "TCH")) {
                                if (!i(stringBuffer, i, "TH")) {
                                    stringBuffer2.append('T');
                                    break;
                                } else {
                                    stringBuffer2.append('0');
                                    break;
                                }
                            }
                        } else {
                            stringBuffer2.append('X');
                            break;
                        }
                        break;
                    case 'V':
                        stringBuffer2.append('F');
                        break;
                    case 'W':
                    case A30.f.y1 /* 89 */:
                        if (!b(length, i) && g(stringBuffer, i + 1)) {
                            stringBuffer2.append(cCharAt);
                            break;
                        }
                        break;
                    case A30.f.x1 /* 88 */:
                        stringBuffer2.append('K');
                        stringBuffer2.append('S');
                        break;
                    case 'Z':
                        stringBuffer2.append('S');
                        break;
                }
                i++;
            } else {
                i++;
            }
            if (stringBuffer2.length() > a()) {
                stringBuffer2.setLength(a());
            }
        }
        return stringBuffer2.toString();
    }

    public final boolean i(java.lang.StringBuffer stringBuffer, int i, java.lang.String str) {
        if (i < 0 || (str.length() + i) - 1 >= stringBuffer.length()) {
            return false;
        }
        return stringBuffer.substring(i, str.length() + i).equals(str);
    }

    public void j(int i) {
        this.a = i;
    }
}
