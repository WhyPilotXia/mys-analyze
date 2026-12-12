package v60;

/* renamed from: v60.o, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1754o extends v60.AbstractC1745f {
    public static final java.lang.String l = "/usr/bin/git";
    public static final int m = 18;
    public volatile int i;
    public volatile v60.C1754o.a j;
    public static final R60.c k = R60.e.l(v60.C1754o.class);
    public static final java.util.Map<java.nio.file.FileStore, java.lang.Boolean> n = new java.util.concurrent.ConcurrentHashMap();

    /* renamed from: v60.o$a */
    public enum a {
        SUPPORTED,
        NOT_SUPPORTED,
        UNDEFINED;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static v60.C1754o.a[] valuesCustom() {
            v60.C1754o.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            v60.C1754o.a[] aVarArr = new v60.C1754o.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public C1754o() {
        this.i = -1;
        this.j = v60.C1754o.a.UNDEFINED;
    }

    public static void p0(java.util.Set<java.nio.file.attribute.PosixFilePermission> set, int i, java.nio.file.attribute.PosixFilePermission posixFilePermission, int i2) {
        if ((i & i2) == 0) {
            set.add(posixFilePermission);
        } else {
            set.remove(posixFilePermission);
        }
    }

    public static /* synthetic */ java.lang.Boolean q0(java.nio.file.FileStore fileStore) {
        return java.lang.Boolean.TRUE;
    }

    public static /* synthetic */ java.lang.Boolean r0(java.nio.file.FileStore fileStore) {
        return java.lang.Boolean.TRUE;
    }

    public static int s0() throws java.io.IOException {
        java.lang.String line;
        try {
            java.lang.Process processExec = java.lang.Runtime.getRuntime().exec(new java.lang.String[]{"sh", "-c", "umask"}, (java.lang.String[]) null, (java.io.File) null);
            try {
                java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(processExec.getInputStream(), java.nio.charset.Charset.defaultCharset().name()));
                try {
                    if (processExec.waitFor() != 0 || (line = bufferedReader.readLine()) == null || !line.matches("0?\\d{3}")) {
                        bufferedReader.close();
                        return 18;
                    }
                    int i = java.lang.Integer.parseInt(line, 8);
                    bufferedReader.close();
                    return i;
                } catch (java.lang.Throwable th) {
                    bufferedReader.close();
                    throw th;
                }
            } finally {
            }
        } catch (java.lang.Exception unused) {
            return 18;
        }
    }

    public static v60.AbstractC1745f.g u0(boolean z, @A50.b java.nio.file.Path path) {
        return (path == null || !java.nio.file.Files.exists(path, new java.nio.file.LinkOption[0])) ? new v60.AbstractC1745f.g(z, java.util.Optional.empty()) : new v60.AbstractC1745f.g(z, java.util.Optional.of(path));
    }

    public static java.lang.String w0(java.io.File file) {
        java.util.UUID uuidRandomUUID = java.util.UUID.randomUUID();
        return java.lang.String.valueOf(file.getAbsolutePath()) + "." + java.lang.Long.toHexString(uuidRandomUUID.getMostSignificantBits()) + java.lang.Long.toHexString(uuidRandomUUID.getLeastSignificantBits());
    }

    @Override // v60.AbstractC1745f
    public v60.AbstractC1745f I() {
        return new v60.C1754o(this);
    }

    @Override // v60.AbstractC1745f
    public java.io.File J(java.io.File file) {
        return v60.C1758t.A(file);
    }

    @Override // v60.AbstractC1745f
    public java.lang.String K(java.lang.String str) {
        return v60.C1758t.B(str);
    }

    @Override // v60.AbstractC1745f
    public boolean R() {
        return false;
    }

    @Override // v60.AbstractC1745f
    public v60.K T(e60.n0 n0Var, java.lang.String str, java.lang.String[] strArr, java.io.PrintStream printStream, java.io.PrintStream printStream2, java.lang.String str2) throws C50.p {
        return w(n0Var, str, strArr, printStream, printStream2, str2);
    }

    @Override // v60.AbstractC1745f
    public java.lang.ProcessBuilder U(java.lang.String str, java.lang.String[] strArr) {
        java.util.ArrayList arrayList = new java.util.ArrayList(strArr.length + 4);
        arrayList.add("sh");
        arrayList.add("-c");
        arrayList.add(java.lang.String.valueOf(str) + " \"$@\"");
        arrayList.add(str);
        arrayList.addAll(java.util.Arrays.asList(strArr));
        java.lang.ProcessBuilder processBuilder = new java.lang.ProcessBuilder(new java.lang.String[0]);
        processBuilder.command(arrayList);
        return processBuilder;
    }

    @Override // v60.AbstractC1745f
    public boolean a0(java.io.File file, boolean z) throws java.io.IOException {
        if (!z(file)) {
            return false;
        }
        if (!z) {
            return file.setExecutable(false, false);
        }
        try {
            java.nio.file.Path pathM = v60.C1758t.M(file);
            java.util.Set<java.nio.file.attribute.PosixFilePermission> posixFilePermissions = java.nio.file.Files.getPosixFilePermissions(pathM, new java.nio.file.LinkOption[0]);
            posixFilePermissions.add(java.nio.file.attribute.PosixFilePermission.OWNER_EXECUTE);
            int iV0 = v0();
            p0(posixFilePermissions, iV0, java.nio.file.attribute.PosixFilePermission.GROUP_EXECUTE, 8);
            p0(posixFilePermissions, iV0, java.nio.file.attribute.PosixFilePermission.OTHERS_EXECUTE, 1);
            java.nio.file.Files.setPosixFilePermissions(pathM, posixFilePermissions);
            return true;
        } catch (java.io.IOException e) {
            if (java.lang.Boolean.parseBoolean(v60.g0.i().m("jgit.fs.debug"))) {
                java.lang.System.err.println(e);
            }
            return false;
        }
    }

    @Override // v60.AbstractC1745f
    public boolean c(java.io.File file) {
        return v60.C1758t.a(file);
    }

    @Override // v60.AbstractC1745f
    public void c0(java.io.File file, boolean z) throws java.io.IOException {
    }

    @Override // v60.AbstractC1745f
    @java.lang.Deprecated
    public boolean d(java.io.File file) throws java.io.IOException {
        if (!file.createNewFile()) {
            return false;
        }
        if (i0()) {
            return true;
        }
        java.nio.file.Path path = file.toPath();
        try {
            java.nio.file.FileStore fileStore = java.nio.file.Files.getFileStore(path);
            try {
                try {
                    java.util.Map<java.nio.file.FileStore, java.lang.Boolean> map = n;
                    java.lang.Boolean boolComputeIfAbsent = map.computeIfAbsent(fileStore, new java.util.function.Function() { // from class: v60.n
                        @Override // java.util.function.Function
                        public final java.lang.Object apply(java.lang.Object obj) {
                            return v60.C1754o.q0((java.nio.file.FileStore) obj);
                        }
                    });
                    java.lang.Boolean bool = java.lang.Boolean.FALSE;
                    if (bool.equals(boolComputeIfAbsent)) {
                        return true;
                    }
                    java.nio.file.Path pathCreateLink = java.nio.file.Files.createLink(java.nio.file.Paths.get(java.lang.String.valueOf(file.getAbsolutePath()) + ".lnk", new java.lang.String[0]), path);
                    java.lang.Integer num = (java.lang.Integer) java.nio.file.Files.getAttribute(path, "unix:nlink", new java.nio.file.LinkOption[0]);
                    if (num.intValue() > 2) {
                        k.i(java.text.MessageFormat.format(P50.a.d().y4, path, num));
                        if (pathCreateLink != null) {
                            java.nio.file.Files.delete(pathCreateLink);
                        }
                        return false;
                    }
                    if (num.intValue() < 2) {
                        map.put(fileStore, bool);
                    }
                    if (pathCreateLink != null) {
                        java.nio.file.Files.delete(pathCreateLink);
                    }
                    return true;
                } catch (java.lang.IllegalArgumentException | java.lang.UnsupportedOperationException unused) {
                    n.put(fileStore, java.lang.Boolean.FALSE);
                    if (0 != 0) {
                        java.nio.file.Files.delete(null);
                    }
                    return true;
                }
            } catch (java.lang.Throwable th) {
                if (0 != 0) {
                    java.nio.file.Files.delete(null);
                }
                throw th;
            }
        } catch (java.lang.SecurityException unused2) {
            return true;
        }
    }

    @Override // v60.AbstractC1745f
    public v60.AbstractC1745f.g e(java.io.File file) throws java.io.IOException {
        try {
            java.nio.file.Path path = file.toPath();
            java.nio.file.Files.createFile(path, new java.nio.file.attribute.FileAttribute[0]);
            if (i0()) {
                return u0(true, null);
            }
            try {
                java.nio.file.FileStore fileStore = java.nio.file.Files.getFileStore(path);
                try {
                    java.util.Map<java.nio.file.FileStore, java.lang.Boolean> map = n;
                    java.lang.Boolean boolComputeIfAbsent = map.computeIfAbsent(fileStore, new java.util.function.Function() { // from class: v60.m
                        @Override // java.util.function.Function
                        public final java.lang.Object apply(java.lang.Object obj) {
                            return v60.C1754o.r0((java.nio.file.FileStore) obj);
                        }
                    });
                    java.lang.Boolean bool = java.lang.Boolean.FALSE;
                    if (bool.equals(boolComputeIfAbsent)) {
                        return u0(true, null);
                    }
                    java.nio.file.Path pathCreateLink = java.nio.file.Files.createLink(java.nio.file.Paths.get(w0(file), new java.lang.String[0]), path);
                    java.lang.Integer num = (java.lang.Integer) java.nio.file.Files.getAttribute(path, "unix:nlink", new java.nio.file.LinkOption[0]);
                    if (num.intValue() > 2) {
                        k.i(java.text.MessageFormat.format(P50.a.d().y4, path, num));
                        return u0(false, pathCreateLink);
                    }
                    if (num.intValue() < 2) {
                        map.put(fileStore, bool);
                    }
                    return u0(true, pathCreateLink);
                } catch (java.lang.IllegalArgumentException | java.lang.SecurityException | java.lang.UnsupportedOperationException | java.nio.file.FileSystemException unused) {
                    n.put(fileStore, java.lang.Boolean.FALSE);
                    return u0(true, null);
                }
            } catch (java.lang.SecurityException unused2) {
                return u0(true, null);
            }
        } catch (java.nio.file.FileAlreadyExistsException | java.nio.file.InvalidPathException unused3) {
            return u0(false, null);
        }
    }

    @Override // v60.AbstractC1745f
    public java.lang.String g0(java.lang.String str) {
        return v60.L.c.c(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047 A[RETURN] */
    @Override // v60.AbstractC1745f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean i0() {
        if (this.j == v60.C1754o.a.UNDEFINED) {
            try {
                java.lang.String strG = v60.g0.i().s().G(e60.C0802s.a, null, e60.C0802s.G0);
                if (strG != null) {
                    this.j = v60.e0.i(strG) ? v60.C1754o.a.SUPPORTED : v60.C1754o.a.NOT_SUPPORTED;
                } else {
                    this.j = v60.C1754o.a.SUPPORTED;
                }
            } catch (H50.C0246g e) {
                e = e;
                k.s(P50.a.d().s, e);
                this.j = v60.C1754o.a.SUPPORTED;
                if (this.j == v60.C1754o.a.SUPPORTED) {
                }
            } catch (java.io.IOException e2) {
                e = e2;
                k.s(P50.a.d().s, e);
                this.j = v60.C1754o.a.SUPPORTED;
                if (this.j == v60.C1754o.a.SUPPORTED) {
                }
            }
        }
        return this.j == v60.C1754o.a.SUPPORTED;
    }

    @Override // v60.AbstractC1745f
    public boolean j0() {
        return true;
    }

    @Override // v60.AbstractC1745f
    public java.io.File l() {
        java.lang.String strT = v60.g0.i().t("PATH");
        java.io.File fileY = v60.AbstractC1745f.Y(strT, "git");
        if (!v60.g0.i().v()) {
            return fileY;
        }
        if ((fileY == null || l.equals(fileY.getPath())) && v60.AbstractC1745f.Y(strT, "bash") != null) {
            try {
                java.lang.String strL = v60.AbstractC1745f.L(l0(), new java.lang.String[]{"bash", "--login", "-c", "which git"}, java.nio.charset.Charset.defaultCharset().name());
                if (!v60.e0.e(strL)) {
                    fileY = new java.io.File(strL);
                }
            } catch (H50.C0244e e) {
                k.i(e.getMessage());
            }
        }
        if (fileY == null || !l.equals(fileY.getPath())) {
            return fileY;
        }
        try {
            java.lang.String strL2 = v60.AbstractC1745f.L(l0(), new java.lang.String[]{"xcode-select", "-p"}, java.nio.charset.Charset.defaultCharset().name());
            if (!v60.e0.e(strL2)) {
                if (new java.io.File(new java.io.File(strL2), "usr/bin/git").exists()) {
                    return fileY;
                }
            }
        } catch (H50.C0244e unused) {
        }
        return null;
    }

    @Override // v60.AbstractC1745f
    public v60.AbstractC1745f.a r(java.io.File file) {
        return v60.C1758t.l(this, file);
    }

    public void t0(int i) {
        this.i = i;
    }

    public final int v0() throws java.io.IOException {
        int i = this.i;
        if (i != -1) {
            return i;
        }
        int iS0 = s0();
        this.i = iS0;
        return iS0;
    }

    @Override // v60.AbstractC1745f
    public boolean x() {
        return !v60.g0.i().v();
    }

    public C1754o(v60.AbstractC1745f abstractC1745f) {
        super(abstractC1745f);
        this.i = -1;
        this.j = v60.C1754o.a.UNDEFINED;
        if (abstractC1745f instanceof v60.C1754o) {
            this.i = ((v60.C1754o) abstractC1745f).i;
        }
    }
}
