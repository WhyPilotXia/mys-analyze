package as;

@x0.v(parameters = 1)
/* renamed from: as.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0516b {

    @D60.l
    public static final as.C0516b a = new as.C0516b();
    public static final int b = 0;

    @D60.m
    public final com.mihoyo.hyperion.model.bean.common.VideoPlayState a(int i) {
        switch (i) {
            case 2001:
                return com.mihoyo.hyperion.model.bean.common.VideoPlayState.DEFAULT;
            case 2002:
                return com.mihoyo.hyperion.model.bean.common.VideoPlayState.BUFFER;
            case 2003:
                return com.mihoyo.hyperion.model.bean.common.VideoPlayState.DEFAULT;
            case 2004:
                return com.mihoyo.hyperion.model.bean.common.VideoPlayState.PLAY;
            case 2005:
                return com.mihoyo.hyperion.model.bean.common.VideoPlayState.PAUSE;
            case 2006:
                return com.mihoyo.hyperion.model.bean.common.VideoPlayState.DEFAULT;
            case 2007:
                return com.mihoyo.hyperion.model.bean.common.VideoPlayState.DEFAULT;
            case 2008:
                return com.mihoyo.hyperion.model.bean.common.VideoPlayState.FINISH;
            case 2009:
                return com.mihoyo.hyperion.model.bean.common.VideoPlayState.ERROR;
            default:
                return null;
        }
    }
}
