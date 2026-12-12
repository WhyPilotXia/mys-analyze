package com.mihoyo.hyperion.video.db;

@androidx.room.L(entities = {com.mihoyo.hyperion.model.bean.common.PostCardVideoBean.class}, version = 4)
@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class VideoDb extends androidx.room.X0 {

    @D60.l
    public static final com.mihoyo.hyperion.video.db.VideoDb.a a = new com.mihoyo.hyperion.video.db.VideoDb.a(null);
    public static final int b = 0;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final com.mihoyo.hyperion.video.db.VideoDb a(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "context");
            androidx.room.X0 x0F = androidx.room.U0.a(context, com.mihoyo.hyperion.video.db.VideoDb.class, "mihoyo_video_info.db").n().f();
            kotlin.jvm.internal.K.o(x0F, "build(...)");
            return (com.mihoyo.hyperion.video.db.VideoDb) x0F;
        }

        public a() {
        }
    }

    @D60.l
    public abstract Mr.InterfaceC0293a i();
}
