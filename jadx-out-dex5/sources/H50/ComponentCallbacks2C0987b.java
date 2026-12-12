package h50;

@Lw.m
/* renamed from: h50.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class ComponentCallbacks2C0987b implements android.content.ComponentCallbacks2 {
    public static h50.ComponentCallbacks2C0987b b;
    public static final /* synthetic */ boolean c = false;
    public final java.lang.String a;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    /* renamed from: h50.b$a */
    public @interface a {
        public static final int S0 = 0;
        public static final int T0 = 1;
        public static final int U0 = 2;
        public static final int V0 = 3;
        public static final int W0 = 4;
        public static final int X0 = 5;
        public static final int Y0 = 6;
        public static final int Z0 = 7;
        public static final int a1 = 8;
        public static final int b1 = 9;
    }

    public ComponentCallbacks2C0987b(java.lang.String processType) {
        this.a = "Android.MemoryPressureNotification." + processType;
    }

    public static void a() {
        c("Browser");
    }

    public static void b() {
        c("ChildService");
    }

    public static void c(java.lang.String processType) {
        org.chromium.base.ThreadUtils.f();
        b = new h50.ComponentCallbacks2C0987b(processType);
        f50.C0869I.f().registerComponentCallbacks(b);
    }

    public final void d(int notification) {
        i50.C1028g.o(this.a, notification, 9);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(android.content.res.Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        d(8);
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int level) {
        if (level == 5) {
            d(7);
            return;
        }
        if (level == 10) {
            d(6);
            return;
        }
        if (level == 15) {
            d(5);
            return;
        }
        if (level == 20) {
            d(4);
            return;
        }
        if (level == 40) {
            d(3);
            return;
        }
        if (level == 60) {
            d(2);
        } else if (level != 80) {
            d(0);
        } else {
            d(1);
        }
    }
}
