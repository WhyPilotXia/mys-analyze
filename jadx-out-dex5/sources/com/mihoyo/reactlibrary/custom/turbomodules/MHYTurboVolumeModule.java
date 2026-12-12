package com.mihoyo.reactlibrary.custom.turbomodules;

@com.facebook.react.module.annotations.ReactModule(name = "MHYTurboVolumeManager")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MHYTurboVolumeModule extends com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboVolumeManagerSpec {

    @D60.l
    public static final com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboVolumeModule.a Companion = new com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboVolumeModule.a(null);

    @D60.l
    public static final java.lang.String NAME = "MHYTurboVolumeManager";

    @D60.l
    private static final java.lang.String TAG = "MHYVolumeManagerModule";

    @D60.m
    private final android.media.AudioManager audioManager;
    private boolean isReceiverRegistered;

    @D60.l
    private final com.facebook.react.bridge.ReactApplicationContext reactContext;

    @D60.l
    private final com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboVolumeModule.b volumeChangeReceiver;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public static final class b extends android.content.BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(android.content.Context context, android.content.Intent intent) {
            if (kotlin.jvm.internal.K.g(intent != null ? intent.getAction() : null, "android.media.VOLUME_CHANGED_ACTION")) {
                com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboVolumeModule.this.handleVolumeChange();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MHYTurboVolumeModule(@D60.l com.facebook.react.bridge.ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        kotlin.jvm.internal.K.p(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
        java.lang.Object systemService = reactApplicationContext.getSystemService("audio");
        this.audioManager = systemService instanceof android.media.AudioManager ? (android.media.AudioManager) systemService : null;
        at.f.a.a(TAG, "=== MHYVolumeManagerModule 初始化 ===");
        this.volumeChangeReceiver = new com.mihoyo.reactlibrary.custom.turbomodules.MHYTurboVolumeModule.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleVolumeChange() {
        try {
            android.media.AudioManager audioManager = this.audioManager;
            int streamVolume = audioManager != null ? audioManager.getStreamVolume(3) : 0;
            android.media.AudioManager audioManager2 = this.audioManager;
            int streamMaxVolume = audioManager2 != null ? audioManager2.getStreamMaxVolume(3) : 1;
            double d = streamMaxVolume > 0 ? streamVolume / streamMaxVolume : 0.0d;
            at.f fVar = at.f.a;
            java.lang.String str = java.lang.String.format("%.2f", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Double.valueOf(100 * d)}, 1));
            kotlin.jvm.internal.K.o(str, "format(...)");
            fVar.a(TAG, "🔊 音量变化: " + streamVolume + K50.c.r + streamMaxVolume + " (" + str + "%）");
            com.facebook.react.bridge.WritableMap writableMapCreateMap = com.facebook.react.bridge.Arguments.createMap();
            writableMapCreateMap.putDouble("volume", d);
            writableMapCreateMap.putInt("currentVolume", streamVolume);
            writableMapCreateMap.putInt("maxVolume", streamMaxVolume);
            kotlin.jvm.internal.K.o(writableMapCreateMap, "apply(...)");
            emitOnVolumeChanged(writableMapCreateMap);
            fVar.a(TAG, "音量变化事件已发送到 JS");
        } catch (java.lang.Exception e) {
            at.f.a.b(TAG, "处理音量变化失败: " + e.getMessage());
        }
    }

    private final void registerVolumeChangeListener() {
        try {
            if (this.isReceiverRegistered) {
                return;
            }
            getReactApplicationContext().registerReceiver(this.volumeChangeReceiver, new android.content.IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.isReceiverRegistered = true;
            at.f.a.a(TAG, "音量监听器注册成功");
            handleVolumeChange();
        } catch (java.lang.Exception e) {
            at.f.a.b(TAG, "注册音量监听器失败: " + e.getMessage());
        }
    }

    private final void unregisterVolumeChangeListener() {
        try {
            if (this.isReceiverRegistered) {
                getReactApplicationContext().unregisterReceiver(this.volumeChangeReceiver);
                this.isReceiverRegistered = false;
                at.f.a.a(TAG, "音量监听器已取消注册");
            }
        } catch (java.lang.Exception e) {
            at.f.a.b(TAG, " 取消注册音量监听器失败: " + e.getMessage());
        }
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboVolumeManagerSpec
    public boolean addVolumeChangeListener(@D60.l com.facebook.react.bridge.ReadableMap readableMap) {
        kotlin.jvm.internal.K.p(readableMap, ht.c.e);
        try {
            registerVolumeChangeListener();
            return true;
        } catch (java.lang.Exception e) {
            at.f.a.b(TAG, "addVolumeChangeListener 注册失败: " + e.getMessage());
            return false;
        }
    }

    public void invalidate() {
        super/*com.facebook.react.bridge.BaseJavaModule*/.invalidate();
        at.f.a.a(TAG, "模块正在销毁，清理资源...");
        unregisterVolumeChangeListener();
    }

    @Override // com.mihoyo.reactlibrary.custom.turbomodules.NativeMHYTurboVolumeManagerSpec
    public boolean removeVolumeChangeListener(@D60.l com.facebook.react.bridge.ReadableMap readableMap) {
        kotlin.jvm.internal.K.p(readableMap, ht.c.e);
        unregisterVolumeChangeListener();
        return true;
    }
}
