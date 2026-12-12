package Ur;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {

    @D60.l
    public static final Ur.a a = new Ur.a();
    public static final int b = 0;

    public final void a(@D60.l java.util.List<? extends com.bytedance.playerkit.player.source.MediaSource> list) {
        kotlin.jvm.internal.K.p(list, "sources");
        com.bytedance.playerkit.player.volcengine.VolcPlayerStatic.addMediaSources(list);
    }

    public final void b(boolean z) {
        com.bytedance.playerkit.player.volcengine.VolcPlayerStatic.setSceneStrategyEnabled(2, z);
    }

    public final void c(@D60.l java.util.List<? extends com.bytedance.playerkit.player.source.MediaSource> list) {
        kotlin.jvm.internal.K.p(list, "sources");
        com.bytedance.playerkit.player.volcengine.VolcPlayerStatic.setMediaSources(list);
    }
}
