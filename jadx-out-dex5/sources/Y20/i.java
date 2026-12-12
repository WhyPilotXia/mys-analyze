package Y20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i {

    @java.lang.Deprecated
    public static final java.nio.charset.Charset a = java.nio.charset.StandardCharsets.ISO_8859_1;

    @java.lang.Deprecated
    public static final java.nio.charset.Charset b = java.nio.charset.StandardCharsets.US_ASCII;

    @java.lang.Deprecated
    public static final java.nio.charset.Charset c = java.nio.charset.StandardCharsets.UTF_16;

    @java.lang.Deprecated
    public static final java.nio.charset.Charset d = java.nio.charset.StandardCharsets.UTF_16BE;

    @java.lang.Deprecated
    public static final java.nio.charset.Charset e = java.nio.charset.StandardCharsets.UTF_16LE;

    @java.lang.Deprecated
    public static final java.nio.charset.Charset f = java.nio.charset.StandardCharsets.UTF_8;

    public static java.nio.charset.Charset a(java.lang.String str) {
        return str == null ? java.nio.charset.Charset.defaultCharset() : java.nio.charset.Charset.forName(str);
    }

    public static java.nio.charset.Charset b(java.nio.charset.Charset charset) {
        return charset == null ? java.nio.charset.Charset.defaultCharset() : charset;
    }
}
