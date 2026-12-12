package org.chromium.net;

@Lw.m
@Mw.d("net")
@Lw.s("WebView embedders call this to override proxy settings")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class ProxyChangeListener {
    public static final java.lang.String g = "ProxyChangeListener";
    public static final /* synthetic */ boolean h = false;
    public final android.os.Looper a;
    public final android.os.Handler b;
    public long c;
    public org.chromium.net.ProxyChangeListener.d d;
    public android.content.BroadcastReceiver e;
    public org.chromium.net.ProxyChangeListener.a f;

    public interface a {
        void a();
    }

    public interface b {
        @Mw.i("ProxyConfigServiceAndroid::JNIDelegate")
        void a(long nativePtr);

        @Mw.i("ProxyConfigServiceAndroid::JNIDelegate")
        void b(long nativePtr, java.lang.String host, int port, java.lang.String pacUrl, java.lang.String[] exclusionList);
    }

    public static class c {
        public static final org.chromium.net.ProxyChangeListener.c e = new org.chromium.net.ProxyChangeListener.c("", 0, "", new java.lang.String[0]);
        public final java.lang.String a;
        public final int b;
        public final java.lang.String c;
        public final java.lang.String[] d;

        public c(java.lang.String host, int port, java.lang.String pacUrl, java.lang.String[] exclusionList) {
            this.a = host;
            this.b = port;
            this.c = pacUrl;
            this.d = exclusionList;
        }

        public static org.chromium.net.ProxyChangeListener.c b(android.net.ProxyInfo proxyInfo) {
            if (proxyInfo == null) {
                return null;
            }
            java.lang.String host = proxyInfo.getHost();
            android.net.Uri pacFileUrl = proxyInfo.getPacFileUrl();
            if (host == null) {
                host = "";
            }
            return new org.chromium.net.ProxyChangeListener.c(host, proxyInfo.getPort(), android.net.Uri.EMPTY.equals(pacFileUrl) ? null : pacFileUrl.toString(), proxyInfo.getExclusionList());
        }

        public java.lang.String toString() {
            return java.lang.String.format(java.util.Locale.US, "ProxyConfig [mHost=\"%s\", mPort=%d, mPacUrl=%s]", (this.a.equals("localhost") || this.a.isEmpty()) ? this.a : "<redacted>", java.lang.Integer.valueOf(this.b), this.c == null ? "null" : "\"<redacted>\"");
        }
    }

    @Lw.s("WebView embedders call this to override proxy settings")
    public class d extends android.content.BroadcastReceiver {
        public final /* synthetic */ void b(android.content.Intent intent) {
            org.chromium.net.ProxyChangeListener.this.l(org.chromium.net.ProxyChangeListener.g(intent));
        }

        @Override // android.content.BroadcastReceiver
        @Lw.s("WebView embedders call this to override proxy settings")
        public void onReceive(android.content.Context context, final android.content.Intent intent) {
            org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0("ProxyChangeListener.ProxyReceiver#onReceive");
            try {
                i50.C1028g.f("Net.ProxyChangeListener.ReflectedCall", false);
                if ("android.intent.action.PROXY_CHANGE".equals(intent.getAction())) {
                    org.chromium.net.ProxyChangeListener.this.n(new java.lang.Runnable() { // from class: org.chromium.net.k0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.b(intent);
                        }
                    });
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

        public d() {
        }
    }

    public ProxyChangeListener() {
        android.os.Looper looperMyLooper = android.os.Looper.myLooper();
        this.a = looperMyLooper;
        this.b = new android.os.Handler(looperMyLooper);
    }

    @internal.org.jni_zero.CalledByNative
    public static org.chromium.net.ProxyChangeListener create() {
        return new org.chromium.net.ProxyChangeListener();
    }

    public static org.chromium.net.ProxyChangeListener.c g(android.content.Intent intent) {
        org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0("ProxyChangeListener#extractNewProxy");
        try {
            android.os.Bundle extras = intent.getExtras();
            if (extras == null) {
                if (traceEventA0 == null) {
                    return null;
                }
                traceEventA0.close();
                return null;
            }
            org.chromium.net.ProxyChangeListener.c cVarB = org.chromium.net.ProxyChangeListener.c.b((android.net.ProxyInfo) extras.get("android.intent.extra.PROXY_INFO"));
            if (traceEventA0 != null) {
                traceEventA0.close();
            }
            return cVarB;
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
    public static java.lang.String getProperty(java.lang.String property) {
        return java.lang.System.getProperty(property);
    }

    public final void f() {
        if (Kw.a.a && !k()) {
            throw new java.lang.IllegalStateException("Must be called on ProxyChangeListener thread.");
        }
    }

    @i.Y(23)
    public final org.chromium.net.ProxyChangeListener.c h(android.content.Intent intent) {
        org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0("ProxyChangeListener#getProxyConfig");
        try {
            org.chromium.net.ProxyChangeListener.c cVarB = org.chromium.net.ProxyChangeListener.c.b(((android.net.ConnectivityManager) f50.C0869I.f().getSystemService("connectivity")).getDefaultProxy());
            if (cVarB == null) {
                org.chromium.net.ProxyChangeListener.c cVar = org.chromium.net.ProxyChangeListener.c.e;
                if (traceEventA0 != null) {
                    traceEventA0.close();
                }
                return cVar;
            }
            if (android.os.Build.VERSION.SDK_INT < 29 || !cVarB.a.equals("localhost") || cVarB.b != -1) {
                if (traceEventA0 != null) {
                    traceEventA0.close();
                }
                return cVarB;
            }
            org.chromium.net.ProxyChangeListener.c cVarG = g(intent);
            f50.C0909l0.v(g, "configFromConnectivityManager = %s, configFromIntent = %s", cVarB, cVarG);
            if (cVarG == null) {
                if (traceEventA0 == null) {
                    return null;
                }
                traceEventA0.close();
                return null;
            }
            org.chromium.net.ProxyChangeListener.c cVar2 = new org.chromium.net.ProxyChangeListener.c(cVarG.a, cVarG.b, cVarB.c, cVarB.d);
            if (traceEventA0 != null) {
                traceEventA0.close();
            }
            return cVar2;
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

    public final /* synthetic */ void i(org.chromium.net.ProxyChangeListener.a aVar) {
        this.f = aVar;
    }

    public final /* synthetic */ void j(android.content.Intent intent) {
        l(h(intent));
    }

    public final boolean k() {
        return this.a == android.os.Looper.myLooper();
    }

    public final void l(org.chromium.net.ProxyChangeListener.c cfg) {
        org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0("ProxyChangeListener#proxySettingsChanged");
        try {
            f();
            org.chromium.net.ProxyChangeListener.a aVar = this.f;
            if (aVar != null) {
                aVar.a();
            }
            if (this.c == 0) {
                if (traceEventA0 != null) {
                    traceEventA0.close();
                }
            } else {
                if (cfg != null) {
                    org.chromium.net.m0.c().b(this.c, cfg.a, cfg.b, cfg.c, cfg.d);
                } else {
                    org.chromium.net.m0.c().a(this.c);
                }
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

    public final void m() {
        f();
        android.content.IntentFilter intentFilter = new android.content.IntentFilter();
        intentFilter.addAction("android.intent.action.PROXY_CHANGE");
        this.d = new org.chromium.net.ProxyChangeListener.d();
        if (!f50.C0869I.m()) {
            f50.C0869I.q(f50.C0869I.f(), this.d, new android.content.IntentFilter());
        }
        this.e = new org.chromium.net.C1294h0(this);
        f50.C0869I.s(f50.C0869I.f(), this.e, intentFilter);
    }

    public final void n(java.lang.Runnable r) {
        if (k()) {
            r.run();
        } else {
            this.b.post(r);
        }
    }

    public void o(org.chromium.net.ProxyChangeListener.a delegate) {
        final org.chromium.net.ProxyChangeListener.a aVar = this.f;
        this.f = delegate;
        f50.N0.h(new java.lang.Runnable() { // from class: org.chromium.net.j0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i(aVar);
            }
        });
    }

    public final void p() {
        f();
        f50.C0869I.f().unregisterReceiver(this.d);
        if (this.e != null) {
            f50.C0869I.f().unregisterReceiver(this.e);
        }
        this.d = null;
        this.e = null;
    }

    @i.Y(23)
    public void q(final android.content.Intent intent) {
        n(new java.lang.Runnable() { // from class: org.chromium.net.i0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.j(intent);
            }
        });
    }

    @internal.org.jni_zero.CalledByNative
    public void start(long nativePtr) {
        org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0("ProxyChangeListener.start");
        try {
            f();
            this.c = nativePtr;
            m();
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

    @internal.org.jni_zero.CalledByNative
    public void stop() {
        f();
        this.c = 0L;
        p();
    }
}
