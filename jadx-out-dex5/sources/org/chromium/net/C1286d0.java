package org.chromium.net;

@Lw.m
/* renamed from: org.chromium.net.d0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1286d0 {
    public static final org.chromium.net.C1286d0 b = a("undefined", "Nothing here yet.");
    public static final org.chromium.net.C1286d0 c = a("undefined", "Function called without traffic annotation.");
    public static final org.chromium.net.C1286d0 d = a(org.eclipse.jgit.transport.C1354n1.e, "Traffic annotation for unit, browser and other tests");
    public final int a;

    public C1286d0(java.lang.String uniqueId) {
        this.a = c(uniqueId);
    }

    public static org.chromium.net.C1286d0 a(java.lang.String uniqueId, java.lang.String proto) {
        return new org.chromium.net.C1286d0(uniqueId);
    }

    @i.n0
    public static int c(java.lang.String s) {
        long j = 0;
        for (int i = 0; i < s.getBytes(java.nio.charset.StandardCharsets.UTF_8).length; i++) {
            j = ((j * 31) + r7[i]) % 138003713;
        }
        return (int) j;
    }

    public int b() {
        return this.a;
    }
}
