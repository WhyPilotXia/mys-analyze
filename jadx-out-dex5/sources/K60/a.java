package K60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a implements org.xmlpull.v1.XmlPullParser {
    public static final java.lang.String I = "Unexpected EOF";
    public static final java.lang.String J = "Wrong event type";
    public static final int K = 999;
    public static final int L = 998;
    public java.lang.String C;
    public int E;
    public boolean F;
    public boolean G;
    public boolean H;
    public java.lang.Object a;
    public java.lang.String b;
    public java.lang.Boolean c;
    public boolean d;
    public boolean e;
    public java.util.Hashtable f;
    public int g;
    public java.io.Reader k;
    public java.lang.String l;
    public char[] m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int s;
    public int t;
    public boolean u;
    public java.lang.String v;
    public java.lang.String w;
    public java.lang.String x;
    public boolean y;
    public int z;
    public java.lang.String[] h = new java.lang.String[16];
    public java.lang.String[] i = new java.lang.String[8];
    public int[] j = new int[4];
    public char[] r = new char[128];
    public java.lang.String[] A = new java.lang.String[16];
    public int B = 0;
    public int[] D = new int[2];

    public a() {
        this.m = new char[java.lang.Runtime.getRuntime().freeMemory() >= e60.r.f ? 8192 : 128];
    }

    public final boolean c() throws org.xmlpull.v1.XmlPullParserException {
        int i;
        java.lang.String strSubstring;
        int i2 = 0;
        boolean z = false;
        while (true) {
            i = this.z;
            if (i2 >= (i << 2)) {
                break;
            }
            java.lang.String str = this.A[i2 + 2];
            int iIndexOf = str.indexOf(58);
            if (iIndexOf != -1) {
                java.lang.String strSubstring2 = str.substring(0, iIndexOf);
                strSubstring = str.substring(iIndexOf + 1);
                str = strSubstring2;
            } else if (str.equals(F60.h.a.g)) {
                strSubstring = null;
            } else {
                i2 += 4;
            }
            if (str.equals(F60.h.a.g)) {
                int[] iArr = this.j;
                int i3 = this.g;
                int i4 = iArr[i3];
                iArr[i3] = i4 + 1;
                int i5 = i4 << 1;
                java.lang.String[] strArrD = d(this.i, i5 + 2);
                this.i = strArrD;
                strArrD[i5] = strSubstring;
                java.lang.String[] strArr = this.A;
                int i6 = i2 + 3;
                strArrD[i5 + 1] = strArr[i6];
                if (strSubstring != null && strArr[i6].equals("")) {
                    e("illegal empty namespace");
                }
                java.lang.String[] strArr2 = this.A;
                int i7 = this.z - 1;
                this.z = i7;
                java.lang.System.arraycopy(strArr2, i2 + 4, strArr2, i2, (i7 << 2) - i2);
                i2 -= 4;
            } else {
                z = true;
            }
            i2 += 4;
        }
        if (z) {
            for (int i8 = (i << 2) - 4; i8 >= 0; i8 -= 4) {
                int i9 = i8 + 2;
                java.lang.String str2 = this.A[i9];
                int iIndexOf2 = str2.indexOf(58);
                if (iIndexOf2 == 0 && !this.e) {
                    java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                    stringBuffer.append("illegal attribute name: ");
                    stringBuffer.append(str2);
                    stringBuffer.append(" at ");
                    stringBuffer.append(this);
                    throw new java.lang.RuntimeException(stringBuffer.toString());
                }
                if (iIndexOf2 != -1) {
                    java.lang.String strSubstring3 = str2.substring(0, iIndexOf2);
                    java.lang.String strSubstring4 = str2.substring(iIndexOf2 + 1);
                    java.lang.String namespace = getNamespace(strSubstring3);
                    if (namespace == null && !this.e) {
                        java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
                        stringBuffer2.append("Undefined Prefix: ");
                        stringBuffer2.append(strSubstring3);
                        stringBuffer2.append(" in ");
                        stringBuffer2.append(this);
                        throw new java.lang.RuntimeException(stringBuffer2.toString());
                    }
                    java.lang.String[] strArr3 = this.A;
                    strArr3[i8] = namespace;
                    strArr3[i8 + 1] = strSubstring3;
                    strArr3[i9] = strSubstring4;
                }
            }
        }
        int iIndexOf3 = this.x.indexOf(58);
        if (iIndexOf3 == 0) {
            java.lang.StringBuffer stringBuffer3 = new java.lang.StringBuffer();
            stringBuffer3.append("illegal tag name: ");
            stringBuffer3.append(this.x);
            e(stringBuffer3.toString());
        }
        if (iIndexOf3 != -1) {
            this.w = this.x.substring(0, iIndexOf3);
            this.x = this.x.substring(iIndexOf3 + 1);
        }
        java.lang.String namespace2 = getNamespace(this.w);
        this.v = namespace2;
        if (namespace2 == null) {
            if (this.w != null) {
                java.lang.StringBuffer stringBuffer4 = new java.lang.StringBuffer();
                stringBuffer4.append("undefined prefix: ");
                stringBuffer4.append(this.w);
                e(stringBuffer4.toString());
            }
            this.v = "";
        }
        return z;
    }

    public final java.lang.String[] d(java.lang.String[] strArr, int i) {
        if (strArr.length >= i) {
            return strArr;
        }
        java.lang.String[] strArr2 = new java.lang.String[i + 16];
        java.lang.System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        return strArr2;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void defineEntityReplacementText(java.lang.String str, java.lang.String str2) throws org.xmlpull.v1.XmlPullParserException {
        java.util.Hashtable hashtable = this.f;
        if (hashtable == null) {
            throw new java.lang.RuntimeException("entity replacement text must be defined after setInput!");
        }
        hashtable.put(str, str2);
    }

    public final void e(java.lang.String str) throws org.xmlpull.v1.XmlPullParserException {
        if (!this.e) {
            f(str);
        } else if (this.C == null) {
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append("ERR: ");
            stringBuffer.append(str);
            this.C = stringBuffer.toString();
        }
    }

    public final void f(java.lang.String str) throws org.xmlpull.v1.XmlPullParserException {
        if (str.length() >= 100) {
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append(str.substring(0, 100));
            stringBuffer.append(b60.C0535b.h);
            str = stringBuffer.toString();
        }
        throw new org.xmlpull.v1.XmlPullParserException(str, this, null);
    }

    public final java.lang.String g(int i) {
        return new java.lang.String(this.r, i, this.s - i);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getAttributeCount() {
        return this.z;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getAttributeName(int i) {
        if (i < this.z) {
            return this.A[(i << 2) + 2];
        }
        throw new java.lang.IndexOutOfBoundsException();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getAttributeNamespace(int i) {
        if (i < this.z) {
            return this.A[i << 2];
        }
        throw new java.lang.IndexOutOfBoundsException();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getAttributePrefix(int i) {
        if (i < this.z) {
            return this.A[(i << 2) + 1];
        }
        throw new java.lang.IndexOutOfBoundsException();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getAttributeType(int i) {
        return "CDATA";
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getAttributeValue(int i) {
        if (i < this.z) {
            return this.A[(i << 2) + 3];
        }
        throw new java.lang.IndexOutOfBoundsException();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getColumnNumber() {
        return this.q;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getDepth() {
        return this.g;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getEventType() throws org.xmlpull.v1.XmlPullParserException {
        return this.t;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean getFeature(java.lang.String str) {
        if (org.xmlpull.v1.XmlPullParser.FEATURE_PROCESS_NAMESPACES.equals(str)) {
            return this.d;
        }
        if (h(str, false, "relaxed")) {
            return this.e;
        }
        return false;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getInputEncoding() {
        return this.l;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getLineNumber() {
        return this.p;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getName() {
        return this.x;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getNamespace() {
        return this.v;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getNamespaceCount(int i) {
        if (i <= this.g) {
            return this.j[i];
        }
        throw new java.lang.IndexOutOfBoundsException();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getNamespacePrefix(int i) {
        return this.i[i << 1];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getNamespaceUri(int i) {
        return this.i[(i << 1) + 1];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getPositionDescription() {
        java.lang.String text;
        int i = this.t;
        java.lang.String[] strArr = org.xmlpull.v1.XmlPullParser.TYPES;
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer(i < strArr.length ? strArr[i] : "unknown");
        stringBuffer.append(' ');
        int i2 = this.t;
        if (i2 == 2 || i2 == 3) {
            if (this.y) {
                stringBuffer.append("(empty) ");
            }
            stringBuffer.append('<');
            if (this.t == 3) {
                stringBuffer.append('/');
            }
            if (this.w != null) {
                java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
                stringBuffer2.append("{");
                stringBuffer2.append(this.v);
                stringBuffer2.append("}");
                stringBuffer2.append(this.w);
                stringBuffer2.append(":");
                stringBuffer.append(stringBuffer2.toString());
            }
            stringBuffer.append(this.x);
            int i3 = this.z << 2;
            for (int i4 = 0; i4 < i3; i4 += 4) {
                stringBuffer.append(' ');
                int i5 = i4 + 1;
                if (this.A[i5] != null) {
                    java.lang.StringBuffer stringBuffer3 = new java.lang.StringBuffer();
                    stringBuffer3.append("{");
                    stringBuffer3.append(this.A[i4]);
                    stringBuffer3.append("}");
                    stringBuffer3.append(this.A[i5]);
                    stringBuffer3.append(":");
                    stringBuffer.append(stringBuffer3.toString());
                }
                java.lang.StringBuffer stringBuffer4 = new java.lang.StringBuffer();
                stringBuffer4.append(this.A[i4 + 2]);
                stringBuffer4.append("='");
                stringBuffer4.append(this.A[i4 + 3]);
                stringBuffer4.append("'");
                stringBuffer.append(stringBuffer4.toString());
            }
            stringBuffer.append('>');
        } else if (i2 != 7) {
            if (i2 != 4) {
                text = getText();
            } else if (this.u) {
                text = "(whitespace)";
            } else {
                text = getText();
                if (text.length() > 16) {
                    java.lang.StringBuffer stringBuffer5 = new java.lang.StringBuffer();
                    stringBuffer5.append(text.substring(0, 16));
                    stringBuffer5.append("...");
                    text = stringBuffer5.toString();
                }
            }
            stringBuffer.append(text);
        }
        java.lang.StringBuffer stringBuffer6 = new java.lang.StringBuffer();
        stringBuffer6.append("@");
        stringBuffer6.append(this.p);
        stringBuffer6.append(":");
        stringBuffer6.append(this.q);
        stringBuffer.append(stringBuffer6.toString());
        if (this.a != null) {
            stringBuffer.append(" in ");
            stringBuffer.append(this.a);
        } else if (this.k != null) {
            stringBuffer.append(" in ");
            stringBuffer.append(this.k.toString());
        }
        return stringBuffer.toString();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getPrefix() {
        return this.w;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.Object getProperty(java.lang.String str) {
        if (h(str, true, "xmldecl-version")) {
            return this.b;
        }
        if (h(str, true, "xmldecl-standalone")) {
            return this.c;
        }
        if (!h(str, true, "location")) {
            return null;
        }
        java.lang.Object obj = this.a;
        return obj != null ? obj : this.k.toString();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getText() {
        int i = this.t;
        if (i < 4 || (i == 6 && this.G)) {
            return null;
        }
        return g(0);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public char[] getTextCharacters(int[] iArr) {
        int i = this.t;
        if (i < 4) {
            iArr[0] = -1;
            iArr[1] = -1;
            return null;
        }
        if (i == 6) {
            iArr[0] = 0;
            iArr[1] = this.x.length();
            return this.x.toCharArray();
        }
        iArr[0] = 0;
        iArr[1] = this.s;
        return this.r;
    }

    public final boolean h(java.lang.String str, boolean z, java.lang.String str2) {
        if (str.startsWith("http://xmlpull.org/v1/doc/")) {
            return str.substring(z ? 42 : 40).equals(str2);
        }
        return false;
    }

    public final void i() throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        int iL;
        if (this.k == null) {
            f("No Input specified");
        }
        if (this.t == 3) {
            this.g--;
        }
        do {
            this.z = -1;
            if (this.y) {
                this.y = false;
                this.t = 3;
                return;
            }
            if (this.C != null) {
                for (int i = 0; i < this.C.length(); i++) {
                    p(this.C.charAt(i));
                }
                this.C = null;
                this.t = 9;
                return;
            }
            if (this.e && (this.B > 0 || (n(0) == -1 && this.g > 0))) {
                int i2 = (this.g - 1) << 2;
                this.t = 3;
                java.lang.String[] strArr = this.h;
                this.v = strArr[i2];
                this.w = strArr[i2 + 1];
                this.x = strArr[i2 + 2];
                if (this.B != 1) {
                    java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                    stringBuffer.append("missing end tag /");
                    stringBuffer.append(this.x);
                    stringBuffer.append(" inserted");
                    this.C = stringBuffer.toString();
                }
                int i3 = this.B;
                if (i3 > 0) {
                    this.B = i3 - 1;
                    return;
                }
                return;
            }
            this.w = null;
            this.x = null;
            this.v = null;
            int iO = o();
            this.t = iO;
            if (iO == 1) {
                return;
            }
            if (iO == 2) {
                m(false);
                return;
            }
            if (iO == 3) {
                k();
                return;
            }
            if (iO == 4) {
                r(60, !this.H);
                if (this.g == 0 && this.u) {
                    this.t = 7;
                    return;
                }
                return;
            }
            if (iO == 6) {
                q();
                return;
            } else {
                iL = l(this.H);
                this.t = iL;
            }
        } while (iL == 998);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean isAttributeDefault(int i) {
        return false;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean isEmptyElementTag() throws org.xmlpull.v1.XmlPullParserException {
        if (this.t != 2) {
            f("Wrong event type");
        }
        return this.y;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean isWhitespace() throws org.xmlpull.v1.XmlPullParserException {
        int i = this.t;
        if (i != 4 && i != 7 && i != 5) {
            f("Wrong event type");
        }
        return this.u;
    }

    public final void j(boolean z) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        int i = 1;
        boolean z2 = false;
        while (true) {
            int iS = s();
            if (iS == -1) {
                e("Unexpected EOF");
                return;
            }
            if (iS == 39) {
                z2 = !z2;
            } else if (iS != 60) {
                if (iS == 62 && !z2 && i - 1 == 0) {
                    return;
                }
            } else if (!z2) {
                i++;
            }
            if (z) {
                p(iS);
            }
        }
    }

    public final void k() throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        s();
        s();
        this.x = u();
        v();
        t('>');
        int i = this.g;
        int i2 = (i - 1) << 2;
        if (i == 0) {
            e("element stack empty");
            this.t = 9;
            return;
        }
        int i3 = i2 + 3;
        if (!this.x.equals(this.h[i3])) {
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append("expected: /");
            stringBuffer.append(this.h[i3]);
            stringBuffer.append(" read: ");
            stringBuffer.append(this.x);
            e(stringBuffer.toString());
            int i4 = i2;
            while (i4 >= 0 && !this.x.toLowerCase().equals(this.h[i4 + 3].toLowerCase())) {
                this.B++;
                i4 -= 4;
            }
            if (i4 < 0) {
                this.B = 0;
                this.t = 9;
                return;
            }
        }
        java.lang.String[] strArr = this.h;
        this.v = strArr[i2];
        this.w = strArr[i2 + 1];
        this.x = strArr[i2 + 2];
    }

    public final int l(boolean z) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        java.lang.String string;
        java.lang.String str;
        int i;
        int i2;
        java.lang.Boolean bool;
        s();
        int iS = s();
        if (iS == 63) {
            if ((n(0) == 120 || n(0) == 88) && (n(1) == 109 || n(1) == 77)) {
                if (z) {
                    p(n(0));
                    p(n(1));
                }
                s();
                s();
                if ((n(0) == 108 || n(0) == 76) && n(1) <= 32) {
                    if (this.p != 1 || this.q > 4) {
                        e("PI must not start with xml");
                    }
                    m(true);
                    int i3 = 2;
                    if (this.z < 1 || !"version".equals(this.A[2])) {
                        e("version expected");
                    }
                    java.lang.String[] strArr = this.A;
                    this.b = strArr[3];
                    if (1 >= this.z || !"encoding".equals(strArr[6])) {
                        i3 = 1;
                    } else {
                        this.l = this.A[7];
                    }
                    if (i3 < this.z) {
                        int i4 = i3 * 4;
                        if ("standalone".equals(this.A[i4 + 2])) {
                            java.lang.String str2 = this.A[i4 + 3];
                            if (org.eclipse.jgit.transport.C1336h1.K.equals(str2)) {
                                bool = new java.lang.Boolean(true);
                            } else if (org.eclipse.jgit.transport.C1336h1.N.equals(str2)) {
                                bool = new java.lang.Boolean(false);
                            } else {
                                java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                                stringBuffer.append("illegal standalone value: ");
                                stringBuffer.append(str2);
                                e(stringBuffer.toString());
                                i3++;
                            }
                            this.c = bool;
                            i3++;
                        }
                    }
                    if (i3 != this.z) {
                        e("illegal xmldecl");
                    }
                    this.u = true;
                    this.s = 0;
                    return L;
                }
            }
            str = "";
            i2 = 8;
            i = 63;
        } else {
            if (iS != 33) {
                java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
                stringBuffer2.append("illegal: <");
                stringBuffer2.append(iS);
                string = stringBuffer2.toString();
                e(string);
                return 9;
            }
            if (n(0) == 45) {
                str = "--";
                i2 = 9;
                i = 45;
            } else if (n(0) == 91) {
                str = "[CDATA[";
                i2 = 5;
                i = 93;
                z = true;
            } else {
                str = "DOCTYPE";
                i = -1;
                i2 = 10;
            }
        }
        for (int i5 = 0; i5 < str.length(); i5++) {
            t(str.charAt(i5));
        }
        if (i2 == 10) {
            j(z);
        } else {
            int i6 = 0;
            while (true) {
                int iS2 = s();
                if (iS2 == -1) {
                    string = "Unexpected EOF";
                    break;
                }
                if (z) {
                    p(iS2);
                }
                if ((i == 63 || iS2 == i) && n(0) == i && n(1) == 62) {
                    if (i == 45 && i6 == 45) {
                        e("illegal comment delimiter: --->");
                    }
                    s();
                    s();
                    if (z && i != 63) {
                        this.s--;
                    }
                } else {
                    i6 = iS2;
                }
            }
        }
        return i2;
    }

    public final void m(boolean z) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        if (!z) {
            s();
        }
        this.x = u();
        this.z = 0;
        while (true) {
            v();
            int iN = n(0);
            if (!z) {
                if (iN != 47) {
                    if (iN == 62 && !z) {
                        s();
                        break;
                    }
                } else {
                    this.y = true;
                    s();
                    v();
                    t('>');
                    break;
                }
            } else if (iN == 63) {
                s();
                t('>');
                return;
            }
            if (iN == -1) {
                e("Unexpected EOF");
                return;
            }
            java.lang.String strU = u();
            if (strU.length() == 0) {
                e("attr name expected");
                break;
            }
            int i = this.z;
            this.z = i + 1;
            int i2 = i << 2;
            java.lang.String[] strArrD = d(this.A, i2 + 4);
            this.A = strArrD;
            strArrD[i2] = "";
            int i3 = i2 + 2;
            strArrD[i2 + 1] = null;
            int i4 = i2 + 3;
            strArrD[i3] = strU;
            v();
            if (n(0) != 61) {
                java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                stringBuffer.append("Attr.value missing f. ");
                stringBuffer.append(strU);
                e(stringBuffer.toString());
                this.A[i4] = "1";
            } else {
                t('=');
                v();
                int iN2 = n(0);
                if (iN2 == 39 || iN2 == 34) {
                    s();
                } else {
                    e("attr value delimiter missing!");
                    iN2 = 32;
                }
                int i5 = this.s;
                r(iN2, true);
                this.A[i4] = g(i5);
                this.s = i5;
                if (iN2 != 32) {
                    s();
                }
            }
        }
        int i6 = this.g;
        this.g = i6 + 1;
        int i7 = i6 << 2;
        java.lang.String[] strArrD2 = d(this.h, i7 + 4);
        this.h = strArrD2;
        strArrD2[i7 + 3] = this.x;
        int i8 = this.g;
        int[] iArr = this.j;
        if (i8 >= iArr.length) {
            int[] iArr2 = new int[i8 + 4];
            java.lang.System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.j = iArr2;
        }
        int[] iArr3 = this.j;
        int i9 = this.g;
        iArr3[i9] = iArr3[i9 - 1];
        if (this.d) {
            c();
        } else {
            this.v = "";
        }
        java.lang.String[] strArr = this.h;
        strArr[i7] = this.v;
        strArr[i7 + 1] = this.w;
        strArr[i7 + 2] = this.x;
    }

    public final int n(int i) throws java.io.IOException {
        int i2;
        while (i >= this.E) {
            char[] cArr = this.m;
            if (cArr.length <= 1) {
                i2 = this.k.read();
            } else {
                int i3 = this.n;
                if (i3 < this.o) {
                    this.n = i3 + 1;
                    i2 = cArr[i3];
                } else {
                    int i4 = this.k.read(cArr, 0, cArr.length);
                    this.o = i4;
                    int i5 = i4 <= 0 ? -1 : this.m[0];
                    this.n = 1;
                    i2 = i5;
                }
            }
            if (i2 == 13) {
                this.F = true;
                int[] iArr = this.D;
                int i6 = this.E;
                this.E = i6 + 1;
                iArr[i6] = 10;
            } else {
                if (i2 != 10) {
                    int[] iArr2 = this.D;
                    int i7 = this.E;
                    this.E = i7 + 1;
                    iArr2[i7] = i2;
                } else if (!this.F) {
                    int[] iArr3 = this.D;
                    int i8 = this.E;
                    this.E = i8 + 1;
                    iArr3[i8] = 10;
                }
                this.F = false;
            }
        }
        return this.D[i];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int next() throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        this.s = 0;
        this.u = true;
        this.H = false;
        int i = 9999;
        while (true) {
            i();
            int i2 = this.t;
            if (i2 < i) {
                i = i2;
            }
            if (i <= 6 && (i < 4 || o() < 4)) {
                break;
            }
        }
        this.t = i;
        if (i > 4) {
            this.t = 4;
        }
        return this.t;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int nextTag() throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        next();
        if (this.t == 4 && this.u) {
            next();
        }
        int i = this.t;
        if (i != 3 && i != 2) {
            f("unexpected type");
        }
        return this.t;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String nextText() throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        java.lang.String text;
        if (this.t != 2) {
            f("precondition: START_TAG");
        }
        next();
        if (this.t == 4) {
            text = getText();
            next();
        } else {
            text = "";
        }
        if (this.t != 3) {
            f("END_TAG expected");
        }
        return text;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int nextToken() throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        this.u = true;
        this.s = 0;
        this.H = true;
        i();
        return this.t;
    }

    public final int o() throws java.io.IOException {
        int iN = n(0);
        if (iN == -1) {
            return 1;
        }
        if (iN == 38) {
            return 6;
        }
        if (iN != 60) {
            return 4;
        }
        int iN2 = n(1);
        if (iN2 == 33) {
            return K;
        }
        if (iN2 == 47) {
            return 3;
        }
        if (iN2 != 63) {
            return 2;
        }
        return K;
    }

    public final void p(int i) {
        this.u &= i <= 32;
        int i2 = this.s;
        char[] cArr = this.r;
        if (i2 == cArr.length) {
            char[] cArr2 = new char[((i2 * 4) / 3) + 4];
            java.lang.System.arraycopy(cArr, 0, cArr2, 0, i2);
            this.r = cArr2;
        }
        char[] cArr3 = this.r;
        int i3 = this.s;
        this.s = i3 + 1;
        cArr3[i3] = (char) i;
    }

    public final void q() throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        p(s());
        int i = this.s;
        while (true) {
            int iS = s();
            if (iS == 59) {
                java.lang.String strG = g(i);
                this.s = i - 1;
                if (this.H && this.t == 6) {
                    this.x = strG;
                }
                if (strG.charAt(0) == '#') {
                    p(strG.charAt(1) == 'x' ? java.lang.Integer.parseInt(strG.substring(2), 16) : java.lang.Integer.parseInt(strG.substring(1)));
                    return;
                }
                java.lang.String str = (java.lang.String) this.f.get(strG);
                boolean z = str == null;
                this.G = z;
                if (!z) {
                    for (int i2 = 0; i2 < str.length(); i2++) {
                        p(str.charAt(i2));
                    }
                    return;
                } else {
                    if (this.H) {
                        return;
                    }
                    java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                    stringBuffer.append("unresolved: &");
                    stringBuffer.append(strG);
                    stringBuffer.append(";");
                    e(stringBuffer.toString());
                    return;
                }
            }
            if (iS < 128 && ((iS < 48 || iS > 57) && ((iS < 97 || iS > 122) && ((iS < 65 || iS > 90) && iS != 95 && iS != 45 && iS != 35)))) {
                if (!this.e) {
                    e("unterminated entity ref");
                }
                if (iS != -1) {
                    p(iS);
                    return;
                }
                return;
            }
            p(iS);
        }
    }

    public final void r(int i, boolean z) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        int iN = n(0);
        int i2 = 0;
        while (iN != -1 && iN != i) {
            int iS = 32;
            if (i == 32 && (iN <= 32 || iN == 62)) {
                return;
            }
            if (iN != 38) {
                if (iN == 10 && this.t == 2) {
                    s();
                } else {
                    iS = s();
                }
                p(iS);
            } else if (!z) {
                return;
            } else {
                q();
            }
            if (iN == 62 && i2 >= 2 && i != 93) {
                e("Illegal: ]]>");
            }
            i2 = iN == 93 ? i2 + 1 : 0;
            iN = n(0);
        }
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void require(int i, java.lang.String str, java.lang.String str2) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        if (i == this.t && ((str == null || str.equals(getNamespace())) && (str2 == null || str2.equals(getName())))) {
            return;
        }
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append("expected: ");
        stringBuffer.append(org.xmlpull.v1.XmlPullParser.TYPES[i]);
        stringBuffer.append(" {");
        stringBuffer.append(str);
        stringBuffer.append("}");
        stringBuffer.append(str2);
        f(stringBuffer.toString());
    }

    public final int s() throws java.io.IOException {
        int iN;
        if (this.E == 0) {
            iN = n(0);
        } else {
            int[] iArr = this.D;
            int i = iArr[0];
            iArr[0] = iArr[1];
            iN = i;
        }
        this.E--;
        this.q++;
        if (iN == 10) {
            this.p++;
            this.q = 1;
        }
        return iN;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setFeature(java.lang.String str, boolean z) throws org.xmlpull.v1.XmlPullParserException {
        if (org.xmlpull.v1.XmlPullParser.FEATURE_PROCESS_NAMESPACES.equals(str)) {
            this.d = z;
            return;
        }
        if (h(str, false, "relaxed")) {
            this.e = z;
            return;
        }
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append("unsupported feature: ");
        stringBuffer.append(str);
        f(stringBuffer.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008f A[Catch: Exception -> 0x0028, TryCatch #0 {Exception -> 0x0028, blocks: (B:7:0x000c, B:9:0x0012, B:12:0x0019, B:15:0x002b, B:20:0x0041, B:23:0x0048, B:25:0x0057, B:27:0x0064, B:29:0x006c, B:31:0x0074, B:32:0x0077, B:34:0x0087, B:36:0x008f, B:56:0x00f0, B:40:0x00a3, B:42:0x00b3, B:44:0x00ba, B:45:0x00c4, B:46:0x00cd, B:48:0x00d5, B:49:0x00de, B:50:0x00e1, B:51:0x00e8), top: B:62:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00eb  */
    @Override // org.xmlpull.v1.XmlPullParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setInput(java.io.InputStream inputStream, java.lang.String str) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        java.lang.String strSubstring;
        int i;
        int i2;
        this.n = 0;
        this.o = 0;
        if (inputStream == null) {
            throw new java.lang.IllegalArgumentException();
        }
        java.lang.String str2 = "UTF-8";
        if (str == null) {
            int i3 = 0;
            while (this.o < 4 && (i2 = inputStream.read()) != -1) {
                try {
                    i3 = (i3 << 8) | i2;
                    char[] cArr = this.m;
                    int i4 = this.o;
                    this.o = i4 + 1;
                    cArr[i4] = (char) i2;
                } catch (java.lang.Exception e) {
                    java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                    stringBuffer.append("Invalid stream or encoding: ");
                    stringBuffer.append(e.toString());
                    throw new org.xmlpull.v1.XmlPullParserException(stringBuffer.toString(), this, e);
                }
            }
            if (this.o == 4) {
                strSubstring = "UTF-32BE";
                switch (i3) {
                    case -131072:
                        this.o = 0;
                        strSubstring = "UTF-32LE";
                        break;
                    case 60:
                        this.m[0] = '<';
                        this.o = 1;
                        break;
                    case 65279:
                        this.o = 0;
                        break;
                    case 3932223:
                        char[] cArr2 = this.m;
                        cArr2[0] = '<';
                        cArr2[1] = '?';
                        this.o = 2;
                        strSubstring = "UTF-16BE";
                        break;
                    case 1006632960:
                        this.m[0] = '<';
                        this.o = 1;
                        strSubstring = "UTF-32LE";
                        break;
                    case 1006649088:
                        char[] cArr3 = this.m;
                        cArr3[0] = '<';
                        cArr3[1] = '?';
                        this.o = 2;
                        strSubstring = "UTF-16LE";
                        break;
                    case 1010792557:
                        while (true) {
                            int i5 = inputStream.read();
                            if (i5 != -1) {
                                char[] cArr4 = this.m;
                                int i6 = this.o;
                                int i7 = i6 + 1;
                                this.o = i7;
                                cArr4[i6] = (char) i5;
                                if (i5 == 62) {
                                    java.lang.String str3 = new java.lang.String(cArr4, 0, i7);
                                    int iIndexOf = str3.indexOf("encoding");
                                    if (iIndexOf != -1) {
                                        while (str3.charAt(iIndexOf) != '\"' && str3.charAt(iIndexOf) != '\'') {
                                            iIndexOf++;
                                        }
                                        int i8 = iIndexOf + 1;
                                        strSubstring = str3.substring(i8, str3.indexOf(str3.charAt(iIndexOf), i8));
                                    }
                                }
                            }
                        }
                        strSubstring = str;
                        i = (-65536) & i3;
                        if (i == -16842752) {
                            if (i != -131072) {
                                if ((i3 & (-256)) == -272908544) {
                                    char[] cArr5 = this.m;
                                    cArr5[0] = cArr5[3];
                                    this.o = 1;
                                    strSubstring = "UTF-8";
                                    break;
                                }
                            } else {
                                char[] cArr6 = this.m;
                                cArr6[0] = (char) ((cArr6[3] << '\b') | cArr6[2]);
                                this.o = 1;
                                strSubstring = "UTF-16LE";
                                break;
                            }
                        } else {
                            char[] cArr7 = this.m;
                            cArr7[0] = (char) ((cArr7[2] << '\b') | cArr7[3]);
                            this.o = 1;
                            strSubstring = "UTF-16BE";
                            break;
                        }
                        break;
                    default:
                        strSubstring = str;
                        i = (-65536) & i3;
                        if (i == -16842752) {
                        }
                        break;
                }
            } else {
                strSubstring = str;
            }
        }
        if (strSubstring != null) {
            str2 = strSubstring;
        }
        int i9 = this.o;
        setInput(new java.io.InputStreamReader(inputStream, str2));
        this.l = str;
        this.o = i9;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setProperty(java.lang.String str, java.lang.Object obj) throws org.xmlpull.v1.XmlPullParserException {
        if (h(str, true, "location")) {
            this.a = obj;
            return;
        }
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append("unsupported property: ");
        stringBuffer.append(str);
        throw new org.xmlpull.v1.XmlPullParserException(stringBuffer.toString());
    }

    public final void t(char c) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        int iS = s();
        if (iS != c) {
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append("expected: '");
            stringBuffer.append(c);
            stringBuffer.append("' actual: '");
            stringBuffer.append((char) iS);
            stringBuffer.append("'");
            e(stringBuffer.toString());
        }
    }

    public final java.lang.String u() throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        int i = this.s;
        int iN = n(0);
        if ((iN < 97 || iN > 122) && ((iN < 65 || iN > 90) && iN != 95 && iN != 58 && iN < 192 && !this.e)) {
            e("name expected");
        }
        while (true) {
            p(s());
            int iN2 = n(0);
            if (iN2 < 97 || iN2 > 122) {
                if (iN2 < 65 || iN2 > 90) {
                    if (iN2 < 48 || iN2 > 57) {
                        if (iN2 != 95 && iN2 != 45 && iN2 != 58 && iN2 != 46 && iN2 < 183) {
                            java.lang.String strG = g(i);
                            this.s = i;
                            return strG;
                        }
                    }
                }
            }
        }
    }

    public final void v() throws java.io.IOException {
        while (true) {
            int iN = n(0);
            if (iN > 32 || iN == -1) {
                return;
            } else {
                s();
            }
        }
    }

    public void w() throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        require(2, null, null);
        int i = 1;
        while (i > 0) {
            int next = next();
            if (next == 3) {
                i--;
            } else if (next == 2) {
                i++;
            }
        }
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getAttributeValue(java.lang.String str, java.lang.String str2) {
        for (int i = (this.z << 2) - 4; i >= 0; i -= 4) {
            if (this.A[i + 2].equals(str2) && (str == null || this.A[i].equals(str))) {
                return this.A[i + 3];
            }
        }
        return null;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getNamespace(java.lang.String str) {
        if ("xml".equals(str)) {
            return "http://www.w3.org/XML/1998/namespace";
        }
        if (F60.h.a.g.equals(str)) {
            return "http://www.w3.org/2000/xmlns/";
        }
        for (int namespaceCount = (getNamespaceCount(this.g) << 1) - 2; namespaceCount >= 0; namespaceCount -= 2) {
            java.lang.String[] strArr = this.i;
            if (str == null) {
                if (strArr[namespaceCount] == null) {
                    return strArr[namespaceCount + 1];
                }
            } else if (str.equals(strArr[namespaceCount])) {
                return this.i[namespaceCount + 1];
            }
        }
        return null;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setInput(java.io.Reader reader) throws org.xmlpull.v1.XmlPullParserException {
        this.k = reader;
        this.p = 1;
        this.q = 0;
        this.t = 0;
        this.x = null;
        this.v = null;
        this.y = false;
        this.z = -1;
        this.l = null;
        this.b = null;
        this.c = null;
        if (reader == null) {
            return;
        }
        this.n = 0;
        this.o = 0;
        this.E = 0;
        this.g = 0;
        java.util.Hashtable hashtable = new java.util.Hashtable();
        this.f = hashtable;
        hashtable.put("amp", Y30.i.b);
        this.f.put("apos", "'");
        this.f.put("gt", ">");
        this.f.put("lt", "<");
        this.f.put("quot", q20.g.g);
    }
}
