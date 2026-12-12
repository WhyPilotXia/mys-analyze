package D30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e extends D30.a {

    public static class a {
        public int a;
        public int b;
        public int c;
    }

    public static class b {
        public float a;
        public float b;
        public float c;
    }

    public e(int i, int[] iArr, int i2, int i3, int i4) {
        super(i, iArr, i2, i3, i4);
    }

    @Override // D30.a
    public void b(b30.j jVar, int[] iArr, int i, int i2) throws Z20.h, java.io.IOException {
        if (iArr == null || iArr.length != 3) {
            throw new Z20.h("Invalid length of bits per sample (expected 3).");
        }
        D30.e.a aVarC = c(d(iArr[0], (byte) iArr[1], (byte) iArr[2]));
        jVar.j(i, i2, java.lang.Math.min(255, java.lang.Math.max(0, aVarC.c)) | (java.lang.Math.min(255, java.lang.Math.max(0, aVarC.a)) << 16) | (-16777216) | (java.lang.Math.min(255, java.lang.Math.max(0, aVarC.b)) << 8));
    }

    public D30.e.a c(D30.e.b bVar) {
        float f = bVar.a / 100.0f;
        float f2 = bVar.b / 100.0f;
        float f3 = bVar.c / 100.0f;
        float f4 = (3.2406f * f) + ((-1.5372f) * f2) + ((-0.4986f) * f3);
        float f5 = ((-0.9689f) * f) + (1.8758f * f2) + (0.0415f * f3);
        float f6 = (f * 0.0557f) + (f2 * (-0.204f)) + (f3 * 1.057f);
        double d = f4;
        float fPow = d > 0.0031308d ? (((float) java.lang.Math.pow(d, 0.4166666666666667d)) * 1.055f) - 0.055f : f4 * 12.92f;
        double d2 = f5;
        float fPow2 = d2 > 0.0031308d ? (((float) java.lang.Math.pow(d2, 0.4166666666666667d)) * 1.055f) - 0.055f : f5 * 12.92f;
        double d3 = f6;
        float fPow3 = d3 > 0.0031308d ? (((float) java.lang.Math.pow(d3, 0.4166666666666667d)) * 1.055f) - 0.055f : f6 * 12.92f;
        D30.e.a aVar = new D30.e.a();
        aVar.a = (int) (fPow * 255.0f);
        aVar.b = (int) (fPow2 * 255.0f);
        aVar.c = (int) (fPow3 * 255.0f);
        return aVar;
    }

    public D30.e.b d(int i, int i2, int i3) {
        float f = (((i * 100.0f) / 255.0f) + 16.0f) / 116.0f;
        float f2 = (i2 / 500.0f) + f;
        float f3 = f - (i3 / 200.0f);
        float fPow = (float) java.lang.Math.pow(f2, 3.0d);
        float fPow2 = (float) java.lang.Math.pow(f, 3.0d);
        float fPow3 = (float) java.lang.Math.pow(f3, 3.0d);
        if (fPow2 <= 0.008856f) {
            fPow2 = (f - 0.13793103f) / 7.787f;
        }
        if (fPow <= 0.008856f) {
            fPow = (f2 - 0.13793103f) / 7.787f;
        }
        if (fPow3 <= 0.008856f) {
            fPow3 = (f3 - 0.13793103f) / 7.787f;
        }
        D30.e.b bVar = new D30.e.b();
        bVar.a = fPow * 95.047f;
        bVar.b = fPow2 * 100.0f;
        bVar.c = fPow3 * 108.883f;
        return bVar;
    }
}
