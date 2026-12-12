package t20;

/* renamed from: t20.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1585j {
    public static final t20.C1582g a = t20.C1582g.h;

    public static t20.AbstractC1578c a(java.lang.String[] strArr, java.io.InputStream inputStream) throws t20.C1577b {
        return strArr.length > 1 ? a.h(strArr[1], inputStream) : a.g(inputStream);
    }

    public static java.lang.String b(java.io.File file) throws java.io.IOException, t20.C1577b {
        java.io.BufferedInputStream bufferedInputStream = new java.io.BufferedInputStream(java.nio.file.Files.newInputStream(file.toPath(), new java.nio.file.OpenOption[0]));
        try {
            java.lang.String strJ = t20.C1582g.j(bufferedInputStream);
            bufferedInputStream.close();
            return strJ;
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

    public static void c(java.io.File file) throws java.io.IOException, t20.C1577b {
        java.lang.String name;
        z20.C1923p c1923p = new z20.C1923p(file);
        try {
            java.lang.System.out.println("Created " + c1923p.toString());
            while (true) {
                z20.C1921n c1921nQ = c1923p.Q();
                if (c1921nQ == null) {
                    c1923p.close();
                    return;
                }
                if (c1921nQ.getName() == null) {
                    name = c1923p.w() + " (entry name was null)";
                } else {
                    name = c1921nQ.getName();
                }
                java.lang.System.out.println(name);
            }
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                try {
                    c1923p.close();
                } catch (java.lang.Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    public static void d(java.io.File file, java.lang.String[] strArr) throws java.io.IOException, t20.C1577b {
        java.io.BufferedInputStream bufferedInputStream = new java.io.BufferedInputStream(java.nio.file.Files.newInputStream(file.toPath(), new java.nio.file.OpenOption[0]));
        try {
            t20.AbstractC1578c abstractC1578cA = a(strArr, bufferedInputStream);
            try {
                java.lang.System.out.println("Created " + abstractC1578cA.toString());
                while (true) {
                    t20.InterfaceC1576a interfaceC1576aG = abstractC1578cA.g();
                    if (interfaceC1576aG == null) {
                        abstractC1578cA.close();
                        bufferedInputStream.close();
                        return;
                    }
                    java.lang.System.out.println(interfaceC1576aG.getName());
                }
            } finally {
            }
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

    public static void e(java.io.File file) throws java.io.IOException, t20.C1577b {
        A20.j jVar = new A20.j(file);
        try {
            java.lang.System.out.println("Created " + jVar.toString());
            java.util.Iterator<A20.c> it = jVar.e().iterator();
            while (it.hasNext()) {
                java.lang.System.out.println(it.next().getName());
            }
            jVar.close();
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                try {
                    jVar.close();
                } catch (java.lang.Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    public static void f(java.io.File file) throws java.io.IOException, t20.C1577b {
        org.apache.commons.compress.archivers.zip.e0 e0Var = new org.apache.commons.compress.archivers.zip.e0(file);
        try {
            java.lang.System.out.println("Created " + e0Var.toString());
            java.util.Enumeration<org.apache.commons.compress.archivers.zip.P> enumerationS = e0Var.s();
            while (enumerationS.hasMoreElements()) {
                java.lang.System.out.println(enumerationS.nextElement().getName());
            }
            e0Var.close();
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                try {
                    e0Var.close();
                } catch (java.lang.Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    public static void g(java.lang.String[] strArr) throws java.lang.Exception {
        if (strArr.length == 0) {
            h();
            return;
        }
        java.lang.System.out.println("Analysing " + strArr[0]);
        java.io.File file = new java.io.File(strArr[0]);
        if (!file.isFile()) {
            java.lang.System.err.println(file + " doesn't exist or is a directory");
        }
        java.lang.String strB = strArr.length > 1 ? strArr[1] : b(file);
        if (t20.C1582g.p.equalsIgnoreCase(strB)) {
            c(file);
            return;
        }
        if ("zipfile".equals(strB)) {
            f(file);
        } else if ("tarfile".equals(strB)) {
            e(file);
        } else {
            d(file, strArr);
        }
    }

    public static void h() {
        java.io.PrintStream printStream = java.lang.System.out;
        printStream.println("Parameters: archive-name [archive-type]\n");
        printStream.println("the magic archive-type 'zipfile' prefers ZipFile over ZipArchiveInputStream");
        printStream.println("the magic archive-type 'tarfile' prefers TarFile over TarArchiveInputStream");
    }
}
