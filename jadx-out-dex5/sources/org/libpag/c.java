package org.libpag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
abstract class c {

    public static class a {
        int a;
        int b;
        long c;
        private org.libpag.PAGDecoder d;

        public synchronized boolean a() {
            return this.d != null;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x000d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public synchronized boolean b() {
            boolean z;
            if (this.a > 0) {
                z = this.b > 0;
            }
            return z;
        }

        public synchronized int c() {
            org.libpag.PAGDecoder pAGDecoder;
            pAGDecoder = this.d;
            return pAGDecoder == null ? 0 : pAGDecoder.numFrames();
        }

        public synchronized void d() {
            org.libpag.PAGDecoder pAGDecoder = this.d;
            if (pAGDecoder != null) {
                pAGDecoder.release();
                this.d = null;
            }
        }

        public synchronized void e() {
            d();
            this.a = 0;
            this.b = 0;
            this.c = 0L;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x000f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public synchronized boolean a(int i) {
            boolean z;
            org.libpag.PAGDecoder pAGDecoder = this.d;
            if (pAGDecoder != null) {
                z = pAGDecoder.checkFrameChanged(i);
            }
            return z;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0011  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public synchronized boolean a(int i, android.hardware.HardwareBuffer hardwareBuffer) {
            boolean z;
            org.libpag.PAGDecoder pAGDecoder = this.d;
            if (pAGDecoder == null || hardwareBuffer == null) {
                z = false;
            } else if (pAGDecoder.readFrame(i, hardwareBuffer)) {
                z = true;
            }
            return z;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0011  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public synchronized boolean a(android.graphics.Bitmap bitmap, int i) {
            boolean z;
            org.libpag.PAGDecoder pAGDecoder = this.d;
            if (pAGDecoder == null || bitmap == null) {
                z = false;
            } else if (pAGDecoder.copyFrameTo(bitmap, i)) {
                z = true;
            }
            return z;
        }

        public synchronized boolean a(org.libpag.PAGComposition pAGComposition, int i, int i2, float f) {
            float f2;
            int iHeight;
            if (pAGComposition == null || i <= 0 || i2 <= 0 || f <= 0.0f) {
                return false;
            }
            try {
                if (pAGComposition.width() >= pAGComposition.height()) {
                    f2 = i * 1.0f;
                    iHeight = pAGComposition.width();
                } else {
                    f2 = i2 * 1.0f;
                    iHeight = pAGComposition.height();
                }
                org.libpag.PAGDecoder pAGDecoderMake = org.libpag.PAGDecoder.Make(pAGComposition, f, f2 / iHeight);
                this.d = pAGDecoderMake;
                this.a = pAGDecoderMake.width();
                this.b = this.d.height();
                this.c = pAGComposition.duration();
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public static double a(int i, int i2) {
        if (i2 <= 1 || i < 0) {
            return 0.0d;
        }
        if (i >= i2 - 1) {
            return 1.0d;
        }
        return ((i * 1.0d) + 0.1d) / i2;
    }

    public static android.graphics.Matrix a(int i, int i2, int i3, int i4, int i5) {
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        if (i != 0 && i2 > 0 && i3 > 0 && i4 > 0 && i5 > 0) {
            float f = i4;
            float f2 = i2;
            float f3 = (f * 1.0f) / f2;
            float f4 = i5;
            float f5 = i3;
            float f6 = (1.0f * f4) / f5;
            if (i == 1) {
                matrix.setScale(f3, f6);
            } else if (i != 3) {
                float fMin = java.lang.Math.min(f3, f6);
                matrix.setScale(fMin, fMin);
                if (f3 < f6) {
                    matrix.postTranslate(0.0f, (f4 - (f5 * fMin)) * 0.5f);
                } else {
                    matrix.postTranslate((f - (f2 * fMin)) * 0.5f, 0.0f);
                }
            } else {
                float fMax = java.lang.Math.max(f3, f6);
                matrix.setScale(fMax, fMax);
                if (f3 > f6) {
                    matrix.postTranslate(0.0f, (f4 - (f5 * fMax)) * 0.5f);
                } else {
                    matrix.postTranslate((f - (f2 * fMax)) * 0.5f, 0.0f);
                }
            }
        }
        return matrix;
    }

    private static double a(double d, double d2) {
        return d - (((int) java.lang.Math.floor(d / d2)) * d2);
    }

    public static int a(double d, int i) {
        if (i <= 1) {
            return 0;
        }
        double dA = a(d, 1.0d);
        if (dA <= 0.0d && d != 0.0d) {
            dA += 1.0d;
        }
        int iFloor = (int) java.lang.Math.floor(dA * i);
        return iFloor == i ? i - 1 : iFloor;
    }
}
