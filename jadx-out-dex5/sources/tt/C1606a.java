package tt;

/* renamed from: tt.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1606a implements tt.InterfaceC1607b {

    @D60.l
    public final java.lang.String a;

    public C1606a(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "value");
        this.a = str;
    }

    @Override // tt.InterfaceC1607b
    public boolean a(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "input");
        return kotlin.jvm.internal.K.g(this.a, str);
    }

    @Override // tt.InterfaceC1607b
    @D60.l
    public tt.g b() {
        return tt.g.EXACT_MATCH;
    }
}
