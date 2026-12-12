package org.xmlpull.v1;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface XmlPullParser {
    public static final int CDSECT = 5;
    public static final int COMMENT = 9;
    public static final int DOCDECL = 10;
    public static final int END_DOCUMENT = 1;
    public static final int END_TAG = 3;
    public static final int ENTITY_REF = 6;
    public static final java.lang.String FEATURE_PROCESS_DOCDECL = "http://xmlpull.org/v1/doc/features.html#process-docdecl";
    public static final java.lang.String FEATURE_PROCESS_NAMESPACES = "http://xmlpull.org/v1/doc/features.html#process-namespaces";
    public static final java.lang.String FEATURE_REPORT_NAMESPACE_ATTRIBUTES = "http://xmlpull.org/v1/doc/features.html#report-namespace-prefixes";
    public static final java.lang.String FEATURE_VALIDATION = "http://xmlpull.org/v1/doc/features.html#validation";
    public static final int IGNORABLE_WHITESPACE = 7;
    public static final java.lang.String NO_NAMESPACE = "";
    public static final int PROCESSING_INSTRUCTION = 8;
    public static final int START_DOCUMENT = 0;
    public static final int START_TAG = 2;
    public static final int TEXT = 4;
    public static final java.lang.String[] TYPES = {"START_DOCUMENT", "END_DOCUMENT", "START_TAG", "END_TAG", "TEXT", "CDSECT", "ENTITY_REF", "IGNORABLE_WHITESPACE", "PROCESSING_INSTRUCTION", "COMMENT", "DOCDECL"};

    void defineEntityReplacementText(java.lang.String str, java.lang.String str2) throws org.xmlpull.v1.XmlPullParserException;

    int getAttributeCount();

    java.lang.String getAttributeName(int i);

    java.lang.String getAttributeNamespace(int i);

    java.lang.String getAttributePrefix(int i);

    java.lang.String getAttributeType(int i);

    java.lang.String getAttributeValue(int i);

    java.lang.String getAttributeValue(java.lang.String str, java.lang.String str2);

    int getColumnNumber();

    int getDepth();

    int getEventType() throws org.xmlpull.v1.XmlPullParserException;

    boolean getFeature(java.lang.String str);

    java.lang.String getInputEncoding();

    int getLineNumber();

    java.lang.String getName();

    java.lang.String getNamespace();

    java.lang.String getNamespace(java.lang.String str);

    int getNamespaceCount(int i) throws org.xmlpull.v1.XmlPullParserException;

    java.lang.String getNamespacePrefix(int i) throws org.xmlpull.v1.XmlPullParserException;

    java.lang.String getNamespaceUri(int i) throws org.xmlpull.v1.XmlPullParserException;

    java.lang.String getPositionDescription();

    java.lang.String getPrefix();

    java.lang.Object getProperty(java.lang.String str);

    java.lang.String getText();

    char[] getTextCharacters(int[] iArr);

    boolean isAttributeDefault(int i);

    boolean isEmptyElementTag() throws org.xmlpull.v1.XmlPullParserException;

    boolean isWhitespace() throws org.xmlpull.v1.XmlPullParserException;

    int next() throws org.xmlpull.v1.XmlPullParserException, java.io.IOException;

    int nextTag() throws org.xmlpull.v1.XmlPullParserException, java.io.IOException;

    java.lang.String nextText() throws org.xmlpull.v1.XmlPullParserException, java.io.IOException;

    int nextToken() throws org.xmlpull.v1.XmlPullParserException, java.io.IOException;

    void require(int i, java.lang.String str, java.lang.String str2) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException;

    void setFeature(java.lang.String str, boolean z) throws org.xmlpull.v1.XmlPullParserException;

    void setInput(java.io.InputStream inputStream, java.lang.String str) throws org.xmlpull.v1.XmlPullParserException;

    void setInput(java.io.Reader reader) throws org.xmlpull.v1.XmlPullParserException;

    void setProperty(java.lang.String str, java.lang.Object obj) throws org.xmlpull.v1.XmlPullParserException;
}
