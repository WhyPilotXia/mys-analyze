package org.xmlpull.v1;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class XmlPullParserFactory {
    public static final java.lang.String PROPERTY_NAME = "org.xmlpull.v1.XmlPullParserFactory";
    private static final java.lang.String RESOURCE_NAME = "/META-INF/services/org.xmlpull.v1.XmlPullParserFactory";
    static final java.lang.Class referenceContextClass;
    protected java.lang.String classNamesLocation;
    protected java.util.Hashtable features = new java.util.Hashtable();
    protected java.util.Vector parserClasses;
    protected java.util.Vector serializerClasses;

    static {
        new org.xmlpull.v1.XmlPullParserFactory();
        referenceContextClass = org.xmlpull.v1.XmlPullParserFactory.class;
    }

    public static org.xmlpull.v1.XmlPullParserFactory newInstance() throws org.xmlpull.v1.XmlPullParserException {
        return newInstance(null, null);
    }

    public boolean getFeature(java.lang.String str) {
        java.lang.Boolean bool = (java.lang.Boolean) this.features.get(str);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public boolean isNamespaceAware() {
        return getFeature(org.xmlpull.v1.XmlPullParser.FEATURE_PROCESS_NAMESPACES);
    }

    public boolean isValidating() {
        return getFeature(org.xmlpull.v1.XmlPullParser.FEATURE_VALIDATION);
    }

    public org.xmlpull.v1.XmlPullParser newPullParser() throws org.xmlpull.v1.XmlPullParserException {
        java.util.Vector vector = this.parserClasses;
        if (vector == null) {
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append("Factory initialization was incomplete - has not tried ");
            stringBuffer.append(this.classNamesLocation);
            throw new org.xmlpull.v1.XmlPullParserException(stringBuffer.toString());
        }
        if (vector.size() == 0) {
            java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
            stringBuffer2.append("No valid parser classes found in ");
            stringBuffer2.append(this.classNamesLocation);
            throw new org.xmlpull.v1.XmlPullParserException(stringBuffer2.toString());
        }
        java.lang.StringBuffer stringBuffer3 = new java.lang.StringBuffer();
        for (int i = 0; i < this.parserClasses.size(); i++) {
            java.lang.Class cls = (java.lang.Class) this.parserClasses.elementAt(i);
            try {
                org.xmlpull.v1.XmlPullParser xmlPullParser = (org.xmlpull.v1.XmlPullParser) cls.newInstance();
                java.util.Enumeration enumerationKeys = this.features.keys();
                while (enumerationKeys.hasMoreElements()) {
                    java.lang.String str = (java.lang.String) enumerationKeys.nextElement();
                    java.lang.Boolean bool = (java.lang.Boolean) this.features.get(str);
                    if (bool != null && bool.booleanValue()) {
                        xmlPullParser.setFeature(str, true);
                    }
                }
                return xmlPullParser;
            } catch (java.lang.Exception e) {
                java.lang.StringBuffer stringBuffer4 = new java.lang.StringBuffer();
                stringBuffer4.append(cls.getName());
                stringBuffer4.append(": ");
                stringBuffer4.append(e.toString());
                stringBuffer4.append(F60.c.b);
                stringBuffer3.append(stringBuffer4.toString());
            }
        }
        java.lang.StringBuffer stringBuffer5 = new java.lang.StringBuffer();
        stringBuffer5.append("could not create parser: ");
        stringBuffer5.append((java.lang.Object) stringBuffer3);
        throw new org.xmlpull.v1.XmlPullParserException(stringBuffer5.toString());
    }

    public org.xmlpull.v1.XmlSerializer newSerializer() throws org.xmlpull.v1.XmlPullParserException {
        java.util.Vector vector = this.serializerClasses;
        if (vector == null) {
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append("Factory initialization incomplete - has not tried ");
            stringBuffer.append(this.classNamesLocation);
            throw new org.xmlpull.v1.XmlPullParserException(stringBuffer.toString());
        }
        if (vector.size() == 0) {
            java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
            stringBuffer2.append("No valid serializer classes found in ");
            stringBuffer2.append(this.classNamesLocation);
            throw new org.xmlpull.v1.XmlPullParserException(stringBuffer2.toString());
        }
        java.lang.StringBuffer stringBuffer3 = new java.lang.StringBuffer();
        for (int i = 0; i < this.serializerClasses.size(); i++) {
            java.lang.Class cls = (java.lang.Class) this.serializerClasses.elementAt(i);
            try {
                return (org.xmlpull.v1.XmlSerializer) cls.newInstance();
            } catch (java.lang.Exception e) {
                java.lang.StringBuffer stringBuffer4 = new java.lang.StringBuffer();
                stringBuffer4.append(cls.getName());
                stringBuffer4.append(": ");
                stringBuffer4.append(e.toString());
                stringBuffer4.append(F60.c.b);
                stringBuffer3.append(stringBuffer4.toString());
            }
        }
        java.lang.StringBuffer stringBuffer5 = new java.lang.StringBuffer();
        stringBuffer5.append("could not create serializer: ");
        stringBuffer5.append((java.lang.Object) stringBuffer3);
        throw new org.xmlpull.v1.XmlPullParserException(stringBuffer5.toString());
    }

    public void setFeature(java.lang.String str, boolean z) throws org.xmlpull.v1.XmlPullParserException {
        this.features.put(str, new java.lang.Boolean(z));
    }

    public void setNamespaceAware(boolean z) {
        this.features.put(org.xmlpull.v1.XmlPullParser.FEATURE_PROCESS_NAMESPACES, new java.lang.Boolean(z));
    }

    public void setValidating(boolean z) {
        this.features.put(org.xmlpull.v1.XmlPullParser.FEATURE_VALIDATION, new java.lang.Boolean(z));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static org.xmlpull.v1.XmlPullParserFactory newInstance(java.lang.String str, java.lang.Class cls) throws org.xmlpull.v1.XmlPullParserException, java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.ClassNotFoundException, java.io.IOException {
        java.lang.String string;
        java.lang.Class<?> cls2;
        java.lang.Object objNewInstance;
        boolean z;
        if (cls == null) {
            cls = referenceContextClass;
        }
        if (str == null || str.length() == 0 || "DEFAULT".equals(str)) {
            try {
                java.io.InputStream resourceAsStream = cls.getResourceAsStream(RESOURCE_NAME);
                if (resourceAsStream == null) {
                    throw new org.xmlpull.v1.XmlPullParserException("resource not found: /META-INF/services/org.xmlpull.v1.XmlPullParserFactory make sure that parser implementing XmlPull API is available");
                }
                java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
                while (true) {
                    int i = resourceAsStream.read();
                    if (i < 0) {
                        break;
                    }
                    if (i > 32) {
                        stringBuffer.append((char) i);
                    }
                }
                resourceAsStream.close();
                str = stringBuffer.toString();
                java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
                stringBuffer2.append("resource /META-INF/services/org.xmlpull.v1.XmlPullParserFactory that contained '");
                stringBuffer2.append(str);
                stringBuffer2.append("'");
                string = stringBuffer2.toString();
            } catch (java.lang.Exception e) {
                throw new org.xmlpull.v1.XmlPullParserException(null, null, e);
            }
        } else {
            java.lang.StringBuffer stringBuffer3 = new java.lang.StringBuffer();
            stringBuffer3.append("parameter classNames to newInstance() that contained '");
            stringBuffer3.append(str);
            stringBuffer3.append("'");
            string = stringBuffer3.toString();
        }
        java.util.Vector vector = new java.util.Vector();
        java.util.Vector vector2 = new java.util.Vector();
        org.xmlpull.v1.XmlPullParserFactory xmlPullParserFactory = null;
        int i2 = 0;
        while (i2 < str.length()) {
            int iIndexOf = str.indexOf(44, i2);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            java.lang.String strSubstring = str.substring(i2, iIndexOf);
            try {
                cls2 = java.lang.Class.forName(strSubstring);
                try {
                    objNewInstance = cls2.newInstance();
                } catch (java.lang.Exception unused) {
                    objNewInstance = null;
                    if (cls2 == null) {
                    }
                    i2 = iIndexOf + 1;
                }
            } catch (java.lang.Exception unused2) {
                cls2 = null;
            }
            if (cls2 == null) {
                boolean z2 = true;
                if (objNewInstance instanceof org.xmlpull.v1.XmlPullParser) {
                    vector.addElement(cls2);
                    z = true;
                } else {
                    z = false;
                }
                if (objNewInstance instanceof org.xmlpull.v1.XmlSerializer) {
                    vector2.addElement(cls2);
                    z = true;
                }
                if (!(objNewInstance instanceof org.xmlpull.v1.XmlPullParserFactory)) {
                    z2 = z;
                } else if (xmlPullParserFactory == null) {
                    xmlPullParserFactory = (org.xmlpull.v1.XmlPullParserFactory) objNewInstance;
                }
                if (!z2) {
                    java.lang.StringBuffer stringBuffer4 = new java.lang.StringBuffer();
                    stringBuffer4.append("incompatible class: ");
                    stringBuffer4.append(strSubstring);
                    throw new org.xmlpull.v1.XmlPullParserException(stringBuffer4.toString());
                }
            }
            i2 = iIndexOf + 1;
        }
        if (xmlPullParserFactory == null) {
            xmlPullParserFactory = new org.xmlpull.v1.XmlPullParserFactory();
        }
        xmlPullParserFactory.parserClasses = vector;
        xmlPullParserFactory.serializerClasses = vector2;
        xmlPullParserFactory.classNamesLocation = string;
        return xmlPullParserFactory;
    }
}
