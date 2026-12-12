package o40;

@Q30.d
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class t {
    public static d40.j a() {
        d40.j jVar = new d40.j();
        jVar.e(new d40.f("http", 80, d40.e.a()));
        jVar.e(new d40.f("https", 443, org.apache.http.conn.ssl.SSLSocketFactory.getSocketFactory()));
        return jVar;
    }

    public static d40.j b() {
        d40.j jVar = new d40.j();
        jVar.e(new d40.f("http", 80, d40.e.a()));
        jVar.e(new d40.f("https", 443, org.apache.http.conn.ssl.SSLSocketFactory.getSystemSocketFactory()));
        return jVar;
    }
}
