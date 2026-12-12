package z40;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g {
    public static final java.lang.String f = "UNAVAILABLE";
    public static final java.lang.String g = "version.properties";
    public static final java.lang.String h = "info.module";
    public static final java.lang.String i = "info.release";
    public static final java.lang.String j = "info.timestamp";
    public final java.lang.String a;
    public final java.lang.String b;
    public final java.lang.String c;
    public final java.lang.String d;
    public final java.lang.String e;

    public g(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Package identifier must not be null.");
        }
        this.a = str;
        this.b = str2 == null ? f : str2;
        this.c = str3 == null ? f : str3;
        this.d = str4 == null ? f : str4;
        this.e = str5 == null ? f : str5;
    }

    public static final z40.g a(java.lang.String str, java.util.Map<?, ?> map, java.lang.ClassLoader classLoader) {
        java.lang.String str2;
        java.lang.String str3;
        java.lang.String str4;
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Package identifier must not be null.");
        }
        if (map != null) {
            java.lang.String str5 = (java.lang.String) map.get(h);
            if (str5 != null && str5.length() < 1) {
                str5 = null;
            }
            java.lang.String str6 = (java.lang.String) map.get(i);
            if (str6 != null && (str6.length() < 1 || str6.equals("${pom.version}"))) {
                str6 = null;
            }
            java.lang.String str7 = (java.lang.String) map.get(j);
            str4 = (str7 == null || (str7.length() >= 1 && !str7.equals("${mvn.timestamp}"))) ? str7 : null;
            str2 = str5;
            str3 = str6;
        } else {
            str2 = null;
            str3 = null;
            str4 = null;
        }
        return new z40.g(str, str2, str3, str4, classLoader != null ? classLoader.toString() : null);
    }

    public static final z40.g g(java.lang.String str, java.lang.ClassLoader classLoader) throws java.io.IOException {
        java.util.Properties properties;
        java.io.InputStream resourceAsStream;
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Package identifier must not be null.");
        }
        if (classLoader == null) {
            classLoader = java.lang.Thread.currentThread().getContextClassLoader();
        }
        try {
            resourceAsStream = classLoader.getResourceAsStream(str.replace('.', '/') + K50.c.r + g);
        } catch (java.io.IOException unused) {
        }
        if (resourceAsStream != null) {
            try {
                properties = new java.util.Properties();
                properties.load(resourceAsStream);
            } finally {
                resourceAsStream.close();
            }
        } else {
            properties = null;
        }
        if (properties != null) {
            return a(str, properties, classLoader);
        }
        return null;
    }

    public static final z40.g[] h(java.lang.String[] strArr, java.lang.ClassLoader classLoader) throws java.io.IOException {
        if (strArr == null) {
            throw new java.lang.IllegalArgumentException("Package identifier list must not be null.");
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(strArr.length);
        for (java.lang.String str : strArr) {
            z40.g gVarG = g(str, classLoader);
            if (gVarG != null) {
                arrayList.add(gVarG);
            }
        }
        return (z40.g[]) arrayList.toArray(new z40.g[arrayList.size()]);
    }

    public final java.lang.String b() {
        return this.e;
    }

    public final java.lang.String c() {
        return this.b;
    }

    public final java.lang.String d() {
        return this.a;
    }

    public final java.lang.String e() {
        return this.c;
    }

    public final java.lang.String f() {
        return this.d;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(this.a.length() + 20 + this.b.length() + this.c.length() + this.d.length() + this.e.length());
        sb.append("VersionInfo(");
        sb.append(this.a);
        sb.append(f40.C0860a.d);
        sb.append(this.b);
        if (!f.equals(this.c)) {
            sb.append(f40.C0860a.d);
            sb.append(this.c);
        }
        if (!f.equals(this.d)) {
            sb.append(f40.C0860a.d);
            sb.append(this.d);
        }
        sb.append(')');
        if (!f.equals(this.e)) {
            sb.append('@');
            sb.append(this.e);
        }
        return sb.toString();
    }
}
