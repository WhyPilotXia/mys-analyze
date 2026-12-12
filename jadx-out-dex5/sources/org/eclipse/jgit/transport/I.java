package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class I {
    public static final org.eclipse.jgit.transport.I d = new org.eclipse.jgit.transport.I(org.eclipse.jgit.transport.I.a.b, -1, -1);
    public final org.eclipse.jgit.transport.I.a a;
    public final long b;
    public final long c;

    public static class a {
        public static org.eclipse.jgit.transport.I.a b = a(3, 2, 1, 4);
        public final java.math.BigInteger a;

        public a(java.math.BigInteger bigInteger) {
            java.util.Objects.requireNonNull(bigInteger);
            this.a = bigInteger;
        }

        public static org.eclipse.jgit.transport.I.a a(int... iArr) {
            java.math.BigInteger bit = java.math.BigInteger.ZERO;
            for (int i : iArr) {
                bit = bit.setBit(i);
            }
            return new org.eclipse.jgit.transport.I.a(bit);
        }

        public boolean b(int i) {
            return this.a.testBit(i);
        }

        public boolean equals(java.lang.Object obj) {
            if (obj instanceof org.eclipse.jgit.transport.I.a) {
                return ((org.eclipse.jgit.transport.I.a) obj).a.equals(this.a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    public I(org.eclipse.jgit.transport.I.a aVar, long j, long j2) {
        java.util.Objects.requireNonNull(aVar);
        this.a = aVar;
        this.b = j;
        this.c = j2;
    }

    public static org.eclipse.jgit.transport.I c(java.lang.String str) throws H50.F, java.lang.NumberFormatException {
        if (str.equals("blob:none")) {
            return h(org.eclipse.jgit.transport.I.a.a(2, 1, 4));
        }
        long j = -1;
        if (str.startsWith("blob:limit=")) {
            try {
                j = java.lang.Long.parseLong(str.substring(11));
            } catch (java.lang.NumberFormatException unused) {
            }
            if (j >= 0) {
                return g(j);
            }
        } else if (str.startsWith("tree:")) {
            try {
                j = java.lang.Long.parseLong(str.substring(5));
            } catch (java.lang.NumberFormatException unused2) {
            }
            if (j >= 0) {
                return i(j);
            }
        }
        throw new H50.F(java.text.MessageFormat.format(P50.a.d().H5, str));
    }

    public static org.eclipse.jgit.transport.I g(long j) {
        if (j >= 0) {
            return new org.eclipse.jgit.transport.I(org.eclipse.jgit.transport.I.a.b, j, -1L);
        }
        throw new java.lang.IllegalArgumentException("blobLimit cannot be negative: " + j);
    }

    public static org.eclipse.jgit.transport.I h(org.eclipse.jgit.transport.I.a aVar) {
        return new org.eclipse.jgit.transport.I(aVar, -1L, -1L);
    }

    public static org.eclipse.jgit.transport.I i(long j) {
        if (j >= 0) {
            return new org.eclipse.jgit.transport.I(org.eclipse.jgit.transport.I.a.b, -1L, j);
        }
        throw new java.lang.IllegalArgumentException("treeDepthLimit cannot be negative: " + j);
    }

    public boolean a(int i) {
        return this.a.b(i);
    }

    @A50.b
    public java.lang.String b() {
        if (f()) {
            return null;
        }
        if (this.a.equals(org.eclipse.jgit.transport.I.a.a(2, 1, 4)) && this.b == -1 && this.c == -1) {
            return "filter blob:none";
        }
        if (this.a.equals(org.eclipse.jgit.transport.I.a.b) && this.b >= 0 && this.c == -1) {
            return "filter blob:limit=" + this.b;
        }
        if (!this.a.equals(org.eclipse.jgit.transport.I.a.b) || this.b != -1 || this.c < 0) {
            throw new java.lang.IllegalStateException();
        }
        return "filter tree:" + this.c;
    }

    public long d() {
        return this.b;
    }

    public long e() {
        return this.c;
    }

    public boolean f() {
        return this.a.equals(org.eclipse.jgit.transport.I.a.b) && this.b == -1 && this.c == -1;
    }
}
