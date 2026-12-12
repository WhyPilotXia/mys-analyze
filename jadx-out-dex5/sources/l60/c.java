package L60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c {
    public static final int c = 0;
    public static final int d = 2;
    public static final int e = 4;
    public static final int f = 5;
    public static final int g = 6;
    public static final int h = 7;
    public static final int i = 8;
    public static final int j = 9;
    public static final int k = 10;
    public java.util.Vector a;
    public java.lang.StringBuffer b;

    public void a(int i2, int i3, java.lang.Object obj) {
        obj.getClass();
        if (this.a == null) {
            this.a = new java.util.Vector();
            this.b = new java.lang.StringBuffer();
        }
        if (i3 == 2) {
            if (!(obj instanceof L60.b)) {
                throw new java.lang.RuntimeException("Element obj expected)");
            }
            ((L60.b) obj).H(this);
        } else if (!(obj instanceof java.lang.String)) {
            throw new java.lang.RuntimeException("String expected");
        }
        this.a.insertElementAt(obj, i2);
        this.b.insert(i2, (char) i3);
    }

    public void b(int i2, java.lang.Object obj) {
        a(e(), i2, obj);
    }

    public L60.b c(java.lang.String str, java.lang.String str2) {
        L60.b bVar = new L60.b();
        if (str == null) {
            str = "";
        }
        bVar.l = str;
        bVar.m = str2;
        return bVar;
    }

    public java.lang.Object d(int i2) {
        return this.a.elementAt(i2);
    }

    public int e() {
        java.util.Vector vector = this.a;
        if (vector == null) {
            return 0;
        }
        return vector.size();
    }

    public L60.b f(int i2) {
        java.lang.Object objD = d(i2);
        if (objD instanceof L60.b) {
            return (L60.b) objD;
        }
        return null;
    }

    public L60.b g(java.lang.String str, java.lang.String str2) {
        int iJ = j(str, str2, 0);
        int iJ2 = j(str, str2, iJ + 1);
        if (iJ != -1 && iJ2 == -1) {
            return f(iJ);
        }
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append("Element {");
        stringBuffer.append(str);
        stringBuffer.append("}");
        stringBuffer.append(str2);
        stringBuffer.append(iJ == -1 ? " not found in " : " more than once in ");
        stringBuffer.append(this);
        throw new java.lang.RuntimeException(stringBuffer.toString());
    }

    public java.lang.String h(int i2) {
        if (k(i2)) {
            return (java.lang.String) d(i2);
        }
        return null;
    }

    public int i(int i2) {
        return this.b.charAt(i2);
    }

    public int j(java.lang.String str, java.lang.String str2, int i2) {
        int iE = e();
        while (i2 < iE) {
            L60.b bVarF = f(i2);
            if (bVarF != null && str2.equals(bVarF.v()) && (str == null || str.equals(bVarF.w()))) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public boolean k(int i2) {
        int i3 = i(i2);
        return i3 == 4 || i3 == 7 || i3 == 5;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void l(org.xmlpull.v1.XmlPullParser xmlPullParser) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        boolean z = false;
        do {
            int eventType = xmlPullParser.getEventType();
            if (eventType == 1) {
                z = true;
            } else if (eventType == 2) {
                L60.b bVarC = c(xmlPullParser.getNamespace(), xmlPullParser.getName());
                b(2, bVarC);
                bVarC.l(xmlPullParser);
            } else if (eventType != 3) {
                if (xmlPullParser.getText() != null) {
                    if (eventType == 6) {
                        eventType = 4;
                    }
                    b(eventType, xmlPullParser.getText());
                } else if (eventType == 6 && xmlPullParser.getName() != null) {
                    b(6, xmlPullParser.getName());
                }
                xmlPullParser.nextToken();
            }
        } while (!z);
    }

    public void m(int i2) {
        this.a.removeElementAt(i2);
        int length = this.b.length() - 1;
        while (i2 < length) {
            java.lang.StringBuffer stringBuffer = this.b;
            int i3 = i2 + 1;
            stringBuffer.setCharAt(i2, stringBuffer.charAt(i3));
            i2 = i3;
        }
        this.b.setLength(length);
    }

    public void n(org.xmlpull.v1.XmlSerializer xmlSerializer) throws java.io.IOException {
        o(xmlSerializer);
        xmlSerializer.flush();
    }

    public void o(org.xmlpull.v1.XmlSerializer xmlSerializer) throws java.io.IOException {
        java.util.Vector vector = this.a;
        if (vector == null) {
            return;
        }
        int size = vector.size();
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = i(i2);
            java.lang.Object objElementAt = this.a.elementAt(i2);
            switch (i3) {
                case 2:
                    ((L60.b) objElementAt).n(xmlSerializer);
                    break;
                case 3:
                default:
                    java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                    stringBuffer.append("Illegal type: ");
                    stringBuffer.append(i3);
                    throw new java.lang.RuntimeException(stringBuffer.toString());
                case 4:
                    xmlSerializer.text((java.lang.String) objElementAt);
                    break;
                case 5:
                    xmlSerializer.cdsect((java.lang.String) objElementAt);
                    break;
                case 6:
                    xmlSerializer.entityRef((java.lang.String) objElementAt);
                    break;
                case 7:
                    xmlSerializer.ignorableWhitespace((java.lang.String) objElementAt);
                    break;
                case 8:
                    xmlSerializer.processingInstruction((java.lang.String) objElementAt);
                    break;
                case 9:
                    xmlSerializer.comment((java.lang.String) objElementAt);
                    break;
                case 10:
                    xmlSerializer.docdecl((java.lang.String) objElementAt);
                    break;
            }
        }
    }
}
