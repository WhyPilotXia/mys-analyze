package K60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b implements org.xmlpull.v1.XmlSerializer {
    public java.io.Writer a;
    public boolean b;
    public int c;
    public int d;
    public java.lang.String[] e = new java.lang.String[12];
    public int[] f = new int[4];
    public java.lang.String[] g = new java.lang.String[8];
    public boolean[] h = new boolean[4];
    public boolean i;
    public java.lang.String j;

    public final void a(boolean z) throws java.io.IOException {
        if (!this.b) {
            return;
        }
        int i = this.d;
        int i2 = i + 1;
        this.d = i2;
        this.b = false;
        boolean[] zArr = this.h;
        if (zArr.length <= i2) {
            boolean[] zArr2 = new boolean[i + 5];
            java.lang.System.arraycopy(zArr, 0, zArr2, 0, i2);
            this.h = zArr2;
        }
        boolean[] zArr3 = this.h;
        int i3 = this.d;
        zArr3[i3] = zArr3[i3 - 1];
        int i4 = this.f[i3 - 1];
        while (true) {
            int[] iArr = this.f;
            int i5 = this.d;
            if (i4 >= iArr[i5]) {
                if (iArr.length <= i5 + 1) {
                    int[] iArr2 = new int[i5 + 8];
                    java.lang.System.arraycopy(iArr, 0, iArr2, 0, i5 + 1);
                    this.f = iArr2;
                }
                int[] iArr3 = this.f;
                int i6 = this.d;
                iArr3[i6 + 1] = iArr3[i6];
                this.a.write(z ? " />" : ">");
                return;
            }
            this.a.write(32);
            this.a.write(F60.h.a.g);
            int i7 = i4 * 2;
            if (!"".equals(this.g[i7])) {
                this.a.write(58);
                this.a.write(this.g[i7]);
            } else if ("".equals(getNamespace()) && !"".equals(this.g[i7 + 1])) {
                throw new java.lang.IllegalStateException("Cannot set default namespace for elements in no namespace");
            }
            this.a.write("=\"");
            c(this.g[i7 + 1], 34);
            this.a.write(34);
            i4++;
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public org.xmlpull.v1.XmlSerializer attribute(java.lang.String str, java.lang.String str2, java.lang.String str3) throws java.io.IOException {
        if (!this.b) {
            throw new java.lang.IllegalStateException("illegal position for attribute");
        }
        if (str == null) {
            str = "";
        }
        java.lang.String strB = "".equals(str) ? "" : b(str, false, true);
        this.a.write(32);
        if (!"".equals(strB)) {
            this.a.write(strB);
            this.a.write(58);
        }
        this.a.write(str2);
        this.a.write(61);
        int i = str3.indexOf(34) != -1 ? 39 : 34;
        this.a.write(i);
        c(str3, i);
        this.a.write(i);
        return this;
    }

    public final java.lang.String b(java.lang.String str, boolean z, boolean z2) throws java.io.IOException {
        int i = this.f[this.d + 1] * 2;
        while (true) {
            i -= 2;
            java.lang.String str2 = null;
            java.lang.String str3 = "";
            if (i < 0) {
                if (!z2) {
                    return null;
                }
                if (!"".equals(str)) {
                    do {
                        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                        stringBuffer.append("n");
                        int i2 = this.c;
                        this.c = i2 + 1;
                        stringBuffer.append(i2);
                        java.lang.String string = stringBuffer.toString();
                        int i3 = (this.f[this.d + 1] * 2) - 2;
                        while (true) {
                            if (i3 < 0) {
                                str3 = string;
                                break;
                            }
                            if (string.equals(this.g[i3])) {
                                str3 = null;
                                break;
                            }
                            i3 -= 2;
                        }
                    } while (str3 == null);
                }
                boolean z3 = this.b;
                this.b = false;
                setPrefix(str3, str);
                this.b = z3;
                return str3;
            }
            if (this.g[i + 1].equals(str) && (z || !this.g[i].equals(""))) {
                java.lang.String str4 = this.g[i];
                int i4 = i + 2;
                while (true) {
                    if (i4 >= this.f[this.d + 1] * 2) {
                        str2 = str4;
                        break;
                    }
                    if (this.g[i4].equals(str4)) {
                        break;
                    }
                    i4++;
                }
                if (str2 != null) {
                    return str2;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(java.lang.String str, int i) throws java.io.IOException {
        java.io.Writer writer;
        java.lang.StringBuffer stringBuffer;
        java.io.Writer writer2;
        java.lang.String str2;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\t' || cCharAt == '\n' || cCharAt == '\r') {
                if (i != -1) {
                    writer = this.a;
                    stringBuffer = new java.lang.StringBuffer();
                    stringBuffer.append("&#");
                    stringBuffer.append((int) cCharAt);
                    stringBuffer.append(v40.C1658g.b);
                    writer.write(stringBuffer.toString());
                }
                this.a.write(cCharAt);
            } else if (cCharAt == '\"') {
                if (cCharAt == i) {
                    this.a.write(cCharAt == '\"' ? "&quot;" : "&apos;");
                }
                if (cCharAt >= ' ' || cCharAt == '@' || (cCharAt >= 127 && !this.i)) {
                    writer = this.a;
                    stringBuffer = new java.lang.StringBuffer();
                    stringBuffer.append("&#");
                    stringBuffer.append((int) cCharAt);
                    stringBuffer.append(";");
                    writer.write(stringBuffer.toString());
                }
                this.a.write(cCharAt);
            } else {
                if (cCharAt == '<') {
                    writer2 = this.a;
                    str2 = "&lt;";
                } else if (cCharAt == '>') {
                    writer2 = this.a;
                    str2 = "&gt;";
                } else if (cCharAt != '&') {
                    if (cCharAt == '\'') {
                    }
                    if (cCharAt >= ' ') {
                    }
                    writer = this.a;
                    stringBuffer = new java.lang.StringBuffer();
                    stringBuffer.append("&#");
                    stringBuffer.append((int) cCharAt);
                    stringBuffer.append(";");
                    writer.write(stringBuffer.toString());
                } else {
                    writer2 = this.a;
                    str2 = "&amp;";
                }
                writer2.write(str2);
            }
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void cdsect(java.lang.String str) throws java.io.IOException {
        a(false);
        this.a.write("<![CDATA[");
        this.a.write(str);
        this.a.write("]]>");
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void comment(java.lang.String str) throws java.io.IOException {
        a(false);
        this.a.write("<!--");
        this.a.write(str);
        this.a.write("-->");
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void docdecl(java.lang.String str) throws java.io.IOException {
        this.a.write("<!DOCTYPE");
        this.a.write(str);
        this.a.write(">");
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void endDocument() throws java.io.IOException {
        while (true) {
            if (this.d <= 0) {
                flush();
                return;
            } else {
                java.lang.String[] strArr = this.e;
                endTag(strArr[(r0 * 3) - 3], strArr[(r0 * 3) - 1]);
            }
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public org.xmlpull.v1.XmlSerializer endTag(java.lang.String str, java.lang.String str2) throws java.io.IOException {
        if (!this.b) {
            this.d--;
        }
        if ((str == null && this.e[this.d * 3] != null) || ((str != null && !str.equals(this.e[this.d * 3])) || !this.e[(this.d * 3) + 2].equals(str2))) {
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append("</{");
            stringBuffer.append(str);
            stringBuffer.append("}");
            stringBuffer.append(str2);
            stringBuffer.append("> does not match start");
            throw new java.lang.IllegalArgumentException(stringBuffer.toString());
        }
        if (this.b) {
            a(true);
            this.d--;
        } else {
            if (this.h[this.d + 1]) {
                this.a.write(L30.a.b);
                for (int i = 0; i < this.d; i++) {
                    this.a.write("  ");
                }
            }
            this.a.write("</");
            java.lang.String str3 = this.e[(this.d * 3) + 1];
            if (!"".equals(str3)) {
                this.a.write(str3);
                this.a.write(58);
            }
            this.a.write(str2);
            this.a.write(62);
        }
        int[] iArr = this.f;
        int i2 = this.d;
        iArr[i2 + 1] = iArr[i2];
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void entityRef(java.lang.String str) throws java.io.IOException {
        a(false);
        this.a.write(38);
        this.a.write(str);
        this.a.write(59);
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void flush() throws java.io.IOException {
        a(false);
        this.a.flush();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public int getDepth() {
        return this.b ? this.d + 1 : this.d;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public boolean getFeature(java.lang.String str) {
        if ("http://xmlpull.org/v1/doc/features.html#indent-output".equals(str)) {
            return this.h[this.d];
        }
        return false;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public java.lang.String getName() {
        if (getDepth() == 0) {
            return null;
        }
        return this.e[(getDepth() * 3) - 1];
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public java.lang.String getNamespace() {
        if (getDepth() == 0) {
            return null;
        }
        return this.e[(getDepth() * 3) - 3];
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public java.lang.String getPrefix(java.lang.String str, boolean z) {
        try {
            return b(str, false, z);
        } catch (java.io.IOException e) {
            throw new java.lang.RuntimeException(e.toString());
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public java.lang.Object getProperty(java.lang.String str) {
        throw new java.lang.RuntimeException("Unsupported property");
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void ignorableWhitespace(java.lang.String str) throws java.io.IOException {
        text(str);
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void processingInstruction(java.lang.String str) throws java.io.IOException {
        a(false);
        this.a.write("<?");
        this.a.write(str);
        this.a.write("?>");
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setFeature(java.lang.String str, boolean z) {
        if (!"http://xmlpull.org/v1/doc/features.html#indent-output".equals(str)) {
            throw new java.lang.RuntimeException("Unsupported Feature");
        }
        this.h[this.d] = z;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setOutput(java.io.OutputStream outputStream, java.lang.String str) throws java.io.IOException {
        if (outputStream == null) {
            throw new java.lang.IllegalArgumentException();
        }
        setOutput(str == null ? new java.io.OutputStreamWriter(outputStream) : new java.io.OutputStreamWriter(outputStream, str));
        this.j = str;
        if (str == null || !str.toLowerCase().startsWith("utf")) {
            return;
        }
        this.i = true;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setPrefix(java.lang.String str, java.lang.String str2) throws java.io.IOException {
        a(false);
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        if (str.equals(b(str2, true, false))) {
            return;
        }
        int[] iArr = this.f;
        int i = this.d + 1;
        int i2 = iArr[i];
        iArr[i] = i2 + 1;
        int i3 = i2 << 1;
        java.lang.String[] strArr = this.g;
        int i4 = i3 + 1;
        if (strArr.length < i4) {
            java.lang.String[] strArr2 = new java.lang.String[strArr.length + 16];
            java.lang.System.arraycopy(strArr, 0, strArr2, 0, i3);
            this.g = strArr2;
        }
        java.lang.String[] strArr3 = this.g;
        strArr3[i3] = str;
        strArr3[i4] = str2;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setProperty(java.lang.String str, java.lang.Object obj) {
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append("Unsupported Property:");
        stringBuffer.append(obj);
        throw new java.lang.RuntimeException(stringBuffer.toString());
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void startDocument(java.lang.String str, java.lang.Boolean bool) throws java.io.IOException {
        this.a.write("<?xml version='1.0' ");
        if (str != null) {
            this.j = str;
            if (str.toLowerCase().startsWith("utf")) {
                this.i = true;
            }
        }
        if (this.j != null) {
            this.a.write("encoding='");
            this.a.write(this.j);
            this.a.write("' ");
        }
        if (bool != null) {
            this.a.write("standalone='");
            this.a.write(bool.booleanValue() ? org.eclipse.jgit.transport.C1336h1.K : org.eclipse.jgit.transport.C1336h1.N);
            this.a.write("' ");
        }
        this.a.write("?>");
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public org.xmlpull.v1.XmlSerializer startTag(java.lang.String str, java.lang.String str2) throws java.io.IOException {
        a(false);
        if (this.h[this.d]) {
            this.a.write(L30.a.b);
            for (int i = 0; i < this.d; i++) {
                this.a.write("  ");
            }
        }
        int i2 = this.d * 3;
        java.lang.String[] strArr = this.e;
        if (strArr.length < i2 + 3) {
            java.lang.String[] strArr2 = new java.lang.String[strArr.length + 12];
            java.lang.System.arraycopy(strArr, 0, strArr2, 0, i2);
            this.e = strArr2;
        }
        java.lang.String strB = str == null ? "" : b(str, true, true);
        if ("".equals(str)) {
            for (int i3 = this.f[this.d]; i3 < this.f[this.d + 1]; i3++) {
                int i4 = i3 * 2;
                if ("".equals(this.g[i4]) && !"".equals(this.g[i4 + 1])) {
                    throw new java.lang.IllegalStateException("Cannot set default namespace for elements in no namespace");
                }
            }
        }
        java.lang.String[] strArr3 = this.e;
        strArr3[i2] = str;
        strArr3[i2 + 1] = strB;
        strArr3[i2 + 2] = str2;
        this.a.write(60);
        if (!"".equals(strB)) {
            this.a.write(strB);
            this.a.write(58);
        }
        this.a.write(str2);
        this.b = true;
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public org.xmlpull.v1.XmlSerializer text(java.lang.String str) throws java.io.IOException {
        a(false);
        this.h[this.d] = false;
        c(str, -1);
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setOutput(java.io.Writer writer) {
        this.a = writer;
        int[] iArr = this.f;
        iArr[0] = 2;
        iArr[1] = 2;
        java.lang.String[] strArr = this.g;
        strArr[0] = "";
        strArr[1] = "";
        strArr[2] = "xml";
        strArr[3] = "http://www.w3.org/XML/1998/namespace";
        this.b = false;
        this.c = 0;
        this.d = 0;
        this.i = false;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public org.xmlpull.v1.XmlSerializer text(char[] cArr, int i, int i2) throws java.io.IOException {
        text(new java.lang.String(cArr, i, i2));
        return this;
    }
}
