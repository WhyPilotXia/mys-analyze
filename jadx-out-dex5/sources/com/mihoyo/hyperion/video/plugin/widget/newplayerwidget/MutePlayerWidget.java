package com.mihoyo.hyperion.video.plugin.widget.newplayerwidget;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MutePlayerWidget extends android.widget.TextView implements com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget {
    public static final int b = 8;

    @D60.m
    public com.bytedance.playerkit.player.playback.VideoView a;

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public MutePlayerWidget(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static final Ky.N0 b(com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.MutePlayerWidget mutePlayerWidget) {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        boolean zIsSelected = mutePlayerWidget.isSelected();
        boolean z = !zIsSelected;
        com.bytedance.playerkit.player.playback.VideoView videoView = mutePlayerWidget.a;
        if (videoView != null && (videoLayerHostLayerHost = videoView.layerHost()) != null) {
            videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.ListMuteBtnClickAction(z));
        }
        Zr.f.a.j(zIsSelected);
        mutePlayerWidget.setSelected(z);
        mutePlayerWidget.d();
        return Ky.N0.a;
    }

    public final void c(int i) {
        d();
    }

    public final void d() {
        com.bytedance.playerkit.player.Player player;
        Zr.f fVar = Zr.f.a;
        setSelected(!fVar.i());
        com.bytedance.playerkit.player.playback.VideoView videoView = this.a;
        if (videoView == null || (player = videoView.player()) == null) {
            return;
        }
        player.setMute(fVar.i());
    }

    public void onBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onBindVideoView(this, videoView);
    }

    public void onReceiveEvent(@D60.m com.bytedance.playerkit.utils.event.Event event) {
        if (event == null) {
        }
        switch (event.code()) {
            case 2001:
            case 2002:
            case 2003:
            case 2004:
            case 2005:
            case 2006:
            case 2007:
            case 2008:
            case 2009:
                c(event.code());
                break;
        }
    }

    public void onUnBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onUnBindVideoView(this, videoView);
    }

    public void onVideoViewAttachFromWindow(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewAttachFromWindow(this, videoView);
    }

    public void onVideoViewBindDataSource(@D60.l com.bytedance.playerkit.player.source.MediaSource mediaSource) {
        kotlin.jvm.internal.K.p(mediaSource, "dataSource");
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewBindDataSource(this, mediaSource);
        c(2001);
    }

    public void onVideoViewDetachedFromWindow(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewDetachedFromWindow(this, videoView);
    }

    public void onVideoViewPlaySceneChanged(int i, int i2) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewPlaySceneChanged(this, i, i2);
    }

    public void onViewCreated(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView, @D60.m com.bytedance.playerkit.player.playback.VideoLayer videoLayer) {
        this.a = videoView;
    }

    public /* synthetic */ MutePlayerWidget(android.content.Context context, android.util.AttributeSet attributeSet, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public MutePlayerWidget(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        setBackgroundResource(Jr.k.h.Nk);
        Re.P.o0(this, new kotlin.jvm.functions.Function0() { // from class: Vr.o
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.MutePlayerWidget.b(this.a);
            }
        });
    }
}
