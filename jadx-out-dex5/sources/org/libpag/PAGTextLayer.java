package org.libpag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class PAGTextLayer extends org.libpag.PAGLayer {
    static {
        B60.a.e("pag");
        nativeInit();
    }

    public PAGTextLayer(long j) {
        super(j);
    }

    private static native void nativeInit();

    private native void setFont(java.lang.String str, java.lang.String str2);

    public native int fillColor();

    public native org.libpag.PAGFont font();

    public native float fontSize();

    public native void reset();

    public native void setFillColor(int i);

    public void setFont(org.libpag.PAGFont pAGFont) {
        setFont(pAGFont.fontFamily, pAGFont.fontStyle);
    }

    public native void setFontSize(float f);

    public native void setStrokeColor(int i);

    public native void setText(java.lang.String str);

    public native int strokeColor();

    public native java.lang.String text();
}
