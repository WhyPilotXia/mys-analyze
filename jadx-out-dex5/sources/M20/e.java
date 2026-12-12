package M20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e {
    public static void a(java.io.File file) throws java.io.IOException {
        c(file, file, null);
    }

    public static void b(java.io.File file, java.io.File file2) throws java.io.IOException {
        c(file, file2, null);
    }

    public static void c(java.io.File file, java.io.File file2, java.util.Map<java.lang.String, java.lang.String> map) throws java.io.IOException {
        if (map == null) {
            map = new java.util.HashMap<>();
        }
        map.put(W20.a.c.p, "-1");
        java.io.File fileCreateTempFile = java.io.File.createTempFile("commons-compress", "pack200normalize");
        try {
            java.io.OutputStream outputStreamNewOutputStream = java.nio.file.Files.newOutputStream(fileCreateTempFile.toPath(), new java.nio.file.OpenOption[0]);
            try {
                java.util.jar.JarFile jarFile = new java.util.jar.JarFile(file);
                try {
                    W20.a.c cVarA = W20.a.a();
                    cVarA.c().putAll(map);
                    cVarA.d(jarFile, outputStreamNewOutputStream);
                    jarFile.close();
                    if (outputStreamNewOutputStream != null) {
                        outputStreamNewOutputStream.close();
                    }
                    W20.a.d dVarB = W20.a.b();
                    java.util.jar.JarOutputStream jarOutputStream = new java.util.jar.JarOutputStream(java.nio.file.Files.newOutputStream(file2.toPath(), new java.nio.file.OpenOption[0]));
                    try {
                        dVarB.g(fileCreateTempFile, jarOutputStream);
                        jarOutputStream.close();
                        if (fileCreateTempFile.delete()) {
                            return;
                        }
                        fileCreateTempFile.deleteOnExit();
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (java.lang.Throwable th) {
            if (!fileCreateTempFile.delete()) {
                fileCreateTempFile.deleteOnExit();
            }
            throw th;
        }
    }

    public static void d(java.io.File file, java.util.Map<java.lang.String, java.lang.String> map) throws java.io.IOException {
        c(file, file, map);
    }
}
