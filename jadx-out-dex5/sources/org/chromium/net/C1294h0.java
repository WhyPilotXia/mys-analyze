package org.chromium.net;

@Lw.m
/* renamed from: org.chromium.net.h0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1294h0 extends android.content.BroadcastReceiver {
    public final org.chromium.net.ProxyChangeListener a;

    public C1294h0(org.chromium.net.ProxyChangeListener listener) {
        this.a = listener;
    }

    @Override // android.content.BroadcastReceiver
    @i.Y(23)
    public void onReceive(android.content.Context context, final android.content.Intent intent) {
        org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0("ProxyBroadcastReceiver#onReceive");
        try {
            if ("android.intent.action.PROXY_CHANGE".equals(intent.getAction())) {
                this.a.q(intent);
            }
            if (traceEventA0 != null) {
                traceEventA0.close();
            }
        } catch (java.lang.Throwable th) {
            if (traceEventA0 != null) {
                try {
                    traceEventA0.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
