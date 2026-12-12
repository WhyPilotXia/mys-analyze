package M60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c implements org.xmlpull.v1.XmlSerializer {
    public java.io.OutputStream b;
    public java.lang.String e;
    public int f;
    public java.lang.String g;
    public java.lang.String h;
    public int m;
    public int n;
    public java.lang.String o;
    public java.util.Hashtable a = new java.util.Hashtable();
    public java.io.ByteArrayOutputStream c = new java.io.ByteArrayOutputStream();
    public java.io.ByteArrayOutputStream d = new java.io.ByteArrayOutputStream();
    public java.util.Vector i = new java.util.Vector();
    public java.util.Hashtable j = new java.util.Hashtable();
    public java.util.Hashtable k = new java.util.Hashtable();
    public java.util.Hashtable l = new java.util.Hashtable();

    public static void e(java.io.OutputStream outputStream, int i) throws java.io.IOException {
        int i2;
        byte[] bArr = new byte[5];
        int i3 = 0;
        while (true) {
            i2 = i3 + 1;
            bArr[i3] = (byte) (i & 127);
            i >>= 7;
            if (i == 0) {
                break;
            } else {
                i3 = i2;
            }
        }
        while (i2 > 1) {
            i2--;
            outputStream.write(bArr[i2] | org.apache.commons.compress.archivers.zip.X.y);
        }
        outputStream.write(bArr[0]);
    }

    public void a(boolean z) throws java.io.IOException {
        if (this.e == null) {
            return;
        }
        int size = this.i.size();
        int[] iArr = (int[]) this.l.get(this.e);
        if (iArr == null) {
            this.c.write(size == 0 ? z ? 4 : 68 : z ? 132 : 196);
            h(this.e, false);
        } else {
            int i = iArr[0];
            if (i != this.n) {
                this.n = i;
                this.c.write(0);
                this.c.write(this.n);
            }
            this.c.write(size == 0 ? z ? iArr[1] : iArr[1] | 64 : z ? iArr[1] | 128 : iArr[1] | 192);
        }
        for (int i2 = 0; i2 < size; i2 += 2) {
            int[] iArr2 = (int[]) this.j.get(this.i.elementAt(i2));
            if (iArr2 == null) {
                this.c.write(4);
                h((java.lang.String) this.i.elementAt(i2), false);
            } else {
                int i3 = iArr2[0];
                if (i3 != this.m) {
                    this.m = i3;
                    this.c.write(0);
                    this.c.write(this.m);
                }
                this.c.write(iArr2[1]);
            }
            int i4 = i2 + 1;
            int[] iArr3 = (int[]) this.k.get(this.i.elementAt(i4));
            if (iArr3 == null) {
                f((java.lang.String) this.i.elementAt(i4));
            } else {
                int i5 = iArr3[0];
                if (i5 != this.m) {
                    this.m = i5;
                    this.c.write(0);
                    this.c.write(this.m);
                }
                this.c.write(iArr3[1]);
            }
        }
        if (size > 0) {
            this.c.write(1);
        }
        this.e = null;
        this.i.removeAllElements();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public org.xmlpull.v1.XmlSerializer attribute(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        this.i.addElement(str2);
        this.i.addElement(str3);
        return this;
    }

    public void b(int i, java.lang.String[] strArr) {
        for (int i2 = 0; i2 < strArr.length; i2++) {
            java.lang.String str = strArr[i2];
            if (str != null) {
                this.j.put(str, new int[]{i, i2 + 5});
            }
        }
    }

    public void c(int i, java.lang.String[] strArr) {
        for (int i2 = 0; i2 < strArr.length; i2++) {
            java.lang.String str = strArr[i2];
            if (str != null) {
                this.k.put(str, new int[]{i, i2 + 133});
            }
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void cdsect(java.lang.String str) throws java.io.IOException {
        text(str);
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void comment(java.lang.String str) {
    }

    public void d(int i, java.lang.String[] strArr) {
        for (int i2 = 0; i2 < strArr.length; i2++) {
            java.lang.String str = strArr[i2];
            if (str != null) {
                this.l.put(str, new int[]{i, i2 + 5});
            }
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void docdecl(java.lang.String str) {
        throw new java.lang.RuntimeException("Cannot write docdecl for WBXML");
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void endDocument() throws java.io.IOException {
        e(this.b, this.d.size());
        this.b.write(this.d.toByteArray());
        this.b.write(this.c.toByteArray());
        this.b.flush();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public org.xmlpull.v1.XmlSerializer endTag(java.lang.String str, java.lang.String str2) throws java.io.IOException {
        if (this.e != null) {
            a(true);
        } else {
            this.c.write(1);
        }
        this.f--;
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void entityRef(java.lang.String str) {
        throw new java.lang.RuntimeException("EntityReference not supported for WBXML");
    }

    public final void f(java.lang.String str) throws java.io.IOException {
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            while (i < length && str.charAt(i) < 'A') {
                i++;
            }
            int i3 = i;
            while (i3 < length && str.charAt(i3) >= 'A') {
                i3++;
            }
            if (i3 - i > 10) {
                if (i > i2 && str.charAt(i - 1) == ' ' && this.a.get(str.substring(i, i3)) == null) {
                    this.c.write(131);
                    h(str.substring(i2, i3), false);
                } else {
                    if (i > i2 && str.charAt(i - 1) == ' ') {
                        i--;
                    }
                    if (i > i2) {
                        this.c.write(131);
                        h(str.substring(i2, i), false);
                    }
                    this.c.write(131);
                    h(str.substring(i, i3), true);
                }
                i2 = i3;
            }
            i = i3;
        }
        if (i2 < length) {
            this.c.write(131);
            h(str.substring(i2, length), false);
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void flush() {
    }

    public void g(java.io.OutputStream outputStream, java.lang.String str) throws java.io.IOException {
        outputStream.write(str.getBytes(this.o));
        outputStream.write(0);
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public int getDepth() {
        return this.f;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public boolean getFeature(java.lang.String str) {
        return false;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public java.lang.String getName() {
        throw new java.lang.RuntimeException("NYI");
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public java.lang.String getNamespace() {
        throw new java.lang.RuntimeException("NYI");
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public java.lang.String getPrefix(java.lang.String str, boolean z) {
        throw new java.lang.RuntimeException("NYI");
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public java.lang.Object getProperty(java.lang.String str) {
        return null;
    }

    public final void h(java.lang.String str, boolean z) throws java.io.IOException {
        java.lang.Integer num = (java.lang.Integer) this.a.get(str);
        if (num != null) {
            e(this.c, num.intValue());
            return;
        }
        int size = this.d.size();
        if (str.charAt(0) < '0' || !z) {
            e(this.c, size);
        } else {
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append(' ');
            stringBuffer.append(str);
            str = stringBuffer.toString();
            e(this.c, size + 1);
        }
        this.a.put(str, new java.lang.Integer(size));
        if (str.charAt(0) == ' ') {
            this.a.put(str.substring(1), new java.lang.Integer(size + 1));
        }
        int iLastIndexOf = str.lastIndexOf(32);
        if (iLastIndexOf > 1) {
            int i = size + iLastIndexOf;
            this.a.put(str.substring(iLastIndexOf), new java.lang.Integer(i));
            this.a.put(str.substring(iLastIndexOf + 1), new java.lang.Integer(i + 1));
        }
        g(this.d, str);
        this.d.flush();
    }

    public void i(int i, java.lang.Object obj) throws java.io.IOException {
        a(false);
        this.c.write(i);
        switch (i) {
            case 64:
            case 65:
            case M60.a.h /* 66 */:
                g(this.c, (java.lang.String) obj);
                return;
            default:
                switch (i) {
                    case 128:
                    case M60.a.l /* 129 */:
                    case M60.a.m /* 130 */:
                        h((java.lang.String) obj, false);
                        return;
                    default:
                        switch (i) {
                            case 192:
                            case M60.a.q /* 193 */:
                            case M60.a.r /* 194 */:
                                return;
                            case M60.a.s /* 195 */:
                                byte[] bArr = (byte[]) obj;
                                e(this.c, bArr.length);
                                this.c.write(bArr);
                                return;
                            default:
                                throw new java.lang.IllegalArgumentException();
                        }
                }
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void ignorableWhitespace(java.lang.String str) {
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void processingInstruction(java.lang.String str) {
        throw new java.lang.RuntimeException("PI NYI");
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setFeature(java.lang.String str, boolean z) {
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append("unknown feature ");
        stringBuffer.append(str);
        throw new java.lang.IllegalArgumentException(stringBuffer.toString());
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setOutput(java.io.OutputStream outputStream, java.lang.String str) throws java.io.IOException {
        if (str == null) {
            str = "UTF-8";
        }
        this.o = str;
        this.b = outputStream;
        this.c = new java.io.ByteArrayOutputStream();
        this.d = new java.io.ByteArrayOutputStream();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setPrefix(java.lang.String str, java.lang.String str2) {
        throw new java.lang.RuntimeException("NYI");
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setProperty(java.lang.String str, java.lang.Object obj) {
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append("unknown property ");
        stringBuffer.append(str);
        throw new java.lang.IllegalArgumentException(stringBuffer.toString());
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void startDocument(java.lang.String str, java.lang.Boolean bool) throws java.io.IOException {
        java.io.OutputStream outputStream;
        int i;
        this.b.write(3);
        this.b.write(1);
        if (str != null) {
            this.o = str;
        }
        if (this.o.toUpperCase().equals("UTF-8")) {
            outputStream = this.b;
            i = 106;
        } else {
            if (!this.o.toUpperCase().equals("ISO-8859-1")) {
                throw new java.io.UnsupportedEncodingException(str);
            }
            outputStream = this.b;
            i = 4;
        }
        outputStream.write(i);
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public org.xmlpull.v1.XmlSerializer startTag(java.lang.String str, java.lang.String str2) throws java.io.IOException {
        if (str != null && !"".equals(str)) {
            throw new java.lang.RuntimeException("NSP NYI");
        }
        a(false);
        this.e = str2;
        this.f++;
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public org.xmlpull.v1.XmlSerializer text(java.lang.String str) throws java.io.IOException {
        a(false);
        f(str);
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setOutput(java.io.Writer writer) {
        throw new java.lang.RuntimeException("Wbxml requires an OutputStream!");
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public org.xmlpull.v1.XmlSerializer text(char[] cArr, int i, int i2) throws java.io.IOException {
        a(false);
        f(new java.lang.String(cArr, i, i2));
        return this;
    }
}
