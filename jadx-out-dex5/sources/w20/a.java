package W20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class a {
    public static final java.lang.String a = "java.util.jar.Pack200.Packer";
    public static final java.lang.String b = "java.util.jar.Pack200.Unpacker";

    /* renamed from: W20.a$a, reason: collision with other inner class name */
    public static class C0074a implements java.security.PrivilegedAction<java.lang.Object> {
        @Override // java.security.PrivilegedAction
        public java.lang.Object run() {
            java.lang.String property = java.lang.System.getProperty(W20.a.a, "org.apache.commons.compress.harmony.pack200.Pack200PackerAdapter");
            try {
                return java.lang.ClassLoader.getSystemClassLoader().loadClass(property).newInstance();
            } catch (java.lang.Exception e) {
                throw new java.lang.Error(R20.b.f("archive.3E", property), e);
            }
        }
    }

    public static class b implements java.security.PrivilegedAction<java.lang.Object> {
        @Override // java.security.PrivilegedAction
        public java.lang.Object run() {
            java.lang.String property = java.lang.System.getProperty(W20.a.b, "org.apache.commons.compress.harmony.unpack200.Pack200UnpackerAdapter");
            try {
                return java.lang.ClassLoader.getSystemClassLoader().loadClass(property).newInstance();
            } catch (java.lang.Exception e) {
                throw new java.lang.Error(R20.b.f("archive.3E", property), e);
            }
        }
    }

    public interface c {
        public static final java.lang.String a = "pack.class.attribute.";
        public static final java.lang.String b = "pack.code.attribute.";
        public static final java.lang.String c = "pack.deflate.hint";
        public static final java.lang.String d = "pack.effort";
        public static final java.lang.String e = "error";
        public static final java.lang.String f = "false";
        public static final java.lang.String g = "pack.field.attribute.";
        public static final java.lang.String h = "keep";
        public static final java.lang.String i = "pack.keep.file.order";
        public static final java.lang.String j = "latest";
        public static final java.lang.String k = "pack.method.attribute.";
        public static final java.lang.String l = "pack.modification.time";
        public static final java.lang.String m = "pass";
        public static final java.lang.String n = "pack.pass.file.";
        public static final java.lang.String o = "pack.progress";
        public static final java.lang.String p = "pack.segment.limit";
        public static final java.lang.String q = "strip";
        public static final java.lang.String r = "true";
        public static final java.lang.String s = "pack.unknown.attribute";

        void a(java.beans.PropertyChangeListener propertyChangeListener);

        void b(java.beans.PropertyChangeListener propertyChangeListener);

        java.util.SortedMap<java.lang.String, java.lang.String> c();

        void d(java.util.jar.JarFile jarFile, java.io.OutputStream outputStream) throws java.io.IOException;

        void e(java.util.jar.JarInputStream jarInputStream, java.io.OutputStream outputStream) throws java.io.IOException;
    }

    public interface d {
        public static final java.lang.String t = "unpack.deflate.hint";
        public static final java.lang.String u = "false";
        public static final java.lang.String v = "keep";
        public static final java.lang.String w = "unpack.progress";
        public static final java.lang.String x = "true";

        void a(java.beans.PropertyChangeListener propertyChangeListener);

        void b(java.beans.PropertyChangeListener propertyChangeListener);

        java.util.SortedMap<java.lang.String, java.lang.String> c();

        void f(java.io.InputStream inputStream, java.util.jar.JarOutputStream jarOutputStream) throws java.io.IOException;

        void g(java.io.File file, java.util.jar.JarOutputStream jarOutputStream) throws java.io.IOException;
    }

    public static W20.a.c a() {
        return (W20.a.c) java.security.AccessController.doPrivileged(new W20.a.C0074a());
    }

    public static W20.a.d b() {
        return (W20.a.d) java.security.AccessController.doPrivileged(new W20.a.b());
    }
}
