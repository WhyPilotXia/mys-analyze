package org.chromium.net;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Q {
    public final android.net.NetworkCapabilities a;
    public final long b;
    public final long c;

    public Q(int[] networkCapabilities, int[] transportTypes) {
        this.b = c(networkCapabilities);
        this.c = c(transportTypes);
        this.a = null;
    }

    public static long c(int[] bits) {
        long j = 0;
        for (int i : bits) {
            j |= 1 << i;
        }
        return j;
    }

    public boolean a(int capability) {
        android.net.NetworkCapabilities networkCapabilities = this.a;
        return networkCapabilities != null ? networkCapabilities.hasCapability(capability) : capability >= 0 && capability < 64 && (this.b & (1 << capability)) != 0;
    }

    public boolean b(int transportType) {
        android.net.NetworkCapabilities networkCapabilities = this.a;
        return networkCapabilities != null ? networkCapabilities.hasTransport(transportType) : transportType >= 0 && transportType < 64 && (this.c & ((long) (1 << transportType))) != 0;
    }

    public Q(android.net.NetworkCapabilities other) {
        this.a = other;
        this.b = -1L;
        this.c = -1L;
    }
}
