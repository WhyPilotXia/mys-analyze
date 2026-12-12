package X30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c implements P30.v {
    @Override // P30.v
    public void process(P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        if (tVar.l("Accept-Encoding")) {
            return;
        }
        tVar.addHeader("Accept-Encoding", "gzip,deflate");
    }
}
