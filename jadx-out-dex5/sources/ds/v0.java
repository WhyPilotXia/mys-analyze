package ds;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class v0 {

    @D60.l
    public static final ds.v0 a = new ds.v0();
    public static final int b = 0;

    public static final java.lang.CharSequence c(com.mihoyo.hyperion.model.bean.common.PostCardReasonTag postCardReasonTag) {
        kotlin.jvm.internal.K.p(postCardReasonTag, "it");
        return postCardReasonTag.getType();
    }

    @D60.m
    public final java.lang.String b(boolean z, @D60.l java.util.List<com.mihoyo.hyperion.model.bean.common.PostCardReasonTag> list) {
        kotlin.jvm.internal.K.p(list, "showTags");
        if (z) {
            return Ny.S.p3(list, ",", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: ds.u0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ds.v0.c((com.mihoyo.hyperion.model.bean.common.PostCardReasonTag) obj);
                }
            }, 30, (java.lang.Object) null);
        }
        return null;
    }
}
