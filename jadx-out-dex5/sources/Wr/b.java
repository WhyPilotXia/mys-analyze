package Wr;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b extends android.content.BroadcastReceiver {

    @D60.l
    public static final Wr.b.a a = new Wr.b.a(null);
    public static final int b = 0;

    @D60.l
    public static final java.lang.String c = "android.media.VOLUME_CHANGED_ACTION";

    @D60.l
    public static final java.lang.String d = "android.media.EXTRA_VOLUME_STREAM_TYPE";

    @D60.l
    public static final android.media.AudioManager e;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return Wr.b.e.getStreamVolume(3);
        }

        @D60.l
        public final Wr.b b() {
            android.content.IntentFilter intentFilter = new android.content.IntentFilter();
            intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
            Wr.b bVar = new Wr.b(null);
            Re.p.b().registerReceiver(bVar, intentFilter);
            return bVar;
        }

        public a() {
        }
    }

    static {
        java.lang.Object systemService = Re.p.b().getSystemService("audio");
        kotlin.jvm.internal.K.n(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        e = (android.media.AudioManager) systemService;
    }

    public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final boolean b(android.content.Intent intent) {
        return (intent != null ? intent.getAction() : null) != null && JA.K.d2(intent.getAction(), "android.media.VOLUME_CHANGED_ACTION", false, 2, (java.lang.Object) null) && intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@D60.m android.content.Context context, @D60.m android.content.Intent intent) {
        if (b(intent)) {
            com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.post(new Wr.a(e.getStreamVolume(3)));
        }
    }

    public b() {
    }
}
