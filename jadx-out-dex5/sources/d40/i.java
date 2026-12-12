package d40;

@java.lang.Deprecated
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i extends d40.l implements d40.g {
    public final d40.InterfaceC0687c b;

    public i(d40.InterfaceC0687c interfaceC0687c) {
        super(interfaceC0687c);
        this.b = interfaceC0687c;
    }

    @Override // d40.g
    public java.net.Socket createLayeredSocket(java.net.Socket socket, java.lang.String str, int i, w40.i iVar) throws java.io.IOException {
        return this.b.createSocket(socket, str, i, true);
    }
}
