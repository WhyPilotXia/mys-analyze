package org.chromium.net;

@Lw.m
@android.annotation.SuppressLint({"NewApi"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class NetworkChangeNotifierAutoDetect extends android.content.BroadcastReceiver {
    public static final java.lang.String p = "NetworkChangeNotifierAutoDetect";
    public static final /* synthetic */ boolean q = false;
    public final android.os.Looper a;
    public final android.os.Handler b;
    public final org.chromium.net.NetworkChangeNotifierAutoDetect.NetworkConnectivityIntentFilter c;
    public final org.chromium.net.NetworkChangeNotifierAutoDetect.g d;
    public final org.chromium.net.NetworkChangeNotifierAutoDetect.h e;
    public android.net.ConnectivityManager.NetworkCallback f;
    public org.chromium.net.NetworkChangeNotifierAutoDetect.c g;
    public org.chromium.net.NetworkChangeNotifierAutoDetect.i h;
    public org.chromium.net.NetworkChangeNotifierAutoDetect.e i;
    public final android.net.NetworkRequest j;
    public boolean k;
    public org.chromium.net.NetworkChangeNotifierAutoDetect.f l;
    public boolean m;
    public boolean n;
    public boolean o;

    public static class NetworkConnectivityIntentFilter extends android.content.IntentFilter {
        public NetworkConnectivityIntentFilter() {
            addAction("android.net.conn.CONNECTIVITY_CHANGE");
        }
    }

    public class a implements java.lang.Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (org.chromium.net.NetworkChangeNotifierAutoDetect.this.m) {
                org.chromium.net.NetworkChangeNotifierAutoDetect.this.m = false;
            } else {
                org.chromium.net.NetworkChangeNotifierAutoDetect.this.p();
            }
        }
    }

    @i.Y(28)
    public class b extends android.net.ConnectivityManager.NetworkCallback {
        public android.net.LinkProperties a;
        public org.chromium.net.Q b;

        @Lw.n
        public final org.chromium.net.NetworkChangeNotifierAutoDetect.f a(android.net.Network network) {
            int i;
            int subtype;
            int type;
            if (!this.b.b(1) && !this.b.b(5)) {
                if (this.b.b(0)) {
                    android.net.NetworkInfo networkInfoG = org.chromium.net.NetworkChangeNotifierAutoDetect.this.g.g(network);
                    subtype = networkInfoG != null ? networkInfoG.getSubtype() : -1;
                    i = 0;
                } else {
                    if (this.b.b(3)) {
                        type = 9;
                    } else if (this.b.b(2)) {
                        type = 7;
                    } else if (this.b.b(4)) {
                        android.net.NetworkInfo networkInfoE = org.chromium.net.NetworkChangeNotifierAutoDetect.this.g.e(network);
                        type = networkInfoE != null ? networkInfoE.getType() : 17;
                    } else {
                        i = -1;
                        subtype = -1;
                    }
                    i = type;
                }
                return new org.chromium.net.NetworkChangeNotifierAutoDetect.f(true, i, subtype, !this.b.a(11), java.lang.String.valueOf(org.chromium.net.NetworkChangeNotifierAutoDetect.E(network)), this.a.isPrivateDnsActive(), this.a.getPrivateDnsServerName());
            }
            i = 1;
            subtype = -1;
            return new org.chromium.net.NetworkChangeNotifierAutoDetect.f(true, i, subtype, !this.b.a(11), java.lang.String.valueOf(org.chromium.net.NetworkChangeNotifierAutoDetect.E(network)), this.a.isPrivateDnsActive(), this.a.getPrivateDnsServerName());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(android.net.Network network) {
            this.a = null;
            this.b = null;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(android.net.Network network, android.net.NetworkCapabilities networkCapabilities) {
            this.b = new org.chromium.net.Q(networkCapabilities);
            if (!org.chromium.net.NetworkChangeNotifierAutoDetect.this.k || this.a == null || this.b == null) {
                return;
            }
            org.chromium.net.NetworkChangeNotifierAutoDetect.this.q(a(network));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(android.net.Network network, android.net.LinkProperties linkProperties) {
            this.a = linkProperties;
            if (!org.chromium.net.NetworkChangeNotifierAutoDetect.this.k || this.a == null || this.b == null) {
                return;
            }
            org.chromium.net.NetworkChangeNotifierAutoDetect.this.q(a(network));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(final android.net.Network network) {
            this.a = null;
            this.b = null;
            if (org.chromium.net.NetworkChangeNotifierAutoDetect.this.k) {
                org.chromium.net.NetworkChangeNotifierAutoDetect.this.q(new org.chromium.net.NetworkChangeNotifierAutoDetect.f(false, -1, -1, false, null, false, ""));
            }
        }

        public b() {
        }
    }

    public class d extends android.net.ConnectivityManager.NetworkCallback {
        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(android.net.Network network) {
            if (org.chromium.net.NetworkChangeNotifierAutoDetect.this.k) {
                org.chromium.net.NetworkChangeNotifierAutoDetect.this.p();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(android.net.Network network, android.net.LinkProperties linkProperties) {
            onAvailable(null);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(final android.net.Network network) {
            onAvailable(null);
        }

        public d() {
        }
    }

    public class e extends android.net.ConnectivityManager.NetworkCallback {
        public static final /* synthetic */ boolean c = false;
        public android.net.Network a;

        public class a implements java.lang.Runnable {
            public final /* synthetic */ long a;
            public final /* synthetic */ int b;
            public final /* synthetic */ boolean c;

            public a(final long val$netId, final int val$connectionType, final boolean val$makeVpnDefault) {
                this.a = val$netId;
                this.b = val$connectionType;
                this.c = val$makeVpnDefault;
            }

            @Override // java.lang.Runnable
            public void run() {
                org.chromium.net.NetworkChangeNotifierAutoDetect.this.d.d(this.a, this.b);
                if (this.c) {
                    org.chromium.net.NetworkChangeNotifierAutoDetect.this.d.a(this.b);
                    org.chromium.net.NetworkChangeNotifierAutoDetect.this.d.g(new long[]{this.a});
                }
            }
        }

        public class b implements java.lang.Runnable {
            public final /* synthetic */ long a;
            public final /* synthetic */ int b;

            public b(final long val$netId, final int val$connectionType) {
                this.a = val$netId;
                this.b = val$connectionType;
            }

            @Override // java.lang.Runnable
            public void run() {
                org.chromium.net.NetworkChangeNotifierAutoDetect.this.d.d(this.a, this.b);
            }
        }

        public class c implements java.lang.Runnable {
            public final /* synthetic */ long a;

            public c(final long val$netId) {
                this.a = val$netId;
            }

            @Override // java.lang.Runnable
            public void run() {
                org.chromium.net.NetworkChangeNotifierAutoDetect.this.d.b(this.a);
            }
        }

        public class d implements java.lang.Runnable {
            public final /* synthetic */ android.net.Network a;

            public d(final android.net.Network val$network) {
                this.a = val$network;
            }

            @Override // java.lang.Runnable
            public void run() {
                org.chromium.net.NetworkChangeNotifierAutoDetect.this.d.c(org.chromium.net.NetworkChangeNotifierAutoDetect.E(this.a));
            }
        }

        /* renamed from: org.chromium.net.NetworkChangeNotifierAutoDetect$e$e, reason: collision with other inner class name */
        public class RunnableC0155e implements java.lang.Runnable {
            public final /* synthetic */ int a;

            public RunnableC0155e(final int val$newConnectionType) {
                this.a = val$newConnectionType;
            }

            @Override // java.lang.Runnable
            public void run() {
                org.chromium.net.NetworkChangeNotifierAutoDetect.this.d.a(this.a);
            }
        }

        public final boolean a(android.net.Network network, org.chromium.net.Q capabilities) {
            return capabilities == null || (capabilities.b(4) && !org.chromium.net.NetworkChangeNotifierAutoDetect.this.g.l(network));
        }

        public final boolean b(android.net.Network network, org.chromium.net.Q capabilities) {
            return c(network) || a(network, capabilities);
        }

        public final boolean c(android.net.Network network) {
            android.net.Network network2 = this.a;
            return (network2 == null || network2.equals(network)) ? false : true;
        }

        public void d() {
            org.chromium.net.Q qD;
            i50.C1030i c1030iA = i50.C1030i.a("NetworkChangeNotifierAutoDetect.initializeVpnInPlace");
            try {
                android.net.Network[] networkArrT = org.chromium.net.NetworkChangeNotifierAutoDetect.t(org.chromium.net.NetworkChangeNotifierAutoDetect.this.g, null);
                this.a = null;
                if (networkArrT.length == 1 && (qD = org.chromium.net.NetworkChangeNotifierAutoDetect.this.g.d(networkArrT[0])) != null && qD.b(4)) {
                    this.a = networkArrT[0];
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

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(android.net.Network network) {
            android.net.Network network2;
            org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0("NetworkChangeNotifierCallback::onAvailable");
            try {
                org.chromium.net.Q qD = org.chromium.net.NetworkChangeNotifierAutoDetect.this.g.d(network);
                if (b(network, qD)) {
                    if (traceEventA0 != null) {
                        traceEventA0.close();
                        return;
                    }
                    return;
                }
                boolean z = ((org.chromium.net.Q) Kw.b.b(qD)).b(4) && ((network2 = this.a) == null || !network.equals(network2));
                if (z) {
                    this.a = network;
                }
                org.chromium.net.NetworkChangeNotifierAutoDetect.this.I(new org.chromium.net.NetworkChangeNotifierAutoDetect.e.a(org.chromium.net.NetworkChangeNotifierAutoDetect.E(network), org.chromium.net.NetworkChangeNotifierAutoDetect.this.g.b(network), z));
                if (traceEventA0 != null) {
                    traceEventA0.close();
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

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(android.net.Network network, android.net.NetworkCapabilities networkCapabilities) {
            org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0("NetworkChangeNotifierCallback::onCapabilitiesChanged");
            try {
                if (b(network, new org.chromium.net.Q(networkCapabilities))) {
                    if (traceEventA0 != null) {
                        traceEventA0.close();
                    }
                } else {
                    org.chromium.net.NetworkChangeNotifierAutoDetect.this.I(new org.chromium.net.NetworkChangeNotifierAutoDetect.e.b(org.chromium.net.NetworkChangeNotifierAutoDetect.E(network), org.chromium.net.NetworkChangeNotifierAutoDetect.this.g.b(network)));
                    if (traceEventA0 != null) {
                        traceEventA0.close();
                    }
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

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLosing(android.net.Network network, int maxMsToLive) {
            org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0("NetworkChangeNotifierCallback::onLosing");
            try {
                if (b(network, org.chromium.net.NetworkChangeNotifierAutoDetect.this.g.d(network))) {
                    if (traceEventA0 != null) {
                        traceEventA0.close();
                    }
                } else {
                    org.chromium.net.NetworkChangeNotifierAutoDetect.this.I(new org.chromium.net.NetworkChangeNotifierAutoDetect.e.c(org.chromium.net.NetworkChangeNotifierAutoDetect.E(network)));
                    if (traceEventA0 != null) {
                        traceEventA0.close();
                    }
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

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(final android.net.Network network) {
            org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0("NetworkChangeNotifierCallback::onLost");
            try {
                if (c(network)) {
                    if (traceEventA0 != null) {
                        traceEventA0.close();
                        return;
                    }
                    return;
                }
                org.chromium.net.NetworkChangeNotifierAutoDetect.this.I(new org.chromium.net.NetworkChangeNotifierAutoDetect.e.d(network));
                if (this.a != null) {
                    this.a = null;
                    for (android.net.Network network2 : org.chromium.net.NetworkChangeNotifierAutoDetect.t(org.chromium.net.NetworkChangeNotifierAutoDetect.this.g, network)) {
                        onAvailable(network2);
                    }
                    org.chromium.net.NetworkChangeNotifierAutoDetect.this.M();
                    org.chromium.net.NetworkChangeNotifierAutoDetect.this.I(new org.chromium.net.NetworkChangeNotifierAutoDetect.e.RunnableC0155e(org.chromium.net.NetworkChangeNotifierAutoDetect.this.u().c()));
                }
                if (traceEventA0 != null) {
                    traceEventA0.close();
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

        public e() {
        }
    }

    public static class f {
        public final boolean a;
        public final int b;
        public final int c;
        public final boolean d;
        public final java.lang.String e;
        public final boolean f;
        public final java.lang.String g;

        public f(boolean connected, int type, int subtype, boolean isMetered, java.lang.String networkIdentifier, boolean isPrivateDnsActive, java.lang.String privateDnsServerName) {
            this.a = connected;
            this.b = type;
            this.c = subtype;
            this.d = isMetered;
            this.e = networkIdentifier == null ? "" : networkIdentifier;
            this.f = isPrivateDnsActive;
            this.g = privateDnsServerName == null ? "" : privateDnsServerName;
        }

        public int a() {
            return i() ? 2 : 1;
        }

        public int b() {
            if (!h()) {
                return 1;
            }
            int iF = f();
            if (iF != 0 && iF != 4 && iF != 5) {
                return 0;
            }
            switch (e()) {
            }
            return 0;
        }

        public int c() {
            if (h()) {
                return org.chromium.net.NetworkChangeNotifierAutoDetect.r(f(), e());
            }
            return 6;
        }

        public java.lang.String d() {
            return this.e;
        }

        public int e() {
            return this.c;
        }

        public int f() {
            return this.b;
        }

        public java.lang.String g() {
            return this.g;
        }

        public boolean h() {
            return this.a;
        }

        public boolean i() {
            return this.d;
        }

        public boolean j() {
            return this.f;
        }
    }

    public interface g {
        void a(int newConnectionType);

        void b(long netId);

        void c(long netId);

        void d(long netId, int connectionType);

        void e(int newConnectionSubtype);

        void f(int newConnectionCost);

        void g(long[] activeNetIds);
    }

    public static abstract class h {
        public static final /* synthetic */ boolean b = false;
        public org.chromium.net.NetworkChangeNotifierAutoDetect a;

        public abstract void b();

        public void c(org.chromium.net.NetworkChangeNotifierAutoDetect notifier) {
            this.a = notifier;
        }

        public final void d() {
            this.a.G();
        }

        public final void e() {
            this.a.L();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NetworkChangeNotifierAutoDetect(org.chromium.net.NetworkChangeNotifierAutoDetect.g gVar, org.chromium.net.NetworkChangeNotifierAutoDetect.h hVar) {
        i50.C1030i c1030iA = i50.C1030i.a("NetworkChangeNotifierAutoDetect.constructor");
        try {
            android.os.Looper looperMyLooper = android.os.Looper.myLooper();
            this.a = looperMyLooper;
            this.b = new android.os.Handler(looperMyLooper);
            this.d = gVar;
            this.g = new org.chromium.net.NetworkChangeNotifierAutoDetect.c(f50.C0869I.f());
            int i2 = android.os.Build.VERSION.SDK_INT;
            java.lang.Object[] objArr = 0;
            java.lang.Object[] objArr2 = 0;
            this.i = new org.chromium.net.NetworkChangeNotifierAutoDetect.e();
            this.j = new android.net.NetworkRequest.Builder().addCapability(12).removeCapability(15).build();
            if (i2 >= 30) {
                this.f = new org.chromium.net.NetworkChangeNotifierAutoDetect.b();
            } else {
                this.f = new org.chromium.net.NetworkChangeNotifierAutoDetect.d();
            }
            M();
            this.c = new org.chromium.net.NetworkChangeNotifierAutoDetect.NetworkConnectivityIntentFilter();
            this.m = false;
            this.n = false;
            this.e = hVar;
            hVar.c(this);
            this.n = true;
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

    public static long E(android.net.Network network) {
        return network.getNetworkHandle();
    }

    public static int r(int type, int subtype) {
        if (type != 0) {
            if (type == 1) {
                return 2;
            }
            if (type != 4 && type != 5) {
                if (type == 6) {
                    return 5;
                }
                if (type != 7) {
                    return type != 9 ? 0 : 1;
                }
                return 7;
            }
        }
        if (subtype == 20) {
            return 8;
        }
        switch (subtype) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return 3;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return 4;
            case 13:
                return 5;
            default:
                return 0;
        }
    }

    public static android.net.Network[] t(org.chromium.net.NetworkChangeNotifierAutoDetect.c connectivityManagerDelegate, android.net.Network ignoreNetwork) {
        org.chromium.net.Q qD;
        android.net.Network[] networkArrA = connectivityManagerDelegate.a();
        int i2 = 0;
        for (android.net.Network network : networkArrA) {
            if (!network.equals(ignoreNetwork) && (qD = connectivityManagerDelegate.d(network)) != null && qD.a(12)) {
                if (!qD.b(4)) {
                    networkArrA[i2] = network;
                    i2++;
                } else if (connectivityManagerDelegate.l(network)) {
                    return new android.net.Network[]{network};
                }
            }
        }
        return (android.net.Network[]) java.util.Arrays.copyOf(networkArrA, i2);
    }

    public boolean A() {
        return this.k;
    }

    public final /* synthetic */ void B(java.lang.Runnable runnable) {
        if (this.k) {
            runnable.run();
        }
    }

    public final /* synthetic */ void C(org.chromium.net.NetworkChangeNotifierAutoDetect.c cVar) {
        this.g = cVar;
    }

    public final /* synthetic */ void D(org.chromium.net.NetworkChangeNotifierAutoDetect.i iVar) {
        this.h = iVar;
    }

    public final boolean F() {
        return this.a == android.os.Looper.myLooper();
    }

    public void G() {
        i50.C1030i c1030iA = i50.C1030i.a("NetworkChangeNotifierAutoDetect.register");
        try {
            o();
            if (this.k) {
                p();
                if (c1030iA != null) {
                    c1030iA.close();
                    return;
                }
                return;
            }
            if (this.n) {
                p();
            }
            android.net.ConnectivityManager.NetworkCallback networkCallback = this.f;
            if (networkCallback != null) {
                try {
                    this.g.i(networkCallback, this.b);
                } catch (java.lang.RuntimeException unused) {
                    this.f = null;
                }
            }
            if (this.f == null) {
                this.m = f50.C0869I.s(f50.C0869I.f(), this, this.c) != null;
            }
            this.k = true;
            org.chromium.net.NetworkChangeNotifierAutoDetect.e eVar = this.i;
            if (eVar != null) {
                eVar.d();
                try {
                    this.g.j(this.j, this.i, this.b);
                } catch (java.lang.RuntimeException unused2) {
                    this.o = true;
                    this.i = null;
                }
                if (!this.o && this.n) {
                    android.net.Network[] networkArrT = t(this.g, null);
                    long[] jArr = new long[networkArrT.length];
                    for (int i2 = 0; i2 < networkArrT.length; i2++) {
                        jArr[i2] = E(networkArrT[i2]);
                    }
                    this.d.g(jArr);
                }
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

    public boolean H() {
        return this.o;
    }

    public final void I(final java.lang.Runnable r) {
        if (F()) {
            r.run();
        } else {
            this.b.post(new java.lang.Runnable() { // from class: org.chromium.net.U
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.B(r);
                }
            });
        }
    }

    public void J(org.chromium.net.NetworkChangeNotifierAutoDetect.c delegate) {
        final org.chromium.net.NetworkChangeNotifierAutoDetect.c cVar = this.g;
        this.g = delegate;
        f50.N0.h(new java.lang.Runnable() { // from class: org.chromium.net.S
            @Override // java.lang.Runnable
            public final void run() {
                this.a.C(cVar);
            }
        });
    }

    public void K(org.chromium.net.NetworkChangeNotifierAutoDetect.i delegate) {
        final org.chromium.net.NetworkChangeNotifierAutoDetect.i iVar = this.h;
        this.h = delegate;
        f50.N0.h(new java.lang.Runnable() { // from class: org.chromium.net.T
            @Override // java.lang.Runnable
            public final void run() {
                this.a.D(iVar);
            }
        });
    }

    public void L() {
        o();
        if (this.k) {
            this.k = false;
            org.chromium.net.NetworkChangeNotifierAutoDetect.e eVar = this.i;
            if (eVar != null) {
                this.g.k(eVar);
            }
            android.net.ConnectivityManager.NetworkCallback networkCallback = this.f;
            if (networkCallback != null) {
                this.g.k(networkCallback);
            } else {
                f50.C0869I.f().unregisterReceiver(this);
            }
        }
    }

    @Lw.g({"mNetworkState"})
    public void M() {
        i50.C1030i c1030iA = i50.C1030i.a("NetworkChangeNotifierAutoDetect.updateCurrentNetworkState");
        try {
            this.l = this.g.f(this.h);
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

    public final void o() {
        if (Kw.a.a && !F()) {
            throw new java.lang.IllegalStateException("Must be called on NetworkChangeNotifierAutoDetect thread.");
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context context, android.content.Intent intent) {
        I(new org.chromium.net.NetworkChangeNotifierAutoDetect.a());
    }

    public final void p() {
        i50.C1030i c1030iA = i50.C1030i.a("NetworkChangeNotifierAutoDetect.connectionTypeChanged");
        try {
            q(this.g.f(this.h));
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

    public final void q(org.chromium.net.NetworkChangeNotifierAutoDetect.f networkState) {
        if (networkState.c() != this.l.c() || !networkState.d().equals(this.l.d()) || networkState.j() != this.l.j() || !networkState.g().equals(this.l.g())) {
            this.d.a(networkState.c());
        }
        if (networkState.c() != this.l.c() || networkState.b() != this.l.b()) {
            this.d.e(networkState.b());
        }
        if (networkState.a() != this.l.a()) {
            this.d.f(networkState.a());
        }
        this.l = networkState;
    }

    public void s() {
        o();
        this.e.b();
        L();
    }

    public org.chromium.net.NetworkChangeNotifierAutoDetect.f u() {
        i50.C1030i c1030iA = i50.C1030i.a("NetworkChangeNotifierAutoDetect.getCurrentNetworkState");
        try {
            org.chromium.net.NetworkChangeNotifierAutoDetect.f fVar = this.l;
            if (c1030iA != null) {
                c1030iA.close();
            }
            return fVar;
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

    public long v() {
        android.net.Network networkW = w();
        if (networkW == null) {
            return -1L;
        }
        return E(networkW);
    }

    public android.net.Network w() {
        return this.g.c();
    }

    public long[] x() {
        i50.C1030i c1030iA = i50.C1030i.a("NetworkChangeNotifierAutoDetect.getNetworksAndTypes");
        try {
            android.net.Network[] networkArrT = t(this.g, null);
            long[] jArr = new long[networkArrT.length * 2];
            int i2 = 0;
            for (android.net.Network network : networkArrT) {
                int i3 = i2 + 1;
                jArr[i2] = E(network);
                i2 += 2;
                jArr[i3] = this.g.b(r6);
            }
            if (c1030iA != null) {
                c1030iA.close();
            }
            return jArr;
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

    public android.net.Network[] y() {
        return t(this.g, null);
    }

    @i.n0
    public org.chromium.net.NetworkChangeNotifierAutoDetect.h z() {
        return this.e;
    }

    public static class c {
        public static final /* synthetic */ boolean b = false;
        public final android.net.ConnectivityManager a;

        public c(android.content.Context context) {
            this.a = (android.net.ConnectivityManager) context.getSystemService("connectivity");
        }

        @i.n0
        public android.net.Network[] a() {
            android.net.Network[] allNetworks = this.a.getAllNetworks();
            return allNetworks == null ? new android.net.Network[0] : allNetworks;
        }

        public int b(android.net.Network network) {
            android.net.NetworkInfo networkInfoE = e(network);
            if (networkInfoE == null || !networkInfoE.isConnected()) {
                return 6;
            }
            return org.chromium.net.NetworkChangeNotifierAutoDetect.r(networkInfoE.getType(), networkInfoE.getSubtype());
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public android.net.Network c() {
            android.net.Network activeNetwork = this.a.getActiveNetwork();
            if (activeNetwork != null) {
                return activeNetwork;
            }
            android.net.NetworkInfo activeNetworkInfo = this.a.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return null;
            }
            for (android.net.Network network : org.chromium.net.NetworkChangeNotifierAutoDetect.t(this, null)) {
                android.net.NetworkInfo networkInfoG = g(network);
                if (networkInfoG != null && (networkInfoG.getType() == activeNetworkInfo.getType() || networkInfoG.getType() == 17)) {
                    if (activeNetwork == null || android.os.Build.VERSION.SDK_INT < 29) {
                        if (activeNetwork != null) {
                            f50.C0909l0.b(org.chromium.net.NetworkChangeNotifierAutoDetect.p, "There should not be multiple connected networks of the same type. At least as of Android Marshmallow this is not supported. If this becomes supported this assertion may trigger.");
                        }
                        activeNetwork = network;
                    } else {
                        android.net.NetworkInfo.DetailedState detailedState = networkInfoG.getDetailedState();
                        android.net.NetworkInfo.DetailedState detailedState2 = android.net.NetworkInfo.DetailedState.CONNECTING;
                        if (detailedState != detailedState2) {
                            android.net.NetworkInfo networkInfoG2 = g(activeNetwork);
                            if (networkInfoG2 != null && networkInfoG2.getDetailedState() == detailedState2) {
                                activeNetwork = null;
                            }
                            if (activeNetwork != null) {
                            }
                            activeNetwork = network;
                        }
                    }
                }
            }
            return activeNetwork;
        }

        @i.n0
        public org.chromium.net.Q d(android.net.Network network) {
            for (int i = 0; i < 2; i++) {
                try {
                    return new org.chromium.net.Q(this.a.getNetworkCapabilities(network));
                } catch (java.lang.SecurityException unused) {
                }
            }
            return null;
        }

        public android.net.NetworkInfo e(android.net.Network network) {
            android.net.NetworkInfo networkInfoG = g(network);
            return (networkInfoG == null || networkInfoG.getType() != 17) ? networkInfoG : this.a.getActiveNetworkInfo();
        }

        public org.chromium.net.NetworkChangeNotifierAutoDetect.f f(org.chromium.net.NetworkChangeNotifierAutoDetect.i wifiManagerDelegate) {
            android.net.Network networkC = c();
            android.net.NetworkInfo networkInfoH = h(e(networkC));
            if (networkInfoH == null) {
                return new org.chromium.net.NetworkChangeNotifierAutoDetect.f(false, -1, -1, false, null, false, "");
            }
            if (networkC == null) {
                return networkInfoH.getType() == 1 ? (networkInfoH.getExtraInfo() == null || "".equals(networkInfoH.getExtraInfo())) ? new org.chromium.net.NetworkChangeNotifierAutoDetect.f(true, networkInfoH.getType(), networkInfoH.getSubtype(), false, ((org.chromium.net.NetworkChangeNotifierAutoDetect.i) Kw.b.b(wifiManagerDelegate)).b(), false, "") : new org.chromium.net.NetworkChangeNotifierAutoDetect.f(true, networkInfoH.getType(), networkInfoH.getSubtype(), false, networkInfoH.getExtraInfo(), false, "") : new org.chromium.net.NetworkChangeNotifierAutoDetect.f(true, networkInfoH.getType(), networkInfoH.getSubtype(), false, null, false, "");
            }
            org.chromium.net.Q qD = d(networkC);
            boolean z = (qD == null || qD.a(11)) ? false : true;
            org.chromium.net.DnsStatus dnsStatusB = org.chromium.net.AndroidNetworkLibrary.b(networkC);
            return dnsStatusB == null ? new org.chromium.net.NetworkChangeNotifierAutoDetect.f(true, networkInfoH.getType(), networkInfoH.getSubtype(), z, java.lang.String.valueOf(org.chromium.net.NetworkChangeNotifierAutoDetect.E(networkC)), false, "") : new org.chromium.net.NetworkChangeNotifierAutoDetect.f(true, networkInfoH.getType(), networkInfoH.getSubtype(), z, java.lang.String.valueOf(org.chromium.net.NetworkChangeNotifierAutoDetect.E(networkC)), dnsStatusB.getPrivateDnsActive(), dnsStatusB.getPrivateDnsServerName());
        }

        public android.net.NetworkInfo g(android.net.Network network) {
            try {
                try {
                    return this.a.getNetworkInfo(network);
                } catch (java.lang.NullPointerException unused) {
                    return null;
                }
            } catch (java.lang.NullPointerException unused2) {
                return this.a.getNetworkInfo(network);
            }
        }

        public final android.net.NetworkInfo h(android.net.NetworkInfo networkInfo) {
            if (networkInfo == null) {
                return null;
            }
            if (networkInfo.isConnected()) {
                return networkInfo;
            }
            if (networkInfo.getDetailedState() == android.net.NetworkInfo.DetailedState.BLOCKED && org.chromium.base.ApplicationStatus.getStateForApplication() == 1) {
                return networkInfo;
            }
            return null;
        }

        @i.Y(28)
        public void i(android.net.ConnectivityManager.NetworkCallback networkCallback, android.os.Handler handler) {
            this.a.registerDefaultNetworkCallback(networkCallback, handler);
        }

        public void j(android.net.NetworkRequest networkRequest, android.net.ConnectivityManager.NetworkCallback networkCallback, android.os.Handler handler) {
            f50.Q0 q0C = f50.Q0.c();
            try {
                this.a.registerNetworkCallback(networkRequest, networkCallback, handler);
                if (q0C != null) {
                    q0C.close();
                }
            } catch (java.lang.Throwable th) {
                if (q0C != null) {
                    try {
                        q0C.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        public void k(android.net.ConnectivityManager.NetworkCallback networkCallback) {
            this.a.unregisterNetworkCallback(networkCallback);
        }

        @i.n0
        public boolean l(android.net.Network network) throws java.io.IOException {
            java.net.Socket socket = new java.net.Socket();
            try {
                try {
                    f50.Q0 q0B = f50.Q0.b();
                    try {
                        network.bindSocket(socket);
                        if (q0B != null) {
                            q0B.close();
                        }
                        try {
                            socket.close();
                            return true;
                        } catch (java.io.IOException unused) {
                            return true;
                        }
                    } catch (java.lang.Throwable th) {
                        if (q0B != null) {
                            try {
                                q0B.close();
                            } catch (java.lang.Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (java.io.IOException unused2) {
                    return false;
                }
            } catch (java.io.IOException unused3) {
                socket.close();
                return false;
            } catch (java.lang.Throwable th3) {
                try {
                    socket.close();
                } catch (java.io.IOException unused4) {
                }
                throw th3;
            }
        }

        @i.n0
        public c() {
            this.a = null;
        }
    }

    public static class i {
        public static final /* synthetic */ boolean f = false;
        public final android.content.Context a;
        public final java.lang.Object b;

        @javax.annotation.concurrent.GuardedBy("mLock")
        public boolean c;

        @javax.annotation.concurrent.GuardedBy("mLock")
        public boolean d;

        @javax.annotation.concurrent.GuardedBy("mLock")
        public android.net.wifi.WifiManager e;

        public i(android.content.Context context) {
            this.b = new java.lang.Object();
            this.a = context;
        }

        @Lw.q({"mWifiManager"})
        @javax.annotation.concurrent.GuardedBy("mLock")
        public final android.net.wifi.WifiInfo a() {
            try {
                try {
                    return this.e.getConnectionInfo();
                } catch (java.lang.NullPointerException unused) {
                    return null;
                }
            } catch (java.lang.NullPointerException unused2) {
                return this.e.getConnectionInfo();
            }
        }

        public java.lang.String b() {
            synchronized (this.b) {
                try {
                    if (!c()) {
                        return org.chromium.net.AndroidNetworkLibrary.getWifiSSID();
                    }
                    android.net.wifi.WifiInfo wifiInfoA = a();
                    if (wifiInfoA == null) {
                        return "";
                    }
                    return wifiInfoA.getSSID();
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }

        @Lw.h({"mWifiManager"})
        @javax.annotation.concurrent.GuardedBy("mLock")
        @android.annotation.SuppressLint({"WifiManagerPotentialLeak"})
        public final boolean c() {
            if (this.c) {
                return this.d;
            }
            boolean z = this.a.getPackageManager().checkPermission("android.permission.ACCESS_WIFI_STATE", this.a.getPackageName()) == 0;
            this.d = z;
            this.e = z ? (android.net.wifi.WifiManager) this.a.getSystemService("wifi") : null;
            this.c = true;
            return this.d;
        }

        @i.n0
        public i() {
            this.b = new java.lang.Object();
            this.a = null;
        }
    }
}
