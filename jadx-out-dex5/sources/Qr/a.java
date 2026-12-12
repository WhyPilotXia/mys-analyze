package Qr;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a implements com.bytedance.playerkit.player.playback.PlayerPool {
    public static final int c = 2;

    @D60.l
    public static final Qr.a a = new Qr.a();
    public static final java.util.Map<java.lang.String, com.bytedance.playerkit.player.Player> b = java.util.Collections.synchronizedMap(new java.util.LinkedHashMap());
    public static final int d = 8;

    /* renamed from: Qr.a$a, reason: collision with other inner class name */
    public static final class C0060a implements com.bytedance.playerkit.utils.event.Dispatcher.EventListener {
        public final /* synthetic */ com.bytedance.playerkit.player.source.MediaSource a;

        public C0060a(com.bytedance.playerkit.player.source.MediaSource mediaSource) {
            this.a = mediaSource;
        }

        public void onEvent(com.bytedance.playerkit.utils.event.Event event) {
            kotlin.jvm.internal.K.p(event, "event");
            if (event.code() == 1006) {
                ((com.bytedance.playerkit.player.Player) event.owner(com.bytedance.playerkit.player.Player.class)).removePlayerListener(this);
                Qr.a.a.d(this.a);
            }
        }
    }

    @D60.l
    public com.bytedance.playerkit.player.Player acquire(@D60.l com.bytedance.playerkit.player.source.MediaSource mediaSource, @D60.l com.bytedance.playerkit.player.Player.Factory factory) {
        kotlin.jvm.internal.K.p(mediaSource, "source");
        kotlin.jvm.internal.K.p(factory, "factory");
        com.bytedance.playerkit.player.Player playerB = get(mediaSource);
        if (playerB != null && (playerB.isError() || playerB.isReleased())) {
            recycle(playerB);
            playerB = null;
        }
        if (playerB == null) {
            playerB = b(mediaSource, factory);
        }
        com.bytedance.playerkit.utils.L.d(this, "acquire", new java.lang.Object[]{mediaSource, playerB});
        return playerB;
    }

    public final com.bytedance.playerkit.player.Player b(com.bytedance.playerkit.player.source.MediaSource mediaSource, com.bytedance.playerkit.player.Player.Factory factory) {
        com.bytedance.playerkit.player.Player playerCreate = factory.create(mediaSource);
        playerCreate.addPlayerListener(new Qr.a.C0060a(mediaSource));
        com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
        java.util.Map<java.lang.String, com.bytedance.playerkit.player.Player> map = b;
        logUtils.d(Zr.h.b, " dsafdsaf MiHoYoSinglePlayerPool create mAcquiredPlayers: " + map);
        kotlin.jvm.internal.K.o(map, "mAcquiredPlayers");
        if (!map.isEmpty() && map.size() >= 2) {
            kotlin.jvm.internal.K.o(map, "mAcquiredPlayers");
            synchronized (map) {
                try {
                    java.lang.String str = (java.lang.String) Ny.S.H2(map.keySet());
                    if (str != null) {
                        com.bytedance.playerkit.player.Player player = map.get(str);
                        logUtils.d(Zr.h.b, " dsafdsaf MiHoYoSinglePlayerPool create firstPlayer 释放了: " + player);
                        if (player != null) {
                            player.release();
                        }
                        map.remove(str);
                    }
                    Ky.N0 n0 = Ky.N0.a;
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
        logUtils.d(Zr.h.b, " dsafdsaf MiHoYoSinglePlayerPool create mAcquiredPlayers foreach 释放完: " + map + "，新生成的player:" + playerCreate);
        kotlin.jvm.internal.K.o(map, "mAcquiredPlayers");
        map.put(c(mediaSource), playerCreate);
        kotlin.jvm.internal.K.m(playerCreate);
        return playerCreate;
    }

    public final java.lang.String c(com.bytedance.playerkit.player.source.MediaSource mediaSource) {
        return mediaSource.getUniqueId();
    }

    public final void d(com.bytedance.playerkit.player.source.MediaSource mediaSource) {
        com.bytedance.playerkit.player.Player playerRemove = b.remove(c(mediaSource));
        if (playerRemove != null) {
            com.bytedance.playerkit.utils.L.d(this, "recycle by player", new java.lang.Object[]{mediaSource, playerRemove});
        }
    }

    @D60.m
    public com.bytedance.playerkit.player.Player get(@D60.l com.bytedance.playerkit.player.source.MediaSource mediaSource) {
        kotlin.jvm.internal.K.p(mediaSource, "source");
        return b.get(c(mediaSource));
    }

    public void recycle(@D60.l com.bytedance.playerkit.player.Player player) {
        kotlin.jvm.internal.K.p(player, "player");
        com.bytedance.playerkit.utils.L.d(this, "recycle", new java.lang.Object[]{player.getDataSource(), player});
        java.util.Map<java.lang.String, com.bytedance.playerkit.player.Player> map = b;
        kotlin.jvm.internal.K.o(map, "mAcquiredPlayers");
        synchronized (map) {
            try {
                for (java.util.Map.Entry entry : new java.util.LinkedHashMap(map).entrySet()) {
                    java.lang.String str = (java.lang.String) entry.getKey();
                    if (((com.bytedance.playerkit.player.Player) entry.getValue()) == player) {
                        b.remove(str);
                    }
                }
                Ky.N0 n0 = Ky.N0.a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        player.release();
    }
}
