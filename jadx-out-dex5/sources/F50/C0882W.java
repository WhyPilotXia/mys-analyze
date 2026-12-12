package f50;

@Lw.m
@Mw.d("base::android")
/* renamed from: f50.W, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0882W {
    public static final java.lang.String a = "FileUtils";
    public static java.util.function.Function<java.lang.String, java.lang.Boolean> b = new java.util.function.Function() { // from class: f50.V
        @Override // java.util.function.Function
        public final java.lang.Object apply(java.lang.Object obj) {
            return f50.C0882W.h((java.lang.String) obj);
        }
    };

    /* renamed from: f50.W$a */
    public interface a {
        java.lang.String a(java.lang.String filePath);
    }

    public static void b(java.io.InputStream inputStream, java.io.OutputStream outputStream) throws java.io.IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    public static void c(java.io.InputStream is2, java.io.File outFile) throws java.io.IOException {
        java.io.File file = new java.io.File(outFile.getPath() + ".tmp");
        java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(file);
        try {
            f50.C0909l0.u(a, "Writing to %s", outFile);
            b(is2, fileOutputStream);
            fileOutputStream.close();
            if (!file.renameTo(outFile)) {
                throw new java.io.IOException();
            }
        } catch (java.lang.Throwable th) {
            try {
                fileOutputStream.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static java.lang.String d(java.lang.String filePath) {
        return f50.C0883X.b().a(filePath);
    }

    public static java.lang.String e(java.lang.String file) {
        int iLastIndexOf = file.lastIndexOf(47);
        int iLastIndexOf2 = file.lastIndexOf(46);
        return iLastIndexOf >= iLastIndexOf2 ? "" : file.substring(iLastIndexOf2 + 1).toLowerCase(java.util.Locale.US);
    }

    public static long f(java.io.File file) {
        long jF = 0;
        if (file == null) {
            return 0L;
        }
        if (!file.isDirectory()) {
            return file.length();
        }
        java.io.File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return 0L;
        }
        for (java.io.File file2 : fileArrListFiles) {
            jF += f(file2);
        }
        return jF;
    }

    public static android.net.Uri g(java.io.File file) {
        android.net.Uri uriA;
        try {
            uriA = f50.AbstractC0879T.a(file);
        } catch (java.lang.IllegalArgumentException e) {
            f50.C0909l0.b(a, "Could not create content uri: " + java.lang.String.valueOf(e));
            uriA = null;
        }
        return uriA == null ? android.net.Uri.fromFile(file) : uriA;
    }

    public static /* synthetic */ java.lang.Boolean h(java.lang.String str) {
        return java.lang.Boolean.TRUE;
    }

    public static android.graphics.Bitmap i(android.content.Context context, android.net.Uri uri) throws java.io.IOException {
        try {
            android.os.ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            try {
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    f50.C0909l0.L(a, "Null ParcelFileDescriptor from uri " + java.lang.String.valueOf(uri));
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                java.io.FileDescriptor fileDescriptor = parcelFileDescriptorOpenFileDescriptor.getFileDescriptor();
                if (fileDescriptor == null) {
                    f50.C0909l0.L(a, "Null FileDescriptor from uri " + java.lang.String.valueOf(uri));
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
                android.graphics.Bitmap bitmapDecodeFileDescriptor = android.graphics.BitmapFactory.decodeFileDescriptor(fileDescriptor);
                if (bitmapDecodeFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return bitmapDecodeFileDescriptor;
                }
                f50.C0909l0.L(a, "Failed to decode image from uri " + java.lang.String.valueOf(uri));
                parcelFileDescriptorOpenFileDescriptor.close();
                return null;
            } finally {
            }
        } catch (java.io.IOException unused) {
            f50.C0909l0.L(a, "IO exception when reading uri " + java.lang.String.valueOf(uri));
            return null;
        }
    }

    public static byte[] j(java.io.InputStream inputStream) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        b(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static boolean k(java.io.File currentFile, java.util.function.Function<java.lang.String, java.lang.Boolean> canDelete) {
        java.io.File[] fileArrListFiles;
        if (!currentFile.exists()) {
            currentFile.delete();
            return true;
        }
        if (canDelete != null && !canDelete.apply(currentFile.getPath()).booleanValue()) {
            return true;
        }
        if (currentFile.isDirectory() && (fileArrListFiles = currentFile.listFiles()) != null) {
            for (java.io.File file : fileArrListFiles) {
                k(file, canDelete);
            }
        }
        boolean zDelete = currentFile.delete();
        if (!zDelete) {
            f50.C0909l0.c(a, "Failed to delete: %s", currentFile);
        }
        return zDelete;
    }
}
