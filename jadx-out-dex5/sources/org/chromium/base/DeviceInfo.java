package org.chromium.base;

@Lw.m
@Mw.d("base::android::device_info")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class DeviceInfo {
    public static final java.lang.String c = "DeviceInfo";
    public static java.lang.String d = null;
    public static java.lang.Boolean e = null;
    public static boolean f = false;
    public static boolean g = false;
    public static java.lang.Boolean h = null;
    public static final int i = 600;

    @i.B("CREATION_LOCK")
    public static org.chromium.base.DeviceInfo j;
    public static final java.lang.Object k = new java.lang.Object();
    public final org.chromium.base.IDeviceInfo a;
    public java.lang.Boolean b;

    public interface a {
        void a(java.lang.String gmsVersionCode, boolean isTV, boolean isAutomotive, boolean isFoldable, boolean isDesktop, int vulkanDeqpLevel, boolean isXr, boolean wasLaunchedOnLargeDisplay);
    }

    public DeviceInfo() {
        boolean zHasSystemFeature;
        int i2;
        android.content.pm.FeatureInfo[] systemAvailableFeatures;
        org.chromium.base.IDeviceInfo iDeviceInfo = new org.chromium.base.IDeviceInfo();
        this.a = iDeviceInfo;
        f = true;
        android.content.pm.PackageInfo packageInfoF = f50.C0933x0.f("com.google.android.gms", 0);
        iDeviceInfo.a = packageInfoF != null ? java.lang.String.valueOf(t(packageInfoF)) : "gms versionCode not available.";
        java.lang.String str = d;
        if (str != null) {
            iDeviceInfo.a = str;
        }
        android.content.Context contextF = f50.C0869I.f();
        android.content.pm.PackageManager packageManager = contextF.getPackageManager();
        android.app.UiModeManager uiModeManager = (android.app.UiModeManager) contextF.getSystemService("uimode");
        iDeviceInfo.e = uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
        try {
            zHasSystemFeature = packageManager.hasSystemFeature("android.hardware.type.automotive");
        } catch (java.lang.SecurityException e2) {
            f50.C0909l0.o(c, "Unable to query for Automotive system feature", e2);
            zHasSystemFeature = false;
        }
        org.chromium.base.IDeviceInfo iDeviceInfo2 = this.a;
        iDeviceInfo2.b = zHasSystemFeature;
        java.lang.Boolean bool = e;
        if (bool != null) {
            iDeviceInfo2.b = bool.booleanValue();
        }
        this.a.c = (Kw.a.o && packageManager.hasSystemFeature("android.hardware.type.pc")) || f50.C0864D.f().k(f50.C0914o.F);
        org.chromium.base.IDeviceInfo iDeviceInfo3 = this.a;
        iDeviceInfo3.d = !iDeviceInfo3.c && android.os.Build.VERSION.SDK_INT >= 30 && packageManager.hasSystemFeature("android.hardware.sensor.hinge_angle");
        if (android.os.Build.VERSION.SDK_INT < 33 || (systemAvailableFeatures = packageManager.getSystemAvailableFeatures()) == null) {
            i2 = 0;
        } else {
            for (android.content.pm.FeatureInfo featureInfo : systemAvailableFeatures) {
                if ("android.software.vulkan.deqp.level".equals(featureInfo.name)) {
                    i2 = featureInfo.version;
                    break;
                }
            }
            i2 = 0;
        }
        org.chromium.base.IDeviceInfo iDeviceInfo4 = this.a;
        iDeviceInfo4.f = i2;
        iDeviceInfo4.h = f() >= 600;
        this.a.g = packageManager.hasSystemFeature(f50.C0929v0.a);
    }

    public static org.chromium.base.IDeviceInfo d() {
        return h().a;
    }

    public static java.lang.String e() {
        boolean zIs64Bit = android.os.Process.is64Bit();
        return internal.org.chromium.build.NativeLibraries.sCpuFamily == 1 ? zIs64Bit ? "arm64" : "arm" : internal.org.chromium.build.NativeLibraries.sCpuFamily == 3 ? zIs64Bit ? "x86_64" : "x86" : "";
    }

    public static int f() {
        return (int) (r0.widthPixels / f50.C0869I.f().getResources().getDisplayMetrics().density);
    }

    public static java.lang.String g() {
        return h().a.a;
    }

    public static org.chromium.base.DeviceInfo h() {
        org.chromium.base.DeviceInfo deviceInfo;
        if (Kw.a.h) {
            return new org.chromium.base.DeviceInfo();
        }
        synchronized (k) {
            try {
                if (j == null) {
                    j = new org.chromium.base.DeviceInfo();
                }
                deviceInfo = j;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return deviceInfo;
    }

    public static int i() {
        return h().a.f;
    }

    public static boolean j() {
        return h().a.b;
    }

    public static boolean k() {
        return h().a.c;
    }

    public static boolean l() {
        return h().a.d;
    }

    public static boolean m() {
        return f;
    }

    public static boolean n() {
        java.lang.Boolean bool = h;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (Kw.a.h) {
            return false;
        }
        org.chromium.base.DeviceInfo deviceInfoH = h();
        java.lang.Boolean bool2 = deviceInfoH.b;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        boolean z = android.provider.Settings.Global.getInt(f50.C0869I.f().getContentResolver(), "device_demo_mode", 0) != 0;
        deviceInfoH.b = java.lang.Boolean.valueOf(z);
        return z;
    }

    @internal.org.jni_zero.CalledByNative
    public static void nativeReadyForFields() {
        v(h().a);
    }

    public static boolean o() {
        return h().a.e;
    }

    public static boolean p() {
        return h().a.g;
    }

    public static long t(android.content.pm.PackageInfo pi) {
        return pi.getLongVersionCode();
    }

    @Mw.a
    public static void u() {
        g = false;
    }

    public static void v(org.chromium.base.IDeviceInfo info) {
        org.chromium.base.d.b().a(info.a, info.e, info.b, info.d, info.c, info.f, g ? true : info.g, info.h);
    }

    @Mw.a
    public static void w(java.lang.String gmsVersionCode) {
        d = gmsVersionCode;
        f50.N0.h(new java.lang.Runnable() { // from class: f50.N
            @Override // java.lang.Runnable
            public final void run() {
                org.chromium.base.DeviceInfo.d = null;
            }
        });
    }

    public static void x(boolean isAutomotive) {
        e = java.lang.Boolean.valueOf(isAutomotive);
        f50.N0.h(new java.lang.Runnable() { // from class: f50.L
            @Override // java.lang.Runnable
            public final void run() {
                org.chromium.base.DeviceInfo.e = null;
            }
        });
    }

    public static void y(boolean value) {
        h = java.lang.Boolean.valueOf(value);
        f50.N0.h(new java.lang.Runnable() { // from class: f50.M
            @Override // java.lang.Runnable
            public final void run() {
                org.chromium.base.DeviceInfo.h = null;
            }
        });
    }

    @Mw.a
    public static void z() {
        g = true;
    }
}
