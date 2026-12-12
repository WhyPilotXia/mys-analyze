package m40;

@Q30.c
/* renamed from: m40.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1128d extends m40.q {
    public static final char[] i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final int j = -1;
    public static final int k = 0;
    public static final int l = 1;
    public static final int m = 2;
    public boolean c;
    public java.lang.String d;
    public long e;
    public java.lang.String f;
    public java.lang.String g;
    public java.lang.String h;

    public C1128d(R30.k kVar) {
        super(kVar);
        this.c = false;
    }

    public static java.lang.String m() {
        byte[] bArr = new byte[8];
        new java.security.SecureRandom().nextBytes(bArr);
        return p(bArr);
    }

    public static java.security.MessageDigest o(java.lang.String str) throws m40.u {
        try {
            return java.security.MessageDigest.getInstance(str);
        } catch (java.lang.Exception unused) {
            throw new m40.u("Unsupported algorithm in HTTP Digest authentication: " + str);
        }
    }

    public static java.lang.String p(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length * 2];
        for (int i2 = 0; i2 < length; i2++) {
            byte b = bArr[i2];
            int i3 = i2 * 2;
            char[] cArr2 = i;
            cArr[i3] = cArr2[(b & 240) >> 4];
            cArr[i3 + 1] = cArr2[b & 15];
        }
        return new java.lang.String(cArr);
    }

    @Override // R30.d
    public boolean b() {
        if ("true".equalsIgnoreCase(a("stale"))) {
            return false;
        }
        return this.c;
    }

    @Override // m40.AbstractC1125a, R30.d
    public void c(P30.InterfaceC0306f interfaceC0306f) throws R30.o {
        super.c(interfaceC0306f);
        this.c = true;
    }

    @Override // R30.d
    public java.lang.String d() {
        return "digest";
    }

    @Override // R30.d
    @java.lang.Deprecated
    public P30.InterfaceC0306f e(R30.m mVar, P30.t tVar) throws R30.i {
        return f(mVar, tVar, new y40.C1885a());
    }

    @Override // m40.AbstractC1125a, R30.l
    public P30.InterfaceC0306f f(R30.m mVar, P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws R30.i {
        if (mVar == null) {
            throw new java.lang.IllegalArgumentException("Credentials may not be null");
        }
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        if (a("realm") == null) {
            throw new R30.i("missing realm in challenge");
        }
        if (a(org.eclipse.jgit.transport.E0.s) == null) {
            throw new R30.i("missing nonce in challenge");
        }
        l().put("methodname", tVar.z().getMethod());
        l().put("uri", tVar.z().getUri());
        if (a("charset") == null) {
            l().put("charset", S30.c.a(tVar.getParams()));
        }
        return n(mVar, tVar);
    }

    @Override // R30.d
    public boolean g() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final P30.InterfaceC0306f n(R30.m mVar, P30.t tVar) throws R30.i {
        java.lang.String str;
        char c;
        java.lang.String str2;
        java.lang.String str3;
        java.lang.String str4;
        char c2;
        int i2;
        java.lang.String string;
        java.lang.String str5;
        java.lang.String strA = a("uri");
        java.lang.String strA2 = a("realm");
        java.lang.String strA3 = a(org.eclipse.jgit.transport.E0.s);
        java.lang.String strA4 = a("opaque");
        java.lang.String strA5 = a("methodname");
        java.lang.String strA6 = a(e60.C0802s.z);
        java.util.HashSet hashSet = new java.util.HashSet(8);
        java.lang.String strA7 = a("qop");
        if (strA7 != null) {
            str = "qop";
            for (java.util.StringTokenizer stringTokenizer = new java.util.StringTokenizer(strA7, ","); stringTokenizer.hasMoreTokens(); stringTokenizer = stringTokenizer) {
                hashSet.add(stringTokenizer.nextToken().trim().toLowerCase(java.util.Locale.US));
            }
            c = ((tVar instanceof P30.InterfaceC0314n) && hashSet.contains("auth-int")) ? (char) 1 : hashSet.contains("auth") ? (char) 2 : (char) 65535;
        } else {
            str = "qop";
            c = 0;
        }
        if (c == 65535) {
            throw new R30.i("None of the qop methods is supported: " + strA7);
        }
        if (strA6 == null) {
            strA6 = "MD5";
        }
        java.lang.String strA8 = a("charset");
        if (strA8 == null) {
            strA8 = "ISO-8859-1";
        }
        java.lang.String str6 = strA6.equalsIgnoreCase("MD5-sess") ? "MD5" : strA6;
        try {
            java.security.MessageDigest messageDigestO = o(str6);
            java.lang.String name = mVar.b().getName();
            java.lang.String strA9 = mVar.a();
            if (strA3.equals(this.d)) {
                str2 = strA;
                this.e++;
            } else {
                str2 = strA;
                this.e = 1L;
                this.f = null;
                this.d = strA3;
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder(256);
            new java.util.Formatter(sb, java.util.Locale.US).format("%08x", java.lang.Long.valueOf(this.e));
            java.lang.String string2 = sb.toString();
            if (this.f == null) {
                this.f = m();
            }
            this.g = null;
            this.h = null;
            if (strA6.equalsIgnoreCase("MD5-sess")) {
                sb.setLength(0);
                sb.append(name);
                sb.append(f40.C0860a.d);
                sb.append(strA2);
                sb.append(f40.C0860a.d);
                sb.append(strA9);
                java.lang.String strP = p(messageDigestO.digest(z40.C1929c.d(sb.toString(), strA8)));
                sb.setLength(0);
                sb.append(strP);
                sb.append(f40.C0860a.d);
                sb.append(strA3);
                sb.append(f40.C0860a.d);
                sb.append(this.f);
                this.g = sb.toString();
            } else {
                sb.setLength(0);
                sb.append(name);
                sb.append(f40.C0860a.d);
                sb.append(strA2);
                sb.append(f40.C0860a.d);
                sb.append(strA9);
                this.g = sb.toString();
            }
            java.lang.String strP2 = p(messageDigestO.digest(z40.C1929c.d(this.g, strA8)));
            if (c == 2) {
                java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
                sb2.append(strA5);
                sb2.append(f40.C0860a.d);
                str3 = str2;
                sb2.append(str3);
                this.h = sb2.toString();
                str4 = "auth";
            } else {
                str3 = str2;
                if (c == 1) {
                    P30.InterfaceC0313m interfaceC0313mC = tVar instanceof P30.InterfaceC0314n ? ((P30.InterfaceC0314n) tVar).c() : null;
                    if (interfaceC0313mC == null || interfaceC0313mC.l()) {
                        str4 = "auth";
                        m40.C1131g c1131g = new m40.C1131g(messageDigestO);
                        if (interfaceC0313mC != null) {
                            try {
                                interfaceC0313mC.writeTo(c1131g);
                            } catch (java.io.IOException e) {
                                throw new R30.i("I/O error reading entity content", e);
                            }
                        }
                        c1131g.close();
                        this.h = strA5 + f40.C0860a.d + str3 + f40.C0860a.d + p(c1131g.a());
                        c2 = c;
                    } else {
                        str4 = "auth";
                        if (!hashSet.contains(str4)) {
                            throw new R30.i("Qop auth-int cannot be used with a non-repeatable entity");
                        }
                        this.h = strA5 + f40.C0860a.d + str3;
                        c2 = 2;
                    }
                    c = c2;
                } else {
                    str4 = "auth";
                    this.h = strA5 + f40.C0860a.d + str3;
                }
            }
            java.lang.String strP3 = p(messageDigestO.digest(z40.C1929c.d(this.h, strA8)));
            if (c == 0) {
                i2 = 0;
                sb.setLength(0);
                sb.append(strP2);
                sb.append(f40.C0860a.d);
                sb.append(strA3);
                sb.append(f40.C0860a.d);
                sb.append(strP3);
                string = sb.toString();
            } else {
                i2 = 0;
                sb.setLength(0);
                sb.append(strP2);
                sb.append(f40.C0860a.d);
                sb.append(strA3);
                sb.append(f40.C0860a.d);
                sb.append(string2);
                sb.append(f40.C0860a.d);
                sb.append(this.f);
                sb.append(f40.C0860a.d);
                sb.append(c == 1 ? "auth-int" : str4);
                sb.append(f40.C0860a.d);
                sb.append(strP3);
                string = sb.toString();
            }
            java.lang.String strP4 = p(messageDigestO.digest(z40.C1929c.a(string)));
            z40.C1928b c1928b = new z40.C1928b(128);
            if (j()) {
                c1928b.c("Proxy-Authorization");
            } else {
                c1928b.c("Authorization");
            }
            c1928b.c(": Digest ");
            java.util.ArrayList arrayList = new java.util.ArrayList(20);
            arrayList.add(new v40.C1665n(com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDbEntry.COLUMN_USERNAME, name));
            arrayList.add(new v40.C1665n("realm", strA2));
            arrayList.add(new v40.C1665n(org.eclipse.jgit.transport.E0.s, strA3));
            arrayList.add(new v40.C1665n("uri", str3));
            arrayList.add(new v40.C1665n("response", strP4));
            if (c != 0) {
                str5 = str;
                arrayList.add(new v40.C1665n(str5, c == 1 ? "auth-int" : str4));
                arrayList.add(new v40.C1665n("nc", string2));
                arrayList.add(new v40.C1665n("cnonce", this.f));
            } else {
                str5 = str;
            }
            arrayList.add(new v40.C1665n(e60.C0802s.z, strA6));
            if (strA4 != null) {
                arrayList.add(new v40.C1665n("opaque", strA4));
            }
            for (int i3 = i2; i3 < arrayList.size(); i3++) {
                P30.E e2 = (v40.C1665n) arrayList.get(i3);
                if (i3 > 0) {
                    c1928b.c(org.slf4j.helpers.c.f);
                }
                v40.C1657f.a.b(c1928b, e2, (("nc".equals(e2.getName()) || str5.equals(e2.getName())) ? 1 : i2) ^ 1);
            }
            return new v40.C1669r(c1928b);
        } catch (m40.u unused) {
            throw new R30.i("Unsuppported digest algorithm: " + str6);
        }
    }

    public java.lang.String q() {
        return this.g;
    }

    public java.lang.String r() {
        return this.h;
    }

    public java.lang.String s() {
        return this.f;
    }

    public void t(java.lang.String str, java.lang.String str2) {
        l().put(str, str2);
    }

    @Override // m40.AbstractC1125a
    public java.lang.String toString() {
        return "DIGEST [complete=" + this.c + ", nonce=" + this.d + ", nc=" + this.e + "]";
    }

    public C1128d() {
        this(null);
    }
}
