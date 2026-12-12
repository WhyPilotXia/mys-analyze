package F60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d {
    public static final java.util.regex.Pattern a = java.util.regex.Pattern.compile("(?i)\\bcharset=\\s*(?:[\"'])?([^\\s,;\"']*)");
    public static final java.nio.charset.Charset b;
    public static final java.lang.String c;
    public static final int d = 5120;
    public static final int e = 32768;
    public static final char[] f;
    public static final int g = 32;

    public static class a {
        public final java.lang.String a;
        public final boolean b;

        public a(java.lang.String str, boolean z) {
            this.a = str;
            this.b = z;
        }
    }

    static {
        java.nio.charset.Charset charsetForName = java.nio.charset.Charset.forName("UTF-8");
        b = charsetForName;
        c = charsetForName.name();
        f = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    }

    public static void a(java.io.InputStream inputStream, java.io.OutputStream outputStream) throws java.io.IOException {
        byte[] bArr = new byte[32768];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    @javax.annotation.Nullable
    public static F60.d.a b(java.nio.ByteBuffer byteBuffer) {
        byteBuffer.mark();
        byte[] bArr = new byte[4];
        if (byteBuffer.remaining() >= 4) {
            byteBuffer.get(bArr);
            byteBuffer.rewind();
        }
        byte b2 = bArr[0];
        if ((b2 == 0 && bArr[1] == 0 && bArr[2] == -2 && bArr[3] == -1) || (b2 == -1 && bArr[1] == -2 && bArr[2] == 0 && bArr[3] == 0)) {
            return new F60.d.a("UTF-32", false);
        }
        if ((b2 == -2 && bArr[1] == -1) || (b2 == -1 && bArr[1] == -2)) {
            return new F60.d.a("UTF-16", false);
        }
        if (b2 == -17 && bArr[1] == -69 && bArr[2] == -65) {
            return new F60.d.a("UTF-8", true);
        }
        return null;
    }

    public static java.nio.ByteBuffer c() {
        return java.nio.ByteBuffer.allocate(0);
    }

    @javax.annotation.Nullable
    public static java.lang.String d(@javax.annotation.Nullable java.lang.String str) {
        if (str == null) {
            return null;
        }
        java.util.regex.Matcher matcher = a.matcher(str);
        if (matcher.find()) {
            return l(matcher.group(1).trim().replace("charset=", ""));
        }
        return null;
    }

    public static H60.f e(java.io.File file, @javax.annotation.Nullable java.lang.String str, java.lang.String str2) throws java.io.IOException {
        return f(file, str, str2, org.jsoup.parser.g.c());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static H60.f f(java.io.File file, @javax.annotation.Nullable java.lang.String str, java.lang.String str2, org.jsoup.parser.g gVar) throws java.io.IOException {
        java.io.InputStream fileInputStream = new java.io.FileInputStream(file);
        java.lang.String strA = G60.d.a(file.getName());
        if (strA.endsWith(".gz") || strA.endsWith(".z")) {
            try {
                if (fileInputStream.read() == 31) {
                    boolean z = fileInputStream.read() == 139;
                    fileInputStream = z ? new java.util.zip.GZIPInputStream(new java.io.FileInputStream(file)) : new java.io.FileInputStream(file);
                }
            } finally {
                fileInputStream.close();
            }
        }
        return j(fileInputStream, str, str2, gVar);
    }

    public static H60.f g(@javax.annotation.WillClose java.io.InputStream inputStream, @javax.annotation.Nullable java.lang.String str, java.lang.String str2) throws java.io.IOException {
        return j(inputStream, str, str2, org.jsoup.parser.g.c());
    }

    public static H60.f h(@javax.annotation.WillClose java.io.InputStream inputStream, @javax.annotation.Nullable java.lang.String str, java.lang.String str2, org.jsoup.parser.g gVar) throws java.io.IOException {
        return j(inputStream, str, str2, gVar);
    }

    public static java.lang.String i() {
        java.lang.StringBuilder sbB = G60.f.b();
        java.util.Random random = new java.util.Random();
        for (int i = 0; i < 32; i++) {
            char[] cArr = f;
            sbB.append(cArr[random.nextInt(cArr.length)]);
        }
        return G60.f.q(sbB);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static H60.f j(@javax.annotation.Nullable @javax.annotation.WillClose java.io.InputStream inputStream, @javax.annotation.Nullable java.lang.String str, java.lang.String str2, org.jsoup.parser.g gVar) throws java.io.IOException {
        H60.u uVarS0;
        if (inputStream == null) {
            return new H60.f(str2);
        }
        G60.a aVarD = G60.a.d(inputStream, 32768, 0);
        try {
            aVarD.mark(32768);
            java.nio.ByteBuffer byteBufferK = k(aVarD, 5119);
            boolean z = aVarD.read() == -1;
            aVarD.reset();
            F60.d.a aVarB = b(byteBufferK);
            if (aVarB != null) {
                str = aVarB.a;
            }
            H60.f fVarM = null;
            if (str == null) {
                try {
                    java.nio.CharBuffer charBufferDecode = b.decode(byteBufferK);
                    H60.f fVarM2 = charBufferDecode.hasArray() ? gVar.m(new java.io.CharArrayReader(charBufferDecode.array(), charBufferDecode.arrayOffset(), charBufferDecode.limit()), str2) : gVar.n(charBufferDecode.toString(), str2);
                    java.util.Iterator<H60.j> it = fVarM2.v2("meta[http-equiv=content-type], meta[charset]").iterator();
                    java.lang.String strI = null;
                    while (it.hasNext()) {
                        H60.j next = it.next();
                        if (next.D("http-equiv")) {
                            strI = d(next.i("content"));
                        }
                        if (strI == null && next.D("charset")) {
                            strI = next.i("charset");
                        }
                        if (strI != null) {
                            break;
                        }
                    }
                    if (strI == null && fVarM2.p() > 0) {
                        H60.p pVarO = fVarM2.o(0);
                        if (pVarO instanceof H60.u) {
                            uVarS0 = (H60.u) pVarO;
                        } else if (pVarO instanceof H60.d) {
                            H60.d dVar = (H60.d) pVarO;
                            uVarS0 = dVar.v0() ? dVar.s0() : null;
                        }
                        if (uVarS0 != null && uVarS0.v0().equalsIgnoreCase("xml")) {
                            strI = uVarS0.i("encoding");
                        }
                    }
                    java.lang.String strL = l(strI);
                    if (strL != null && !strL.equalsIgnoreCase(c)) {
                        str = strL.trim().replaceAll("[\"']", "");
                    } else if (z) {
                        fVarM = fVarM2;
                    }
                } catch (E60.e e2) {
                    throw e2.a();
                }
            } else {
                F60.f.k(str, "Must set charset arg to character set of file to parse. Set to null to attempt to detect from HTML");
            }
            if (fVarM == null) {
                if (str == null) {
                    str = c;
                }
                java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(aVarD, java.nio.charset.Charset.forName(str)), 32768);
                if (aVarB != null) {
                    try {
                        if (aVarB.b) {
                            F60.f.f(bufferedReader.skip(1L) == 1);
                        }
                    } finally {
                        bufferedReader.close();
                    }
                }
                try {
                    fVarM = gVar.m(bufferedReader, str2);
                    java.nio.charset.Charset charsetForName = str.equals(c) ? b : java.nio.charset.Charset.forName(str);
                    fVarM.g3().b(charsetForName);
                    if (!charsetForName.canEncode()) {
                        fVarM.S2(b);
                    }
                } catch (E60.e e3) {
                    throw e3.a();
                }
            }
            return fVarM;
        } finally {
            aVarD.close();
        }
    }

    public static java.nio.ByteBuffer k(java.io.InputStream inputStream, int i) throws java.io.IOException {
        F60.f.g(i >= 0, "maxSize must be 0 (unlimited) or larger");
        return G60.a.d(inputStream, 32768, i).b(i);
    }

    @javax.annotation.Nullable
    public static java.lang.String l(@javax.annotation.Nullable java.lang.String str) {
        if (str != null && str.length() != 0) {
            java.lang.String strReplaceAll = str.trim().replaceAll("[\"']", "");
            try {
                if (java.nio.charset.Charset.isSupported(strReplaceAll)) {
                    return strReplaceAll;
                }
                java.lang.String upperCase = strReplaceAll.toUpperCase(java.util.Locale.ENGLISH);
                if (java.nio.charset.Charset.isSupported(upperCase)) {
                    return upperCase;
                }
            } catch (java.nio.charset.IllegalCharsetNameException unused) {
            }
        }
        return null;
    }
}
