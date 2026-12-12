package org.libpag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class PAGSurface {
    private android.view.Surface a = null;
    private boolean b = false;
    private int c = 0;
    long nativeSurface;

    static {
        B60.a.e("pag");
        nativeInit();
    }

    private PAGSurface(long j) {
        this.nativeSurface = j;
    }

    public static org.libpag.PAGSurface FromSurface(android.view.Surface surface) {
        return FromSurface(surface, android.opengl.EGL14.EGL_NO_CONTEXT);
    }

    public static org.libpag.PAGSurface FromSurfaceTexture(android.graphics.SurfaceTexture surfaceTexture) {
        return FromSurfaceTexture(surfaceTexture, android.opengl.EGL14.EGL_NO_CONTEXT);
    }

    public static org.libpag.PAGSurface FromTexture(int i, int i2, int i3) {
        return FromTexture(i, i2, i3, false);
    }

    public static org.libpag.PAGSurface FromTextureForAsyncThread(int i, int i2, int i3) {
        return FromTextureForAsyncThread(i, i2, i3, false);
    }

    public static org.libpag.PAGSurface MakeOffscreen(int i, int i2) {
        long jSetupOffscreen = SetupOffscreen(i, i2);
        if (jSetupOffscreen == 0) {
            return null;
        }
        return new org.libpag.PAGSurface(jSetupOffscreen);
    }

    private static native long SetupFromSurfaceWithGLContext(android.view.Surface surface, long j);

    public static native long SetupFromTexture(int i, int i2, int i3, boolean z, boolean z2);

    private static native long SetupOffscreen(int i, int i2);

    private native void nativeFinalize();

    private static native void nativeInit();

    private native void nativeRelease();

    public native boolean clearAll();

    public native boolean copyPixelsTo(android.graphics.Bitmap bitmap);

    public void finalize() {
        nativeFinalize();
    }

    public native void freeCache();

    public native int height();

    public android.graphics.Bitmap makeSnapshot() {
        android.util.Pair pairA = org.libpag.a.a(width(), height(), true);
        if (pairA.first == null) {
            return null;
        }
        java.lang.Object obj = pairA.second;
        if (obj != null) {
            ((android.hardware.HardwareBuffer) obj).close();
        }
        if (copyPixelsTo((android.graphics.Bitmap) pairA.first)) {
            return (android.graphics.Bitmap) pairA.first;
        }
        return null;
    }

    public void release() {
        android.view.Surface surface;
        freeCache();
        if (this.b && (surface = this.a) != null) {
            surface.release();
        }
        nativeRelease();
    }

    public native void updateSize();

    public native int width();

    public static org.libpag.PAGSurface FromSurface(android.view.Surface surface, android.opengl.EGLContext eGLContext) {
        if (surface == null) {
            return null;
        }
        long jSetupFromSurfaceWithGLContext = SetupFromSurfaceWithGLContext(surface, (eGLContext == null || eGLContext == android.opengl.EGL14.EGL_NO_CONTEXT) ? 0L : eGLContext.getNativeHandle());
        if (jSetupFromSurfaceWithGLContext == 0) {
            return null;
        }
        org.libpag.PAGSurface pAGSurface = new org.libpag.PAGSurface(jSetupFromSurfaceWithGLContext);
        pAGSurface.a = surface;
        return pAGSurface;
    }

    public static org.libpag.PAGSurface FromSurfaceTexture(android.graphics.SurfaceTexture surfaceTexture, android.opengl.EGLContext eGLContext) {
        if (surfaceTexture == null) {
            return null;
        }
        org.libpag.PAGSurface pAGSurfaceFromSurface = FromSurface(new android.view.Surface(surfaceTexture), eGLContext);
        if (pAGSurfaceFromSurface != null) {
            pAGSurfaceFromSurface.b = true;
        }
        return pAGSurfaceFromSurface;
    }

    public static org.libpag.PAGSurface FromTexture(int i, int i2, int i3, boolean z) {
        long jSetupFromTexture = SetupFromTexture(i, i2, i3, z, false);
        if (jSetupFromTexture == 0) {
            return null;
        }
        org.libpag.PAGSurface pAGSurface = new org.libpag.PAGSurface(jSetupFromTexture);
        pAGSurface.c = i;
        return pAGSurface;
    }

    public static org.libpag.PAGSurface FromTextureForAsyncThread(int i, int i2, int i3, boolean z) {
        long jSetupFromTexture = SetupFromTexture(i, i2, i3, z, true);
        if (jSetupFromTexture == 0) {
            return null;
        }
        org.libpag.PAGSurface pAGSurface = new org.libpag.PAGSurface(jSetupFromTexture);
        pAGSurface.c = i;
        return pAGSurface;
    }
}
