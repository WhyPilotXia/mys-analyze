package org.slf4j.helpers;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class v {
    public static org.slf4j.helpers.v.b a = null;
    public static boolean b = false;

    public static final class b extends java.lang.SecurityManager {
        public b() {
        }

        @Override // java.lang.SecurityManager
        public java.lang.Class<?>[] getClassContext() {
            return super.getClassContext();
        }
    }

    public static java.lang.Class<?> a() {
        int i;
        org.slf4j.helpers.v.b bVarB = b();
        if (bVarB == null) {
            return null;
        }
        java.lang.Class<?>[] classContext = bVarB.getClassContext();
        java.lang.String name = org.slf4j.helpers.v.class.getName();
        int i2 = 0;
        while (i2 < classContext.length && !name.equals(classContext[i2].getName())) {
            i2++;
        }
        if (i2 >= classContext.length || (i = i2 + 2) >= classContext.length) {
            throw new java.lang.IllegalStateException("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
        }
        return classContext[i];
    }

    public static org.slf4j.helpers.v.b b() {
        org.slf4j.helpers.v.b bVar = a;
        if (bVar != null) {
            return bVar;
        }
        if (b) {
            return null;
        }
        org.slf4j.helpers.v.b bVarE = e();
        a = bVarE;
        b = true;
        return bVarE;
    }

    public static final void c(java.lang.String str) {
        java.lang.System.err.println("SLF4J: " + str);
    }

    public static final void d(java.lang.String str, java.lang.Throwable th) {
        java.io.PrintStream printStream = java.lang.System.err;
        printStream.println(str);
        printStream.println("Reported exception:");
        th.printStackTrace();
    }

    public static org.slf4j.helpers.v.b e() {
        try {
            return new org.slf4j.helpers.v.b();
        } catch (java.lang.SecurityException unused) {
            return null;
        }
    }

    public static boolean f(java.lang.String str) {
        java.lang.String strG = g(str);
        if (strG == null) {
            return false;
        }
        return strG.equalsIgnoreCase("true");
    }

    public static java.lang.String g(java.lang.String str) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("null input");
        }
        try {
            return java.lang.System.getProperty(str);
        } catch (java.lang.SecurityException unused) {
            return null;
        }
    }
}
