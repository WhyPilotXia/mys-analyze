package z20;

/* renamed from: z20.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1912e {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: z20.e$b */
    public static abstract class b {
        private static final /* synthetic */ z20.C1912e.b[] $VALUES;
        public static final z20.C1912e.b LIST;
        private final java.lang.String message;

        /* renamed from: z20.e$b$a */
        public enum a extends z20.C1912e.b {
            public a(java.lang.String str, int i, java.lang.String str2) {
                super(str, i, str2);
            }

            private java.lang.String getContentMethods(z20.C1921n c1921n) {
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                boolean z = true;
                for (z20.s sVar : c1921n.g()) {
                    if (!z) {
                        sb.append(org.slf4j.helpers.c.f);
                    }
                    sb.append(sVar.a());
                    if (sVar.b() != null) {
                        sb.append("(");
                        sb.append(sVar.b());
                        sb.append(")");
                    }
                    z = false;
                }
                return sb.toString();
            }

            @Override // z20.C1912e.b
            public void takeAction(z20.C1923p c1923p, z20.C1921n c1921n) {
                java.io.PrintStream printStream = java.lang.System.out;
                printStream.print(c1921n.getName());
                if (c1921n.isDirectory()) {
                    printStream.print(" dir");
                } else {
                    printStream.print(org.eclipse.jgit.transport.M.c + c1921n.f() + K50.c.r + c1921n.getSize());
                }
                if (c1921n.n()) {
                    printStream.print(org.eclipse.jgit.transport.M.c + c1921n.b());
                } else {
                    printStream.print(" no last modified date");
                }
                if (c1921n.isDirectory()) {
                    printStream.println();
                    return;
                }
                printStream.println(org.eclipse.jgit.transport.M.c + getContentMethods(c1921n));
            }
        }

        static {
            z20.C1912e.b.a aVar = new z20.C1912e.b.a("LIST", 0, "Analysing");
            LIST = aVar;
            $VALUES = new z20.C1912e.b[]{aVar};
        }

        public static z20.C1912e.b valueOf(java.lang.String str) {
            return (z20.C1912e.b) java.lang.Enum.valueOf(z20.C1912e.b.class, str);
        }

        public static z20.C1912e.b[] values() {
            return (z20.C1912e.b[]) $VALUES.clone();
        }

        public java.lang.String getMessage() {
            return this.message;
        }

        public abstract void takeAction(z20.C1923p c1923p, z20.C1921n c1921n) throws java.io.IOException;

        private b(java.lang.String str, int i, java.lang.String str2) {
            this.message = str2;
        }
    }

    public static z20.C1912e.b a(java.lang.String[] strArr) {
        return strArr.length < 2 ? z20.C1912e.b.LIST : (z20.C1912e.b) java.lang.Enum.valueOf(z20.C1912e.b.class, strArr[1].toUpperCase());
    }

    public static void b(java.lang.String[] strArr) throws java.lang.Exception {
        if (strArr.length == 0) {
            c();
            return;
        }
        z20.C1912e.b bVarA = a(strArr);
        java.lang.System.out.println(bVarA.getMessage() + org.eclipse.jgit.transport.M.c + strArr[0]);
        java.io.File file = new java.io.File(strArr[0]);
        if (!file.isFile()) {
            java.lang.System.err.println(file + " doesn't exist or is a directory");
        }
        z20.C1923p c1923p = new z20.C1923p(file);
        while (true) {
            try {
                z20.C1921n c1921nQ = c1923p.Q();
                if (c1921nQ == null) {
                    c1923p.close();
                    return;
                }
                bVarA.takeAction(c1923p, c1921nQ);
            } finally {
            }
        }
    }

    public static void c() {
        java.lang.System.out.println("Parameters: archive-name [list]");
    }
}
