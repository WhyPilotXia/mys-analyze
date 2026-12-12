package Lt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum l {
    ERROR_FOR_WX_PAY_PARAM_INVALID("网络异常，请稍后重试"),
    ERROR_FOR_WECHAT_NOTICE_RETRY("网络异常，请重新发起支付"),
    ERROR_FOR_THIRD_PAY_NOT_SUCCESS("支付已取消");


    @D60.l
    public static final Lt.l.a Companion = new Lt.l.a(null);

    @D60.l
    private final java.lang.String value;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
        
            if (r3.equals("-1") == false) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
        
            return Lt.l.ERROR_FOR_WECHAT_NOTICE_RETRY.getValue();
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
        
            if (r3.equals("7801") == false) goto L15;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        @D60.l
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final java.lang.String a(@D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, Mt.a.e);
            int iHashCode = str.hashCode();
            if (iHashCode != 1444) {
                switch (iHashCode) {
                    case 1693857:
                        if (str.equals("7800")) {
                            return Lt.l.ERROR_FOR_WX_PAY_PARAM_INVALID.getValue();
                        }
                        break;
                }
                return Lt.l.ERROR_FOR_THIRD_PAY_NOT_SUCCESS.getValue();
            }
        }

        public a() {
        }
    }

    l(java.lang.String str) {
        this.value = str;
    }

    @D60.l
    public final java.lang.String getValue() {
        return this.value;
    }
}
