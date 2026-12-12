package org.libpag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class PAGImage {
    long nativeContext;

    static {
        B60.a.e("pag");
        nativeInit();
    }

    public PAGImage(long j) {
        this.nativeContext = j;
    }

    public static org.libpag.PAGImage FromAssets(android.content.res.AssetManager assetManager, java.lang.String str) {
        long jLoadFromAssets = LoadFromAssets(assetManager, str);
        if (jLoadFromAssets == 0) {
            return null;
        }
        return new org.libpag.PAGImage(jLoadFromAssets);
    }

    public static org.libpag.PAGImage FromBitmap(android.graphics.Bitmap bitmap) {
        if (bitmap != null && bitmap.getConfig() == android.graphics.Bitmap.Config.ARGB_4444) {
            bitmap = bitmap.copy(android.graphics.Bitmap.Config.ARGB_8888, false);
        }
        long jLoadFromBitmap = LoadFromBitmap(bitmap);
        if (jLoadFromBitmap == 0) {
            return null;
        }
        return new org.libpag.PAGImage(jLoadFromBitmap);
    }

    public static org.libpag.PAGImage FromBytes(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        long jLoadFromBytes = LoadFromBytes(bArr, bArr.length);
        if (jLoadFromBytes == 0) {
            return null;
        }
        return new org.libpag.PAGImage(jLoadFromBytes);
    }

    public static org.libpag.PAGImage FromPath(java.lang.String str) {
        long jLoadFromPath = LoadFromPath(str);
        if (jLoadFromPath == 0) {
            return null;
        }
        return new org.libpag.PAGImage(jLoadFromPath);
    }

    public static org.libpag.PAGImage FromTexture(int i, int i2, int i3, int i4) {
        return FromTexture(i, i2, i3, i4, false);
    }

    private static native long LoadFromAssets(android.content.res.AssetManager assetManager, java.lang.String str);

    private static native long LoadFromBitmap(android.graphics.Bitmap bitmap);

    private static native long LoadFromBytes(byte[] bArr, int i);

    private static native long LoadFromPath(java.lang.String str);

    private static native long LoadFromTexture(int i, int i2, int i3, int i4, boolean z);

    private native void nativeFinalize();

    private native void nativeGetMatrix(float[] fArr);

    private static final native void nativeInit();

    private final native void nativeRelease();

    private native void nativeSetMatrix(float f, float f2, float f3, float f4, float f5, float f6);

    public void finalize() {
        nativeFinalize();
    }

    public native int height();

    public android.graphics.Matrix matrix() {
        float[] fArr = new float[9];
        nativeGetMatrix(fArr);
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        matrix.setValues(fArr);
        return matrix;
    }

    public void release() {
        nativeRelease();
    }

    public native int scaleMode();

    public void setMatrix(android.graphics.Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        nativeSetMatrix(fArr[0], fArr[3], fArr[1], fArr[4], fArr[2], fArr[5]);
    }

    public native void setScaleMode(int i);

    public native int width();

    public static org.libpag.PAGImage FromTexture(int i, int i2, int i3, int i4, boolean z) {
        long jLoadFromTexture = LoadFromTexture(i, i2, i3, i4, z);
        if (jLoadFromTexture == 0) {
            return null;
        }
        return new org.libpag.PAGImage(jLoadFromTexture);
    }
}
