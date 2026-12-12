package org.chromium.base;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h implements org.chromium.base.JniCallbackImpl.a {
    public static Mw.f a;

    public static org.chromium.base.JniCallbackImpl.a c() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.base.h() : (org.chromium.base.JniCallbackImpl.a) obj;
    }

    public static void d(org.chromium.base.JniCallbackImpl.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.base.JniCallbackImpl.a
    public void a(boolean isRepeating, long callbackPtr) {
        Mw.c.W(isRepeating, callbackPtr);
    }

    @Override // org.chromium.base.JniCallbackImpl.a
    public void b(boolean isRepeating, long callbackPtr, java.lang.Object result) {
        Mw.c.X(isRepeating, callbackPtr, result);
    }
}
