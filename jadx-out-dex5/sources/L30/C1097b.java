package l30;

/* renamed from: l30.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1097b {
    public static final float[] a = {(float) (0.5d / java.lang.Math.sqrt(2.0d)), (float) (0.25d / java.lang.Math.cos(0.19634954084936207d)), (float) (0.25d / java.lang.Math.cos(0.39269908169872414d)), (float) (0.25d / java.lang.Math.cos(0.5890486225480862d)), (float) (0.25d / java.lang.Math.cos(0.7853981633974483d)), (float) (0.25d / java.lang.Math.cos(0.9817477042468103d)), (float) (0.25d / java.lang.Math.cos(1.1780972450961724d)), (float) (0.25d / java.lang.Math.cos(1.3744467859455345d))};
    public static final float[] b = {(float) ((8.0d / java.lang.Math.sqrt(2.0d)) * 0.0625d), (float) ((java.lang.Math.cos(0.19634954084936207d) * 4.0d) * 0.125d), (float) ((java.lang.Math.cos(0.39269908169872414d) * 4.0d) * 0.125d), (float) ((java.lang.Math.cos(0.5890486225480862d) * 4.0d) * 0.125d), (float) ((java.lang.Math.cos(0.7853981633974483d) * 4.0d) * 0.125d), (float) ((java.lang.Math.cos(0.9817477042468103d) * 4.0d) * 0.125d), (float) ((java.lang.Math.cos(1.1780972450961724d) * 4.0d) * 0.125d), (float) ((java.lang.Math.cos(1.3744467859455345d) * 4.0d) * 0.125d)};
    public static final float c;
    public static final float d;
    public static final float e;
    public static final float f;
    public static final float g;
    public static final float h;
    public static final float i;
    public static final float j;
    public static final float k;
    public static final float l;

    static {
        float fCos = (float) java.lang.Math.cos(0.7853981633974483d);
        c = fCos;
        d = (float) (java.lang.Math.cos(0.39269908169872414d) - java.lang.Math.cos(1.1780972450961724d));
        e = fCos;
        f = (float) (java.lang.Math.cos(0.39269908169872414d) + java.lang.Math.cos(1.1780972450961724d));
        g = (float) java.lang.Math.cos(1.1780972450961724d);
        float fCos2 = (float) (java.lang.Math.cos(0.39269908169872414d) * 2.0d);
        h = fCos2;
        i = (float) (java.lang.Math.cos(0.7853981633974483d) * 2.0d);
        float fCos3 = (float) (java.lang.Math.cos(1.1780972450961724d) * 2.0d);
        j = fCos3;
        k = fCos2 - fCos3;
        l = fCos2 + fCos3;
    }

    public static void a(float[] fArr) {
        float f2 = fArr[0];
        float f3 = fArr[7];
        float f4 = f2 + f3;
        float f5 = fArr[1];
        float f6 = fArr[6];
        float f7 = f5 + f6;
        float f8 = fArr[2];
        float f9 = fArr[5];
        float f10 = f8 + f9;
        float f11 = fArr[3];
        float f12 = fArr[4];
        float f13 = f11 + f12;
        float f14 = f8 - f9;
        float f15 = f5 - f6;
        float f16 = f2 - f3;
        float f17 = f4 + f13;
        float f18 = f7 + f10;
        float f19 = f4 - f13;
        float f20 = (f11 - f12) + f14;
        float f21 = f14 + f15;
        float f22 = f15 + f16;
        float f23 = ((f7 - f10) + f19) * c;
        float f24 = (f22 - f20) * g;
        float f25 = (f20 * d) - f24;
        float f26 = f21 * e;
        float f27 = (f22 * f) - f24;
        float f28 = f16 + f26;
        float f29 = f16 - f26;
        fArr[0] = f17 + f18;
        fArr[4] = f17 - f18;
        fArr[2] = f19 + f23;
        fArr[6] = f19 - f23;
        fArr[5] = f29 + f25;
        fArr[1] = f28 + f27;
        fArr[7] = f28 - f27;
        fArr[3] = f29 - f25;
    }

    public static void b(float[] fArr) {
        for (int i2 = 0; i2 < 8; i2++) {
            int i3 = i2 * 8;
            float f2 = fArr[i3];
            int i4 = i3 + 7;
            float f3 = fArr[i4];
            float f4 = f2 + f3;
            int i5 = i3 + 1;
            float f5 = fArr[i5];
            int i6 = i3 + 6;
            float f6 = fArr[i6];
            float f7 = f5 + f6;
            int i7 = i3 + 2;
            float f8 = fArr[i7];
            int i8 = i3 + 5;
            float f9 = fArr[i8];
            float f10 = f8 + f9;
            int i9 = i3 + 3;
            float f11 = fArr[i9];
            int i10 = i3 + 4;
            float f12 = fArr[i10];
            float f13 = f11 + f12;
            float f14 = f8 - f9;
            float f15 = f5 - f6;
            float f16 = f2 - f3;
            float f17 = f4 + f13;
            float f18 = f7 + f10;
            float f19 = f4 - f13;
            float f20 = (f11 - f12) + f14;
            float f21 = f14 + f15;
            float f22 = f15 + f16;
            float f23 = ((f7 - f10) + f19) * c;
            float f24 = (f22 - f20) * g;
            float f25 = (f20 * d) - f24;
            float f26 = f21 * e;
            float f27 = (f22 * f) - f24;
            float f28 = f16 + f26;
            float f29 = f16 - f26;
            fArr[i3] = f17 + f18;
            fArr[i10] = f17 - f18;
            fArr[i7] = f19 + f23;
            fArr[i6] = f19 - f23;
            fArr[i8] = f29 + f25;
            fArr[i5] = f28 + f27;
            fArr[i4] = f28 - f27;
            fArr[i9] = f29 - f25;
        }
        for (int i11 = 0; i11 < 8; i11++) {
            float f31 = fArr[i11];
            int i12 = i11 + 56;
            float f32 = fArr[i12];
            float f33 = f31 + f32;
            int i13 = i11 + 8;
            float f34 = fArr[i13];
            int i14 = i11 + 48;
            float f35 = fArr[i14];
            float f36 = f34 + f35;
            int i15 = i11 + 16;
            float f37 = fArr[i15];
            int i16 = i11 + 40;
            float f38 = fArr[i16];
            float f39 = f37 + f38;
            int i17 = i11 + 24;
            float f41 = fArr[i17];
            int i18 = i11 + 32;
            float f42 = fArr[i18];
            float f43 = f41 + f42;
            float f44 = f37 - f38;
            float f45 = f34 - f35;
            float f46 = f31 - f32;
            float f47 = f33 + f43;
            float f48 = f36 + f39;
            float f49 = f33 - f43;
            float f51 = (f41 - f42) + f44;
            float f52 = f44 + f45;
            float f53 = f45 + f46;
            float f54 = ((f36 - f39) + f49) * c;
            float f55 = (f53 - f51) * g;
            float f56 = (f51 * d) - f55;
            float f57 = f52 * e;
            float f58 = (f53 * f) - f55;
            float f59 = f46 + f57;
            float f61 = f46 - f57;
            fArr[i11] = f47 + f48;
            fArr[i18] = f47 - f48;
            fArr[i15] = f49 + f54;
            fArr[i14] = f49 - f54;
            fArr[i16] = f61 + f56;
            fArr[i13] = f59 + f58;
            fArr[i12] = f59 - f58;
            fArr[i17] = f61 - f56;
        }
    }

    public static void c(float[] fArr) {
        float f2 = fArr[2];
        float f3 = fArr[6];
        float f4 = f2 - f3;
        float f5 = f2 + f3;
        float f6 = fArr[5];
        float f7 = fArr[3];
        float f8 = f6 - f7;
        float f9 = fArr[1];
        float f10 = fArr[7];
        float f11 = f9 + f10;
        float f12 = f7 + f6;
        float f13 = f11 - f12;
        float f14 = f9 - f10;
        float f15 = f11 + f12;
        float f16 = j * (f8 + f14);
        float f17 = (k * f8) + f16;
        float f18 = (l * f14) - f16;
        float f19 = i;
        float f20 = f18 - f15;
        float f21 = f20 - (f13 * f19);
        float f22 = fArr[0];
        float f23 = fArr[4];
        float f24 = f22 - f23;
        float f25 = (f4 * f19) - f5;
        float f26 = f22 + f23;
        float f27 = f24 + f25;
        float f28 = f26 + f5;
        float f29 = f24 - f25;
        float f31 = f26 - f5;
        float f32 = f17 + f21;
        fArr[0] = f28 + f15;
        fArr[1] = f27 + f20;
        fArr[2] = f29 - f21;
        fArr[3] = f31 + f32;
        fArr[4] = f31 - f32;
        fArr[5] = f29 + f21;
        fArr[6] = f27 - f20;
        fArr[7] = f28 - f15;
    }

    public static void d(float[] fArr) {
        for (int i2 = 0; i2 < 8; i2++) {
            int i3 = i2 * 8;
            int i4 = i3 + 2;
            float f2 = fArr[i4];
            int i5 = i3 + 6;
            float f3 = fArr[i5];
            float f4 = f2 - f3;
            float f5 = f2 + f3;
            int i6 = i3 + 5;
            float f6 = fArr[i6];
            int i7 = i3 + 3;
            float f7 = fArr[i7];
            float f8 = f6 - f7;
            int i8 = i3 + 1;
            float f9 = fArr[i8];
            int i9 = i3 + 7;
            float f10 = fArr[i9];
            float f11 = f9 + f10;
            float f12 = f7 + f6;
            float f13 = f11 - f12;
            float f14 = f9 - f10;
            float f15 = f11 + f12;
            float f16 = j * (f8 + f14);
            float f17 = (k * f8) + f16;
            float f18 = (l * f14) - f16;
            float f19 = i;
            float f20 = f4 * f19;
            float f21 = f18 - f15;
            float f22 = f21 - (f13 * f19);
            float f23 = fArr[i3];
            int i10 = i3 + 4;
            float f24 = fArr[i10];
            float f25 = f23 - f24;
            float f26 = f20 - f5;
            float f27 = f23 + f24;
            float f28 = f25 + f26;
            float f29 = f27 + f5;
            float f31 = f25 - f26;
            float f32 = f27 - f5;
            float f33 = f17 + f22;
            fArr[i3] = f29 + f15;
            fArr[i8] = f28 + f21;
            fArr[i4] = f31 - f22;
            fArr[i7] = f32 + f33;
            fArr[i10] = f32 - f33;
            fArr[i6] = f31 + f22;
            fArr[i5] = f28 - f21;
            fArr[i9] = f29 - f15;
        }
        for (int i11 = 0; i11 < 8; i11++) {
            int i12 = i11 + 16;
            float f34 = fArr[i12];
            int i13 = i11 + 48;
            float f35 = fArr[i13];
            float f36 = f34 - f35;
            float f37 = f34 + f35;
            int i14 = i11 + 40;
            float f38 = fArr[i14];
            int i15 = i11 + 24;
            float f39 = fArr[i15];
            float f41 = f38 - f39;
            int i16 = i11 + 8;
            float f42 = fArr[i16];
            int i17 = i11 + 56;
            float f43 = fArr[i17];
            float f44 = f42 + f43;
            float f45 = f39 + f38;
            float f46 = f44 - f45;
            float f47 = f42 - f43;
            float f48 = f44 + f45;
            float f49 = j * (f41 + f47);
            float f51 = (k * f41) + f49;
            float f52 = (l * f47) - f49;
            float f53 = i;
            float f54 = f36 * f53;
            float f55 = f52 - f48;
            float f56 = f55 - (f46 * f53);
            float f57 = fArr[i11];
            int i18 = i11 + 32;
            float f58 = fArr[i18];
            float f59 = f57 - f58;
            float f61 = f54 - f37;
            float f62 = f57 + f58;
            float f63 = f59 + f61;
            float f64 = f62 + f37;
            float f65 = f59 - f61;
            float f66 = f62 - f37;
            float f67 = f51 + f56;
            fArr[i11] = f64 + f48;
            fArr[i16] = f63 + f55;
            fArr[i12] = f65 - f56;
            fArr[i15] = f66 + f67;
            fArr[i18] = f66 - f67;
            fArr[i14] = f65 + f56;
            fArr[i13] = f63 - f55;
            fArr[i17] = f64 - f48;
        }
    }

    public static void e(float[] fArr) {
        for (int i2 = 0; i2 < 8; i2++) {
            for (int i3 = 0; i3 < 8; i3++) {
                int i4 = (i2 * 8) + i3;
                float f2 = fArr[i4];
                float[] fArr2 = b;
                fArr[i4] = f2 * fArr2[i2] * fArr2[i3];
            }
        }
    }

    public static void f(float[] fArr) {
        for (int i2 = 0; i2 < 8; i2++) {
            fArr[i2] = fArr[i2] * b[i2];
        }
    }

    public static void g(float[] fArr) {
        for (int i2 = 0; i2 < 8; i2++) {
            for (int i3 = 0; i3 < 8; i3++) {
                int i4 = (i2 * 8) + i3;
                float f2 = fArr[i4];
                float[] fArr2 = a;
                fArr[i4] = f2 * fArr2[i2] * fArr2[i3];
            }
        }
    }

    public static void h(float[] fArr) {
        for (int i2 = 0; i2 < 8; i2++) {
            fArr[i2] = fArr[i2] * a[i2];
        }
    }
}
