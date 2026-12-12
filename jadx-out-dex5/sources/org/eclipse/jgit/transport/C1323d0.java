package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.d0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1323d0 {
    public static final R60.c d = R60.e.l(org.eclipse.jgit.transport.C1323d0.class);

    @java.lang.Deprecated
    public static final java.lang.String e = new java.lang.String();

    @java.lang.Deprecated
    public static final java.lang.String f = new java.lang.String();
    public final byte[] a;
    public final java.io.InputStream b;
    public long c;

    /* renamed from: org.eclipse.jgit.transport.d0$a */
    public enum a {
        NAK,
        ACK,
        ACK_CONTINUE,
        ACK_COMMON,
        ACK_READY;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static org.eclipse.jgit.transport.C1323d0.a[] valuesCustom() {
            org.eclipse.jgit.transport.C1323d0.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            org.eclipse.jgit.transport.C1323d0.a[] aVarArr = new org.eclipse.jgit.transport.C1323d0.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    /* renamed from: org.eclipse.jgit.transport.d0$b */
    public static class b extends java.io.IOException {
        public static final long a = 1;
    }

    /* renamed from: org.eclipse.jgit.transport.d0$c */
    public static class c implements java.lang.Iterable<java.lang.String> {
        public org.eclipse.jgit.transport.C1323d0 a;
        public java.lang.String b;

        /* renamed from: org.eclipse.jgit.transport.d0$c$a */
        public class a implements java.util.Iterator<java.lang.String> {
            public a() {
            }

            @Override // java.util.Iterator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public java.lang.String next() {
                java.lang.String str = org.eclipse.jgit.transport.C1323d0.c.this.b;
                try {
                    org.eclipse.jgit.transport.C1323d0.c cVar = org.eclipse.jgit.transport.C1323d0.c.this;
                    cVar.b = cVar.a.j();
                    return str;
                } catch (java.io.IOException e) {
                    throw new java.io.UncheckedIOException(e);
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return !org.eclipse.jgit.transport.C1323d0.g(org.eclipse.jgit.transport.C1323d0.c.this.b);
            }
        }

        public c(org.eclipse.jgit.transport.C1323d0 c1323d0) throws java.io.IOException {
            this.a = c1323d0;
            this.b = c1323d0.j();
        }

        @Override // java.lang.Iterable
        public java.util.Iterator<java.lang.String> iterator() {
            return new org.eclipse.jgit.transport.C1323d0.c.a();
        }
    }

    public C1323d0(java.io.InputStream inputStream) {
        this(inputStream, 0L);
    }

    public static java.lang.String a() {
        return f;
    }

    public static java.lang.String c() {
        return e;
    }

    public static boolean f(java.lang.String str) {
        return str == f;
    }

    public static boolean g(java.lang.String str) {
        return str == e;
    }

    public void b() throws java.io.IOException {
        while (true) {
            if (i() == 0) {
                return;
            } else {
                v60.A.k(this.b, r0 - 4);
            }
        }
    }

    public final java.io.IOException d() {
        java.lang.String str = P50.a.d().f6;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append((char) this.a[0]);
        sb.append((char) this.a[1]);
        sb.append((char) this.a[2]);
        sb.append((char) this.a[3]);
        return new java.io.IOException(java.text.MessageFormat.format(str, sb.toString()));
    }

    public final java.io.IOException e(java.lang.Throwable th) {
        java.io.IOException iOExceptionD = d();
        iOExceptionD.initCause(th);
        return iOExceptionD;
    }

    public org.eclipse.jgit.transport.C1323d0.a h(e60.I i) throws java.io.IOException {
        java.lang.String strJ = j();
        if (strJ.length() == 0) {
            throw new H50.F(P50.a.d().n4);
        }
        if ("NAK".equals(strJ)) {
            return org.eclipse.jgit.transport.C1323d0.a.NAK;
        }
        if (strJ.startsWith("ACK ")) {
            i.K0(strJ.substring(4, 44));
            if (strJ.length() == 44) {
                return org.eclipse.jgit.transport.C1323d0.a.ACK;
            }
            java.lang.String strSubstring = strJ.substring(44);
            int iHashCode = strSubstring.hashCode();
            if (iHashCode != 1024519555) {
                if (iHashCode != 1275499019) {
                    if (iHashCode == 1723796679 && strSubstring.equals(" continue")) {
                        return org.eclipse.jgit.transport.C1323d0.a.ACK_CONTINUE;
                    }
                } else if (strSubstring.equals(" common")) {
                    return org.eclipse.jgit.transport.C1323d0.a.ACK_COMMON;
                }
            } else if (strSubstring.equals(" ready")) {
                return org.eclipse.jgit.transport.C1323d0.a.ACK_READY;
            }
        }
        if (strJ.startsWith("ERR ")) {
            throw new H50.F(strJ.substring(4));
        }
        throw new H50.F(java.text.MessageFormat.format(P50.a.d().o4, strJ));
    }

    public int i() throws java.io.IOException {
        v60.A.c(this.b, this.a, 0, 4);
        try {
            int iC = v60.O.C(this.a, 0);
            if (iC == 0) {
                return 0;
            }
            if (iC == 1) {
                return 1;
            }
            if (iC < 4) {
                throw d();
            }
            long j = this.c;
            if (j != 0) {
                long j2 = iC - 4;
                if (j < j2) {
                    this.c = -1L;
                    try {
                        v60.A.k(this.b, j2);
                    } catch (java.io.IOException unused) {
                    }
                    throw new org.eclipse.jgit.transport.C1323d0.b();
                }
                this.c = j2 < j ? j - j2 : -1L;
            }
            return iC;
        } catch (java.lang.ArrayIndexOutOfBoundsException e2) {
            throw e(e2);
        }
    }

    public java.lang.String j() throws java.io.IOException {
        int i = i();
        if (i == 0) {
            d.h("git< 0000");
            return e;
        }
        if (i == 1) {
            d.h("git< 0001");
            return f;
        }
        int i2 = i - 4;
        if (i2 == 0) {
            d.h("git< ");
            return "";
        }
        byte[] bArr = this.a;
        if (i2 > bArr.length) {
            bArr = new byte[i2];
        }
        v60.A.c(this.b, bArr, 0, i2);
        if (bArr[i - 5] == 10) {
            i2 = i - 5;
        }
        java.lang.String strG = v60.O.g(java.nio.charset.StandardCharsets.UTF_8, bArr, 0, i2);
        d.h("git< " + strG);
        return strG;
    }

    public java.lang.String k() throws java.io.IOException {
        int i = i();
        if (i == 0) {
            d.h("git< 0000");
            return e;
        }
        int i2 = i - 4;
        byte[] bArr = this.a;
        if (i2 > bArr.length) {
            bArr = new byte[i2];
        }
        v60.A.c(this.b, bArr, 0, i2);
        java.lang.String strG = v60.O.g(java.nio.charset.StandardCharsets.UTF_8, bArr, 0, i2);
        d.h("git< " + strG);
        return strG;
    }

    public org.eclipse.jgit.transport.C1323d0.c l() throws java.io.IOException {
        return new org.eclipse.jgit.transport.C1323d0.c(this);
    }

    public C1323d0(java.io.InputStream inputStream, long j) {
        this.a = new byte[1000];
        this.b = inputStream;
        this.c = j;
    }
}
