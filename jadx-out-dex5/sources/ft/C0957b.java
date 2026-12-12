package ft;

/* renamed from: ft.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0957b extends com.facebook.react.bridge.JSBundleLoader {

    @D60.l
    public final android.app.Application a;
    public final boolean b;

    @D60.m
    public com.facebook.react.bridge.JSBundleLoaderDelegate c;

    public C0957b(@D60.l android.app.Application application, boolean z) {
        kotlin.jvm.internal.K.p(application, "application");
        this.a = application;
        this.b = z;
    }

    public final void a(boolean z, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "path");
        if (this.b) {
            return;
        }
        if (z) {
            com.facebook.react.bridge.JSBundleLoaderDelegate jSBundleLoaderDelegate = this.c;
            if (jSBundleLoaderDelegate != null) {
                jSBundleLoaderDelegate.loadScriptFromFile(str, str, true);
                return;
            }
            return;
        }
        com.facebook.react.bridge.JSBundleLoaderDelegate jSBundleLoaderDelegate2 = this.c;
        if (jSBundleLoaderDelegate2 != null) {
            android.content.res.AssetManager assets = this.a.getAssets();
            kotlin.jvm.internal.K.o(assets, "getAssets(...)");
            jSBundleLoaderDelegate2.loadScriptFromAssets(assets, "assets://" + str, true);
        }
    }

    @D60.l
    public java.lang.String loadScript(@D60.l com.facebook.react.bridge.JSBundleLoaderDelegate jSBundleLoaderDelegate) {
        kotlin.jvm.internal.K.p(jSBundleLoaderDelegate, "delegate");
        this.c = jSBundleLoaderDelegate;
        if (this.b) {
            android.content.res.AssetManager assets = this.a.getAssets();
            kotlin.jvm.internal.K.o(assets, "getAssets(...)");
            jSBundleLoaderDelegate.loadScriptFromAssets(assets, e60.C0802s.B1, false);
            return e60.C0802s.B1;
        }
        android.content.res.AssetManager assets2 = this.a.getAssets();
        kotlin.jvm.internal.K.o(assets2, "getAssets(...)");
        jSBundleLoaderDelegate.loadScriptFromAssets(assets2, ct.C0677b.h, true);
        return ct.C0677b.h;
    }
}
