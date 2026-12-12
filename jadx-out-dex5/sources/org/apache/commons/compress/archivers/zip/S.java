package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class S {
    public final org.apache.commons.compress.archivers.zip.P a;
    public final X20.b b;
    public final int c;

    public S(org.apache.commons.compress.archivers.zip.P p, X20.b bVar) {
        this.a = p;
        this.b = bVar;
        this.c = p.getMethod();
    }

    public static org.apache.commons.compress.archivers.zip.S a(org.apache.commons.compress.archivers.zip.P p, X20.b bVar) {
        return new org.apache.commons.compress.archivers.zip.S(p, bVar);
    }

    public int b() {
        return this.c;
    }

    public java.io.InputStream c() {
        return this.b.get();
    }

    public org.apache.commons.compress.archivers.zip.P d() {
        return this.a;
    }
}
