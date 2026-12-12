package Lt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum k {
    ERROR_FOR_UNINSTALL_WECHAT("您未安装微信，请更换其他支付方式"),
    ERROR_FOR_CALL_WECHAT_FAILED("唤起微信失败，请重新支付"),
    ERROR_FOR_CALL_WECHAT_TIMEOUT("唤起微信超时，请重新支付"),
    ERROR_FOR_OPEN_MULTI_USER("您可能开启了多用户功能导致无法唤起微信"),
    ERROR_FOR_ACTIVITY_EMPTY("系统异常，请重新支付"),
    ERROR_FOR_PARAM_INVALID("系统异常，请重新支付"),
    ERROR_FOR_COMMON_FAILED("系统异常，请稍后重试");


    @D60.l
    public static final Lt.k.a Companion = new Lt.k.a(null);

    @D60.l
    private final java.lang.String value;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        @D60.l
        public final java.lang.String a(@D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, Mt.a.e);
            int iHashCode = str.hashCode();
            if (iHashCode != 1693857) {
                switch (iHashCode) {
                    case 1694818:
                        if (str.equals("7900")) {
                            return Lt.k.ERROR_FOR_ACTIVITY_EMPTY.getValue();
                        }
                        break;
                    case 1694819:
                        if (str.equals("7901")) {
                            return Lt.k.ERROR_FOR_UNINSTALL_WECHAT.getValue();
                        }
                        break;
                    case 1694820:
                        if (str.equals("7902")) {
                            return Lt.k.ERROR_FOR_CALL_WECHAT_FAILED.getValue();
                        }
                        break;
                    case 1694821:
                        if (str.equals("7903")) {
                            return Lt.k.ERROR_FOR_CALL_WECHAT_TIMEOUT.getValue();
                        }
                        break;
                    case 1694822:
                        if (str.equals("7904")) {
                            return Lt.k.ERROR_FOR_OPEN_MULTI_USER.getValue();
                        }
                        break;
                }
            } else if (str.equals("7800")) {
                return Lt.k.ERROR_FOR_PARAM_INVALID.getValue();
            }
            return Lt.k.ERROR_FOR_COMMON_FAILED.getValue();
        }

        public a() {
        }
    }

    k(java.lang.String str) {
        this.value = str;
    }

    @D60.l
    public final java.lang.String getValue() {
        return this.value;
    }
}
