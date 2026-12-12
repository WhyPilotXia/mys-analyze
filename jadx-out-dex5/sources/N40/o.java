package n40;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class o implements T30.g {
    @Override // T30.g
    public boolean a(java.lang.Throwable th) {
        return (th instanceof java.net.SocketTimeoutException) || (th instanceof java.net.ConnectException);
    }

    @Override // T30.g
    public boolean b(P30.w wVar) {
        return wVar.r().getStatusCode() == 503;
    }
}
