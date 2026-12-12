package org.chromium.net;

/* renamed from: org.chromium.net.c0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1284c0 {
    public final java.util.concurrent.Executor a;

    public AbstractC1284c0(java.util.concurrent.Executor executor) {
        if (executor == null) {
            throw new java.lang.IllegalStateException("Executor must not be null");
        }
        this.a = executor;
    }

    public java.util.concurrent.Executor a() {
        return this.a;
    }

    public abstract void b(int throughputKbps, long whenMs, int source);
}
