package tt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d implements tt.InterfaceC1607b {

    @D60.l
    public final java.lang.String a;

    public d(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "value");
        this.a = str;
    }

    @Override // tt.InterfaceC1607b
    public boolean a(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "input");
        for (java.lang.Character ch : tt.C1608c.a()) {
            JA.K.z2(str, java.lang.String.valueOf(ch.charValue()), "", false, 4, (java.lang.Object) null);
        }
        return java.util.regex.Pattern.matches(this.a, str);
    }

    @Override // tt.InterfaceC1607b
    @D60.l
    public tt.g b() {
        return tt.g.REGULAR_MATCH;
    }
}
