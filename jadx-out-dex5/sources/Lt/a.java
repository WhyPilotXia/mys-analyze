package Lt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum a {
    ERROR_FOR_ALIPAY_COMMON_TIP("支付已取消");


    @D60.l
    public static final Lt.a.C0049a Companion = new Lt.a.C0049a(null);

    @D60.l
    private final java.lang.String value;

    /* renamed from: Lt.a$a, reason: collision with other inner class name */
    public static final class C0049a {
        public /* synthetic */ C0049a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final java.lang.String a(@D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, Mt.a.e);
            return Lt.a.ERROR_FOR_ALIPAY_COMMON_TIP.getValue();
        }

        public C0049a() {
        }
    }

    a(java.lang.String str) {
        this.value = str;
    }

    @D60.l
    public final java.lang.String getValue() {
        return this.value;
    }
}
