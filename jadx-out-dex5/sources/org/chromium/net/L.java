package org.chromium.net;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class L implements java.io.FileFilter {
    public final java.util.HashSet<java.lang.String> a = new java.util.HashSet<>();
    public final java.util.HashSet<java.lang.String> b = new java.util.HashSet<>();
    public final java.util.HashSet<java.lang.String> c = new java.util.HashSet<>();
    public final android.webkit.MimeTypeMap d;
    public boolean e;
    public final boolean f;

    public L(java.util.List<java.lang.String> mimeTypes, boolean acceptDirectory) {
        java.util.Iterator<java.lang.String> it = mimeTypes.iterator();
        while (it.hasNext()) {
            java.lang.String lowerCase = it.next().trim().toLowerCase(java.util.Locale.US);
            if (lowerCase.startsWith(".")) {
                this.a.add(lowerCase.substring(1));
            } else if (lowerCase.equals("*/*")) {
                this.e = true;
            } else if (lowerCase.endsWith("/*")) {
                this.c.add(lowerCase.substring(0, lowerCase.length() - 2));
            } else if (lowerCase.contains(K50.c.r)) {
                this.b.add(lowerCase);
            }
        }
        this.d = android.webkit.MimeTypeMap.getSingleton();
        this.f = acceptDirectory;
    }

    public static java.lang.String b(java.lang.String mimeType) {
        return mimeType.split(K50.c.r, 2)[0];
    }

    public boolean a(android.net.Uri uri, java.lang.String mimeType) {
        if (uri != null) {
            java.lang.String lowerCase = android.webkit.MimeTypeMap.getFileExtensionFromUrl(uri.toString()).toLowerCase(java.util.Locale.US);
            if (this.a.contains(lowerCase)) {
                return true;
            }
            if (mimeType == null) {
                mimeType = c(lowerCase);
            }
        }
        if (mimeType != null) {
            return this.e || this.b.contains(mimeType) || this.c.contains(b(mimeType));
        }
        return false;
    }

    @Override // java.io.FileFilter
    public boolean accept(java.io.File file) {
        return file.isDirectory() ? this.f : a(android.net.Uri.fromFile(file), null);
    }

    public final java.lang.String c(java.lang.String ext) {
        java.lang.String mimeTypeFromExtension = this.d.getMimeTypeFromExtension(ext);
        if (mimeTypeFromExtension != null) {
            return mimeTypeFromExtension.toLowerCase(java.util.Locale.US);
        }
        return null;
    }
}
