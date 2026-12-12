package M20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g extends M20.f {
    public final java.io.File c;

    public class a extends java.io.FilterInputStream {
        public a(java.io.InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            try {
                super.close();
            } finally {
                M20.g.this.c.delete();
            }
        }
    }

    public g() throws java.io.IOException {
        java.io.File fileCreateTempFile = java.io.File.createTempFile("commons-compress", "packtemp");
        this.c = fileCreateTempFile;
        fileCreateTempFile.deleteOnExit();
        ((java.io.FilterOutputStream) this).out = java.nio.file.Files.newOutputStream(fileCreateTempFile.toPath(), new java.nio.file.OpenOption[0]);
    }

    @Override // M20.f
    public java.io.InputStream b() throws java.io.IOException {
        ((java.io.FilterOutputStream) this).out.close();
        return new M20.g.a(java.nio.file.Files.newInputStream(this.c.toPath(), new java.nio.file.OpenOption[0]));
    }
}
