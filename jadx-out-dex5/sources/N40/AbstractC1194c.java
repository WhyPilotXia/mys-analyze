package n40;

@Q30.d
/* renamed from: n40.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1194c implements T30.j {

    @Q30.a("this")
    private T30.d backoffManager;

    @Q30.a("this")
    private a40.InterfaceC0495c connManager;

    @Q30.a("this")
    private T30.g connectionBackoffStrategy;

    @Q30.a("this")
    private T30.h cookieStore;

    @Q30.a("this")
    private T30.i credsProvider;

    @Q30.a("this")
    private w40.i defaultParams;

    @Q30.a("this")
    private a40.InterfaceC0500h keepAliveStrategy;
    private final N30.a log = N30.i.q(getClass());

    @Q30.a("this")
    private y40.C1886b mutableProcessor;

    @Q30.a("this")
    private y40.q protocolProcessor;

    @Q30.a("this")
    private T30.c proxyAuthStrategy;

    @Q30.a("this")
    private T30.p redirectStrategy;

    @Q30.a("this")
    private y40.C1894j requestExec;

    @Q30.a("this")
    private T30.k retryHandler;

    @Q30.a("this")
    private P30.InterfaceC0302b reuseStrategy;

    @Q30.a("this")
    private c40.InterfaceC0549d routePlanner;

    @Q30.a("this")
    private R30.f supportedAuthSchemes;

    @Q30.a("this")
    private g40.C0968j supportedCookieSpecs;

    @Q30.a("this")
    private T30.c targetAuthStrategy;

    @Q30.a("this")
    private T30.t userTokenHandler;

    public AbstractC1194c(a40.InterfaceC0495c interfaceC0495c, w40.i iVar) {
        this.defaultParams = iVar;
        this.connManager = interfaceC0495c;
    }

    public static P30.q a(V30.l lVar) throws java.lang.NumberFormatException, T30.f {
        java.net.URI uriK = lVar.k();
        if (!uriK.isAbsolute()) {
            return null;
        }
        P30.q qVarB = Y30.h.b(uriK);
        if (qVarB != null) {
            return qVarB;
        }
        throw new T30.f("URI does not specify a valid host name: " + uriK);
    }

    public synchronized void addRequestInterceptor(P30.v vVar) {
        getHttpProcessor().o(vVar);
        this.protocolProcessor = null;
    }

    public synchronized void addResponseInterceptor(P30.y yVar) {
        getHttpProcessor().q(yVar);
        this.protocolProcessor = null;
    }

    public final synchronized y40.InterfaceC1893i b() {
        try {
            if (this.protocolProcessor == null) {
                y40.C1886b httpProcessor = getHttpProcessor();
                int iC = httpProcessor.c();
                P30.v[] vVarArr = new P30.v[iC];
                for (int i = 0; i < iC; i++) {
                    vVarArr[i] = httpProcessor.m(i);
                }
                int iD = httpProcessor.d();
                P30.y[] yVarArr = new P30.y[iD];
                for (int i2 = 0; i2 < iD; i2++) {
                    yVarArr[i2] = httpProcessor.k(i2);
                }
                this.protocolProcessor = new y40.q(vVarArr, yVarArr);
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.protocolProcessor;
    }

    public synchronized void clearRequestInterceptors() {
        getHttpProcessor().j();
        this.protocolProcessor = null;
    }

    public synchronized void clearResponseInterceptors() {
        getHttpProcessor().l();
        this.protocolProcessor = null;
    }

    public R30.f createAuthSchemeRegistry() {
        R30.f fVar = new R30.f();
        fVar.c(W30.b.c, new m40.C1127c());
        fVar.c(W30.b.b, new m40.C1129e());
        fVar.c(W30.b.a, new m40.n());
        fVar.c(W30.b.d, new m40.s());
        fVar.c(W30.b.e, new m40.C1133i());
        return fVar;
    }

    public a40.InterfaceC0495c createClientConnectionManager() {
        a40.InterfaceC0496d interfaceC0496d;
        d40.j jVarA = o40.t.a();
        w40.i params = getParams();
        java.lang.String str = (java.lang.String) params.a(W30.c.d);
        if (str != null) {
            try {
                interfaceC0496d = (a40.InterfaceC0496d) java.lang.Class.forName(str).newInstance();
            } catch (java.lang.ClassNotFoundException unused) {
                throw new java.lang.IllegalStateException("Invalid class name: " + str);
            } catch (java.lang.IllegalAccessException e) {
                throw new java.lang.IllegalAccessError(e.getMessage());
            } catch (java.lang.InstantiationException e2) {
                throw new java.lang.InstantiationError(e2.getMessage());
            }
        } else {
            interfaceC0496d = null;
        }
        return interfaceC0496d != null ? interfaceC0496d.a(params, jVarA) : new o40.C1234d(jVarA);
    }

    @java.lang.Deprecated
    public T30.q createClientRequestDirector(y40.C1894j c1894j, a40.InterfaceC0495c interfaceC0495c, P30.InterfaceC0302b interfaceC0302b, a40.InterfaceC0500h interfaceC0500h, c40.InterfaceC0549d interfaceC0549d, y40.InterfaceC1893i interfaceC1893i, T30.k kVar, T30.o oVar, T30.b bVar, T30.b bVar2, T30.t tVar, w40.i iVar) {
        return new n40.w(c1894j, interfaceC0495c, interfaceC0302b, interfaceC0500h, interfaceC0549d, interfaceC1893i, kVar, oVar, bVar, bVar2, tVar, iVar);
    }

    public a40.InterfaceC0500h createConnectionKeepAliveStrategy() {
        return new n40.p();
    }

    public P30.InterfaceC0302b createConnectionReuseStrategy() {
        return new l40.C1104c();
    }

    public g40.C0968j createCookieSpecRegistry() {
        g40.C0968j c0968j = new g40.C0968j();
        c0968j.d(W30.e.e, new q40.l());
        c0968j.d(W30.e.a, new q40.n());
        c0968j.d(W30.e.b, new q40.x());
        c0968j.d(W30.e.c, new q40.C1446C());
        c0968j.d(W30.e.d, new q40.J());
        c0968j.d(W30.e.f, new q40.t());
        return c0968j;
    }

    public T30.h createCookieStore() {
        return new n40.C1199h();
    }

    public T30.i createCredentialsProvider() {
        return new n40.C1200i();
    }

    public y40.InterfaceC1890f createHttpContext() {
        y40.C1885a c1885a = new y40.C1885a();
        c1885a.a(X30.a.a, getConnectionManager().m());
        c1885a.a(X30.a.f, getAuthSchemes());
        c1885a.a(X30.a.b, getCookieSpecs());
        c1885a.a(X30.a.e, getCookieStore());
        c1885a.a(X30.a.g, getCredentialsProvider());
        return c1885a;
    }

    public abstract w40.i createHttpParams();

    public abstract y40.C1886b createHttpProcessor();

    public T30.k createHttpRequestRetryHandler() {
        return new n40.r();
    }

    public c40.InterfaceC0549d createHttpRoutePlanner() {
        return new o40.C1239i(getConnectionManager().m());
    }

    @java.lang.Deprecated
    public T30.b createProxyAuthenticationHandler() {
        return new n40.s();
    }

    public T30.c createProxyAuthenticationStrategy() {
        return new n40.C1188E();
    }

    @java.lang.Deprecated
    public T30.o createRedirectHandler() {
        return new n40.t();
    }

    public y40.C1894j createRequestExecutor() {
        return new y40.C1894j();
    }

    @java.lang.Deprecated
    public T30.b createTargetAuthenticationHandler() {
        return new n40.y();
    }

    public T30.c createTargetAuthenticationStrategy() {
        return new n40.M();
    }

    public T30.t createUserTokenHandler() {
        return new n40.z();
    }

    public w40.i determineParams(P30.t tVar) {
        return new n40.C1202k(null, getParams(), tVar.getParams(), null);
    }

    @Override // T30.j
    public final P30.w execute(V30.l lVar) throws java.io.IOException {
        return execute(lVar, (y40.InterfaceC1890f) null);
    }

    public final synchronized R30.f getAuthSchemes() {
        try {
            if (this.supportedAuthSchemes == null) {
                this.supportedAuthSchemes = createAuthSchemeRegistry();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.supportedAuthSchemes;
    }

    public final synchronized T30.d getBackoffManager() {
        return this.backoffManager;
    }

    public final synchronized T30.g getConnectionBackoffStrategy() {
        return this.connectionBackoffStrategy;
    }

    public final synchronized a40.InterfaceC0500h getConnectionKeepAliveStrategy() {
        try {
            if (this.keepAliveStrategy == null) {
                this.keepAliveStrategy = createConnectionKeepAliveStrategy();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.keepAliveStrategy;
    }

    @Override // T30.j
    public final synchronized a40.InterfaceC0495c getConnectionManager() {
        try {
            if (this.connManager == null) {
                this.connManager = createClientConnectionManager();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.connManager;
    }

    public final synchronized P30.InterfaceC0302b getConnectionReuseStrategy() {
        try {
            if (this.reuseStrategy == null) {
                this.reuseStrategy = createConnectionReuseStrategy();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.reuseStrategy;
    }

    public final synchronized g40.C0968j getCookieSpecs() {
        try {
            if (this.supportedCookieSpecs == null) {
                this.supportedCookieSpecs = createCookieSpecRegistry();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.supportedCookieSpecs;
    }

    public final synchronized T30.h getCookieStore() {
        try {
            if (this.cookieStore == null) {
                this.cookieStore = createCookieStore();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.cookieStore;
    }

    public final synchronized T30.i getCredentialsProvider() {
        try {
            if (this.credsProvider == null) {
                this.credsProvider = createCredentialsProvider();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.credsProvider;
    }

    public final synchronized y40.C1886b getHttpProcessor() {
        try {
            if (this.mutableProcessor == null) {
                this.mutableProcessor = createHttpProcessor();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.mutableProcessor;
    }

    public final synchronized T30.k getHttpRequestRetryHandler() {
        try {
            if (this.retryHandler == null) {
                this.retryHandler = createHttpRequestRetryHandler();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.retryHandler;
    }

    @Override // T30.j
    public final synchronized w40.i getParams() {
        try {
            if (this.defaultParams == null) {
                this.defaultParams = createHttpParams();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.defaultParams;
    }

    @java.lang.Deprecated
    public final synchronized T30.b getProxyAuthenticationHandler() {
        return createProxyAuthenticationHandler();
    }

    public final synchronized T30.c getProxyAuthenticationStrategy() {
        try {
            if (this.proxyAuthStrategy == null) {
                this.proxyAuthStrategy = createProxyAuthenticationStrategy();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.proxyAuthStrategy;
    }

    @java.lang.Deprecated
    public final synchronized T30.o getRedirectHandler() {
        return createRedirectHandler();
    }

    public final synchronized T30.p getRedirectStrategy() {
        try {
            if (this.redirectStrategy == null) {
                this.redirectStrategy = new n40.u();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.redirectStrategy;
    }

    public final synchronized y40.C1894j getRequestExecutor() {
        try {
            if (this.requestExec == null) {
                this.requestExec = createRequestExecutor();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.requestExec;
    }

    public synchronized P30.v getRequestInterceptor(int i) {
        return getHttpProcessor().m(i);
    }

    public synchronized int getRequestInterceptorCount() {
        return getHttpProcessor().c();
    }

    public synchronized P30.y getResponseInterceptor(int i) {
        return getHttpProcessor().k(i);
    }

    public synchronized int getResponseInterceptorCount() {
        return getHttpProcessor().d();
    }

    public final synchronized c40.InterfaceC0549d getRoutePlanner() {
        try {
            if (this.routePlanner == null) {
                this.routePlanner = createHttpRoutePlanner();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.routePlanner;
    }

    @java.lang.Deprecated
    public final synchronized T30.b getTargetAuthenticationHandler() {
        return createTargetAuthenticationHandler();
    }

    public final synchronized T30.c getTargetAuthenticationStrategy() {
        try {
            if (this.targetAuthStrategy == null) {
                this.targetAuthStrategy = createTargetAuthenticationStrategy();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.targetAuthStrategy;
    }

    public final synchronized T30.t getUserTokenHandler() {
        try {
            if (this.userTokenHandler == null) {
                this.userTokenHandler = createUserTokenHandler();
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.userTokenHandler;
    }

    public synchronized void removeRequestInterceptorByClass(java.lang.Class<? extends P30.v> cls) {
        getHttpProcessor().f(cls);
        this.protocolProcessor = null;
    }

    public synchronized void removeResponseInterceptorByClass(java.lang.Class<? extends P30.y> cls) {
        getHttpProcessor().b(cls);
        this.protocolProcessor = null;
    }

    public synchronized void setAuthSchemes(R30.f fVar) {
        this.supportedAuthSchemes = fVar;
    }

    public synchronized void setBackoffManager(T30.d dVar) {
        this.backoffManager = dVar;
    }

    public synchronized void setConnectionBackoffStrategy(T30.g gVar) {
        this.connectionBackoffStrategy = gVar;
    }

    public synchronized void setCookieSpecs(g40.C0968j c0968j) {
        this.supportedCookieSpecs = c0968j;
    }

    public synchronized void setCookieStore(T30.h hVar) {
        this.cookieStore = hVar;
    }

    public synchronized void setCredentialsProvider(T30.i iVar) {
        this.credsProvider = iVar;
    }

    public synchronized void setHttpRequestRetryHandler(T30.k kVar) {
        this.retryHandler = kVar;
    }

    public synchronized void setKeepAliveStrategy(a40.InterfaceC0500h interfaceC0500h) {
        this.keepAliveStrategy = interfaceC0500h;
    }

    public synchronized void setParams(w40.i iVar) {
        this.defaultParams = iVar;
    }

    @java.lang.Deprecated
    public synchronized void setProxyAuthenticationHandler(T30.b bVar) {
        this.proxyAuthStrategy = new n40.C1195d(bVar);
    }

    public synchronized void setProxyAuthenticationStrategy(T30.c cVar) {
        this.proxyAuthStrategy = cVar;
    }

    @java.lang.Deprecated
    public synchronized void setRedirectHandler(T30.o oVar) {
        this.redirectStrategy = new n40.v(oVar);
    }

    public synchronized void setRedirectStrategy(T30.p pVar) {
        this.redirectStrategy = pVar;
    }

    public synchronized void setReuseStrategy(P30.InterfaceC0302b interfaceC0302b) {
        this.reuseStrategy = interfaceC0302b;
    }

    public synchronized void setRoutePlanner(c40.InterfaceC0549d interfaceC0549d) {
        this.routePlanner = interfaceC0549d;
    }

    @java.lang.Deprecated
    public synchronized void setTargetAuthenticationHandler(T30.b bVar) {
        this.targetAuthStrategy = new n40.C1195d(bVar);
    }

    public synchronized void setTargetAuthenticationStrategy(T30.c cVar) {
        this.targetAuthStrategy = cVar;
    }

    public synchronized void setUserTokenHandler(T30.t tVar) {
        this.userTokenHandler = tVar;
    }

    @java.lang.Deprecated
    public T30.q createClientRequestDirector(y40.C1894j c1894j, a40.InterfaceC0495c interfaceC0495c, P30.InterfaceC0302b interfaceC0302b, a40.InterfaceC0500h interfaceC0500h, c40.InterfaceC0549d interfaceC0549d, y40.InterfaceC1893i interfaceC1893i, T30.k kVar, T30.p pVar, T30.b bVar, T30.b bVar2, T30.t tVar, w40.i iVar) {
        return new n40.w(this.log, c1894j, interfaceC0495c, interfaceC0302b, interfaceC0500h, interfaceC0549d, interfaceC1893i, kVar, pVar, bVar, bVar2, tVar, iVar);
    }

    @Override // T30.j
    public final P30.w execute(V30.l lVar, y40.InterfaceC1890f interfaceC1890f) throws java.io.IOException {
        if (lVar != null) {
            return execute(a(lVar), lVar, interfaceC1890f);
        }
        throw new java.lang.IllegalArgumentException("Request must not be null.");
    }

    public T30.q createClientRequestDirector(y40.C1894j c1894j, a40.InterfaceC0495c interfaceC0495c, P30.InterfaceC0302b interfaceC0302b, a40.InterfaceC0500h interfaceC0500h, c40.InterfaceC0549d interfaceC0549d, y40.InterfaceC1893i interfaceC1893i, T30.k kVar, T30.p pVar, T30.c cVar, T30.c cVar2, T30.t tVar, w40.i iVar) {
        return new n40.w(this.log, c1894j, interfaceC0495c, interfaceC0302b, interfaceC0500h, interfaceC0549d, interfaceC1893i, kVar, pVar, cVar, cVar2, tVar, iVar);
    }

    public synchronized void addRequestInterceptor(P30.v vVar, int i) {
        getHttpProcessor().p(vVar, i);
        this.protocolProcessor = null;
    }

    public synchronized void addResponseInterceptor(P30.y yVar, int i) {
        getHttpProcessor().r(yVar, i);
        this.protocolProcessor = null;
    }

    @Override // T30.j
    public final P30.w execute(P30.q qVar, P30.t tVar) throws java.io.IOException {
        return execute(qVar, tVar, (y40.InterfaceC1890f) null);
    }

    @Override // T30.j
    public final P30.w execute(P30.q qVar, P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        y40.InterfaceC1890f c1887c;
        T30.q qVarCreateClientRequestDirector;
        c40.InterfaceC0549d routePlanner;
        T30.g connectionBackoffStrategy;
        T30.d backoffManager;
        if (tVar != null) {
            synchronized (this) {
                y40.InterfaceC1890f interfaceC1890fCreateHttpContext = createHttpContext();
                c1887c = interfaceC1890f == null ? interfaceC1890fCreateHttpContext : new y40.C1887c(interfaceC1890f, interfaceC1890fCreateHttpContext);
                qVarCreateClientRequestDirector = createClientRequestDirector(getRequestExecutor(), getConnectionManager(), getConnectionReuseStrategy(), getConnectionKeepAliveStrategy(), getRoutePlanner(), b(), getHttpRequestRetryHandler(), getRedirectStrategy(), getTargetAuthenticationStrategy(), getProxyAuthenticationStrategy(), getUserTokenHandler(), determineParams(tVar));
                routePlanner = getRoutePlanner();
                connectionBackoffStrategy = getConnectionBackoffStrategy();
                backoffManager = getBackoffManager();
            }
            try {
                if (connectionBackoffStrategy != null && backoffManager != null) {
                    c40.C0547b c0547bA = routePlanner.a(qVar != null ? qVar : (P30.q) determineParams(tVar).a(W30.c.m), tVar, c1887c);
                    try {
                        P30.w wVarExecute = qVarCreateClientRequestDirector.execute(qVar, tVar, c1887c);
                        if (connectionBackoffStrategy.b(wVarExecute)) {
                            backoffManager.a(c0547bA);
                        } else {
                            backoffManager.b(c0547bA);
                        }
                        return wVarExecute;
                    } catch (java.lang.RuntimeException e) {
                        if (connectionBackoffStrategy.a(e)) {
                            backoffManager.a(c0547bA);
                            throw e;
                        }
                        throw e;
                    } catch (java.lang.Exception e2) {
                        if (connectionBackoffStrategy.a(e2)) {
                            backoffManager.a(c0547bA);
                        }
                        if (!(e2 instanceof P30.C0315o)) {
                            if (e2 instanceof java.io.IOException) {
                                throw ((java.io.IOException) e2);
                            }
                            throw new java.lang.reflect.UndeclaredThrowableException(e2);
                        }
                        throw ((P30.C0315o) e2);
                    }
                }
                return qVarCreateClientRequestDirector.execute(qVar, tVar, c1887c);
            } catch (P30.C0315o e3) {
                throw new T30.f(e3);
            }
        }
        throw new java.lang.IllegalArgumentException("Request must not be null.");
    }

    @Override // T30.j
    public <T> T execute(V30.l lVar, T30.r<? extends T> rVar) throws java.io.IOException {
        return (T) execute(lVar, rVar, (y40.InterfaceC1890f) null);
    }

    @Override // T30.j
    public <T> T execute(V30.l lVar, T30.r<? extends T> rVar, y40.InterfaceC1890f interfaceC1890f) throws java.io.IOException {
        return (T) execute(a(lVar), lVar, rVar, interfaceC1890f);
    }

    @Override // T30.j
    public <T> T execute(P30.q qVar, P30.t tVar, T30.r<? extends T> rVar) throws java.io.IOException {
        return (T) execute(qVar, tVar, rVar, null);
    }

    @Override // T30.j
    public <T> T execute(P30.q qVar, P30.t tVar, T30.r<? extends T> rVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        if (rVar != null) {
            P30.w wVarExecute = execute(qVar, tVar, interfaceC1890f);
            try {
                T tA = rVar.a(wVarExecute);
                z40.d.a(wVarExecute.c());
                return tA;
            } catch (java.lang.Exception e) {
                try {
                    z40.d.a(wVarExecute.c());
                } catch (java.lang.Exception e2) {
                    this.log.l("Error consuming content after an exception.", e2);
                }
                if (!(e instanceof java.lang.RuntimeException)) {
                    if (e instanceof java.io.IOException) {
                        throw ((java.io.IOException) e);
                    }
                    throw new java.lang.reflect.UndeclaredThrowableException(e);
                }
                throw ((java.lang.RuntimeException) e);
            }
        }
        throw new java.lang.IllegalArgumentException("Response handler must not be null.");
    }
}
