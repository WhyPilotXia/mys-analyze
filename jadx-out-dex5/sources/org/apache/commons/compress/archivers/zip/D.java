package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class D extends java.util.zip.ZipException {
    public static final long c = 20161219;
    public final org.apache.commons.compress.archivers.zip.D.a a;
    public final transient org.apache.commons.compress.archivers.zip.P b;

    public static class a implements java.io.Serializable {
        public static final long b = 4112582948775420359L;
        public static final org.apache.commons.compress.archivers.zip.D.a c = new org.apache.commons.compress.archivers.zip.D.a("encryption");
        public static final org.apache.commons.compress.archivers.zip.D.a d = new org.apache.commons.compress.archivers.zip.D.a("compression method");
        public static final org.apache.commons.compress.archivers.zip.D.a e = new org.apache.commons.compress.archivers.zip.D.a("data descriptor");
        public static final org.apache.commons.compress.archivers.zip.D.a f = new org.apache.commons.compress.archivers.zip.D.a("splitting");
        public static final org.apache.commons.compress.archivers.zip.D.a g = new org.apache.commons.compress.archivers.zip.D.a("unknown compressed size");
        public final java.lang.String a;

        public a(java.lang.String str) {
            this.a = str;
        }

        public java.lang.String toString() {
            return this.a;
        }
    }

    public D(org.apache.commons.compress.archivers.zip.D.a aVar, org.apache.commons.compress.archivers.zip.P p) {
        super("Unsupported feature " + aVar + " used in entry " + p.getName());
        this.a = aVar;
        this.b = p;
    }

    public org.apache.commons.compress.archivers.zip.P a() {
        return this.b;
    }

    public org.apache.commons.compress.archivers.zip.D.a b() {
        return this.a;
    }

    public D(org.apache.commons.compress.archivers.zip.g0 g0Var, org.apache.commons.compress.archivers.zip.P p) {
        super("Unsupported compression method " + p.getMethod() + " (" + g0Var.name() + ") used in entry " + p.getName());
        this.a = org.apache.commons.compress.archivers.zip.D.a.d;
        this.b = p;
    }

    public D(org.apache.commons.compress.archivers.zip.D.a aVar) {
        super("Unsupported feature " + aVar + " used in archive.");
        this.a = aVar;
        this.b = null;
    }
}
