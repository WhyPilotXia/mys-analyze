package a40;

/* renamed from: a40.o, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0507o extends java.net.InetSocketAddress {
    public static final long b = -6650701828361907957L;
    public final P30.q a;

    public C0507o(P30.q qVar, java.net.InetAddress inetAddress, int i) {
        super(inetAddress, i);
        if (qVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP host may not be null");
        }
        this.a = qVar;
    }

    public P30.q a() {
        return this.a;
    }

    @Override // java.net.InetSocketAddress
    public java.lang.String toString() {
        return this.a.a() + ":" + getPort();
    }
}
