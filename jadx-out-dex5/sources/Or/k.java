package Or;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class k extends com.bytedance.playerkit.player.playback.VideoLayer {
    public static final int e = 8;

    @D60.m
    public Or.k.a a;

    @D60.l
    public final com.bytedance.playerkit.utils.event.Dispatcher.EventListener b = new com.bytedance.playerkit.utils.event.Dispatcher.EventListener() { // from class: Or.i
        public final void onEvent(com.bytedance.playerkit.utils.event.Event event) {
            Or.k.c(this.a, event);
        }
    };

    @D60.l
    public final android.os.Handler c = new android.os.Handler(android.os.Looper.getMainLooper());

    @D60.l
    public final java.lang.Runnable d = new java.lang.Runnable() { // from class: Or.j
        @Override // java.lang.Runnable
        public final void run() {
            Or.k.e(this.a);
        }
    };

    public static final class a {

        @D60.l
        public static final Or.k.a.C0055a e = new Or.k.a.C0055a(null);

        @D60.l
        public final java.util.List<java.lang.Long> a = new java.util.ArrayList();
        public long b;
        public long c;
        public long d;

        /* renamed from: Or.k$a$a, reason: collision with other inner class name */
        public static final class C0055a {
            public /* synthetic */ C0055a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @D60.l
            public final java.lang.String a(@D60.m Or.k.a aVar) {
                java.lang.String str = "";
                if (aVar == null) {
                    return "";
                }
                java.util.Iterator<java.lang.Long> it = aVar.a().iterator();
                while (it.hasNext()) {
                    long jLongValue = it.next().longValue();
                    if (!android.text.TextUtils.isEmpty(str)) {
                        str = str + org.slf4j.helpers.c.f;
                    }
                    str = str + jLongValue;
                }
                return str;
            }

            public final long b(@D60.m Or.k.a aVar, boolean z) {
                long jD;
                long jC;
                if (aVar == null) {
                    return -1L;
                }
                if (z) {
                    if (aVar.d() > aVar.b()) {
                        jD = aVar.d();
                        jC = aVar.b();
                        return jD - jC;
                    }
                    return -1L;
                }
                if (aVar.d() > aVar.c()) {
                    jD = aVar.d();
                    jC = aVar.c();
                    return jD - jC;
                }
                return -1L;
            }

            public C0055a() {
            }
        }

        @D60.l
        public final java.util.List<java.lang.Long> a() {
            return this.a;
        }

        public final long b() {
            return this.c;
        }

        public final long c() {
            return this.b;
        }

        public final long d() {
            return this.d;
        }

        public final void e(long j) {
            this.c = j;
        }

        public final void f(long j) {
            this.b = j;
        }

        public final void g(long j) {
            this.d = j;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(Or.k kVar, com.bytedance.playerkit.utils.event.Event event) {
        int iCode = event.code();
        if (iCode == 1002) {
            Or.k.a aVar = kVar.a;
            if (aVar != null) {
                kotlin.jvm.internal.K.m(aVar);
                if (aVar.b() <= 0) {
                    Or.k.a aVar2 = kVar.a;
                    kotlin.jvm.internal.K.m(aVar2);
                    aVar2.e(event.dispatchTime());
                }
            }
        } else if (iCode == 1006) {
            if (kVar.a != null) {
                kVar.a = null;
            }
        } else if (iCode == 3004) {
            Or.k.a aVar3 = kVar.a;
            if (aVar3 != null) {
                kotlin.jvm.internal.K.m(aVar3);
                if (aVar3.d() <= 0) {
                    Or.k.a aVar4 = kVar.a;
                    kotlin.jvm.internal.K.m(aVar4);
                    aVar4.g(event.dispatchTime());
                }
            }
        } else if (iCode == 3016) {
            Or.k.a aVar5 = kVar.a;
            if (aVar5 != null) {
                kotlin.jvm.internal.K.m(aVar5);
                aVar5.a().add(java.lang.Long.valueOf(((com.bytedance.playerkit.player.event.InfoCacheUpdate) event.cast(com.bytedance.playerkit.player.event.InfoCacheUpdate.class)).cachedBytes));
            }
        } else if (iCode != 10002) {
            if (iCode == 10003) {
            }
        } else if (kVar.a == null) {
            Or.k.a aVar6 = new Or.k.a();
            kVar.a = aVar6;
            kotlin.jvm.internal.K.m(aVar6);
            aVar6.f(event.dispatchTime());
        }
        kVar.f();
    }

    public static final void e(Or.k kVar) {
        kVar.show();
    }

    @D60.m
    public android.view.View createView(@D60.l android.view.ViewGroup viewGroup) {
        kotlin.jvm.internal.K.p(viewGroup, "parent");
        android.widget.TextView textView = new android.widget.TextView(viewGroup.getContext());
        android.widget.FrameLayout.LayoutParams layoutParams = new android.widget.FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        textView.setLayoutParams(layoutParams);
        textView.setTextSize(2, 15.0f);
        textView.setPadding(20, 20, 20, 20);
        textView.setTextColor(yi.j.A(context(), yi.o.e.Y1));
        return textView;
    }

    public final java.lang.String d(float[] fArr) {
        if (fArr.length != 2) {
            return "";
        }
        return fArr[0] + org.eclipse.jgit.transport.M.c + fArr[1];
    }

    public final void f() {
        this.c.removeCallbacks(this.d);
        this.c.postDelayed(this.d, 100L);
    }

    public final java.lang.String g() {
        com.bytedance.playerkit.player.playback.VideoView videoView = videoView();
        if (videoView == null) {
            return "unbind videoView";
        }
        java.lang.String strDump = videoView.dump();
        kotlin.jvm.internal.K.o(strDump, "dump(...)");
        return strDump;
    }

    public void onBindPlaybackController(@D60.l com.bytedance.playerkit.player.playback.PlaybackController playbackController) {
        kotlin.jvm.internal.K.p(playbackController, "controller");
        playbackController.addPlaybackListener(this.b);
        f();
    }

    public void onBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        kotlin.jvm.internal.K.p(videoView, "videoView");
        f();
    }

    public void onUnbindPlaybackController(@D60.l com.bytedance.playerkit.player.playback.PlaybackController playbackController) {
        kotlin.jvm.internal.K.p(playbackController, "controller");
        playbackController.removePlaybackListener(this.b);
        f();
    }

    public void onVideoViewBindDataSource(@D60.m com.bytedance.playerkit.player.source.MediaSource mediaSource) {
        f();
    }

    public void show() {
        super.show();
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        com.bytedance.playerkit.player.Player player = player();
        if (player != null && !player.isReleased()) {
            sb.append("Time: ");
            sb.append("[");
            sb.append(player.getSpeed());
            sb.append("X] ");
            sb.append(Zr.j.a.a(player.getDuration()));
            sb.append(" - ");
            com.bytedance.playerkit.player.source.Track currentTrack = player.getCurrentTrack(1);
            com.bytedance.playerkit.player.source.Quality quality = currentTrack != null ? currentTrack.getQuality() : null;
            sb.append("Quality: ");
            sb.append(quality != null ? quality.getQualityDesc() : null);
            sb.append("(");
            sb.append(player.getVideoWidth());
            sb.append("x");
            sb.append(player.getVideoHeight());
            sb.append(")");
            sb.append(player.isSuperResolutionEnabled() ? "SR" : "");
            sb.append(b60.C0535b.h);
            sb.append("Volume: ");
            float[] volume = player.getVolume();
            kotlin.jvm.internal.K.o(volume, "getVolume(...)");
            sb.append(d(volume));
            sb.append(b60.C0535b.h);
            sb.append("缓存大小: ");
            Or.k.a.C0055a c0055a = Or.k.a.e;
            sb.append(c0055a.a(this.a));
            sb.append(b60.C0535b.h);
            sb.append("FirstFramePlayer: ");
            sb.append(c0055a.b(this.a, true));
            sb.append(b60.C0535b.h);
            sb.append("FirstFramePlayer+UI: ");
            sb.append(c0055a.b(this.a, false));
            sb.append(b60.C0535b.h);
        }
        java.lang.Object objCheckNotNull = com.bytedance.playerkit.utils.Asserts.checkNotNull(getView());
        kotlin.jvm.internal.K.o(objCheckNotNull, "checkNotNull(...)");
        android.widget.TextView textView = (android.widget.TextView) objCheckNotNull;
        if (android.text.TextUtils.equals(sb, textView.getText())) {
            return;
        }
        textView.setText(sb);
    }

    @D60.l
    public java.lang.String tag() {
        return "log";
    }
}
