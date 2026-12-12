package Z50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a {

    /* renamed from: Z50.a$a, reason: collision with other inner class name */
    public static class C0082a extends java.lang.Exception {
        public static final long b = 1;
        public final e60.K.a a;

        public C0082a(java.lang.String str, e60.K.a aVar) {
            super(str);
            this.a = aVar;
        }

        public e60.K.a a() {
            return this.a;
        }
    }

    public static void a(java.lang.String str) throws Z50.a.C0082a {
        e60.r rVar = new e60.r();
        try {
            rVar.j(str);
            for (java.lang.String str2 : rVar.I(e60.C0802s.j)) {
                b(str2);
                java.lang.String strG = rVar.G(e60.C0802s.j, str2, "url");
                if (strG != null) {
                    d(strG);
                }
                java.lang.String strG2 = rVar.G(e60.C0802s.j, str2, "path");
                if (strG2 != null) {
                    c(strG2);
                }
            }
        } catch (H50.C0246g e) {
            Z50.a.C0082a c0082a = new Z50.a.C0082a(P50.a.d().J5, e60.K.a.GITMODULES_PARSE);
            c0082a.initCause(e);
            throw c0082a;
        }
    }

    public static void b(java.lang.String str) throws Z50.a.C0082a {
        if (str.contains("/../") || str.contains("\\..\\") || str.startsWith(org.eclipse.jgit.transport.m2.a) || str.startsWith("..\\") || str.endsWith("/..") || str.endsWith("\\..")) {
            throw new Z50.a.C0082a(java.text.MessageFormat.format(P50.a.d().c6, str), e60.K.a.GITMODULES_NAME);
        }
        if (str.startsWith("-")) {
            throw new Z50.a.C0082a(java.text.MessageFormat.format(P50.a.d().Hb, str), e60.K.a.GITMODULES_NAME);
        }
    }

    public static void c(java.lang.String str) throws Z50.a.C0082a {
        if (str.startsWith("-")) {
            throw new Z50.a.C0082a(java.text.MessageFormat.format(P50.a.d().Jb, str), e60.K.a.GITMODULES_PATH);
        }
    }

    public static void d(java.lang.String str) throws Z50.a.C0082a {
        if (str.startsWith("-")) {
            throw new Z50.a.C0082a(java.text.MessageFormat.format(P50.a.d().Kb, str), e60.K.a.GITMODULES_URL);
        }
    }
}
