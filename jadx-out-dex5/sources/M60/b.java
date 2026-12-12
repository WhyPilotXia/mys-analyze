package M60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b implements org.xmlpull.v1.XmlPullParser {
    public static final java.lang.String E = "0123456789abcdef";
    public static final int F = 64;
    public static final java.lang.String G = "Unexpected EOF";
    public static final java.lang.String H = "Wrong event type";
    public int A;
    public boolean B;
    public boolean C;
    public java.lang.String D;
    public java.io.InputStream a;
    public java.lang.String[] e;
    public java.lang.String[] f;
    public java.lang.String[] g;
    public byte[] h;
    public boolean j;
    public int k;
    public int o;
    public int s;
    public int t;
    public java.lang.String u;
    public java.lang.String v;
    public java.lang.String w;
    public java.lang.String x;
    public java.lang.Object y;
    public int z;
    public int b = 0;
    public int c = 1;
    public int d = 2;
    public java.util.Hashtable i = null;
    public java.lang.String[] l = new java.lang.String[16];
    public java.lang.String[] m = new java.lang.String[8];
    public int[] n = new int[4];
    public java.lang.String[] p = new java.lang.String[16];
    public int q = -2;
    public java.util.Vector r = new java.util.Vector();

    private final boolean c() throws org.xmlpull.v1.XmlPullParserException {
        int i;
        java.lang.String strSubstring;
        int i2 = 0;
        boolean z = false;
        while (true) {
            i = this.o;
            if (i2 >= (i << 2)) {
                break;
            }
            java.lang.String str = this.p[i2 + 2];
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
                int[] iArr = this.n;
                int i3 = this.k;
                int i4 = iArr[i3];
                iArr[i3] = i4 + 1;
                int i5 = i4 << 1;
                java.lang.String[] strArrD = d(this.m, i5 + 2);
                this.m = strArrD;
                strArrD[i5] = strSubstring;
                java.lang.String[] strArr = this.p;
                int i6 = i2 + 3;
                strArrD[i5 + 1] = strArr[i6];
                if (strSubstring != null && strArr[i6].equals("")) {
                    e("illegal empty namespace");
                }
                java.lang.String[] strArr2 = this.p;
                int i7 = this.o - 1;
                this.o = i7;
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
                java.lang.String str2 = this.p[i9];
                int iIndexOf2 = str2.indexOf(58);
                if (iIndexOf2 == 0) {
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
                    if (namespace == null) {
                        java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
                        stringBuffer2.append("Undefined Prefix: ");
                        stringBuffer2.append(strSubstring3);
                        stringBuffer2.append(" in ");
                        stringBuffer2.append(this);
                        throw new java.lang.RuntimeException(stringBuffer2.toString());
                    }
                    java.lang.String[] strArr3 = this.p;
                    strArr3[i8] = namespace;
                    strArr3[i8 + 1] = strSubstring3;
                    strArr3[i9] = strSubstring4;
                    for (int i10 = (this.o << 2) - 4; i10 > i8; i10 -= 4) {
                        if (strSubstring4.equals(this.p[i10 + 2]) && namespace.equals(this.p[i10])) {
                            java.lang.StringBuffer stringBuffer3 = new java.lang.StringBuffer();
                            stringBuffer3.append("Duplicate Attribute: {");
                            stringBuffer3.append(namespace);
                            stringBuffer3.append("}");
                            stringBuffer3.append(strSubstring4);
                            e(stringBuffer3.toString());
                        }
                    }
                }
            }
        }
        int iIndexOf3 = this.w.indexOf(58);
        if (iIndexOf3 == 0) {
            java.lang.StringBuffer stringBuffer4 = new java.lang.StringBuffer();
            stringBuffer4.append("illegal tag name: ");
            stringBuffer4.append(this.w);
            e(stringBuffer4.toString());
        } else if (iIndexOf3 != -1) {
            this.u = this.w.substring(0, iIndexOf3);
            this.w = this.w.substring(iIndexOf3 + 1);
        }
        java.lang.String namespace2 = getNamespace(this.u);
        this.v = namespace2;
        if (namespace2 == null) {
            if (this.u != null) {
                java.lang.StringBuffer stringBuffer5 = new java.lang.StringBuffer();
                stringBuffer5.append("undefined prefix: ");
                stringBuffer5.append(this.u);
                e(stringBuffer5.toString());
            }
            this.v = "";
        }
        return z;
    }

    private final java.lang.String[] d(java.lang.String[] strArr, int i) {
        if (strArr.length >= i) {
            return strArr;
        }
        java.lang.String[] strArr2 = new java.lang.String[i + 16];
        java.lang.System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        return strArr2;
    }

    private final void e(java.lang.String str) throws org.xmlpull.v1.XmlPullParserException {
        throw new org.xmlpull.v1.XmlPullParserException(str, this, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void h() throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        int iK;
        java.lang.String string;
        java.lang.String strO;
        if (this.A == 3) {
            this.k--;
        }
        if (this.B) {
            this.A = 3;
            this.B = false;
            return;
        }
        this.x = null;
        this.u = null;
        this.w = null;
        while (true) {
            iK = k();
            this.q = -2;
            if (iK != 0) {
                break;
            } else {
                s(m(), true);
            }
        }
        if (iK == -1) {
            this.A = 1;
            return;
        }
        if (iK == 1) {
            int i = (this.k - 1) << 2;
            this.A = 3;
            java.lang.String[] strArr = this.l;
            this.v = strArr[i];
            this.u = strArr[i + 1];
            string = strArr[i + 2];
        } else {
            if (iK != 2) {
                if (iK != 3) {
                    switch (iK) {
                        case 64:
                        case 65:
                        case M60.a.h /* 66 */:
                            this.A = 64;
                            this.z = iK;
                            this.y = j(iK);
                            return;
                        case M60.a.i /* 67 */:
                            throw new java.lang.RuntimeException("PI curr. not supp.");
                        default:
                            switch (iK) {
                                case 128:
                                case M60.a.l /* 129 */:
                                case M60.a.m /* 130 */:
                                    break;
                                case 131:
                                    this.A = 4;
                                    strO = p();
                                    break;
                                default:
                                    switch (iK) {
                                        case 192:
                                        case M60.a.q /* 193 */:
                                        case M60.a.r /* 194 */:
                                        case M60.a.s /* 195 */:
                                            break;
                                        default:
                                            i(iK);
                                            return;
                                    }
                            }
                    }
                } else {
                    this.A = 4;
                    strO = o();
                }
                this.x = strO;
                return;
            }
            this.A = 6;
            char cN = (char) n();
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append("");
            stringBuffer.append(cN);
            this.x = stringBuffer.toString();
            java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
            stringBuffer2.append("#");
            stringBuffer2.append((int) cN);
            string = stringBuffer2.toString();
        }
        this.w = string;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void defineEntityReplacementText(java.lang.String str, java.lang.String str2) throws org.xmlpull.v1.XmlPullParserException {
    }

    public int f() {
        return this.z;
    }

    public java.lang.Object g() {
        return this.y;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getAttributeCount() {
        return this.o;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getAttributeName(int i) {
        if (i < this.o) {
            return this.p[(i << 2) + 2];
        }
        throw new java.lang.IndexOutOfBoundsException();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getAttributeNamespace(int i) {
        if (i < this.o) {
            return this.p[i << 2];
        }
        throw new java.lang.IndexOutOfBoundsException();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getAttributePrefix(int i) {
        if (i < this.o) {
            return this.p[(i << 2) + 1];
        }
        throw new java.lang.IndexOutOfBoundsException();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getAttributeType(int i) {
        return "CDATA";
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getAttributeValue(int i) {
        if (i < this.o) {
            return this.p[(i << 2) + 3];
        }
        throw new java.lang.IndexOutOfBoundsException();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getColumnNumber() {
        return -1;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getDepth() {
        return this.k;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getEventType() throws org.xmlpull.v1.XmlPullParserException {
        return this.A;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean getFeature(java.lang.String str) {
        if (org.xmlpull.v1.XmlPullParser.FEATURE_PROCESS_NAMESPACES.equals(str)) {
            return this.j;
        }
        return false;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getInputEncoding() {
        return this.D;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getLineNumber() {
        return -1;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getName() {
        return this.w;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getNamespace() {
        return this.v;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int getNamespaceCount(int i) {
        if (i <= this.k) {
            return this.n[i];
        }
        throw new java.lang.IndexOutOfBoundsException();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getNamespacePrefix(int i) {
        return this.m[i << 1];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getNamespaceUri(int i) {
        return this.m[(i << 1) + 1];
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getPositionDescription() {
        java.lang.String text;
        int i = this.A;
        java.lang.String[] strArr = org.xmlpull.v1.XmlPullParser.TYPES;
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer(i < strArr.length ? strArr[i] : "unknown");
        stringBuffer.append(' ');
        int i2 = this.A;
        if (i2 == 2 || i2 == 3) {
            if (this.B) {
                stringBuffer.append("(empty) ");
            }
            stringBuffer.append('<');
            if (this.A == 3) {
                stringBuffer.append('/');
            }
            if (this.u != null) {
                java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
                stringBuffer2.append("{");
                stringBuffer2.append(this.v);
                stringBuffer2.append("}");
                stringBuffer2.append(this.u);
                stringBuffer2.append(":");
                stringBuffer.append(stringBuffer2.toString());
            }
            stringBuffer.append(this.w);
            int i3 = this.o << 2;
            for (int i4 = 0; i4 < i3; i4 += 4) {
                stringBuffer.append(' ');
                int i5 = i4 + 1;
                if (this.p[i5] != null) {
                    java.lang.StringBuffer stringBuffer3 = new java.lang.StringBuffer();
                    stringBuffer3.append("{");
                    stringBuffer3.append(this.p[i4]);
                    stringBuffer3.append("}");
                    stringBuffer3.append(this.p[i5]);
                    stringBuffer3.append(":");
                    stringBuffer.append(stringBuffer3.toString());
                }
                java.lang.StringBuffer stringBuffer4 = new java.lang.StringBuffer();
                stringBuffer4.append(this.p[i4 + 2]);
                stringBuffer4.append("='");
                stringBuffer4.append(this.p[i4 + 3]);
                stringBuffer4.append("'");
                stringBuffer.append(stringBuffer4.toString());
            }
            stringBuffer.append('>');
        } else if (i2 != 7) {
            if (i2 != 4) {
                text = getText();
            } else if (this.C) {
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
        return stringBuffer.toString();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getPrefix() {
        return this.u;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.Object getProperty(java.lang.String str) {
        return null;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getText() {
        return this.x;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public char[] getTextCharacters(int[] iArr) {
        if (this.A < 4) {
            iArr[0] = -1;
            iArr[1] = -1;
            return null;
        }
        iArr[0] = 0;
        iArr[1] = this.x.length();
        char[] cArr = new char[this.x.length()];
        java.lang.String str = this.x;
        str.getChars(0, str.length(), cArr, 0);
        return cArr;
    }

    public void i(int i) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        this.A = 2;
        this.w = q(this.g, i & 63);
        this.o = 0;
        if ((i & 128) != 0) {
            l();
        }
        this.B = (i & 64) == 0;
        int i2 = this.k;
        this.k = i2 + 1;
        int i3 = i2 << 2;
        java.lang.String[] strArrD = d(this.l, i3 + 4);
        this.l = strArrD;
        strArrD[i3 + 3] = this.w;
        int i4 = this.k;
        int[] iArr = this.n;
        if (i4 >= iArr.length) {
            int[] iArr2 = new int[i4 + 4];
            java.lang.System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.n = iArr2;
        }
        int[] iArr3 = this.n;
        int i5 = this.k;
        iArr3[i5] = iArr3[i5 - 1];
        for (int i6 = this.o - 1; i6 > 0; i6--) {
            for (int i7 = 0; i7 < i6; i7++) {
                if (getAttributeName(i6).equals(getAttributeName(i7))) {
                    java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                    stringBuffer.append("Duplicate Attribute: ");
                    stringBuffer.append(getAttributeName(i6));
                    e(stringBuffer.toString());
                }
            }
        }
        if (this.j) {
            c();
        } else {
            this.v = "";
        }
        java.lang.String[] strArr = this.l;
        strArr[i3] = this.v;
        strArr[i3 + 1] = this.u;
        strArr[i3 + 2] = this.w;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean isAttributeDefault(int i) {
        return false;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean isEmptyElementTag() throws org.xmlpull.v1.XmlPullParserException {
        if (this.A != 2) {
            e("Wrong event type");
        }
        return this.B;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public boolean isWhitespace() throws org.xmlpull.v1.XmlPullParserException {
        int i = this.A;
        if (i != 4 && i != 7 && i != 5) {
            e("Wrong event type");
        }
        return this.C;
    }

    public java.lang.Object j(int i) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        switch (i) {
            case 64:
            case 65:
            case M60.a.h /* 66 */:
                return o();
            default:
                switch (i) {
                    case 128:
                    case M60.a.l /* 129 */:
                    case M60.a.m /* 130 */:
                        return new java.lang.Integer(n());
                    default:
                        byte[] bArr = null;
                        switch (i) {
                            case M60.a.s /* 195 */:
                                int iN = n();
                                bArr = new byte[iN];
                                int i2 = iN;
                                while (i2 > 0) {
                                    i2 -= this.a.read(bArr, iN - i2, i2);
                                }
                            case 192:
                            case M60.a.q /* 193 */:
                            case M60.a.r /* 194 */:
                                return bArr;
                            default:
                                java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                                stringBuffer.append("illegal id: ");
                                stringBuffer.append(i);
                                e(stringBuffer.toString());
                                return null;
                        }
                }
        }
    }

    public final int k() throws java.io.IOException {
        if (this.q == -2) {
            this.q = this.a.read();
        }
        return this.q;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void l() throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        java.lang.StringBuffer stringBuffer;
        int iM;
        java.lang.String strO;
        int iM2 = m();
        int i = 0;
        while (iM2 != 1) {
            while (iM2 == 0) {
                s(m(), false);
                iM2 = m();
            }
            java.lang.String strQ = q(this.e, iM2);
            int iIndexOf = strQ.indexOf(61);
            if (iIndexOf == -1) {
                stringBuffer = new java.lang.StringBuffer();
            } else {
                java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer(strQ.substring(iIndexOf + 1));
                strQ = strQ.substring(0, iIndexOf);
                stringBuffer = stringBuffer2;
            }
            while (true) {
                iM = m();
                if (iM > 128 || iM == 0 || iM == 2 || iM == 3 || iM == 131 || ((iM >= 64 && iM <= 66) || (iM >= 128 && iM <= 130))) {
                    if (iM == 0) {
                        s(m(), false);
                    } else if (iM != 2) {
                        if (iM != 3) {
                            switch (iM) {
                                default:
                                    switch (iM) {
                                        case 128:
                                        case M60.a.l /* 129 */:
                                        case M60.a.m /* 130 */:
                                            break;
                                        case 131:
                                            strO = p();
                                            break;
                                        default:
                                            switch (iM) {
                                                case 192:
                                                case M60.a.q /* 193 */:
                                                case M60.a.r /* 194 */:
                                                case M60.a.s /* 195 */:
                                                    break;
                                                default:
                                                    strO = q(this.f, iM);
                                                    break;
                                            }
                                    }
                                case 64:
                                case 65:
                                case M60.a.h /* 66 */:
                                    strO = r(iM, j(iM));
                                    break;
                            }
                        } else {
                            strO = o();
                        }
                        stringBuffer.append(strO);
                    } else {
                        stringBuffer.append((char) n());
                    }
                }
            }
            java.lang.String[] strArrD = d(this.p, i + 4);
            this.p = strArrD;
            strArrD[i] = "";
            strArrD[i + 1] = null;
            int i2 = i + 3;
            strArrD[i + 2] = strQ;
            i += 4;
            strArrD[i2] = stringBuffer.toString();
            this.o++;
            iM2 = iM;
        }
    }

    public int m() throws java.io.IOException {
        int i = this.a.read();
        if (i != -1) {
            return i;
        }
        throw new java.io.IOException("Unexpected EOF");
    }

    public int n() throws java.io.IOException {
        int iM;
        int i = 0;
        do {
            iM = m();
            i = (i << 7) | (iM & 127);
        } while ((iM & 128) != 0);
        return i;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int next() throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        this.C = true;
        int i = 9999;
        while (true) {
            java.lang.String string = this.x;
            h();
            int i2 = this.A;
            if (i2 < i) {
                i = i2;
            }
            if (i <= 5) {
                if (i >= 4) {
                    if (string != null) {
                        if (this.x != null) {
                            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                            stringBuffer.append(string);
                            stringBuffer.append(this.x);
                            string = stringBuffer.toString();
                        }
                        this.x = string;
                    }
                    int iK = k();
                    if (iK != 2 && iK != 3 && iK != 4 && iK != 68 && iK != 196 && iK != 131 && iK != 132) {
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        this.A = i;
        if (i > 4) {
            this.A = 4;
        }
        return this.A;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int nextTag() throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        next();
        if (this.A == 4 && this.C) {
            next();
        }
        int i = this.A;
        if (i != 3 && i != 2) {
            e("unexpected type");
        }
        return this.A;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String nextText() throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        java.lang.String text;
        if (this.A != 2) {
            e("precondition: START_TAG");
        }
        next();
        if (this.A == 4) {
            text = getText();
            next();
        } else {
            text = "";
        }
        if (this.A != 3) {
            e("END_TAG expected");
        }
        return text;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public int nextToken() throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        this.C = true;
        h();
        return this.A;
    }

    public java.lang.String o() throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        boolean z = true;
        while (true) {
            int i = this.a.read();
            if (i == 0) {
                this.C = z;
                java.lang.String str = new java.lang.String(byteArrayOutputStream.toByteArray(), this.D);
                byteArrayOutputStream.close();
                return str;
            }
            if (i == -1) {
                throw new java.io.IOException("Unexpected EOF");
            }
            if (i > 32) {
                z = false;
            }
            byteArrayOutputStream.write(i);
        }
    }

    public java.lang.String p() throws java.io.IOException {
        byte[] bArr;
        int iN = n();
        if (this.i == null) {
            this.i = new java.util.Hashtable();
        }
        java.lang.String str = (java.lang.String) this.i.get(new java.lang.Integer(iN));
        if (str != null) {
            return str;
        }
        int i = iN;
        while (true) {
            bArr = this.h;
            if (i >= bArr.length || bArr[i] == 0) {
                break;
            }
            i++;
        }
        java.lang.String str2 = new java.lang.String(bArr, iN, i - iN, this.D);
        this.i.put(new java.lang.Integer(iN), str2);
        return str2;
    }

    public java.lang.String q(java.lang.String[] strArr, int i) throws java.io.IOException {
        java.lang.String str;
        int i2 = i & 127;
        int i3 = i2 - 5;
        if (i3 == -1) {
            this.z = -1;
            return p();
        }
        if (i3 >= 0 && strArr != null && i3 < strArr.length && (str = strArr[i3]) != null) {
            this.z = i2;
            return str;
        }
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append("id ");
        stringBuffer.append(i);
        stringBuffer.append(" undef.");
        throw new java.io.IOException(stringBuffer.toString());
    }

    public java.lang.String r(int i, java.lang.Object obj) {
        if (!(obj instanceof byte[])) {
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append("$(");
            stringBuffer.append(obj);
            stringBuffer.append(")");
            return stringBuffer.toString();
        }
        java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
        byte[] bArr = (byte[]) obj;
        for (int i2 = 0; i2 < bArr.length; i2++) {
            stringBuffer2.append(E.charAt((bArr[i2] >> 4) & 15));
            stringBuffer2.append(E.charAt(bArr[i2] & 15));
        }
        return stringBuffer2.toString();
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void require(int i, java.lang.String str, java.lang.String str2) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        java.lang.String string;
        if (i == this.A && ((str == null || str.equals(getNamespace())) && (str2 == null || str2.equals(getName())))) {
            return;
        }
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append("expected: ");
        if (i == 64) {
            string = "WAP Ext.";
        } else {
            java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
            stringBuffer2.append(org.xmlpull.v1.XmlPullParser.TYPES[i]);
            stringBuffer2.append(" {");
            stringBuffer2.append(str);
            stringBuffer2.append("}");
            stringBuffer2.append(str2);
            string = stringBuffer2.toString();
        }
        stringBuffer.append(string);
        e(stringBuffer.toString());
    }

    public final void s(int i, boolean z) throws org.xmlpull.v1.XmlPullParserException {
        if (this.r.size() == 0 && i == 0) {
            return;
        }
        int i2 = i * 3;
        if (i2 > this.r.size()) {
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append("Code Page ");
            stringBuffer.append(i);
            stringBuffer.append(" undefined!");
            e(stringBuffer.toString());
        }
        java.util.Vector vector = this.r;
        if (z) {
            this.g = (java.lang.String[]) vector.elementAt(i2 + this.b);
        } else {
            this.e = (java.lang.String[]) vector.elementAt(this.c + i2);
            this.f = (java.lang.String[]) this.r.elementAt(i2 + this.d);
        }
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setFeature(java.lang.String str, boolean z) throws org.xmlpull.v1.XmlPullParserException {
        if (org.xmlpull.v1.XmlPullParser.FEATURE_PROCESS_NAMESPACES.equals(str)) {
            this.j = z;
            return;
        }
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append("unsupported feature: ");
        stringBuffer.append(str);
        e(stringBuffer.toString());
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setInput(java.io.InputStream inputStream, java.lang.String str) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        this.a = inputStream;
        try {
            this.s = m();
            int iN = n();
            this.t = iN;
            if (iN == 0) {
                n();
            }
            int iN2 = n();
            if (str == null) {
                if (iN2 == 4) {
                    str = "ISO-8859-1";
                } else {
                    if (iN2 != 106) {
                        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                        stringBuffer.append("");
                        stringBuffer.append(iN2);
                        throw new java.io.UnsupportedEncodingException(stringBuffer.toString());
                    }
                    str = "UTF-8";
                }
            }
            this.D = str;
            int iN3 = n();
            this.h = new byte[iN3];
            int i = 0;
            while (i < iN3) {
                int i2 = inputStream.read(this.h, i, iN3 - i);
                if (i2 <= 0) {
                    break;
                } else {
                    i += i2;
                }
            }
            s(0, true);
            s(0, false);
        } catch (java.io.IOException unused) {
            e("Illegal input format");
        }
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setProperty(java.lang.String str, java.lang.Object obj) throws org.xmlpull.v1.XmlPullParserException {
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append("unsupported property: ");
        stringBuffer.append(str);
        throw new org.xmlpull.v1.XmlPullParserException(stringBuffer.toString());
    }

    public void t(int i, java.lang.String[] strArr) {
        v(i, this.c, strArr);
    }

    public void u(int i, java.lang.String[] strArr) {
        v(i, this.d, strArr);
    }

    public final void v(int i, int i2, java.lang.String[] strArr) {
        if (this.h != null) {
            throw new java.lang.RuntimeException("setXxxTable must be called before setInput!");
        }
        while (true) {
            int i3 = i * 3;
            if (this.r.size() >= i3 + 3) {
                this.r.setElementAt(strArr, i3 + i2);
                return;
            }
            this.r.addElement(null);
        }
    }

    public void w(int i, java.lang.String[] strArr) {
        v(i, this.b, strArr);
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public java.lang.String getAttributeValue(java.lang.String str, java.lang.String str2) {
        for (int i = (this.o << 2) - 4; i >= 0; i -= 4) {
            if (this.p[i + 2].equals(str2) && (str == null || this.p[i].equals(str))) {
                return this.p[i + 3];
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
        for (int namespaceCount = (getNamespaceCount(this.k) << 1) - 2; namespaceCount >= 0; namespaceCount -= 2) {
            java.lang.String[] strArr = this.m;
            if (str == null) {
                if (strArr[namespaceCount] == null) {
                    return strArr[namespaceCount + 1];
                }
            } else if (str.equals(strArr[namespaceCount])) {
                return this.m[namespaceCount + 1];
            }
        }
        return null;
    }

    @Override // org.xmlpull.v1.XmlPullParser
    public void setInput(java.io.Reader reader) throws org.xmlpull.v1.XmlPullParserException {
        e("InputStream required");
    }
}
