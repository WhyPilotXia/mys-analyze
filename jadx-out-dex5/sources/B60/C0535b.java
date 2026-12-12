package b60;

/* renamed from: b60.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0535b {
    public static final java.lang.String f = "#HttpOnly_";
    public static final java.lang.String g = "\t";
    public static final java.lang.String h = "\n";
    public static final int i = 4;
    public static final int j = 500;
    public static final R60.c k = R60.e.l(b60.C0535b.class);
    public final java.nio.file.Path a;
    public U50.G b;
    public byte[] c;
    public final java.util.Date d;
    public java.util.Set<java.net.HttpCookie> e;

    public C0535b(java.nio.file.Path path) {
        this(path, new java.util.Date());
    }

    public static byte[] d(byte[] bArr) {
        return e60.C0805v.f().digest(bArr);
    }

    public static java.util.Set<java.net.HttpCookie> e(java.util.Set<java.net.HttpCookie> set, @A50.b java.util.Set<java.net.HttpCookie> set2) {
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet(set);
        if (set2 != null) {
            linkedHashSet.addAll(set2);
        }
        return linkedHashSet;
    }

    public static java.util.Set<java.net.HttpCookie> f(@A50.a byte[] bArr, @A50.a java.util.Date date) throws java.io.IOException, java.lang.IllegalArgumentException {
        java.lang.String strF = v60.O.f(java.nio.charset.StandardCharsets.US_ASCII, bArr);
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        try {
            java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.StringReader(strF));
            while (true) {
                try {
                    java.lang.String line = bufferedReader.readLine();
                    if (line == null) {
                        return linkedHashSet;
                    }
                    java.net.HttpCookie httpCookieG = g(line, date);
                    if (httpCookieG != null) {
                        linkedHashSet.add(httpCookieG);
                    }
                } finally {
                    bufferedReader.close();
                }
            }
        } finally {
        }
    }

    public static java.net.HttpCookie g(@A50.a java.lang.String str, @A50.a java.util.Date date) {
        if (str.isEmpty() || (str.startsWith("#") && !str.startsWith(f))) {
            return null;
        }
        java.lang.String[] strArrSplit = str.split(g, 7);
        if (strArrSplit == null) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().H2, str));
        }
        if (strArrSplit.length < 7) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().I2, java.lang.Integer.valueOf(strArrSplit.length), str));
        }
        java.net.HttpCookie httpCookie = new java.net.HttpCookie(strArrSplit[5], strArrSplit[6]);
        java.lang.String strSubstring = strArrSplit[0];
        if (strSubstring.startsWith(f)) {
            httpCookie.setHttpOnly(true);
            strSubstring = strSubstring.substring(10);
        }
        if (strSubstring.startsWith(".")) {
            strSubstring = strSubstring.substring(1);
        }
        httpCookie.setDomain(strSubstring);
        httpCookie.setPath(strArrSplit[2]);
        httpCookie.setSecure(java.lang.Boolean.parseBoolean(strArrSplit[3]));
        long j2 = (java.lang.Long.parseLong(strArrSplit[4]) - date.getTime()) / 1000;
        if (j2 <= 0) {
            return null;
        }
        httpCookie.setMaxAge(j2);
        return httpCookie;
    }

    public static void h(@A50.a java.io.Writer writer, @A50.a java.util.Collection<java.net.HttpCookie> collection, @A50.a java.net.URL url, @A50.a java.util.Date date) throws java.io.IOException {
        java.util.Iterator<java.net.HttpCookie> it = collection.iterator();
        while (it.hasNext()) {
            j(writer, it.next(), url, date);
        }
    }

    public static void j(@A50.a java.io.Writer writer, @A50.a java.net.HttpCookie httpCookie, @A50.a java.net.URL url, @A50.a java.util.Date date) throws java.io.IOException {
        java.lang.String str;
        if (httpCookie.getMaxAge() <= 0) {
            return;
        }
        java.lang.String str2 = httpCookie.isHttpOnly() ? f : "";
        if (httpCookie.getDomain() != null) {
            str = str2 + httpCookie.getDomain();
        } else {
            str = str2 + url.getHost();
        }
        writer.write(str);
        writer.write(g);
        writer.write("TRUE");
        writer.write(g);
        java.lang.String path = httpCookie.getPath();
        if (path == null) {
            path = url.getPath();
        }
        writer.write(path);
        writer.write(g);
        writer.write(java.lang.Boolean.toString(httpCookie.getSecure()).toUpperCase());
        writer.write(g);
        writer.write(java.lang.String.valueOf(date.getTime() + (httpCookie.getMaxAge() * 1000)));
        writer.write(g);
        writer.write(httpCookie.getName());
        writer.write(g);
        writer.write(httpCookie.getValue());
        writer.write(h);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public java.util.Set<java.net.HttpCookie> a(boolean z) {
        if (this.e == null || z) {
            try {
                java.util.Set<java.net.HttpCookie> setF = f(b(), this.d);
                java.util.Set<java.net.HttpCookie> set = this.e;
                if (set != null) {
                    this.e = e(setF, set);
                } else {
                    this.e = setF;
                }
                return this.e;
            } catch (java.io.IOException e) {
                e = e;
                k.s(java.text.MessageFormat.format(P50.a.d().N2, this.a), e);
                if (this.e == null) {
                    this.e = new java.util.LinkedHashSet();
                }
                return this.e;
            } catch (java.lang.IllegalArgumentException e2) {
                e = e2;
                k.s(java.text.MessageFormat.format(P50.a.d().N2, this.a), e);
                if (this.e == null) {
                }
                return this.e;
            }
        }
        return this.e;
    }

    public final byte[] b() throws java.io.IOException {
        java.io.File file = c().toFile();
        int i2 = 0;
        if (!file.exists()) {
            k.i(java.text.MessageFormat.format(P50.a.d().p7, file.getAbsolutePath()));
            return new byte[0];
        }
        while (true) {
            U50.G g2 = this.b;
            U50.G gN = U50.G.n(file);
            try {
                byte[] bArrD = v60.A.d(file);
                byte[] bArrD2 = d(bArrD);
                if (!java.util.Arrays.equals(this.c, bArrD2)) {
                    this.b = gN;
                    this.c = bArrD2;
                } else if (g2.a(gN)) {
                    g2.q(gN);
                } else {
                    this.b = gN;
                }
                return bArrD;
            } catch (java.io.FileNotFoundException e) {
                throw e;
            } catch (java.io.IOException e2) {
                if (!v60.C1758t.r(e2) || i2 >= 5) {
                    throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().Q0, c()), e2);
                }
                R60.c cVar = k;
                if (cVar.f()) {
                    cVar.d(java.text.MessageFormat.format(P50.a.d().D1, java.lang.Integer.valueOf(i2)), e2);
                }
                i2++;
            }
        }
    }

    public java.nio.file.Path c() {
        return this.a;
    }

    public void i(java.net.URL url) throws java.lang.InterruptedException, java.io.IOException {
        try {
            byte[] bArrB = b();
            if (bArrB != null) {
                k.G("Reading the underlying cookie file '{}' as it has been modified since the last access", this.a);
                this.e = e(f(bArrB, this.d), this.e);
            }
        } catch (java.io.FileNotFoundException unused) {
        }
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        try {
            java.io.OutputStreamWriter outputStreamWriter = new java.io.OutputStreamWriter(byteArrayOutputStream, java.nio.charset.StandardCharsets.US_ASCII);
            try {
                h(outputStreamWriter, this.e, url, this.d);
                outputStreamWriter.close();
                U50.C0386e0 c0386e0 = new U50.C0386e0(this.a.toFile());
                for (int i2 = 0; i2 < 4; i2++) {
                    if (c0386e0.l()) {
                        try {
                            c0386e0.q(true);
                            c0386e0.w(byteArrayOutputStream.toByteArray());
                            if (c0386e0.c()) {
                                return;
                            } else {
                                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().g0, this.a));
                            }
                        } finally {
                            c0386e0.s();
                        }
                    }
                    java.lang.Thread.sleep(500L);
                }
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().C0, c0386e0));
            } catch (java.lang.Throwable th) {
                outputStreamWriter.close();
                throw th;
            }
        } finally {
        }
    }

    public C0535b(java.nio.file.Path path, java.util.Date date) {
        this.e = null;
        this.a = path;
        this.b = U50.G.s;
        this.d = date;
    }
}
