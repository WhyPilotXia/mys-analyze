package x20;

/* renamed from: x20.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1854a {
    public static final java.util.EnumSet<java.nio.file.FileVisitOption> a = java.util.EnumSet.noneOf(java.nio.file.FileVisitOption.class);

    /* renamed from: x20.a$a, reason: collision with other inner class name */
    public class C0185a extends x20.C1854a.b {
        public final /* synthetic */ java.nio.file.Path d;
        public final /* synthetic */ z20.t e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0185a(t20.AbstractC1579d abstractC1579d, java.nio.file.Path path, java.nio.file.LinkOption[] linkOptionArr, java.nio.file.Path path2, z20.t tVar) {
            super(abstractC1579d, path, linkOptionArr, null);
            this.d = path2;
            this.e = tVar;
        }

        @Override // x20.C1854a.b
        public java.nio.file.FileVisitResult b(java.nio.file.Path path, java.nio.file.attribute.BasicFileAttributes basicFileAttributes, boolean z) throws java.io.IOException {
            java.util.Objects.requireNonNull(path);
            java.util.Objects.requireNonNull(basicFileAttributes);
            java.lang.String strReplace = this.d.relativize(path).toString().replace('\\', '/');
            if (!strReplace.isEmpty()) {
                z20.t tVar = this.e;
                if (!z && !strReplace.endsWith(K50.c.r)) {
                    strReplace = strReplace + K50.c.r;
                }
                this.e.x(tVar.o(path, strReplace, new java.nio.file.LinkOption[0]));
                if (z) {
                    this.e.X(path, new java.nio.file.OpenOption[0]);
                }
                this.e.g();
            }
            return java.nio.file.FileVisitResult.CONTINUE;
        }
    }

    /* renamed from: x20.a$b */
    public static class b extends java.nio.file.SimpleFileVisitor<java.nio.file.Path> {
        public final t20.AbstractC1579d a;
        public final java.nio.file.Path b;
        public final java.nio.file.LinkOption[] c;

        public /* synthetic */ b(t20.AbstractC1579d abstractC1579d, java.nio.file.Path path, java.nio.file.LinkOption[] linkOptionArr, x20.C1854a.C0185a c0185a) {
            this(abstractC1579d, path, linkOptionArr);
        }

        @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public java.nio.file.FileVisitResult preVisitDirectory(java.nio.file.Path path, java.nio.file.attribute.BasicFileAttributes basicFileAttributes) throws java.io.IOException {
            return b(path, basicFileAttributes, false);
        }

        public java.nio.file.FileVisitResult b(java.nio.file.Path path, java.nio.file.attribute.BasicFileAttributes basicFileAttributes, boolean z) throws java.io.IOException {
            java.util.Objects.requireNonNull(path);
            java.util.Objects.requireNonNull(basicFileAttributes);
            java.lang.String strReplace = this.b.relativize(path).toString().replace('\\', '/');
            if (!strReplace.isEmpty()) {
                t20.AbstractC1579d abstractC1579d = this.a;
                if (!z && !strReplace.endsWith(K50.c.r)) {
                    strReplace = strReplace + K50.c.r;
                }
                this.a.o(abstractC1579d.f(path, strReplace, this.c));
                if (z) {
                    java.nio.file.Files.copy(path, this.a);
                }
                this.a.b();
            }
            return java.nio.file.FileVisitResult.CONTINUE;
        }

        @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public java.nio.file.FileVisitResult visitFile(java.nio.file.Path path, java.nio.file.attribute.BasicFileAttributes basicFileAttributes) throws java.io.IOException {
            return b(path, basicFileAttributes, true);
        }

        public b(t20.AbstractC1579d abstractC1579d, java.nio.file.Path path, java.nio.file.LinkOption... linkOptionArr) {
            this.a = abstractC1579d;
            this.b = path;
            this.c = linkOptionArr == null ? Y20.r.c : (java.nio.file.LinkOption[]) linkOptionArr.clone();
        }
    }

    public void a(java.lang.String str, java.io.File file, java.io.File file2) throws java.io.IOException, t20.C1577b {
        g(str, file.toPath(), file2.toPath());
    }

    @java.lang.Deprecated
    public void b(java.lang.String str, java.io.OutputStream outputStream, java.io.File file) throws java.io.IOException, t20.C1577b {
        c(str, outputStream, file, x20.InterfaceC1857d.b);
    }

    public void c(java.lang.String str, java.io.OutputStream outputStream, java.io.File file, x20.InterfaceC1857d interfaceC1857d) throws java.io.IOException, t20.C1577b {
        x20.e eVar = new x20.e(interfaceC1857d);
        try {
            h((t20.AbstractC1579d) eVar.a(t20.C1582g.h.i(str, outputStream)), file);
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
    public void d(java.lang.String str, java.nio.channels.SeekableByteChannel seekableByteChannel, java.io.File file) throws java.io.IOException, t20.C1577b {
        e(str, seekableByteChannel, file, x20.InterfaceC1857d.b);
    }

    public void e(java.lang.String str, java.nio.channels.SeekableByteChannel seekableByteChannel, java.io.File file, x20.InterfaceC1857d interfaceC1857d) throws java.io.IOException, t20.C1577b {
        x20.e eVar = new x20.e(interfaceC1857d);
        try {
            if (!m(str)) {
                b(str, (java.io.OutputStream) eVar.a(java.nio.channels.Channels.newOutputStream(seekableByteChannel)), file);
            } else if (t20.C1582g.o.equalsIgnoreCase(str)) {
                h((t20.AbstractC1579d) eVar.a(new org.apache.commons.compress.archivers.zip.V(seekableByteChannel)), file);
            } else {
                if (!t20.C1582g.p.equalsIgnoreCase(str)) {
                    throw new t20.C1577b("Don't know how to handle format " + str);
                }
                k((z20.t) eVar.a(new z20.t(seekableByteChannel)), file);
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

    public void f(java.lang.String str, java.nio.channels.SeekableByteChannel seekableByteChannel, java.nio.file.Path path) throws java.io.IOException {
        if (t20.C1582g.p.equalsIgnoreCase(str)) {
            z20.t tVar = new z20.t(seekableByteChannel);
            try {
                l(tVar, path);
                tVar.close();
                return;
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    try {
                        tVar.close();
                    } catch (java.lang.Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }
        if (!t20.C1582g.o.equalsIgnoreCase(str)) {
            throw new java.lang.IllegalStateException(str);
        }
        org.apache.commons.compress.archivers.zip.V v = new org.apache.commons.compress.archivers.zip.V(seekableByteChannel);
        try {
            j(v, path, a, new java.nio.file.LinkOption[0]);
            v.close();
        } catch (java.lang.Throwable th4) {
            try {
                throw th4;
            } catch (java.lang.Throwable th5) {
                try {
                    v.close();
                } catch (java.lang.Throwable th6) {
                    th4.addSuppressed(th6);
                }
                throw th5;
            }
        }
    }

    public void g(java.lang.String str, java.nio.file.Path path, java.nio.file.Path path2) throws java.io.IOException, t20.C1577b {
        if (m(str)) {
            java.nio.channels.FileChannel fileChannelOpen = java.nio.channels.FileChannel.open(path, java.nio.file.StandardOpenOption.WRITE, java.nio.file.StandardOpenOption.CREATE, java.nio.file.StandardOpenOption.TRUNCATE_EXISTING);
            try {
                f(str, fileChannelOpen, path2);
                if (fileChannelOpen != null) {
                    fileChannelOpen.close();
                    return;
                }
                return;
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    if (fileChannelOpen != null) {
                        try {
                            fileChannelOpen.close();
                        } catch (java.lang.Throwable th3) {
                            th.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
        }
        t20.AbstractC1579d abstractC1579dI = t20.C1582g.h.i(str, java.nio.file.Files.newOutputStream(path, new java.nio.file.OpenOption[0]));
        try {
            j(abstractC1579dI, path2, a, new java.nio.file.LinkOption[0]);
            if (abstractC1579dI != null) {
                abstractC1579dI.close();
            }
        } catch (java.lang.Throwable th4) {
            try {
                throw th4;
            } catch (java.lang.Throwable th5) {
                if (abstractC1579dI != null) {
                    try {
                        abstractC1579dI.close();
                    } catch (java.lang.Throwable th6) {
                        th4.addSuppressed(th6);
                    }
                }
                throw th5;
            }
        }
    }

    public void h(t20.AbstractC1579d abstractC1579d, java.io.File file) throws java.io.IOException, t20.C1577b {
        j(abstractC1579d, file.toPath(), a, new java.nio.file.LinkOption[0]);
    }

    public void i(t20.AbstractC1579d abstractC1579d, java.nio.file.Path path) throws java.io.IOException {
        j(abstractC1579d, path, a, new java.nio.file.LinkOption[0]);
    }

    public void j(t20.AbstractC1579d abstractC1579d, java.nio.file.Path path, java.util.EnumSet<java.nio.file.FileVisitOption> enumSet, java.nio.file.LinkOption... linkOptionArr) throws java.io.IOException {
        java.nio.file.Files.walkFileTree(path, enumSet, Integer.MAX_VALUE, new x20.C1854a.b(abstractC1579d, path, linkOptionArr, null));
        abstractC1579d.g();
    }

    public void k(z20.t tVar, java.io.File file) throws java.io.IOException {
        l(tVar, file.toPath());
    }

    public void l(z20.t tVar, java.nio.file.Path path) throws java.io.IOException {
        java.nio.file.Files.walkFileTree(path, new x20.C1854a.C0185a(null, path, new java.nio.file.LinkOption[0], path, tVar));
        tVar.r();
    }

    public final boolean m(java.lang.String str) {
        return t20.C1582g.o.equalsIgnoreCase(str) || t20.C1582g.p.equalsIgnoreCase(str);
    }
}
