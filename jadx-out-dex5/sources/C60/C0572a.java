package c60;

/* renamed from: c60.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0572a {
    public final java.lang.String a;
    public final java.util.Set<java.lang.String> b;

    public C0572a(java.lang.String str, java.util.Set<java.lang.String> set) {
        this.a = str;
        this.b = set;
    }

    @A50.a
    public static c60.C0572a a(java.lang.String str) {
        int iIndexOf = str.indexOf(0);
        if (iIndexOf < 0) {
            return new c60.C0572a(str, java.util.Collections.emptySet());
        }
        return new c60.C0572a(str.substring(0, iIndexOf), java.util.Collections.unmodifiableSet((java.util.Set) java.util.Arrays.asList(str.substring(iIndexOf + 1).split(org.eclipse.jgit.transport.M.c)).stream().collect(java.util.stream.Collectors.toSet())));
    }

    @A50.a
    public java.util.Set<java.lang.String> b() {
        return this.b;
    }

    @A50.a
    public java.lang.String c() {
        return this.a;
    }
}
