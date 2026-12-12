package Or;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nListVideoLayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListVideoLayer.kt\ncom/mihoyo/hyperion/video/newvideo/view/ListVideoLayer\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 RxBus.kt\ncom/mihoyo/commlib/rx/bus/RxBus\n*L\n1#1,403:1\n256#2,2:404\n256#2,2:406\n256#2,2:408\n256#2,2:410\n256#2,2:412\n256#2,2:414\n256#2,2:416\n256#2,2:418\n256#2,2:420\n256#2,2:422\n256#2,2:424\n256#2,2:426\n256#2,2:428\n256#2,2:430\n256#2,2:433\n256#2,2:435\n256#2,2:437\n256#2,2:439\n256#2,2:441\n256#2,2:443\n256#2,2:445\n256#2,2:447\n256#2,2:449\n256#2,2:451\n256#2,2:453\n256#2,2:455\n256#2,2:457\n256#2,2:459\n256#2,2:461\n256#2,2:463\n256#2,2:465\n256#2,2:467\n256#2,2:469\n256#2,2:471\n256#2,2:473\n256#2,2:475\n256#2,2:477\n256#2,2:479\n256#2,2:481\n256#2,2:483\n256#2,2:485\n256#2,2:487\n256#2,2:489\n256#2,2:491\n256#2,2:493\n256#2,2:495\n256#2,2:497\n256#2,2:499\n256#2,2:501\n256#2,2:503\n256#2,2:505\n256#2,2:507\n256#2,2:509\n256#2,2:511\n256#2,2:513\n256#2,2:515\n256#2,2:517\n256#2,2:519\n256#2,2:521\n256#2,2:523\n256#2,2:525\n24#3:432\n*S KotlinDebug\n*F\n+ 1 ListVideoLayer.kt\ncom/mihoyo/hyperion/video/newvideo/view/ListVideoLayer\n*L\n97#1:404,2\n99#1:406,2\n100#1:408,2\n101#1:410,2\n102#1:412,2\n103#1:414,2\n104#1:416,2\n110#1:418,2\n111#1:420,2\n113#1:422,2\n114#1:424,2\n115#1:426,2\n116#1:428,2\n123#1:430,2\n215#1:433,2\n222#1:435,2\n253#1:437,2\n254#1:439,2\n255#1:441,2\n256#1:443,2\n257#1:445,2\n258#1:447,2\n261#1:449,2\n262#1:451,2\n263#1:453,2\n264#1:455,2\n265#1:457,2\n269#1:459,2\n270#1:461,2\n271#1:463,2\n272#1:465,2\n273#1:467,2\n274#1:469,2\n280#1:471,2\n281#1:473,2\n282#1:475,2\n283#1:477,2\n284#1:479,2\n285#1:481,2\n289#1:483,2\n291#1:485,2\n292#1:487,2\n293#1:489,2\n298#1:491,2\n299#1:493,2\n306#1:495,2\n307#1:497,2\n309#1:499,2\n313#1:501,2\n324#1:503,2\n325#1:505,2\n326#1:507,2\n327#1:509,2\n328#1:511,2\n329#1:513,2\n335#1:515,2\n336#1:517,2\n337#1:519,2\n338#1:521,2\n339#1:523,2\n340#1:525,2\n160#1:432\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d extends com.bytedance.playerkit.player.playback.VideoLayer {
    public static final int n = 8;
    public final boolean a;

    @D60.m
    public com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomProgressBarPlayerWidget b;

    @D60.m
    public com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.PlayStateUiWidget c;

    @D60.m
    public com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.MutePlayerWidget d;

    @D60.m
    public com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidget e;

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

    public d() {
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

    private final boolean j() {
        com.mihoyo.hyperion.user.entities.CommonUserInfo user;
        Qq.e eVar = Qq.e.a;
        if (eVar.k0()) {
            java.lang.String strB = eVar.B();
            com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean = this.l;
            if (kotlin.jvm.internal.K.g(strB, (localVideoInfoBean == null || (user = localVideoInfoBean.getUser()) == null) ? null : user.getUid())) {
                return true;
            }
        }
        return false;
    }

    public static final Ky.N0 l(Or.d dVar, com.mihoyo.hyperion.model.event.FollowStateChange followStateChange) {
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean;
        com.mihoyo.hyperion.user.entities.CommonUserInfo user;
        com.mihoyo.hyperion.user.entities.CommonUserInfo user2;
        java.lang.String id = followStateChange.getId();
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean2 = dVar.l;
        if (kotlin.jvm.internal.K.g(id, (localVideoInfoBean2 == null || (user2 = localVideoInfoBean2.getUser()) == null) ? null : user2.getUid()) && (localVideoInfoBean = dVar.l) != null && (user = localVideoInfoBean.getUser()) != null) {
            user.setFollowing(followStateChange.isFollow());
        }
        return Ky.N0.a;
    }

    public static final void m(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final boolean q(android.view.View view, android.view.MotionEvent motionEvent) {
        return false;
    }

    private final void r(int i) {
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
        android.view.View viewInflate = android.view.LayoutInflater.from(viewGroup.getContext()).inflate(al.f1.m.ne, viewGroup, false);
        this.b = (com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomProgressBarPlayerWidget) viewInflate.findViewById(al.f1.j.x00);
        this.c = (com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.PlayStateUiWidget) viewInflate.findViewById(al.f1.j.YW);
        this.d = (com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.MutePlayerWidget) viewInflate.findViewById(al.f1.j.JS);
        com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidget remainDurationPlayerWidget = (com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidget) viewInflate.findViewById(al.f1.j.si);
        this.e = remainDurationPlayerWidget;
        if (remainDurationPlayerWidget != null) {
            remainDurationPlayerWidget.setNewVideoStyleV2(this.a);
        }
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

    public final void h() {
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
    public final void i() {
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

    public final boolean k() {
        return this.a;
    }

    public final void n(@D60.l com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean) {
        kotlin.jvm.internal.K.p(localVideoInfoBean, com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO);
        this.l = localVideoInfoBean;
    }

    public final void o(@D60.m cy.c cVar) {
        this.m = cVar;
    }

    public void onEvent(@D60.m com.bytedance.playerkit.utils.event.Event event) {
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video2;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video3;
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean;
        com.mihoyo.hyperion.user.entities.CommonUserInfo user;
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
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidget remainDurationPlayerWidget = this.e;
                if (remainDurationPlayerWidget != null) {
                    remainDurationPlayerWidget.setVisibility(0);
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
                com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean2 = this.l;
                if (localVideoInfoBean2 == null || (video4 = localVideoInfoBean2.getVideo()) == null) {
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
        r(iCode2);
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean3 = this.l;
        if (localVideoInfoBean3 == null || (video2 = localVideoInfoBean3.getVideo()) == null || !video2.isTranscodeSuccess()) {
            com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean4 = this.l;
            if (localVideoInfoBean4 == null || (video = localVideoInfoBean4.getVideo()) == null) {
                return;
            }
            p(video);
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
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidget remainDurationPlayerWidget2 = this.e;
                if (remainDurationPlayerWidget2 != null) {
                    remainDurationPlayerWidget2.setVisibility(0);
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
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidget remainDurationPlayerWidget3 = this.e;
                if (remainDurationPlayerWidget3 != null) {
                    remainDurationPlayerWidget3.setVisibility(0);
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
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidget remainDurationPlayerWidget4 = this.e;
                if (remainDurationPlayerWidget4 != null) {
                    remainDurationPlayerWidget4.setVisibility(0);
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
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidget remainDurationPlayerWidget5 = this.e;
                if (remainDurationPlayerWidget5 != null) {
                    remainDurationPlayerWidget5.setVisibility(0);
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
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidget remainDurationPlayerWidget6 = this.e;
                if (remainDurationPlayerWidget6 != null) {
                    remainDurationPlayerWidget6.setVisibility(8);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.MutePlayerWidget mutePlayerWidget6 = this.d;
                if (mutePlayerWidget6 != null) {
                    mutePlayerWidget6.setVisibility(8);
                }
                h();
                if (Zr.f.a.a()) {
                    if (this.a) {
                        com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.PlayStateUiWidget playStateUiWidget = this.c;
                        if (playStateUiWidget != null) {
                            playStateUiWidget.G(2008);
                        }
                        androidx.constraintlayout.widget.ConstraintLayout constraintLayout6 = this.c;
                        if (constraintLayout6 != null) {
                            constraintLayout6.setVisibility(0);
                        }
                        android.widget.FrameLayout frameLayout6 = this.h;
                        if (frameLayout6 != null) {
                            frameLayout6.setVisibility(8);
                        }
                    } else if (j() || (!((localVideoInfoBean = this.l) == null || (user = localVideoInfoBean.getUser()) == null || !user.isFollowing()) || Qq.e.a.Q())) {
                        com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.PlayStateUiWidget playStateUiWidget2 = this.c;
                        if (playStateUiWidget2 != null) {
                            playStateUiWidget2.G(2008);
                        }
                        androidx.constraintlayout.widget.ConstraintLayout constraintLayout7 = this.c;
                        if (constraintLayout7 != null) {
                            constraintLayout7.setVisibility(0);
                        }
                        android.widget.FrameLayout frameLayout7 = this.h;
                        if (frameLayout7 != null) {
                            frameLayout7.setVisibility(8);
                        }
                    } else {
                        android.widget.FrameLayout frameLayout8 = this.h;
                        if (frameLayout8 != null) {
                            frameLayout8.setVisibility(0);
                        }
                        com.mihoyo.hyperion.video.newvideo.widget.NewPlayCompleteUserInfoPlayerWidget newPlayCompleteUserInfoPlayerWidget = this.g;
                        if (newPlayCompleteUserInfoPlayerWidget != null) {
                            newPlayCompleteUserInfoPlayerWidget.h(2008, this.l);
                        }
                        androidx.constraintlayout.widget.ConstraintLayout constraintLayout8 = this.c;
                        if (constraintLayout8 != null) {
                            constraintLayout8.setVisibility(8);
                        }
                    }
                }
                com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean5 = this.l;
                if (localVideoInfoBean5 != null && (video3 = localVideoInfoBean5.getVideo()) != null) {
                    video3.updateDbProgressAndState(0, com.mihoyo.hyperion.model.bean.common.VideoPlayState.FINISH);
                    break;
                }
                break;
            case 2009:
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.LoadingPlayerWidget loadingPlayerWidget9 = this.i;
                if (loadingPlayerWidget9 != null) {
                    loadingPlayerWidget9.C();
                }
                android.widget.FrameLayout frameLayout9 = this.h;
                if (frameLayout9 != null) {
                    frameLayout9.setVisibility(8);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.BottomProgressBarPlayerWidget bottomProgressBarPlayerWidget7 = this.b;
                if (bottomProgressBarPlayerWidget7 != null) {
                    bottomProgressBarPlayerWidget7.setVisibility(8);
                }
                com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageView8 = this.f;
                if (miHoYoImageView8 != null) {
                    miHoYoImageView8.setVisibility(8);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidget remainDurationPlayerWidget7 = this.e;
                if (remainDurationPlayerWidget7 != null) {
                    remainDurationPlayerWidget7.setVisibility(8);
                }
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.MutePlayerWidget mutePlayerWidget7 = this.d;
                if (mutePlayerWidget7 != null) {
                    mutePlayerWidget7.setVisibility(8);
                }
                androidx.constraintlayout.widget.ConstraintLayout constraintLayout9 = this.c;
                if (constraintLayout9 != null) {
                    constraintLayout9.setVisibility(0);
                    break;
                }
                break;
        }
    }

    public void onVideoViewBindDataSource(@D60.m com.bytedance.playerkit.player.source.MediaSource mediaSource) {
        super.onVideoViewBindDataSource(mediaSource);
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean = mediaSource != null ? (com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) mediaSource.getExtra(com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean.class) : null;
        if (postCardVideoBean != null && !postCardVideoBean.isTranscodeSuccess()) {
            p(postCardVideoBean);
            return;
        }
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
        com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidget remainDurationPlayerWidget = this.e;
        if (remainDurationPlayerWidget != null) {
            remainDurationPlayerWidget.setVisibility(0);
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
            final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: Or.a
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return Or.d.l(this.a, (com.mihoyo.hyperion.model.event.FollowStateChange) obj);
                }
            };
            cy.c cVarE5 = observable.E5(new fy.g() { // from class: Or.b
                public final void accept(java.lang.Object obj) {
                    Or.d.m(function1, obj);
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

    public final void p(com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean) {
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
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("ListVideoLayer", "isTranscodeSuccess");
        com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageView = this.f;
        if (miHoYoImageView != null) {
            miHoYoImageView.setVisibility(0);
        }
        com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.RemainDurationPlayerWidget remainDurationPlayerWidget = this.e;
        if (remainDurationPlayerWidget != null) {
            remainDurationPlayerWidget.setVisibility(0);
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
            constraintLayout3.setOnTouchListener(new android.view.View.OnTouchListener() { // from class: Or.c
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
                    return Or.d.q(view, motionEvent);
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

    public final void s() {
        com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.MutePlayerWidget mutePlayerWidget = this.d;
        if (mutePlayerWidget != null) {
            mutePlayerWidget.d();
        }
    }

    @D60.l
    public java.lang.String tag() {
        return "ListVideoLayer";
    }

    public /* synthetic */ d(boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }

    public d(boolean z) {
        this.a = z;
    }
}
