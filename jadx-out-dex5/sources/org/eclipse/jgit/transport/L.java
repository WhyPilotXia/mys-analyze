package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class L implements org.eclipse.jgit.transport.X {
    public static final java.lang.String b = "0123456789ABCDEF";
    public javax.crypto.Mac a;

    public L(java.lang.String str) throws java.lang.IllegalStateException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException {
        try {
            javax.crypto.spec.SecretKeySpec secretKeySpec = new javax.crypto.spec.SecretKeySpec(str.getBytes(java.nio.charset.StandardCharsets.ISO_8859_1), org.eclipse.jgit.transport.C1328f.j);
            javax.crypto.Mac mac = javax.crypto.Mac.getInstance(org.eclipse.jgit.transport.C1328f.j);
            this.a = mac;
            mac.init(secretKeySpec);
        } catch (java.security.InvalidKeyException | java.security.NoSuchAlgorithmException e) {
            throw new java.lang.IllegalStateException(e);
        }
    }

    public static java.lang.String c(byte[] bArr) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(bArr.length * 2);
        for (byte b2 : bArr) {
            sb.append(b.charAt((b2 & 240) >> 4));
            sb.append(b.charAt(b2 & 15));
        }
        return sb.toString();
    }

    @Override // org.eclipse.jgit.transport.X
    public org.eclipse.jgit.transport.C0.a a(java.lang.String str, java.lang.String str2, e60.n0 n0Var, boolean z, int i) throws java.lang.NumberFormatException {
        if (str.isEmpty()) {
            return org.eclipse.jgit.transport.C0.a.MISSING;
        }
        if (str2.isEmpty()) {
            return org.eclipse.jgit.transport.C0.a.UNSOLICITED;
        }
        if (str.equals(str2)) {
            return org.eclipse.jgit.transport.C0.a.OK;
        }
        if (!z) {
            return org.eclipse.jgit.transport.C0.a.BAD;
        }
        int iIndexOf = str2.indexOf(45);
        int iIndexOf2 = str.indexOf(45);
        if (iIndexOf == -1 || iIndexOf2 == -1) {
            return org.eclipse.jgit.transport.C0.a.BAD;
        }
        java.lang.String strSubstring = str.substring(0, iIndexOf2);
        java.lang.String strSubstring2 = str2.substring(0, iIndexOf);
        try {
            long j = java.lang.Long.parseLong(strSubstring);
            return !b(n0Var, j).equals(str) ? org.eclipse.jgit.transport.C0.a.BAD : java.lang.Math.abs(java.lang.Long.parseLong(strSubstring2) - j) <= ((long) i) ? org.eclipse.jgit.transport.C0.a.OK : org.eclipse.jgit.transport.C0.a.SLOP;
        } catch (java.lang.IllegalArgumentException unused) {
            return org.eclipse.jgit.transport.C0.a.BAD;
        }
    }

    @Override // org.eclipse.jgit.transport.X
    public synchronized java.lang.String b(e60.n0 n0Var, long j) throws java.lang.IllegalStateException {
        return java.lang.String.valueOf(java.lang.Long.toString(j)) + "-" + c(this.a.doFinal((java.lang.String.valueOf(n0Var.X()) + ":" + java.lang.String.valueOf(j)).getBytes(java.nio.charset.StandardCharsets.UTF_8)));
    }
}
