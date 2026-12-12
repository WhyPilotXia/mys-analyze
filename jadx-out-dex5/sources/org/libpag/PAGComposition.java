package org.libpag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class PAGComposition extends org.libpag.PAGLayer {
    static {
        B60.a.e("pag");
        nativeInit();
    }

    public PAGComposition(long j) {
        super(j);
    }

    public static native org.libpag.PAGComposition Make(int i, int i2);

    private static native void nativeInit();

    public native void addLayer(org.libpag.PAGLayer pAGLayer);

    public native void addLayerAt(org.libpag.PAGLayer pAGLayer, int i);

    public native java.nio.ByteBuffer audioBytes();

    public native org.libpag.PAGMarker[] audioMarkers();

    public native long audioStartTime();

    public native boolean contains(org.libpag.PAGLayer pAGLayer);

    public native org.libpag.PAGLayer getLayerAt(int i);

    public native int getLayerIndex(org.libpag.PAGLayer pAGLayer);

    public native org.libpag.PAGLayer[] getLayersByName(java.lang.String str);

    public native org.libpag.PAGLayer[] getLayersUnderPoint(float f, float f2);

    public native int height();

    public native int numChildren();

    public native void removeAllLayers();

    public native org.libpag.PAGLayer removeLayer(org.libpag.PAGLayer pAGLayer);

    public native org.libpag.PAGLayer removeLayerAt(int i);

    public native void setContentSize(int i, int i2);

    public native void setLayerIndex(org.libpag.PAGLayer pAGLayer, int i);

    public native void swapLayer(org.libpag.PAGLayer pAGLayer, org.libpag.PAGLayer pAGLayer2);

    public native void swapLayerAt(int i, int i2);

    public native int width();
}
