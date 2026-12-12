package com.mihoyo.hyperion.video.newvideo.widget;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nNewPlayCompleteUserInfoPlayerWidget.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewPlayCompleteUserInfoPlayerWidget.kt\ncom/mihoyo/hyperion/video/newvideo/widget/NewPlayCompleteUserInfoPlayerWidget\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,162:1\n256#2,2:163\n256#2,2:165\n*S KotlinDebug\n*F\n+ 1 NewPlayCompleteUserInfoPlayerWidget.kt\ncom/mihoyo/hyperion/video/newvideo/widget/NewPlayCompleteUserInfoPlayerWidget\n*L\n84#1:163,2\n88#1:165,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class NewPlayCompleteUserInfoPlayerWidget extends android.widget.LinearLayout implements com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget {
    public static final int c = 8;

    @D60.l
    public final cl.h6 a;

    @D60.m
    public com.bytedance.playerkit.player.playback.VideoView b;

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public NewPlayCompleteUserInfoPlayerWidget(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static final Ky.N0 i(com.mihoyo.hyperion.video.newvideo.widget.NewPlayCompleteUserInfoPlayerWidget newPlayCompleteUserInfoPlayerWidget, com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean) {
        newPlayCompleteUserInfoPlayerWidget.f(localVideoInfoBean.getVideo().getId(), localVideoInfoBean.getUser().getUid());
        return Ky.N0.a;
    }

    public static final Ky.N0 j(com.mihoyo.hyperion.video.newvideo.widget.NewPlayCompleteUserInfoPlayerWidget newPlayCompleteUserInfoPlayerWidget, com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean) {
        newPlayCompleteUserInfoPlayerWidget.f(localVideoInfoBean.getVideo().getId(), localVideoInfoBean.getUser().getUid());
        return Ky.N0.a;
    }

    public static final Ky.N0 k(com.mihoyo.hyperion.video.newvideo.widget.NewPlayCompleteUserInfoPlayerWidget newPlayCompleteUserInfoPlayerWidget, com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean) {
        newPlayCompleteUserInfoPlayerWidget.f(localVideoInfoBean.getVideo().getId(), localVideoInfoBean.getUser().getUid());
        return Ky.N0.a;
    }

    public static final Ky.N0 l(com.mihoyo.hyperion.video.newvideo.widget.NewPlayCompleteUserInfoPlayerWidget newPlayCompleteUserInfoPlayerWidget, boolean z) {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        com.bytedance.playerkit.player.playback.VideoView videoView = newPlayCompleteUserInfoPlayerWidget.b;
        if (videoView != null && (videoLayerHostLayerHost = videoView.layerHost()) != null) {
            videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.FollowStatusChanged(z));
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 m(com.mihoyo.hyperion.video.newvideo.widget.NewPlayCompleteUserInfoPlayerWidget newPlayCompleteUserInfoPlayerWidget) {
        com.bytedance.playerkit.player.playback.VideoView videoView;
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        com.bytedance.playerkit.player.playback.VideoView videoView2 = newPlayCompleteUserInfoPlayerWidget.b;
        if (videoView2 != null && (videoLayerHostLayerHost = videoView2.layerHost()) != null) {
            videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.PlayControlViewClickAction(5));
        }
        com.bytedance.playerkit.player.playback.VideoView videoView3 = newPlayCompleteUserInfoPlayerWidget.b;
        java.lang.Integer numValueOf = videoView3 != null ? java.lang.Integer.valueOf(videoView3.getPlayScene()) : null;
        if ((numValueOf == null || numValueOf.intValue() != 2) && (videoView = newPlayCompleteUserInfoPlayerWidget.b) != null) {
            videoView.startPlayback();
        }
        return Ky.N0.a;
    }

    public final void f(java.lang.String str, java.lang.String str2) {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        nq.r.z(new nq.g0(org.eclipse.jgit.transport.C1336h1.I, str, "PlayArea", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, str2, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3832, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
        if (Qq.e.a.P()) {
            com.mihoyo.hyperion.user_profile.UserProfileActivity.a aVar = com.mihoyo.hyperion.user_profile.UserProfileActivity.c;
            android.content.Context context = getContext();
            kotlin.jvm.internal.K.o(context, "getContext(...)");
            aVar.a(context, str2);
        }
        com.bytedance.playerkit.player.playback.VideoView videoView = this.b;
        if (videoView == null || (videoLayerHostLayerHost = videoView.layerHost()) == null) {
            return;
        }
        videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.CompletedReplayUserClickAction());
    }

    public final void g(com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean) {
        if (localVideoInfoBean != null) {
            com.mihoyo.hyperion.views.CommonUserAvatarView commonUserAvatarView = this.a.b;
            java.lang.String avatar = localVideoInfoBean.getUser().getAvatar();
            com.mihoyo.hyperion.model.bean.Certification certification = localVideoInfoBean.getUser().getCertification();
            commonUserAvatarView.m(avatar, (240 & 2) != 0 ? null : certification != null ? certification.getType() : null, (240 & 4) != 0 ? 0 : Re.P.Z(java.lang.Double.valueOf(0.5d)), (240 & 8) != 0 ? -1 : al.f1.f.U2, (240 & 16) != 0 ? false : false, (240 & 32) == 0 ? null : null, (240 & 64) == 0 ? false : false, (240 & 128) != 0 ? ds.EnumC0703c.STATIC : null);
        }
    }

    public final void h(int i, @D60.m final com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean) {
        java.lang.String label;
        java.lang.String label2;
        if (i == 2008) {
            if (localVideoInfoBean != null) {
                com.mihoyo.hyperion.views.CommonUserAvatarView commonUserAvatarView = this.a.b;
                kotlin.jvm.internal.K.o(commonUserAvatarView, "replayAvatarView");
                Re.P.o0(commonUserAvatarView, new kotlin.jvm.functions.Function0() { // from class: Pr.a
                    public final java.lang.Object invoke() {
                        return com.mihoyo.hyperion.video.newvideo.widget.NewPlayCompleteUserInfoPlayerWidget.i(this.a, localVideoInfoBean);
                    }
                });
                android.widget.TextView textView = this.a.f;
                kotlin.jvm.internal.K.o(textView, "replayNameTv");
                Re.P.o0(textView, new kotlin.jvm.functions.Function0() { // from class: Pr.b
                    public final java.lang.Object invoke() {
                        return com.mihoyo.hyperion.video.newvideo.widget.NewPlayCompleteUserInfoPlayerWidget.j(this.a, localVideoInfoBean);
                    }
                });
                android.widget.TextView textView2 = this.a.d;
                kotlin.jvm.internal.K.o(textView2, "replayDescTv");
                Re.P.o0(textView2, new kotlin.jvm.functions.Function0() { // from class: Pr.c
                    public final java.lang.Object invoke() {
                        return com.mihoyo.hyperion.video.newvideo.widget.NewPlayCompleteUserInfoPlayerWidget.k(this.a, localVideoInfoBean);
                    }
                });
                this.a.f.setText(localVideoInfoBean.getUser().getNickname());
                com.mihoyo.hyperion.model.bean.Certification certification = localVideoInfoBean.getUser().getCertification();
                java.lang.String str = "";
                if (certification == null || (label = certification.getLabel()) == null) {
                    label = "";
                }
                com.bytedance.playerkit.player.playback.VideoView videoView = this.b;
                if (videoView == null || videoView.getPlayScene() != 2) {
                    com.mihoyo.hyperion.model.bean.Certification certification2 = localVideoInfoBean.getUser().getCertification();
                    if (certification2 != null && (label2 = certification2.getLabel()) != null) {
                        str = label2;
                    }
                    java.lang.StringBuilder sb = new java.lang.StringBuilder(str);
                    if (localVideoInfoBean.getUser().getAchieve().getFansCount() > 3000) {
                        if (sb.length() > 0) {
                            sb.append(" | ");
                        }
                        sb.append("粉丝 ");
                        sb.append(com.mihoyo.hyperion.utils.CommonNumberUtilsKt.getFormatOrderNumbers(localVideoInfoBean.getUser().getAchieve().getFansCount()));
                    }
                    java.lang.String string = sb.toString();
                    kotlin.jvm.internal.K.o(string, "toString(...)");
                    android.text.TextPaint paint = this.a.d.getPaint();
                    if ((paint != null ? paint.measureText(string) : 0.0f) > Re.S0.a.f()) {
                        string = JA.K.z2(string, " | ", b60.C0535b.h, false, 4, (java.lang.Object) null);
                    }
                    android.widget.TextView textView3 = this.a.d;
                    kotlin.jvm.internal.K.o(textView3, "replayDescTv");
                    textView3.setVisibility(string.length() > 0 ? 0 : 8);
                    this.a.d.setText(string);
                } else {
                    this.a.d.setText(label);
                    android.widget.TextView textView4 = this.a.d;
                    kotlin.jvm.internal.K.o(textView4, "replayDescTv");
                    textView4.setVisibility(label.length() > 0 ? 0 : 8);
                }
                this.a.e.setStyle(com.mihoyo.hyperion.kit.ui.views.FollowButton.a.TOPIC_HEAD);
                com.mihoyo.hyperion.kit.ui.views.FollowButton.a0(this.a.e, localVideoInfoBean.getUser().getUid(), localVideoInfoBean.getUser().isFollowing(), localVideoInfoBean.getUser().isFollowed(), (com.mihoyo.hyperion.model.event.FollowType) null, false, 24, (java.lang.Object) null);
                this.a.e.setOnFollowStatusChangedListener(new kotlin.jvm.functions.Function1() { // from class: Pr.d
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.mihoyo.hyperion.video.newvideo.widget.NewPlayCompleteUserInfoPlayerWidget.l(this.a, ((java.lang.Boolean) obj).booleanValue());
                    }
                });
                this.a.e.setTrackGameId(localVideoInfoBean.getGameId());
                this.a.e.setTrackModuleName("PlayArea");
                this.a.e.setTrackModuleId(localVideoInfoBean.getVideo().getId());
            }
            android.widget.TextView textView5 = this.a.c;
            kotlin.jvm.internal.K.o(textView5, "replayClickTv");
            Re.P.o0(textView5, new kotlin.jvm.functions.Function0() { // from class: Pr.e
                public final java.lang.Object invoke() {
                    return com.mihoyo.hyperion.video.newvideo.widget.NewPlayCompleteUserInfoPlayerWidget.m(this.a);
                }
            });
            setBackgroundResource(al.f1.f.v3);
            g(localVideoInfoBean);
        }
    }

    public void onBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onBindVideoView(this, videoView);
    }

    public void onReceiveEvent(@D60.m com.bytedance.playerkit.utils.event.Event event) {
        if (event != null) {
            event.code();
        }
    }

    public void onUnBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onUnBindVideoView(this, videoView);
    }

    public void onVideoViewAttachFromWindow(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewAttachFromWindow(this, videoView);
    }

    public void onVideoViewBindDataSource(@D60.l com.bytedance.playerkit.player.source.MediaSource mediaSource) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewBindDataSource(this, mediaSource);
    }

    public void onVideoViewDetachedFromWindow(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewDetachedFromWindow(this, videoView);
    }

    public void onVideoViewPlaySceneChanged(int i, int i2) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewPlaySceneChanged(this, i, i2);
    }

    public void onViewCreated(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView, @D60.m com.bytedance.playerkit.player.playback.VideoLayer videoLayer) {
        this.b = videoView;
    }

    public /* synthetic */ NewPlayCompleteUserInfoPlayerWidget(android.content.Context context, android.util.AttributeSet attributeSet, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public NewPlayCompleteUserInfoPlayerWidget(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        cl.h6 h6VarA = cl.h6.a(android.view.LayoutInflater.from(context), this);
        kotlin.jvm.internal.K.o(h6VarA, "inflate(...)");
        this.a = h6VarA;
        setOrientation(1);
        setGravity(17);
    }
}
