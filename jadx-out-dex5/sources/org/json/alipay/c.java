package org.json.alipay;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class c {
    public int a;
    public java.io.Reader b;
    public char c;
    public boolean d;

    public c(java.io.Reader reader) {
        this.b = reader.markSupported() ? reader : new java.io.BufferedReader(reader);
        this.d = false;
        this.a = 0;
    }

    private java.lang.String a(int i) throws org.json.alipay.JSONException, java.io.IOException {
        if (i == 0) {
            return "";
        }
        char[] cArr = new char[i];
        int i2 = 0;
        if (this.d) {
            this.d = false;
            cArr[0] = this.c;
            i2 = 1;
        }
        while (i2 < i) {
            try {
                int i3 = this.b.read(cArr, i2, i - i2);
                if (i3 == -1) {
                    break;
                }
                i2 += i3;
            } catch (java.io.IOException e) {
                throw new org.json.alipay.JSONException(e);
            }
        }
        this.a += i2;
        if (i2 < i) {
            throw a("Substring bounds error");
        }
        this.c = cArr[i - 1];
        return new java.lang.String(cArr);
    }

    public final char b() throws org.json.alipay.JSONException, java.io.IOException {
        if (this.d) {
            this.d = false;
            char c = this.c;
            if (c != 0) {
                this.a++;
            }
            return c;
        }
        try {
            int i = this.b.read();
            if (i <= 0) {
                this.c = (char) 0;
                return (char) 0;
            }
            this.a++;
            char c2 = (char) i;
            this.c = c2;
            return c2;
        } catch (java.io.IOException e) {
            throw new org.json.alipay.JSONException(e);
        }
    }

    public final char c() {
        char cB;
        char cB2;
        char cB3;
        while (true) {
            cB = b();
            if (cB == '/') {
                char cB4 = b();
                if (cB4 == '*') {
                    while (true) {
                        char cB5 = b();
                        if (cB5 == 0) {
                            throw a("Unclosed comment");
                        }
                        if (cB5 == '*') {
                            if (b() != '/') {
                                a();
                            }
                        }
                    }
                } else {
                    if (cB4 != '/') {
                        a();
                        return '/';
                    }
                    do {
                        cB2 = b();
                        if (cB2 == '\n' || cB2 == '\r') {
                            break;
                        }
                    } while (cB2 != 0);
                }
            } else if (cB == '#') {
                do {
                    cB3 = b();
                    if (cB3 == '\n' || cB3 == '\r') {
                        break;
                    }
                } while (cB3 != 0);
            } else if (cB == 0 || cB > ' ') {
                break;
            }
        }
        return cB;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0146, code lost:
    
        throw a("Unterminated string");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object d() {
        java.lang.String strA;
        char c = c();
        if (c != '\"') {
            if (c != '[') {
                if (c == '{') {
                    a();
                    return new org.json.alipay.b(this);
                }
                if (c != '\'') {
                    if (c != '(') {
                        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                        char cB = c;
                        while (cB >= ' ' && ",:]}/\\\"[{;=#".indexOf(cB) < 0) {
                            stringBuffer.append(cB);
                            cB = b();
                        }
                        a();
                        java.lang.String strTrim = stringBuffer.toString().trim();
                        if (strTrim.equals("")) {
                            throw a("Missing value");
                        }
                        if (strTrim.equalsIgnoreCase("true")) {
                            return java.lang.Boolean.TRUE;
                        }
                        if (strTrim.equalsIgnoreCase("false")) {
                            return java.lang.Boolean.FALSE;
                        }
                        if (strTrim.equalsIgnoreCase("null")) {
                            return org.json.alipay.b.a;
                        }
                        if ((c < '0' || c > '9') && c != '.' && c != '-' && c != '+') {
                            return strTrim;
                        }
                        if (c == '0') {
                            try {
                                return (strTrim.length() <= 2 || !(strTrim.charAt(1) == 'x' || strTrim.charAt(1) == 'X')) ? new java.lang.Integer(java.lang.Integer.parseInt(strTrim, 8)) : new java.lang.Integer(java.lang.Integer.parseInt(strTrim.substring(2), 16));
                            } catch (java.lang.Exception unused) {
                            }
                        }
                        try {
                            try {
                                try {
                                    return new java.lang.Integer(strTrim);
                                } catch (java.lang.Exception unused2) {
                                    return new java.lang.Double(strTrim);
                                }
                            } catch (java.lang.Exception unused3) {
                                return new java.lang.Long(strTrim);
                            }
                        } catch (java.lang.Exception unused4) {
                            return strTrim;
                        }
                    }
                }
            }
            a();
            return new org.json.alipay.a(this);
        }
        java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
        while (true) {
            char cB2 = b();
            if (cB2 == 0 || cB2 == '\n' || cB2 == '\r') {
                break;
            }
            if (cB2 == '\\') {
                cB2 = b();
                if (cB2 == 'b') {
                    stringBuffer2.append('\b');
                } else if (cB2 == 'f') {
                    cB2 = '\f';
                } else if (cB2 == 'n') {
                    stringBuffer2.append('\n');
                } else if (cB2 != 'r') {
                    if (cB2 == 'x') {
                        strA = a(2);
                    } else if (cB2 == 't') {
                        cB2 = '\t';
                    } else if (cB2 == 'u') {
                        strA = a(4);
                    }
                    cB2 = (char) java.lang.Integer.parseInt(strA, 16);
                } else {
                    stringBuffer2.append('\r');
                }
            } else if (cB2 == c) {
                return stringBuffer2.toString();
            }
            stringBuffer2.append(cB2);
        }
    }

    public final java.lang.String toString() {
        return " at character " + this.a;
    }

    public c(java.lang.String str) {
        this(new java.io.StringReader(str));
    }

    public final org.json.alipay.JSONException a(java.lang.String str) {
        return new org.json.alipay.JSONException(str + toString());
    }

    public final void a() {
        int i;
        if (this.d || (i = this.a) <= 0) {
            throw new org.json.alipay.JSONException("Stepping back two steps is not supported");
        }
        this.a = i - 1;
        this.d = true;
    }
}
