package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h2 {
    public static volatile java.lang.String a = b();

    public static java.lang.String a(java.lang.String str) {
        java.lang.String strTrim = str.trim();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(strTrim.length());
        for (int i = 0; i < strTrim.length(); i++) {
            char cCharAt = strTrim.charAt(i);
            if (cCharAt > ' ' && cCharAt < 127) {
                sb.append(cCharAt);
            } else if (sb.length() <= 0 || sb.charAt(sb.length() - 1) != '.') {
                cCharAt = '.';
                sb.append(cCharAt);
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }

    public static java.lang.String b() {
        return a("JGit/" + c());
    }

    public static java.lang.String c() {
        java.lang.Package r0 = org.eclipse.jgit.transport.h2.class.getPackage();
        if (r0 == null) {
            return "unknown";
        }
        java.lang.String implementationVersion = r0.getImplementationVersion();
        return !v60.e0.e(implementationVersion) ? implementationVersion : "unknown";
    }

    public static java.lang.String d() {
        return a;
    }

    public static java.lang.String e(java.util.Set<java.lang.String> set, java.lang.String str) {
        if (set == null || set.isEmpty()) {
            return str;
        }
        for (java.lang.String str2 : set) {
            if (str2.startsWith(org.eclipse.jgit.transport.K.z) && str2.length() > 5 && str2.charAt(5) == '=') {
                return str2.substring(6);
            }
        }
        return str;
    }

    public static boolean f(java.util.Set<java.lang.String> set) {
        return e(set, null) != null;
    }

    public static void g(java.lang.String str) {
        a = v60.e0.e(str) ? null : a(str);
    }
}
