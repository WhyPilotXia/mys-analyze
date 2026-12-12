package org.slf4j.helpers;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class p {
    public static final java.lang.String a = "SLF4J(D): ";
    public static final java.lang.String b = "SLF4J(I): ";
    public static final java.lang.String c = "SLF4J(W): ";
    public static final java.lang.String d = "SLF4J(E): ";
    public static final java.lang.String e = "slf4j.internal.report.stream";
    public static final java.lang.String g = "slf4j.internal.verbosity";
    public static final java.lang.String[] f = {"System.out", "stdout", "sysout"};
    public static final org.slf4j.helpers.p.b h = e();
    public static final org.slf4j.helpers.p.a i = g();

    public enum a {
        DEBUG(0),
        INFO(1),
        WARN(2),
        ERROR(3);

        int levelInt;

        a(int i) {
            this.levelInt = i;
        }

        private int getLevelInt() {
            return this.levelInt;
        }
    }

    public enum b {
        Stderr,
        Stdout
    }

    public static void a(java.lang.String str) {
        if (h(org.slf4j.helpers.p.a.DEBUG)) {
            d().println(a + str);
        }
    }

    public static final void b(java.lang.String str) {
        d().println(d + str);
    }

    public static final void c(java.lang.String str, java.lang.Throwable th) {
        d().println(d + str);
        d().println("SLF4J(E): Reported exception:");
        th.printStackTrace(d());
    }

    public static java.io.PrintStream d() {
        return h.ordinal() != 1 ? java.lang.System.err : java.lang.System.out;
    }

    public static org.slf4j.helpers.p.b e() {
        java.lang.String property = java.lang.System.getProperty(e);
        if (property == null || property.isEmpty()) {
            return org.slf4j.helpers.p.b.Stderr;
        }
        for (java.lang.String str : f) {
            if (str.equalsIgnoreCase(property)) {
                return org.slf4j.helpers.p.b.Stdout;
            }
        }
        return org.slf4j.helpers.p.b.Stderr;
    }

    public static void f(java.lang.String str) {
        if (h(org.slf4j.helpers.p.a.INFO)) {
            d().println(b + str);
        }
    }

    public static org.slf4j.helpers.p.a g() {
        java.lang.String property = java.lang.System.getProperty(g);
        return (property == null || property.isEmpty()) ? org.slf4j.helpers.p.a.INFO : property.equalsIgnoreCase("DEBUG") ? org.slf4j.helpers.p.a.DEBUG : property.equalsIgnoreCase("ERROR") ? org.slf4j.helpers.p.a.ERROR : property.equalsIgnoreCase("WARN") ? org.slf4j.helpers.p.a.WARN : org.slf4j.helpers.p.a.INFO;
    }

    public static boolean h(org.slf4j.helpers.p.a aVar) {
        return aVar.levelInt >= i.levelInt;
    }

    public static final void i(java.lang.String str) {
        if (h(org.slf4j.helpers.p.a.WARN)) {
            d().println(c + str);
        }
    }
}
