package org.apache.commons.compress.archivers.zip;

/* renamed from: org.apache.commons.compress.archivers.zip.n, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1267n implements org.apache.commons.compress.archivers.zip.a0 {
    public final org.apache.commons.compress.archivers.zip.h0 a;
    public byte[] b;
    public byte[] c;

    /* renamed from: org.apache.commons.compress.archivers.zip.n$a */
    public enum a {
        DES(26113),
        RC2pre52(26114),
        TripleDES168(26115),
        TripleDES192(26121),
        AES128(26126),
        AES192(26127),
        AES256(26128),
        RC2(26370),
        RC4(26625),
        UNKNOWN(65535);

        private static final java.util.Map<java.lang.Integer, org.apache.commons.compress.archivers.zip.AbstractC1267n.a> codeToEnum;
        private final int code;

        static {
            java.util.HashMap map = new java.util.HashMap();
            for (org.apache.commons.compress.archivers.zip.AbstractC1267n.a aVar : values()) {
                map.put(java.lang.Integer.valueOf(aVar.getCode()), aVar);
            }
            codeToEnum = java.util.Collections.unmodifiableMap(map);
        }

        a(int i) {
            this.code = i;
        }

        public static org.apache.commons.compress.archivers.zip.AbstractC1267n.a getAlgorithmByCode(int i) {
            return codeToEnum.get(java.lang.Integer.valueOf(i));
        }

        public int getCode() {
            return this.code;
        }
    }

    /* renamed from: org.apache.commons.compress.archivers.zip.n$b */
    public enum b {
        NONE(0),
        CRC32(1),
        MD5(32771),
        SHA1(32772),
        RIPEND160(32775),
        SHA256(32780),
        SHA384(32781),
        SHA512(32782);

        private static final java.util.Map<java.lang.Integer, org.apache.commons.compress.archivers.zip.AbstractC1267n.b> codeToEnum;
        private final int code;

        static {
            java.util.HashMap map = new java.util.HashMap();
            for (org.apache.commons.compress.archivers.zip.AbstractC1267n.b bVar : values()) {
                map.put(java.lang.Integer.valueOf(bVar.getCode()), bVar);
            }
            codeToEnum = java.util.Collections.unmodifiableMap(map);
        }

        b(int i) {
            this.code = i;
        }

        public static org.apache.commons.compress.archivers.zip.AbstractC1267n.b getAlgorithmByCode(int i) {
            return codeToEnum.get(java.lang.Integer.valueOf(i));
        }

        public int getCode() {
            return this.code;
        }
    }

    public AbstractC1267n(org.apache.commons.compress.archivers.zip.h0 h0Var) {
        this.a = h0Var;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] a() {
        byte[] bArr = this.c;
        return bArr != null ? org.apache.commons.compress.archivers.zip.k0.f(bArr) : e();
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void b(byte[] bArr, int i, int i2) throws java.util.zip.ZipException {
        byte[] bArrCopyOfRange = java.util.Arrays.copyOfRange(bArr, i, i2 + i);
        i(bArrCopyOfRange);
        if (this.b == null) {
            j(bArrCopyOfRange);
        }
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 c() {
        byte[] bArr = this.b;
        return new org.apache.commons.compress.archivers.zip.h0(bArr != null ? bArr.length : 0);
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 d() {
        return this.a;
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public byte[] e() {
        return org.apache.commons.compress.archivers.zip.k0.f(this.b);
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public org.apache.commons.compress.archivers.zip.h0 f() {
        return this.c != null ? new org.apache.commons.compress.archivers.zip.h0(this.c.length) : c();
    }

    @Override // org.apache.commons.compress.archivers.zip.a0
    public void g(byte[] bArr, int i, int i2) throws java.util.zip.ZipException {
        j(java.util.Arrays.copyOfRange(bArr, i, i2 + i));
    }

    public final void h(int i, int i2) throws java.util.zip.ZipException {
        if (i2 >= i) {
            return;
        }
        throw new java.util.zip.ZipException(getClass().getName() + " is too short, only " + i2 + " bytes, expected at least " + i);
    }

    public void i(byte[] bArr) {
        this.c = org.apache.commons.compress.archivers.zip.k0.f(bArr);
    }

    public void j(byte[] bArr) {
        this.b = org.apache.commons.compress.archivers.zip.k0.f(bArr);
    }
}
