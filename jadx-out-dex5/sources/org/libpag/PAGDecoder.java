package org.libpag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class PAGDecoder {
    private long nativeContext;

    static {
        B60.a.e("pag");
        nativeInit();
    }

    private PAGDecoder(long j) {
        this.nativeContext = j;
    }

    public static org.libpag.PAGDecoder Make(org.libpag.PAGComposition pAGComposition) {
        return Make(pAGComposition, pAGComposition.frameRate(), 1.0f);
    }

    private static native long MakeFrom(org.libpag.PAGComposition pAGComposition, float f, float f2);

    private native void nativeFinalize();

    private static native void nativeInit();

    private native void nativeRelease();

    public native boolean checkFrameChanged(int i);

    public native boolean copyFrameTo(android.graphics.Bitmap bitmap, int i);

    public void finalize() {
        nativeFinalize();
    }

    public android.graphics.Bitmap frameAtIndex(int i) {
        boolean zCopyFrameTo;
        android.util.Pair pairA = org.libpag.a.a(width(), height(), false);
        java.lang.Object obj = pairA.first;
        if (obj == null) {
            return null;
        }
        java.lang.Object obj2 = pairA.second;
        if (obj2 != null) {
            zCopyFrameTo = readFrame(i, (android.hardware.HardwareBuffer) obj2);
            ((android.hardware.HardwareBuffer) pairA.second).close();
        } else {
            zCopyFrameTo = copyFrameTo((android.graphics.Bitmap) obj, i);
        }
        if (zCopyFrameTo) {
            return (android.graphics.Bitmap) pairA.first;
        }
        return null;
    }

    public native float frameRate();

    public native int height();

    public native int numFrames();

    public native boolean readFrame(int i, android.hardware.HardwareBuffer hardwareBuffer);

    public void release() {
        nativeRelease();
    }

    public native int width();

    public static org.libpag.PAGDecoder Make(org.libpag.PAGComposition pAGComposition, float f, float f2) {
        long jMakeFrom = MakeFrom(pAGComposition, f, f2);
        if (jMakeFrom == 0) {
            return null;
        }
        return new org.libpag.PAGDecoder(jMakeFrom);
    }
}
