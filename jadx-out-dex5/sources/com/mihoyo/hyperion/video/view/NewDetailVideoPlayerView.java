package com.mihoyo.hyperion.video.view;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nNewDetailVideoPlayerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewDetailVideoPlayerView.kt\ncom/mihoyo/hyperion/video/view/NewDetailVideoPlayerView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,822:1\n1563#2:823\n1634#2,3:824\n1869#2,2:827\n*S KotlinDebug\n*F\n+ 1 NewDetailVideoPlayerView.kt\ncom/mihoyo/hyperion/video/view/NewDetailVideoPlayerView\n*L\n490#1:823\n490#1:824,3\n527#1:827,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class NewDetailVideoPlayerView extends com.mihoyo.hyperion.video.newvideo.view.BasePostVideoView {
    public static final int m = 8;

    @D60.l
    public final cl.c6 b;

    @D60.m
    public com.bytedance.playerkit.player.playback.PlaybackController c;

    @D60.l
    public com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean d;

    @D60.l
    public final Jo.a e;

    @D60.l
    public final com.bytedance.playerkit.player.playback.VideoLayerHost f;
    public boolean g;
    public boolean h;

    @D60.l
    public final kotlin.Lazy i;

    @D60.l
    public final kotlin.Lazy j;

    @D60.l
    public final com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.c k;

    @D60.l
    public final com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.b l;

    public static final class a implements com.mihoyo.hyperion.video.newlayer.x.a {
        public a() {
        }

        @Override // com.mihoyo.hyperion.video.newlayer.x.a
        public long a() {
            int currentProgress = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getCurrentProgress();
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, " PlayerSynProgressLayer fetchStartTime: " + currentProgress);
            return currentProgress;
        }
    }

    public static final class b implements com.bytedance.playerkit.player.playback.VideoLayerHost.LayerEventListener {
        public long a;
        public final /* synthetic */ android.content.Context c;

        public b(android.content.Context context) {
            this.c = context;
        }

        public void onReceiveLayerEvent(com.bytedance.playerkit.player.event.LayerEvent layerEvent) {
            com.mihoyo.hyperion.model.bean.post.PostInfoBean post;
            com.mihoyo.hyperion.model.bean.post.PostInfoBean post2;
            com.bytedance.playerkit.player.Player player;
            com.bytedance.playerkit.player.Player player2;
            com.bytedance.playerkit.player.Player player3;
            if (layerEvent == null) {
                return;
            }
            com.bytedance.playerkit.player.event.LayerEventData eventData = layerEvent.getEventData();
            if (eventData instanceof com.mihoyo.hyperion.video.bean.SeekStartAction) {
                com.bytedance.playerkit.player.Player player4 = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.b.b.player();
                this.a = player4 != null ? player4.getCurrentPosition() : 0L;
                return;
            }
            if (eventData instanceof com.mihoyo.hyperion.video.bean.SeekEndAction) {
                com.bytedance.playerkit.player.Player player5 = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.b.b.player();
                if (player5 == null || player5.getState() != 3) {
                    return;
                }
                Xr.b bVar = Xr.b.a;
                java.lang.String id = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getId();
                java.lang.String postId = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getPostId();
                long jB = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.e.b();
                java.util.ArrayList resolutionList = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getResolutionList();
                int iB = bVar.b(java.lang.Integer.valueOf(com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.b.b.getPlayScene()));
                long currentProgress = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getCurrentProgress();
                com.bytedance.playerkit.player.Player player6 = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.b.b.player();
                bVar.q(id, postId, jB, resolutionList, 1, iB, currentProgress, player6 != null ? player6.isMute() : true, Zr.f.a.h());
                com.bytedance.playerkit.player.event.LayerEventData eventData2 = layerEvent.getEventData();
                kotlin.jvm.internal.K.n(eventData2, "null cannot be cast to non-null type com.mihoyo.hyperion.video.bean.SeekEndAction");
                nq.r.z(new nq.g0(((com.mihoyo.hyperion.video.bean.SeekEndAction) eventData2).getSeekTime() - this.a > 0 ? "Forward" : "Backward", com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getId(), "VideoControl", (java.lang.Integer) null, (java.lang.String) null, Ny.o0.M(new Ky.V[]{Ky.r0.a("screen_status", com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.getScreenStatus())}), (java.util.HashMap) null, (qq.a.a) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 4056, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
                return;
            }
            if (eventData instanceof com.mihoyo.hyperion.video.bean.ResolutionChangeAction) {
                com.bytedance.playerkit.player.Player player7 = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.b.b.player();
                if ((player7 != null && player7.getState() == 5) || ((player3 = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.b.b.player()) != null && player3.getState() == 6)) {
                    Xr.b.a.k(com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getId(), com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getCurrentProgress(), 1);
                }
                com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView newDetailVideoPlayerView = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this;
                com.bytedance.playerkit.player.event.LayerEventData eventData3 = layerEvent.getEventData();
                kotlin.jvm.internal.K.n(eventData3, "null cannot be cast to non-null type com.mihoyo.hyperion.video.bean.ResolutionChangeAction");
                newDetailVideoPlayerView.P(((com.mihoyo.hyperion.video.bean.ResolutionChangeAction) eventData3).getResolutionBean().getDefinition());
                return;
            }
            if (eventData instanceof com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.NetworkTipsPlayerWidget.d) {
                com.bytedance.playerkit.player.event.LayerEventData eventData4 = layerEvent.getEventData();
                kotlin.jvm.internal.K.n(eventData4, "null cannot be cast to non-null type com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.NetworkTipsPlayerWidget.WifiHideTrafficConfirmViewAction");
                if (!((com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.NetworkTipsPlayerWidget.d) eventData4).a()) {
                    com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.H();
                }
                com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.T();
                return;
            }
            if (eventData instanceof com.mihoyo.hyperion.video.bean.SeekingProgressBarData) {
                com.bytedance.playerkit.player.event.LayerEventData eventData5 = layerEvent.getEventData();
                kotlin.jvm.internal.K.n(eventData5, "null cannot be cast to non-null type com.mihoyo.hyperion.video.bean.SeekingProgressBarData");
                if (((com.mihoyo.hyperion.video.bean.SeekingProgressBarData) eventData5).isSeeking()) {
                    return;
                }
                com.bytedance.playerkit.player.Player player8 = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.b.b.player();
                if ((player8 == null || player8.getState() != 5) && ((player2 = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.b.b.player()) == null || player2.getState() != 6)) {
                    return;
                }
                Xr.b.a.k(com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getId(), com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getCurrentProgress(), 1);
                return;
            }
            if (eventData instanceof com.mihoyo.hyperion.video.bean.StartBtnClickAction) {
                com.bytedance.playerkit.player.Player player9 = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.b.b.player();
                if ((player9 != null && player9.getState() == 5) || ((player = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.b.b.player()) != null && player.getState() == 6)) {
                    Xr.b.a.k(com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getId(), com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getCurrentProgress(), 1);
                }
                com.bytedance.playerkit.player.Player player10 = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.b.b.player();
                nq.r.z(new nq.g0((player10 == null || !player10.isPlaying()) ? "Play" : "Pause", com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getPostId(), "VideoControl", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getId(), (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3832, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
                return;
            }
            if (eventData instanceof com.mihoyo.hyperion.video.bean.CompletedReplayUserClickAction) {
                android.app.Activity activityC = Re.p.c(this.c);
                if (activityC != null) {
                    activityC.finish();
                    return;
                }
                return;
            }
            if (eventData instanceof com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.NetworkTipsPlayerWidget.b) {
                com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.E();
                return;
            }
            if (eventData instanceof com.mihoyo.hyperion.post.video.view.videolayer.widget.MixPostVideoTitlePlayerWidget.a) {
                nq.r.z(new nq.g0("Post", com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getId(), "ToolBar", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getPostId(), (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3832, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
                zo.b bVar2 = zo.b.a;
                java.lang.String postId2 = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getPostId();
                java.lang.String reviewId = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getReviewId();
                com.mihoyo.hyperion.model.bean.common.PostCardBean postCardBean = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getPostCardBean();
                int type_mixed = (postCardBean == null || (post2 = postCardBean.getPost()) == null) ? com.mihoyo.hyperion.model.bean.common.PostCardBean.Companion.getTYPE_MIXED() : post2.getViewType();
                com.mihoyo.hyperion.model.bean.common.PostCardBean postCardBean2 = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getPostCardBean();
                zo.b.d(bVar2, this.c, postId2, type_mixed, reviewId, (java.lang.String) null, (com.mihoyo.hyperion.model.bean.common.PostCardBean) null, false, (java.lang.String) null, (android.os.Bundle) null, 0, false, false, (kotlin.jvm.functions.Function1) null, false, 0, (postCardBean2 == null || (post = postCardBean2.getPost()) == null) ? false : post.isMentor(), (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 491504, (java.lang.Object) null);
                android.app.Activity activityC2 = Re.p.c(this.c);
                if (activityC2 != null) {
                    activityC2.finish();
                    return;
                }
                return;
            }
            if (eventData instanceof com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.GestureGuidePlayerWidget.a) {
                com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.G();
                return;
            }
            if (eventData instanceof com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.GestureGuidePlayerWidget.b) {
                com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.E();
                return;
            }
            if (eventData instanceof com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.NetworkTipsPlayerWidget.a) {
                nq.r.z(new nq.g0("Continueplay", com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getPostId(), "VideoControl", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getId(), (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3832, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
                com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.T();
                com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.H();
                return;
            }
            if (eventData instanceof com.mihoyo.hyperion.video.bean.BackClickAction) {
                com.bytedance.playerkit.player.event.LayerEventData eventData6 = layerEvent.getEventData();
                kotlin.jvm.internal.K.n(eventData6, "null cannot be cast to non-null type com.mihoyo.hyperion.video.bean.BackClickAction");
                ((com.mihoyo.hyperion.video.bean.BackClickAction) eventData6).getLastPlayScene();
                return;
            }
            if (eventData instanceof com.mihoyo.hyperion.video.newlayer.k.c) {
                com.bytedance.playerkit.player.event.LayerEventData eventData7 = layerEvent.getEventData();
                kotlin.jvm.internal.K.n(eventData7, "null cannot be cast to non-null type com.mihoyo.hyperion.video.newlayer.FullScreenLayer.FullScreenChangeAction");
                com.mihoyo.hyperion.video.newlayer.k.c cVar = (com.mihoyo.hyperion.video.newlayer.k.c) eventData7;
                int iB2 = cVar.b();
                if (iB2 == 5) {
                    if (kotlin.jvm.internal.K.g(cVar.a(), com.mihoyo.hyperion.video.newlayer.k.h)) {
                        nq.r.z(new nq.g0("Fullscreen", com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getPostId(), "VideoControl", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getId(), (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3832, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
                        return;
                    }
                    return;
                } else {
                    if (iB2 == 6 && kotlin.jvm.internal.K.g(cVar.a(), com.mihoyo.hyperion.video.newlayer.k.h)) {
                        nq.r.z(new nq.g0("Fullscreen", com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getPostId(), "VideoControl", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getId(), (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3832, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
                        return;
                    }
                    return;
                }
            }
            if (eventData instanceof com.mihoyo.hyperion.video.bean.PlayControlViewClickAction) {
                com.bytedance.playerkit.player.event.LayerEventData eventData8 = layerEvent.getEventData();
                kotlin.jvm.internal.K.n(eventData8, "null cannot be cast to non-null type com.mihoyo.hyperion.video.bean.PlayControlViewClickAction");
                com.mihoyo.hyperion.video.bean.PlayControlViewClickAction playControlViewClickAction = (com.mihoyo.hyperion.video.bean.PlayControlViewClickAction) eventData8;
                Zr.h.a.a("mixPostDetail PlayControlViewClickAction call playerState: " + playControlViewClickAction.getPlayerState());
                nq.r.z(new nq.g0(playControlViewClickAction.getPlayerState() == 5 ? "Replay" : "Reload", com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getPostId(), "VideoControl", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getId(), (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3832, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
                if (playControlViewClickAction.getPlayerState() == 5 || playControlViewClickAction.getPlayerState() == 6) {
                    Xr.b.a.k(com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getId(), com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getCurrentProgress(), 1);
                    return;
                }
                return;
            }
            if (eventData instanceof com.mihoyo.hyperion.video.newlayer.m.g) {
                com.bytedance.playerkit.player.event.LayerEventData eventData9 = layerEvent.getEventData();
                kotlin.jvm.internal.K.n(eventData9, "null cannot be cast to non-null type com.mihoyo.hyperion.video.newlayer.GesturePlayerLayer.TouchDoubleUpAction");
                nq.r.z(new nq.g0(((com.mihoyo.hyperion.video.newlayer.m.g) eventData9).a() == 3 ? "Pause" : "Play", com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getPostId(), "Gesture", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getId(), (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3832, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
                return;
            }
            if (eventData instanceof Vr.x) {
                nq.r.z(new nq.g0("Resolution", com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getPostId(), "VideoControl", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getId(), (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3832, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
                com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.K();
                return;
            }
            if (eventData instanceof Vr.y) {
                com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.M();
                return;
            }
            if (!(eventData instanceof Vr.z)) {
                if (eventData instanceof com.mihoyo.hyperion.video.newlayer.m.e) {
                    nq.r.z(new nq.g0("Accelerate", com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getId(), "VideoControl", (java.lang.Integer) null, (java.lang.String) null, Ny.o0.M(new Ky.V[]{Ky.r0.a("screen_status", com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.getScreenStatus())}), (java.util.HashMap) null, (qq.a.a) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 4056, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
                }
            } else {
                com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView newDetailVideoPlayerView2 = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this;
                com.bytedance.playerkit.player.event.LayerEventData eventData10 = layerEvent.getEventData();
                kotlin.jvm.internal.K.n(eventData10, "null cannot be cast to non-null type com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.SpeedChangeAction");
                newDetailVideoPlayerView2.Q(((Vr.z) eventData10).a());
            }
        }
    }

    public static final class c implements com.bytedance.playerkit.utils.event.Dispatcher.EventListener {
        public c() {
        }

        public void onEvent(com.bytedance.playerkit.utils.event.Event event) {
            if (event == null) {
                Zr.h.a.b("NewVideoPostDetailPlayerView 收到的event为空！");
                return;
            }
            if (event instanceof com.bytedance.playerkit.player.event.InfoProgressUpdate) {
                com.bytedance.playerkit.player.Player player = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.b.b.player();
                if (player == null) {
                    Zr.h.a.b("ListVideoLayer onProgress player为空！");
                    return;
                } else {
                    if (player.getState() == 3) {
                        Xr.b bVar = Xr.b.a;
                        bVar.l(com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getId(), com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getPostId(), com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.e.b(), com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getResolutionList(), 1, bVar.b(java.lang.Integer.valueOf(com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.b.b.getPlayScene())), ((com.bytedance.playerkit.player.event.InfoProgressUpdate) event).currentPosition, player.isMute(), true, Zr.f.a.h());
                        return;
                    }
                    return;
                }
            }
            if (event instanceof com.bytedance.playerkit.player.event.StateError) {
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("VideoTrack", "图文帖详情页 StateError");
                com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.S(com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this, null, 5, 1, null);
                com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.getMPortraitResolutionDialog().dismiss();
                com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.getMPortraitSpeedDialog().dismiss();
                Zr.h.a.a("DetailVideoPlayer error: " + ((com.bytedance.playerkit.player.event.StateError) event).e);
                return;
            }
            if (event instanceof com.bytedance.playerkit.player.event.StateCompleted) {
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("VideoTrack", "图文帖详情页 StateCompleted");
                com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.R(100L, 4);
                com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.getMPortraitResolutionDialog().dismiss();
                com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.getMPortraitSpeedDialog().dismiss();
                return;
            }
            if (event instanceof com.bytedance.playerkit.player.event.ActionStart) {
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("VideoTrack", "图文帖详情页 ActionStart ");
                com.bytedance.playerkit.player.Player player2 = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.b.b.player();
                if (player2 != null && player2.getState() == 3) {
                    com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.S(com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this, null, 0, 3, null);
                }
                Xr.b.a.p(com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getId(), com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.d.getVideo().getCurrentProgress());
                return;
            }
            if (event instanceof com.bytedance.playerkit.player.event.ActionPause) {
                com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
                com.bytedance.playerkit.player.Player player3 = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.b.b.player();
                logUtils.d("VideoTrack", "图文帖详情页 ActionPause player state: " + (player3 != null ? java.lang.Integer.valueOf(player3.getState()) : null) + "  ");
                com.bytedance.playerkit.player.Player player4 = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.b.b.player();
                if (player4 == null || player4.getState() != 3) {
                    return;
                }
                com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.S(com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this, null, 0, 3, null);
                return;
            }
            if (event instanceof com.bytedance.playerkit.player.event.ActionStop) {
                com.mihoyo.commlib.utils.LogUtils logUtils2 = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
                com.bytedance.playerkit.player.Player player5 = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.b.b.player();
                logUtils2.d("VideoTrack", "列表页 ActionPause player state: " + (player5 != null ? java.lang.Integer.valueOf(player5.getState()) : null) + "  ");
                com.bytedance.playerkit.player.Player player6 = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.b.b.player();
                if (player6 == null || player6.getState() != 3) {
                    return;
                }
                com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.S(com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this, null, 0, 3, null);
                return;
            }
            if (event instanceof com.bytedance.playerkit.player.event.ActionRelease) {
                com.mihoyo.commlib.utils.LogUtils logUtils3 = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
                com.bytedance.playerkit.player.Player player7 = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.b.b.player();
                logUtils3.d("VideoTrack", "图文帖详情页 ActionRelease player state: " + (player7 != null ? java.lang.Integer.valueOf(player7.getState()) : null) + "  ");
                com.bytedance.playerkit.player.Player player8 = com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this.b.b.player();
                if (player8 == null || player8.getState() != 3) {
                    return;
                }
                com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.S(com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.this, null, 0, 3, null);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public NewDetailVideoPlayerView(@D60.l android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public static final Ky.N0 A(com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView newDetailVideoPlayerView) {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost = newDetailVideoPlayerView.b.b.layerHost();
        if (videoLayerHostLayerHost != null) {
            videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.HideAction());
        }
        return Ky.N0.a;
    }

    private final void C(final com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean) {
        Zr.f.a.k(resolutionBean.getDefinition());
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost = this.b.b.layerHost();
        if (videoLayerHostLayerHost != null) {
            videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.ResolutionChangeAction(resolutionBean));
        }
        final com.bytedance.playerkit.player.Player player = this.b.b.player();
        if (player == null || player.isIDLE()) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "player null or isIDLE return");
        } else {
            this.d.getVideo().refreshProgress(new kotlin.jvm.functions.Function0() { // from class: bs.i
                public final java.lang.Object invoke() {
                    return com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.D(player, this, resolutionBean);
                }
            });
        }
    }

    public static final Ky.N0 D(com.bytedance.playerkit.player.Player player, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView newDetailVideoPlayerView, com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean) {
        com.bytedance.playerkit.player.source.Track track;
        java.util.List tracks;
        java.lang.Object next;
        if (player.isReleased() || player.isError()) {
            newDetailVideoPlayerView.b.b.bindDataSource(Zr.a.a.a(newDetailVideoPlayerView.d.getVideo()));
            newDetailVideoPlayerView.b.b.startPlayback();
        } else if (player.isCompleted()) {
            newDetailVideoPlayerView.b.b.stopPlayback();
            newDetailVideoPlayerView.b.b.startPlayback();
        } else {
            com.bytedance.playerkit.player.source.MediaSource dataSource = newDetailVideoPlayerView.b.b.getDataSource();
            if (dataSource == null || (tracks = dataSource.getTracks()) == null) {
                track = null;
            } else {
                java.util.Iterator it = tracks.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    com.bytedance.playerkit.player.source.Quality quality = ((com.bytedance.playerkit.player.source.Track) next).getQuality();
                    if (kotlin.jvm.internal.K.g(quality != null ? quality.getQualityDesc() : null, resolutionBean.getDefinition())) {
                        break;
                    }
                }
                track = (com.bytedance.playerkit.player.source.Track) next;
            }
            if (track == null) {
                com.bytedance.playerkit.player.source.MediaSource mediaSourceA = Zr.a.a.a(newDetailVideoPlayerView.d.getVideo());
                Zr.h.a.b("外面UI onResolutionChanged 这里selectTrack为空了！！");
                newDetailVideoPlayerView.b.b.bindDataSource(mediaSourceA);
                newDetailVideoPlayerView.b.b.startPlayback();
            } else {
                com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
                com.bytedance.playerkit.player.source.Quality quality2 = track.getQuality();
                logUtils.d("外面UI onResolutionChanged selectTrack: " + (quality2 != null ? quality2.getQualityDesc() : null));
                player.selectTrack(1, track);
            }
        }
        return Ky.N0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H() {
        if (this.h) {
            return;
        }
        if (this.d.getVideo().isTranscodeSuccess()) {
            Xr.b.a.k(this.d.getVideo().getId(), this.d.getVideo().getCurrentProgress(), 1);
        }
        this.h = true;
    }

    public static final void L(com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView newDetailVideoPlayerView, Eo.g gVar) {
        kotlin.jvm.internal.K.p(gVar, "selectedResolution");
        java.lang.String definition = resolutionBean.getDefinition();
        java.lang.Object objA = gVar.a();
        kotlin.jvm.internal.K.n(objA, "null cannot be cast to non-null type com.mihoyo.hyperion.video.bean.ResolutionBean");
        if (!kotlin.jvm.internal.K.g(definition, ((com.mihoyo.hyperion.video.bean.ResolutionBean) objA).getDefinition())) {
            newDetailVideoPlayerView.C((com.mihoyo.hyperion.video.bean.ResolutionBean) gVar.a());
        }
        newDetailVideoPlayerView.getMPortraitResolutionDialog().dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P(java.lang.String str) {
        nq.r.z(new nq.g0("Definition", this.d.getVideo().getId(), "VideoControl", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, str, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3832, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q(java.lang.String str) {
        nq.r.z(new nq.g0("FastTimes", this.d.getVideo().getId(), "VideoControl", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, str + "X", (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3832, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
    }

    public static /* synthetic */ void S(com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView newDetailVideoPlayerView, java.lang.Long l, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            l = null;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        newDetailVideoPlayerView.R(l, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T() {
        if (this.h) {
            return;
        }
        this.d.getVideo().refreshProgress(new kotlin.jvm.functions.Function0() { // from class: bs.f
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.U(this.a);
            }
        });
    }

    public static final Ky.N0 U(com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView newDetailVideoPlayerView) {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost = newDetailVideoPlayerView.b.b.layerHost();
        if (videoLayerHostLayerHost != null) {
            videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.VideoPrompViewPlayerWidget.a(newDetailVideoPlayerView.d.getVideo().getCurrentProgress()));
        }
        return Ky.N0.a;
    }

    private final void V(com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean) {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        if (this.e.f() || (videoLayerHostLayerHost = this.b.b.layerHost()) == null) {
            return;
        }
        videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.VideoPrompViewPlayerWidget.b(resolutionBean.getSize()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.mihoyo.hyperion.post.video.dialog.DetailPlayerOptionSelectDialog getMPortraitResolutionDialog() {
        return (com.mihoyo.hyperion.post.video.dialog.DetailPlayerOptionSelectDialog) this.j.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.mihoyo.hyperion.post.video.dialog.DetailPlayerOptionSelectDialog getMPortraitSpeedDialog() {
        return (com.mihoyo.hyperion.post.video.dialog.DetailPlayerOptionSelectDialog) this.i.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.String getScreenStatus() {
        int playScene = this.b.b.getPlayScene();
        if (playScene == 4) {
            return "half";
        }
        if (playScene != 5) {
            if (playScene == 6) {
                return "landscape";
            }
            if (playScene != 7) {
                return "";
            }
        }
        return "portrait";
    }

    private final Eo.g u(java.lang.String str, float f) {
        return new Eo.g(str, Zr.f.a.h() == f, java.lang.Float.valueOf(f), new Eo.e() { // from class: bs.g
            public final void a(Eo.g gVar) {
                com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.v(this.a, gVar);
            }
        });
    }

    public static final void v(com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView newDetailVideoPlayerView, Eo.g gVar) {
        kotlin.jvm.internal.K.p(gVar, "it");
        java.lang.Object objA = gVar.a();
        Zr.f fVar = Zr.f.a;
        if (!kotlin.jvm.internal.K.g(objA, java.lang.Float.valueOf(fVar.h()))) {
            java.lang.Object objA2 = gVar.a();
            kotlin.jvm.internal.K.n(objA2, "null cannot be cast to non-null type kotlin.Float");
            fVar.o(((java.lang.Float) objA2).floatValue());
            com.bytedance.playerkit.player.Player player = newDetailVideoPlayerView.b.b.player();
            if (player != null) {
                player.setSpeed(((java.lang.Number) gVar.a()).floatValue());
            }
            newDetailVideoPlayerView.Q(java.lang.String.valueOf(((java.lang.Number) gVar.a()).floatValue()));
        }
        newDetailVideoPlayerView.getMPortraitSpeedDialog().dismiss();
    }

    public static final com.mihoyo.hyperion.post.video.dialog.DetailPlayerOptionSelectDialog x(android.content.Context context, final com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView newDetailVideoPlayerView) {
        return new com.mihoyo.hyperion.post.video.dialog.DetailPlayerOptionSelectDialog(context, false, new kotlin.jvm.functions.Function0() { // from class: bs.h
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.y(this.a);
            }
        });
    }

    public static final Ky.N0 y(com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView newDetailVideoPlayerView) {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost = newDetailVideoPlayerView.b.b.layerHost();
        if (videoLayerHostLayerHost != null) {
            videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.HideAction());
        }
        return Ky.N0.a;
    }

    public static final com.mihoyo.hyperion.post.video.dialog.DetailPlayerOptionSelectDialog z(android.content.Context context, final com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView newDetailVideoPlayerView) {
        return new com.mihoyo.hyperion.post.video.dialog.DetailPlayerOptionSelectDialog(context, false, new kotlin.jvm.functions.Function0() { // from class: bs.d
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.A(this.a);
            }
        });
    }

    public final boolean B() {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost = this.b.b.layerHost();
        return videoLayerHostLayerHost != null && videoLayerHostLayerHost.onBackPressed();
    }

    public final void E() {
        this.b.b.pausePlayback();
    }

    public final void F() {
        this.b.b.stopPlayback();
    }

    public final void G() {
        this.b.b.startPlayback();
    }

    public final void I(@D60.l com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean, boolean z) {
        kotlin.jvm.internal.K.p(localVideoInfoBean, com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO);
        this.d = localVideoInfoBean;
        this.e.g(localVideoInfoBean, !z);
    }

    public final void J() {
    }

    public final void K() {
        final com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBeanD = Zr.a.a.d(this.d.getVideo().getResolutionList());
        java.util.ArrayList<com.mihoyo.hyperion.video.bean.ResolutionBean> resolutionList = this.d.getVideo().getResolutionList();
        java.util.ArrayList arrayList = new java.util.ArrayList(Ny.I.b0(resolutionList, 10));
        for (com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean : resolutionList) {
            arrayList.add(new Eo.g(resolutionBean.getLabel(), kotlin.jvm.internal.K.g(resolutionBean.getDefinition(), resolutionBeanD.getDefinition()), resolutionBean, new Eo.e() { // from class: bs.e
                public final void a(Eo.g gVar) {
                    com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.L(resolutionBeanD, this, gVar);
                }
            }));
        }
        getMPortraitResolutionDialog().m(arrayList);
        getMPortraitResolutionDialog().show();
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost = this.b.b.layerHost();
        if (videoLayerHostLayerHost != null) {
            videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.HideAction());
        }
    }

    public final void M() {
        java.util.ArrayList<java.lang.Float> arrayListE = Zr.f.a.e();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<T> it = arrayListE.iterator();
        while (it.hasNext()) {
            float fFloatValue = ((java.lang.Number) it.next()).floatValue();
            arrayList.add(u(fFloatValue + "X", fFloatValue));
        }
        getMPortraitSpeedDialog().m(arrayList);
        getMPortraitSpeedDialog().show();
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost = this.b.b.layerHost();
        if (videoLayerHostLayerHost != null) {
            videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.HideAction());
        }
    }

    public final void N(boolean z) {
        Re.l0 l0Var = Re.l0.a;
        if (l0Var.k() && !l0Var.o()) {
            Zr.f fVar = Zr.f.a;
            if (!fVar.f() && !fVar.a() && !z) {
                this.g = true;
                this.h = false;
                com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost = this.b.b.layerHost();
                if (videoLayerHostLayerHost != null) {
                    videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.NetworkTipsPlayerWidget.b());
                    return;
                }
                return;
            }
        }
        V(Zr.a.a.d(this.d.getVideo().getResolutionList()));
        if (!z) {
            T();
            Xr.b.a.k(this.d.getVideo().getId(), this.d.getVideo().getCurrentProgress(), 1);
        }
        this.h = true;
        this.b.b.startPlayback();
    }

    public final void O() {
        this.b.b.stopPlayback();
    }

    public final void R(@D60.m java.lang.Long l, int i) {
        Xr.b bVar = Xr.b.a;
        java.lang.String id = this.d.getVideo().getId();
        java.lang.String postId = this.d.getPostId();
        long jLongValue = l != null ? l.longValue() : this.e.b();
        java.util.ArrayList resolutionList = this.d.getVideo().getResolutionList();
        int iB = bVar.b(java.lang.Integer.valueOf(this.b.b.getPlayScene()));
        com.bytedance.playerkit.player.Player player = this.b.b.player();
        bVar.i(id, postId, jLongValue, i, resolutionList, 1, iB, player != null ? player.isMute() : true, (l != null && l.longValue() == 100) ? this.d.getVideo().getDuration() : this.d.getVideo().getCurrentProgress(), true, Zr.f.a.h());
    }

    public final void W() {
        com.bytedance.playerkit.player.playback.PlaybackController playbackController = this.c;
        if (playbackController != null) {
            playbackController.unbind();
        }
    }

    public final void X(@D60.l com.mihoyo.hyperion.video.bean.VideoFollowBean videoFollowBean) {
        kotlin.jvm.internal.K.p(videoFollowBean, "data");
        this.d.getUser().getAchieve().setFansCount(videoFollowBean.getFansCount());
    }

    @D60.m
    public final com.bytedance.playerkit.player.playback.PlaybackController getController() {
        return this.c;
    }

    @D60.l
    public final com.bytedance.playerkit.player.playback.VideoLayerHost getLayerHost() {
        return this.f;
    }

    public final boolean getMShowTrafficLayoutOnStart() {
        return this.g;
    }

    public final float getSpeed() {
        return Zr.f.a.h();
    }

    public final void s(@D60.l com.bytedance.playerkit.player.source.MediaSource mediaSource) {
        kotlin.jvm.internal.K.p(mediaSource, "mediaSource");
        this.f.removeAllLayers();
        if (this.d.getVideo().isTranscodeSuccess()) {
            this.f.addLayer(new com.mihoyo.hyperion.video.newlayer.m(false, 1, null));
            this.f.addLayer(new com.mihoyo.hyperion.video.newlayer.p(false, 1, null));
            this.f.addLayer(new com.mihoyo.hyperion.video.newlayer.k());
            this.f.addLayer(new com.mihoyo.hyperion.video.newlayer.g());
            this.f.addLayer(new com.mihoyo.hyperion.video.newlayer.A());
            this.f.addLayer(new com.mihoyo.hyperion.video.newlayer.v());
            this.f.addLayer(new com.mihoyo.hyperion.video.newlayer.r());
            this.f.addLayer(new com.mihoyo.hyperion.video.newlayer.x(true, new com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.a()));
            this.f.addLayer(this.e);
        } else {
            this.f.addLayer(this.e);
        }
        this.f.attachToVideoView(this.b.b);
        this.f.addLayerEventListener(this.l);
        this.b.b.selectDisplayView(0);
        this.b.b.setDisplayMode(3);
        this.b.b.setPlayScene(5);
        com.bytedance.playerkit.player.playback.PlaybackController playbackController = new com.bytedance.playerkit.player.playback.PlaybackController();
        this.c = playbackController;
        playbackController.bind(this.b.b);
        com.bytedance.playerkit.player.playback.PlaybackController playbackController2 = this.c;
        if (playbackController2 != null) {
            playbackController2.addPlaybackListener(this.k);
        }
        this.b.b.bindDataSource(mediaSource);
    }

    public final void setCalledStartPlayVideo(boolean z) {
        this.h = z;
    }

    public final void setController(@D60.m com.bytedance.playerkit.player.playback.PlaybackController playbackController) {
        this.c = playbackController;
    }

    public final void setMShowTrafficLayoutOnStart(boolean z) {
        this.g = z;
    }

    public final int t() {
        com.bytedance.playerkit.player.Player player = this.b.b.player();
        if (player != null) {
            return player.getState();
        }
        Zr.h.a.b("currentState player为空！");
        return 0;
    }

    public final boolean w() {
        return this.h;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public NewDetailVideoPlayerView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public /* synthetic */ NewDetailVideoPlayerView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public NewDetailVideoPlayerView(@D60.l final android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        cl.c6 c6VarB = cl.c6.b(android.view.LayoutInflater.from(context), this, true);
        kotlin.jvm.internal.K.o(c6VarB, "inflate(...)");
        this.b = c6VarB;
        this.d = new com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean(null, null, null, null, null, null, null, null, null, null, 1023, null);
        this.e = new Jo.a();
        this.f = new com.bytedance.playerkit.player.playback.VideoLayerHost(context);
        this.i = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: bs.j
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.z(context, this);
            }
        });
        this.j = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: bs.k
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.x(context, this);
            }
        });
        this.k = new com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.c();
        this.l = new com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.b(context);
    }
}
