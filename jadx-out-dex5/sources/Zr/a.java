package Zr;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a implements com.bytedance.playerkit.player.source.TrackSelector {

    @D60.l
    public static final Zr.a.C0083a a = new Zr.a.C0083a(null);
    public static final int b = 0;

    @kotlin.jvm.internal.r0({"SMAP\nMihoYoTrackSelector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MihoYoTrackSelector.kt\ncom/mihoyo/hyperion/video/util/MihoYoTrackSelector$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,162:1\n1#2:163\n1869#3,2:164\n*S KotlinDebug\n*F\n+ 1 MihoYoTrackSelector.kt\ncom/mihoyo/hyperion/video/util/MihoYoTrackSelector$Companion\n*L\n100#1:164,2\n*E\n"})
    /* renamed from: Zr.a$a, reason: collision with other inner class name */
    public static final class C0083a {
        public /* synthetic */ C0083a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        @D60.l
        public final com.bytedance.playerkit.player.source.MediaSource a(@D60.l com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean) {
            kotlin.jvm.internal.K.p(postCardVideoBean, com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO);
            com.bytedance.playerkit.player.source.MediaSource mediaSource = new com.bytedance.playerkit.player.source.MediaSource(postCardVideoBean.getId(), 0);
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean : postCardVideoBean.getResolutionList()) {
                com.bytedance.playerkit.player.source.Track track = new com.bytedance.playerkit.player.source.Track();
                track.setTrackType(1);
                track.setUrl(resolutionBean.getUrl());
                track.setFileHash(Zr.a.a.b(resolutionBean.getUrl()));
                track.setDuration(postCardVideoBean.getDuration());
                java.lang.String definition = resolutionBean.getDefinition();
                switch (definition.hashCode()) {
                    case 1625:
                        if (definition.equals("2K")) {
                            track.setQuality(new com.bytedance.playerkit.player.source.Quality(2000, resolutionBean.getDefinition()));
                            break;
                        } else {
                            break;
                        }
                    case 1687:
                        if (definition.equals("4K")) {
                            track.setQuality(new com.bytedance.playerkit.player.source.Quality(Nr.a.g, resolutionBean.getDefinition()));
                            break;
                        } else {
                            break;
                        }
                    case 1541090:
                        if (definition.equals("240P")) {
                            track.setQuality(new com.bytedance.playerkit.player.source.Quality(240, resolutionBean.getDefinition()));
                            break;
                        } else {
                            break;
                        }
                    case 1572803:
                        if (definition.equals("360P")) {
                            track.setQuality(new com.bytedance.playerkit.player.source.Quality(360, resolutionBean.getDefinition()));
                            break;
                        } else {
                            break;
                        }
                    case 1604516:
                        if (definition.equals("480P")) {
                            track.setQuality(new com.bytedance.playerkit.player.source.Quality(480, resolutionBean.getDefinition()));
                            break;
                        } else {
                            break;
                        }
                    case 1630463:
                        if (definition.equals("540P")) {
                            track.setQuality(new com.bytedance.playerkit.player.source.Quality(540, resolutionBean.getDefinition()));
                            break;
                        } else {
                            break;
                        }
                    case 1688123:
                        if (definition.equals("720P")) {
                            track.setQuality(new com.bytedance.playerkit.player.source.Quality(720, resolutionBean.getDefinition()));
                            break;
                        } else {
                            break;
                        }
                    case 46737881:
                        if (definition.equals("1080P")) {
                            track.setQuality(new com.bytedance.playerkit.player.source.Quality(A40.g.a, resolutionBean.getDefinition()));
                            break;
                        } else {
                            break;
                        }
                }
                arrayList.add(track);
            }
            mediaSource.setTracks(arrayList);
            mediaSource.setDuration(postCardVideoBean.getDuration());
            mediaSource.putExtra(com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO, postCardVideoBean);
            return mediaSource;
        }

        @D60.l
        public final java.lang.String b(@D60.l java.lang.String str) {
            java.lang.String strG;
            kotlin.jvm.internal.K.p(str, "url");
            if (str.length() > 0) {
                try {
                    com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "generateFileHash url ：" + str + "，Uri.parse(url).path.toString():" + android.net.Uri.parse(str).getPath());
                    strG = Re.f0.g(java.lang.String.valueOf(android.net.Uri.parse(str).getPath()));
                } catch (java.lang.Exception unused) {
                    strG = Re.f0.g(str);
                }
            } else {
                strG = "";
            }
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "generateFileHash ：" + strG);
            return strG;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
        @D60.l
        public final com.bytedance.playerkit.player.source.Track c(@D60.l java.util.List<com.bytedance.playerkit.player.source.Track> list) {
            java.lang.Object next;
            com.bytedance.playerkit.player.source.Track next2;
            kotlin.jvm.internal.K.p(list, "tracks");
            if (list.isEmpty()) {
                com.bytedance.playerkit.player.source.Track track = new com.bytedance.playerkit.player.source.Track();
                track.setQuality(new com.bytedance.playerkit.player.source.Quality());
                com.bytedance.playerkit.player.source.Quality quality = track.getQuality();
                if (quality != null) {
                    quality.setQualityDesc("自动");
                }
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "getDefaultTrack 最终选择的清晰度是空的");
                return track;
            }
            java.util.List<com.bytedance.playerkit.player.source.Track> list2 = list;
            java.util.Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                com.bytedance.playerkit.player.source.Quality quality2 = ((com.bytedance.playerkit.player.source.Track) next).getQuality();
                if (kotlin.jvm.internal.K.g(quality2 != null ? quality2.getQualityDesc() : null, Zr.f.a.b())) {
                    break;
                }
            }
            com.bytedance.playerkit.player.source.Track track2 = (com.bytedance.playerkit.player.source.Track) next;
            if (track2 == null) {
                if (Re.l0.a.o()) {
                    java.util.Iterator it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next2 = 0;
                            break;
                        }
                        next2 = it2.next();
                        com.bytedance.playerkit.player.source.Quality quality3 = ((com.bytedance.playerkit.player.source.Track) next2).getQuality();
                        if (kotlin.jvm.internal.K.g(quality3 != null ? quality3.getQualityDesc() : null, "1080P")) {
                            break;
                        }
                    }
                    track2 = next2;
                    if (track2 == null) {
                        track2 = (com.bytedance.playerkit.player.source.Track) Ny.S.s3(list);
                    }
                } else {
                    track2 = (com.bytedance.playerkit.player.source.Track) Ny.S.E2(list);
                }
            }
            com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
            com.bytedance.playerkit.player.source.Quality quality4 = track2.getQuality();
            logUtils.d(Zr.h.b, "getDefaultTrack 最终选择的清晰度是：" + (quality4 != null ? quality4.getQualityDesc() : null));
            return track2;
        }

        @D60.l
        public final com.mihoyo.hyperion.video.bean.ResolutionBean d(@D60.m java.util.List<com.mihoyo.hyperion.video.bean.ResolutionBean> list) {
            java.lang.Object obj;
            java.lang.Object next;
            java.util.List<com.mihoyo.hyperion.video.bean.ResolutionBean> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                return new com.mihoyo.hyperion.video.bean.ResolutionBean(0, "自动", null, 0, null, 0L, null, 0, N20.b.v, null);
            }
            java.util.List<com.mihoyo.hyperion.video.bean.ResolutionBean> list3 = list;
            java.util.Iterator<T> it = list3.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.K.g(((com.mihoyo.hyperion.video.bean.ResolutionBean) next).getDefinition(), Zr.f.a.b())) {
                    break;
                }
            }
            com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean = (com.mihoyo.hyperion.video.bean.ResolutionBean) next;
            if (resolutionBean == null) {
                if (Re.l0.a.o()) {
                    java.util.Iterator<T> it2 = list3.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        java.lang.Object next2 = it2.next();
                        if (kotlin.jvm.internal.K.g(((com.mihoyo.hyperion.video.bean.ResolutionBean) next2).getDefinition(), "1080P")) {
                            obj = next2;
                            break;
                        }
                    }
                    resolutionBean = (com.mihoyo.hyperion.video.bean.ResolutionBean) obj;
                    if (resolutionBean == null) {
                        resolutionBean = (com.mihoyo.hyperion.video.bean.ResolutionBean) Ny.S.s3(list);
                    }
                } else {
                    resolutionBean = (com.mihoyo.hyperion.video.bean.ResolutionBean) Ny.S.E2(list);
                }
            }
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "最终选择的清晰度是：" + resolutionBean.getDefinition());
            return resolutionBean;
        }

        public C0083a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @D60.l
    public com.bytedance.playerkit.player.source.Track selectTrack(int i, int i2, @D60.l java.util.List<com.bytedance.playerkit.player.source.Track> list, @D60.l com.bytedance.playerkit.player.source.MediaSource mediaSource) {
        java.lang.Object next;
        com.bytedance.playerkit.player.source.Track next2;
        kotlin.jvm.internal.K.p(list, "tracks");
        kotlin.jvm.internal.K.p(mediaSource, "source");
        java.util.List<com.bytedance.playerkit.player.source.Track> list2 = list;
        java.util.Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            com.bytedance.playerkit.player.source.Quality quality = ((com.bytedance.playerkit.player.source.Track) next).getQuality();
            if (kotlin.jvm.internal.K.g(quality != null ? quality.getQualityDesc() : null, Zr.f.a.b())) {
                break;
            }
        }
        com.bytedance.playerkit.player.source.Track track = (com.bytedance.playerkit.player.source.Track) next;
        if (track == null) {
            if (Re.l0.a.o()) {
                java.util.Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next2 = 0;
                        break;
                    }
                    next2 = it2.next();
                    com.bytedance.playerkit.player.source.Quality quality2 = ((com.bytedance.playerkit.player.source.Track) next2).getQuality();
                    if (kotlin.jvm.internal.K.g(quality2 != null ? quality2.getQualityDesc() : null, "1080P")) {
                        break;
                    }
                }
                track = next2;
                if (track == null) {
                    track = (com.bytedance.playerkit.player.source.Track) Ny.S.s3(list);
                }
            } else {
                track = (com.bytedance.playerkit.player.source.Track) Ny.S.E2(list);
            }
        }
        com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
        com.bytedance.playerkit.player.source.Quality quality3 = track.getQuality();
        logUtils.d(Zr.h.b, "最终选择的清晰度是：" + (quality3 != null ? quality3.getQualityDesc() : null));
        return track;
    }
}
