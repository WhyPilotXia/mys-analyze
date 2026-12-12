package H60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k {
    public static final int a = -1;
    public static final java.lang.String b = "";
    public static final int c = 36;
    public static final char[] d = {v40.C1658g.c, v40.C1658g.b};
    public static final java.util.HashMap<java.lang.String, java.lang.String> e = new java.util.HashMap<>();
    public static final H60.f.a f = new H60.f.a();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[H60.k.b.values().length];
            a = iArr;
            try {
                iArr[H60.k.b.ascii.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[H60.k.b.utf.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
        }
    }

    public enum b {
        ascii,
        utf,
        fallback;

        public static H60.k.b byName(java.lang.String str) {
            return str.equals("US-ASCII") ? ascii : str.startsWith("UTF-") ? utf : fallback;
        }
    }

    public enum c {
        xhtml(H60.l.a, 4),
        base(H60.l.b, 106),
        extended(H60.l.c, 2125);

        private int[] codeKeys;
        private int[] codeVals;
        private java.lang.String[] nameKeys;
        private java.lang.String[] nameVals;

        c(java.lang.String str, int i) {
            H60.k.k(this, str, i);
        }

        private int size() {
            return this.nameKeys.length;
        }

        public int codepointForName(java.lang.String str) {
            int iBinarySearch = java.util.Arrays.binarySearch(this.nameKeys, str);
            if (iBinarySearch >= 0) {
                return this.codeVals[iBinarySearch];
            }
            return -1;
        }

        public java.lang.String nameForCodepoint(int i) {
            int iBinarySearch = java.util.Arrays.binarySearch(this.codeKeys, i);
            if (iBinarySearch < 0) {
                return "";
            }
            java.lang.String[] strArr = this.nameVals;
            if (iBinarySearch < strArr.length - 1) {
                int i2 = iBinarySearch + 1;
                if (this.codeKeys[i2] == i) {
                    return strArr[i2];
                }
            }
            return strArr[iBinarySearch];
        }
    }

    public static void b(java.lang.Appendable appendable, H60.k.c cVar, int i) throws java.io.IOException {
        java.lang.String strNameForCodepoint = cVar.nameForCodepoint(i);
        if ("".equals(strNameForCodepoint)) {
            appendable.append("&#x").append(java.lang.Integer.toHexString(i)).append(v40.C1658g.b);
        } else {
            appendable.append('&').append(strNameForCodepoint).append(v40.C1658g.b);
        }
    }

    public static boolean c(H60.k.b bVar, char c2, java.nio.charset.CharsetEncoder charsetEncoder) {
        int i = H60.k.a.a[bVar.ordinal()];
        if (i == 1) {
            return c2 < 128;
        }
        if (i != 2) {
            return charsetEncoder.canEncode(c2);
        }
        return true;
    }

    public static int d(java.lang.String str, int[] iArr) {
        java.lang.String str2 = e.get(str);
        if (str2 != null) {
            iArr[0] = str2.codePointAt(0);
            iArr[1] = str2.codePointAt(1);
            return 2;
        }
        int iCodepointForName = H60.k.c.extended.codepointForName(str);
        if (iCodepointForName == -1) {
            return 0;
        }
        iArr[0] = iCodepointForName;
        return 1;
    }

    public static java.lang.String e(java.lang.String str) {
        return f(str, f);
    }

    public static java.lang.String f(java.lang.String str, H60.f.a aVar) {
        if (str == null) {
            return "";
        }
        java.lang.StringBuilder sbB = G60.f.b();
        try {
            g(sbB, str, aVar, false, false, false, false);
            return G60.f.q(sbB);
        } catch (java.io.IOException e2) {
            throw new E60.d(e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void g(java.lang.Appendable appendable, java.lang.String str, H60.f.a aVar, boolean z, boolean z2, boolean z3, boolean z4) throws java.io.IOException {
        H60.k.c cVarG = aVar.g();
        java.nio.charset.CharsetEncoder charsetEncoderE = aVar.e();
        H60.k.b bVar = aVar.d;
        int length = str.length();
        int iCharCount = 0;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (z2) {
                if (!G60.f.j(iCodePointAt)) {
                    if (z5) {
                        appendable.append(' ');
                        z5 = false;
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    z6 = true;
                    if (iCodePointAt >= 65536) {
                    }
                } else if ((!z3 || z6) && !z7) {
                    if (z4) {
                        z5 = true;
                    } else {
                        appendable.append(' ');
                        z7 = true;
                    }
                }
            } else if (iCodePointAt >= 65536) {
                char c2 = (char) iCodePointAt;
                if (c2 == '\t' || c2 == '\n' || c2 == '\r') {
                    appendable.append(c2);
                } else if (c2 != '\"') {
                    if (c2 == '&') {
                        appendable.append("&amp;");
                    } else if (c2 != '<') {
                        if (c2 != '>') {
                            if (c2 != 160) {
                                if (c2 < ' ' || !c(bVar, c2, charsetEncoderE)) {
                                    b(appendable, cVarG, iCodePointAt);
                                } else {
                                    appendable.append(c2);
                                }
                            } else if (cVarG != H60.k.c.xhtml) {
                                appendable.append("&nbsp;");
                            } else {
                                appendable.append("&#xa0;");
                            }
                        } else if (z) {
                            appendable.append(c2);
                        } else {
                            appendable.append("&gt;");
                        }
                    } else if (!z || cVarG == H60.k.c.xhtml || aVar.q() == H60.f.a.EnumC0028a.xml) {
                        appendable.append("&lt;");
                    } else {
                        appendable.append(c2);
                    }
                } else if (z) {
                    appendable.append("&quot;");
                } else {
                    appendable.append(c2);
                }
            } else {
                java.lang.String str2 = new java.lang.String(java.lang.Character.toChars(iCodePointAt));
                if (charsetEncoderE.canEncode(str2)) {
                    appendable.append(str2);
                } else {
                    b(appendable, cVarG, iCodePointAt);
                }
            }
            iCharCount += java.lang.Character.charCount(iCodePointAt);
        }
    }

    public static java.lang.String h(java.lang.String str) {
        java.lang.String str2 = e.get(str);
        if (str2 != null) {
            return str2;
        }
        int iCodepointForName = H60.k.c.extended.codepointForName(str);
        return iCodepointForName != -1 ? new java.lang.String(new int[]{iCodepointForName}, 0, 1) : "";
    }

    public static boolean i(java.lang.String str) {
        return H60.k.c.base.codepointForName(str) != -1;
    }

    public static boolean j(java.lang.String str) {
        return H60.k.c.extended.codepointForName(str) != -1;
    }

    public static void k(H60.k.c cVar, java.lang.String str, int i) {
        int i2;
        cVar.nameKeys = new java.lang.String[i];
        cVar.codeVals = new int[i];
        cVar.codeKeys = new int[i];
        cVar.nameVals = new java.lang.String[i];
        org.jsoup.parser.a aVar = new org.jsoup.parser.a(str);
        int i3 = 0;
        while (!aVar.x()) {
            try {
                java.lang.String strP = aVar.p('=');
                aVar.a();
                int i4 = java.lang.Integer.parseInt(aVar.r(d), 36);
                char cV = aVar.v();
                aVar.a();
                if (cV == ',') {
                    i2 = java.lang.Integer.parseInt(aVar.p(v40.C1658g.b), 36);
                    aVar.a();
                } else {
                    i2 = -1;
                }
                int i5 = java.lang.Integer.parseInt(aVar.p('&'), 36);
                aVar.a();
                cVar.nameKeys[i3] = strP;
                cVar.codeVals[i3] = i4;
                cVar.codeKeys[i5] = i4;
                cVar.nameVals[i5] = strP;
                if (i2 != -1) {
                    e.put(strP, new java.lang.String(new int[]{i4, i2}, 0, 2));
                }
                i3++;
            } catch (java.lang.Throwable th) {
                aVar.d();
                throw th;
            }
        }
        F60.f.g(i3 == i, "Unexpected count of entities loaded");
        aVar.d();
    }

    public static java.lang.String l(java.lang.String str) {
        return m(str, false);
    }

    public static java.lang.String m(java.lang.String str, boolean z) {
        return org.jsoup.parser.g.u(str, z);
    }
}
