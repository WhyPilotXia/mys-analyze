package L60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends L60.c {
    public java.lang.String l;
    public java.lang.String m;
    public java.util.Vector n;
    public L60.c o;
    public java.util.Vector p;

    public java.lang.String A(java.lang.String str) {
        int iX = x();
        for (int i = 0; i < iX; i++) {
            if (str == y(i) || (str != null && str.equals(y(i)))) {
                return z(i);
            }
        }
        L60.c cVar = this.o;
        if (cVar instanceof L60.b) {
            return ((L60.b) cVar).A(str);
        }
        return null;
    }

    public L60.c B() {
        return this.o;
    }

    public L60.c C() {
        L60.b bVar = this;
        while (true) {
            L60.c cVar = bVar.o;
            if (cVar == null) {
                return bVar;
            }
            if (!(cVar instanceof L60.b)) {
                return cVar;
            }
            bVar = (L60.b) cVar;
        }
    }

    public void D() {
    }

    public void E(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        if (this.n == null) {
            this.n = new java.util.Vector();
        }
        if (str == null) {
            str = "";
        }
        for (int size = this.n.size() - 1; size >= 0; size--) {
            java.lang.String[] strArr = (java.lang.String[]) this.n.elementAt(size);
            if (strArr[0].equals(str) && strArr[1].equals(str2)) {
                if (str3 == null) {
                    this.n.removeElementAt(size);
                    return;
                } else {
                    strArr[2] = str3;
                    return;
                }
            }
        }
        this.n.addElement(new java.lang.String[]{str, str2, str3});
    }

    public void F(java.lang.String str) {
        this.m = str;
    }

    public void G(java.lang.String str) {
        if (str == null) {
            throw new java.lang.NullPointerException("Use \"\" for empty namespace");
        }
        this.l = str;
    }

    public void H(L60.c cVar) {
        this.o = cVar;
    }

    public void I(java.lang.String str, java.lang.String str2) {
        if (this.p == null) {
            this.p = new java.util.Vector();
        }
        this.p.addElement(new java.lang.String[]{str, str2});
    }

    @Override // L60.c
    public L60.b c(java.lang.String str, java.lang.String str2) {
        L60.c cVar = this.o;
        return cVar == null ? super.c(str, str2) : cVar.c(str, str2);
    }

    @Override // L60.c
    public void l(org.xmlpull.v1.XmlPullParser xmlPullParser) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        for (int namespaceCount = xmlPullParser.getNamespaceCount(xmlPullParser.getDepth() - 1); namespaceCount < xmlPullParser.getNamespaceCount(xmlPullParser.getDepth()); namespaceCount++) {
            I(xmlPullParser.getNamespacePrefix(namespaceCount), xmlPullParser.getNamespaceUri(namespaceCount));
        }
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            E(xmlPullParser.getAttributeNamespace(i), xmlPullParser.getAttributeName(i), xmlPullParser.getAttributeValue(i));
        }
        D();
        boolean zIsEmptyElementTag = xmlPullParser.isEmptyElementTag();
        xmlPullParser.nextToken();
        if (!zIsEmptyElementTag) {
            super.l(xmlPullParser);
            if (e() == 0) {
                b(7, "");
            }
        }
        xmlPullParser.require(3, w(), v());
        xmlPullParser.nextToken();
    }

    @Override // L60.c
    public void n(org.xmlpull.v1.XmlSerializer xmlSerializer) throws java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException {
        if (this.p != null) {
            for (int i = 0; i < this.p.size(); i++) {
                xmlSerializer.setPrefix(y(i), z(i));
            }
        }
        xmlSerializer.startTag(w(), v());
        int iQ = q();
        for (int i2 = 0; i2 < iQ; i2++) {
            xmlSerializer.attribute(s(i2), r(i2), t(i2));
        }
        o(xmlSerializer);
        xmlSerializer.endTag(w(), v());
    }

    public void p() {
        this.n = null;
        this.a = null;
    }

    public int q() {
        java.util.Vector vector = this.n;
        if (vector == null) {
            return 0;
        }
        return vector.size();
    }

    public java.lang.String r(int i) {
        return ((java.lang.String[]) this.n.elementAt(i))[1];
    }

    public java.lang.String s(int i) {
        return ((java.lang.String[]) this.n.elementAt(i))[0];
    }

    public java.lang.String t(int i) {
        return ((java.lang.String[]) this.n.elementAt(i))[2];
    }

    public java.lang.String u(java.lang.String str, java.lang.String str2) {
        for (int i = 0; i < q(); i++) {
            if (str2.equals(r(i)) && (str == null || str.equals(s(i)))) {
                return t(i);
            }
        }
        return null;
    }

    public java.lang.String v() {
        return this.m;
    }

    public java.lang.String w() {
        return this.l;
    }

    public int x() {
        java.util.Vector vector = this.p;
        if (vector == null) {
            return 0;
        }
        return vector.size();
    }

    public java.lang.String y(int i) {
        return ((java.lang.String[]) this.p.elementAt(i))[0];
    }

    public java.lang.String z(int i) {
        return ((java.lang.String[]) this.p.elementAt(i))[1];
    }
}
