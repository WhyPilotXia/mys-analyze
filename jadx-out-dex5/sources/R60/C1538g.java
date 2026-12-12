package r60;

/* renamed from: r60.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1538g implements r60.InterfaceC1533b {
    @Override // r60.InterfaceC1533b
    public r60.InterfaceC1532a a(java.net.URL url, java.net.Proxy proxy) throws java.io.IOException {
        return new r60.C1537f(url, proxy);
    }

    @Override // r60.InterfaceC1533b
    public r60.InterfaceC1532a b(java.net.URL url) throws java.io.IOException {
        return new r60.C1537f(url);
    }
}
