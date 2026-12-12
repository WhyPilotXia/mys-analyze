package org.libpag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class PAGPlayer {
    private org.libpag.PAGSurface a = null;
    private long nativeContext = 0;

    static {
        B60.a.e("ffavc");
        B60.a.e("pag");
        nativeInit();
    }

    public PAGPlayer() {
        nativeSetup();
        B60.e.e();
    }

    private native void nativeFinalize();

    private native void nativeGetMatrix(float[] fArr);

    private static final native void nativeInit();

    private final native void nativeRelease();

    private native void nativeSetMatrix(float f, float f2, float f3, float f4, float f5, float f6);

    private native void nativeSetSurface(long j);

    private final native void nativeSetup();

    public native boolean cacheEnabled();

    public native float cacheScale();

    public native long currentFrame();

    public native long duration();

    public void finalize() {
        nativeFinalize();
    }

    public boolean flush() {
        return flushAndFenceSync(null);
    }

    public native boolean flushAndFenceSync(long[] jArr);

    public native android.graphics.RectF getBounds(org.libpag.PAGLayer pAGLayer);

    public native org.libpag.PAGComposition getComposition();

    public native org.libpag.PAGLayer[] getLayersUnderPoint(float f, float f2);

    public native double getProgress();

    public org.libpag.PAGSurface getSurface() {
        return this.a;
    }

    public native boolean hitTestPoint(org.libpag.PAGLayer pAGLayer, float f, float f2, boolean z);

    public android.graphics.Matrix matrix() {
        float[] fArr = new float[9];
        nativeGetMatrix(fArr);
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        matrix.setValues(fArr);
        return matrix;
    }

    public native float maxFrameRate();

    public native void prepare();

    public void release() {
        nativeRelease();
    }

    public native int scaleMode();

    public native void setCacheEnabled(boolean z);

    public native void setCacheScale(float f);

    public native void setComposition(org.libpag.PAGComposition pAGComposition);

    public void setMatrix(android.graphics.Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        nativeSetMatrix(fArr[0], fArr[3], fArr[1], fArr[4], fArr[2], fArr[5]);
    }

    public native void setMaxFrameRate(float f);

    public native void setProgress(double d);

    public native void setScaleMode(int i);

    public void setSurface(org.libpag.PAGSurface pAGSurface) {
        this.a = pAGSurface;
        if (pAGSurface == null) {
            nativeSetSurface(0L);
        } else {
            nativeSetSurface(pAGSurface.nativeSurface);
        }
    }

    public native void setUseDiskCache(boolean z);

    public native void setVideoEnabled(boolean z);

    public native boolean useDiskCache();

    public native boolean videoEnabled();

    public native boolean waitSync(long j);
}
