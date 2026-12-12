package f50;

@Lw.m
/* renamed from: f50.q, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0918q {
    public static final java.lang.String d = "BinderCallsListener";
    public static final java.lang.String e = "android.os.Binder$ProxyTransactListener";
    public static final java.lang.String f = "NON_ANDROID_INTERFACE";
    public static final java.lang.String g = "EMPTY_INTERFACE";
    public static final java.lang.String h = "NULL_INTERFACE";
    public static final java.lang.String i = "UNKNOWN_INTERFACE";
    public static f50.C0918q j = null;
    public static final long k = 2;
    public static final java.util.HashSet<java.lang.String> l;
    public static final /* synthetic */ boolean m = false;
    public java.lang.Object a;
    public f50.C0918q.a b;
    public boolean c;

    /* renamed from: f50.q$a */
    public static class a implements java.lang.reflect.InvocationHandler {
        public static final /* synthetic */ boolean f = false;
        public java.lang.String a;
        public java.util.function.BiConsumer<java.lang.String, java.lang.String> b;
        public int c;
        public long d;
        public long e;

        public static boolean d(java.lang.String interfaceDescriptor) {
            return (interfaceDescriptor.startsWith("com.android.") && !interfaceDescriptor.startsWith("com.android.vending")) || interfaceDescriptor.startsWith("android.");
        }

        public final java.lang.String b(android.os.IBinder binder) throws android.os.RemoteException {
            try {
                java.lang.String interfaceDescriptor = binder.getInterfaceDescriptor();
                return interfaceDescriptor == null ? f50.C0918q.h : interfaceDescriptor.isEmpty() ? f50.C0918q.g : interfaceDescriptor;
            } catch (android.os.RemoteException unused) {
                f50.C0909l0.L(f50.C0918q.d, "Unable to read interface descriptor.");
                return f50.C0918q.i;
            }
        }

        public long c() {
            return this.d;
        }

        @Override // java.lang.reflect.InvocationHandler
        public java.lang.Object invoke(java.lang.Object proxy, java.lang.reflect.Method method, java.lang.Object[] args) throws android.os.RemoteException {
            if (!org.chromium.base.ThreadUtils.u()) {
                return null;
            }
            java.lang.String name = method.getName();
            name.hashCode();
            boolean z = false;
            if (!name.equals("onTransactEnded")) {
                if (!name.equals("onTransactStarted")) {
                    return null;
                }
                android.os.IBinder iBinder = (android.os.IBinder) args[0];
                this.c++;
                this.e = android.os.SystemClock.uptimeMillis();
                java.lang.String strB = b(iBinder);
                this.a = strB;
                if (strB.equals(f50.C0918q.i)) {
                    return null;
                }
                boolean z2 = !f50.C0918q.l.contains(this.a);
                if (d(this.a)) {
                    z = z2;
                } else {
                    this.a = f50.C0918q.f;
                }
                java.util.function.BiConsumer<java.lang.String, java.lang.String> biConsumer = this.b;
                if (biConsumer != null) {
                    biConsumer.accept("onTransactStarted", this.a);
                }
                if (z) {
                    return java.lang.Integer.valueOf(this.c);
                }
                return null;
            }
            long jUptimeMillis = android.os.SystemClock.uptimeMillis() - this.e;
            org.chromium.base.TraceEvent.B("BinderCallsListener#" + this.a, jUptimeMillis);
            this.d = this.d + jUptimeMillis;
            java.util.function.BiConsumer<java.lang.String, java.lang.String> biConsumer2 = this.b;
            if (biConsumer2 != null) {
                biConsumer2.accept("onTransactEnded", this.a);
            }
            java.lang.Integer num = (java.lang.Integer) args[0];
            if (num != null && num.intValue() == this.c && jUptimeMillis >= 2) {
                f50.C0909l0.L(f50.C0918q.d, "This is not a crash. BinderCallsListener detected a slow call on the UI thread by: " + this.a + " with duration=" + jUptimeMillis + "ms (max allowed: 2ms)");
            }
            return null;
        }

        public a() {
            this.a = f50.C0918q.g;
        }
    }

    static {
        java.util.HashSet<java.lang.String> hashSet = new java.util.HashSet<>();
        l = hashSet;
        java.util.Collections.addAll(hashSet, "android.app.IActivityTaskManager", "android.content.pm.IPackageManager", "android.view.IWindowSession", "android.app.IUiModeManager", "android.content.pm.IShortcutService", "android.app.IActivityManager", "android.os.IServiceManager", "android.os.IPowerManager", "android.content.IContentProvider", "android.view.accessibility.IAccessibilityInteractionConnectionCallback", "android.view.accessibility.IAccessibilityManager", "android.view.contentcapture.IContentCaptureManager", "android.os.IUserManager", "android.hardware.devicestate.IDeviceStateManager", "com.android.internal.telephony.ISub", "com.android.internal.app.IAppOpsService", "com.android.internal.app.IBatteryStats", "android.view.IGraphicsStats", "android.app.job.IJobCallback", "android.app.trust.ITrustManager", "android.media.IAudioService", "com.android.internal.inputmethod.IImeTracker", "com.android.internal.inputmethod.IInputMethodSession", "com.android.internal.app.IVoiceInteractionManagerService", "com.android.internal.textservice.ITextServicesManager", "com.android.internal.telephony.ITelephony", "com.android.internal.infra.IAndroidFuture", "com.android.internal.textservice.ISpellCheckerSession", "com.android.internal.telecom.ITelecomService", "android.app.IActivityClientController", "com.android.internal.view.IInputMethodManager", "com.android.internal.view.IInputMethodSession", "android.content.IContentService", "android.app.job.IJobScheduler", "android.net.IConnectivityManager", "android.net.ITetheringConnector", "android.view.IWindowManager", "android.permission.IPermissionManager", "android.app.ILocaleManager", "com.android.internal.appwidget.IAppWidgetService", "android.hardware.display.IDisplayManager", "android.content.IClipboard", "android.hardware.input.IInputManager", "android.app.INotificationManager", "android.app.IAppTask", "android.hardware.biometrics.IAuthService", "android.os.storage.IStorageManager", "android.app.backup.IBackupManager", "android.app.IUiAutomationConnection", "android.os.IThermalService", "android.os.INetworkManagementService", "android.app.usage.IUsageStatsManager", "android.view.autofill.IAutoFillManager", "android.media.session.ISession", "android.location.ILocationManager", "android.companion.virtual.IVirtualDeviceManager", "android.speech.tts.ITextToSpeechService", "android.speech.tts.ITextToSpeechManager", "android.support.customtabs.ICustomTabsCallback", "android.support.customtabs.IEngagementSignalsCallback", "android.app.unipnp.IUnionManager", "android.app.role.IRoleManager", "android.os.IVibratorService", "android.service.textclassifier.ITextClassifierService", "android.security.advancedprotection.IAdvancedProtectionService", "org.chromium.webapk.lib.runtime_library.IWebApkApi", "android.media.session.ISessionManager", "android.media.IMediaRouterService");
    }

    public C0918q() throws java.lang.ClassNotFoundException {
        try {
            java.lang.Class<?> cls = java.lang.Class.forName(e);
            this.b = new f50.C0918q.a();
            this.a = java.lang.reflect.Proxy.newProxyInstance(cls.getClassLoader(), new java.lang.Class[]{cls}, this.b);
        } catch (java.lang.Exception unused) {
            f50.C0909l0.L(d, "Failed to create the listener proxy. Has the framework changed?");
        }
    }

    @i.m0
    public static f50.C0918q b() {
        org.chromium.base.ThreadUtils.f();
        if (j == null) {
            j = new f50.C0918q();
        }
        return j;
    }

    public static void g(f50.C0918q testInstance) {
        if (j != null && testInstance != null) {
            throw new java.lang.IllegalStateException("A real instance already exists.");
        }
        j = testInstance;
    }

    public java.lang.Long c() {
        f50.C0918q.a aVar;
        if (!this.c || (aVar = this.b) == null) {
            return null;
        }
        return java.lang.Long.valueOf(aVar.c());
    }

    @i.m0
    public boolean d() {
        return e(this.a);
    }

    public final boolean e(java.lang.Object listener) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        if (this.c) {
            return false;
        }
        try {
            ((java.lang.reflect.Method) java.lang.Class.class.getDeclaredMethod("getMethod", java.lang.String.class, java.lang.Class[].class).invoke(android.os.Binder.class, "setProxyTransactListener", new java.lang.Class[]{java.lang.Class.forName(e)})).invoke(null, listener);
            f50.C0909l0.a(d, "Successfully installed the Binder listener", new java.lang.Object[0]);
            this.c = true;
            return true;
        } catch (java.lang.ClassNotFoundException | java.lang.IllegalAccessException | java.lang.NoSuchMethodException | java.lang.reflect.InvocationTargetException unused) {
            f50.C0909l0.L(d, "Failed to install the Binder listener");
            return false;
        }
    }

    @i.n0
    public void f(java.util.function.BiConsumer<java.lang.String, java.lang.String> observer) {
        f50.C0918q.a aVar = this.b;
        if (aVar != null) {
            aVar.b = observer;
        }
    }
}
