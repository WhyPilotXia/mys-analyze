package org.chromium.net.impl;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f implements org.chromium.net.impl.CompletionOnceCallback.a {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static org.chromium.net.impl.CompletionOnceCallback.a b() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.net.impl.f() : (org.chromium.net.impl.CompletionOnceCallback.a) obj;
    }

    public static void c(org.chromium.net.impl.CompletionOnceCallback.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.net.impl.CompletionOnceCallback.a
    public void a(long nativeCompletionOnceCallbackAdapter, int result) {
        Mw.c.n1(nativeCompletionOnceCallbackAdapter, result);
    }
}
