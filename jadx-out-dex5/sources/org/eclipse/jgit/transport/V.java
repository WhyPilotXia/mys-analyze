package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class V {
    public static final java.lang.String e = "default";
    public static volatile /* synthetic */ int[] g;
    public java.io.File a;
    public java.time.Instant b;
    public java.util.Map<java.lang.String, org.eclipse.jgit.transport.V.b> c = new java.util.HashMap();
    public static final java.util.regex.Pattern d = java.util.regex.Pattern.compile("(\\S+)");
    public static final java.util.TreeMap<java.lang.String, org.eclipse.jgit.transport.V.c> f = new org.eclipse.jgit.transport.V.a();

    public class a extends java.util.TreeMap<java.lang.String, org.eclipse.jgit.transport.V.c> {
        public static final long a = -4285910831814853334L;

        public a() {
            put("machine", org.eclipse.jgit.transport.V.c.MACHINE);
            put(rs.C1539a.h, org.eclipse.jgit.transport.V.c.LOGIN);
            put("password", org.eclipse.jgit.transport.V.c.PASSWORD);
            put("default", org.eclipse.jgit.transport.V.c.DEFAULT);
            put(com.mihoyo.platform.account.miyosummer.constant.LoginFragmentsKt.ARG_PARAM_ACCOUNT, org.eclipse.jgit.transport.V.c.ACCOUNT);
            put("macdef", org.eclipse.jgit.transport.V.c.MACDEF);
        }
    }

    public static class b {
        public java.lang.String a;
        public char[] b;
        public java.lang.String c;
        public java.lang.String d;
        public java.lang.String e;
        public java.lang.String f;

        public boolean a() {
            return (this.a == null || this.b == null || this.c == null) ? false : true;
        }
    }

    public enum c {
        COMMAND,
        MACHINE,
        LOGIN,
        PASSWORD,
        DEFAULT,
        ACCOUNT,
        MACDEF;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static org.eclipse.jgit.transport.V.c[] valuesCustom() {
            org.eclipse.jgit.transport.V.c[] cVarArrValuesCustom = values();
            int length = cVarArrValuesCustom.length;
            org.eclipse.jgit.transport.V.c[] cVarArr = new org.eclipse.jgit.transport.V.c[length];
            java.lang.System.arraycopy(cVarArrValuesCustom, 0, cVarArr, 0, length);
            return cVarArr;
        }
    }

    public V() {
        java.io.File fileB = b();
        this.a = fileB;
        if (fileB != null) {
            e();
        }
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = g;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[org.eclipse.jgit.transport.V.c.valuesCustom().length];
        try {
            iArr2[org.eclipse.jgit.transport.V.c.ACCOUNT.ordinal()] = 6;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.V.c.COMMAND.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.V.c.DEFAULT.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.V.c.LOGIN.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.V.c.MACDEF.ordinal()] = 7;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.V.c.MACHINE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused6) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.V.c.PASSWORD.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused7) {
        }
        g = iArr2;
        return iArr2;
    }

    public static java.io.File b() {
        java.io.File fileL0 = v60.AbstractC1745f.f.l0();
        java.io.File file = new java.io.File(fileL0, ".netrc");
        if (file.exists()) {
            return file;
        }
        java.io.File file2 = new java.io.File(fileL0, "_netrc");
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    public java.util.Collection<org.eclipse.jgit.transport.V.b> c() {
        return this.c.values();
    }

    public org.eclipse.jgit.transport.V.b d(java.lang.String str) {
        java.io.File file = this.a;
        if (file == null) {
            return null;
        }
        if (!this.b.equals(v60.AbstractC1745f.f.E(file))) {
            e();
        }
        org.eclipse.jgit.transport.V.b bVar = this.c.get(str);
        return bVar == null ? this.c.get("default") : bVar;
    }

    public final void e() {
        this.c.clear();
        this.b = v60.AbstractC1745f.f.E(this.a);
        java.lang.Throwable th = null;
        try {
            java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(new java.io.FileInputStream(this.a), java.nio.charset.StandardCharsets.UTF_8));
            try {
                org.eclipse.jgit.transport.V.b bVar = new org.eclipse.jgit.transport.V.b();
                org.eclipse.jgit.transport.V.c cVar = org.eclipse.jgit.transport.V.c.COMMAND;
                java.util.regex.Matcher matcher = d.matcher("");
                while (true) {
                    java.lang.String str = "";
                    while (true) {
                        java.lang.String line = bufferedReader.readLine();
                        if (line == null) {
                            if (bVar.e != null && bVar.f == null) {
                                bVar.f = str;
                            }
                            if (bVar.a()) {
                                this.c.put(bVar.c, bVar);
                            }
                            bufferedReader.close();
                            return;
                        }
                        if (bVar.e == null || bVar.f != null) {
                            matcher.reset(line);
                            while (matcher.find()) {
                                java.lang.String lowerCase = matcher.group().toLowerCase(java.util.Locale.ROOT);
                                if (!lowerCase.startsWith("#")) {
                                    org.eclipse.jgit.transport.V.c cVar2 = f.get(lowerCase);
                                    if (cVar2 == null) {
                                        cVar2 = org.eclipse.jgit.transport.V.c.COMMAND;
                                    }
                                    switch (a()[cVar2.ordinal()]) {
                                        case 2:
                                            if (bVar.c != null && bVar.a()) {
                                                this.c.put(bVar.c, bVar);
                                                bVar = new org.eclipse.jgit.transport.V.b();
                                            }
                                            if (matcher.find()) {
                                                bVar.c = matcher.group();
                                            }
                                            org.eclipse.jgit.transport.V.c cVar3 = org.eclipse.jgit.transport.V.c.COMMAND;
                                            break;
                                        case 3:
                                            if (bVar.a != null && bVar.a()) {
                                                this.c.put(bVar.c, bVar);
                                                bVar = new org.eclipse.jgit.transport.V.b();
                                            }
                                            if (matcher.find()) {
                                                bVar.a = matcher.group();
                                            }
                                            org.eclipse.jgit.transport.V.c cVar4 = org.eclipse.jgit.transport.V.c.COMMAND;
                                            break;
                                        case 4:
                                            if (bVar.b != null && bVar.a()) {
                                                this.c.put(bVar.c, bVar);
                                                bVar = new org.eclipse.jgit.transport.V.b();
                                            }
                                            if (matcher.find()) {
                                                bVar.b = matcher.group().toCharArray();
                                            }
                                            org.eclipse.jgit.transport.V.c cVar5 = org.eclipse.jgit.transport.V.c.COMMAND;
                                            break;
                                        case 5:
                                            if (bVar.c != null && bVar.a()) {
                                                this.c.put(bVar.c, bVar);
                                                bVar = new org.eclipse.jgit.transport.V.b();
                                            }
                                            bVar.c = "default";
                                            org.eclipse.jgit.transport.V.c cVar6 = org.eclipse.jgit.transport.V.c.COMMAND;
                                            break;
                                        case 6:
                                            if (bVar.d != null && bVar.a()) {
                                                this.c.put(bVar.c, bVar);
                                                bVar = new org.eclipse.jgit.transport.V.b();
                                            }
                                            if (matcher.find()) {
                                                bVar.d = matcher.group();
                                            }
                                            org.eclipse.jgit.transport.V.c cVar7 = org.eclipse.jgit.transport.V.c.COMMAND;
                                            break;
                                        case 7:
                                            if (bVar.e != null && bVar.a()) {
                                                this.c.put(bVar.c, bVar);
                                                bVar = new org.eclipse.jgit.transport.V.b();
                                            }
                                            if (matcher.find()) {
                                                bVar.e = matcher.group();
                                            }
                                            org.eclipse.jgit.transport.V.c cVar8 = org.eclipse.jgit.transport.V.c.COMMAND;
                                            break;
                                    }
                                } else {
                                    matcher.reset("");
                                }
                            }
                        } else {
                            if (line.length() == 0) {
                                break;
                            }
                            str = java.lang.String.valueOf(str) + line + b60.C0535b.h;
                        }
                    }
                    bVar.f = str;
                }
            } catch (java.lang.Throwable th2) {
                bufferedReader.close();
                throw th2;
            }
        } catch (java.lang.Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null != th3) {
                try {
                    th.addSuppressed(th3);
                } catch (java.io.IOException e2) {
                    throw new java.lang.RuntimeException(e2);
                }
            }
            throw null;
        }
    }

    public V(java.io.File file) {
        this.a = file;
        e();
    }
}
