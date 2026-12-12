package v60;

/* renamed from: v60.p, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1755p extends v60.AbstractC1745f {
    public static final R60.c i = R60.e.l(v60.C1755p.class);

    /* renamed from: v60.p$a */
    public class a extends java.nio.file.SimpleFileVisitor<java.nio.file.Path> {
        public final /* synthetic */ v60.AbstractC1745f b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ java.util.List d;
        public final /* synthetic */ t60.C1598d.c e;

        public a(v60.AbstractC1745f abstractC1745f, boolean z, java.util.List list, t60.C1598d.c cVar) {
            this.b = abstractC1745f;
            this.c = z;
            this.d = list;
            this.e = cVar;
        }

        @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public java.nio.file.FileVisitResult visitFile(java.nio.file.Path path, java.nio.file.attribute.BasicFileAttributes basicFileAttributes) throws java.io.IOException {
            java.io.File file = path.toFile();
            this.d.add(new t60.C1598d.b(file, this.b, new v60.AbstractC1745f.a(this.b, file, true, basicFileAttributes.isDirectory(), this.c && file.canExecute(), basicFileAttributes.isSymbolicLink(), basicFileAttributes.isRegularFile(), basicFileAttributes.creationTime().toMillis(), basicFileAttributes.lastModifiedTime().toInstant(), basicFileAttributes.size()), this.e));
            return java.nio.file.FileVisitResult.CONTINUE;
        }

        @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public java.nio.file.FileVisitResult visitFileFailed(java.nio.file.Path path, java.io.IOException iOException) throws java.io.IOException {
            return java.nio.file.FileVisitResult.CONTINUE;
        }
    }

    public C1755p() {
    }

    @Override // v60.AbstractC1745f
    public t60.AbstractC1603i.a[] H(java.io.File file, t60.C1598d.c cVar) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        try {
            java.nio.file.Files.walkFileTree(file.toPath(), java.util.EnumSet.noneOf(java.nio.file.FileVisitOption.class), 1, new v60.C1755p.a(this, j0(), arrayList, cVar));
        } catch (java.io.IOException unused) {
        }
        return arrayList.isEmpty() ? v60.AbstractC1745f.e : (t60.AbstractC1603i.a[]) arrayList.toArray(new t60.AbstractC1603i.a[0]);
    }

    @Override // v60.AbstractC1745f
    public v60.AbstractC1745f I() {
        return new v60.C1755p(this);
    }

    @Override // v60.AbstractC1745f
    public boolean R() {
        return true;
    }

    @Override // v60.AbstractC1745f
    public java.lang.ProcessBuilder U(java.lang.String str, java.lang.String[] strArr) {
        java.util.ArrayList arrayList = new java.util.ArrayList(strArr.length + 3);
        arrayList.add("cmd.exe");
        arrayList.add("/c");
        arrayList.add(str);
        arrayList.addAll(java.util.Arrays.asList(strArr));
        java.lang.ProcessBuilder processBuilder = new java.lang.ProcessBuilder(new java.lang.String[0]);
        processBuilder.command(arrayList);
        return processBuilder;
    }

    @Override // v60.AbstractC1745f
    public boolean a0(java.io.File file, boolean z) {
        return false;
    }

    @Override // v60.AbstractC1745f
    public boolean c(java.io.File file) {
        return false;
    }

    @Override // v60.AbstractC1745f
    public boolean j0() {
        return false;
    }

    @Override // v60.AbstractC1745f
    public java.io.File l() {
        java.lang.String strT = v60.g0.i().t("PATH");
        java.io.File fileY = v60.AbstractC1745f.Y(strT, "git.exe", "git.cmd");
        if (fileY != null || v60.AbstractC1745f.Y(strT, "bash.exe") == null) {
            return fileY;
        }
        try {
            java.lang.String strL = v60.AbstractC1745f.L(l0(), new java.lang.String[]{"bash", "--login", "-c", "which git"}, java.nio.charset.Charset.defaultCharset().name());
            return !v60.e0.e(strL) ? P(null, strL) : fileY;
        } catch (H50.C0244e e) {
            i.i(e.getMessage());
            return null;
        }
    }

    @Override // v60.AbstractC1745f
    public java.io.File m0() {
        java.lang.String strT;
        java.lang.String strT2 = v60.g0.i().t("HOME");
        if (strT2 != null) {
            return P(null, strT2);
        }
        java.lang.String strT3 = v60.g0.i().t("HOMEDRIVE");
        if (strT3 != null && (strT = v60.g0.i().t("HOMEPATH")) != null) {
            return new java.io.File(strT3, strT);
        }
        java.lang.String strT4 = v60.g0.i().t("HOMESHARE");
        return strT4 != null ? new java.io.File(strT4) : super.m0();
    }

    @Override // v60.AbstractC1745f
    public v60.AbstractC1745f.a r(java.io.File file) {
        return v60.C1758t.k(this, file);
    }

    @Override // v60.AbstractC1745f
    public boolean x() {
        return false;
    }

    public C1755p(v60.AbstractC1745f abstractC1745f) {
        super(abstractC1745f);
    }
}
