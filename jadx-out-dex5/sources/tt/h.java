package tt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class h implements tt.InterfaceC1607b {

    @D60.l
    public final java.lang.String a;

    public h(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "value");
        this.a = str;
    }

    @Override // tt.InterfaceC1607b
    public boolean a(@D60.l java.lang.String str) throws yt.f {
        kotlin.jvm.internal.K.p(str, "input");
        return str.length() > 0;
    }

    @Override // tt.InterfaceC1607b
    @D60.l
    public tt.g b() {
        return tt.g.WILDCARD_MATCH;
    }

    @D60.l
    public final Ky.V<java.lang.String, java.lang.String> c(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "input");
        java.lang.String str2 = this.a;
        java.lang.String strSubstring = str2.substring(1, str2.length() - 1);
        kotlin.jvm.internal.K.o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return Ky.r0.a(strSubstring, str);
    }
}
