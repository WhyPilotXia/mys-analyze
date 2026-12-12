package v50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class F1 extends org.chromium.net.o0 {
    public final int l;
    public final int m;
    public final v50.D1 n;

    @java.lang.Deprecated
    public F1(java.lang.String message, int errorCode, int netErrorCode, int quicDetailedErrorCode) {
        this(message, errorCode, netErrorCode, quicDetailedErrorCode, 0);
    }

    @Override // org.chromium.net.Z
    public int a() {
        return this.n.a();
    }

    @Override // org.chromium.net.Z
    public int b() {
        return this.n.b();
    }

    @Override // org.chromium.net.Z
    public boolean c() {
        return this.n.c();
    }

    @Override // org.chromium.net.o0
    public int d() {
        return this.m;
    }

    @Override // org.chromium.net.o0
    public int e() {
        return this.l;
    }

    @Override // java.lang.Throwable
    public java.lang.String getMessage() {
        return this.n.getMessage() + ", QuicDetailedErrorCode=" + this.l + ", Source=" + this.m;
    }

    public F1(java.lang.String message, int errorCode, int netErrorCode, int quicDetailedErrorCode, int source) {
        super(message, null);
        this.n = new v50.D1(message, errorCode, netErrorCode);
        this.l = quicDetailedErrorCode;
        this.m = source;
    }
}
