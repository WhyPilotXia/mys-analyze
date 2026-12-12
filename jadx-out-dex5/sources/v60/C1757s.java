package v60;

/* renamed from: v60.s, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1757s extends v60.C1755p {
    public static final R60.c j = R60.e.l(v60.C1757s.class);
    public static java.lang.String k;

    public C1757s() {
    }

    public static /* synthetic */ java.lang.String C() {
        return java.lang.System.getProperty("java.library.path");
    }

    public static boolean p0() {
        java.lang.String str = (java.lang.String) java.security.AccessController.doPrivileged(new java.security.PrivilegedAction() { // from class: v60.r
            @Override // java.security.PrivilegedAction
            public final java.lang.Object run() {
                return v60.C1757s.C();
            }
        });
        if (str == null) {
            return false;
        }
        java.io.File fileY = v60.AbstractC1745f.Y(str, "cygpath.exe");
        if (fileY != null) {
            k = fileY.getPath();
        }
        return k != null;
    }

    public static /* synthetic */ java.lang.String q0() {
        return java.lang.System.getenv("HOME");
    }

    @Override // v60.C1755p, v60.AbstractC1745f
    public v60.AbstractC1745f I() {
        return new v60.C1757s(this);
    }

    @Override // v60.AbstractC1745f
    public java.lang.String O(java.lang.String str, java.lang.String str2) {
        return super.O(str, str2).replace(java.io.File.separatorChar, '/');
    }

    @Override // v60.AbstractC1745f
    public java.io.File P(java.io.File file, java.lang.String str) {
        java.lang.String property = java.lang.System.getProperty("jgit.usecygpath");
        if (property != null && property.equals("true")) {
            try {
                java.lang.String strL = v60.AbstractC1745f.L(file, new java.lang.String[]{k, "--windows", "--absolute", str}, java.nio.charset.StandardCharsets.UTF_8.name());
                if (!v60.e0.e(strL)) {
                    return new java.io.File(strL);
                }
            } catch (H50.C0244e e) {
                j.i(e.getMessage());
                return null;
            }
        }
        return super.P(file, str);
    }

    @Override // v60.AbstractC1745f
    public v60.K T(e60.n0 n0Var, java.lang.String str, java.lang.String[] strArr, java.io.PrintStream printStream, java.io.PrintStream printStream2, java.lang.String str2) throws C50.p {
        return w(n0Var, str, strArr, printStream, printStream2, str2);
    }

    @Override // v60.C1755p, v60.AbstractC1745f
    public java.lang.ProcessBuilder U(java.lang.String str, java.lang.String[] strArr) {
        java.util.ArrayList arrayList = new java.util.ArrayList(strArr.length + 4);
        arrayList.add("sh.exe");
        arrayList.add("-c");
        arrayList.add(java.lang.String.valueOf(str) + " \"$@\"");
        arrayList.add(str);
        arrayList.addAll(java.util.Arrays.asList(strArr));
        java.lang.ProcessBuilder processBuilder = new java.lang.ProcessBuilder(new java.lang.String[0]);
        processBuilder.command(arrayList);
        return processBuilder;
    }

    @Override // v60.AbstractC1745f
    public java.lang.String g0(java.lang.String str) {
        return v60.L.c.c(str.replace(java.io.File.separatorChar, '/'));
    }

    @Override // v60.C1755p, v60.AbstractC1745f
    public java.io.File m0() {
        java.lang.String str = (java.lang.String) java.security.AccessController.doPrivileged(new java.security.PrivilegedAction() { // from class: v60.q
            @Override // java.security.PrivilegedAction
            public final java.lang.Object run() {
                return v60.C1757s.q0();
            }
        });
        return (str == null || str.length() == 0) ? super.m0() : P(new java.io.File("."), str);
    }

    public C1757s(v60.AbstractC1745f abstractC1745f) {
        super(abstractC1745f);
    }
}
