package org.libpag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class PAGImageLayer extends org.libpag.PAGLayer {
    static {
        B60.a.e("pag");
        nativeInit();
    }

    public PAGImageLayer(long j) {
        super(j);
    }

    public static org.libpag.PAGImageLayer Make(int i, int i2, long j) {
        long jNativeMake = nativeMake(i, i2, j);
        if (jNativeMake == 0) {
            return null;
        }
        return new org.libpag.PAGImageLayer(jNativeMake);
    }

    private static native void nativeInit();

    private static native long nativeMake(int i, int i2, long j);

    private native void replaceImage(long j);

    private native void setImage(long j);

    public native long contentDuration();

    public native org.libpag.PAGVideoRange[] getVideoRanges();

    public native java.nio.ByteBuffer imageBytes();

    public void replaceImage(org.libpag.PAGImage pAGImage) {
        replaceImage(pAGImage == null ? 0L : pAGImage.nativeContext);
    }

    public void setImage(org.libpag.PAGImage pAGImage) {
        setImage(pAGImage == null ? 0L : pAGImage.nativeContext);
    }
}
