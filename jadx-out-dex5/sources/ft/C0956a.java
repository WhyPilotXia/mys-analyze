package ft;

/* renamed from: ft.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0956a extends ft.j {

    @D60.m
    public com.facebook.react.runtime.ReactSurfaceImpl m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0956a(@D60.l android.app.Application application, boolean z, @D60.l et.h.a aVar) {
        super(application, z, aVar);
        kotlin.jvm.internal.K.p(application, "application");
        kotlin.jvm.internal.K.p(aVar, "baseConfig");
    }

    @D60.m
    public final com.facebook.react.interfaces.fabric.ReactSurface C(@D60.l android.app.Activity activity, @D60.m android.os.Bundle bundle) {
        kotlin.jvm.internal.K.p(activity, "activity");
        com.facebook.react.runtime.ReactSurfaceImpl reactSurfaceImpl = this.m;
        if (reactSurfaceImpl != null) {
            long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
            com.facebook.react.runtime.ReactSurfaceView reactSurfaceView = new com.facebook.react.runtime.ReactSurfaceView(activity, reactSurfaceImpl);
            reactSurfaceView.setShouldLogContentAppeared(true);
            reactSurfaceImpl.attachView(reactSurfaceView);
            reactSurfaceImpl.attach(s());
            if (bundle != null) {
                reactSurfaceImpl.updateInitProps(bundle);
            }
            reactSurfaceImpl.start();
            Vs.b.a.a("MHYReactHostWrapper", "doRenderSurface: use preRenderSurface: " + (java.lang.System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        }
        return this.m;
    }

    @D60.m
    public final com.facebook.react.runtime.ReactSurfaceImpl D() {
        return this.m;
    }

    public final void E() {
        java.lang.String strM = m();
        if (strM == null) {
            strM = "";
        }
        l().a(t(), strM);
        F();
    }

    public final void F() {
        if (this.m == null) {
            Vs.b.a.a("MHYBizReactHostWrapper", "preRenderSurfaceIfNeeded");
            com.facebook.react.runtime.ReactSurfaceImpl reactSurfaceImpl = new com.facebook.react.runtime.ReactSurfaceImpl(j(), o().h(), (android.os.Bundle) null);
            this.m = reactSurfaceImpl;
            reactSurfaceImpl.prerender();
        }
    }

    public final void G(@D60.m com.facebook.react.runtime.ReactSurfaceImpl reactSurfaceImpl) {
        this.m = reactSurfaceImpl;
    }

    @Override // ft.j
    public void w() {
        super.w();
        this.m = null;
    }
}
