package org.chromium.net;

@Lw.m
@Mw.d("net")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class NetworkActiveNotifier implements android.net.ConnectivityManager.OnNetworkActiveListener {
    public final android.net.ConnectivityManager a = (android.net.ConnectivityManager) f50.C0869I.f().getSystemService("connectivity");
    public final long b;
    public boolean c;

    public interface a {
        @Mw.i("NetworkChangeNotifierDelegateAndroid")
        void a(long nativePtr);
    }

    public NetworkActiveNotifier(long nativeNetworkActiveNotifier) {
        this.b = nativeNetworkActiveNotifier;
    }

    @internal.org.jni_zero.CalledByNative
    public static org.chromium.net.NetworkActiveNotifier build(long nativeNetworkActiveNotifier) {
        return new org.chromium.net.NetworkActiveNotifier(nativeNetworkActiveNotifier);
    }

    @internal.org.jni_zero.CalledByNative
    public void disableNotifications() {
        this.c = false;
        this.a.removeDefaultNetworkActiveListener(this);
    }

    @internal.org.jni_zero.CalledByNative
    public void enableNotifications() {
        this.c = true;
        this.a.addDefaultNetworkActiveListener(this);
    }

    @internal.org.jni_zero.CalledByNative
    public void fakeDefaultNetworkActive() {
        if (this.c) {
            onNetworkActive();
        }
    }

    @internal.org.jni_zero.CalledByNative
    public boolean isDefaultNetworkActive() {
        return this.a.isDefaultNetworkActive();
    }

    @Override // android.net.ConnectivityManager.OnNetworkActiveListener
    public void onNetworkActive() {
        org.chromium.net.P.b().a(this.b);
    }
}
