package L60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a extends L60.c {
    public int l = -1;
    public java.lang.String m;
    public java.lang.Boolean n;

    @Override // L60.c
    public void a(int i, int i2, java.lang.Object obj) {
        if (i2 == 2) {
            this.l = i;
        } else {
            int i3 = this.l;
            if (i3 >= i) {
                this.l = i3 + 1;
            }
        }
        super.a(i, i2, obj);
    }

    @Override // L60.c
    public void l(org.xmlpull.v1.XmlPullParser xmlPullParser) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        xmlPullParser.require(0, null, null);
        xmlPullParser.nextToken();
        this.m = xmlPullParser.getInputEncoding();
        this.n = (java.lang.Boolean) xmlPullParser.getProperty("http://xmlpull.org/v1/doc/properties.html#xmldecl-standalone");
        super.l(xmlPullParser);
        if (xmlPullParser.getEventType() != 1) {
            throw new java.lang.RuntimeException("Document end expected!");
        }
    }

    @Override // L60.c
    public void m(int i) {
        int i2;
        int i3 = this.l;
        if (i != i3) {
            i2 = i < i3 ? i3 - 1 : -1;
            super.m(i);
        }
        this.l = i2;
        super.m(i);
    }

    @Override // L60.c
    public void n(org.xmlpull.v1.XmlSerializer xmlSerializer) throws java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException {
        xmlSerializer.startDocument(this.m, this.n);
        o(xmlSerializer);
        xmlSerializer.endDocument();
    }

    public java.lang.String p() {
        return this.m;
    }

    public java.lang.String q() {
        return "#document";
    }

    public L60.b r() {
        int i = this.l;
        if (i != -1) {
            return (L60.b) d(i);
        }
        throw new java.lang.RuntimeException("Document has no root element!");
    }

    public java.lang.Boolean s() {
        return this.n;
    }

    public void t(java.lang.String str) {
        this.m = str;
    }

    public void u(java.lang.Boolean bool) {
        this.n = bool;
    }
}
