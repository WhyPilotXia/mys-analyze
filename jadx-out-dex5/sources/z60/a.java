package z60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a implements z60.c.a {

    /* renamed from: z60.a$a, reason: collision with other inner class name */
    public static class C0193a {
        public java.util.zip.ZipFile a;
        public java.util.zip.ZipEntry b;

        public C0193a(java.util.zip.ZipFile zipFile, java.util.zip.ZipEntry zipEntry) {
            this.a = zipFile;
            this.b = zipEntry;
        }
    }

    @Override // z60.c.a
    public void a(android.content.Context context, java.lang.String[] strArr, java.lang.String str, java.io.File file, z60.d dVar) throws java.lang.Throwable {
        java.io.InputStream inputStream;
        java.io.FileOutputStream fileOutputStream;
        z60.a.C0193a c0193a = null;
        closeable = null;
        java.io.Closeable closeable = null;
        try {
            z60.a.C0193a c0193aC = c(context, strArr, str, dVar);
            try {
                if (c0193aC == null) {
                    throw new z60.b(str);
                }
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    if (i >= 5) {
                        dVar.e("FATAL! Couldn't extract the library from the APK!");
                        try {
                            java.util.zip.ZipFile zipFile = c0193aC.a;
                            if (zipFile != null) {
                                zipFile.close();
                                return;
                            }
                            return;
                        } catch (java.io.IOException unused) {
                            return;
                        }
                    }
                    dVar.f("Found %s! Extracting...", str);
                    try {
                        if (file.exists() || file.createNewFile()) {
                            try {
                                inputStream = c0193aC.a.getInputStream(c0193aC.b);
                                try {
                                    fileOutputStream = new java.io.FileOutputStream(file);
                                } catch (java.io.FileNotFoundException unused2) {
                                    fileOutputStream = null;
                                    d(inputStream);
                                    d(fileOutputStream);
                                    i = i2;
                                } catch (java.io.IOException unused3) {
                                    fileOutputStream = null;
                                    d(inputStream);
                                    d(fileOutputStream);
                                    i = i2;
                                } catch (java.lang.Throwable th) {
                                    th = th;
                                }
                                try {
                                    long jB = b(inputStream, fileOutputStream);
                                    fileOutputStream.getFD().sync();
                                    if (jB == file.length()) {
                                        d(inputStream);
                                        d(fileOutputStream);
                                        file.setReadable(true, false);
                                        file.setExecutable(true, false);
                                        file.setWritable(true);
                                        try {
                                            java.util.zip.ZipFile zipFile2 = c0193aC.a;
                                            if (zipFile2 != null) {
                                                zipFile2.close();
                                                return;
                                            }
                                            return;
                                        } catch (java.io.IOException unused4) {
                                            return;
                                        }
                                    }
                                    d(inputStream);
                                    d(fileOutputStream);
                                } catch (java.io.FileNotFoundException unused5) {
                                    d(inputStream);
                                    d(fileOutputStream);
                                    i = i2;
                                } catch (java.io.IOException unused6) {
                                    d(inputStream);
                                    d(fileOutputStream);
                                    i = i2;
                                } catch (java.lang.Throwable th2) {
                                    th = th2;
                                    closeable = fileOutputStream;
                                    d(inputStream);
                                    d(closeable);
                                    throw th;
                                }
                            } catch (java.io.FileNotFoundException unused7) {
                                inputStream = null;
                            } catch (java.io.IOException unused8) {
                                inputStream = null;
                            } catch (java.lang.Throwable th3) {
                                th = th3;
                                inputStream = null;
                            }
                        }
                    } catch (java.io.IOException unused9) {
                    }
                    i = i2;
                }
            } catch (java.lang.Throwable th4) {
                th = th4;
                c0193a = c0193aC;
                if (c0193a != null) {
                    try {
                        java.util.zip.ZipFile zipFile3 = c0193a.a;
                        if (zipFile3 != null) {
                            zipFile3.close();
                        }
                    } catch (java.io.IOException unused10) {
                    }
                }
                throw th;
            }
        } catch (java.lang.Throwable th5) {
            th = th5;
        }
    }

    public final long b(java.io.InputStream inputStream, java.io.OutputStream outputStream) throws java.io.IOException {
        byte[] bArr = new byte[4096];
        long j = 0;
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                outputStream.flush();
                return j;
            }
            outputStream.write(bArr, 0, i);
            j += i;
        }
    }

    public final z60.a.C0193a c(android.content.Context context, java.lang.String[] strArr, java.lang.String str, z60.d dVar) throws java.io.IOException {
        java.util.zip.ZipFile zipFile = null;
        for (java.lang.String str2 : e(context)) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (i >= 5) {
                    break;
                }
                try {
                    zipFile = new java.util.zip.ZipFile(new java.io.File(str2), 1);
                    break;
                } catch (java.io.IOException unused) {
                    i = i2;
                }
            }
            if (zipFile != null) {
                int i3 = 0;
                while (true) {
                    int i4 = i3 + 1;
                    if (i3 < 5) {
                        for (java.lang.String str3 : strArr) {
                            java.lang.StringBuilder sb = new java.lang.StringBuilder();
                            sb.append("lib");
                            char c = java.io.File.separatorChar;
                            sb.append(c);
                            sb.append(str3);
                            sb.append(c);
                            sb.append(str);
                            java.lang.String string = sb.toString();
                            dVar.f("Looking for %s in APK %s...", string, str2);
                            java.util.zip.ZipEntry entry = zipFile.getEntry(string);
                            if (entry != null) {
                                return new z60.a.C0193a(zipFile, entry);
                            }
                        }
                        i3 = i4;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (java.io.IOException unused2) {
                        }
                    }
                }
            }
        }
        return null;
    }

    public final void d(java.io.Closeable closeable) throws java.io.IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (java.io.IOException unused) {
            }
        }
    }

    public final java.lang.String[] e(android.content.Context context) {
        android.content.pm.ApplicationInfo applicationInfo = context.getApplicationInfo();
        java.lang.String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new java.lang.String[]{applicationInfo.sourceDir};
        }
        java.lang.String[] strArr2 = new java.lang.String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        java.lang.System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }
}
