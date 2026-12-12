package ys;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d {

    @D60.l
    public static final ys.d a = new ys.d();

    @D60.l
    public static final android.os.HandlerThread b;

    @D60.l
    public static final android.os.Handler c;
    public static final int d;

    static {
        android.os.HandlerThread handlerThread = new android.os.HandlerThread("WebCaptureManager");
        handlerThread.start();
        b = handlerThread;
        c = new android.os.Handler(handlerThread.getLooper());
        d = 8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(kotlin.jvm.functions.Function0 function0, android.webkit.WebView webView, kotlin.jvm.functions.Function2 function2) {
        if (((java.lang.Boolean) function0.invoke()).booleanValue()) {
            return;
        }
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        ys.d dVar = a;
        android.graphics.Bitmap bitmapI = i(dVar, webView, 0, null, 6, null);
        if (bitmapI == null || ((java.lang.Boolean) function0.invoke()).booleanValue()) {
            function2.invoke(java.lang.Boolean.FALSE, 0);
            return;
        }
        android.graphics.Bitmap bitmapE = dVar.e(bitmapI);
        double dF = dVar.f(bitmapE, 10);
        boolean z = dF > 0.95d;
        boolean z2 = z;
        if (dF < 0.95d) {
            z2 = z;
            if (dF > 0.8d) {
                i = ((double) dVar.f(bitmapE, 16)) > 0.95d ? 1 : 0;
                z2 = i;
            }
        }
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("计算是否白屏，费时" + (java.lang.System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        function2.invoke(java.lang.Boolean.valueOf(z2), java.lang.Integer.valueOf(i));
    }

    public static final int g(int i, int i2, int i3, int i4) {
        return (((i / i4) * i4) << 16) | (((i2 / i4) * i4) << 8) | ((i3 / i4) * i4);
    }

    public static /* synthetic */ android.graphics.Bitmap i(ys.d dVar, android.webkit.WebView webView, int i, android.graphics.Bitmap.Config config, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i2 & 4) != 0) {
            config = android.graphics.Bitmap.Config.ARGB_8888;
        }
        return dVar.h(webView, i, config);
    }

    public final void b(@D60.m final android.webkit.WebView webView, @D60.l final kotlin.jvm.functions.Function0<java.lang.Boolean> function0, @D60.l final kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.Integer, Ky.N0> function2) {
        kotlin.jvm.internal.K.p(function0, "isClose");
        kotlin.jvm.internal.K.p(function2, Mt.a.b);
        c.postDelayed(new java.lang.Runnable() { // from class: ys.c
            @Override // java.lang.Runnable
            public final void run() {
                ys.d.c(function0, webView, function2);
            }
        }, 1500L);
    }

    public final boolean d(android.graphics.Bitmap bitmap) {
        int width = bitmap.getWidth() * bitmap.getHeight();
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        int width2 = bitmap.getWidth();
        int i = 0;
        for (int i2 = 0; i2 < width2; i2++) {
            int height = bitmap.getHeight();
            for (int i3 = 0; i3 < height; i3++) {
                int pixel = bitmap.getPixel(i2, i3);
                stringBuffer.append("[" + R10.d.Z(android.graphics.Color.alpha(pixel)) + R10.d.Z(android.graphics.Color.red(pixel)) + R10.d.Z(android.graphics.Color.green(pixel)) + R10.d.Z(android.graphics.Color.blue(pixel)) + "]");
                if (bitmap.getPixel(i2, i3) == -1) {
                    i++;
                }
            }
        }
        double d2 = (i / width) * 100;
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("白色像素点百分比: " + d2);
        return d2 >= 95.0d;
    }

    public final android.graphics.Bitmap e(android.graphics.Bitmap bitmap) {
        android.graphics.Bitmap bitmapCreateScaledBitmap = android.graphics.Bitmap.createScaledBitmap(bitmap, bitmap.getWidth() / 30, bitmap.getHeight() / 30, true);
        kotlin.jvm.internal.K.o(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        return bitmapCreateScaledBitmap;
    }

    public final float f(android.graphics.Bitmap bitmap, int i) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i2 = width * height;
        int[] iArr = new int[i2];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        java.util.HashMap map = new java.util.HashMap();
        for (int i3 = 0; i3 < height; i3++) {
            for (int i4 = 0; i4 < width; i4++) {
                int i5 = iArr[(i3 * width) + i4];
                int iG = g(android.graphics.Color.red(i5), android.graphics.Color.green(i5), android.graphics.Color.blue(i5), i);
                if (map.containsKey(java.lang.Integer.valueOf(iG))) {
                    map.put(java.lang.Integer.valueOf(iG), java.lang.Integer.valueOf(((java.lang.Number) Ny.o0.K(map, java.lang.Integer.valueOf(iG))).intValue() + 1));
                } else {
                    map.put(java.lang.Integer.valueOf(iG), 1);
                }
            }
        }
        java.lang.Integer num = (java.lang.Integer) Ny.S.S3(map.values());
        if (num == null || num.intValue() <= 0) {
            return 0.0f;
        }
        return num.intValue() / i2;
    }

    public final android.graphics.Bitmap h(android.webkit.WebView webView, int i, android.graphics.Bitmap.Config config) {
        if (webView == null || config == null) {
            return null;
        }
        try {
            android.graphics.Bitmap bitmapCreateBitmap = android.graphics.Bitmap.createBitmap(webView.getWidth(), java.lang.Math.min(webView.getHeight(), i), config);
            kotlin.jvm.internal.K.o(bitmapCreateBitmap, "createBitmap(...)");
            android.graphics.Canvas canvas = new android.graphics.Canvas(bitmapCreateBitmap);
            canvas.drawColor(0);
            webView.draw(canvas);
            return bitmapCreateBitmap;
        } catch (java.lang.Exception unused) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("snapshotByWebView SDK_INT >= 21(5.0)");
            return null;
        }
    }
}
