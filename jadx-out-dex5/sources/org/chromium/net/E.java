package org.chromium.net;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class E implements org.chromium.net.HttpNegotiateAuthenticator.c {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static org.chromium.net.HttpNegotiateAuthenticator.c b() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.net.E() : (org.chromium.net.HttpNegotiateAuthenticator.c) obj;
    }

    public static void c(org.chromium.net.HttpNegotiateAuthenticator.c impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.net.HttpNegotiateAuthenticator.c
    public void a(long nativeJavaNegotiateResultWrapper, int status, java.lang.String authToken) {
        Mw.c.Z0(nativeJavaNegotiateResultWrapper, status, authToken);
    }
}
