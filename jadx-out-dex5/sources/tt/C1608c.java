package tt;

/* renamed from: tt.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1608c {

    @D60.l
    public static final java.lang.Character[] a = {'(', ')', java.lang.Character.valueOf(org.slf4j.helpers.i.a), java.lang.Character.valueOf(org.slf4j.helpers.i.b), '<', '>'};

    @D60.l
    public static final java.lang.Character[] b = {'[', ']'};

    @D60.l
    public static final java.lang.Character[] a() {
        return b;
    }

    @D60.l
    public static final java.lang.Character[] b() {
        return a;
    }

    public static final boolean c(java.lang.String str) {
        if (str.length() < 3) {
            return false;
        }
        java.lang.Character[] chArr = b;
        return chArr[0].charValue() == str.charAt(0) && chArr[1].charValue() == str.charAt(str.length() - 1);
    }

    public static final boolean d(java.lang.String str) {
        if (str.length() < 3) {
            return false;
        }
        java.lang.Character[] chArr = a;
        int iRf = Ny.A.Rf(chArr, java.lang.Character.valueOf(str.charAt(0)));
        int iRf2 = Ny.A.Rf(chArr, java.lang.Character.valueOf(str.charAt(str.length() - 1)));
        return (iRf == -1 || iRf2 == -1 || iRf2 - iRf != 1) ? false : true;
    }

    @D60.l
    public static final tt.f e(@D60.l android.net.Uri uri) throws java.lang.IllegalArgumentException {
        kotlin.jvm.internal.K.p(uri, "<this>");
        java.lang.String scheme = uri.getScheme();
        java.lang.String host = uri.getHost();
        java.util.List<java.lang.String> pathSegments = uri.getPathSegments();
        java.lang.String fragment = uri.getFragment();
        if (scheme == null) {
            throw new java.lang.IllegalArgumentException("error,scheme is null");
        }
        if (host == null) {
            throw new java.lang.IllegalArgumentException("error,host is null");
        }
        tt.f fVar = new tt.f(new tt.C1606a(scheme));
        tt.f fVar2 = new tt.f(new tt.C1606a(host));
        fVar.d(fVar2);
        kotlin.jvm.internal.K.o(pathSegments, "pathSegment");
        for (java.lang.String str : pathSegments) {
            kotlin.jvm.internal.K.o(str, "path");
            tt.f fVar3 = d(str) ? new tt.f(new tt.h(str)) : c(str) ? new tt.f(new tt.d(str)) : new tt.f(new tt.C1606a(str));
            fVar2.d(fVar3);
            fVar2 = fVar3;
        }
        if (fragment != null) {
            fVar2.d(new tt.f(new tt.C1606a(fragment)));
        }
        return fVar;
    }

    @D60.l
    public static final tt.f f(@D60.l java.lang.String str) throws java.lang.IllegalArgumentException {
        kotlin.jvm.internal.K.p(str, "<this>");
        android.net.Uri uri = android.net.Uri.parse(str);
        kotlin.jvm.internal.K.o(uri, "parse(this)");
        return e(uri);
    }

    @D60.l
    public static final java.util.List<java.lang.String> g(@D60.l android.net.Uri uri) throws java.lang.IllegalArgumentException {
        kotlin.jvm.internal.K.p(uri, "<this>");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.lang.String scheme = uri.getScheme();
        java.lang.String host = uri.getHost();
        java.util.List<java.lang.String> pathSegments = uri.getPathSegments();
        java.lang.String fragment = uri.getFragment();
        if (scheme == null) {
            throw new java.lang.IllegalArgumentException("error,scheme is null");
        }
        if (host == null) {
            throw new java.lang.IllegalArgumentException("error,host is null");
        }
        arrayList.add(scheme);
        arrayList.add(host);
        kotlin.jvm.internal.K.o(pathSegments, "pathSegment");
        if (!pathSegments.isEmpty()) {
            Ny.M.r0(arrayList, pathSegments);
        }
        if (fragment != null) {
            arrayList.add(fragment);
        }
        return arrayList;
    }

    @D60.l
    public static final java.util.List<java.lang.String> h(@D60.l java.lang.String str) throws java.lang.IllegalArgumentException {
        kotlin.jvm.internal.K.p(str, "<this>");
        android.net.Uri uri = android.net.Uri.parse(str);
        kotlin.jvm.internal.K.o(uri, "parse(this)");
        return g(uri);
    }
}
