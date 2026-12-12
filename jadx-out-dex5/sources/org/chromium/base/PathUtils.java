package org.chromium.base;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class PathUtils {
    public static final java.lang.String a = "PathUtils";
    public static final java.lang.String b = "textures";
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public static final java.util.concurrent.atomic.AtomicBoolean g = new java.util.concurrent.atomic.AtomicBoolean();
    public static java.util.concurrent.FutureTask<java.lang.String[]> h;
    public static java.lang.String i;
    public static java.lang.String j;
    public static java.lang.String k;
    public static java.lang.String l;
    public static final /* synthetic */ boolean m = false;

    public static void b(java.lang.String path, int mode) throws android.system.ErrnoException {
        try {
            android.system.Os.chmod(path, mode);
        } catch (java.lang.Exception unused) {
            f50.C0909l0.b(a, "Failed to set permissions for path \"" + path + q20.g.g);
        }
    }

    public static java.lang.String c(int index) {
        return d()[index];
    }

    public static java.lang.String[] d() {
        if (!h.isDone()) {
            f50.Q0 q0D = f50.Q0.d();
            try {
                h.run();
                if (q0D != null) {
                    q0D.close();
                }
            } catch (java.lang.Throwable th) {
                if (q0D != null) {
                    try {
                        q0D.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        try {
            return h.get();
        } catch (java.lang.Exception e2) {
            throw f50.C0899g0.a(e2);
        }
    }

    public static boolean e(java.lang.String path, android.content.Context context) throws java.io.IOException {
        java.io.File file = new java.io.File(path);
        java.io.File dataDir = context.getDataDir();
        java.io.File externalFilesDir = f50.C0869I.f().getExternalFilesDir(null);
        try {
            java.nio.file.Path realPath = file.toPath().toRealPath(new java.nio.file.LinkOption[0]);
            if (!realPath.startsWith(dataDir.toPath().toRealPath(new java.nio.file.LinkOption[0]))) {
                if (externalFilesDir == null) {
                    return false;
                }
                if (!realPath.startsWith(externalFilesDir.toPath().toRealPath(new java.nio.file.LinkOption[0]))) {
                    return false;
                }
            }
            return true;
        } catch (java.lang.Exception unused) {
            return false;
        }
    }

    public static void f() {
        g.set(false);
        h = null;
        i = null;
        j = null;
        k = null;
        l = null;
    }

    public static void g(java.lang.String suffix) {
        h(suffix, null);
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String[] getAllPrivateDownloadsDirectories() {
        java.util.List arrayList = new java.util.ArrayList();
        f50.Q0 q0D = f50.Q0.d();
        try {
            java.io.File[] externalFilesDirs = f50.C0869I.f().getExternalFilesDirs(android.os.Environment.DIRECTORY_DOWNLOADS);
            if (externalFilesDirs != null) {
                arrayList = java.util.Arrays.asList(externalFilesDirs);
            }
            if (q0D != null) {
                q0D.close();
            }
            return k(arrayList);
        } catch (java.lang.Throwable th) {
            if (q0D != null) {
                try {
                    q0D.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String getCacheDirectory() {
        return c(2);
    }

    @internal.org.jni_zero.CalledByNative
    public static long getCacheQuotaBytes() {
        try {
            android.os.storage.StorageManager storageManager = (android.os.storage.StorageManager) f50.C0869I.f().getSystemService(android.os.storage.StorageManager.class);
            return storageManager.getCacheQuotaBytes(storageManager.getUuidForPath(new java.io.File(getCacheDirectory())));
        } catch (java.lang.Exception unused) {
            return -1L;
        }
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String getDataDirectory() {
        return c(0);
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String getDownloadsDirectory() {
        f50.Q0 q0C = f50.Q0.c();
        try {
            java.lang.String[] allPrivateDownloadsDirectories = getAllPrivateDownloadsDirectories();
            java.lang.String str = allPrivateDownloadsDirectories.length == 0 ? "" : allPrivateDownloadsDirectories[0];
            if (q0C != null) {
                q0C.close();
            }
            return str;
        } catch (java.lang.Throwable th) {
            if (q0C != null) {
                try {
                    q0C.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @internal.org.jni_zero.CalledByNative
    @i.Y(30)
    public static java.lang.String[] getExternalDownloadVolumesNames() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.String str : android.provider.MediaStore.getExternalVolumeNames(f50.C0869I.f())) {
            if (!android.text.TextUtils.isEmpty(str) && !str.contains("external_primary")) {
                android.os.storage.StorageManager storageManager = (android.os.storage.StorageManager) f50.C0869I.f().getSystemService(android.os.storage.StorageManager.class);
                android.net.Uri contentUri = android.provider.MediaStore.Files.getContentUri(str);
                try {
                    java.io.File fileA = com.mihoyo.hyperion.utils.G0.a(storageManager.getStorageVolume(contentUri));
                    java.io.File file = new java.io.File(fileA, android.os.Environment.DIRECTORY_DOWNLOADS);
                    if (!file.isDirectory()) {
                        f50.C0909l0.O(a, "Download dir missing: %s, parent dir:%s, isDirectory:%s", file.getAbsolutePath(), fileA.getAbsolutePath(), java.lang.Boolean.valueOf(fileA.isDirectory()));
                    }
                    arrayList.add(file);
                } catch (java.lang.Exception e2) {
                    f50.C0909l0.o(a, "Failed to get storage volume for uri: " + java.lang.String.valueOf(contentUri), e2);
                }
            }
        }
        return k(arrayList);
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String getExternalStorageDirectory() {
        return android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String getNativeLibraryDirectory() {
        android.content.pm.ApplicationInfo applicationInfo = f50.C0869I.f().getApplicationInfo();
        int i2 = applicationInfo.flags;
        return ((i2 & 128) != 0 || (i2 & 1) == 0) ? applicationInfo.nativeLibraryDir : "/system/lib/";
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String getThumbnailCacheDirectory() {
        return c(1);
    }

    public static void h(java.lang.String suffix, java.lang.String cacheSubDir) {
        i(null, null, suffix, cacheSubDir);
    }

    public static void i(java.lang.String dataBasePath, java.lang.String cacheBasePath, java.lang.String dataDirSuffix, java.lang.String cacheSubDir) {
        if (g.getAndSet(true)) {
            return;
        }
        k = dataBasePath;
        l = cacheBasePath;
        i = dataDirSuffix;
        j = cacheSubDir;
        h = new java.util.concurrent.FutureTask<>(new java.util.concurrent.Callable() { // from class: f50.C0
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return org.chromium.base.PathUtils.j();
            }
        });
        l50.d.i.execute(h);
    }

    @Lw.q({"sDataDirectorySuffix"})
    public static java.lang.String[] j() throws android.system.ErrnoException {
        java.io.File file;
        java.io.File dir;
        java.lang.String[] strArr = new java.lang.String[3];
        android.content.Context contextF = f50.C0869I.f();
        if (k == null) {
            file = contextF.getDir(i, 0);
            dir = contextF.getDir(b, 0);
        } else {
            file = new java.io.File(k, i);
            file.mkdirs();
            java.io.File file2 = new java.io.File(k, b);
            file2.mkdirs();
            dir = file2;
        }
        java.io.File file3 = l != null ? new java.io.File(l) : contextF.getCacheDir();
        if (file3 != null) {
            if (j != null) {
                file3 = new java.io.File(file3, j);
            }
            if (l != null || j != null) {
                file3.mkdirs();
                b(file3.getPath(), 1472);
            }
            strArr[2] = file3.getPath();
        }
        java.lang.String path = file.getPath();
        strArr[0] = path;
        b(path, 448);
        strArr[1] = dir.getPath();
        return strArr;
    }

    public static java.lang.String[] k(java.util.List<java.io.File> files) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.io.File file : files) {
            if (file != null && !android.text.TextUtils.isEmpty(file.getAbsolutePath())) {
                arrayList.add(file.getAbsolutePath());
            }
        }
        return (java.lang.String[]) arrayList.toArray(new java.lang.String[arrayList.size()]);
    }
}
