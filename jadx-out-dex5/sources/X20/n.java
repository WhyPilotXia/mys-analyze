package x20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class n {

    public interface a {
        t20.InterfaceC1576a a() throws java.io.IOException;
    }

    public interface b {
        void a(t20.InterfaceC1576a interfaceC1576a, java.io.OutputStream outputStream) throws java.io.IOException;
    }

    public static /* synthetic */ void A(z20.C1923p c1923p, t20.InterfaceC1576a interfaceC1576a, java.io.OutputStream outputStream) throws java.io.IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i = c1923p.read(bArr);
            if (-1 == i) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    public static /* synthetic */ t20.InterfaceC1576a u(t20.AbstractC1578c abstractC1578c) throws java.io.IOException {
        t20.InterfaceC1576a interfaceC1576aG = abstractC1578c.g();
        while (interfaceC1576aG != null && !abstractC1578c.c(interfaceC1576aG)) {
            interfaceC1576aG = abstractC1578c.g();
        }
        return interfaceC1576aG;
    }

    public static /* synthetic */ t20.InterfaceC1576a w(java.util.Iterator it) throws java.io.IOException {
        if (it.hasNext()) {
            return (t20.InterfaceC1576a) it.next();
        }
        return null;
    }

    public static /* synthetic */ void x(A20.j jVar, t20.InterfaceC1576a interfaceC1576a, java.io.OutputStream outputStream) throws java.io.IOException {
        java.io.InputStream inputStreamF = jVar.f((A20.c) interfaceC1576a);
        try {
            Y20.r.b(inputStreamF, outputStream);
            if (inputStreamF != null) {
                inputStreamF.close();
            }
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                if (inputStreamF != null) {
                    try {
                        inputStreamF.close();
                    } catch (java.lang.Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x000f, code lost:
    
        r0 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ t20.InterfaceC1576a y(java.util.Enumeration enumeration, org.apache.commons.compress.archivers.zip.e0 e0Var) throws java.io.IOException {
        org.apache.commons.compress.archivers.zip.P p;
        if (enumeration.hasMoreElements()) {
            p = (org.apache.commons.compress.archivers.zip.P) enumeration.nextElement();
            while (p != null && !e0Var.c(p)) {
                if (enumeration.hasMoreElements()) {
                    p = (org.apache.commons.compress.archivers.zip.P) enumeration.nextElement();
                }
            }
            return p;
        }
        p = null;
    }

    public static /* synthetic */ void z(org.apache.commons.compress.archivers.zip.e0 e0Var, t20.InterfaceC1576a interfaceC1576a, java.io.OutputStream outputStream) throws java.io.IOException {
        java.io.InputStream inputStreamB = e0Var.B((org.apache.commons.compress.archivers.zip.P) interfaceC1576a);
        try {
            Y20.r.b(inputStreamB, outputStream);
            if (inputStreamB != null) {
                inputStreamB.close();
            }
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                if (inputStreamB != null) {
                    try {
                        inputStreamB.close();
                    } catch (java.lang.Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    public final boolean B(java.lang.String str) {
        return t20.C1582g.n.equalsIgnoreCase(str) || t20.C1582g.o.equalsIgnoreCase(str) || t20.C1582g.p.equalsIgnoreCase(str);
    }

    public void h(final A20.j jVar, java.io.File file) throws java.io.IOException, t20.C1577b {
        final java.util.Iterator<A20.c> it = jVar.e().iterator();
        s(new x20.n.a() { // from class: x20.h
            @Override // x20.n.a
            public final t20.InterfaceC1576a a() {
                return x20.n.w(it);
            }
        }, new x20.n.b() { // from class: x20.i
            @Override // x20.n.b
            public final void a(t20.InterfaceC1576a interfaceC1576a, java.io.OutputStream outputStream) throws java.io.IOException {
                x20.n.x(jVar, interfaceC1576a, outputStream);
            }
        }, file);
    }

    public void i(java.io.File file, java.io.File file2) throws java.io.IOException, t20.C1577b {
        java.io.BufferedInputStream bufferedInputStream = new java.io.BufferedInputStream(java.nio.file.Files.newInputStream(file.toPath(), new java.nio.file.OpenOption[0]));
        try {
            java.lang.String strJ = t20.C1582g.j(bufferedInputStream);
            bufferedInputStream.close();
            l(strJ, file, file2);
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                try {
                    bufferedInputStream.close();
                } catch (java.lang.Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    @java.lang.Deprecated
    public void j(java.io.InputStream inputStream, java.io.File file) throws java.io.IOException, t20.C1577b {
        k(inputStream, file, x20.InterfaceC1857d.b);
    }

    public void k(java.io.InputStream inputStream, java.io.File file, x20.InterfaceC1857d interfaceC1857d) throws java.io.IOException, t20.C1577b {
        x20.e eVar = new x20.e(interfaceC1857d);
        try {
            r((t20.AbstractC1578c) eVar.a(t20.C1582g.h.g(inputStream)), file);
            eVar.close();
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                try {
                    eVar.close();
                } catch (java.lang.Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    public void l(java.lang.String str, java.io.File file, java.io.File file2) throws java.io.IOException, t20.C1577b {
        if (!B(str)) {
            java.io.BufferedInputStream bufferedInputStream = new java.io.BufferedInputStream(java.nio.file.Files.newInputStream(file.toPath(), new java.nio.file.OpenOption[0]));
            try {
                n(str, bufferedInputStream, file2, x20.InterfaceC1857d.a);
                bufferedInputStream.close();
                return;
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    try {
                        bufferedInputStream.close();
                    } catch (java.lang.Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }
        java.nio.channels.FileChannel fileChannelOpen = java.nio.channels.FileChannel.open(file.toPath(), java.nio.file.StandardOpenOption.READ);
        try {
            p(str, fileChannelOpen, file2, x20.InterfaceC1857d.a);
            if (fileChannelOpen != null) {
                fileChannelOpen.close();
            }
        } catch (java.lang.Throwable th4) {
            try {
                throw th4;
            } catch (java.lang.Throwable th5) {
                if (fileChannelOpen != null) {
                    try {
                        fileChannelOpen.close();
                    } catch (java.lang.Throwable th6) {
                        th4.addSuppressed(th6);
                    }
                }
                throw th5;
            }
        }
    }

    @java.lang.Deprecated
    public void m(java.lang.String str, java.io.InputStream inputStream, java.io.File file) throws java.io.IOException, t20.C1577b {
        n(str, inputStream, file, x20.InterfaceC1857d.b);
    }

    public void n(java.lang.String str, java.io.InputStream inputStream, java.io.File file, x20.InterfaceC1857d interfaceC1857d) throws java.io.IOException, t20.C1577b {
        x20.e eVar = new x20.e(interfaceC1857d);
        try {
            r((t20.AbstractC1578c) eVar.a(t20.C1582g.h.h(str, inputStream)), file);
            eVar.close();
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                try {
                    eVar.close();
                } catch (java.lang.Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    @java.lang.Deprecated
    public void o(java.lang.String str, java.nio.channels.SeekableByteChannel seekableByteChannel, java.io.File file) throws java.io.IOException, t20.C1577b {
        p(str, seekableByteChannel, file, x20.InterfaceC1857d.b);
    }

    public void p(java.lang.String str, java.nio.channels.SeekableByteChannel seekableByteChannel, java.io.File file, x20.InterfaceC1857d interfaceC1857d) throws java.io.IOException, t20.C1577b {
        x20.e eVar = new x20.e(interfaceC1857d);
        try {
            if (!B(str)) {
                m(str, (java.io.InputStream) eVar.a(java.nio.channels.Channels.newInputStream(seekableByteChannel)), file);
            } else if (t20.C1582g.n.equalsIgnoreCase(str)) {
                h((A20.j) eVar.a(new A20.j(seekableByteChannel)), file);
            } else if (t20.C1582g.o.equalsIgnoreCase(str)) {
                q((org.apache.commons.compress.archivers.zip.e0) eVar.a(new org.apache.commons.compress.archivers.zip.e0(seekableByteChannel)), file);
            } else {
                if (!t20.C1582g.p.equalsIgnoreCase(str)) {
                    throw new t20.C1577b("Don't know how to handle format " + str);
                }
                t((z20.C1923p) eVar.a(new z20.C1923p(seekableByteChannel)), file);
            }
            eVar.close();
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                try {
                    eVar.close();
                } catch (java.lang.Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    public void q(final org.apache.commons.compress.archivers.zip.e0 e0Var, java.io.File file) throws java.io.IOException, t20.C1577b {
        final java.util.Enumeration<org.apache.commons.compress.archivers.zip.P> enumerationS = e0Var.s();
        s(new x20.n.a() { // from class: x20.l
            @Override // x20.n.a
            public final t20.InterfaceC1576a a() {
                return x20.n.y(enumerationS, e0Var);
            }
        }, new x20.n.b() { // from class: x20.m
            @Override // x20.n.b
            public final void a(t20.InterfaceC1576a interfaceC1576a, java.io.OutputStream outputStream) throws java.io.IOException {
                x20.n.z(e0Var, interfaceC1576a, outputStream);
            }
        }, file);
    }

    public void r(final t20.AbstractC1578c abstractC1578c, java.io.File file) throws java.io.IOException, t20.C1577b {
        s(new x20.n.a() { // from class: x20.j
            @Override // x20.n.a
            public final t20.InterfaceC1576a a() {
                return x20.n.u(abstractC1578c);
            }
        }, new x20.n.b() { // from class: x20.k
            @Override // x20.n.b
            public final void a(t20.InterfaceC1576a interfaceC1576a, java.io.OutputStream outputStream) throws java.io.IOException {
                Y20.r.b(abstractC1578c, outputStream);
            }
        }, file);
    }

    public final void s(x20.n.a aVar, x20.n.b bVar, java.io.File file) throws java.io.IOException {
        java.lang.String canonicalPath = file.getCanonicalPath();
        java.lang.String str = java.io.File.separator;
        if (!canonicalPath.endsWith(str)) {
            canonicalPath = canonicalPath + str;
        }
        t20.InterfaceC1576a interfaceC1576aA = aVar.a();
        while (interfaceC1576aA != null) {
            java.io.File file2 = new java.io.File(file, interfaceC1576aA.getName());
            if (!file2.getCanonicalPath().startsWith(canonicalPath)) {
                throw new java.io.IOException("Expanding " + interfaceC1576aA.getName() + " would create file outside of " + file);
            }
            if (!interfaceC1576aA.isDirectory()) {
                java.io.File parentFile = file2.getParentFile();
                if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
                    throw new java.io.IOException("Failed to create directory " + parentFile);
                }
                java.io.OutputStream outputStreamNewOutputStream = java.nio.file.Files.newOutputStream(file2.toPath(), new java.nio.file.OpenOption[0]);
                try {
                    bVar.a(interfaceC1576aA, outputStreamNewOutputStream);
                    if (outputStreamNewOutputStream != null) {
                        outputStreamNewOutputStream.close();
                    }
                } finally {
                }
            } else if (!file2.isDirectory() && !file2.mkdirs()) {
                throw new java.io.IOException("Failed to create directory " + file2);
            }
            interfaceC1576aA = aVar.a();
        }
    }

    public void t(final z20.C1923p c1923p, java.io.File file) throws java.io.IOException, t20.C1577b {
        c1923p.getClass();
        s(new x20.n.a() { // from class: x20.f
            @Override // x20.n.a
            public final t20.InterfaceC1576a a() {
                return c1923p.Q();
            }
        }, new x20.n.b() { // from class: x20.g
            @Override // x20.n.b
            public final void a(t20.InterfaceC1576a interfaceC1576a, java.io.OutputStream outputStream) throws java.io.IOException {
                x20.n.A(c1923p, interfaceC1576a, outputStream);
            }
        }, file);
    }
}
