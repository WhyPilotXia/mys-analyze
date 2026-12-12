package T30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface j {
    P30.w execute(P30.q qVar, P30.t tVar) throws java.io.IOException;

    P30.w execute(P30.q qVar, P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws java.io.IOException;

    P30.w execute(V30.l lVar) throws java.io.IOException;

    P30.w execute(V30.l lVar, y40.InterfaceC1890f interfaceC1890f) throws java.io.IOException;

    <T> T execute(P30.q qVar, P30.t tVar, T30.r<? extends T> rVar) throws java.io.IOException;

    <T> T execute(P30.q qVar, P30.t tVar, T30.r<? extends T> rVar, y40.InterfaceC1890f interfaceC1890f) throws java.io.IOException;

    <T> T execute(V30.l lVar, T30.r<? extends T> rVar) throws java.io.IOException;

    <T> T execute(V30.l lVar, T30.r<? extends T> rVar, y40.InterfaceC1890f interfaceC1890f) throws java.io.IOException;

    a40.InterfaceC0495c getConnectionManager();

    w40.i getParams();
}
