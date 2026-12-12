package org.chromium.net;

@Lw.m
@Mw.d("net")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class NetworkChangeNotifier {

    @android.annotation.SuppressLint({"StaticFieldLeak"})
    public static org.chromium.net.NetworkChangeNotifier f;
    public static final /* synthetic */ boolean g = false;
    public org.chromium.net.NetworkChangeNotifierAutoDetect c;
    public int d = 0;
    public int e = 0;
    public final java.util.ArrayList<java.lang.Long> a = new java.util.ArrayList<>();
    public final org.chromium.base.j<org.chromium.net.NetworkChangeNotifier.b> b = new org.chromium.base.j<>();

    public class a implements org.chromium.net.NetworkChangeNotifierAutoDetect.g {
        public a() {
        }

        @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.g
        public void a(int newConnectionType) {
            org.chromium.net.NetworkChangeNotifier.this.A(newConnectionType);
        }

        @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.g
        public void b(long netId) {
            org.chromium.net.NetworkChangeNotifier.this.p(netId);
        }

        @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.g
        public void c(long netId) {
            org.chromium.net.NetworkChangeNotifier.this.o(netId);
        }

        @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.g
        public void d(long netId, int connectionType) {
            org.chromium.net.NetworkChangeNotifier.this.n(netId, connectionType);
        }

        @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.g
        public void e(int newConnectionSubtype) {
            org.chromium.net.NetworkChangeNotifier.this.k(newConnectionSubtype);
        }

        @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.g
        public void f(int newConnectionCost) {
            org.chromium.net.NetworkChangeNotifier.this.j(newConnectionCost);
        }

        @Override // org.chromium.net.NetworkChangeNotifierAutoDetect.g
        public void g(long[] activeNetIds) {
            org.chromium.net.NetworkChangeNotifier.this.q(activeNetIds);
        }
    }

    public interface b {
        void a(int connectionType);
    }

    public interface c {
        @Mw.i("NetworkChangeNotifierDelegateAndroid")
        void a(long nativePtr, long netId);

        @Mw.i("NetworkChangeNotifierDelegateAndroid")
        void b(long nativePtr, long[] activeNetIds);

        @Mw.i("NetworkChangeNotifierDelegateAndroid")
        void c(long nativePtr, long netId);

        @Mw.i("NetworkChangeNotifierDelegateAndroid")
        void d(long nativePtr, int newConnectionType, long defaultNetId);

        @Mw.i("NetworkChangeNotifierDelegateAndroid")
        void e(long nativePtr, int subType);

        @Mw.i("NetworkChangeNotifierDelegateAndroid")
        void f(long nativePtr, long netId, int connectionType);

        @Mw.i("NetworkChangeNotifierDelegateAndroid")
        void g(long nativePtr, int newConnectionCost);
    }

    @i.n0
    public NetworkChangeNotifier() {
    }

    public static void b(org.chromium.net.NetworkChangeNotifier.b observer) {
        g().c(observer);
    }

    public static org.chromium.net.NetworkChangeNotifierAutoDetect f() {
        return g().c;
    }

    @internal.org.jni_zero.CalledByNative
    @i.n0
    public static void fakeConnectionCostChanged(int connectionCost) {
        setAutoDetectConnectivityState(false);
        g().j(connectionCost);
    }

    @internal.org.jni_zero.CalledByNative
    public static void fakeConnectionSubtypeChanged(int connectionSubtype) {
        setAutoDetectConnectivityState(false);
        g().k(connectionSubtype);
    }

    @internal.org.jni_zero.CalledByNative
    public static void fakeDefaultNetwork(long netId, int connectionType) {
        setAutoDetectConnectivityState(false);
        g().m(connectionType, netId);
    }

    @internal.org.jni_zero.CalledByNative
    public static void fakeNetworkConnected(long netId, int connectionType) {
        setAutoDetectConnectivityState(false);
        g().n(netId, connectionType);
    }

    @internal.org.jni_zero.CalledByNative
    public static void fakeNetworkDisconnected(long netId) {
        setAutoDetectConnectivityState(false);
        g().o(netId);
    }

    @internal.org.jni_zero.CalledByNative
    public static void fakeNetworkSoonToBeDisconnected(long netId) {
        setAutoDetectConnectivityState(false);
        g().p(netId);
    }

    @internal.org.jni_zero.CalledByNative
    public static void fakePurgeActiveNetworkList(long[] activeNetIds) {
        setAutoDetectConnectivityState(false);
        g().q(activeNetIds);
    }

    @internal.org.jni_zero.CalledByNative
    public static void forceConnectivityState(boolean networkAvailable) {
        setAutoDetectConnectivityState(false);
        g().e(networkAvailable);
    }

    public static org.chromium.net.NetworkChangeNotifier g() {
        return f;
    }

    public static boolean h() {
        return f != null;
    }

    public static boolean i() {
        return g().getCurrentConnectionType() != 6;
    }

    @internal.org.jni_zero.CalledByNative
    public static org.chromium.net.NetworkChangeNotifier init() {
        if (f == null) {
            f = new org.chromium.net.NetworkChangeNotifier();
        }
        return f;
    }

    public static void r() {
        g().x(true, new org.chromium.net.r0());
    }

    public static void s(org.chromium.net.NetworkChangeNotifier.b observer) {
        g().t(observer);
    }

    @internal.org.jni_zero.CalledByNative
    public static void setAutoDetectConnectivityState(boolean shouldAutoDetect) {
        g().x(shouldAutoDetect, new org.chromium.net.s0());
    }

    public static void u() {
        f = new org.chromium.net.NetworkChangeNotifier();
    }

    public static void v(org.chromium.net.NetworkChangeNotifier notifier) {
        f = notifier;
    }

    public static void w(org.chromium.net.NetworkChangeNotifierAutoDetect.h policy, boolean forceUpdateNetworkState) {
        g().y(true, policy, forceUpdateNetworkState);
    }

    public final void A(int newConnectionType) {
        this.d = newConnectionType;
        l(newConnectionType);
    }

    @internal.org.jni_zero.CalledByNative
    public void addNativeObserver(long nativeChangeNotifier) {
        this.a.add(java.lang.Long.valueOf(nativeChangeNotifier));
    }

    public final void c(org.chromium.net.NetworkChangeNotifier.b observer) {
        this.b.k(observer);
    }

    public final void d() {
        org.chromium.net.NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect = this.c;
        if (networkChangeNotifierAutoDetect != null) {
            networkChangeNotifierAutoDetect.s();
            this.c = null;
        }
    }

    public final void e(boolean z) {
        if ((this.d != 6) != z) {
            A(z ? 0 : 6);
            k(!z ? 1 : 0);
        }
    }

    @internal.org.jni_zero.CalledByNative
    public int getCurrentConnectionCost() {
        return this.e;
    }

    @internal.org.jni_zero.CalledByNative
    public int getCurrentConnectionSubtype(boolean forceUpdateNetworkState) {
        i50.C1030i c1030iA = i50.C1030i.a("NetworkChangeNotifier.getCurrentConnectionSubtype");
        try {
            org.chromium.net.NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect = this.c;
            if (networkChangeNotifierAutoDetect == null) {
                if (c1030iA == null) {
                    return 0;
                }
                c1030iA.close();
                return 0;
            }
            if (forceUpdateNetworkState) {
                networkChangeNotifierAutoDetect.M();
            }
            int iB = this.c.u().b();
            if (c1030iA != null) {
                c1030iA.close();
            }
            return iB;
        } catch (java.lang.Throwable th) {
            if (c1030iA != null) {
                try {
                    c1030iA.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @internal.org.jni_zero.CalledByNative
    public int getCurrentConnectionType() {
        return this.d;
    }

    @internal.org.jni_zero.CalledByNative
    public long getCurrentDefaultNetId() {
        org.chromium.net.NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect = this.c;
        if (networkChangeNotifierAutoDetect == null) {
            return -1L;
        }
        return networkChangeNotifierAutoDetect.v();
    }

    @internal.org.jni_zero.CalledByNative
    public long[] getCurrentNetworksAndTypes() {
        i50.C1030i c1030iA = i50.C1030i.a("NetworkChangeNotifierAutoDetect.getCurrentNetworksAndTypes");
        try {
            org.chromium.net.NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect = this.c;
            long[] jArrX = networkChangeNotifierAutoDetect == null ? new long[0] : networkChangeNotifierAutoDetect.x();
            if (c1030iA != null) {
                c1030iA.close();
            }
            return jArrX;
        } catch (java.lang.Throwable th) {
            if (c1030iA != null) {
                try {
                    c1030iA.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public void j(int newConnectionCost) {
        java.util.Iterator<java.lang.Long> it = this.a.iterator();
        while (it.hasNext()) {
            org.chromium.net.Y.h().g(it.next().longValue(), newConnectionCost);
        }
    }

    public void k(int connectionSubtype) {
        java.util.Iterator<java.lang.Long> it = this.a.iterator();
        while (it.hasNext()) {
            org.chromium.net.Y.h().e(it.next().longValue(), connectionSubtype);
        }
    }

    public void l(int newConnectionType) {
        m(newConnectionType, getCurrentDefaultNetId());
    }

    public final void m(int newConnectionType, long defaultNetId) {
        java.util.Iterator<java.lang.Long> it = this.a.iterator();
        while (it.hasNext()) {
            org.chromium.net.Y.h().d(it.next().longValue(), newConnectionType, defaultNetId);
        }
        java.util.Iterator<org.chromium.net.NetworkChangeNotifier.b> it2 = this.b.iterator();
        while (it2.hasNext()) {
            it2.next().a(newConnectionType);
        }
    }

    public void n(long netId, int connectionType) {
        java.util.Iterator<java.lang.Long> it = this.a.iterator();
        while (it.hasNext()) {
            org.chromium.net.Y.h().f(it.next().longValue(), netId, connectionType);
        }
    }

    public void o(long netId) {
        java.util.Iterator<java.lang.Long> it = this.a.iterator();
        while (it.hasNext()) {
            org.chromium.net.Y.h().c(it.next().longValue(), netId);
        }
    }

    public void p(long netId) {
        java.util.Iterator<java.lang.Long> it = this.a.iterator();
        while (it.hasNext()) {
            org.chromium.net.Y.h().a(it.next().longValue(), netId);
        }
    }

    public void q(long[] activeNetIds) {
        java.util.Iterator<java.lang.Long> it = this.a.iterator();
        while (it.hasNext()) {
            org.chromium.net.Y.h().b(it.next().longValue(), activeNetIds);
        }
    }

    @internal.org.jni_zero.CalledByNative
    public boolean registerNetworkCallbackFailed() {
        org.chromium.net.NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect = this.c;
        if (networkChangeNotifierAutoDetect == null) {
            return false;
        }
        return networkChangeNotifierAutoDetect.H();
    }

    @internal.org.jni_zero.CalledByNative
    public void removeNativeObserver(long nativeChangeNotifier) {
        this.a.remove(java.lang.Long.valueOf(nativeChangeNotifier));
    }

    public final void t(org.chromium.net.NetworkChangeNotifier.b observer) {
        this.b.v(observer);
    }

    public final void x(boolean shouldAutoDetect, org.chromium.net.NetworkChangeNotifierAutoDetect.h policy) {
        y(shouldAutoDetect, policy, true);
    }

    public final void y(boolean shouldAutoDetect, org.chromium.net.NetworkChangeNotifierAutoDetect.h policy, boolean forceUpdateNetworkState) {
        i50.C1030i c1030iA = i50.C1030i.a("NetworkChangeNotifier.setAutoDetectConnectivityStateInternal");
        try {
            if (!shouldAutoDetect) {
                d();
            } else if (this.c == null) {
                org.chromium.net.NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect = new org.chromium.net.NetworkChangeNotifierAutoDetect(new org.chromium.net.NetworkChangeNotifier.a(), policy);
                this.c = networkChangeNotifierAutoDetect;
                if (forceUpdateNetworkState) {
                    networkChangeNotifierAutoDetect.M();
                }
                org.chromium.net.NetworkChangeNotifierAutoDetect.f fVarU = this.c.u();
                A(fVarU.c());
                z(fVarU.a());
                k(fVarU.b());
            }
            if (c1030iA != null) {
                c1030iA.close();
            }
        } catch (java.lang.Throwable th) {
            if (c1030iA != null) {
                try {
                    c1030iA.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final void z(int newConnectionCost) {
        this.e = newConnectionCost;
        j(newConnectionCost);
    }
}
