package v60;

/* renamed from: v60.u, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1759u {

    /* renamed from: v60.u$a */
    public static class a extends v60.AbstractC1759u {
        public static final org.ietf.jgss.GSSManager a = org.ietf.jgss.GSSManager.getInstance();

        public a() {
        }

        @Override // v60.AbstractC1759u
        public org.ietf.jgss.GSSManager b(java.net.URL url) {
            return a;
        }

        public /* synthetic */ a(v60.AbstractC1759u.a aVar) {
            this();
        }
    }

    /* renamed from: v60.u$b */
    public static class b extends v60.AbstractC1759u {
        public static boolean a;
        public static java.lang.reflect.Constructor<?> b;
        public static java.lang.reflect.Constructor<?> c;
        public static java.lang.reflect.Constructor<?> d;

        static {
            try {
                c();
                a = true;
            } catch (java.lang.Exception unused) {
                a = false;
            }
        }

        public b() {
        }

        public static void c() throws java.lang.NoSuchMethodException, java.lang.ClassNotFoundException {
            java.lang.Class<?> cls = java.lang.Class.forName("sun.net.www.protocol.http.HttpCallerInfo");
            b = cls.getConstructor(java.net.URL.class);
            c = java.lang.Class.forName("sun.security.jgss.HttpCaller").getConstructor(cls);
            d = java.lang.Class.forName("sun.security.jgss.GSSManagerImpl").getConstructor(java.lang.Class.forName("sun.security.jgss.GSSCaller"));
        }

        public static boolean d() {
            return a;
        }

        @Override // v60.AbstractC1759u
        public org.ietf.jgss.GSSManager b(java.net.URL url) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            try {
                return (org.ietf.jgss.GSSManager) d.newInstance(c.newInstance(b.newInstance(url)));
            } catch (java.lang.IllegalAccessException | java.lang.IllegalArgumentException | java.lang.InstantiationException | java.lang.reflect.InvocationTargetException e) {
                throw new java.lang.Error(e);
            }
        }

        public /* synthetic */ b(v60.AbstractC1759u.b bVar) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static v60.AbstractC1759u a() {
        return v60.AbstractC1759u.b.d() ? new v60.AbstractC1759u.b(null) : new v60.AbstractC1759u.a(0 == true ? 1 : 0);
    }

    public abstract org.ietf.jgss.GSSManager b(java.net.URL url);
}
