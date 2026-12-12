package c60;

/* renamed from: c60.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0573b {
    public static final java.lang.String d = "agent=";
    public final java.lang.String a;
    public final java.util.Set<java.lang.String> b;

    @A50.b
    public final java.lang.String c;

    public C0573b(java.lang.String str, java.util.Set<java.lang.String> set, @A50.b java.lang.String str2) {
        this.a = str;
        this.b = set;
        this.c = str2;
    }

    public static c60.C0573b a(java.lang.String str) throws H50.F {
        java.util.Set setEmptySet;
        java.lang.String strSubstring = null;
        if (str.length() > 45) {
            java.lang.String strSubstring2 = str.substring(45);
            if (!strSubstring2.startsWith(org.eclipse.jgit.transport.M.c)) {
                throw new H50.F(P50.a.d().Gd);
            }
            java.lang.String strSubstring3 = strSubstring2.substring(1);
            java.util.HashSet hashSet = new java.util.HashSet();
            for (java.lang.String str2 : strSubstring3.split(org.eclipse.jgit.transport.M.c)) {
                if (str2.startsWith(d)) {
                    strSubstring = str2.substring(6);
                } else {
                    hashSet.add(str2);
                }
            }
            str = str.substring(0, 45);
            setEmptySet = java.util.Collections.unmodifiableSet(hashSet);
        } else {
            setEmptySet = java.util.Collections.emptySet();
        }
        return new c60.C0573b(str, setEmptySet, strSubstring);
    }

    @A50.b
    public java.lang.String b() {
        return this.c;
    }

    public java.util.Set<java.lang.String> c() {
        return this.b;
    }

    public java.lang.String d() {
        return this.a;
    }
}
