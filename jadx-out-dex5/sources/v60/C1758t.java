package v60;

/* renamed from: v60.t, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1758t {
    public static final R60.c a = R60.e.l(v60.C1758t.class);
    public static final java.util.Random b = new java.util.Random();
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 4;
    public static final int g = 8;
    public static final int h = 16;

    public static java.io.File A(java.io.File file) {
        return v60.g0.i().v() ? new java.io.File(java.text.Normalizer.normalize(file.getPath(), java.text.Normalizer.Form.NFC)) : file;
    }

    public static java.lang.String B(java.lang.String str) {
        if (!v60.g0.i().v()) {
            return str;
        }
        if (str == null) {
            return null;
        }
        return java.text.Normalizer.normalize(str, java.text.Normalizer.Form.NFC);
    }

    public static java.lang.String C(java.io.File file) {
        java.lang.String path = file.getPath();
        return v60.g0.i().w() ? path.replace('\\', '/') : path;
    }

    public static java.lang.String D(java.io.File file) throws java.io.IOException {
        java.lang.String string = java.nio.file.Files.readSymbolicLink(M(file)).toString();
        return v60.g0.i().w() ? string.replace('\\', '/') : v60.g0.i().v() ? java.text.Normalizer.normalize(string, java.text.Normalizer.Form.NFC) : string;
    }

    public static java.lang.String E(java.lang.String str, java.lang.String str2) {
        return G(str, str2, K50.c.r, false);
    }

    public static java.lang.String F(java.lang.String str, java.lang.String str2) {
        return v60.AbstractC1745f.f.O(str, str2);
    }

    public static java.lang.String G(java.lang.String str, java.lang.String str2, java.lang.String str3, boolean z) {
        if (str.equals(str2)) {
            return "";
        }
        java.lang.String[] strArrSplit = str.split(java.util.regex.Pattern.quote(str3));
        java.lang.String[] strArrSplit2 = str2.split(java.util.regex.Pattern.quote(str3));
        int i = 0;
        while (i < strArrSplit.length && i < strArrSplit2.length && ((z && strArrSplit[i].equals(strArrSplit2[i])) || (!z && strArrSplit[i].equalsIgnoreCase(strArrSplit2[i])))) {
            i++;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i2 = i; i2 < strArrSplit.length; i2++) {
            sb.append(Y50.c.d);
            sb.append(str3);
        }
        while (i < strArrSplit2.length) {
            sb.append(strArrSplit2[i]);
            if (i < strArrSplit2.length - 1) {
                sb.append(str3);
            }
            i++;
        }
        return sb.toString();
    }

    public static void H(java.io.File file, java.io.File file2) throws java.io.IOException {
        I(file, file2, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
    }

    public static void I(java.io.File file, java.io.File file2, java.nio.file.CopyOption... copyOptionArr) throws java.io.IOException {
        int i = v60.AbstractC1745f.f.R() ? 10 : 1;
        while (true) {
            i--;
            if (i < 0) {
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().ca, file.getAbsolutePath(), file2.getAbsolutePath()));
            }
            try {
                try {
                    java.nio.file.Files.move(M(file), M(file2), copyOptionArr);
                    return;
                } catch (java.io.IOException unused) {
                    try {
                        java.lang.Thread.sleep(100L);
                    } catch (java.lang.InterruptedException e2) {
                        throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().ca, file.getAbsolutePath(), file2.getAbsolutePath()), e2);
                    }
                }
            } catch (java.nio.file.AtomicMoveNotSupportedException e3) {
                throw e3;
            } catch (java.io.IOException unused2) {
                if (!file2.delete()) {
                    h(file2, 17);
                }
                java.nio.file.Files.move(M(file), M(file2), copyOptionArr);
                return;
            }
        }
    }

    public static void J(java.io.File file, boolean z) throws java.io.IOException {
        java.nio.file.Files.setAttribute(M(file), "dos:hidden", java.lang.Boolean.valueOf(z), java.nio.file.LinkOption.NOFOLLOW_LINKS);
    }

    @java.lang.Deprecated
    public static void K(java.io.File file, long j) throws java.io.IOException {
        java.nio.file.Files.setLastModifiedTime(M(file), java.nio.file.attribute.FileTime.fromMillis(j));
    }

    public static void L(java.nio.file.Path path, java.time.Instant instant) throws java.io.IOException {
        java.nio.file.Files.setLastModifiedTime(path, java.nio.file.attribute.FileTime.from(instant));
    }

    public static java.nio.file.Path M(java.io.File file) throws java.io.IOException {
        try {
            return file.toPath();
        } catch (java.nio.file.InvalidPathException e2) {
            throw new java.io.IOException(e2);
        }
    }

    public static void N(java.nio.file.Path path) throws java.io.IOException {
        java.nio.channels.FileChannel fileChannelOpen = java.nio.channels.FileChannel.open(path, java.nio.file.StandardOpenOption.CREATE, java.nio.file.StandardOpenOption.APPEND, java.nio.file.StandardOpenOption.SYNC);
        if (fileChannelOpen != null) {
            fileChannelOpen.close();
        }
        java.nio.file.Files.setLastModifiedTime(path, java.nio.file.attribute.FileTime.from(java.time.Instant.now()));
    }

    public static boolean a(java.io.File file) {
        if (p(file)) {
            return java.nio.file.Files.isExecutable(file.toPath());
        }
        return false;
    }

    public static java.io.File b(java.io.File file) {
        if (file == null) {
            return null;
        }
        try {
            return file.getCanonicalFile();
        } catch (java.io.IOException unused) {
            return file;
        }
    }

    public static void c(java.io.File file) throws java.io.IOException {
        if (!file.createNewFile()) {
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().V2, file));
        }
    }

    public static java.nio.file.Path d(java.io.File file, java.lang.String str) throws java.io.IOException {
        java.nio.file.Path pathM = M(file);
        java.nio.file.LinkOption linkOption = java.nio.file.LinkOption.NOFOLLOW_LINKS;
        if (java.nio.file.Files.exists(pathM, linkOption)) {
            java.nio.file.attribute.BasicFileAttributes attributes = java.nio.file.Files.readAttributes(pathM, (java.lang.Class<java.nio.file.attribute.BasicFileAttributes>) java.nio.file.attribute.BasicFileAttributes.class, linkOption);
            if (attributes.isRegularFile() || attributes.isSymbolicLink()) {
                g(file);
            } else {
                h(file, 17);
            }
        }
        if (v60.g0.i().w()) {
            str = str.replace('/', '\\');
        }
        return java.nio.file.Files.createSymbolicLink(pathM, M(new java.io.File(str)), new java.nio.file.attribute.FileAttribute[0]);
    }

    public static java.io.File e(java.lang.String str, java.lang.String str2, java.io.File file) throws java.io.IOException {
        java.io.File fileCreateTempFile = java.io.File.createTempFile(str, str2, file);
        if (fileCreateTempFile.delete() && fileCreateTempFile.mkdir()) {
            return fileCreateTempFile;
        }
        throw new java.io.IOException(P50.a.d().n0);
    }

    public static long f(long j, long j2, long j3) {
        long jMax = java.lang.Math.max(0L, (j * 3) - j2);
        if (jMax > 0) {
            jMax = b.nextInt((int) java.lang.Math.min(jMax + 1, 2147483647L));
        }
        return java.lang.Math.max(java.lang.Math.min(jMax + j2, j3), j2);
    }

    public static void g(java.io.File file) throws java.io.IOException {
        h(file, 0);
    }

    public static void h(java.io.File file, int i) throws java.io.IOException {
        int i2;
        boolean writable;
        java.io.File[] fileArrListFiles;
        v60.AbstractC1745f abstractC1745f = v60.AbstractC1745f.f;
        if ((i & 4) == 0 || abstractC1745f.o(file)) {
            if ((i & 1) != 0 && abstractC1745f.y(file) && (fileArrListFiles = file.listFiles()) != null) {
                java.util.ArrayList arrayList = new java.util.ArrayList();
                java.util.ArrayList arrayList2 = new java.util.ArrayList();
                for (java.io.File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        arrayList.add(file2);
                    } else {
                        arrayList2.add(file2);
                    }
                }
                java.util.Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    h((java.io.File) it.next(), i);
                }
                java.util.Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    h((java.io.File) it2.next(), i);
                }
            }
            if ((i & 16) != 0 && !file.isDirectory()) {
                if ((i & 8) == 0) {
                    throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().f3, file.getAbsolutePath()));
                }
                return;
            }
            java.nio.file.Path path = file.toPath();
            java.io.IOException e2 = null;
            do {
                try {
                    java.nio.file.Files.delete(path);
                    return;
                } catch (java.io.FileNotFoundException e3) {
                    e = e3;
                    n(file, e, i, 12);
                    return;
                } catch (java.nio.file.DirectoryNotEmptyException e4) {
                    n(file, e4, i, 8);
                    return;
                } catch (java.nio.file.NoSuchFileException e5) {
                    e = e5;
                    n(file, e, i, 12);
                    return;
                } catch (java.io.IOException e6) {
                    writable = !file.canWrite() ? file.setWritable(true) : false;
                    if (!writable) {
                        e2 = e6;
                    }
                }
            } while (writable);
            if ((i & 2) != 0) {
                for (i2 = 1; i2 < 10; i2++) {
                    try {
                        java.lang.Thread.sleep(100L);
                    } catch (java.lang.InterruptedException unused) {
                    }
                    try {
                        java.nio.file.Files.deleteIfExists(path);
                        return;
                    } catch (java.io.IOException e7) {
                        e2 = e7;
                    }
                }
            }
            n(file, e2, i, 8);
        }
    }

    public static boolean i(java.io.File file) {
        return java.nio.file.Files.exists(file.toPath(), java.nio.file.LinkOption.NOFOLLOW_LINKS);
    }

    public static java.nio.file.attribute.BasicFileAttributes j(java.io.File file) throws java.io.IOException {
        return java.nio.file.Files.readAttributes(file.toPath(), java.nio.file.attribute.BasicFileAttributes.class, java.nio.file.LinkOption.NOFOLLOW_LINKS);
    }

    public static v60.AbstractC1745f.a k(v60.AbstractC1745f abstractC1745f, java.io.File file) throws java.io.IOException {
        try {
            java.nio.file.Path pathM = M(file);
            java.nio.file.attribute.BasicFileAttributes attributes = ((java.nio.file.attribute.BasicFileAttributeView) pathM.getFileSystem().provider().getFileAttributeView(pathM, java.nio.file.attribute.BasicFileAttributeView.class, java.nio.file.LinkOption.NOFOLLOW_LINKS)).readAttributes();
            return new v60.AbstractC1745f.a(abstractC1745f, file, true, attributes.isDirectory(), abstractC1745f.j0() ? file.canExecute() : false, attributes.isSymbolicLink(), attributes.isRegularFile(), attributes.creationTime().toMillis(), attributes.lastModifiedTime().toInstant(), attributes.isSymbolicLink() ? e60.C0805v.b(D(file)).length : attributes.size());
        } catch (java.io.IOException unused) {
            return new v60.AbstractC1745f.a(file, abstractC1745f);
        }
    }

    public static v60.AbstractC1745f.a l(v60.AbstractC1745f abstractC1745f, java.io.File file) throws java.io.IOException {
        try {
            java.nio.file.Path pathM = M(file);
            java.nio.file.attribute.PosixFileAttributes attributes = ((java.nio.file.attribute.PosixFileAttributeView) pathM.getFileSystem().provider().getFileAttributeView(pathM, java.nio.file.attribute.PosixFileAttributeView.class, java.nio.file.LinkOption.NOFOLLOW_LINKS)).readAttributes();
            return new v60.AbstractC1745f.a(abstractC1745f, file, true, attributes.isDirectory(), attributes.permissions().contains(java.nio.file.attribute.PosixFilePermission.OWNER_EXECUTE), attributes.isSymbolicLink(), attributes.isRegularFile(), attributes.creationTime().toMillis(), attributes.lastModifiedTime().toInstant(), attributes.size());
        } catch (java.io.IOException unused) {
            return new v60.AbstractC1745f.a(file, abstractC1745f);
        }
    }

    public static long m(java.io.File file) throws java.io.IOException {
        java.nio.file.Path pathM = M(file);
        return java.nio.file.Files.isSymbolicLink(pathM) ? java.nio.file.Files.readSymbolicLink(pathM).toString().getBytes(java.nio.charset.StandardCharsets.UTF_8).length : java.nio.file.Files.size(pathM);
    }

    public static void n(java.io.File file, java.io.IOException iOException, int i, int i2) throws java.io.IOException {
        if (iOException != null && (i & i2) == 0) {
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().f3, file.getAbsolutePath()), iOException);
        }
    }

    public static boolean o(java.io.File file) {
        return java.nio.file.Files.isDirectory(file.toPath(), java.nio.file.LinkOption.NOFOLLOW_LINKS);
    }

    public static boolean p(java.io.File file) {
        return java.nio.file.Files.isRegularFile(file.toPath(), java.nio.file.LinkOption.NOFOLLOW_LINKS);
    }

    public static boolean q(java.io.File file) throws java.io.IOException {
        return java.nio.file.Files.isHidden(M(file));
    }

    public static boolean r(java.io.IOException iOException) {
        java.lang.String message = iOException.getMessage();
        return message != null && message.toLowerCase(java.util.Locale.ROOT).matches("stale .*file .*handle");
    }

    public static boolean s(java.lang.Throwable th) {
        while (th != null) {
            if ((th instanceof java.io.IOException) && r((java.io.IOException) th)) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public static boolean t(java.io.File file) {
        return java.nio.file.Files.isSymbolicLink(file.toPath());
    }

    @java.lang.Deprecated
    public static long u(java.io.File file) throws java.io.IOException {
        return java.nio.file.Files.getLastModifiedTime(M(file), java.nio.file.LinkOption.NOFOLLOW_LINKS).toMillis();
    }

    public static java.time.Instant v(java.nio.file.Path path) {
        try {
            return java.nio.file.Files.getLastModifiedTime(path, java.nio.file.LinkOption.NOFOLLOW_LINKS).toInstant();
        } catch (java.nio.file.NoSuchFileException unused) {
            a.G("Cannot read lastModifiedInstant since path {} does not exist", path);
            return java.time.Instant.EPOCH;
        } catch (java.io.IOException e2) {
            a.b(java.text.MessageFormat.format(P50.a.d().x9, path), e2);
            return java.time.Instant.ofEpochMilli(path.toFile().lastModified());
        }
    }

    public static void w(java.io.File file) throws java.io.IOException {
        x(file, false);
    }

    public static void x(java.io.File file, boolean z) throws java.io.IOException {
        if (file.mkdir()) {
            return;
        }
        if (!z || !file.isDirectory()) {
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().y7, file.getAbsolutePath()));
        }
    }

    public static void y(java.io.File file) throws java.io.IOException {
        z(file, false);
    }

    public static void z(java.io.File file, boolean z) throws java.io.IOException {
        if (file.mkdirs()) {
            return;
        }
        if (!z || !file.isDirectory()) {
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().z7, file.getAbsolutePath()));
        }
    }
}
