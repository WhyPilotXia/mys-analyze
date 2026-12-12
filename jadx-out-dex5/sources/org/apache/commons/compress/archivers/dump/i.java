package org.apache.commons.compress.archivers.dump;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i extends org.apache.commons.compress.archivers.dump.d {
    public static final long c = 1;
    public long b;

    public i() {
        super("there was an error decoding a tape segment");
    }

    public long a() {
        return this.b;
    }

    public i(long j) {
        super("there was an error decoding a tape segment header at offset " + j + ".");
        this.b = j;
    }
}
