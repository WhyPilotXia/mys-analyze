package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class j2 {
    public static final org.eclipse.jgit.transport.j2 s = new org.eclipse.jgit.transport.j2.e(null);
    public static final java.lang.String t = "jets3t-crypto-ver";
    public static final java.lang.String u = "jets3t-crypto-alg";

    public static class a extends org.eclipse.jgit.transport.j2.f {
        public static final java.lang.String C = "1";

        public a(java.lang.String str, java.lang.String str2) throws java.security.GeneralSecurityException {
            super(i(str, str2));
            if (!java.util.regex.Pattern.compile(org.eclipse.jgit.transport.j2.g.q).matcher(this.x.toUpperCase(java.util.Locale.ROOT)).matches()) {
                throw new java.security.GeneralSecurityException(P50.a.d().H3);
            }
        }

        public static java.util.Properties i(java.lang.String str, java.lang.String str2) {
            java.util.Properties properties = new java.util.Properties();
            properties.put(org.eclipse.jgit.transport.C1328f.c.d, str);
            properties.put(org.eclipse.jgit.transport.C1328f.c.e, "1");
            properties.put("password", str2);
            properties.put(java.lang.String.valueOf(str) + org.eclipse.jgit.transport.j2.d.d, str);
            properties.put(java.lang.String.valueOf(str) + org.eclipse.jgit.transport.j2.d.e, str);
            properties.put(java.lang.String.valueOf(str) + org.eclipse.jgit.transport.j2.d.g, org.eclipse.jgit.transport.j2.g.m);
            properties.put(java.lang.String.valueOf(str) + org.eclipse.jgit.transport.j2.d.f, org.eclipse.jgit.transport.j2.g.l);
            properties.put(java.lang.String.valueOf(str) + org.eclipse.jgit.transport.j2.d.h, org.eclipse.jgit.transport.j2.g.n);
            return properties;
        }
    }

    public static class b extends org.eclipse.jgit.transport.j2.f {
        public static final java.lang.String C = "2";

        public b(java.util.Properties properties) throws java.security.GeneralSecurityException {
            super(properties);
        }
    }

    public static class c extends org.eclipse.jgit.transport.j2 {
        public static final int A = 5000;
        public static final int B = 32;
        public static final byte[] C = {-92, U20.D.j, -56, 52, -42, -107, -13, 19};
        public static final byte[] D = new byte[16];
        public static final java.lang.String E = "2";
        public static final java.lang.String y = "2";
        public static final java.lang.String z = "PBEWithMD5AndDES";
        public final java.lang.String v;
        public final javax.crypto.SecretKey w;
        public final java.security.spec.AlgorithmParameterSpec x;

        public c(java.lang.String str, java.lang.String str2) throws java.security.GeneralSecurityException {
            this.v = str;
            javax.crypto.Cipher cipherA = org.eclipse.jgit.transport.P.a(str);
            java.lang.String upperCase = str.toUpperCase(java.util.Locale.ROOT);
            if (!upperCase.startsWith("PBE")) {
                throw new java.security.GeneralSecurityException(P50.a.d().H3);
            }
            char[] charArray = str2.toCharArray();
            byte[] bArr = C;
            javax.crypto.SecretKey secretKeyGenerateSecret = javax.crypto.SecretKeyFactory.getInstance(str).generateSecret(new javax.crypto.spec.PBEKeySpec(charArray, bArr, 5000, 32));
            this.w = secretKeyGenerateSecret;
            if (upperCase.contains("AES")) {
                this.x = new javax.crypto.spec.PBEParameterSpec(bArr, 5000, new javax.crypto.spec.IvParameterSpec(D));
            } else {
                this.x = new javax.crypto.spec.PBEParameterSpec(bArr, 5000);
            }
            cipherA.init(1, secretKeyGenerateSecret, this.x);
            cipherA.doFinal();
        }

        @Override // org.eclipse.jgit.transport.j2
        public java.io.InputStream a(java.io.InputStream inputStream) throws java.security.InvalidKeyException, java.io.IOException, java.security.InvalidAlgorithmParameterException {
            try {
                javax.crypto.Cipher cipherA = org.eclipse.jgit.transport.P.a(this.v);
                cipherA.init(2, this.w, this.x);
                return new javax.crypto.CipherInputStream(inputStream, cipherA);
            } catch (java.security.GeneralSecurityException e) {
                throw c(e);
            }
        }

        @Override // org.eclipse.jgit.transport.j2
        public java.io.OutputStream b(java.io.OutputStream outputStream) throws java.security.InvalidKeyException, java.io.IOException, java.security.InvalidAlgorithmParameterException {
            try {
                javax.crypto.Cipher cipherA = org.eclipse.jgit.transport.P.a(this.v);
                cipherA.init(1, this.w, this.x);
                return new javax.crypto.CipherOutputStream(outputStream, cipherA);
            } catch (java.security.GeneralSecurityException e) {
                throw c(e);
            }
        }

        @Override // org.eclipse.jgit.transport.j2
        public void e(java.net.HttpURLConnection httpURLConnection, java.lang.String str) {
            httpURLConnection.setRequestProperty(java.lang.String.valueOf(str) + org.eclipse.jgit.transport.j2.t, "2");
            httpURLConnection.setRequestProperty(java.lang.String.valueOf(str) + org.eclipse.jgit.transport.j2.u, this.v);
        }

        @Override // org.eclipse.jgit.transport.j2
        public void g(java.net.HttpURLConnection httpURLConnection, java.lang.String str) throws java.io.IOException {
            h(httpURLConnection, str, "2", this.v);
        }
    }

    public interface d {
        public static final java.lang.String a = "jgit-crypto-profile";
        public static final java.lang.String b = "jgit-crypto-version";
        public static final java.lang.String c = "jgit-crypto-context";
        public static final java.lang.String d = ".algo";
        public static final java.lang.String e = ".key.algo";
        public static final java.lang.String f = ".key.size";
        public static final java.lang.String g = ".key.iter";
        public static final java.lang.String h = ".key.salt";
    }

    public static class e extends org.eclipse.jgit.transport.j2 {
        public e() {
        }

        @Override // org.eclipse.jgit.transport.j2
        public java.io.InputStream a(java.io.InputStream inputStream) {
            return inputStream;
        }

        @Override // org.eclipse.jgit.transport.j2
        public java.io.OutputStream b(java.io.OutputStream outputStream) {
            return outputStream;
        }

        @Override // org.eclipse.jgit.transport.j2
        public void e(java.net.HttpURLConnection httpURLConnection, java.lang.String str) {
        }

        @Override // org.eclipse.jgit.transport.j2
        public void g(java.net.HttpURLConnection httpURLConnection, java.lang.String str) throws java.io.IOException {
            h(httpURLConnection, str, "", "");
        }

        public /* synthetic */ e(org.eclipse.jgit.transport.j2.e eVar) {
            this();
        }
    }

    public static abstract class f extends org.eclipse.jgit.transport.j2 implements org.eclipse.jgit.transport.j2.d, org.eclipse.jgit.transport.j2.g {
        public volatile java.lang.String A;
        public volatile javax.crypto.Cipher B;
        public final java.lang.String v;
        public final java.lang.String w;
        public final java.lang.String x;
        public final java.lang.String y;
        public final javax.crypto.SecretKey z;

        public f(java.util.Properties properties) throws java.security.GeneralSecurityException, java.lang.NumberFormatException {
            java.lang.String property = properties.getProperty(org.eclipse.jgit.transport.C1328f.c.d);
            this.v = property;
            this.w = properties.getProperty(org.eclipse.jgit.transport.C1328f.c.e);
            java.lang.String property2 = properties.getProperty("password");
            java.lang.String property3 = properties.getProperty(java.lang.String.valueOf(property) + org.eclipse.jgit.transport.j2.d.d, "PBEWithMD5AndDES");
            this.x = property3;
            java.lang.String property4 = properties.getProperty(java.lang.String.valueOf(property) + org.eclipse.jgit.transport.j2.d.e, "PBEWithMD5AndDES");
            java.lang.String property5 = properties.getProperty(java.lang.String.valueOf(property) + org.eclipse.jgit.transport.j2.d.f, org.eclipse.jgit.transport.j2.g.l);
            java.lang.String property6 = properties.getProperty(java.lang.String.valueOf(property) + org.eclipse.jgit.transport.j2.d.g, org.eclipse.jgit.transport.j2.g.m);
            java.lang.String property7 = properties.getProperty(java.lang.String.valueOf(property) + org.eclipse.jgit.transport.j2.d.h, org.eclipse.jgit.transport.j2.g.n);
            javax.crypto.Cipher cipherA = org.eclipse.jgit.transport.P.a(property3);
            javax.crypto.SecretKeyFactory secretKeyFactory = javax.crypto.SecretKeyFactory.getInstance(property4);
            try {
                int i = java.lang.Integer.parseInt(property5);
                try {
                    try {
                        javax.crypto.SecretKey secretKeyGenerateSecret = secretKeyFactory.generateSecret(new javax.crypto.spec.PBEKeySpec(property2.toCharArray(), v60.C1762x.a(property7.replaceAll(org.eclipse.jgit.transport.j2.g.p, "")), java.lang.Integer.parseInt(property6), i));
                        java.lang.String upperCase = property3.toUpperCase(java.util.Locale.ROOT);
                        java.util.regex.Matcher matcher = java.util.regex.Pattern.compile(org.eclipse.jgit.transport.j2.g.q).matcher(upperCase);
                        java.util.regex.Matcher matcher2 = java.util.regex.Pattern.compile(org.eclipse.jgit.transport.j2.g.r).matcher(upperCase);
                        if (matcher.matches()) {
                            this.y = property3;
                            this.z = secretKeyGenerateSecret;
                        } else {
                            if (!matcher2.find()) {
                                throw new java.security.GeneralSecurityException(java.text.MessageFormat.format(P50.a.d().ld, property3));
                            }
                            java.lang.String strGroup = matcher2.group(1);
                            this.y = strGroup;
                            this.z = new javax.crypto.spec.SecretKeySpec(secretKeyGenerateSecret.getEncoded(), strGroup);
                        }
                        cipherA.init(1, this.z);
                        cipherA.doFinal();
                    } catch (java.lang.Exception e) {
                        throw org.eclipse.jgit.transport.j2.f(org.eclipse.jgit.transport.j2.d.h + property7, e);
                    }
                } catch (java.lang.Exception e2) {
                    throw org.eclipse.jgit.transport.j2.f(org.eclipse.jgit.transport.j2.d.g + property6, e2);
                }
            } catch (java.lang.Exception e3) {
                throw org.eclipse.jgit.transport.j2.f(org.eclipse.jgit.transport.j2.d.f + property5, e3);
            }
        }

        @Override // org.eclipse.jgit.transport.j2
        public java.io.InputStream a(java.io.InputStream inputStream) throws java.io.IOException {
            try {
                return new javax.crypto.CipherInputStream(inputStream, this.B);
            } finally {
                this.B = null;
            }
        }

        @Override // org.eclipse.jgit.transport.j2
        public java.io.OutputStream b(java.io.OutputStream outputStream) throws java.security.InvalidKeyException, java.io.IOException {
            try {
                javax.crypto.Cipher cipherA = org.eclipse.jgit.transport.P.a(this.x);
                cipherA.init(1, this.z);
                java.security.AlgorithmParameters parameters = cipherA.getParameters();
                if (parameters == null) {
                    this.A = "";
                } else {
                    this.A = v60.C1740a.e(parameters.getEncoded());
                }
                return new javax.crypto.CipherOutputStream(outputStream, cipherA);
            } catch (java.lang.Exception e) {
                throw c(e);
            }
        }

        @Override // org.eclipse.jgit.transport.j2
        public void e(java.net.HttpURLConnection httpURLConnection, java.lang.String str) throws java.io.IOException {
            httpURLConnection.setRequestProperty(java.lang.String.valueOf(str) + org.eclipse.jgit.transport.j2.d.a, this.v);
            httpURLConnection.setRequestProperty(java.lang.String.valueOf(str) + org.eclipse.jgit.transport.j2.d.b, this.w);
            httpURLConnection.setRequestProperty(java.lang.String.valueOf(str) + org.eclipse.jgit.transport.j2.d.c, this.A);
        }

        @Override // org.eclipse.jgit.transport.j2
        public void g(java.net.HttpURLConnection httpURLConnection, java.lang.String str) throws java.security.NoSuchAlgorithmException, java.io.IOException, java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
            java.lang.String headerField = httpURLConnection.getHeaderField(java.lang.String.valueOf(str) + org.eclipse.jgit.transport.j2.d.a);
            java.lang.String headerField2 = httpURLConnection.getHeaderField(java.lang.String.valueOf(str) + org.eclipse.jgit.transport.j2.d.b);
            java.lang.String headerField3 = httpURLConnection.getHeaderField(java.lang.String.valueOf(str) + org.eclipse.jgit.transport.j2.d.c);
            if (headerField == null) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().G3, org.eclipse.jgit.transport.j2.d.a));
            }
            if (headerField2 == null) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().G3, org.eclipse.jgit.transport.j2.d.b));
            }
            if (headerField3 == null) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().G3, org.eclipse.jgit.transport.j2.d.c));
            }
            if (!this.v.equals(headerField)) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().ld, headerField));
            }
            if (!this.w.equals(headerField2)) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().md, headerField2));
            }
            try {
                this.B = org.eclipse.jgit.transport.P.a(this.x);
                if (headerField3.isEmpty()) {
                    this.B.init(2, this.z);
                    return;
                }
                java.security.AlgorithmParameters algorithmParameters = java.security.AlgorithmParameters.getInstance(this.y);
                algorithmParameters.init(v60.C1740a.a(headerField3));
                this.B.init(2, this.z, algorithmParameters);
            } catch (java.lang.Exception e) {
                throw c(e);
            }
        }
    }

    public interface g {
        public static final java.lang.String i = "0";
        public static final java.lang.String j = "PBEWithMD5AndDES";
        public static final java.lang.String k = "PBEWithMD5AndDES";
        public static final java.lang.String l = java.lang.Integer.toString(32);
        public static final java.lang.String m = java.lang.Integer.toString(5000);
        public static final java.lang.String n = v60.C1762x.b(org.eclipse.jgit.transport.j2.c.C);
        public static final java.lang.String o = "";
        public static final java.lang.String p = "\\s+";
        public static final java.lang.String q = "(PBE).*(WITH).+(AND).+";
        public static final java.lang.String r = "(.+)/(.+)/(.+)";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static org.eclipse.jgit.transport.j2 d(java.util.Properties properties) throws java.security.GeneralSecurityException {
        java.lang.String property = properties.getProperty(org.eclipse.jgit.transport.C1328f.c.d, "PBEWithMD5AndDES");
        java.lang.String property2 = properties.getProperty(org.eclipse.jgit.transport.C1328f.c.e, "0");
        java.lang.String property3 = properties.getProperty("password");
        if (property3 == null) {
            return s;
        }
        switch (property2.hashCode()) {
            case 48:
                if (property2.equals("0")) {
                    return new org.eclipse.jgit.transport.j2.c(property, property3);
                }
                break;
            case 49:
                if (property2.equals("1")) {
                    return new org.eclipse.jgit.transport.j2.a(property, property3);
                }
                break;
            case 50:
                if (property2.equals("2")) {
                    return new org.eclipse.jgit.transport.j2.b(properties);
                }
                break;
        }
        throw new java.security.GeneralSecurityException(java.text.MessageFormat.format(P50.a.d().md, property2));
    }

    public static java.security.GeneralSecurityException f(java.lang.String str, java.lang.Throwable th) {
        java.security.GeneralSecurityException generalSecurityException = new java.security.GeneralSecurityException(java.text.MessageFormat.format(P50.a.d().G3, str));
        generalSecurityException.initCause(th);
        return generalSecurityException;
    }

    public abstract java.io.InputStream a(java.io.InputStream inputStream) throws java.io.IOException;

    public abstract java.io.OutputStream b(java.io.OutputStream outputStream) throws java.io.IOException;

    public java.io.IOException c(java.lang.Throwable th) {
        return new java.io.IOException(java.text.MessageFormat.format(P50.a.d().G3, th.getMessage()), th);
    }

    public abstract void e(java.net.HttpURLConnection httpURLConnection, java.lang.String str) throws java.io.IOException;

    public abstract void g(java.net.HttpURLConnection httpURLConnection, java.lang.String str) throws java.io.IOException;

    public void h(java.net.HttpURLConnection httpURLConnection, java.lang.String str, java.lang.String str2, java.lang.String str3) throws java.io.IOException {
        java.lang.String headerField = httpURLConnection.getHeaderField(java.lang.String.valueOf(str) + t);
        if (headerField == null) {
            headerField = "";
        }
        if (!str2.equals(headerField)) {
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().md, headerField));
        }
        java.lang.String headerField2 = httpURLConnection.getHeaderField(java.lang.String.valueOf(str) + u);
        java.lang.String str4 = headerField2 != null ? headerField2 : "";
        if (!str3.equalsIgnoreCase(str4)) {
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().ld, str4));
        }
    }
}
