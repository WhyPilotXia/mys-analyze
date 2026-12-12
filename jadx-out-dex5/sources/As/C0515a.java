package as;

@x0.v(parameters = 1)
@kotlin.jvm.internal.r0({"SMAP\nPostVideoUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostVideoUtil.kt\ncom/mihoyo/hyperion/video/utils/PostVideoUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,158:1\n1869#2,2:159\n1869#2,2:161\n*S KotlinDebug\n*F\n+ 1 PostVideoUtil.kt\ncom/mihoyo/hyperion/video/utils/PostVideoUtil\n*L\n52#1:159,2\n106#1:161,2\n*E\n"})
/* renamed from: as.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0515a {

    @D60.l
    public static final as.C0515a a = new as.C0515a();
    public static final int b = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: as.a$a, reason: collision with other inner class name */
    public static final class EnumC0085a {
        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
        private static final /* synthetic */ as.C0515a.EnumC0085a[] $VALUES;

        @D60.l
        private final java.lang.String tag;
        public static final as.C0515a.EnumC0085a FEED = new as.C0515a.EnumC0085a("FEED", 0, "feed");
        public static final as.C0515a.EnumC0085a MIX_POST = new as.C0515a.EnumC0085a("MIX_POST", 1, "mix_post");
        public static final as.C0515a.EnumC0085a VIDEO_POST = new as.C0515a.EnumC0085a("VIDEO_POST", 2, "video_post");
        public static final as.C0515a.EnumC0085a RESERVE_GAME = new as.C0515a.EnumC0085a("RESERVE_GAME", 3, "reserve_game");

        private static final /* synthetic */ as.C0515a.EnumC0085a[] $values() {
            return new as.C0515a.EnumC0085a[]{FEED, MIX_POST, VIDEO_POST, RESERVE_GAME};
        }

        static {
            as.C0515a.EnumC0085a[] enumC0085aArr$values = $values();
            $VALUES = enumC0085aArr$values;
            $ENTRIES = az.b.c(enumC0085aArr$values);
        }

        private EnumC0085a(java.lang.String str, int i, java.lang.String str2) {
            this.tag = str2;
        }

        @D60.l
        public static kotlin.enums.EnumEntries<as.C0515a.EnumC0085a> getEntries() {
            return $ENTRIES;
        }

        public static as.C0515a.EnumC0085a valueOf(java.lang.String str) {
            return (as.C0515a.EnumC0085a) java.lang.Enum.valueOf(as.C0515a.EnumC0085a.class, str);
        }

        public static as.C0515a.EnumC0085a[] values() {
            return (as.C0515a.EnumC0085a[]) $VALUES.clone();
        }

        @D60.l
        public final java.lang.String getTag() {
            return this.tag;
        }
    }

    public static /* synthetic */ com.bytedance.playerkit.player.source.MediaSource c(as.C0515a c0515a, com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean, as.C0515a.EnumC0085a enumC0085a, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            str = "";
        }
        return c0515a.b(localVideoInfoBean, enumC0085a, str);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @D60.l
    public final com.bytedance.playerkit.player.source.MediaSource a(@D60.l com.mihoyo.hyperion.model.bean.common.PostCardBean postCardBean) {
        kotlin.jvm.internal.K.p(postCardBean, "postCardBean");
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean = (com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) Ny.S.E2(postCardBean.getVideoList());
        com.bytedance.playerkit.player.source.MediaSource mediaSource = new com.bytedance.playerkit.player.source.MediaSource(postCardBean.getPost().getPostId(), 0);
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

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @D60.l
    public final com.bytedance.playerkit.player.source.MediaSource b(@D60.l com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean, @D60.l as.C0515a.EnumC0085a enumC0085a, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(localVideoInfoBean, com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO);
        kotlin.jvm.internal.K.p(enumC0085a, e60.C0805v.i);
        kotlin.jvm.internal.K.p(str, "subtag");
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video = localVideoInfoBean.getVideo();
        com.bytedance.playerkit.player.source.MediaSource mediaSource = new com.bytedance.playerkit.player.source.MediaSource(localVideoInfoBean.getPostId(), 0);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean : video.getResolutionList()) {
            com.bytedance.playerkit.player.source.Track track = new com.bytedance.playerkit.player.source.Track();
            track.setTrackType(1);
            track.setUrl(resolutionBean.getUrl());
            track.setFileHash(Zr.a.a.b(resolutionBean.getUrl()));
            track.setDuration(video.getDuration());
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
        mediaSource.setDuration(video.getDuration());
        mediaSource.putExtra(com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO, localVideoInfoBean.getVideo());
        mediaSource.putExtra("extra_volc_config", d(enumC0085a, str));
        return mediaSource;
    }

    @D60.l
    public final com.bytedance.playerkit.player.volcengine.VolcConfig d(@D60.l as.C0515a.EnumC0085a enumC0085a, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(enumC0085a, e60.C0805v.i);
        kotlin.jvm.internal.K.p(str, "subtag");
        com.bytedance.playerkit.player.volcengine.VolcConfig volcConfig = new com.bytedance.playerkit.player.volcengine.VolcConfig();
        volcConfig.tag = enumC0085a.getTag();
        volcConfig.subTag = str;
        return volcConfig;
    }
}
