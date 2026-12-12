package ms;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class c {
    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
    private static final /* synthetic */ ms.c[] $VALUES;

    @D60.l
    public static final ms.c.a Companion;

    @D60.l
    private final java.lang.String key;
    public static final ms.c UNKNOWN = new ms.c("UNKNOWN", 0, "CHAT_CARD_TYPE_UNKNOWN");
    public static final ms.c VISUAL = new ms.c("VISUAL", 1, "CHAT_CARD_TYPE_VISUAL_ROOM");
    public static final ms.c CHAT = new ms.c("CHAT", 2, "CHAT_CARD_TYPE_CHAT_ROOM");
    public static final ms.c POST = new ms.c("POST", 3, "CHAT_CARD_TYPE_POST_ROOM");
    public static final ms.c VOICE = new ms.c("VOICE", 4, "CHAT_CARD_TYPE_TALKING_ROOM");
    public static final ms.c LIVE = new ms.c("LIVE", 5, "CHAT_CARD_TYPE_LIVE_ROOM");

    @kotlin.jvm.internal.r0({"SMAP\nRoomType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomType.kt\ncom/mihoyo/hyperion/villa/RoomCardType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
    public static final class a {

        /* renamed from: ms.c$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0146a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[ms.d.values().length];
                try {
                    iArr[ms.d.INVALID.ordinal()] = 1;
                } catch (java.lang.NoSuchFieldError unused) {
                }
                try {
                    iArr[ms.d.CHAT.ordinal()] = 2;
                } catch (java.lang.NoSuchFieldError unused2) {
                }
                try {
                    iArr[ms.d.VOICE.ordinal()] = 3;
                } catch (java.lang.NoSuchFieldError unused3) {
                }
                try {
                    iArr[ms.d.POST.ordinal()] = 4;
                } catch (java.lang.NoSuchFieldError unused4) {
                }
                try {
                    iArr[ms.d.SCENE.ordinal()] = 5;
                } catch (java.lang.NoSuchFieldError unused5) {
                }
                try {
                    iArr[ms.d.LIVE.ordinal()] = 6;
                } catch (java.lang.NoSuchFieldError unused6) {
                }
                a = iArr;
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final ms.c a(@D60.l java.lang.String str) {
            ms.c cVar;
            kotlin.jvm.internal.K.p(str, "key");
            ms.c[] cVarArrValues = ms.c.values();
            int length = cVarArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    cVar = null;
                    break;
                }
                cVar = cVarArrValues[i];
                if (kotlin.jvm.internal.K.g(cVar.getKey(), str)) {
                    break;
                }
                i++;
            }
            return cVar == null ? ms.c.UNKNOWN : cVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
        @D60.l
        public final ms.c b(@D60.l ms.d dVar) throws Ky.J {
            kotlin.jvm.internal.K.p(dVar, "roomType");
            switch (ms.c.a.C0146a.a[dVar.ordinal()]) {
                case 1:
                    return ms.c.UNKNOWN;
                case 2:
                    return ms.c.CHAT;
                case 3:
                    return ms.c.VOICE;
                case 4:
                    return ms.c.POST;
                case 5:
                    return ms.c.VISUAL;
                case 6:
                    return ms.c.LIVE;
                default:
                    throw new Ky.J();
            }
        }

        public a() {
        }
    }

    private static final /* synthetic */ ms.c[] $values() {
        return new ms.c[]{UNKNOWN, VISUAL, CHAT, POST, VOICE, LIVE};
    }

    static {
        ms.c[] cVarArr$values = $values();
        $VALUES = cVarArr$values;
        $ENTRIES = az.b.c(cVarArr$values);
        Companion = new ms.c.a(null);
    }

    private c(java.lang.String str, int i, java.lang.String str2) {
        this.key = str2;
    }

    @D60.l
    public static kotlin.enums.EnumEntries<ms.c> getEntries() {
        return $ENTRIES;
    }

    public static ms.c valueOf(java.lang.String str) {
        return (ms.c) java.lang.Enum.valueOf(ms.c.class, str);
    }

    public static ms.c[] values() {
        return (ms.c[]) $VALUES.clone();
    }

    @D60.l
    public final java.lang.String getKey() {
        return this.key;
    }
}
