package org.chromium.net;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class AndroidNetworkLibrary {
    public static final java.lang.String a = "AndroidNetworkLibrary";
    public static java.lang.Boolean b;
    public static java.lang.Boolean c;

    public static class a {
        public static org.chromium.net.AndroidNetworkLibrary.a a = new org.chromium.net.AndroidNetworkLibrary.a();

        public static org.chromium.net.AndroidNetworkLibrary.a b() {
            return a;
        }

        public static void f(org.chromium.net.AndroidNetworkLibrary.a networkSecurityPolicyProxy) {
            final org.chromium.net.AndroidNetworkLibrary.a aVar = a;
            a = networkSecurityPolicyProxy;
            f50.N0.h(new java.lang.Runnable() { // from class: org.chromium.net.b
                @Override // java.lang.Runnable
                public final void run() {
                    org.chromium.net.AndroidNetworkLibrary.a.a = this.a;
                }
            });
        }

        @i.Y(23)
        public boolean c() {
            return android.security.NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
        }

        @i.Y(24)
        public boolean d(java.lang.String host) {
            return android.security.NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(host);
        }
    }

    public static class b {
        public static final java.lang.reflect.Method a;

        static {
            try {
                a = java.io.FileDescriptor.class.getMethod("setInt$", java.lang.Integer.TYPE);
            } catch (java.lang.NoSuchMethodException | java.lang.SecurityException e) {
                throw new java.lang.RuntimeException("Unable to get FileDescriptor.setInt$", e);
            }
        }

        public static java.io.FileDescriptor a(int fd) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            try {
                java.io.FileDescriptor fileDescriptor = new java.io.FileDescriptor();
                a.invoke(fileDescriptor, java.lang.Integer.valueOf(fd));
                return fileDescriptor;
            } catch (java.lang.IllegalAccessException e) {
                throw new java.lang.RuntimeException("FileDescriptor.setInt$() failed", e);
            } catch (java.lang.reflect.InvocationTargetException e2) {
                throw new java.lang.RuntimeException("FileDescriptor.setInt$() failed", e2);
            }
        }
    }

    public static class c extends java.net.Socket {

        public static class a extends java.net.SocketImpl {
            public a(java.io.FileDescriptor fd) {
                ((java.net.SocketImpl) this).fd = fd;
            }

            @Override // java.net.SocketImpl
            public void accept(java.net.SocketImpl s) {
                throw new java.lang.RuntimeException("accept not implemented");
            }

            @Override // java.net.SocketImpl
            public int available() {
                throw new java.lang.RuntimeException("accept not implemented");
            }

            @Override // java.net.SocketImpl
            public void bind(java.net.InetAddress host, int port) {
                throw new java.lang.RuntimeException("accept not implemented");
            }

            @Override // java.net.SocketImpl
            public void close() {
            }

            @Override // java.net.SocketImpl
            public void connect(java.net.InetAddress address, int port) {
                throw new java.lang.RuntimeException("connect not implemented");
            }

            @Override // java.net.SocketImpl
            public void create(boolean stream) {
            }

            @Override // java.net.SocketImpl
            public java.io.InputStream getInputStream() {
                throw new java.lang.RuntimeException("getInputStream not implemented");
            }

            @Override // java.net.SocketOptions
            public java.lang.Object getOption(int optID) {
                throw new java.lang.RuntimeException("getOption not implemented");
            }

            @Override // java.net.SocketImpl
            public java.io.OutputStream getOutputStream() {
                throw new java.lang.RuntimeException("getOutputStream not implemented");
            }

            @Override // java.net.SocketImpl
            public void listen(int backlog) {
                throw new java.lang.RuntimeException("listen not implemented");
            }

            @Override // java.net.SocketImpl
            public void sendUrgentData(int data) {
                throw new java.lang.RuntimeException("sendUrgentData not implemented");
            }

            @Override // java.net.SocketOptions
            public void setOption(int optID, java.lang.Object value) {
                throw new java.lang.RuntimeException("setOption not implemented");
            }

            @Override // java.net.SocketImpl
            public void connect(java.net.SocketAddress address, int timeout) {
                throw new java.lang.RuntimeException("connect not implemented");
            }

            @Override // java.net.SocketImpl
            public void connect(java.lang.String host, int port) {
                throw new java.lang.RuntimeException("connect not implemented");
            }
        }

        public c(java.io.FileDescriptor fd) throws java.io.IOException {
            super(new org.chromium.net.AndroidNetworkLibrary.c.a(fd));
        }
    }

    @internal.org.jni_zero.CalledByNativeUnchecked
    public static void addTestRootCertificate(byte[] rootCert) throws java.security.NoSuchAlgorithmException, java.security.cert.CertificateException, java.security.KeyStoreException {
        org.chromium.net.F0.b(rootCert);
    }

    @i.Y(23)
    public static org.chromium.net.DnsStatus b(android.net.Network network) {
        android.net.ConnectivityManager connectivityManager;
        if (!d() || (connectivityManager = (android.net.ConnectivityManager) f50.C0869I.f().getSystemService("connectivity")) == null) {
            return null;
        }
        if (network == null) {
            network = connectivityManager.getActiveNetwork();
        }
        if (network == null) {
            return null;
        }
        try {
            android.net.LinkProperties linkProperties = connectivityManager.getLinkProperties(network);
            if (linkProperties == null) {
                return null;
            }
            return new org.chromium.net.DnsStatus(linkProperties.getDnsServers(), linkProperties.isPrivateDnsActive(), linkProperties.getPrivateDnsServerName(), linkProperties.getDomains());
        } catch (java.lang.RuntimeException unused) {
            return null;
        }
    }

    public static android.net.wifi.WifiInfo c() {
        android.net.TransportInfo transportInfoA;
        if (!e()) {
            android.content.Intent intentS = f50.C0869I.s(f50.C0869I.f(), null, new android.content.IntentFilter("android.net.wifi.STATE_CHANGE"));
            if (intentS != null) {
                return (android.net.wifi.WifiInfo) intentS.getParcelableExtra("wifiInfo");
            }
            return null;
        }
        if (android.os.Build.VERSION.SDK_INT < 31) {
            return ((android.net.wifi.WifiManager) f50.C0869I.f().getSystemService("wifi")).getConnectionInfo();
        }
        android.net.ConnectivityManager connectivityManager = (android.net.ConnectivityManager) f50.C0869I.f().getSystemService("connectivity");
        for (android.net.Network network : connectivityManager.getAllNetworks()) {
            android.net.NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities != null && networkCapabilities.hasTransport(1) && (transportInfoA = com.huawei.hms.framework.common.b.a(networkCapabilities)) != null && (transportInfoA instanceof android.net.wifi.WifiInfo)) {
                return (android.net.wifi.WifiInfo) transportInfoA;
            }
        }
        return null;
    }

    @internal.org.jni_zero.CalledByNativeUnchecked
    public static void clearTestRootCertificates() throws java.security.NoSuchAlgorithmException, java.security.cert.CertificateException, java.security.KeyStoreException {
        org.chromium.net.F0.d();
    }

    public static boolean d() {
        if (b == null) {
            b = java.lang.Boolean.valueOf(f50.C0900h.a(f50.C0869I.f(), "android.permission.ACCESS_NETWORK_STATE", android.os.Process.myPid(), android.os.Process.myUid()) == 0);
        }
        return b.booleanValue();
    }

    public static boolean e() {
        if (c == null) {
            c = java.lang.Boolean.valueOf(f50.C0900h.a(f50.C0869I.f(), "android.permission.ACCESS_WIFI_STATE", android.os.Process.myPid(), android.os.Process.myUid()) == 0);
        }
        return c.booleanValue();
    }

    @Mw.a
    public static void g(boolean enabled) {
        final android.net.wifi.WifiManager wifiManager = (android.net.wifi.WifiManager) f50.C0869I.f().getSystemService("wifi");
        final boolean zIsWifiEnabled = wifiManager.isWifiEnabled();
        wifiManager.setWifiEnabled(enabled);
        f50.N0.h(new java.lang.Runnable() { // from class: org.chromium.net.a
            @Override // java.lang.Runnable
            public final void run() {
                wifiManager.setWifiEnabled(zIsWifiEnabled);
            }
        });
    }

    @internal.org.jni_zero.CalledByNative
    @i.Y(23)
    public static org.chromium.net.DnsStatus getCurrentDnsStatus() {
        return b(null);
    }

    @internal.org.jni_zero.CalledByNative
    @i.Y(28)
    public static org.chromium.net.DnsStatus getDnsStatusForNetwork(long networkHandle) {
        try {
            return b(android.net.Network.fromNetworkHandle(networkHandle));
        } catch (java.lang.IllegalArgumentException unused) {
            return null;
        }
    }

    @internal.org.jni_zero.CalledByNative
    @i.Y(23)
    public static boolean getIsCaptivePortal() {
        android.net.Network activeNetwork;
        android.net.NetworkCapabilities networkCapabilities;
        android.net.ConnectivityManager connectivityManager = (android.net.ConnectivityManager) f50.C0869I.f().getSystemService("connectivity");
        return (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(17)) ? false : true;
    }

    @internal.org.jni_zero.CalledByNative
    public static boolean getIsRoaming() {
        android.net.NetworkInfo activeNetworkInfo = ((android.net.ConnectivityManager) f50.C0869I.f().getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return false;
        }
        return activeNetworkInfo.isRoaming();
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String getMimeTypeFromExtension(java.lang.String extension) {
        return java.net.URLConnection.guessContentTypeFromName("foo." + extension);
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String getNetworkOperator() {
        android.telephony.TelephonyManager telephonyManager = (android.telephony.TelephonyManager) f50.C0869I.f().getSystemService("phone");
        return telephonyManager == null ? "" : telephonyManager.getNetworkOperator();
    }

    @internal.org.jni_zero.CalledByNative
    public static byte[][] getUserAddedRoots() {
        return org.chromium.net.F0.j();
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String getWifiSSID() {
        java.lang.String ssid;
        android.net.wifi.WifiInfo wifiInfoC = c();
        return (wifiInfoC == null || (ssid = wifiInfoC.getSSID()) == null || ssid.equals("<unknown ssid>")) ? "" : ssid;
    }

    @internal.org.jni_zero.CalledByNative
    public static int getWifiSignalLevel(int countBuckets) {
        int intExtra;
        int iCalculateSignalLevel;
        if (f50.C0869I.f() == null || f50.C0869I.f().getContentResolver() == null) {
            return -1;
        }
        if (e()) {
            android.net.wifi.WifiInfo wifiInfoC = c();
            if (wifiInfoC == null) {
                return -1;
            }
            intExtra = wifiInfoC.getRssi();
        } else {
            try {
                android.content.Intent intentS = f50.C0869I.s(f50.C0869I.f(), null, new android.content.IntentFilter("android.net.wifi.RSSI_CHANGED"));
                if (intentS == null) {
                    return -1;
                }
                intExtra = intentS.getIntExtra("newRssi", Integer.MIN_VALUE);
            } catch (java.lang.IllegalArgumentException unused) {
            }
        }
        if (intExtra != Integer.MIN_VALUE && (iCalculateSignalLevel = android.net.wifi.WifiManager.calculateSignalLevel(intExtra, countBuckets)) >= 0 && iCalculateSignalLevel < countBuckets) {
            return iCalculateSignalLevel;
        }
        return -1;
    }

    @internal.org.jni_zero.CalledByNative
    public static boolean haveOnlyLoopbackAddresses() throws java.net.SocketException {
        try {
            java.util.Enumeration<java.net.NetworkInterface> networkInterfaces = java.net.NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces == null) {
                return false;
            }
            while (networkInterfaces.hasMoreElements()) {
                java.net.NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                if (networkInterfaceNextElement.isUp() && !networkInterfaceNextElement.isLoopback()) {
                    return false;
                }
            }
            return true;
        } catch (java.lang.Exception e) {
            android.util.Log.w(a, "could not get network interfaces: " + java.lang.String.valueOf(e));
            return false;
        }
    }

    @internal.org.jni_zero.CalledByNative
    @i.Y(24)
    public static boolean isCleartextPermitted(java.lang.String host) {
        try {
            return org.chromium.net.AndroidNetworkLibrary.a.b().d(host);
        } catch (java.lang.IllegalArgumentException unused) {
            return org.chromium.net.AndroidNetworkLibrary.a.b().c();
        }
    }

    @internal.org.jni_zero.CalledByNative
    public static void registerQuicConnectionClosePayload(final int socket, final byte[] payload) {
        org.chromium.net.C1302o.a((android.net.ConnectivityManager) f50.C0869I.f().getSystemService("connectivity"), socket, payload);
    }

    @internal.org.jni_zero.CalledByNative
    @i.Y(23)
    public static boolean reportBadDefaultNetwork() {
        android.net.ConnectivityManager connectivityManager = (android.net.ConnectivityManager) f50.C0869I.f().getSystemService("connectivity");
        if (connectivityManager == null) {
            return false;
        }
        connectivityManager.reportNetworkConnectivity(null, false);
        return true;
    }

    @internal.org.jni_zero.CalledByNative
    public static void tagSocket(int ifd, int uid, int tag) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        int threadStatsTag = android.net.TrafficStats.getThreadStatsTag();
        if (tag != threadStatsTag) {
            android.net.TrafficStats.setThreadStatsTag(tag);
        }
        if (uid != -1) {
            org.chromium.net.w0.b(uid);
        }
        android.os.ParcelFileDescriptor parcelFileDescriptorAdoptFd = android.os.ParcelFileDescriptor.adoptFd(ifd);
        org.chromium.net.AndroidNetworkLibrary.c cVar = new org.chromium.net.AndroidNetworkLibrary.c(parcelFileDescriptorAdoptFd.getFileDescriptor());
        android.net.TrafficStats.tagSocket(cVar);
        cVar.close();
        parcelFileDescriptorAdoptFd.detachFd();
        if (tag != threadStatsTag) {
            android.net.TrafficStats.setThreadStatsTag(threadStatsTag);
        }
        if (uid != -1) {
            org.chromium.net.w0.a();
        }
    }

    @internal.org.jni_zero.CalledByNative
    public static void unregisterQuicConnectionClosePayload(final int socket) {
        org.chromium.net.C1302o.b((android.net.ConnectivityManager) f50.C0869I.f().getSystemService("connectivity"), socket);
    }

    @internal.org.jni_zero.CalledByNative
    public static org.chromium.net.AndroidCertVerifyResult verifyServerCertificates(byte[][] certChain, java.lang.String authType, java.lang.String host, byte[] ocspResponse, byte[] sctList) {
        try {
            return org.chromium.net.F0.q(certChain, authType, host, ocspResponse, sctList);
        } catch (java.lang.IllegalArgumentException unused) {
            return new org.chromium.net.AndroidCertVerifyResult(-1);
        } catch (java.security.KeyStoreException unused2) {
            return new org.chromium.net.AndroidCertVerifyResult(-1);
        } catch (java.security.NoSuchAlgorithmException unused3) {
            return new org.chromium.net.AndroidCertVerifyResult(-1);
        }
    }
}
