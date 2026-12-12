package com.mihoyo.hyperion.video.plugin.widget.newplayerwidget;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nCoverPlayerWidget.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoverPlayerWidget.kt\ncom/mihoyo/hyperion/video/plugin/widget/newplayerwidget/CoverPlayerWidget\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,227:1\n256#2,2:228\n256#2,2:230\n254#2:232\n256#2,2:233\n256#2,2:235\n*S KotlinDebug\n*F\n+ 1 CoverPlayerWidget.kt\ncom/mihoyo/hyperion/video/plugin/widget/newplayerwidget/CoverPlayerWidget\n*L\n71#1:228,2\n118#1:230,2\n214#1:232\n48#1:233,2\n56#1:235,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CoverPlayerWidget extends com.mihoyo.commlib.image.MiHoYoImageView implements com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget {
    public static final int k = 8;

    @D60.m
    public android.animation.ValueAnimator g;

    @D60.m
    public com.bytedance.playerkit.player.playback.VideoView h;

    @D60.m
    public com.bytedance.playerkit.player.playback.VideoLayer i;
    public boolean j;

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public CoverPlayerWidget(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void r(final com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.CoverPlayerWidget coverPlayerWidget, android.animation.ValueAnimator valueAnimator) {
        kotlin.jvm.internal.K.p(valueAnimator, "it");
        java.lang.Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.K.n(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((java.lang.Integer) animatedValue).intValue();
        if (iIntValue == 0) {
            coverPlayerWidget.setVisibility(8);
            coverPlayerWidget.post(new java.lang.Runnable() { // from class: Vr.j
                @Override // java.lang.Runnable
                public final void run() {
                    com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.CoverPlayerWidget.s(this.a);
                }
            });
        } else {
            coverPlayerWidget.setVisibility(0);
            coverPlayerWidget.setAlpha(iIntValue / 1000.0f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void s(com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.CoverPlayerWidget coverPlayerWidget) {
        com.bytedance.playerkit.player.playback.VideoLayer videoLayer = coverPlayerWidget.i;
        if (videoLayer != null) {
            videoLayer.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.ListCoverHideData());
        }
        coverPlayerWidget.setAlpha(1.0f);
    }

    public void onBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onBindVideoView(this, videoView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        super/*android.view.View*/.onDetachedFromWindow();
        android.animation.ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void onReceiveEvent(@D60.m com.bytedance.playerkit.utils.event.Event event) {
        if (event == null) {
            return;
        }
        int iCode = event.code();
        if (iCode == 2005 || iCode == 2007) {
            v(event.code());
        } else {
            if (iCode != 3004) {
                return;
            }
            p();
        }
    }

    public void onUnBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onUnBindVideoView(this, videoView);
    }

    public void onVideoViewAttachFromWindow(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewAttachFromWindow(this, videoView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onVideoViewBindDataSource(@D60.l com.bytedance.playerkit.player.source.MediaSource mediaSource) {
        kotlin.jvm.internal.K.p(mediaSource, "dataSource");
        u();
        setVisibility(0);
    }

    public void onVideoViewDetachedFromWindow(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewDetachedFromWindow(this, videoView);
    }

    public void onVideoViewPlaySceneChanged(int i, int i2) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewPlaySceneChanged(this, i, i2);
    }

    public void onViewCreated(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView, @D60.m com.bytedance.playerkit.player.playback.VideoLayer videoLayer) {
        this.h = videoView;
        this.i = videoLayer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p() {
        android.animation.ValueAnimator valueAnimator;
        android.animation.ValueAnimator valueAnimator2;
        android.animation.ValueAnimator valueAnimator3;
        if (getAlpha() != 1.0f || getVisibility() != 0 || (valueAnimator = this.g) == null || valueAnimator.isStarted() || (valueAnimator2 = this.g) == null || valueAnimator2.isRunning() || (valueAnimator3 = this.g) == null) {
            return;
        }
        valueAnimator3.start();
    }

    public final boolean q() {
        return this.j;
    }

    public final void setNewVideoStyleV2(boolean z) {
        this.j = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(java.lang.String str, int i, int i2) {
        if (str == null) {
            str = "";
        }
        new Ie.p.a(this, str, new Ie.p.a.a.e(i, i2, 0, 0)).c(false).h(getContext().getDrawable(Jr.k.h.Fh)).v(getContext().getDrawable(Jr.k.h.Jj)).f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u() {
        java.lang.String cover;
        java.lang.String cover2;
        android.view.ViewGroup.LayoutParams layoutParams;
        com.bytedance.playerkit.player.source.MediaSource dataSource;
        android.animation.ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        setAlpha(1.0f);
        com.bytedance.playerkit.player.playback.VideoView videoView = this.h;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean = (videoView == null || (dataSource = videoView.getDataSource()) == null) ? null : (com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) dataSource.getExtra(com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean.class);
        if (this.j && (layoutParams = getLayoutParams()) != null) {
            layoutParams.width = postCardVideoBean != null ? postCardVideoBean.getCoverWidth() : getMeasuredWidth();
            layoutParams.height = postCardVideoBean != null ? postCardVideoBean.getCoverHeight() : getMeasuredHeight();
        }
        if ((postCardVideoBean != null ? postCardVideoBean.getCoverScaleType() : -1) < 0) {
            if (Ie.q.a.e() && com.mihoyo.hyperion.manager.AppConfig.get().isImageTemplateEnable()) {
                t(postCardVideoBean != null ? postCardVideoBean.getCover() : null, getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            java.lang.String strF = Re.c.f(Re.c.a, (postCardVideoBean == null || (cover = postCardVideoBean.getCover()) == null) ? "" : cover, getMeasuredWidth(), getMeasuredHeight(), false, 8, (java.lang.Object) null);
            Ge.q.e(this, strF, Jr.k.h.Jj, 0, false, (android.widget.ImageView.ScaleType) null, Jr.k.h.Fh, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, 2012, (java.lang.Object) null);
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("imageShow", "CoverPlayerWidget oldUrl = " + strF + ", measuredWidth:" + getMeasuredWidth() + ", measuredHeight:" + getMeasuredHeight());
            return;
        }
        if (postCardVideoBean != null && postCardVideoBean.getCoverScaleType() == 1) {
            j(true, android.widget.ImageView.ScaleType.CENTER_CROP);
        } else {
            j(false, android.widget.ImageView.ScaleType.CENTER_CROP);
        }
        if (Ie.q.a.e() && com.mihoyo.hyperion.manager.AppConfig.get().isImageTemplateEnable()) {
            t(postCardVideoBean != null ? postCardVideoBean.getCover() : null, postCardVideoBean != null ? postCardVideoBean.getCoverWidth() : getMeasuredWidth(), postCardVideoBean != null ? postCardVideoBean.getCoverHeight() : getMeasuredHeight());
        } else {
            java.lang.String strF2 = Re.c.f(Re.c.a, (postCardVideoBean == null || (cover2 = postCardVideoBean.getCover()) == null) ? "" : cover2, postCardVideoBean != null ? postCardVideoBean.getCoverWidth() : getMeasuredWidth(), postCardVideoBean != null ? postCardVideoBean.getCoverHeight() : getMeasuredHeight(), false, 8, (java.lang.Object) null);
            Ge.q.e(this, strF2, Jr.k.h.Jj, 0, false, (android.widget.ImageView.ScaleType) null, Jr.k.h.Fh, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, 2012, (java.lang.Object) null);
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("imageShow", "CoverPlayerWidget oldUrl = " + strF2 + ", measuredWidth:" + getMeasuredWidth() + ", measuredHeight:" + getMeasuredHeight() + ",videoInfo?.coverWidth:" + (postCardVideoBean != null ? java.lang.Integer.valueOf(postCardVideoBean.getCoverWidth()) : null) + ", videoInfo?.coverHeight:" + (postCardVideoBean != null ? java.lang.Integer.valueOf(postCardVideoBean.getCoverHeight()) : null));
        }
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v(int i) {
        com.bytedance.playerkit.player.source.MediaSource dataSource;
        com.bytedance.playerkit.player.playback.VideoView videoView = this.h;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean = (videoView == null || (dataSource = videoView.getDataSource()) == null) ? null : (com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) dataSource.getExtra(com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean.class);
        if (postCardVideoBean == null || !postCardVideoBean.isTranscodeSuccess()) {
            u();
            setVisibility(0);
        } else {
            switch (i) {
                case 2005:
                case 2006:
                case 2007:
                    u();
                    break;
            }
        }
    }

    public /* synthetic */ CoverPlayerWidget(android.content.Context context, android.util.AttributeSet attributeSet, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @kz.j
    public CoverPlayerWidget(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        setScaleType(android.widget.ImageView.ScaleType.CENTER_CROP);
        android.animation.ValueAnimator valueAnimatorOfInt = android.animation.ValueAnimator.ofInt(1000, 0);
        valueAnimatorOfInt.addUpdateListener(new android.animation.ValueAnimator.AnimatorUpdateListener() { // from class: Vr.k
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.CoverPlayerWidget.r(this.a, valueAnimator);
            }
        });
        valueAnimatorOfInt.setDuration(250L);
        this.g = valueAnimatorOfInt;
    }
}
