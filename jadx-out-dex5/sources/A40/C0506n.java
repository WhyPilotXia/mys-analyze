package a40;

@Q30.b
/* renamed from: a40.n, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0506n extends java.net.ConnectException {
    public static final long b = -3194482710275220224L;
    public final P30.q a;

    public C0506n(P30.q qVar, java.net.ConnectException connectException) {
        super("Connection to " + qVar + " refused");
        this.a = qVar;
        initCause(connectException);
    }

    public P30.q a() {
        return this.a;
    }
}
