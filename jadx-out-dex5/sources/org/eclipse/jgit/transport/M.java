package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class M {
    public static final java.lang.String b = "";
    public static final java.lang.String c = " ";
    public final org.eclipse.jgit.transport.M.e a;

    public static class a extends org.eclipse.jgit.transport.M {
        public java.lang.String d;
        public java.lang.String e;

        public a() {
            super(org.eclipse.jgit.transport.M.e.BASIC);
        }

        @Override // org.eclipse.jgit.transport.M
        public void a(java.lang.String str, java.lang.String str2) {
            this.d = str;
            this.e = str2;
        }

        @Override // org.eclipse.jgit.transport.M
        public void c(r60.InterfaceC1532a interfaceC1532a) throws java.io.IOException {
            interfaceC1532a.setRequestProperty("Authorization", java.lang.String.valueOf(this.a.getSchemeName()) + org.eclipse.jgit.transport.M.c + v60.C1740a.e((java.lang.String.valueOf(this.d) + ":" + this.e).getBytes(java.nio.charset.StandardCharsets.UTF_8)));
        }
    }

    public static class b extends org.eclipse.jgit.transport.M {
        public static final java.security.SecureRandom h = new java.security.SecureRandom();
        public static final char[] i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        public final java.util.Map<java.lang.String, java.lang.String> d;
        public int e;
        public java.lang.String f;
        public java.lang.String g;

        public b(java.lang.String str) {
            super(org.eclipse.jgit.transport.M.e.DIGEST);
            java.util.Map<java.lang.String, java.lang.String> mapJ = j(str);
            this.d = mapJ;
            if ("auth".equals(mapJ.get("qop"))) {
                byte[] bArr = new byte[8];
                h.nextBytes(bArr);
                mapJ.put("cnonce", v60.C1740a.e(bArr));
            }
        }

        public static java.lang.String f(java.lang.String str) {
            java.security.MessageDigest messageDigestI = i();
            messageDigestI.update(str.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            return h(messageDigestI.digest());
        }

        public static java.lang.String g(java.lang.String str, java.lang.String str2) {
            java.security.MessageDigest messageDigestI = i();
            java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.UTF_8;
            messageDigestI.update(str.getBytes(charset));
            messageDigestI.update((byte) 58);
            messageDigestI.update(str2.getBytes(charset));
            return h(messageDigestI.digest());
        }

        public static java.lang.String h(byte[] bArr) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(bArr.length * 2);
            for (byte b : bArr) {
                char[] cArr = i;
                sb.append(cArr[(b >>> 4) & 15]);
                sb.append(cArr[b & 15]);
            }
            return sb.toString();
        }

        public static java.security.MessageDigest i() {
            try {
                return java.security.MessageDigest.getInstance("MD5");
            } catch (java.security.NoSuchAlgorithmException e) {
                throw new java.lang.RuntimeException("No MD5 available", e);
            }
        }

        public static java.util.Map<java.lang.String, java.lang.String> j(java.lang.String str) {
            int i2;
            java.lang.String strSubstring;
            int i3;
            java.util.HashMap map = new java.util.HashMap();
            int i4 = 0;
            while (i4 < str.length()) {
                if (i4 < str.length() && str.charAt(i4) == ',') {
                    i4++;
                }
                while (i4 < str.length() && java.lang.Character.isWhitespace(str.charAt(i4))) {
                    i4++;
                }
                int iIndexOf = str.indexOf(61, i4);
                if (iIndexOf < 0 || (i2 = iIndexOf + 1) == str.length()) {
                    return java.util.Collections.emptyMap();
                }
                java.lang.String strSubstring2 = str.substring(i4, iIndexOf);
                if (str.charAt(i2) == '\"') {
                    int i5 = iIndexOf + 2;
                    int iIndexOf2 = str.indexOf(34, i5);
                    if (iIndexOf2 < 0) {
                        return java.util.Collections.emptyMap();
                    }
                    java.lang.String strSubstring3 = str.substring(i5, iIndexOf2);
                    int i6 = iIndexOf2 + 1;
                    strSubstring = strSubstring3;
                    i3 = i6;
                } else {
                    int iIndexOf3 = str.indexOf(32, i2);
                    int iIndexOf4 = str.indexOf(44, i2);
                    if (iIndexOf3 < 0) {
                        iIndexOf3 = str.length();
                    }
                    if (iIndexOf4 < 0) {
                        iIndexOf4 = str.length();
                    }
                    int iMin = java.lang.Math.min(iIndexOf3, iIndexOf4);
                    strSubstring = str.substring(i2, iMin);
                    i3 = iMin + 1;
                }
                map.put(strSubstring2, strSubstring);
                i4 = i3;
            }
            return map;
        }

        public static java.lang.String k(java.net.URL url) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append(url.getProtocol());
            sb.append("://");
            sb.append(url.getHost());
            if (url.getPort() > 0 && ((url.getPort() != 80 || !"http".equals(url.getProtocol())) && (url.getPort() != 443 || !"https".equals(url.getProtocol())))) {
                sb.append(f40.C0860a.d);
                sb.append(url.getPort());
            }
            sb.append(url.getPath());
            if (url.getQuery() != null) {
                sb.append('?');
                sb.append(url.getQuery());
            }
            return sb.toString();
        }

        @Override // org.eclipse.jgit.transport.M
        public void a(java.lang.String str, java.lang.String str2) {
            this.f = str;
            this.g = str2;
        }

        @Override // org.eclipse.jgit.transport.M
        public void c(r60.InterfaceC1532a interfaceC1532a) throws java.io.IOException {
            java.lang.String strG;
            java.lang.String str;
            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
            java.lang.String str2 = this.d.get("realm");
            java.lang.String str3 = this.d.get(org.eclipse.jgit.transport.E0.s);
            java.lang.String str4 = this.d.get("cnonce");
            java.lang.String strK = k(interfaceC1532a.g());
            java.lang.String str5 = this.d.get("qop");
            java.lang.String strD = interfaceC1532a.d();
            java.lang.String str6 = java.lang.String.valueOf(this.f) + ":" + str2 + ":" + this.g;
            java.lang.String str7 = java.lang.String.valueOf(strD) + ":" + strK;
            linkedHashMap.put(com.mihoyo.platform.account.miyosummer.debug.db.DebugAccountDbEntry.COLUMN_USERNAME, this.f);
            linkedHashMap.put("realm", str2);
            linkedHashMap.put(org.eclipse.jgit.transport.E0.s, str3);
            linkedHashMap.put("uri", strK);
            if ("auth".equals(str5)) {
                int i2 = this.e + 1;
                this.e = i2;
                str = java.lang.String.format("%08x", java.lang.Integer.valueOf(i2));
                strG = g(f(str6), java.lang.String.valueOf(str3) + ":" + str + ":" + str4 + ":" + str5 + ":" + f(str7));
            } else {
                strG = g(f(str6), java.lang.String.valueOf(str3) + ":" + f(str7));
                str = null;
            }
            linkedHashMap.put("response", strG);
            if (this.d.containsKey(e60.C0802s.z)) {
                linkedHashMap.put(e60.C0802s.z, "MD5");
            }
            if (str4 != null && str5 != null) {
                linkedHashMap.put("cnonce", str4);
            }
            if (this.d.containsKey("opaque")) {
                linkedHashMap.put("opaque", this.d.get("opaque"));
            }
            if (str5 != null) {
                linkedHashMap.put("qop", str5);
            }
            if (str != null) {
                linkedHashMap.put("nc", str);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            for (java.util.Map.Entry entry : linkedHashMap.entrySet()) {
                if (sb.length() > 0) {
                    sb.append(org.slf4j.helpers.c.f);
                }
                sb.append((java.lang.String) entry.getKey());
                sb.append('=');
                sb.append('\"');
                sb.append((java.lang.String) entry.getValue());
                sb.append('\"');
            }
            interfaceC1532a.setRequestProperty("Authorization", java.lang.String.valueOf(this.a.getSchemeName()) + org.eclipse.jgit.transport.M.c + ((java.lang.Object) sb));
        }
    }

    public static class c extends org.eclipse.jgit.transport.M {
        public static final v60.AbstractC1759u e = v60.AbstractC1759u.a();
        public static final org.ietf.jgss.Oid f;
        public final byte[] d;

        static {
            try {
                f = new org.ietf.jgss.Oid("1.3.6.1.5.5.2");
            } catch (org.ietf.jgss.GSSException e2) {
                throw new java.lang.Error("Cannot create NEGOTIATE oid.", e2);
            }
        }

        public c(java.lang.String str) {
            super(org.eclipse.jgit.transport.M.e.NEGOTIATE);
            this.d = v60.C1740a.a(str);
        }

        @Override // org.eclipse.jgit.transport.M
        public void a(java.lang.String str, java.lang.String str2) {
        }

        @Override // org.eclipse.jgit.transport.M
        public void c(r60.InterfaceC1532a interfaceC1532a) throws java.io.IOException {
            org.ietf.jgss.GSSManager gSSManagerB = e.b(interfaceC1532a.g());
            try {
                org.ietf.jgss.GSSContext gSSContextCreateContext = gSSManagerB.createContext(gSSManagerB.createName("HTTP@" + interfaceC1532a.g().getHost().toLowerCase(java.util.Locale.ROOT), org.ietf.jgss.GSSName.NT_HOSTBASED_SERVICE), f, (org.ietf.jgss.GSSCredential) null, 0);
                gSSContextCreateContext.requestCredDeleg(true);
                byte[] bArr = this.d;
                interfaceC1532a.setRequestProperty("Authorization", java.lang.String.valueOf(d().getSchemeName()) + org.eclipse.jgit.transport.M.c + v60.C1740a.e(gSSContextCreateContext.initSecContext(bArr, 0, bArr.length)));
            } catch (org.ietf.jgss.GSSException e2) {
                throw new java.io.IOException((java.lang.Throwable) e2);
            }
        }
    }

    public static class d extends org.eclipse.jgit.transport.M {
        public static final org.eclipse.jgit.transport.M.d d = new org.eclipse.jgit.transport.M.d();

        public d() {
            super(org.eclipse.jgit.transport.M.e.NONE);
        }

        @Override // org.eclipse.jgit.transport.M
        public void a(java.lang.String str, java.lang.String str2) {
        }

        @Override // org.eclipse.jgit.transport.M
        public void c(r60.InterfaceC1532a interfaceC1532a) throws java.io.IOException {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class e {
        public static final org.eclipse.jgit.transport.M.e BASIC;
        public static final org.eclipse.jgit.transport.M.e DIGEST;
        private static final /* synthetic */ org.eclipse.jgit.transport.M.e[] ENUM$VALUES;
        public static final org.eclipse.jgit.transport.M.e NEGOTIATE;
        public static final org.eclipse.jgit.transport.M.e NONE;

        public enum a extends org.eclipse.jgit.transport.M.e {
            public a(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // org.eclipse.jgit.transport.M.e
            public java.lang.String getSchemeName() {
                return "None";
            }

            @Override // org.eclipse.jgit.transport.M.e
            public org.eclipse.jgit.transport.M method(java.lang.String str) {
                return org.eclipse.jgit.transport.M.d.d;
            }
        }

        public enum b extends org.eclipse.jgit.transport.M.e {
            public b(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // org.eclipse.jgit.transport.M.e
            public java.lang.String getSchemeName() {
                return W30.b.c;
            }

            @Override // org.eclipse.jgit.transport.M.e
            public org.eclipse.jgit.transport.M method(java.lang.String str) {
                return new org.eclipse.jgit.transport.M.a();
            }
        }

        public enum c extends org.eclipse.jgit.transport.M.e {
            public c(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // org.eclipse.jgit.transport.M.e
            public java.lang.String getSchemeName() {
                return W30.b.b;
            }

            @Override // org.eclipse.jgit.transport.M.e
            public org.eclipse.jgit.transport.M method(java.lang.String str) {
                return new org.eclipse.jgit.transport.M.b(str);
            }
        }

        public enum d extends org.eclipse.jgit.transport.M.e {
            public d(java.lang.String str, int i) {
                super(str, i, null);
            }

            @Override // org.eclipse.jgit.transport.M.e
            public java.lang.String getSchemeName() {
                return "Negotiate";
            }

            @Override // org.eclipse.jgit.transport.M.e
            public org.eclipse.jgit.transport.M method(java.lang.String str) {
                return new org.eclipse.jgit.transport.M.c(str);
            }
        }

        static {
            org.eclipse.jgit.transport.M.e.a aVar = new org.eclipse.jgit.transport.M.e.a("NONE", 0);
            NONE = aVar;
            org.eclipse.jgit.transport.M.e.b bVar = new org.eclipse.jgit.transport.M.e.b("BASIC", 1);
            BASIC = bVar;
            org.eclipse.jgit.transport.M.e.c cVar = new org.eclipse.jgit.transport.M.e.c("DIGEST", 2);
            DIGEST = cVar;
            org.eclipse.jgit.transport.M.e.d dVar = new org.eclipse.jgit.transport.M.e.d("NEGOTIATE", 3);
            NEGOTIATE = dVar;
            ENUM$VALUES = new org.eclipse.jgit.transport.M.e[]{aVar, bVar, cVar, dVar};
        }

        private e(java.lang.String str, int i) {
        }

        public static org.eclipse.jgit.transport.M.e valueOf(java.lang.String str) {
            return (org.eclipse.jgit.transport.M.e) java.lang.Enum.valueOf(org.eclipse.jgit.transport.M.e.class, str);
        }

        public static org.eclipse.jgit.transport.M.e[] values() {
            org.eclipse.jgit.transport.M.e[] eVarArr = ENUM$VALUES;
            int length = eVarArr.length;
            org.eclipse.jgit.transport.M.e[] eVarArr2 = new org.eclipse.jgit.transport.M.e[length];
            java.lang.System.arraycopy(eVarArr, 0, eVarArr2, 0, length);
            return eVarArr2;
        }

        public abstract java.lang.String getSchemeName();

        public abstract org.eclipse.jgit.transport.M method(java.lang.String str);

        public /* synthetic */ e(java.lang.String str, int i, org.eclipse.jgit.transport.M.e eVar) {
            this(str, i);
        }
    }

    public M(org.eclipse.jgit.transport.M.e eVar) {
        this.a = eVar;
    }

    public static org.eclipse.jgit.transport.M e(r60.InterfaceC1532a interfaceC1532a, java.util.Collection<org.eclipse.jgit.transport.M.e> collection) {
        java.util.Map<java.lang.String, java.util.List<java.lang.String>> mapE = interfaceC1532a.e();
        org.eclipse.jgit.transport.M mMethod = org.eclipse.jgit.transport.M.e.NONE.method("");
        java.util.Iterator<java.util.Map.Entry<java.lang.String, java.util.List<java.lang.String>>> it = mapE.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            java.util.Map.Entry<java.lang.String, java.util.List<java.lang.String>> next = it.next();
            if ("WWW-Authenticate".equalsIgnoreCase(next.getKey())) {
                if (next.getValue() != null) {
                    for (java.lang.String str : next.getValue()) {
                        if (str != null && str.length() != 0) {
                            java.lang.String[] strArrSplit = str.split(c, 2);
                            try {
                                org.eclipse.jgit.transport.M.e eVarValueOf = org.eclipse.jgit.transport.M.e.valueOf(strArrSplit[0].toUpperCase(java.util.Locale.ROOT));
                                if (collection == null || !collection.contains(eVarValueOf)) {
                                    if (mMethod.d().compareTo(eVarValueOf) < 0) {
                                        mMethod = eVarValueOf.method(strArrSplit.length == 1 ? "" : strArrSplit[1]);
                                    }
                                }
                            } catch (java.lang.IllegalArgumentException unused) {
                            }
                        }
                    }
                }
            }
        }
        return mMethod;
    }

    public abstract void a(java.lang.String str, java.lang.String str2);

    public boolean b(org.eclipse.jgit.transport.G1 g1, org.eclipse.jgit.transport.AbstractC1369t abstractC1369t) {
        java.lang.String strG;
        java.lang.String strD;
        if (abstractC1369t != null) {
            org.eclipse.jgit.transport.AbstractC1366s.e eVar = new org.eclipse.jgit.transport.AbstractC1366s.e();
            org.eclipse.jgit.transport.AbstractC1366s.c cVar = new org.eclipse.jgit.transport.AbstractC1366s.c();
            if (!abstractC1369t.h(eVar, cVar) || !abstractC1369t.b(g1, eVar, cVar)) {
                return false;
            }
            strD = eVar.d();
            strG = cVar.d() == null ? null : new java.lang.String(cVar.d());
            cVar.a();
        } else {
            java.lang.String strL = g1.l();
            strG = g1.g();
            strD = strL;
        }
        if (strD == null) {
            return false;
        }
        a(strD, strG);
        return true;
    }

    public abstract void c(r60.InterfaceC1532a interfaceC1532a) throws java.io.IOException;

    public org.eclipse.jgit.transport.M.e d() {
        return this.a;
    }
}
