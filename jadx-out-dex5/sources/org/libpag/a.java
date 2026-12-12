package org.libpag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
abstract class a {
    /* JADX WARN: Removed duplicated region for block: B:19:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static android.util.Pair a(int i, int i2, boolean z) {
        android.graphics.Bitmap bitmapWrapHardwareBuffer;
        if (i == 0 || i2 == 0) {
            return android.util.Pair.create(null, null);
        }
        int i3 = android.os.Build.VERSION.SDK_INT;
        if (i3 >= 30 || (!z && i3 >= 29)) {
            android.hardware.HardwareBuffer hardwareBufferA = a(i, i2);
            if (hardwareBufferA != null) {
                try {
                    bitmapWrapHardwareBuffer = android.graphics.Bitmap.wrapHardwareBuffer(hardwareBufferA, android.graphics.ColorSpace.get(android.graphics.ColorSpace.Named.SRGB));
                } catch (java.lang.Exception e) {
                    e.printStackTrace();
                }
                if (bitmapWrapHardwareBuffer != null) {
                    return android.util.Pair.create(bitmapWrapHardwareBuffer, hardwareBufferA);
                }
            } else {
                bitmapWrapHardwareBuffer = null;
                if (bitmapWrapHardwareBuffer != null) {
                }
            }
        }
        return android.util.Pair.create(android.graphics.Bitmap.createBitmap(i, i2, android.graphics.Bitmap.Config.ARGB_8888), null);
    }

    private static android.hardware.HardwareBuffer a(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return null;
        }
        try {
            return android.hardware.HardwareBuffer.create(i, i2, 1, 1, 819L);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
