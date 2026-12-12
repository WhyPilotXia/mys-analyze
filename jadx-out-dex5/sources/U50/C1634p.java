package u50;

/* renamed from: u50.p, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1634p {

    @i.n0
    public static final java.lang.String a = "android.net.http.FLAGS_FILE_PROVIDER";

    @i.n0
    public static final java.lang.String b = "app_httpflags";

    @i.n0
    public static final java.lang.String c = "flags.binarypb";

    @i.n0
    public static final java.lang.String d = "HttpFlagsLoader";
    public static u50.C1635q e = null;
    public static java.lang.String f = null;
    public static final java.lang.Object g = new java.lang.Object();

    @i.n0
    public static final java.lang.String h = "Cronet_log_me";
    public static final /* synthetic */ boolean i = false;

    @i.n0
    public static void a() {
        e = null;
        f = null;
    }

    public static java.io.File b(android.content.pm.ApplicationInfo providerApplicationInfo) {
        return new java.io.File(new java.io.File(new java.io.File(providerApplicationInfo.deviceProtectedDataDir), b), c);
    }

    public static u50.C1635q c(android.content.Context context, java.lang.String version, boolean isLoadedFromApi, boolean isTelemetryEnabled) {
        u50.C1630l c1630lE;
        synchronized (g) {
            try {
                java.lang.String str = f;
                if (str != null && !version.equals(str)) {
                    throw new java.lang.IllegalStateException("getHttpFlags() called multiple times with different versions");
                }
                u50.C1635q c1635q = e;
                if (c1635q != null) {
                    return c1635q;
                }
                f = version;
                i50.C1030i c1030iA = i50.C1030i.a("HttpFlagsLoader#getHttpFlags loading flags");
                try {
                    if (org.chromium.net.impl.m.e(context)) {
                        c1630lE = e(context);
                    } else {
                        android.util.Log.d(d, "Not loading HTTP flags because they are disabled in the manifest");
                        c1630lE = null;
                    }
                    if (c1630lE == null) {
                        c1630lE = (u50.C1630l) u50.C1630l.I1().build();
                    }
                    u50.C1635q c1635qD = u50.C1635q.d(c1630lE, context.getPackageName(), version, isTelemetryEnabled);
                    e = c1635qD;
                    u50.C1635q.b bVar = c1635qD.b().get(h);
                    if (bVar != null) {
                        android.util.Log.i(d, java.lang.String.format("HTTP flags log line (%s): %s", isLoadedFromApi ? "API" : "Impl", bVar.h()));
                    }
                    u50.C1635q c1635q2 = e;
                    if (c1030iA != null) {
                        c1030iA.close();
                    }
                    return c1635q2;
                } finally {
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @i.Q
    public static android.content.pm.ApplicationInfo d(android.content.Context context) {
        i50.C1030i c1030iA = i50.C1030i.a("HttpFlagsLoader#getProviderApplicationInfo");
        try {
            android.content.pm.ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(new android.content.Intent(a), 1048576);
            if (resolveInfoResolveService != null) {
                android.content.pm.ApplicationInfo applicationInfo = resolveInfoResolveService.serviceInfo.applicationInfo;
                if (c1030iA != null) {
                    c1030iA.close();
                }
                return applicationInfo;
            }
            android.util.Log.i(d, "Unable to resolve the HTTP flags file provider package. This is expected if the host system is not set up to provide HTTP flags.");
            if (c1030iA == null) {
                return null;
            }
            c1030iA.close();
            return null;
        } catch (java.lang.Throwable th) {
            if (c1030iA != null) {
                try {
                    c1030iA.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @i.n0
    @i.Q
    public static u50.C1630l e(android.content.Context context) {
        try {
            android.content.pm.ApplicationInfo applicationInfoD = d(context);
            if (applicationInfoD == null) {
                return null;
            }
            android.util.Log.d(d, java.lang.String.format("Found application exporting HTTP flags: %s", applicationInfoD.packageName));
            java.io.File fileB = b(applicationInfoD);
            android.util.Log.d(d, java.lang.String.format("HTTP flags file path: %s", fileB.getAbsolutePath()));
            u50.C1630l c1630lF = f(fileB);
            if (c1630lF == null) {
                return null;
            }
            android.util.Log.d(d, java.lang.String.format("Successfully loaded HTTP flags: %s", c1630lF));
            return c1630lF;
        } catch (java.lang.RuntimeException e2) {
            android.util.Log.i(d, "Unable to load HTTP flags file", e2);
            return null;
        }
    }

    @i.Q
    public static u50.C1630l f(java.io.File file) {
        i50.C1030i c1030iA = i50.C1030i.a("HttpFlagsLoader#loadFlagsFile");
        try {
            try {
                java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file);
                try {
                    u50.C1630l c1630lK1 = u50.C1630l.K1(fileInputStream);
                    fileInputStream.close();
                    if (c1030iA != null) {
                        c1030iA.close();
                    }
                    return c1630lK1;
                } catch (java.lang.Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (java.lang.Throwable th3) {
                if (c1030iA != null) {
                    try {
                        c1030iA.close();
                    } catch (java.lang.Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (java.io.FileNotFoundException unused) {
            android.util.Log.i(d, java.lang.String.format("HTTP flags file `%s` is missing. This is expected if HTTP flags functionality is currently disabled in the host system.", file.getPath()));
            if (c1030iA == null) {
                return null;
            }
            c1030iA.close();
            return null;
        } catch (java.io.IOException e2) {
            throw new java.lang.RuntimeException("Unable to read HTTP flags file", e2);
        }
    }
}
