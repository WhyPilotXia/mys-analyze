package org.libpag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class PAGFont {
    private static final java.util.regex.Pattern a = java.util.regex.Pattern.compile("^[ \\n\\r\\t]+|[ \\n\\r\\t]+$");
    private static boolean b = false;
    public java.lang.String fontFamily;
    public java.lang.String fontStyle;

    public static class b {
        java.lang.String a;
        java.lang.String b;
        int c;
        int d;

        private b() {
            this.a = "";
            this.b = "";
            this.c = 0;
            this.d = P30.A.s;
        }
    }

    static {
        B60.a.e("pag");
    }

    public PAGFont() {
        this.fontFamily = "";
        this.fontStyle = "";
    }

    private static void RegisterFallbackFonts() {
        if (b) {
            return;
        }
        b = true;
        int i = 0;
        org.libpag.PAGFont.b[] bVarArrA = new org.libpag.PAGFont.b[0];
        if (new java.io.File("/system/etc/fonts.xml").exists()) {
            try {
                bVarArrA = b();
            } catch (java.lang.Exception e) {
                e.printStackTrace();
            }
        } else {
            try {
                bVarArrA = a();
            } catch (java.lang.Exception e2) {
                e2.printStackTrace();
            }
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        org.libpag.PAGFont.b bVarA = a(bVarArrA, "zh-Hans");
        if (bVarA != null) {
            a(bVarA, arrayList, arrayList2);
        }
        for (org.libpag.PAGFont.b bVar : bVarArrA) {
            a(bVar, arrayList, arrayList2);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        java.lang.String[] strArr = new java.lang.String[arrayList.size()];
        arrayList.toArray(strArr);
        int[] iArr = new int[arrayList2.size()];
        java.util.Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            iArr[i] = ((java.lang.Integer) it.next()).intValue();
            i++;
        }
        SetFallbackFontPaths(strArr, iArr);
    }

    public static native org.libpag.PAGFont RegisterFont(android.content.res.AssetManager assetManager, java.lang.String str, int i, java.lang.String str2, java.lang.String str3);

    public static org.libpag.PAGFont RegisterFont(java.lang.String str) {
        return RegisterFont(str, 0);
    }

    public static native org.libpag.PAGFont RegisterFont(java.lang.String str, int i, java.lang.String str2, java.lang.String str3);

    private static native org.libpag.PAGFont RegisterFontBytes(byte[] bArr, int i, int i2, java.lang.String str, java.lang.String str2);

    private static native void SetFallbackFontPaths(java.lang.String[] strArr, int[] iArr);

    private static native void UnregisterFont(java.lang.String str, java.lang.String str2);

    public static void UnregisterFont(org.libpag.PAGFont pAGFont) {
        UnregisterFont(pAGFont.fontFamily, pAGFont.fontStyle);
    }

    private static org.libpag.PAGFont.b[] a(org.xmlpull.v1.XmlPullParser xmlPullParser) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        xmlPullParser.require(2, null, "familyset");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("family")) {
                    a(xmlPullParser, arrayList);
                } else {
                    d(xmlPullParser);
                }
            }
        }
        org.libpag.PAGFont.b[] bVarArr = new org.libpag.PAGFont.b[arrayList.size()];
        arrayList.toArray(bVarArr);
        return bVarArr;
    }

    private static org.libpag.PAGFont.b[] b() throws java.io.IOException {
        org.libpag.PAGFont.b[] bVarArr = new org.libpag.PAGFont.b[0];
        try {
            java.io.FileInputStream fileInputStream = new java.io.FileInputStream("/system/etc/fonts.xml");
            try {
                org.xmlpull.v1.XmlPullParser xmlPullParserNewPullParser = android.util.Xml.newPullParser();
                xmlPullParserNewPullParser.setInput(fileInputStream, null);
                xmlPullParserNewPullParser.nextTag();
                return a(xmlPullParserNewPullParser);
            } finally {
                fileInputStream.close();
            }
        } catch (java.io.IOException unused) {
            return bVarArr;
        }
    }

    private static org.libpag.PAGFont.b c(org.xmlpull.v1.XmlPullParser xmlPullParser) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        org.libpag.PAGFont.b bVar = new org.libpag.PAGFont.b();
        java.lang.String attributeValue = xmlPullParser.getAttributeValue(null, e60.C0802s.B1);
        bVar.c = attributeValue == null ? 0 : java.lang.Integer.parseInt(attributeValue);
        java.lang.String attributeValue2 = xmlPullParser.getAttributeValue(null, "weight");
        bVar.d = attributeValue2 == null ? P30.A.s : java.lang.Integer.parseInt(attributeValue2);
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 4) {
                sb.append(xmlPullParser.getText());
            }
            if (xmlPullParser.getEventType() == 2) {
                d(xmlPullParser);
            }
        }
        bVar.b = "/system/fonts/" + a.matcher(sb).replaceAll("");
        return bVar;
    }

    private static void d(org.xmlpull.v1.XmlPullParser xmlPullParser) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        int i = 1;
        while (i > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    public static org.libpag.PAGFont RegisterFont(android.content.res.AssetManager assetManager, java.lang.String str) {
        return RegisterFont(assetManager, str, 0);
    }

    public static org.libpag.PAGFont RegisterFont(android.content.res.AssetManager assetManager, java.lang.String str, int i) {
        return RegisterFont(assetManager, str, i, "", "");
    }

    public PAGFont(java.lang.String str, java.lang.String str2) {
        this.fontFamily = str;
        this.fontStyle = str2;
    }

    public static org.libpag.PAGFont RegisterFont(java.lang.String str, int i) {
        return RegisterFont(str, i, "", "");
    }

    private static org.libpag.PAGFont.b[] b(org.xmlpull.v1.XmlPullParser xmlPullParser) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        xmlPullParser.require(2, null, "familyset");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("family")) {
                    while (xmlPullParser.next() != 3) {
                        if (xmlPullParser.getEventType() == 2) {
                            if (xmlPullParser.getName().equals("fileset")) {
                                b(xmlPullParser, arrayList);
                            } else {
                                d(xmlPullParser);
                            }
                        }
                    }
                } else {
                    d(xmlPullParser);
                }
            }
        }
        org.libpag.PAGFont.b[] bVarArr = new org.libpag.PAGFont.b[arrayList.size()];
        arrayList.toArray(bVarArr);
        return bVarArr;
    }

    private static void a(org.xmlpull.v1.XmlPullParser xmlPullParser, java.util.ArrayList arrayList) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        org.libpag.PAGFont.b bVar = null;
        xmlPullParser.getAttributeValue(null, "name");
        java.lang.String attributeValue = xmlPullParser.getAttributeValue(null, "lang");
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList2.add(c(xmlPullParser));
                } else {
                    d(xmlPullParser);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        java.util.Iterator it = arrayList2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            org.libpag.PAGFont.b bVar2 = (org.libpag.PAGFont.b) it.next();
            if (bVar2.d == 400) {
                bVar = bVar2;
                break;
            }
        }
        if (bVar == null) {
            bVar = (org.libpag.PAGFont.b) arrayList2.get(0);
        }
        if (bVar.b.isEmpty()) {
            return;
        }
        if (attributeValue == null) {
            attributeValue = "";
        }
        bVar.a = attributeValue;
        arrayList.add(bVar);
    }

    private static void b(org.xmlpull.v1.XmlPullParser xmlPullParser, java.util.ArrayList arrayList) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        org.libpag.PAGFont.b bVar;
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("file")) {
                    arrayList2.add(c(xmlPullParser));
                } else {
                    d(xmlPullParser);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        java.util.Iterator it = arrayList2.iterator();
        while (true) {
            if (!it.hasNext()) {
                bVar = null;
                break;
            } else {
                bVar = (org.libpag.PAGFont.b) it.next();
                if (bVar.d == 400) {
                    break;
                }
            }
        }
        if (bVar == null) {
            bVar = (org.libpag.PAGFont.b) arrayList2.get(0);
        }
        if (bVar.b.isEmpty()) {
            return;
        }
        arrayList.add(bVar);
    }

    private static org.libpag.PAGFont.b[] a() throws java.io.IOException {
        org.libpag.PAGFont.b[] bVarArr = new org.libpag.PAGFont.b[0];
        try {
            java.io.FileInputStream fileInputStream = new java.io.FileInputStream("/system/etc/fallback_fonts.xml");
            try {
                org.xmlpull.v1.XmlPullParser xmlPullParserNewPullParser = android.util.Xml.newPullParser();
                xmlPullParserNewPullParser.setInput(fileInputStream, null);
                xmlPullParserNewPullParser.nextTag();
                return b(xmlPullParserNewPullParser);
            } finally {
                fileInputStream.close();
            }
        } catch (java.io.IOException unused) {
            return bVarArr;
        }
    }

    private static org.libpag.PAGFont.b a(org.libpag.PAGFont.b[] bVarArr, java.lang.String str) {
        java.lang.String lowerCase = str.toLowerCase();
        for (org.libpag.PAGFont.b bVar : bVarArr) {
            if (bVar.a.toLowerCase().equals(lowerCase)) {
                return bVar;
            }
        }
        return null;
    }

    private static void a(org.libpag.PAGFont.b bVar, java.util.ArrayList arrayList, java.util.ArrayList arrayList2) {
        if (!arrayList.contains(bVar.b) && new java.io.File(bVar.b).exists()) {
            arrayList.add(bVar.b);
            arrayList2.add(java.lang.Integer.valueOf(bVar.c));
        }
    }
}
