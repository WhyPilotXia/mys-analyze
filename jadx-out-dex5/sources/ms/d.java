package ms;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d {
    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
    private static final /* synthetic */ ms.d[] $VALUES;

    @D60.l
    public static final ms.d.a Companion;
    private final int icon;

    @D60.l
    private final java.lang.String key;
    private final int linkIcon;
    public static final ms.d INVALID = new ms.d("INVALID", 0, "RoomTypeInvalid", zi.b.h.a5, zi.b.h.V4);
    public static final ms.d CHAT = new ms.d("CHAT", 1, "RoomTypeChatRoom", zi.b.h.Z4, zi.b.h.V4);
    public static final ms.d VOICE = new ms.d("VOICE", 2, "RoomTypeTalkingRoom", zi.b.h.e5, zi.b.h.f5);
    public static final ms.d POST = new ms.d("POST", 3, "RoomTypePostRoom", zi.b.h.c5, zi.b.h.X4);
    public static final ms.d SCENE = new ms.d("SCENE", 4, "RoomTypeSceneRoom", zi.b.h.d5, zi.b.h.Y4);
    public static final ms.d LIVE = new ms.d("LIVE", 5, "RoomTypeLiveRoom", zi.b.h.b5, zi.b.h.W4);

    @kotlin.jvm.internal.r0({"SMAP\nRoomType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomType.kt\ncom/mihoyo/hyperion/villa/RoomType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final ms.d a(@D60.l java.lang.String str) {
            ms.d dVar;
            kotlin.jvm.internal.K.p(str, "key");
            ms.d[] dVarArrValues = ms.d.values();
            int length = dVarArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    dVar = null;
                    break;
                }
                dVar = dVarArrValues[i];
                if (kotlin.jvm.internal.K.g(dVar.getKey(), str)) {
                    break;
                }
                i++;
            }
            return dVar == null ? ms.d.INVALID : dVar;
        }

        public final boolean b(@D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "key");
            if (kotlin.jvm.internal.K.g(str, ms.d.CHAT.getKey()) || kotlin.jvm.internal.K.g(str, ms.d.VOICE.getKey()) || kotlin.jvm.internal.K.g(str, ms.d.POST.getKey()) || kotlin.jvm.internal.K.g(str, ms.d.SCENE.getKey()) || kotlin.jvm.internal.K.g(str, ms.d.LIVE.getKey())) {
                return true;
            }
            kotlin.jvm.internal.K.g(str, ms.d.INVALID.getKey());
            return false;
        }

        public a() {
        }
    }

    private static final /* synthetic */ ms.d[] $values() {
        return new ms.d[]{INVALID, CHAT, VOICE, POST, SCENE, LIVE};
    }

    static {
        ms.d[] dVarArr$values = $values();
        $VALUES = dVarArr$values;
        $ENTRIES = az.b.c(dVarArr$values);
        Companion = new ms.d.a(null);
    }

    private d(java.lang.String str, int i, java.lang.String str2, int i2, int i3) {
        this.key = str2;
        this.icon = i2;
        this.linkIcon = i3;
    }

    @D60.l
    public static kotlin.enums.EnumEntries<ms.d> getEntries() {
        return $ENTRIES;
    }

    public static ms.d valueOf(java.lang.String str) {
        return (ms.d) java.lang.Enum.valueOf(ms.d.class, str);
    }

    public static ms.d[] values() {
        return (ms.d[]) $VALUES.clone();
    }

    public final int getIcon() {
        return this.icon;
    }

    @D60.l
    public final java.lang.String getKey() {
        return this.key;
    }

    public final int getLinkIcon() {
        return this.linkIcon;
    }

    public final boolean theSame(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "k");
        return kotlin.jvm.internal.K.g(this.key, str);
    }
}
