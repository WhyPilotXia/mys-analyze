package bs;

@x0.v(parameters = 1)
@android.annotation.SuppressLint({"ViewConstructor"})
/* renamed from: bs.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0537a extends tw.b {
    public static final int G = 0;

    public void J() {
        if (((tw.a) this).h == 0 || ((tw.a) this).i == 0) {
            super.J();
            return;
        }
        float[] fArr = new float[16];
        java.lang.System.arraycopy(((tw.a) this).d, 0, fArr, 0, 16);
        android.opengl.Matrix.setIdentityM(((tw.a) this).d, 0);
        android.opengl.Matrix.scaleM(((tw.a) this).d, 0, ((tw.a) this).f / ((tw.a) this).c.getWidth(), ((tw.a) this).g / ((tw.a) this).c.getHeight(), 1.0f);
        float fMax = java.lang.Math.max(((tw.a) this).c.getWidth() / ((tw.a) this).f, ((tw.a) this).c.getHeight() / ((tw.a) this).g);
        android.opengl.Matrix.scaleM(((tw.a) this).d, 0, fMax, fMax, 1.0f);
        super.J();
        ((tw.a) this).d = fArr;
    }

    public void j() {
        android.opengl.Matrix.scaleM(((tw.a) this).d, 0, 1.0f, 1.0f, 1.0f);
    }

    public void onDrawFrame(@D60.l javax.microedition.khronos.opengles.GL10 gl10) {
        kotlin.jvm.internal.K.p(gl10, "glUnused");
        try {
            super.onDrawFrame(gl10);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    public void onSurfaceCreated(@D60.l javax.microedition.khronos.opengles.GL10 gl10, @D60.l javax.microedition.khronos.egl.EGLConfig eGLConfig) {
        kotlin.jvm.internal.K.p(gl10, "glUnused");
        kotlin.jvm.internal.K.p(eGLConfig, "config");
        super.onSurfaceCreated(gl10, eGLConfig);
    }
}
