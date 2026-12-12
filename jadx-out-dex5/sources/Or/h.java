package Or;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nListVideoLayerV3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListVideoLayerV3.kt\ncom/mihoyo/hyperion/video/newvideo/view/ListVideoLayerV3\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 RxBus.kt\ncom/mihoyo/commlib/rx/bus/RxBus\n*L\n1#1,392:1\n256#2,2:393\n256#2,2:395\n256#2,2:397\n256#2,2:399\n256#2,2:401\n256#2,2:403\n256#2,2:405\n256#2,2:407\n256#2,2:409\n256#2,2:411\n256#2,2:413\n256#2,2:415\n256#2,2:417\n256#2,2:419\n256#2,2:422\n256#2,2:424\n256#2,2:426\n256#2,2:428\n256#2,2:430\n256#2,2:432\n256#2,2:434\n256#2,2:436\n256#2,2:438\n256#2,2:440\n256#2,2:442\n256#2,2:444\n256#2,2:446\n256#2,2:448\n256#2,2:450\n256#2,2:452\n256#2,2:454\n256#2,2:456\n256#2,2:458\n256#2,2:460\n256#2,2:462\n256#2,2:464\n256#2,2:466\n256#2,2:468\n256#2,2:470\n256#2,2:472\n256#2,2:474\n256#2,2:476\n256#2,2:478\n256#2,2:480\n256#2,2:482\n256#2,2:484\n256#2,2:486\n256#2,2:488\n256#2,2:490\n256#2,2:492\n256#2,2:494\n256#2,2:496\n256#2,2:498\n256#2,2:500\n256#2,2:502\n256#2,2:504\n256#2,2:506\n24#3:421\n*S KotlinDebug\n*F\n+ 1 ListVideoLayerV3.kt\ncom/mihoyo/hyperion/video/newvideo/view/ListVideoLayerV3\n*L\n95#1:393,2\n97#1:395,2\n98#1:397,2\n99#1:399,2\n100#1:401,2\n101#1:403,2\n102#1:405,2\n108#1:407,2\n109#1:409,2\n111#1:411,2\n112#1:413,2\n113#1:415,2\n114#1:417,2\n121#1:419,2\n213#1:422,2\n221#1:424,2\n252#1:426,2\n253#1:428,2\n254#1:430,2\n255#1:432,2\n256#1:434,2\n257#1:436,2\n261#1:438,2\n262#1:440,2\n263#1:442,2\n264#1:444,2\n265#1:446,2\n270#1:448,2\n271#1:450,2\n272#1:452,2\n273#1:454,2\n274#1:456,2\n275#1:458,2\n282#1:460,2\n283#1:462,2\n284#1:464,2\n285#1:466,2\n286#1:468,2\n287#1:470,2\n292#1:472,2\n294#1:474,2\n295#1:476,2\n296#1:478,2\n300#1:480,2\n301#1:482,2\n311#1:484,2\n312#1:486,2\n313#1:488,2\n314#1:490,2\n315#1:492,2\n316#1:494,2\n322#1:496,2\n323#1:498,2\n324#1:500,2\n325#1:502,2\n326#1:504,2\n327#1:506,2\n158#1:421\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class h extends com.bytedance.playerkit.player.playback.VideoLayer {
    public static final int n = 8;
    public final boolean a;

    @D60.m
    public com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomProgressBarPlayerWidget b;

    @D60.m
    public com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.PlayStateUiWidgetV3 c;

    @D60.m
    public com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.MutePlayerWidget d;

    @D60.m
    public com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidgetV3 e;

    @D60.m
    public com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.CoverPlayerWidget f;

    @D60.m
    public com.mihoyo.hyperion.video.newvideo.widget.NewPlayCompleteUserInfoPlayerWidget g;

    @D60.m
    public android.widget.FrameLayout h;

    @D60.m
    public com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.LoadingPlayerWidget i;

    @D60.m
    public com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.TranscodeTipPlayerWidget j;

    @D60.m
    public android.widget.FrameLayout k;

    @D60.m
    public com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean l;

    @D60.m
    public cy.c m;

    public h() {
        this(false, 1, null);
    }

    private final void d(boolean z) {
        try {
            android.view.View view = ((com.bytedance.playerkit.player.playback.VideoLayer) this).mLayerView;
            if (view != null && (view.getContext() instanceof android.app.Activity)) {
                android.content.Context context = view.getContext();
                kotlin.jvm.internal.K.n(context, "null cannot be cast to non-null type android.app.Activity");
                android.app.Activity activity = (android.app.Activity) context;
                if (z) {
                    activity.getWindow().addFlags(128);
                } else {
                    activity.getWindow().clearFlags(128);
                }
            }
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    private final void h() {
        android.content.Context context;
        if (this.g != null || this.a || (context = context()) == null) {
            return;
        }
        com.mihoyo.hyperion.video.newvideo.widget.NewPlayCompleteUserInfoPlayerWidget newPlayCompleteUserInfoPlayerWidget = new com.mihoyo.hyperion.video.newvideo.widget.NewPlayCompleteUserInfoPlayerWidget(context, null, 2, null);
        newPlayCompleteUserInfoPlayerWidget.onViewCreated(videoView(), this);
        this.g = newPlayCompleteUserInfoPlayerWidget;
        android.widget.FrameLayout frameLayout = this.h;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        android.widget.FrameLayout frameLayout2 = this.h;
        if (frameLayout2 != null) {
            frameLayout2.addView(this.g, new android.widget.FrameLayout.LayoutParams(-1, -1));
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.TranscodeTipPlayerWidget] */
    private final void i() {
        android.content.Context context;
        if (this.j != null || (context = context()) == null) {
            return;
        }
        ?? transcodeTipPlayerWidget = new com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.TranscodeTipPlayerWidget(context, null, 2, null);
        transcodeTipPlayerWidget.setBackgroundResource(al.f1.f.En);
        transcodeTipPlayerWidget.onViewCreated(videoView(), this);
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean = this.l;
        onVideoViewBindDataSource(localVideoInfoBean != null ? localVideoInfoBean.getMediaSource() : null);
        this.j = transcodeTipPlayerWidget;
        android.widget.FrameLayout frameLayout = this.k;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        android.widget.FrameLayout frameLayout2 = this.k;
        if (frameLayout2 != null) {
            frameLayout2.addView((android.view.View) this.j, new android.widget.FrameLayout.LayoutParams(-1, -1));
        }
    }

    public static final Ky.N0 k(Or.h hVar, com.mihoyo.hyperion.model.event.FollowStateChange followStateChange) {
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean;
        com.mihoyo.hyperion.user.entities.CommonUserInfo user;
        com.mihoyo.hyperion.user.entities.CommonUserInfo user2;
        java.lang.String id = followStateChange.getId();
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean2 = hVar.l;
        if (kotlin.jvm.internal.K.g(id, (localVideoInfoBean2 == null || (user2 = localVideoInfoBean2.getUser()) == null) ? null : user2.getUid()) && (localVideoInfoBean = hVar.l) != null && (user = localVideoInfoBean.getUser()) != null) {
            user.setFollowing(followStateChange.isFollow());
        }
        return Ky.N0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    private final void o(com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean) {
        i();
        com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.LoadingPlayerWidget loadingPlayerWidget = this.i;
        if (loadingPlayerWidget != null) {
            loadingPlayerWidget.C();
        }
        android.widget.FrameLayout frameLayout = this.h;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomProgressBarPlayerWidget bottomProgressBarPlayerWidget = this.b;
        if (bottomProgressBarPlayerWidget != null) {
            bottomProgressBarPlayerWidget.setVisibility(8);
        }
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("ListVideoLayerV3", "isTranscodeSuccess");
        com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageView = this.f;
        if (miHoYoImageView != null) {
            miHoYoImageView.setVisibility(0);
        }
        com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidgetV3 remainDurationPlayerWidgetV3 = this.e;
        if (remainDurationPlayerWidgetV3 != null) {
            remainDurationPlayerWidgetV3.setVisibility(0);
        }
        com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.MutePlayerWidget mutePlayerWidget = this.d;
        if (mutePlayerWidget != null) {
            mutePlayerWidget.setVisibility(8);
        }
        androidx.constraintlayout.widget.ConstraintLayout constraintLayout = this.c;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        androidx.constraintlayout.widget.ConstraintLayout constraintLayout2 = this.j;
        if (constraintLayout2 != null) {
            constraintLayout2.setEnabled(false);
        }
        androidx.constraintlayout.widget.ConstraintLayout constraintLayout3 = this.j;
        if (constraintLayout3 != null) {
            constraintLayout3.setOnTouchListener(new android.view.View.OnTouchListener() { // from class: Or.g
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
                    return Or.h.p(view, motionEvent);
                }
            });
        }
        android.widget.FrameLayout frameLayout2 = this.k;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.TranscodeTipPlayerWidget transcodeTipPlayerWidget = this.j;
        if (transcodeTipPlayerWidget != null) {
            transcodeTipPlayerWidget.D(postCardVideoBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(android.view.View view, android.view.MotionEvent motionEvent) {
        return false;
    }

    private final void q(int i) {
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video;
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean = this.l;
        if (localVideoInfoBean == null || (video = localVideoInfoBean.getVideo()) == null) {
            return;
        }
        video.updateDbState(as.C0516b.a.a(i));
    }

    @D60.l
    public android.view.View createView(@D60.l android.view.ViewGroup viewGroup) {
        kotlin.jvm.internal.K.p(viewGroup, "parent");
        android.view.View viewInflate = android.view.LayoutInflater.from(viewGroup.getContext()).inflate(al.f1.m.oe, viewGroup, false);
        this.b = (com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomProgressBarPlayerWidget) viewInflate.findViewById(al.f1.j.x00);
        this.c = (com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.PlayStateUiWidgetV3) viewInflate.findViewById(al.f1.j.YW);
        this.d = (com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.MutePlayerWidget) viewInflate.findViewById(al.f1.j.JS);
        this.e = (com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidgetV3) viewInflate.findViewById(al.f1.j.si);
        com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.CoverPlayerWidget coverPlayerWidget = (com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.CoverPlayerWidget) viewInflate.findViewById(al.f1.j.hf);
        this.f = coverPlayerWidget;
        if (coverPlayerWidget != null) {
            coverPlayerWidget.setNewVideoStyleV2(this.a);
        }
        this.i = (com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.LoadingPlayerWidget) viewInflate.findViewById(al.f1.j.KB);
        this.h = (android.widget.FrameLayout) viewInflate.findViewById(al.f1.j.OW);
        this.k = (android.widget.FrameLayout) viewInflate.findViewById(al.f1.j.Tf0);
        kotlin.jvm.internal.K.m(viewInflate);
        return viewInflate;
    }

    public final long e() {
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video2;
        if (videoView() == null) {
            Zr.h.a.b("PlayerListLayer getCurrentProgress parentVideoView为空");
        }
        com.bytedance.playerkit.player.playback.VideoView videoView = videoView();
        if ((videoView != null ? videoView.player() : null) == null) {
            Zr.h.a.b("PlayerListLayer getCurrentProgress player为空");
        }
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean = this.l;
        int currentProgress = (localVideoInfoBean == null || (video2 = localVideoInfoBean.getVideo()) == null) ? 0 : video2.getCurrentProgress();
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean2 = this.l;
        return (long) ((currentProgress / ((localVideoInfoBean2 == null || (video = localVideoInfoBean2.getVideo()) == null) ? 1 : video.getDuration())) * 100);
    }

    @D60.m
    public final cy.c f() {
        return this.m;
    }

    @D60.m
    public final com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean g() {
        return this.l;
    }

    public final boolean j() {
        return this.a;
    }

    public final void m(@D60.l com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean) {
        kotlin.jvm.internal.K.p(localVideoInfoBean, com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO);
        this.l = localVideoInfoBean;
    }

    public final void n(@D60.m cy.c cVar) {
        this.m = cVar;
    }

    public void onEvent(@D60.m com.bytedance.playerkit.utils.event.Event event) {
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video2;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video3;
        com.bytedance.playerkit.player.playback.VideoView videoView;
        com.bytedance.playerkit.player.Player player;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video4;
        com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.LoadingPlayerWidget loadingPlayerWidget;
        super.onEvent(event);
        if (event == null) {
        }
        int iCode = event.code();
        if (iCode != 2001 && iCode != 2002) {
            if (iCode == 3004) {
                android.widget.FrameLayout frameLayout = this.h;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomProgressBarPlayerWidget bottomProgressBarPlayerWidget = this.b;
                if (bottomProgressBarPlayerWidget != null) {
                    bottomProgressBarPlayerWidget.setVisibility(0);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidgetV3 remainDurationPlayerWidgetV3 = this.e;
                if (remainDurationPlayerWidgetV3 != null) {
                    remainDurationPlayerWidgetV3.setVisibility(0);
                }
                com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageView = this.f;
                if (miHoYoImageView != null) {
                    miHoYoImageView.setVisibility(8);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.MutePlayerWidget mutePlayerWidget = this.d;
                if (mutePlayerWidget != null) {
                    mutePlayerWidget.setVisibility(0);
                }
                androidx.constraintlayout.widget.ConstraintLayout constraintLayout = this.c;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(8);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.LoadingPlayerWidget loadingPlayerWidget2 = this.i;
                if (loadingPlayerWidget2 != null) {
                    loadingPlayerWidget2.C();
                    return;
                }
                return;
            }
            if (iCode == 3012) {
                com.bytedance.playerkit.player.event.InfoProgressUpdate infoProgressUpdate = (com.bytedance.playerkit.player.event.InfoProgressUpdate) event;
                com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean = this.l;
                if (localVideoInfoBean == null || (video4 = localVideoInfoBean.getVideo()) == null) {
                    return;
                }
                video4.updateDbProgress(infoProgressUpdate.currentPosition);
                return;
            }
            if (iCode == 3007) {
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.LoadingPlayerWidget loadingPlayerWidget3 = this.i;
                if (loadingPlayerWidget3 != null) {
                    com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.LoadingPlayerWidget.G(loadingPlayerWidget3, false, 1, null);
                    return;
                }
                return;
            }
            if (iCode == 3008) {
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.LoadingPlayerWidget loadingPlayerWidget4 = this.i;
                if (loadingPlayerWidget4 != null) {
                    loadingPlayerWidget4.C();
                    return;
                }
                return;
            }
            if (iCode != 20001) {
                if (iCode != 20002) {
                    switch (iCode) {
                    }
                }
                com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageView2 = this.f;
                if (miHoYoImageView2 != null) {
                    miHoYoImageView2.setVisibility(0);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.CoverPlayerWidget coverPlayerWidget = this.f;
                if (coverPlayerWidget != null) {
                    coverPlayerWidget.u();
                    return;
                }
                return;
            }
            com.bytedance.playerkit.player.Player player2 = player();
            if (player2 != null && !player2.isBuffering() && (loadingPlayerWidget = this.i) != null) {
                loadingPlayerWidget.C();
            }
            com.bytedance.playerkit.player.Player player3 = player();
            if (player3 == null || !player3.isInPlaybackState()) {
                return;
            }
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("CoverPlayerWidget", "BIND_PLAYER isInPlaybackState isVisible = true ");
            com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageView3 = this.f;
            if (miHoYoImageView3 != null) {
                miHoYoImageView3.setVisibility(8);
                return;
            }
            return;
        }
        int iCode2 = event.code();
        q(iCode2);
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean2 = this.l;
        if (localVideoInfoBean2 == null || (video2 = localVideoInfoBean2.getVideo()) == null || !video2.isTranscodeSuccess()) {
            com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean3 = this.l;
            if (localVideoInfoBean3 == null || (video = localVideoInfoBean3.getVideo()) == null) {
                return;
            }
            o(video);
            return;
        }
        d(iCode2 == 3 || iCode2 == 1 || !((videoView = videoView()) == null || (player = videoView.player()) == null || !player.isBuffering()));
        switch (iCode2) {
            case 2001:
            case 2006:
            case 2007:
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.LoadingPlayerWidget loadingPlayerWidget5 = this.i;
                if (loadingPlayerWidget5 != null) {
                    loadingPlayerWidget5.C();
                }
                android.widget.FrameLayout frameLayout2 = this.h;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomProgressBarPlayerWidget bottomProgressBarPlayerWidget2 = this.b;
                if (bottomProgressBarPlayerWidget2 != null) {
                    bottomProgressBarPlayerWidget2.setVisibility(8);
                }
                com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageView4 = this.f;
                if (miHoYoImageView4 != null) {
                    miHoYoImageView4.setVisibility(0);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidgetV3 remainDurationPlayerWidgetV32 = this.e;
                if (remainDurationPlayerWidgetV32 != null) {
                    remainDurationPlayerWidgetV32.setVisibility(8);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.MutePlayerWidget mutePlayerWidget2 = this.d;
                if (mutePlayerWidget2 != null) {
                    mutePlayerWidget2.setVisibility(8);
                }
                androidx.constraintlayout.widget.ConstraintLayout constraintLayout2 = this.c;
                if (constraintLayout2 != null) {
                    constraintLayout2.setVisibility(0);
                    break;
                }
                break;
            case 2002:
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.LoadingPlayerWidget loadingPlayerWidget6 = this.i;
                if (loadingPlayerWidget6 != null) {
                    com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.LoadingPlayerWidget.G(loadingPlayerWidget6, false, 1, null);
                }
                android.widget.FrameLayout frameLayout3 = this.h;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(8);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomProgressBarPlayerWidget bottomProgressBarPlayerWidget3 = this.b;
                if (bottomProgressBarPlayerWidget3 != null) {
                    bottomProgressBarPlayerWidget3.setVisibility(8);
                }
                com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageView5 = this.f;
                if (miHoYoImageView5 != null) {
                    miHoYoImageView5.setVisibility(0);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidgetV3 remainDurationPlayerWidgetV33 = this.e;
                if (remainDurationPlayerWidgetV33 != null) {
                    remainDurationPlayerWidgetV33.setVisibility(0);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.MutePlayerWidget mutePlayerWidget3 = this.d;
                if (mutePlayerWidget3 != null) {
                    mutePlayerWidget3.setVisibility(8);
                }
                androidx.constraintlayout.widget.ConstraintLayout constraintLayout3 = this.c;
                if (constraintLayout3 != null) {
                    constraintLayout3.setVisibility(8);
                    break;
                }
                break;
            case 2004:
                android.widget.FrameLayout frameLayout4 = this.h;
                if (frameLayout4 != null) {
                    frameLayout4.setVisibility(8);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomProgressBarPlayerWidget bottomProgressBarPlayerWidget4 = this.b;
                if (bottomProgressBarPlayerWidget4 != null) {
                    bottomProgressBarPlayerWidget4.setVisibility(0);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidgetV3 remainDurationPlayerWidgetV34 = this.e;
                if (remainDurationPlayerWidgetV34 != null) {
                    remainDurationPlayerWidgetV34.setVisibility(0);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.MutePlayerWidget mutePlayerWidget4 = this.d;
                if (mutePlayerWidget4 != null) {
                    mutePlayerWidget4.setVisibility(0);
                }
                androidx.constraintlayout.widget.ConstraintLayout constraintLayout4 = this.c;
                if (constraintLayout4 != null) {
                    constraintLayout4.setVisibility(8);
                    break;
                }
                break;
            case 2005:
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.LoadingPlayerWidget loadingPlayerWidget7 = this.i;
                if (loadingPlayerWidget7 != null) {
                    loadingPlayerWidget7.C();
                }
                android.widget.FrameLayout frameLayout5 = this.h;
                if (frameLayout5 != null) {
                    frameLayout5.setVisibility(8);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomProgressBarPlayerWidget bottomProgressBarPlayerWidget5 = this.b;
                if (bottomProgressBarPlayerWidget5 != null) {
                    bottomProgressBarPlayerWidget5.setVisibility(0);
                }
                com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageView6 = this.f;
                if (miHoYoImageView6 != null) {
                    miHoYoImageView6.setVisibility(0);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidgetV3 remainDurationPlayerWidgetV35 = this.e;
                if (remainDurationPlayerWidgetV35 != null) {
                    remainDurationPlayerWidgetV35.setVisibility(8);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.MutePlayerWidget mutePlayerWidget5 = this.d;
                if (mutePlayerWidget5 != null) {
                    mutePlayerWidget5.setVisibility(8);
                }
                androidx.constraintlayout.widget.ConstraintLayout constraintLayout5 = this.c;
                if (constraintLayout5 != null) {
                    constraintLayout5.setVisibility(0);
                    break;
                }
                break;
            case 2008:
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.LoadingPlayerWidget loadingPlayerWidget8 = this.i;
                if (loadingPlayerWidget8 != null) {
                    loadingPlayerWidget8.C();
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomProgressBarPlayerWidget bottomProgressBarPlayerWidget6 = this.b;
                if (bottomProgressBarPlayerWidget6 != null) {
                    bottomProgressBarPlayerWidget6.setVisibility(8);
                }
                com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageView7 = this.f;
                if (miHoYoImageView7 != null) {
                    miHoYoImageView7.setVisibility(8);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidgetV3 remainDurationPlayerWidgetV36 = this.e;
                if (remainDurationPlayerWidgetV36 != null) {
                    remainDurationPlayerWidgetV36.setVisibility(8);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.MutePlayerWidget mutePlayerWidget6 = this.d;
                if (mutePlayerWidget6 != null) {
                    mutePlayerWidget6.setVisibility(8);
                }
                h();
                if (Zr.f.a.a()) {
                    com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.PlayStateUiWidgetV3 playStateUiWidgetV3 = this.c;
                    if (playStateUiWidgetV3 != null) {
                        playStateUiWidgetV3.G(2008);
                    }
                    androidx.constraintlayout.widget.ConstraintLayout constraintLayout6 = this.c;
                    if (constraintLayout6 != null) {
                        constraintLayout6.setVisibility(0);
                    }
                    android.widget.FrameLayout frameLayout6 = this.h;
                    if (frameLayout6 != null) {
                        frameLayout6.setVisibility(8);
                    }
                }
                com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean4 = this.l;
                if (localVideoInfoBean4 != null && (video3 = localVideoInfoBean4.getVideo()) != null) {
                    video3.updateDbProgressAndState(0, com.mihoyo.hyperion.model.bean.common.VideoPlayState.FINISH);
                    break;
                }
                break;
            case 2009:
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.LoadingPlayerWidget loadingPlayerWidget9 = this.i;
                if (loadingPlayerWidget9 != null) {
                    loadingPlayerWidget9.C();
                }
                android.widget.FrameLayout frameLayout7 = this.h;
                if (frameLayout7 != null) {
                    frameLayout7.setVisibility(8);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomProgressBarPlayerWidget bottomProgressBarPlayerWidget7 = this.b;
                if (bottomProgressBarPlayerWidget7 != null) {
                    bottomProgressBarPlayerWidget7.setVisibility(8);
                }
                com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageView8 = this.f;
                if (miHoYoImageView8 != null) {
                    miHoYoImageView8.setVisibility(8);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidgetV3 remainDurationPlayerWidgetV37 = this.e;
                if (remainDurationPlayerWidgetV37 != null) {
                    remainDurationPlayerWidgetV37.setVisibility(8);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.MutePlayerWidget mutePlayerWidget7 = this.d;
                if (mutePlayerWidget7 != null) {
                    mutePlayerWidget7.setVisibility(8);
                }
                androidx.constraintlayout.widget.ConstraintLayout constraintLayout7 = this.c;
                if (constraintLayout7 != null) {
                    constraintLayout7.setVisibility(0);
                    break;
                }
                break;
        }
    }

    public void onVideoViewBindDataSource(@D60.m com.bytedance.playerkit.player.source.MediaSource mediaSource) {
        super.onVideoViewBindDataSource(mediaSource);
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean = mediaSource != null ? (com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) mediaSource.getExtra(com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean.class) : null;
        if (postCardVideoBean != null && !postCardVideoBean.isTranscodeSuccess()) {
            o(postCardVideoBean);
            return;
        }
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("ListVideoLayerV3", "onVideoViewBindDataSource normal video");
        android.widget.FrameLayout frameLayout = this.k;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.LoadingPlayerWidget loadingPlayerWidget = this.i;
        if (loadingPlayerWidget != null) {
            loadingPlayerWidget.C();
        }
        android.widget.FrameLayout frameLayout2 = this.h;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomProgressBarPlayerWidget bottomProgressBarPlayerWidget = this.b;
        if (bottomProgressBarPlayerWidget != null) {
            bottomProgressBarPlayerWidget.setVisibility(8);
        }
        com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageView = this.f;
        if (miHoYoImageView != null) {
            miHoYoImageView.setVisibility(0);
        }
        com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidgetV3 remainDurationPlayerWidgetV3 = this.e;
        if (remainDurationPlayerWidgetV3 != null) {
            remainDurationPlayerWidgetV3.setVisibility(8);
        }
        com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.MutePlayerWidget mutePlayerWidget = this.d;
        if (mutePlayerWidget != null) {
            mutePlayerWidget.setVisibility(8);
        }
        androidx.constraintlayout.widget.ConstraintLayout constraintLayout = this.c;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
    }

    public void onViewAddedToHostView(@D60.m android.view.ViewGroup viewGroup) {
        super.onViewAddedToHostView(viewGroup);
        if (this.m == null) {
            Wx.B observable = com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.toObservable(com.mihoyo.hyperion.model.event.FollowStateChange.class);
            final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: Or.e
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return Or.h.k(this.a, (com.mihoyo.hyperion.model.event.FollowStateChange) obj);
                }
            };
            cy.c cVarE5 = observable.E5(new fy.g() { // from class: Or.f
                public final void accept(java.lang.Object obj) {
                    Or.h.l(function1, obj);
                }
            });
            kotlin.jvm.internal.K.o(cVarE5, "subscribe(...)");
            this.m = Fs.k.i(cVarE5, viewGroup != null ? viewGroup.getContext() : null);
        }
    }

    public void onViewRemovedFromHostView(@D60.m android.view.ViewGroup viewGroup) {
        super.onViewRemovedFromHostView(viewGroup);
        cy.c cVar = this.m;
        if (cVar != null) {
            cVar.dispose();
        }
        this.m = null;
    }

    public final void r() {
        com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.MutePlayerWidget mutePlayerWidget = this.d;
        if (mutePlayerWidget != null) {
            mutePlayerWidget.d();
        }
    }

    @D60.l
    public java.lang.String tag() {
        return "ListVideoLayer";
    }

    public /* synthetic */ h(boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }

    public h(boolean z) {
        this.a = z;
    }
}
