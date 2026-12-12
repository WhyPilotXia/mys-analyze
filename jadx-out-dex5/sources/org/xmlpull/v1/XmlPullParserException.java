package org.xmlpull.v1;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class XmlPullParserException extends java.lang.Exception {
    protected int column;
    protected java.lang.Throwable detail;
    protected int row;

    public XmlPullParserException(java.lang.String str) {
        super(str);
        this.row = -1;
        this.column = -1;
    }

    public int getColumnNumber() {
        return this.column;
    }

    public java.lang.Throwable getDetail() {
        return this.detail;
    }

    public int getLineNumber() {
        return this.row;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        if (this.detail == null) {
            super.printStackTrace();
            return;
        }
        java.io.PrintStream printStream = java.lang.System.err;
        synchronized (printStream) {
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            stringBuffer.append(super.getMessage());
            stringBuffer.append("; nested exception is:");
            printStream.println(stringBuffer.toString());
            this.detail.printStackTrace();
        }
    }

    public XmlPullParserException(java.lang.String str, org.xmlpull.v1.XmlPullParser xmlPullParser, java.lang.Throwable th) {
        java.lang.String string;
        java.lang.String string2;
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        java.lang.String string3 = "";
        if (str == null) {
            string = "";
        } else {
            java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
            stringBuffer2.append(str);
            stringBuffer2.append(org.eclipse.jgit.transport.M.c);
            string = stringBuffer2.toString();
        }
        stringBuffer.append(string);
        if (xmlPullParser == null) {
            string2 = "";
        } else {
            java.lang.StringBuffer stringBuffer3 = new java.lang.StringBuffer();
            stringBuffer3.append("(position:");
            stringBuffer3.append(xmlPullParser.getPositionDescription());
            stringBuffer3.append(") ");
            string2 = stringBuffer3.toString();
        }
        stringBuffer.append(string2);
        if (th != null) {
            java.lang.StringBuffer stringBuffer4 = new java.lang.StringBuffer();
            stringBuffer4.append("caused by: ");
            stringBuffer4.append(th);
            string3 = stringBuffer4.toString();
        }
        stringBuffer.append(string3);
        super(stringBuffer.toString());
        this.row = -1;
        this.column = -1;
        if (xmlPullParser != null) {
            this.row = xmlPullParser.getLineNumber();
            this.column = xmlPullParser.getColumnNumber();
        }
        this.detail = th;
    }
}
