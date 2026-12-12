package M50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c {
    public static M50.a a(e60.n0 n0Var, java.io.PrintStream printStream) {
        return new M50.a(n0Var, printStream);
    }

    public static M50.a b(e60.n0 n0Var, java.io.PrintStream printStream, java.io.PrintStream printStream2) {
        return new M50.a(n0Var, printStream, printStream2);
    }

    public static M50.d c(e60.n0 n0Var, java.io.PrintStream printStream) {
        return new M50.d(n0Var, printStream);
    }

    public static M50.d d(e60.n0 n0Var, java.io.PrintStream printStream, java.io.PrintStream printStream2) {
        return new M50.d(n0Var, printStream, printStream2);
    }

    public static M50.e e(e60.n0 n0Var, java.io.PrintStream printStream) {
        return new M50.e(n0Var, printStream);
    }

    public static M50.e f(e60.n0 n0Var, java.io.PrintStream printStream, java.io.PrintStream printStream2) {
        return new M50.e(n0Var, printStream, printStream2);
    }

    public static M50.f g(e60.n0 n0Var, java.io.PrintStream printStream) {
        M50.f fVarG;
        if (!v60.D.f().i() || (fVarG = v60.D.f().g(n0Var, printStream)) == null) {
            return new M50.f(n0Var, printStream);
        }
        if (fVarG.i()) {
            if (printStream == null) {
                printStream = java.lang.System.out;
            }
            printStream.println(java.text.MessageFormat.format(P50.a.d().M6, n0Var));
        }
        return fVarG;
    }

    public static M50.f h(e60.n0 n0Var, java.io.PrintStream printStream, java.io.PrintStream printStream2) {
        M50.f fVarH;
        if (!v60.D.f().i() || (fVarH = v60.D.f().h(n0Var, printStream, printStream2)) == null) {
            return new M50.f(n0Var, printStream, printStream2);
        }
        if (fVarH.i()) {
            if (printStream == null) {
                printStream = java.lang.System.out;
            }
            printStream.println(java.text.MessageFormat.format(P50.a.d().M6, n0Var));
        }
        return fVarH;
    }
}
