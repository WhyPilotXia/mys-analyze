package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface B0 {
    boolean a(e60.r rVar, java.lang.String str, java.lang.String str2, java.lang.String str3, boolean z);

    long b(e60.r rVar, java.lang.String str, java.lang.String str2, java.lang.String str3, long j);

    default java.nio.file.Path c(e60.r rVar, java.lang.String str, java.lang.String str2, java.lang.String str3, @A50.a v60.AbstractC1745f abstractC1745f, java.io.File file, java.nio.file.Path path) {
        java.lang.String strG = rVar.G(str, str2, str3);
        if (strG == null) {
            return path;
        }
        return (strG.startsWith("~/") ? abstractC1745f.P(abstractC1745f.l0(), strG.substring(2)) : abstractC1745f.P(file, strG)).toPath();
    }

    long d(e60.r rVar, java.lang.String str, java.lang.String str2, java.lang.String str3, long j, java.util.concurrent.TimeUnit timeUnit);

    @A50.a
    java.util.List<org.eclipse.jgit.transport.V0> e(e60.r rVar, java.lang.String str, java.lang.String str2, java.lang.String str3);

    int f(e60.r rVar, java.lang.String str, java.lang.String str2, java.lang.String str3, int i);

    <T extends java.lang.Enum<?>> T g(e60.r rVar, T[] tArr, java.lang.String str, java.lang.String str2, java.lang.String str3, T t);
}
