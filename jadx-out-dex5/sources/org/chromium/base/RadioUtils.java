package org.chromium.base;

@Lw.m
@Mw.d("base::android")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class RadioUtils {
    public static java.lang.Boolean a;
    public static java.lang.Boolean b;
    public static final /* synthetic */ boolean c = false;

    public static boolean a() {
        if (a == null) {
            a = java.lang.Boolean.valueOf(f50.C0900h.a(f50.C0869I.f(), "android.permission.ACCESS_NETWORK_STATE", android.os.Process.myPid(), android.os.Process.myUid()) == 0);
        }
        return a.booleanValue();
    }

    public static boolean b() {
        if (b == null) {
            b = java.lang.Boolean.valueOf(f50.C0900h.a(f50.C0869I.f(), "android.permission.ACCESS_WIFI_STATE", android.os.Process.myPid(), android.os.Process.myUid()) == 0);
        }
        return b.booleanValue();
    }

    @internal.org.jni_zero.CalledByNative
    public static int getCellDataActivity() {
        org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0("RadioUtils::getCellDataActivity");
        try {
            try {
                int dataActivity = ((android.telephony.TelephonyManager) f50.C0869I.f().getSystemService("phone")).getDataActivity();
                if (traceEventA0 != null) {
                    traceEventA0.close();
                }
                return dataActivity;
            } catch (java.lang.SecurityException unused) {
                if (traceEventA0 == null) {
                    return -1;
                }
                traceEventA0.close();
                return -1;
            }
        } catch (java.lang.Throwable th) {
            if (traceEventA0 != null) {
                try {
                    traceEventA0.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @internal.org.jni_zero.CalledByNative
    public static int getCellSignalLevel() {
        org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0("RadioUtils::getCellSignalLevel");
        try {
            int level = -1;
            try {
                android.telephony.SignalStrength signalStrength = ((android.telephony.TelephonyManager) f50.C0869I.f().getSystemService("phone")).getSignalStrength();
                if (signalStrength != null) {
                    level = signalStrength.getLevel();
                }
            } catch (java.lang.SecurityException unused) {
            }
            if (traceEventA0 != null) {
                traceEventA0.close();
            }
            return level;
        } catch (java.lang.Throwable th) {
            if (traceEventA0 != null) {
                try {
                    traceEventA0.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @internal.org.jni_zero.CalledByNative
    public static boolean isSupported() {
        return a() && b();
    }

    @internal.org.jni_zero.CalledByNative
    public static boolean isWifiConnected() {
        org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0("RadioUtils::isWifiConnected");
        try {
            android.net.ConnectivityManager connectivityManager = (android.net.ConnectivityManager) f50.C0869I.f().getSystemService("connectivity");
            android.net.Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                if (traceEventA0 != null) {
                    traceEventA0.close();
                }
                return false;
            }
            android.net.NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities == null) {
                if (traceEventA0 != null) {
                    traceEventA0.close();
                }
                return false;
            }
            boolean zHasTransport = networkCapabilities.hasTransport(1);
            if (traceEventA0 != null) {
                traceEventA0.close();
            }
            return zHasTransport;
        } catch (java.lang.Throwable th) {
            if (traceEventA0 != null) {
                try {
                    traceEventA0.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
