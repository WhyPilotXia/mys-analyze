package com.mihoyo.hyperion.video;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MihoyoHeadSetReceiver extends android.content.BroadcastReceiver {

    @D60.l
    public static final com.mihoyo.hyperion.video.MihoyoHeadSetReceiver.a d = new com.mihoyo.hyperion.video.MihoyoHeadSetReceiver.a(null);
    public static final int e = 8;
    public static boolean f;
    public boolean a;

    @D60.m
    public android.media.AudioManager b;

    @D60.l
    public Jr.f c = new Jr.f();

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a() {
            return com.mihoyo.hyperion.video.MihoyoHeadSetReceiver.f;
        }

        public final void b(boolean z) {
            com.mihoyo.hyperion.video.MihoyoHeadSetReceiver.f = z;
        }

        public a() {
        }
    }

    public final boolean c() {
        try {
            android.media.AudioManager audioManager = this.b;
            if (audioManager == null) {
                return false;
            }
            if (audioManager.isWiredHeadsetOn()) {
                return true;
            }
            android.bluetooth.BluetoothAdapter defaultAdapter = android.bluetooth.BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter == null) {
                return false;
            }
            if (defaultAdapter.getProfileConnectionState(2) != 2 && defaultAdapter.getProfileConnectionState(1) != 2) {
                if (defaultAdapter.getProfileConnectionState(3) != 2) {
                    return false;
                }
            }
            return true;
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public final void d(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        context.unregisterReceiver(this);
    }

    public final void e(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.content.IntentFilter intentFilter = new android.content.IntentFilter();
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        context.registerReceiver(this, intentFilter);
        java.lang.Object systemService = context.getSystemService("audio");
        kotlin.jvm.internal.K.n(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        android.media.AudioManager audioManager = (android.media.AudioManager) systemService;
        this.b = audioManager;
        if (audioManager != null) {
            audioManager.registerMediaButtonEventReceiver(new android.content.ComponentName(context, (java.lang.Class<?>) com.mihoyo.hyperion.video.MihoyoHeadSetReceiver.class));
        }
        this.a = c();
        java.lang.Object systemService2 = context.getSystemService("phone");
        android.telephony.TelephonyManager telephonyManager = systemService2 instanceof android.telephony.TelephonyManager ? (android.telephony.TelephonyManager) systemService2 : null;
        if (telephonyManager != null) {
            telephonyManager.listen(this.c, 32);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@D60.m android.content.Context context, @D60.m android.content.Intent intent) {
        android.view.KeyEvent keyEvent;
        com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
        logUtils.d("MihoyoHeadSetReceiver onReceiver " + (intent != null ? intent.getAction() : null));
        java.lang.String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -1676458352) {
                if (iHashCode != 545516589) {
                    if (iHashCode == 1997055314 && action.equals("android.intent.action.MEDIA_BUTTON") && (keyEvent = (android.view.KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null && keyEvent.getAction() != 1) {
                        int keyCode = keyEvent.getKeyCode();
                        if (keyCode == 85) {
                            logUtils.d("MihoyoHeadSetReceiver KEYCODE_MEDIA_PLAY_PAUSE");
                            if (f) {
                                com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.post(new Nr.a(Nr.a.g));
                            }
                        } else if (keyCode != 126) {
                            if (keyCode == 127 && f) {
                                com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.post(new Nr.a(Nr.a.f));
                            }
                        } else if (f) {
                            com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.post(new Nr.a(2000));
                        }
                    }
                } else if (action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED") && intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1) == 0) {
                    logUtils.d("MihoyoHeadSetReceiver BluetoothHeadset out " + this.a);
                    if (this.a) {
                        com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.post(new Nr.a(1000));
                    }
                }
            } else if (action.equals("android.intent.action.HEADSET_PLUG")) {
                if (!intent.hasExtra("state")) {
                    return;
                }
                int intExtra = intent.getIntExtra("state", 0);
                if (this.a && intExtra == 0) {
                    logUtils.d("MihoyoHeadSetReceiver HeadSet out");
                    com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.post(new Nr.a(5000));
                }
            }
        }
        this.a = c();
    }
}
