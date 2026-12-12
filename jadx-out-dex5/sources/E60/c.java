package E60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c {
    public static java.lang.String a(java.lang.String str, I60.b bVar) {
        return b(str, "", bVar);
    }

    public static java.lang.String b(java.lang.String str, java.lang.String str2, I60.b bVar) {
        return new I60.a(bVar).c(s(str, str2)).Q2().L1();
    }

    public static java.lang.String c(java.lang.String str, java.lang.String str2, I60.b bVar, H60.f.a aVar) {
        H60.f fVarC = new I60.a(bVar).c(s(str, str2));
        fVarC.h3(aVar);
        return fVarC.Q2().L1();
    }

    public static E60.a d(java.lang.String str) {
        return F60.e.N(str);
    }

    public static boolean e(java.lang.String str, I60.b bVar) {
        return new I60.a(bVar).g(str);
    }

    public static E60.a f() {
        return new F60.e();
    }

    public static H60.f g(java.io.File file) throws java.io.IOException {
        return F60.d.e(file, null, file.getAbsolutePath());
    }

    public static H60.f h(java.io.File file, @javax.annotation.Nullable java.lang.String str) throws java.io.IOException {
        return F60.d.e(file, str, file.getAbsolutePath());
    }

    public static H60.f i(java.io.File file, @javax.annotation.Nullable java.lang.String str, java.lang.String str2) throws java.io.IOException {
        return F60.d.e(file, str, str2);
    }

    public static H60.f j(java.io.File file, @javax.annotation.Nullable java.lang.String str, java.lang.String str2, org.jsoup.parser.g gVar) throws java.io.IOException {
        return F60.d.f(file, str, str2, gVar);
    }

    public static H60.f k(@javax.annotation.WillClose java.io.InputStream inputStream, @javax.annotation.Nullable java.lang.String str, java.lang.String str2) throws java.io.IOException {
        return F60.d.g(inputStream, str, str2);
    }

    public static H60.f l(java.io.InputStream inputStream, @javax.annotation.Nullable java.lang.String str, java.lang.String str2, org.jsoup.parser.g gVar) throws java.io.IOException {
        return F60.d.h(inputStream, str, str2, gVar);
    }

    public static H60.f m(java.lang.String str) {
        return org.jsoup.parser.g.h(str, "");
    }

    public static H60.f n(java.lang.String str, java.lang.String str2) {
        return org.jsoup.parser.g.h(str, str2);
    }

    public static H60.f o(java.lang.String str, java.lang.String str2, org.jsoup.parser.g gVar) {
        return gVar.n(str, str2);
    }

    public static H60.f p(java.lang.String str, org.jsoup.parser.g gVar) {
        return gVar.n(str, "");
    }

    public static H60.f q(java.net.URL url, int i) throws java.io.IOException {
        E60.a aVarO = F60.e.O(url);
        aVarO.d(i);
        return aVarO.get();
    }

    public static H60.f r(java.lang.String str) {
        return org.jsoup.parser.g.i(str, "");
    }

    public static H60.f s(java.lang.String str, java.lang.String str2) {
        return org.jsoup.parser.g.i(str, str2);
    }
}
