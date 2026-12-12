package o40;

/* renamed from: o40.n, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1244n implements a40.InterfaceC0503k {
    public final N30.a a = N30.i.q(o40.C1244n.class);
    public java.util.Map<java.lang.String, java.net.InetAddress[]> b = new java.util.concurrent.ConcurrentHashMap();

    public void a(java.lang.String str, java.net.InetAddress... inetAddressArr) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Host name may not be null");
        }
        if (inetAddressArr == null) {
            throw new java.lang.IllegalArgumentException("Array of IP addresses may not be null");
        }
        this.b.put(str, inetAddressArr);
    }

    @Override // a40.InterfaceC0503k
    public java.net.InetAddress[] resolve(java.lang.String str) throws java.net.UnknownHostException {
        java.net.InetAddress[] inetAddressArr = this.b.get(str);
        if (this.a.a()) {
            this.a.p("Resolving " + str + " to " + java.util.Arrays.deepToString(inetAddressArr));
        }
        if (inetAddressArr != null) {
            return inetAddressArr;
        }
        throw new java.net.UnknownHostException(str + " cannot be resolved");
    }
}
