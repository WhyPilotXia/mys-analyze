package org.xmlpull.v1;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface XmlSerializer {
    org.xmlpull.v1.XmlSerializer attribute(java.lang.String str, java.lang.String str2, java.lang.String str3) throws java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException;

    void cdsect(java.lang.String str) throws java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException;

    void comment(java.lang.String str) throws java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException;

    void docdecl(java.lang.String str) throws java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException;

    void endDocument() throws java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException;

    org.xmlpull.v1.XmlSerializer endTag(java.lang.String str, java.lang.String str2) throws java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException;

    void entityRef(java.lang.String str) throws java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException;

    void flush() throws java.io.IOException;

    int getDepth();

    boolean getFeature(java.lang.String str);

    java.lang.String getName();

    java.lang.String getNamespace();

    java.lang.String getPrefix(java.lang.String str, boolean z) throws java.lang.IllegalArgumentException;

    java.lang.Object getProperty(java.lang.String str);

    void ignorableWhitespace(java.lang.String str) throws java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException;

    void processingInstruction(java.lang.String str) throws java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException;

    void setFeature(java.lang.String str, boolean z) throws java.lang.IllegalStateException, java.lang.IllegalArgumentException;

    void setOutput(java.io.OutputStream outputStream, java.lang.String str) throws java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException;

    void setOutput(java.io.Writer writer) throws java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException;

    void setPrefix(java.lang.String str, java.lang.String str2) throws java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException;

    void setProperty(java.lang.String str, java.lang.Object obj) throws java.lang.IllegalStateException, java.lang.IllegalArgumentException;

    void startDocument(java.lang.String str, java.lang.Boolean bool) throws java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException;

    org.xmlpull.v1.XmlSerializer startTag(java.lang.String str, java.lang.String str2) throws java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException;

    org.xmlpull.v1.XmlSerializer text(java.lang.String str) throws java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException;

    org.xmlpull.v1.XmlSerializer text(char[] cArr, int i, int i2) throws java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException;
}
