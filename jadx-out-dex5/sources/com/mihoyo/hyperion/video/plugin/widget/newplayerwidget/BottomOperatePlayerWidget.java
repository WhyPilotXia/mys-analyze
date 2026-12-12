package com.mihoyo.hyperion.video.plugin.widget.newplayerwidget;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nBottomOperatePlayerWidget.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomOperatePlayerWidget.kt\ncom/mihoyo/hyperion/video/plugin/widget/newplayerwidget/BottomOperatePlayerWidget\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,311:1\n1869#2,2:312\n1563#2:314\n1634#2,3:315\n1#3:318\n*S KotlinDebug\n*F\n+ 1 BottomOperatePlayerWidget.kt\ncom/mihoyo/hyperion/video/plugin/widget/newplayerwidget/BottomOperatePlayerWidget\n*L\n161#1:312,2\n244#1:314\n244#1:315,3\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class BottomOperatePlayerWidget extends androidx.constraintlayout.widget.ConstraintLayout implements com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget {
    public static final int e = 8;

    @D60.l
    public final Lr.d a;

    @D60.l
    public final kotlin.Lazy b;

    @D60.l
    public final kotlin.Lazy c;

    @D60.m
    public com.bytedance.playerkit.player.playback.VideoView d;

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public BottomOperatePlayerWidget(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static final Ky.N0 K(com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomOperatePlayerWidget bottomOperatePlayerWidget) {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        com.bytedance.playerkit.player.playback.VideoView videoView = bottomOperatePlayerWidget.d;
        if (videoView == null || videoView.getPlayScene() != 5) {
            bottomOperatePlayerWidget.W();
        } else {
            com.bytedance.playerkit.player.playback.VideoView videoView2 = bottomOperatePlayerWidget.d;
            if (videoView2 != null && (videoLayerHostLayerHost = videoView2.layerHost()) != null) {
                videoLayerHostLayerHost.notifyLayerEvent(new Vr.y());
            }
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 L(com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomOperatePlayerWidget bottomOperatePlayerWidget) {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        com.bytedance.playerkit.player.playback.VideoView videoView = bottomOperatePlayerWidget.d;
        if (videoView == null || videoView.getPlayScene() != 6) {
            com.bytedance.playerkit.player.playback.VideoView videoView2 = bottomOperatePlayerWidget.d;
            if (videoView2 != null && (videoLayerHostLayerHost = videoView2.layerHost()) != null) {
                videoLayerHostLayerHost.notifyLayerEvent(new Vr.x());
            }
        } else {
            bottomOperatePlayerWidget.U();
        }
        return Ky.N0.a;
    }

    public static final void N(com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomOperatePlayerWidget bottomOperatePlayerWidget, bs.m mVar) {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        com.bytedance.playerkit.player.Player player;
        kotlin.jvm.internal.K.p(mVar, "it");
        com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
        Zr.f fVar = Zr.f.a;
        logUtils.d(Zr.h.b, "BottomOperatePlayerWidget generateSpeedOptionItemModel 点击后： currentSpeed: " + fVar.h() + ", 选择的速度：" + mVar.a());
        if (!kotlin.jvm.internal.K.g(mVar.a(), java.lang.Float.valueOf(fVar.h()))) {
            java.lang.Object objA = mVar.a();
            kotlin.jvm.internal.K.n(objA, "null cannot be cast to non-null type kotlin.Float");
            fVar.o(((java.lang.Float) objA).floatValue());
            com.bytedance.playerkit.player.playback.VideoView videoView = bottomOperatePlayerWidget.d;
            if (videoView != null && (player = videoView.player()) != null) {
                player.setSpeed(((java.lang.Number) mVar.a()).floatValue());
            }
            com.bytedance.playerkit.player.playback.VideoView videoView2 = bottomOperatePlayerWidget.d;
            if (videoView2 != null && (videoLayerHostLayerHost = videoView2.layerHost()) != null) {
                videoLayerHostLayerHost.notifyLayerEvent(new Vr.z(java.lang.String.valueOf(((java.lang.Number) mVar.a()).floatValue())));
            }
        }
        java.lang.Object objA2 = mVar.a();
        kotlin.jvm.internal.K.n(objA2, "null cannot be cast to non-null type kotlin.Float");
        bottomOperatePlayerWidget.Y(((java.lang.Float) objA2).floatValue());
        bottomOperatePlayerWidget.getMLandSpeedDialog().dismiss();
    }

    public static final com.mihoyo.hyperion.video.view.LandOptionSelectDialog O(android.content.Context context) {
        return new com.mihoyo.hyperion.video.view.LandOptionSelectDialog(context, new kotlin.jvm.functions.Function0() { // from class: Vr.a
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomOperatePlayerWidget.P();
            }
        });
    }

    public static final Ky.N0 P() {
        return Ky.N0.a;
    }

    public static final com.mihoyo.hyperion.video.view.LandOptionSelectDialog Q(android.content.Context context) {
        return new com.mihoyo.hyperion.video.view.LandOptionSelectDialog(context, new kotlin.jvm.functions.Function0() { // from class: Vr.g
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomOperatePlayerWidget.R();
            }
        });
    }

    public static final Ky.N0 R() {
        return Ky.N0.a;
    }

    public static final Ky.N0 T(com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomOperatePlayerWidget bottomOperatePlayerWidget, com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean, com.bytedance.playerkit.player.Player player) {
        com.bytedance.playerkit.player.source.Track track;
        com.bytedance.playerkit.player.source.MediaSource dataSource;
        java.util.List tracks;
        java.lang.Object next;
        bottomOperatePlayerWidget.X(resolutionBean);
        if (player.isReleased() || player.isError()) {
            Zr.a.C0083a c0083a = Zr.a.a;
            com.mihoyo.hyperion.model.bean.common.PostCardVideoBean videoInfo = bottomOperatePlayerWidget.getVideoInfo();
            kotlin.jvm.internal.K.m(videoInfo);
            com.bytedance.playerkit.player.source.MediaSource mediaSourceA = c0083a.a(videoInfo);
            com.bytedance.playerkit.player.playback.VideoView videoView = bottomOperatePlayerWidget.d;
            if (videoView != null) {
                videoView.bindDataSource(mediaSourceA);
            }
            com.bytedance.playerkit.player.playback.VideoView videoView2 = bottomOperatePlayerWidget.d;
            if (videoView2 != null) {
                videoView2.startPlayback();
            }
        } else if (player.isCompleted()) {
            com.bytedance.playerkit.player.playback.VideoView videoView3 = bottomOperatePlayerWidget.d;
            if (videoView3 != null) {
                videoView3.stopPlayback();
            }
            com.bytedance.playerkit.player.playback.VideoView videoView4 = bottomOperatePlayerWidget.d;
            if (videoView4 != null) {
                videoView4.startPlayback();
            }
        } else {
            com.bytedance.playerkit.player.playback.VideoView videoView5 = bottomOperatePlayerWidget.d;
            if (videoView5 == null || (dataSource = videoView5.getDataSource()) == null || (tracks = dataSource.getTracks()) == null) {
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
                Zr.a.C0083a c0083a2 = Zr.a.a;
                com.mihoyo.hyperion.model.bean.common.PostCardVideoBean videoInfo2 = bottomOperatePlayerWidget.getVideoInfo();
                kotlin.jvm.internal.K.m(videoInfo2);
                com.bytedance.playerkit.player.source.MediaSource mediaSourceA2 = c0083a2.a(videoInfo2);
                Zr.h.a.b("BottomOperatePlayerWidget onResolutionChanged 这里selectTrack为空了！！");
                com.bytedance.playerkit.player.playback.VideoView videoView6 = bottomOperatePlayerWidget.d;
                if (videoView6 != null) {
                    videoView6.bindDataSource(mediaSourceA2);
                }
                com.bytedance.playerkit.player.playback.VideoView videoView7 = bottomOperatePlayerWidget.d;
                if (videoView7 != null) {
                    videoView7.startPlayback();
                }
            } else {
                com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
                com.bytedance.playerkit.player.source.Quality quality2 = track.getQuality();
                logUtils.d("BottomOperatePlayerWidget onResolutionChanged selectTrack: " + (quality2 != null ? quality2.getQualityDesc() : null));
                player.selectTrack(1, track);
            }
        }
        return Ky.N0.a;
    }

    public static final void V(com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean, com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomOperatePlayerWidget bottomOperatePlayerWidget, bs.m mVar) {
        kotlin.jvm.internal.K.p(mVar, "selectedResolution");
        java.lang.String definition = resolutionBean.getDefinition();
        java.lang.Object objA = mVar.a();
        kotlin.jvm.internal.K.n(objA, "null cannot be cast to non-null type com.mihoyo.hyperion.video.bean.ResolutionBean");
        if (!kotlin.jvm.internal.K.g(definition, ((com.mihoyo.hyperion.video.bean.ResolutionBean) objA).getDefinition())) {
            bottomOperatePlayerWidget.S((com.mihoyo.hyperion.video.bean.ResolutionBean) mVar.a());
        }
        bottomOperatePlayerWidget.getMLandReSolutionDialog().dismiss();
    }

    private final com.mihoyo.hyperion.video.view.LandOptionSelectDialog getMLandReSolutionDialog() {
        return (com.mihoyo.hyperion.video.view.LandOptionSelectDialog) this.c.getValue();
    }

    private final com.mihoyo.hyperion.video.view.LandOptionSelectDialog getMLandSpeedDialog() {
        return (com.mihoyo.hyperion.video.view.LandOptionSelectDialog) this.b.getValue();
    }

    public final bs.m M(java.lang.String str, float f) {
        com.bytedance.playerkit.player.source.MediaSource dataSource;
        com.bytedance.playerkit.player.playback.VideoView videoView = this.d;
        if (videoView != null && (dataSource = videoView.getDataSource()) != null) {
        }
        com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
        Zr.f fVar = Zr.f.a;
        logUtils.d(Zr.h.b, "BottomOperatePlayerWidget generateSpeedOptionItemModel currentSpeed: " + fVar.h());
        return new bs.m(str, fVar.h() == f, java.lang.Float.valueOf(f), new bs.l() { // from class: Vr.f
            @Override // bs.l
            public final void a(bs.m mVar) {
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomOperatePlayerWidget.N(this.a, mVar);
            }
        });
    }

    public final void S(final com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean) {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        Zr.f.a.k(resolutionBean.getDefinition());
        if (getVideoInfo() == null) {
            return;
        }
        com.bytedance.playerkit.player.playback.VideoView videoView = this.d;
        if (videoView != null && (videoLayerHostLayerHost = videoView.layerHost()) != null) {
            videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.ResolutionChangeAction(resolutionBean));
        }
        com.bytedance.playerkit.player.playback.VideoView videoView2 = this.d;
        final com.bytedance.playerkit.player.Player player = videoView2 != null ? videoView2.player() : null;
        if (player == null || player.isIDLE()) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "player null or isIDLE return");
            return;
        }
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean videoInfo = getVideoInfo();
        if (videoInfo != null) {
            videoInfo.refreshProgress(new kotlin.jvm.functions.Function0() { // from class: Vr.h
                public final java.lang.Object invoke() {
                    return com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomOperatePlayerWidget.T(this.a, resolutionBean, player);
                }
            });
        }
    }

    public final void U() {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        com.bytedance.playerkit.player.source.MediaSource dataSource;
        com.bytedance.playerkit.player.playback.VideoView videoView = this.d;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean = (videoView == null || (dataSource = videoView.getDataSource()) == null) ? null : (com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) dataSource.getExtra(com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean.class);
        if (postCardVideoBean == null) {
            Zr.h.a.b("BottomOperatePlayerWidget showLandResolutionDialog videoInfo为空了！！");
            return;
        }
        java.util.ArrayList<com.mihoyo.hyperion.video.bean.ResolutionBean> resolutionList = postCardVideoBean.getResolutionList();
        final com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBeanD = Zr.a.a.d(resolutionList);
        java.util.ArrayList arrayList = new java.util.ArrayList(Ny.I.b0(resolutionList, 10));
        for (com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean : resolutionList) {
            arrayList.add(new bs.m(resolutionBean.getLabel(), kotlin.jvm.internal.K.g(resolutionBean.getDefinition(), resolutionBeanD.getDefinition()), resolutionBean, new bs.l() { // from class: Vr.i
                @Override // bs.l
                public final void a(bs.m mVar) {
                    com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomOperatePlayerWidget.V(resolutionBeanD, this, mVar);
                }
            }));
        }
        getMLandReSolutionDialog().l(arrayList);
        getMLandReSolutionDialog().show();
        com.bytedance.playerkit.player.playback.VideoView videoView2 = this.d;
        if (videoView2 == null || (videoLayerHostLayerHost = videoView2.layerHost()) == null) {
            return;
        }
        videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.HideAction());
    }

    public final void W() {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        java.util.ArrayList<java.lang.Float> arrayListE = Zr.f.a.e();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<T> it = arrayListE.iterator();
        while (it.hasNext()) {
            float fFloatValue = ((java.lang.Number) it.next()).floatValue();
            arrayList.add(M(fFloatValue + "X", fFloatValue));
        }
        getMLandSpeedDialog().l(arrayList);
        getMLandSpeedDialog().show();
        com.bytedance.playerkit.player.playback.VideoView videoView = this.d;
        if (videoView == null || (videoLayerHostLayerHost = videoView.layerHost()) == null) {
            return;
        }
        videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.HideAction());
    }

    public final void X(com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean) {
        this.a.b.setText(resolutionBean.getLabel());
    }

    public final void Y(float f) {
        if (f == 1.0f) {
            this.a.e.setText("倍速");
            return;
        }
        this.a.e.setText(f + "X");
    }

    public final void Z(long j, long j2) {
        android.widget.TextView textView = this.a.f;
        Zr.j jVar = Zr.j.a;
        textView.setText(jVar.a(j) + K50.c.r + jVar.a(j2));
    }

    @D60.m
    public final com.mihoyo.hyperion.model.bean.common.PostCardVideoBean getVideoInfo() {
        com.bytedance.playerkit.player.source.MediaSource dataSource;
        com.bytedance.playerkit.player.playback.VideoView videoView = this.d;
        if (videoView == null || (dataSource = videoView.getDataSource()) == null) {
            return null;
        }
        return (com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) dataSource.getExtra(com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean.class);
    }

    public void onBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onBindVideoView(this, videoView);
    }

    public void onReceiveEvent(@D60.m com.bytedance.playerkit.utils.event.Event event) {
        com.bytedance.playerkit.player.source.MediaSource dataSource;
        long duration;
        if (event == null) {
            return;
        }
        if (event instanceof com.bytedance.playerkit.player.event.InfoProgressUpdate) {
            com.bytedance.playerkit.player.event.InfoProgressUpdate infoProgressUpdate = (com.bytedance.playerkit.player.event.InfoProgressUpdate) event;
            long j = infoProgressUpdate.duration;
            if (j > 0) {
                Z(infoProgressUpdate.currentPosition, j);
                return;
            }
            return;
        }
        if (event instanceof com.bytedance.playerkit.player.event.StateCompleted) {
            com.bytedance.playerkit.player.playback.VideoView videoView = this.d;
            duration = videoView != null ? videoView.getDuration() : 0L;
            Z(duration, duration);
            getMLandReSolutionDialog().dismiss();
            getMLandSpeedDialog().dismiss();
            return;
        }
        if (event instanceof com.bytedance.playerkit.player.event.StatePreparing) {
            com.bytedance.playerkit.player.playback.VideoView videoView2 = this.d;
            duration = videoView2 != null ? videoView2.getDuration() : 0L;
            if (duration > java.util.concurrent.TimeUnit.HOURS.toMillis(1L)) {
                this.a.f.setText("00:00:00/" + Zr.j.a.a(duration));
                return;
            }
            this.a.f.setText("00:00/" + Zr.j.a.a(duration));
            return;
        }
        if (event instanceof com.bytedance.playerkit.player.event.StatePrepared) {
            com.bytedance.playerkit.player.playback.VideoView videoView3 = this.d;
            com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean = (videoView3 == null || (dataSource = videoView3.getDataSource()) == null) ? null : (com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) dataSource.getExtra(com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean.class);
            if (postCardVideoBean == null || postCardVideoBean.getDuration() <= 0) {
                return;
            }
            Z(postCardVideoBean.getCurrentProgress(), postCardVideoBean.getDuration());
            return;
        }
        if (event instanceof com.bytedance.playerkit.player.event.ActionSetSpeed) {
            Y(((com.bytedance.playerkit.player.event.ActionSetSpeed) event).speed);
            return;
        }
        if (event instanceof com.bytedance.playerkit.player.event.LayerEvent) {
            com.bytedance.playerkit.player.event.LayerEventData eventData = ((com.bytedance.playerkit.player.event.LayerEvent) event).getEventData();
            if (eventData instanceof com.mihoyo.hyperion.video.bean.GestureProgressAction) {
                com.mihoyo.hyperion.video.bean.GestureProgressAction gestureProgressAction = (com.mihoyo.hyperion.video.bean.GestureProgressAction) eventData;
                Z(gestureProgressAction.getCurrentTime(), gestureProgressAction.getTotalTime());
            } else if (eventData instanceof com.mihoyo.hyperion.video.bean.ResolutionChangeAction) {
                X(((com.mihoyo.hyperion.video.bean.ResolutionChangeAction) eventData).getResolutionBean());
            }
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
        Y(Zr.f.a.h());
        Zr.a.C0083a c0083a = Zr.a.a;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean videoInfo = getVideoInfo();
        X(c0083a.d(videoInfo != null ? videoInfo.getResolutionList() : null));
    }

    public void onVideoViewDetachedFromWindow(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewDetachedFromWindow(this, videoView);
    }

    public void onVideoViewPlaySceneChanged(int i, int i2) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewPlaySceneChanged(this, i, i2);
        Y(Zr.f.a.h());
        Zr.a.C0083a c0083a = Zr.a.a;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean videoInfo = getVideoInfo();
        X(c0083a.d(videoInfo != null ? videoInfo.getResolutionList() : null));
    }

    public void onViewCreated(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView, @D60.m com.bytedance.playerkit.player.playback.VideoLayer videoLayer) {
        this.d = videoView;
    }

    public /* synthetic */ BottomOperatePlayerWidget(android.content.Context context, android.util.AttributeSet attributeSet, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @kz.j
    public BottomOperatePlayerWidget(@D60.l final android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        Lr.d dVarA = Lr.d.a(android.view.LayoutInflater.from(context), this);
        kotlin.jvm.internal.K.o(dVarA, "inflate(...)");
        this.a = dVarA;
        this.b = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: Vr.b
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomOperatePlayerWidget.Q(context);
            }
        });
        this.c = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: Vr.c
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomOperatePlayerWidget.O(context);
            }
        });
        android.widget.TextView textView = dVarA.e;
        kotlin.jvm.internal.K.o(textView, "tvSpeed");
        Re.P.o0(textView, new kotlin.jvm.functions.Function0() { // from class: Vr.d
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomOperatePlayerWidget.K(this.a);
            }
        });
        android.widget.TextView textView2 = dVarA.b;
        kotlin.jvm.internal.K.o(textView2, "btnSelectResolution");
        Re.P.o0(textView2, new kotlin.jvm.functions.Function0() { // from class: Vr.e
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomOperatePlayerWidget.L(this.a);
            }
        });
    }
}
