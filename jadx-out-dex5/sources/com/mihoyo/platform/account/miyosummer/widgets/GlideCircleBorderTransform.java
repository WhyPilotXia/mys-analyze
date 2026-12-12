package com.mihoyo.platform.account.miyosummer.widgets;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class GlideCircleBorderTransform extends Dc.h {
    private final java.lang.String ID = com.mihoyo.platform.account.miyosummer.widgets.GlideCircleBorderTransform.class.getName();
    private int borderColor;
    private float borderWidth;

    @D60.l
    private android.graphics.Paint mBorderPaint;

    public GlideCircleBorderTransform(float f, int i) {
        this.borderWidth = f;
        this.borderColor = i;
        android.graphics.Paint paint = new android.graphics.Paint();
        this.mBorderPaint = paint;
        paint.setColor(i);
        this.mBorderPaint.setStyle(android.graphics.Paint.Style.STROKE);
        this.mBorderPaint.setAntiAlias(true);
        this.mBorderPaint.setStrokeWidth(f);
        this.mBorderPaint.setDither(true);
    }

    private final android.graphics.Bitmap circleCrop(wc.e eVar, android.graphics.Bitmap bitmap) {
        int iMin = java.lang.Math.min(bitmap.getWidth(), bitmap.getHeight());
        android.graphics.Bitmap bitmapCreateBitmap = android.graphics.Bitmap.createBitmap(bitmap, (bitmap.getWidth() - iMin) / 2, (bitmap.getHeight() - iMin) / 2, iMin, iMin);
        kotlin.jvm.internal.K.o(bitmapCreateBitmap, "createBitmap(source, x, y, size, size)");
        android.graphics.Bitmap bitmapG = eVar.g(iMin, iMin, android.graphics.Bitmap.Config.ARGB_8888);
        kotlin.jvm.internal.K.o(bitmapG, "bitmapPool[size, size, Bitmap.Config.ARGB_8888]");
        android.graphics.Canvas canvas = new android.graphics.Canvas(bitmapG);
        android.graphics.Paint paint = new android.graphics.Paint();
        android.graphics.Shader.TileMode tileMode = android.graphics.Shader.TileMode.CLAMP;
        paint.setShader(new android.graphics.BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
        paint.setAntiAlias(true);
        float f = iMin / 2.0f;
        canvas.drawCircle(f, f, f, paint);
        canvas.drawCircle(f, f, f - (this.borderWidth / 2), this.mBorderPaint);
        return bitmapG;
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        return obj instanceof com.mihoyo.platform.account.miyosummer.widgets.GlideCircleBorderTransform;
    }

    public int hashCode() {
        return this.ID.hashCode();
    }

    @D60.l
    public android.graphics.Bitmap transform(@D60.l wc.e eVar, @D60.l android.graphics.Bitmap bitmap, int i, int i2) {
        kotlin.jvm.internal.K.p(eVar, "pool");
        kotlin.jvm.internal.K.p(bitmap, "toTransform");
        return circleCrop(eVar, bitmap);
    }

    public void updateDiskCacheKey(@D60.l java.security.MessageDigest messageDigest) {
        kotlin.jvm.internal.K.p(messageDigest, "messageDigest");
        java.lang.String str = this.ID;
        kotlin.jvm.internal.K.o(str, "ID");
        java.nio.charset.Charset charset = tc.f.b;
        kotlin.jvm.internal.K.o(charset, "CHARSET");
        byte[] bytes = str.getBytes(charset);
        kotlin.jvm.internal.K.o(bytes, "this as java.lang.String).getBytes(charset)");
        messageDigest.update(bytes);
    }
}
