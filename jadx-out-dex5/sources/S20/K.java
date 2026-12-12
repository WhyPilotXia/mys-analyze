package S20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class K {
    public static S20.K.a a = new S20.K.a("org.harmony.apache.pack200", null);

    public static class a extends java.util.logging.Logger {
        public boolean a;

        public a(java.lang.String str, java.lang.String str2) {
            super(str, str2);
            this.a = false;
        }

        public void a(boolean z) {
            this.a = z;
        }

        @Override // java.util.logging.Logger
        public void log(java.util.logging.LogRecord logRecord) {
            if (this.a) {
                super.log(logRecord);
            }
        }
    }

    static {
        java.util.logging.LogManager.getLogManager().addLogger(a);
    }

    public static void b(S20.I i) throws java.lang.SecurityException, java.io.IOException {
        java.lang.String strI = i.i();
        if (strI != null) {
            java.util.logging.FileHandler fileHandler = new java.util.logging.FileHandler(strI, false);
            fileHandler.setFormatter(new java.util.logging.SimpleFormatter());
            a.addHandler(fileHandler);
            a.setUseParentHandlers(false);
        }
        a.a(i.w());
    }

    public static void c(java.util.jar.JarFile jarFile, java.io.OutputStream outputStream) throws java.io.IOException {
        java.util.jar.JarOutputStream jarOutputStream = new java.util.jar.JarOutputStream(outputStream);
        jarOutputStream.setComment("PACK200");
        byte[] bArr = new byte[16384];
        java.util.Enumeration<java.util.jar.JarEntry> enumerationEntries = jarFile.entries();
        while (enumerationEntries.hasMoreElements()) {
            java.util.jar.JarEntry jarEntryNextElement = enumerationEntries.nextElement();
            jarOutputStream.putNextEntry(jarEntryNextElement);
            java.io.InputStream inputStream = jarFile.getInputStream(jarEntryNextElement);
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    jarOutputStream.write(bArr, 0, i);
                }
            }
            jarOutputStream.closeEntry();
            h("Packed " + jarEntryNextElement.getName());
        }
        jarFile.close();
        jarOutputStream.close();
    }

    public static void d(java.util.jar.JarInputStream jarInputStream, java.io.OutputStream outputStream) throws java.io.IOException {
        java.util.jar.JarOutputStream jarOutputStream = new java.util.jar.JarOutputStream(outputStream, jarInputStream.getManifest());
        jarOutputStream.setComment("PACK200");
        h("Packed META-INF/MANIFEST.MF");
        byte[] bArr = new byte[16384];
        while (true) {
            java.util.jar.JarEntry nextJarEntry = jarInputStream.getNextJarEntry();
            if (nextJarEntry == null) {
                jarInputStream.close();
                jarOutputStream.close();
                return;
            }
            jarOutputStream.putNextEntry(nextJarEntry);
            while (true) {
                int i = jarInputStream.read(bArr);
                if (i != -1) {
                    jarOutputStream.write(bArr, 0, i);
                }
            }
            h("Packed " + nextJarEntry.getName());
        }
    }

    public static java.util.List e(java.util.jar.JarFile jarFile, boolean z) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Enumeration<java.util.jar.JarEntry> enumerationEntries = jarFile.entries();
        while (enumerationEntries.hasMoreElements()) {
            java.util.jar.JarEntry jarEntryNextElement = enumerationEntries.nextElement();
            arrayList.add(new S20.C0318a.C0063a(i(jarEntryNextElement, new java.io.BufferedInputStream(jarFile.getInputStream(jarEntryNextElement))), jarEntryNextElement));
        }
        if (!z) {
            j(arrayList);
        }
        return arrayList;
    }

    public static java.util.List f(java.util.jar.JarInputStream jarInputStream, boolean z) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.jar.Manifest manifest = jarInputStream.getManifest();
        if (manifest != null) {
            java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
            manifest.write(byteArrayOutputStream);
            arrayList.add(new S20.C0318a.C0063a("META-INF/MANIFEST.MF", byteArrayOutputStream.toByteArray(), 0L));
        }
        while (true) {
            java.util.jar.JarEntry nextJarEntry = jarInputStream.getNextJarEntry();
            if (nextJarEntry == null) {
                break;
            }
            arrayList.add(new S20.C0318a.C0063a(i(nextJarEntry, new java.io.BufferedInputStream(jarInputStream)), nextJarEntry));
        }
        if (!z) {
            j(arrayList);
        }
        return arrayList;
    }

    public static /* synthetic */ int g(java.lang.Object obj, java.lang.Object obj2) {
        if (!(obj instanceof S20.C0318a.C0063a) || !(obj2 instanceof S20.C0318a.C0063a)) {
            throw new java.lang.IllegalArgumentException();
        }
        java.lang.String strE = ((S20.C0318a.C0063a) obj).e();
        java.lang.String strE2 = ((S20.C0318a.C0063a) obj2).e();
        if (strE.equals(strE2)) {
            return 0;
        }
        if ("META-INF/MANIFEST.MF".equals(strE)) {
            return -1;
        }
        if ("META-INF/MANIFEST.MF".equals(strE2)) {
            return 1;
        }
        return strE.compareTo(strE2);
    }

    public static void h(java.lang.String str) {
        a.log(java.util.logging.Level.INFO, str);
    }

    public static byte[] i(java.util.jar.JarEntry jarEntry, java.io.InputStream inputStream) throws java.io.IOException {
        long size = jarEntry.getSize();
        if (size > 2147483647L) {
            throw new java.lang.RuntimeException("Large Class!");
        }
        if (size < 0) {
            size = 0;
        }
        byte[] bArr = new byte[(int) size];
        if (inputStream.read(bArr) == size) {
            return bArr;
        }
        throw new java.lang.RuntimeException("Error reading from stream");
    }

    public static void j(java.util.List list) {
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((S20.C0318a.C0063a) it.next()).g()) {
                it.remove();
            }
        }
        java.util.Collections.sort(list, new java.util.Comparator() { // from class: S20.J
            @Override // java.util.Comparator
            public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                return S20.K.g(obj, obj2);
            }
        });
    }
}
