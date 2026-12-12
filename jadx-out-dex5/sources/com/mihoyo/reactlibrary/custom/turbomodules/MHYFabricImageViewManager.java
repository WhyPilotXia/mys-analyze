package com.mihoyo.reactlibrary.custom.turbomodules;

@com.facebook.react.module.annotations.ReactModule(name = "MHYFabricImageView")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MHYFabricImageViewManager extends com.facebook.react.uimanager.SimpleViewManager<com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView> implements com.facebook.react.viewmanagers.MHYFabricImageViewManagerInterface<com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView> {

    @D60.l
    public static final com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageViewManager.a Companion = new com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageViewManager.a(null);

    @D60.l
    public static final java.lang.String REACT_CLASS = "MHYFabricImageView";

    @D60.l
    private static final java.lang.String TAG = "MHYFabricImageViewManager-Perf";

    @D60.l
    private final com.facebook.react.uimanager.ViewManagerDelegate<com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView> mDelegate = new com.facebook.react.viewmanagers.MHYFabricImageViewManagerDelegate(this);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public MHYFabricImageViewManager() {
        at.f fVar = at.f.a;
        fVar.a(TAG, "🚀 MHYFabricImageViewManager 初始化 (新架构 - Fabric)");
        fVar.a(TAG, "   组件名称: MHYFabricImageView");
        fVar.a(TAG, "   使用JSI直接通信 ⚡");
    }

    @D60.l
    public com.facebook.react.uimanager.ViewManagerDelegate<com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView> getDelegate() {
        return this.mDelegate;
    }

    @D60.l
    public java.lang.String getName() {
        return "MHYFabricImageView";
    }

    @D60.l
    public com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView createViewInstance(@D60.l com.facebook.react.uimanager.ThemedReactContext themedReactContext) {
        kotlin.jvm.internal.K.p(themedReactContext, "reactContext");
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        at.f fVar = at.f.a;
        fVar.a(TAG, "⑥ createViewInstance开始 (新架构)");
        com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView mHYFabricImageView = new com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView(themedReactContext, null, 0, 6, null);
        fVar.a(TAG, "⑥ createViewInstance完成: " + (android.os.SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms");
        return mHYFabricImageView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDropViewInstance(@D60.l com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView mHYFabricImageView) {
        kotlin.jvm.internal.K.p(mHYFabricImageView, "view");
        at.f.a.a(TAG, "销毁 MHYFabricImageView 实例");
        super/*com.facebook.react.uimanager.BaseViewManager*/.onDropViewInstance(mHYFabricImageView);
    }

    public void setResizeMode(@D60.l com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView mHYFabricImageView, @D60.m java.lang.String str) {
        kotlin.jvm.internal.K.p(mHYFabricImageView, "view");
        at.f.a.a(TAG, "setResizeMode 被调用: " + str);
        mHYFabricImageView.setImageResizeMode(str);
    }

    public void setSource(@D60.l com.mihoyo.reactlibrary.custom.turbomodules.MHYFabricImageView mHYFabricImageView, @D60.m com.facebook.react.bridge.ReadableMap readableMap) {
        kotlin.jvm.internal.K.p(mHYFabricImageView, "view");
        at.f.a.a(TAG, "setSource 被调用: " + readableMap);
        mHYFabricImageView.setImageSource(readableMap);
    }
}
