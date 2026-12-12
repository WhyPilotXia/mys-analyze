package org.apache.commons.compress.archivers.zip;

/* renamed from: org.apache.commons.compress.archivers.zip.t, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1272t {
    public final long a;
    public final long b;

    public C1272t(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public long a() {
        return this.a;
    }

    public long b() {
        return this.b;
    }

    public java.lang.String toString() {
        return "compressionElapsed=" + this.a + "ms, mergingElapsed=" + this.b + "ms";
    }
}
