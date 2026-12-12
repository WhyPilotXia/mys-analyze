package com.mihoyo.hyperion.video.newvideo.view;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nNewListVideoPlayerViewV3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewListVideoPlayerViewV3.kt\ncom/mihoyo/hyperion/video/newvideo/view/NewListVideoPlayerViewV3\n+ 2 RxBus.kt\ncom/mihoyo/commlib/rx/bus/RxBus\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,672:1\n24#2:673\n1#3:674\n774#4:675\n865#4,2:676\n*S KotlinDebug\n*F\n+ 1 NewListVideoPlayerViewV3.kt\ncom/mihoyo/hyperion/video/newvideo/view/NewListVideoPlayerViewV3\n*L\n196#1:673\n407#1:675\n407#1:676,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class NewListVideoPlayerViewV3 extends com.mihoyo.hyperion.video.newvideo.view.BasePostVideoView {

    @D60.l
    public static final com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.a n = new com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.a(null);
    public static final int o = 8;

    @D60.l
    public static final java.lang.String p = "ListPlayer";
    public static final boolean q = true;
    public static final double r = 1.125d;
    public final boolean b;
    public int c;

    @D60.m
    public com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean d;
    public boolean e;

    @D60.l
    public final cl.b6 f;

    @D60.l
    public final Or.h g;

    @D60.m
    public java.lang.Integer h;

    @D60.m
    public com.bytedance.playerkit.player.source.MediaSource i;

    @D60.m
    public com.bytedance.playerkit.player.playback.PlaybackController j;

    @D60.l
    public kotlin.jvm.functions.Function0<java.lang.String> k;

    @D60.m
    public kotlin.jvm.functions.Function0<Ky.N0> l;

    @D60.l
    public final com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.d m;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public static final class b implements com.mihoyo.hyperion.video.newlayer.x.a {
        public b() {
        }

        @Override // com.mihoyo.hyperion.video.newlayer.x.a
        public long a() {
            com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video;
            com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean videoInfo = com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.getVideoInfo();
            int currentProgress = (videoInfo == null || (video = videoInfo.getVideo()) == null) ? 0 : video.getCurrentProgress();
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "PlayerSynProgressLayer fetchStartTime: " + currentProgress);
            return currentProgress;
        }
    }

    public static final class c implements com.bytedance.playerkit.player.playback.VideoLayerHost.LayerEventListener {
        public c() {
        }

        public void onReceiveLayerEvent(com.bytedance.playerkit.player.event.LayerEvent layerEvent) {
            com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video;
            java.lang.String id;
            java.lang.String postId;
            if (layerEvent == null) {
                Zr.h.a.b("NewListVideoPlayerView EventListener event为空！");
                return;
            }
            com.bytedance.playerkit.player.event.LayerEventData eventData = layerEvent.getEventData();
            if (eventData instanceof com.mihoyo.hyperion.video.bean.PlayControlViewClickAction) {
                com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.x();
                return;
            }
            if (eventData instanceof com.mihoyo.hyperion.video.newlayer.r.a) {
                if (Zr.f.a.a()) {
                    return;
                }
                com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.z();
            } else if (eventData instanceof com.mihoyo.hyperion.video.bean.ListMuteBtnClickAction) {
                com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean videoInfo = com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.getVideoInfo();
                java.lang.String str = (videoInfo == null || (postId = videoInfo.getPostId()) == null) ? "0" : postId;
                com.bytedance.playerkit.player.event.LayerEventData eventData2 = layerEvent.getEventData();
                kotlin.jvm.internal.K.n(eventData2, "null cannot be cast to non-null type com.mihoyo.hyperion.video.bean.ListMuteBtnClickAction");
                java.lang.String str2 = ((com.mihoyo.hyperion.video.bean.ListMuteBtnClickAction) eventData2).isVolumeOn() ? "Unmute" : "Mute";
                com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean videoInfo2 = com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.getVideoInfo();
                nq.r.z(new nq.g0(str2, str, "VideoControl", java.lang.Integer.valueOf(com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.c), (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, (videoInfo2 == null || (video = videoInfo2.getVideo()) == null || (id = video.getId()) == null) ? "0" : id, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3824, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
            }
        }
    }

    public static final class d implements com.bytedance.playerkit.utils.event.Dispatcher.EventListener {
        public d() {
        }

        public void onEvent(com.bytedance.playerkit.utils.event.Event event) {
            com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video;
            com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video2;
            java.lang.String id;
            com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video3;
            java.lang.String id2;
            com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video4;
            java.lang.String postId;
            com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video5;
            java.lang.String id3;
            if (event == null) {
                Zr.h.a.b("NewVideoPostDetailPlayerView 收到的event为空！");
                return;
            }
            if (event instanceof com.bytedance.playerkit.player.playback.event.StateBindPlayer) {
                com.bytedance.playerkit.player.Player player = com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.f.b.player();
                if (player != null) {
                    player.setSpeed(1.0f);
                    return;
                }
                return;
            }
            java.lang.String str = "";
            java.util.ArrayList resolutionList = null;
            if (event instanceof com.bytedance.playerkit.player.event.InfoProgressUpdate) {
                com.bytedance.playerkit.player.Player player2 = com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.f.b.player();
                if (player2 == null) {
                    Zr.h.a.b("ListVideoLayer onProgress player为空！");
                    return;
                }
                if (player2.getState() == 3) {
                    Xr.b bVar = Xr.b.a;
                    com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean videoInfo = com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.getVideoInfo();
                    java.lang.String str2 = (videoInfo == null || (video5 = videoInfo.getVideo()) == null || (id3 = video5.getId()) == null) ? "" : id3;
                    com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean videoInfo2 = com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.getVideoInfo();
                    java.lang.String str3 = (videoInfo2 == null || (postId = videoInfo2.getPostId()) == null) ? "" : postId;
                    long currentProgress = com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.getCurrentProgress();
                    com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean videoInfo3 = com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.getVideoInfo();
                    if (videoInfo3 != null && (video4 = videoInfo3.getVideo()) != null) {
                        resolutionList = video4.getResolutionList();
                    }
                    bVar.l(str2, str3, currentProgress, resolutionList, 0, 1, ((com.bytedance.playerkit.player.event.InfoProgressUpdate) event).currentPosition, player2.isMute(), false, 1.0f);
                    return;
                }
                return;
            }
            if (event instanceof com.bytedance.playerkit.player.event.StateError) {
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("VideoTrack", "列表页 StateError");
                com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.C(com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this, null, 5, 1, null);
                return;
            }
            long currentProgress2 = 0;
            if (event instanceof com.bytedance.playerkit.player.event.StateCompleted) {
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("VideoTrack", "列表页 StateCompleted");
                com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.B(100L, 4);
                Xr.b bVar2 = Xr.b.a;
                com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean videoInfo4 = com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.getVideoInfo();
                if (videoInfo4 != null && (video3 = videoInfo4.getVideo()) != null && (id2 = video3.getId()) != null) {
                    str = id2;
                }
                bVar2.k(str, 0L, 1);
                com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.f.b.startPlayback();
                return;
            }
            if (event instanceof com.bytedance.playerkit.player.event.ActionStart) {
                ((com.bytedance.playerkit.player.Player) ((com.bytedance.playerkit.player.event.ActionStart) event).owner(com.bytedance.playerkit.player.Player.class)).setSpeed(1.0f);
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("VideoTrack", "列表页 ActionStart ");
                Xr.b bVar3 = Xr.b.a;
                com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean videoInfo5 = com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.getVideoInfo();
                if (videoInfo5 != null && (video2 = videoInfo5.getVideo()) != null && (id = video2.getId()) != null) {
                    str = id;
                }
                com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean videoInfo6 = com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.getVideoInfo();
                if (videoInfo6 != null && (video = videoInfo6.getVideo()) != null) {
                    currentProgress2 = video.getCurrentProgress();
                }
                bVar3.p(str, currentProgress2);
                return;
            }
            if (event instanceof com.bytedance.playerkit.player.event.ActionPause) {
                com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
                com.bytedance.playerkit.player.Player player3 = com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.f.b.player();
                logUtils.d("VideoTrack", "列表页 ActionPause player state: " + (player3 != null ? java.lang.Integer.valueOf(player3.getState()) : null) + "  ");
                com.bytedance.playerkit.player.Player player4 = com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.f.b.player();
                if (player4 == null || player4.getState() != 3) {
                    return;
                }
                com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.C(com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this, null, 0, 3, null);
                return;
            }
            if (event instanceof com.bytedance.playerkit.player.event.ActionStop) {
                com.mihoyo.commlib.utils.LogUtils logUtils2 = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
                com.bytedance.playerkit.player.Player player5 = com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.f.b.player();
                logUtils2.d("VideoTrack", "列表页 ActionPause player state: " + (player5 != null ? java.lang.Integer.valueOf(player5.getState()) : null) + "  ");
                com.bytedance.playerkit.player.Player player6 = com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.f.b.player();
                if (player6 == null || player6.getState() != 3) {
                    return;
                }
                com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.C(com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this, null, 0, 3, null);
                return;
            }
            if (event instanceof com.bytedance.playerkit.player.event.ActionRelease) {
                com.mihoyo.commlib.utils.LogUtils logUtils3 = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
                com.bytedance.playerkit.player.Player player7 = com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.f.b.player();
                logUtils3.d("VideoTrack", "列表页 ActionRelease player state: " + (player7 != null ? java.lang.Integer.valueOf(player7.getState()) : null) + "  ");
                com.bytedance.playerkit.player.Player player8 = com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this.f.b.player();
                if (player8 == null || player8.getState() != 3) {
                    return;
                }
                com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.C(com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.this, null, 0, 3, null);
            }
        }
    }

    public static final class e implements kotlin.jvm.functions.Function0 {
        public static final com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.e a = new com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.e();

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final java.lang.Void invoke() {
            return null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public NewListVideoPlayerViewV3(@D60.l android.content.Context context) {
        this(context, null, 0, false, 14, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    private final void A() {
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean = this.d;
        if (localVideoInfoBean == null) {
            return;
        }
        com.mihoyo.hyperion.model.bean.common.PostCardBean postCardBean = localVideoInfoBean.getPostCardBean();
        com.mihoyo.hyperion.model.bean.post.PostInfoBean post = postCardBean != null ? postCardBean.getPost() : null;
        com.mihoyo.hyperion.instant.bean.InstantReferInfo instantReferInfo = localVideoInfoBean.getInstantReferInfo();
        if ((post != null && post.getViewType() == com.mihoyo.hyperion.model.bean.common.PostCardBean.Companion.getTYPE_VIDEO()) || (post != null && post.getViewType() == com.mihoyo.hyperion.model.bean.common.PostCardBean.Companion.getTYPE_LEVEL_SHARING())) {
            kotlin.jvm.functions.Function0<Ky.N0> function0 = this.l;
            if (function0 != null) {
                function0.invoke();
            }
            com.mihoyo.hyperion.model.bean.common.PostCardBean postCardBean2 = localVideoInfoBean.getPostCardBean();
            if (postCardBean2 != null) {
                o(this, postCardBean2, false, false, 6, null);
                return;
            }
            return;
        }
        if (instantReferInfo != null && instantReferInfo.getReferType() == com.mihoyo.hyperion.instant.bean.ReferType.POST_VIDEO) {
            kotlin.jvm.functions.Function0<Ky.N0> function02 = this.l;
            if (function02 != null) {
                function02.invoke();
            }
            m(localVideoInfoBean.getPostCardBean(), instantReferInfo);
            return;
        }
        if (localVideoInfoBean.getVideo().isTranscodeSuccess() && v()) {
            kotlin.jvm.functions.Function0<Ky.N0> function03 = this.l;
            if (function03 != null) {
                function03.invoke();
            }
            com.mihoyo.hyperion.model.bean.common.PostCardBean postCardBean3 = localVideoInfoBean.getPostCardBean();
            if (postCardBean3 != null) {
                o(this, postCardBean3, false, false, 6, null);
            }
        }
    }

    public static /* synthetic */ void C(com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3 newListVideoPlayerViewV3, java.lang.Long l, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            l = null;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        newListVideoPlayerViewV3.B(l, i);
    }

    public static final Ky.N0 I(com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3 newListVideoPlayerViewV3, boolean z, int i, com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean) {
        newListVideoPlayerViewV3.e = z;
        newListVideoPlayerViewV3.c = i;
        if (newListVideoPlayerViewV3.f.b.getDataSource() == null) {
            newListVideoPlayerViewV3.f.b.bindDataSource(as.C0515a.c(as.C0515a.a, localVideoInfoBean, as.C0515a.EnumC0085a.FEED, null, 4, null));
        } else {
            newListVideoPlayerViewV3.f.b.stopPlayback();
            newListVideoPlayerViewV3.f.b.bindDataSource(as.C0515a.c(as.C0515a.a, localVideoInfoBean, as.C0515a.EnumC0085a.FEED, null, 4, null));
        }
        newListVideoPlayerViewV3.g.m(localVideoInfoBean);
        return Ky.N0.a;
    }

    public static final Ky.N0 g(com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3 newListVideoPlayerViewV3, Zr.e eVar) {
        if (!Zr.f.a.a() && newListVideoPlayerViewV3.isAttachedToWindow()) {
            newListVideoPlayerViewV3.f.b.stopPlayback();
        }
        return Ky.N0.a;
    }

    private final androidx.appcompat.app.AppCompatActivity getActivity() {
        androidx.appcompat.app.AppCompatActivity context = getContext();
        kotlin.jvm.internal.K.n(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        return context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    private final void m(com.mihoyo.hyperion.model.bean.common.PostCardBean postCardBean, com.mihoyo.hyperion.instant.bean.InstantReferInfo instantReferInfo) {
        if (postCardBean == null) {
            zo.b.d(zo.b.a, getActivity(), instantReferInfo.getReferId(), com.mihoyo.hyperion.instant.bean.ReferType.Companion.toPostViewType(instantReferInfo.getReferType()), instantReferInfo.getReviewId(), (java.lang.String) null, (com.mihoyo.hyperion.model.bean.common.PostCardBean) null, false, (java.lang.String) null, (android.os.Bundle) null, 0, false, false, (kotlin.jvm.functions.Function1) null, false, 0, false, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 524272, (java.lang.Object) null);
            return;
        }
        com.bytedance.playerkit.player.Player player = this.f.b.player();
        if (player == null || player.getState() != 3) {
            postCardBean.setMediaSource((com.bytedance.playerkit.player.source.MediaSource) null);
            zo.b.d(zo.b.a, getActivity(), instantReferInfo.getReferId(), com.mihoyo.hyperion.instant.bean.ReferType.Companion.toPostViewType(instantReferInfo.getReferType()), instantReferInfo.getReviewId(), (java.lang.String) null, (com.mihoyo.hyperion.model.bean.common.PostCardBean) null, false, (java.lang.String) null, (android.os.Bundle) null, 0, false, false, (kotlin.jvm.functions.Function1) null, false, 0, postCardBean.getPost().isMentor(), (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 491504, (java.lang.Object) null);
        } else {
            postCardBean.setMediaSource(this.f.b.getDataSource());
            zo.b.d(zo.b.a, getActivity(), instantReferInfo.getReferId(), com.mihoyo.hyperion.instant.bean.ReferType.Companion.toPostViewType(instantReferInfo.getReferType()), instantReferInfo.getReviewId(), (java.lang.String) null, (com.mihoyo.hyperion.model.bean.common.PostCardBean) null, false, (java.lang.String) null, (android.os.Bundle) null, 0, false, false, new kotlin.jvm.functions.Function1() { // from class: Or.r
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.q(this.a, (java.lang.String) obj);
                }
            }, false, 0, postCardBean.getPost().isMentor(), (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 487408, (java.lang.Object) null);
        }
    }

    public static /* synthetic */ void o(com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3 newListVideoPlayerViewV3, com.mihoyo.hyperion.model.bean.common.PostCardBean postCardBean, boolean z, boolean z2, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        newListVideoPlayerViewV3.n(postCardBean, z, z2);
    }

    public static final Ky.N0 p(com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3 newListVideoPlayerViewV3, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "page");
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "startBeforeCallback 回调： " + str);
        if (kotlin.jvm.internal.K.g(str, "new_post_video_activity")) {
            C(newListVideoPlayerViewV3, null, 3, 1, null);
            com.bytedance.playerkit.player.playback.PlaybackController playbackController = newListVideoPlayerViewV3.j;
            if (playbackController != null) {
                playbackController.unbindPlayer();
            }
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 q(com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3 newListVideoPlayerViewV3, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "page");
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "startBeforeCallback 回调： " + str);
        if (kotlin.jvm.internal.K.g(str, "new_post_video_activity")) {
            C(newListVideoPlayerViewV3, null, 3, 1, null);
            com.bytedance.playerkit.player.playback.PlaybackController playbackController = newListVideoPlayerViewV3.j;
            if (playbackController != null) {
                playbackController.unbindPlayer();
            }
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 s(com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3 newListVideoPlayerViewV3) {
        newListVideoPlayerViewV3.A();
        return Ky.N0.a;
    }

    private final boolean v() {
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video;
        java.lang.String id;
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean = this.d;
        return (localVideoInfoBean == null || (video = localVideoInfoBean.getVideo()) == null || (id = video.getId()) == null || id.length() <= 0) ? false : true;
    }

    private final void w(java.lang.String str) {
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("ListPlayer", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x() {
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video;
        java.lang.String id;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video2;
        java.lang.String id2;
        java.lang.String postId;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video3;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video4;
        java.lang.String id3;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video5;
        java.lang.String id4;
        java.lang.String postId2;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video6;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video7;
        com.mihoyo.hyperion.model.bean.common.PostCardBean postCardBean;
        if (this.f.b.player() == null) {
            Zr.h.a.b("列表里点击listVideoLayout player为空");
            A();
            return;
        }
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean = this.d;
        com.mihoyo.hyperion.model.bean.post.PostInfoBean post = (localVideoInfoBean == null || (postCardBean = localVideoInfoBean.getPostCardBean()) == null) ? null : postCardBean.getPost();
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean2 = this.d;
        com.mihoyo.hyperion.instant.bean.InstantReferInfo instantReferInfo = localVideoInfoBean2 != null ? localVideoInfoBean2.getInstantReferInfo() : null;
        boolean z = (post != null && post.getViewType() == com.mihoyo.hyperion.model.bean.common.PostCardBean.Companion.getTYPE_VIDEO()) || (post != null && post.getViewType() == com.mihoyo.hyperion.model.bean.common.PostCardBean.Companion.getTYPE_LEVEL_SHARING()) || (instantReferInfo != null && instantReferInfo.getReferType() == com.mihoyo.hyperion.instant.bean.ReferType.POST_VIDEO);
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean3 = this.d;
        if (localVideoInfoBean3 != null && (video7 = localVideoInfoBean3.getVideo()) != null && !video7.isTranscodeSuccess() && z) {
            A();
            return;
        }
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean4 = this.d;
        if (localVideoInfoBean4 == null || (video = localVideoInfoBean4.getVideo()) == null || !video.isTranscodeSuccess()) {
            return;
        }
        if (this.e || !Zr.f.a.a()) {
            A();
            return;
        }
        java.lang.Integer mCurrentState = getMCurrentState();
        if ((mCurrentState != null && mCurrentState.intValue() == 0) || ((mCurrentState != null && mCurrentState.intValue() == 4) || (mCurrentState != null && mCurrentState.intValue() == 7))) {
            A();
            return;
        }
        long currentProgress = 0;
        if (mCurrentState != null && mCurrentState.intValue() == 5) {
            Xr.b bVar = Xr.b.a;
            com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean5 = this.d;
            if (localVideoInfoBean5 == null || (video6 = localVideoInfoBean5.getVideo()) == null || (id3 = video6.getId()) == null) {
                id3 = "";
            }
            bVar.k(id3, 0L, 1);
            com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean6 = this.d;
            java.lang.String str = (localVideoInfoBean6 == null || (postId2 = localVideoInfoBean6.getPostId()) == null) ? "" : postId2;
            com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean7 = this.d;
            nq.r.z(new nq.g0("Replay", str, "VideoControl", java.lang.Integer.valueOf(this.c), (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, (localVideoInfoBean7 == null || (video5 = localVideoInfoBean7.getVideo()) == null || (id4 = video5.getId()) == null) ? "" : id4, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3824, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
            this.f.b.startPlayback();
            return;
        }
        if (mCurrentState == null || mCurrentState.intValue() != 6) {
            if (mCurrentState != null && mCurrentState.intValue() == 3) {
                try {
                    y();
                    return;
                } catch (java.lang.Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            return;
        }
        Xr.b bVar2 = Xr.b.a;
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean8 = this.d;
        if (localVideoInfoBean8 == null || (video4 = localVideoInfoBean8.getVideo()) == null || (id = video4.getId()) == null) {
            id = "";
        }
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean9 = this.d;
        if (localVideoInfoBean9 != null && (video3 = localVideoInfoBean9.getVideo()) != null) {
            currentProgress = video3.getCurrentProgress();
        }
        bVar2.k(id, currentProgress, 1);
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean10 = this.d;
        java.lang.String str2 = (localVideoInfoBean10 == null || (postId = localVideoInfoBean10.getPostId()) == null) ? "" : postId;
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean11 = this.d;
        nq.r.z(new nq.g0("Reload", str2, "VideoControl", java.lang.Integer.valueOf(this.c), (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, (localVideoInfoBean11 == null || (video2 = localVideoInfoBean11.getVideo()) == null || (id2 = video2.getId()) == null) ? "" : id2, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3824, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
        this.f.b.startPlayback();
    }

    public final void B(@D60.m java.lang.Long l, int i) {
        java.lang.String id;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video;
        int currentProgress;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video2;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video3;
        java.lang.String postId;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video4;
        Xr.b bVar = Xr.b.a;
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean = this.d;
        java.lang.String str = "";
        if (localVideoInfoBean == null || (video4 = localVideoInfoBean.getVideo()) == null || (id = video4.getId()) == null) {
            id = "";
        }
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean2 = this.d;
        if (localVideoInfoBean2 != null && (postId = localVideoInfoBean2.getPostId()) != null) {
            str = postId;
        }
        long jLongValue = l != null ? l.longValue() : getCurrentProgress();
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean3 = this.d;
        java.util.ArrayList resolutionList = (localVideoInfoBean3 == null || (video3 = localVideoInfoBean3.getVideo()) == null) ? null : video3.getResolutionList();
        com.bytedance.playerkit.player.Player player = this.f.b.player();
        boolean zIsMute = player != null ? player.isMute() : true;
        long j = 0;
        if (l != null && l.longValue() == 100) {
            com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean4 = this.d;
            if (localVideoInfoBean4 != null && (video2 = localVideoInfoBean4.getVideo()) != null) {
                currentProgress = video2.getDuration();
                j = currentProgress;
            }
        } else {
            com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean5 = this.d;
            if (localVideoInfoBean5 != null && (video = localVideoInfoBean5.getVideo()) != null) {
                currentProgress = video.getCurrentProgress();
                j = currentProgress;
            }
        }
        bVar.i(id, str, jLongValue, i, resolutionList, 0, 1, zIsMute, j, false, 1.0f);
    }

    public final void D() {
        com.bytedance.playerkit.player.playback.PlaybackController playbackController = this.j;
        if (playbackController != null) {
            playbackController.unbindPlayer();
        }
    }

    public final void E(@D60.l com.mihoyo.hyperion.model.bean.common.PostCardBean postCardBean, @D60.l java.lang.String str, boolean z, int i, int i2, int i3, int i4, @D60.m kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(postCardBean, "data");
        kotlin.jvm.internal.K.p(str, "videoId");
        this.l = function0;
        java.util.List videoList = postCardBean.getVideoList();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : videoList) {
            if (kotlin.jvm.internal.K.g(((com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) obj).getId(), str)) {
                arrayList.add(obj);
            }
        }
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean = arrayList.isEmpty() ? new com.mihoyo.hyperion.model.bean.common.PostCardVideoBean((java.lang.String) null, (java.lang.String) null, 0, 0L, 0, (java.util.ArrayList) null, 63, (kotlin.jvm.internal.DefaultConstructorMarker) null) : (com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) arrayList.get(0);
        postCardVideoBean.setCoverScaleType(i4);
        postCardVideoBean.setCoverWidth(i2);
        postCardVideoBean.setCoverHeight(i3);
        F(new com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean(postCardVideoBean, postCardBean.getPost().getGameId(), postCardBean.getPost().getPostId(), postCardBean.getPost().getReviewId(), "POST", postCardBean.getPost().getSubject(), postCardBean.getPost().getCreatedAt(), postCardBean.getUser(), postCardBean, null, 512, null), z, i, i2, i3);
    }

    public final void F(@D60.l final com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean, final boolean z, final int i, int i2, int i3) {
        kotlin.jvm.internal.K.p(localVideoInfoBean, com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO);
        this.d = localVideoInfoBean;
        android.view.ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new android.view.ViewGroup.LayoutParams(-2, -2);
        }
        if (i2 <= 0) {
            i2 = Re.S0.a.f() - Re.P.Z(30);
        }
        layoutParams.width = i2;
        if (i3 <= 0) {
            i3 = localVideoInfoBean.getVideo().isVertical() ? (int) (layoutParams.width * 1.125d) : (layoutParams.width * 9) / 16;
        }
        layoutParams.height = i3;
        setLayoutParams(layoutParams);
        localVideoInfoBean.getVideo().refreshProgress(new kotlin.jvm.functions.Function0() { // from class: Or.u
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.I(this.a, z, i, localVideoInfoBean);
            }
        });
    }

    public final void J() {
        this.g.r();
    }

    @D60.m
    public final com.bytedance.playerkit.player.playback.PlaybackController getController() {
        return this.j;
    }

    public final long getCurrentProgress() {
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video2;
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean = this.d;
        int currentProgress = (localVideoInfoBean == null || (video2 = localVideoInfoBean.getVideo()) == null) ? 0 : video2.getCurrentProgress();
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean2 = this.d;
        float duration = (currentProgress / ((localVideoInfoBean2 == null || (video = localVideoInfoBean2.getVideo()) == null) ? 1 : video.getDuration())) * 100;
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("ListPlayer", "getCurrentProgress 通过layer拿: ， 通过videoInfo拿到的：" + duration);
        return (long) duration;
    }

    @D60.m
    public final java.lang.String getCurrentResolution() {
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video;
        java.util.ArrayList resolutionList;
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean = this.d;
        if (localVideoInfoBean == null || (video = localVideoInfoBean.getVideo()) == null || (resolutionList = video.getResolutionList()) == null) {
            return null;
        }
        return Zr.a.a.d(resolutionList).getDefinition();
    }

    @D60.m
    public final com.bytedance.playerkit.player.source.MediaSource getDataSource() {
        return this.f.b.getDataSource();
    }

    @D60.m
    public final java.lang.Integer getMCurrentState() {
        com.bytedance.playerkit.player.Player player = this.f.b.player();
        if (player != null) {
            return java.lang.Integer.valueOf(player.getState());
        }
        return null;
    }

    @D60.m
    public final kotlin.jvm.functions.Function0<Ky.N0> getMOpenPostDetailCallback() {
        return this.l;
    }

    @D60.l
    public final kotlin.jvm.functions.Function0<java.lang.String> getTrackRcmdReason() {
        return this.k;
    }

    @D60.m
    public final com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean getVideoInfo() {
        return this.d;
    }

    public final void l() {
        java.lang.String id;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video;
        Xr.b bVar = Xr.b.a;
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean = this.d;
        if (localVideoInfoBean == null || (video = localVideoInfoBean.getVideo()) == null || (id = video.getId()) == null) {
            id = "";
        }
        bVar.k(id, 0L, 0);
        this.f.b.startPlayback();
    }

    public final void n(@D60.l com.mihoyo.hyperion.model.bean.common.PostCardBean postCardBean, boolean z, boolean z2) {
        kotlin.jvm.internal.K.p(postCardBean, "post");
        java.lang.String reviewId = z ? postCardBean.getPost().getReviewId() : "";
        java.lang.String postRequestId = postCardBean.getPostRequestId();
        if (postRequestId.length() <= 0) {
            postRequestId = null;
        }
        java.lang.String str = postRequestId;
        com.bytedance.playerkit.player.Player player = this.f.b.player();
        if (player == null || player.getState() != 3) {
            zo.b.d(zo.b.a, getActivity(), postCardBean.getPost().getPostId(), postCardBean.getPost().getViewType(), reviewId, (java.lang.String) null, postCardBean, z2, (java.lang.String) null, (android.os.Bundle) null, 0, false, false, (kotlin.jvm.functions.Function1) null, false, 0, postCardBean.getPost().isMentor(), (java.lang.String) null, (java.lang.String) null, str, 229264, (java.lang.Object) null);
        } else {
            postCardBean.setMediaSource(this.f.b.getDataSource());
            zo.b.d(zo.b.a, getActivity(), postCardBean.getPost().getPostId(), postCardBean.getPost().getViewType(), reviewId, (java.lang.String) null, postCardBean, z2, (java.lang.String) null, (android.os.Bundle) null, 0, false, false, new kotlin.jvm.functions.Function1() { // from class: Or.t
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.p(this.a, (java.lang.String) obj);
                }
            }, false, 0, postCardBean.getPost().isMentor(), (java.lang.String) null, (java.lang.String) null, str, 225168, (java.lang.Object) null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        z();
        super.onDetachedFromWindow();
    }

    public final void r() {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHost = new com.bytedance.playerkit.player.playback.VideoLayerHost(getContext());
        videoLayerHost.addLayer(this.g);
        videoLayerHost.addLayer(new com.mihoyo.hyperion.video.newlayer.p(true));
        videoLayerHost.addLayer(new com.mihoyo.hyperion.video.newlayer.t());
        videoLayerHost.addLayer(new com.mihoyo.hyperion.video.newlayer.r());
        videoLayerHost.addLayer(new com.mihoyo.hyperion.video.newlayer.g());
        videoLayerHost.addLayer(new com.mihoyo.hyperion.video.newlayer.x(false, new com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.b()));
        videoLayerHost.attachToVideoView(this.f.b);
        videoLayerHost.addLayerEventListener(new com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.c());
        this.f.b.selectDisplayView(0);
        this.f.b.setDisplayMode(this.b ? 4 : 3);
        this.f.b.setPlayScene(2);
        com.bytedance.playerkit.player.playback.PlaybackController playbackController = new com.bytedance.playerkit.player.playback.PlaybackController();
        this.j = playbackController;
        playbackController.bind(this.f.b);
        com.bytedance.playerkit.player.playback.PlaybackController playbackController2 = this.j;
        if (playbackController2 != null) {
            playbackController2.addPlaybackListener(this.m);
        }
        com.bytedance.playerkit.player.playback.VideoView videoView = this.f.b;
        kotlin.jvm.internal.K.o(videoView, "listVideoLayout");
        Re.P.o0(videoView, new kotlin.jvm.functions.Function0() { // from class: Or.s
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.s(this.a);
            }
        });
    }

    public final void setController(@D60.m com.bytedance.playerkit.player.playback.PlaybackController playbackController) {
        this.j = playbackController;
    }

    public final void setDataSource(@D60.m com.bytedance.playerkit.player.source.MediaSource mediaSource) {
        this.i = mediaSource;
    }

    public final void setFromDetail(boolean z) {
        this.e = z;
    }

    public final void setMCurrentState(@D60.m java.lang.Integer num) {
        this.h = num;
    }

    public final void setMOpenPostDetailCallback(@D60.m kotlin.jvm.functions.Function0<Ky.N0> function0) {
        this.l = function0;
    }

    public final void setTrackRcmdReason(@D60.l kotlin.jvm.functions.Function0<java.lang.String> function0) {
        kotlin.jvm.internal.K.p(function0, "<set-?>");
        this.k = function0;
    }

    public final boolean t() {
        return this.e;
    }

    public final boolean u() {
        return Ny.A.B8(new java.lang.Integer[]{3, 1}, getMCurrentState());
    }

    public final void y() {
        this.f.b.pausePlayback();
    }

    public final void z() {
        this.f.b.stopPlayback();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public NewListVideoPlayerViewV3(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, false, 12, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public NewListVideoPlayerViewV3(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, false, 8, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public /* synthetic */ NewListVideoPlayerViewV3(android.content.Context context, android.util.AttributeSet attributeSet, int i, boolean z, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? false : z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public NewListVideoPlayerViewV3(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i, boolean z) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        this.b = z;
        cl.b6 b6VarA = cl.b6.a(android.view.LayoutInflater.from(context), this);
        kotlin.jvm.internal.K.o(b6VarA, "inflate(...)");
        this.f = b6VarA;
        this.g = new Or.h(z);
        this.k = com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.e.a;
        this.m = new com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.d();
        Wx.B bE = Re.P.E(com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.toObservable(Zr.e.class));
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: Or.v
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.g(this.a, (Zr.e) obj);
            }
        };
        cy.c cVarE5 = bE.E5(new fy.g() { // from class: Or.w
            public final void accept(java.lang.Object obj) {
                com.mihoyo.hyperion.video.newvideo.view.NewListVideoPlayerViewV3.h(function1, obj);
            }
        });
        kotlin.jvm.internal.K.o(cVarE5, "subscribe(...)");
        Fs.k.f(cVarE5, getActivity());
        r();
    }
}
