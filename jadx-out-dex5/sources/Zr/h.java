package Zr;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class h {

    @D60.l
    public static final Zr.h a = new Zr.h();

    @D60.l
    public static final java.lang.String b = "VideoKibanaLogHelper";
    public static final int c = 0;

    public final void a(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "content");
        try {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i("VideoModule", "content: " + str);
            xe.c.a.h(com.mihoyo.commlib.bean.KibanaAction.VIDEO, str);
        } catch (java.lang.Throwable unused) {
        }
    }

    public final void b(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "content");
        try {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("VideoModule", "不应该出现的场景： " + str);
        } catch (java.lang.Throwable unused) {
        }
    }

    @D60.l
    public final java.lang.String c(int i) {
        switch (i) {
            case 2001:
                return "State_IDLE";
            case 2002:
                return "State_PREPARING";
            case 2003:
                return "State_PREPARED";
            case 2004:
                return "State_STARTED";
            case 2005:
                return "State_PAUSED";
            case 2006:
                return "State_STOPPED";
            case 2007:
                return "State_RELEASED";
            case 2008:
                return "State_COMPLETED";
            case 2009:
                return "State_ERROR";
            default:
                return "State_UNKNON";
        }
    }
}
