package o40;

@Q30.d
/* renamed from: o40.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1237g implements a40.InterfaceC0497e {
    public final N30.a a = N30.i.q(getClass());
    public final d40.j b;
    public final a40.InterfaceC0503k c;

    public C1237g(d40.j jVar) {
        if (jVar == null) {
            throw new java.lang.IllegalArgumentException("Scheme registry amy not be null");
        }
        this.b = jVar;
        this.c = new o40.v();
    }

    @Override // a40.InterfaceC0497e
    public a40.s a() {
        return new o40.C1236f();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c9 A[SYNTHETIC] */
    @Override // a40.InterfaceC0497e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(a40.s sVar, P30.q qVar, java.net.InetAddress inetAddress, y40.InterfaceC1890f interfaceC1890f, w40.i iVar) throws java.io.IOException {
        y40.InterfaceC1890f interfaceC1890f2;
        if (sVar == null) {
            throw new java.lang.IllegalArgumentException("Connection may not be null");
        }
        if (qVar == null) {
            throw new java.lang.IllegalArgumentException("Target host may not be null");
        }
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("Parameters may not be null");
        }
        if (sVar.isOpen()) {
            throw new java.lang.IllegalStateException("Connection must not be open");
        }
        d40.f fVarC = this.b.c(qVar.c());
        d40.k kVarC = fVarC.c();
        java.net.InetAddress[] inetAddressArrE = e(qVar.a());
        int iF = fVarC.f(qVar.b());
        int i = 0;
        int i2 = 0;
        while (i2 < inetAddressArrE.length) {
            java.net.InetAddress inetAddress2 = inetAddressArrE[i2];
            int i3 = i2 != inetAddressArrE.length - 1 ? i : 1;
            java.net.Socket socketCreateSocket = kVarC.createSocket(iVar);
            sVar.V0(socketCreateSocket, qVar);
            a40.C0507o c0507o = new a40.C0507o(qVar, inetAddress2, iF);
            java.net.InetSocketAddress inetSocketAddress = inetAddress != null ? new java.net.InetSocketAddress(inetAddress, i) : null;
            if (this.a.f()) {
                this.a.o("Connecting to " + c0507o);
            }
            try {
                java.net.Socket socketConnectSocket = kVarC.connectSocket(socketCreateSocket, c0507o, inetSocketAddress, iVar);
                if (socketCreateSocket != socketConnectSocket) {
                    sVar.V0(socketConnectSocket, qVar);
                    interfaceC1890f2 = interfaceC1890f;
                    socketCreateSocket = socketConnectSocket;
                } else {
                    interfaceC1890f2 = interfaceC1890f;
                }
                try {
                    d(socketCreateSocket, interfaceC1890f2, iVar);
                    sVar.K0(kVarC.isSecure(socketCreateSocket), iVar);
                    return;
                } catch (a40.C0499g e) {
                    e = e;
                    if (i3 != 0) {
                        throw e;
                    }
                    if (!this.a.f()) {
                        this.a.o("Connect to " + c0507o + " timed out. Connection will be retried using another IP address");
                    }
                    i2++;
                    i = 0;
                } catch (java.net.ConnectException e2) {
                    e = e2;
                    if (i3 != 0) {
                        throw new a40.C0506n(qVar, e);
                    }
                    if (!this.a.f()) {
                    }
                    i2++;
                    i = 0;
                }
            } catch (a40.C0499g e3) {
                e = e3;
            } catch (java.net.ConnectException e4) {
                e = e4;
            }
        }
    }

    @Override // a40.InterfaceC0497e
    public void c(a40.s sVar, P30.q qVar, y40.InterfaceC1890f interfaceC1890f, w40.i iVar) throws java.io.IOException {
        if (sVar == null) {
            throw new java.lang.IllegalArgumentException("Connection may not be null");
        }
        if (qVar == null) {
            throw new java.lang.IllegalArgumentException("Target host may not be null");
        }
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("Parameters may not be null");
        }
        if (!sVar.isOpen()) {
            throw new java.lang.IllegalStateException("Connection must be open");
        }
        d40.f fVarC = this.b.c(qVar.c());
        if (!(fVarC.c() instanceof d40.g)) {
            throw new java.lang.IllegalArgumentException("Target scheme (" + fVarC.b() + ") must have layered socket factory.");
        }
        d40.g gVar = (d40.g) fVarC.c();
        try {
            java.net.Socket socketCreateLayeredSocket = gVar.createLayeredSocket(sVar.H0(), qVar.a(), fVarC.f(qVar.b()), iVar);
            d(socketCreateLayeredSocket, interfaceC1890f, iVar);
            sVar.G1(socketCreateLayeredSocket, qVar, gVar.isSecure(socketCreateLayeredSocket), iVar);
        } catch (java.net.ConnectException e) {
            throw new a40.C0506n(qVar, e);
        }
    }

    public void d(java.net.Socket socket, y40.InterfaceC1890f interfaceC1890f, w40.i iVar) throws java.io.IOException {
        socket.setTcpNoDelay(w40.h.g(iVar));
        socket.setSoTimeout(w40.h.e(iVar));
        int iB = w40.h.b(iVar);
        if (iB >= 0) {
            socket.setSoLinger(iB > 0, iB);
        }
    }

    public java.net.InetAddress[] e(java.lang.String str) throws java.net.UnknownHostException {
        return this.c.resolve(str);
    }

    public C1237g(d40.j jVar, a40.InterfaceC0503k interfaceC0503k) {
        if (jVar == null) {
            throw new java.lang.IllegalArgumentException("Scheme registry may not be null");
        }
        if (interfaceC0503k != null) {
            this.b = jVar;
            this.c = interfaceC0503k;
            return;
        }
        throw new java.lang.IllegalArgumentException("DNS resolver may not be null");
    }
}
