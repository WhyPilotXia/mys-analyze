package Fs;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e extends androidx.lifecycle.w0 {
    public static final int b = 8;

    @D60.l
    public java.lang.ref.WeakReference<androidx.appcompat.app.AppCompatActivity> a = new java.lang.ref.WeakReference<>(null);

    @D60.m
    public final androidx.appcompat.app.AppCompatActivity f() {
        return this.a.get();
    }

    @D60.m
    public final androidx.appcompat.app.AppCompatActivity g() {
        return this.a.get();
    }

    public final void h(@D60.l androidx.appcompat.app.AppCompatActivity appCompatActivity) {
        kotlin.jvm.internal.K.p(appCompatActivity, "lifecycleOwner");
        this.a = new java.lang.ref.WeakReference<>(appCompatActivity);
    }
}
