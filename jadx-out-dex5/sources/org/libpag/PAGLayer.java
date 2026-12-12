package org.libpag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class PAGLayer {
    public static final int LayerTypeImage = 5;
    public static final int LayerTypeNull = 1;
    public static final int LayerTypePreCompose = 6;
    public static final int LayerTypeShape = 4;
    public static final int LayerTypeSolid = 2;
    public static final int LayerTypeText = 3;
    public static final int LayerTypeUnknown = 0;
    protected long nativeContext;

    static {
        B60.a.e("pag");
        nativeInit();
    }

    public PAGLayer(long j) {
        this.nativeContext = j;
    }

    private native void getTotalMatrix(float[] fArr);

    private native void matrix(float[] fArr);

    private native boolean nativeEquals(org.libpag.PAGLayer pAGLayer);

    private static native void nativeInit();

    private native void nativeRelease();

    private native void setMatrix(float[] fArr);

    public native long currentTime();

    public native long duration();

    public native int editableIndex();

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof org.libpag.PAGLayer) {
            return nativeEquals((org.libpag.PAGLayer) obj);
        }
        return false;
    }

    public native boolean excludedFromTimeline();

    public void finalize() {
        nativeRelease();
    }

    public native float frameRate();

    public native android.graphics.RectF getBounds();

    public native double getProgress();

    public android.graphics.Matrix getTotalMatrix() {
        float[] fArr = new float[9];
        getTotalMatrix(fArr);
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        matrix.setValues(fArr);
        return matrix;
    }

    public native long globalToLocalTime(long j);

    public int hashCode() {
        long j = this.nativeContext;
        return ((int) (j ^ (j >>> 32))) + 527;
    }

    public native java.lang.String layerName();

    public native int layerType();

    public native long localTimeToGlobal(long j);

    public native org.libpag.PAGMarker[] markers();

    public android.graphics.Matrix matrix() {
        float[] fArr = new float[9];
        matrix(fArr);
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        matrix.setValues(fArr);
        return matrix;
    }

    public native org.libpag.PAGComposition parent();

    public native void resetMatrix();

    public native void setCurrentTime(long j);

    public native void setExcludedFromTimeline(boolean z);

    public void setMatrix(android.graphics.Matrix matrix) {
        if (matrix == null) {
            return;
        }
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        setMatrix(fArr);
    }

    public native void setProgress(double d);

    public native void setStartTime(long j);

    public native void setVisible(boolean z);

    public native long startTime();

    public native org.libpag.PAGLayer trackMatteLayer();

    public native boolean visible();
}
