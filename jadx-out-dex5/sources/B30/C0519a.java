package b30;

/* renamed from: b30.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0519a {
    public final java.io.PushbackInputStream a;

    public C0519a(java.io.ByteArrayInputStream byteArrayInputStream) {
        this.a = new java.io.PushbackInputStream(byteArrayInputStream);
    }

    public static java.io.ByteArrayOutputStream b(java.io.InputStream inputStream, java.lang.StringBuilder sb, java.util.Map<java.lang.String, java.lang.String> map) throws Z20.h, java.io.IOException {
        int i;
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        boolean z = sb == null;
        java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
        int i2 = inputStream.read();
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        while (i2 != -1) {
            if (!z3) {
                if (z5) {
                    if (i2 == 10 || i2 == 13) {
                        throw new Z20.h("Unterminated single quote in file");
                    }
                    if (i2 == 39) {
                        if (z8) {
                            byteArrayOutputStream.write(92);
                            i = 39;
                            z8 = false;
                        } else {
                            i = 39;
                            z5 = false;
                        }
                        byteArrayOutputStream.write(i);
                    } else if (i2 != 92) {
                        if (z8) {
                            byteArrayOutputStream.write(92);
                            z8 = false;
                        }
                        byteArrayOutputStream.write(i2);
                    } else {
                        if (z8) {
                            byteArrayOutputStream.write(92);
                            byteArrayOutputStream.write(92);
                            z8 = false;
                        }
                        z8 = true;
                    }
                } else if (z6) {
                    if (i2 == 10 || i2 == 13) {
                        throw new Z20.h("Unterminated string in file");
                    }
                    if (i2 == 34) {
                        if (z8) {
                            byteArrayOutputStream.write(92);
                            z8 = false;
                        } else {
                            z6 = false;
                        }
                        byteArrayOutputStream.write(34);
                    } else if (i2 != 92) {
                        if (z8) {
                            byteArrayOutputStream.write(92);
                            z8 = false;
                        }
                        byteArrayOutputStream.write(i2);
                    } else {
                        if (z8) {
                            byteArrayOutputStream.write(92);
                            byteArrayOutputStream.write(92);
                            z8 = false;
                        }
                        z8 = true;
                    }
                } else if (!z7) {
                    if (i2 == 34) {
                        if (z2) {
                            byteArrayOutputStream.write(47);
                        }
                        byteArrayOutputStream.write(i2);
                        z6 = true;
                    } else if (i2 != 35) {
                        if (i2 == 39) {
                            if (z2) {
                                byteArrayOutputStream.write(47);
                            }
                            byteArrayOutputStream.write(i2);
                            z5 = true;
                        } else if (i2 != 42) {
                            if (i2 != 47) {
                                if (z2) {
                                    byteArrayOutputStream.write(47);
                                }
                                byteArrayOutputStream.write(i2);
                                if (i2 != 32 && i2 != 9 && i2 != 13 && i2 != 10) {
                                    z = true;
                                }
                            } else {
                                if (z2) {
                                    byteArrayOutputStream.write(47);
                                }
                                z2 = true;
                            }
                        } else if (z2) {
                            z3 = true;
                        } else {
                            byteArrayOutputStream.write(i2);
                        }
                    } else {
                        if (map == null) {
                            throw new Z20.h("Unexpected preprocessor directive");
                        }
                        z7 = true;
                    }
                    z2 = false;
                } else if (i2 == 13 || i2 == 10) {
                    java.lang.String[] strArrC = c(sb2.toString());
                    if (strArrC.length < 2 || strArrC.length > 3) {
                        throw new Z20.h("Bad preprocessor directive");
                    }
                    if (!strArrC[0].equals("define")) {
                        throw new Z20.h("Invalid/unsupported preprocessor directive '" + strArrC[0] + "'");
                    }
                    map.put(strArrC[1], strArrC.length == 3 ? strArrC[2] : null);
                    sb2.setLength(0);
                    z7 = false;
                } else {
                    sb2.append((char) i2);
                }
                i2 = inputStream.read();
            } else if (i2 == 42) {
                if (z4 && !z) {
                    sb.append('*');
                }
                z4 = true;
            } else {
                if (i2 != 47) {
                    if (z4 && !z) {
                        sb.append('*');
                    }
                    if (!z) {
                        sb.append((char) i2);
                    }
                } else if (z4) {
                    z = true;
                    z3 = false;
                } else if (!z) {
                    sb.append((char) i2);
                }
                z4 = false;
            }
            i2 = inputStream.read();
        }
        if (z2) {
            byteArrayOutputStream.write(47);
        }
        if (z4) {
            byteArrayOutputStream.write(42);
        }
        if (z6) {
            throw new Z20.h("Unterminated string at the end of file");
        }
        if (z3) {
            throw new Z20.h("Unterminated comment at the end of file");
        }
        return byteArrayOutputStream;
    }

    public static java.lang.String[] c(java.lang.String str) {
        java.lang.String[] strArrSplit = str.split("[ \t]");
        int i = 0;
        for (java.lang.String str2 : strArrSplit) {
            if (str2 != null && !str2.isEmpty()) {
                i++;
            }
        }
        java.lang.String[] strArr = new java.lang.String[i];
        int i2 = 0;
        for (java.lang.String str3 : strArrSplit) {
            if (str3 != null && !str3.isEmpty()) {
                strArr[i2] = str3;
                i2++;
            }
        }
        return strArr;
    }

    public static void d(java.lang.StringBuilder sb, java.lang.String str) throws Z20.h {
        if (str.length() < 2) {
            throw new Z20.h("Parsing XPM file failed, string is too short");
        }
        if (str.charAt(0) != '\"' || str.charAt(str.length() - 1) != '\"') {
            throw new Z20.h("Parsing XPM file failed, string not surrounded by '\"'");
        }
        boolean z = false;
        int i = 1;
        while (i < str.length() - 1) {
            char cCharAt = str.charAt(i);
            if (z) {
                if (cCharAt == '\\') {
                    sb.append('\\');
                } else if (cCharAt == '\"') {
                    sb.append('\"');
                } else if (cCharAt == '\'') {
                    sb.append('\'');
                } else if (cCharAt == 'x') {
                    int i2 = i + 2;
                    if (i2 >= str.length()) {
                        throw new Z20.h("Parsing XPM file failed, hex constant in string too short");
                    }
                    try {
                        sb.append((char) java.lang.Integer.parseInt(str.charAt(i + 1) + java.lang.Character.toString(str.charAt(i2)), 16));
                        i = i2;
                    } catch (java.lang.NumberFormatException e) {
                        throw new Z20.h("Parsing XPM file failed, hex constant invalid", e);
                    }
                } else if (cCharAt == 'a') {
                    sb.append((char) 7);
                } else if (cCharAt == 'b') {
                    sb.append('\b');
                } else if (cCharAt == 'f') {
                    sb.append('\f');
                } else if (cCharAt == 'n') {
                    sb.append('\n');
                } else if (cCharAt == 'r') {
                    sb.append('\r');
                } else if (cCharAt == 't') {
                    sb.append('\t');
                } else if (cCharAt != 'v') {
                    switch (cCharAt) {
                        case '0':
                        case '1':
                        case '2':
                        case '3':
                        case '4':
                        case '5':
                        case '6':
                        case '7':
                            int i3 = i + 1;
                            int i4 = (i3 >= str.length() || '0' > str.charAt(i3) || str.charAt(i3) > '7') ? 1 : 2;
                            int i5 = i + 2;
                            if (i5 < str.length() && '0' <= str.charAt(i5) && str.charAt(i5) <= '7') {
                                i4++;
                            }
                            int iCharAt = 0;
                            for (int i6 = 0; i6 < i4; i6++) {
                                iCharAt = (iCharAt * 8) + (str.charAt(i + i6) - '0');
                            }
                            i += i4 - 1;
                            sb.append((char) iCharAt);
                            break;
                        default:
                            throw new Z20.h("Parsing XPM file failed, invalid escape sequence");
                    }
                } else {
                    sb.append((char) 11);
                }
                z = false;
            } else if (cCharAt == '\\') {
                z = true;
            } else {
                if (cCharAt == '\"') {
                    throw new Z20.h("Parsing XPM file failed, extra '\"' found in string");
                }
                sb.append(cCharAt);
            }
            i++;
        }
        if (z) {
            throw new Z20.h("Parsing XPM file failed, unterminated escape sequence found in string");
        }
    }

    public java.lang.String a() throws Z20.h, java.io.IOException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int i = this.a.read();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (i != -1) {
            if (z2) {
                if (i == 10 || i == 13) {
                    throw new Z20.h("Unterminated string in XPM file");
                }
                if (i == 34) {
                    sb.append('\"');
                    if (!z3) {
                        return sb.toString();
                    }
                } else if (i != 92) {
                    sb.append((char) i);
                } else {
                    sb.append('\\');
                    z3 = !z3;
                }
                z3 = false;
            } else if (z) {
                if (!java.lang.Character.isLetterOrDigit(i) && i != 95) {
                    this.a.unread(i);
                    return sb.toString();
                }
                sb.append((char) i);
            } else if (i == 34) {
                sb.append('\"');
                z2 = true;
            } else if (java.lang.Character.isLetterOrDigit(i) || i == 95) {
                sb.append((char) i);
                z = true;
            } else {
                if (i == 123 || i == 125 || i == 91 || i == 93 || i == 42 || i == 59 || i == 61 || i == 44) {
                    sb.append((char) i);
                    return sb.toString();
                }
                if (i != 32 && i != 9 && i != 13 && i != 10) {
                    throw new Z20.h("Unhandled/invalid character '" + ((char) i) + "' found in XPM file");
                }
            }
            i = this.a.read();
        }
        if (z) {
            return sb.toString();
        }
        if (z2) {
            throw new Z20.h("Unterminated string ends XMP file");
        }
        return null;
    }
}
