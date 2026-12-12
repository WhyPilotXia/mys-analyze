package org.chromium.net;

/* renamed from: org.chromium.net.b0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1282b0 {
    public final java.util.concurrent.Executor a;

    public AbstractC1282b0(java.util.concurrent.Executor executor) {
        if (executor == null) {
            throw new java.lang.IllegalStateException("Executor must not be null");
        }
        this.a = executor;
    }

    public java.util.concurrent.Executor a() {
        return this.a;
    }

    public abstract void b(int rttMs, long whenMs, int source);
}
