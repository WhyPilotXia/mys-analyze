package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class m2 {
    public static final java.lang.String a = "../";
    public static final java.lang.String b = "info/packs";
    public static final java.lang.String c = "../info/refs";

    public abstract void a();

    public void b(java.lang.String str) throws java.io.IOException {
        throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().j3, str));
    }

    public void c(java.lang.String str) throws java.io.IOException {
        b(a + str);
    }

    public void d(java.lang.String str) throws java.io.IOException {
        b("../logs/" + str);
    }

    public abstract java.util.Collection<org.eclipse.jgit.transport.m2> e() throws java.io.IOException;

    public abstract java.util.Collection<java.lang.String> f() throws java.io.IOException;

    public abstract org.eclipse.jgit.transport.G1 g();

    public abstract org.eclipse.jgit.transport.m2.a h(java.lang.String str) throws java.io.IOException;

    public abstract org.eclipse.jgit.transport.m2 i(java.lang.String str) throws java.io.IOException;

    public java.io.BufferedReader j(java.lang.String str) throws java.io.IOException {
        return new java.io.BufferedReader(new java.io.InputStreamReader(h(str).a, java.nio.charset.StandardCharsets.UTF_8));
    }

    public java.util.Collection<org.eclipse.jgit.transport.m2> k(java.lang.String str) throws java.io.IOException {
        try {
            java.io.BufferedReader bufferedReaderJ = j(str);
            try {
                java.util.ArrayList arrayList = new java.util.ArrayList();
                while (true) {
                    java.lang.String line = bufferedReaderJ.readLine();
                    if (line == null) {
                        bufferedReaderJ.close();
                        return arrayList;
                    }
                    if (!line.endsWith(K50.c.r)) {
                        line = line + K50.c.r;
                    }
                    arrayList.add(i(line));
                }
            } finally {
            }
        } finally {
        }
    }

    /* JADX WARN: Finally extract failed */
    public void l(java.util.Map<java.lang.String, e60.InterfaceC0783b0> map) throws H50.T {
        try {
            java.io.BufferedReader bufferedReaderJ = j("../packed-refs");
            try {
                m(map, bufferedReaderJ);
                if (bufferedReaderJ != null) {
                    bufferedReaderJ.close();
                }
            } catch (java.lang.Throwable th) {
                if (bufferedReaderJ != null) {
                    bufferedReaderJ.close();
                }
                throw th;
            }
        } finally {
        }
    }

    public final void m(java.util.Map<java.lang.String, e60.InterfaceC0783b0> map, java.io.BufferedReader bufferedReader) throws java.io.IOException {
        e60.InterfaceC0783b0 aVar = null;
        boolean zContains = false;
        while (true) {
            java.lang.String line = bufferedReader.readLine();
            if (line == null) {
                return;
            }
            if (line.charAt(0) == '#') {
                if (line.startsWith(U50.H0.r)) {
                    zContains = line.substring(17).contains(U50.H0.s);
                }
            } else if (line.charAt(0) != '^') {
                int iIndexOf = line.indexOf(32);
                if (iIndexOf < 0) {
                    throw new H50.T(java.text.MessageFormat.format(P50.a.d().gd, line));
                }
                e60.M mJ0 = e60.M.J0(line.substring(0, iIndexOf));
                java.lang.String strSubstring = line.substring(iIndexOf + 1);
                aVar = zContains ? new e60.O.a(e60.InterfaceC0783b0.a.PACKED, strSubstring, mJ0) : new e60.O.c(e60.InterfaceC0783b0.a.PACKED, strSubstring, mJ0);
                map.put(aVar.getName(), aVar);
            } else {
                if (aVar == null) {
                    throw new H50.T(P50.a.d().Y8);
                }
                e60.O.b bVar = new e60.O.b(e60.InterfaceC0783b0.a.PACKED, aVar.getName(), aVar.a(), e60.M.J0(line.substring(1)));
                map.put(bVar.getName(), bVar);
                aVar = bVar;
            }
        }
    }

    public java.io.OutputStream n(java.lang.String str, e60.Y y, java.lang.String str2) throws java.io.IOException {
        throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().Od, str));
    }

    public void o(java.lang.String str, byte[] bArr) throws java.io.IOException {
        try {
            java.io.OutputStream outputStreamN = n(str, null, null);
            try {
                outputStreamN.write(bArr);
                outputStreamN.close();
            } catch (java.lang.Throwable th) {
                if (outputStreamN != null) {
                    outputStreamN.close();
                }
                throw th;
            }
        } finally {
        }
    }

    public void p(java.util.Collection<java.lang.String> collection) throws java.io.IOException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (java.lang.String str : collection) {
            sb.append("P ");
            sb.append(str);
            sb.append('\n');
        }
        o(b, e60.C0805v.d(sb.toString()));
    }

    public void q(java.lang.String str, e60.M m) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream(41);
        m.p(byteArrayOutputStream);
        byteArrayOutputStream.write(10);
        o(a + str, byteArrayOutputStream.toByteArray());
    }

    public static final class a {
        public final java.io.InputStream a;
        public final long b;

        public a(java.io.InputStream inputStream) {
            this.a = inputStream;
            this.b = -1L;
        }

        public byte[] a() throws java.io.IOException {
            try {
                long j = this.b;
                if (j >= 0) {
                    int i = (int) j;
                    byte[] bArr = new byte[i];
                    v60.A.c(this.a, bArr, 0, i);
                    return bArr;
                }
                java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
                byte[] bArr2 = new byte[2048];
                while (true) {
                    int i2 = this.a.read(bArr2);
                    if (i2 < 0) {
                        return byteArrayOutputStream.toByteArray();
                    }
                    byteArrayOutputStream.write(bArr2, 0, i2);
                }
            } finally {
                this.a.close();
            }
        }

        public a(java.io.InputStream inputStream, long j) {
            this.a = inputStream;
            this.b = j;
        }
    }
}
