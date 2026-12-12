package As;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface c {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {
        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
        private static final /* synthetic */ As.c.a[] $VALUES;

        @D60.l
        public static final As.c.a.C0001a Companion;
        private final int id;

        @D60.l
        private final qq.a.a trackActionType;
        public static final As.c.a UNKNOWN = new As.c.a("UNKNOWN", 0, -1, qq.a.a.UNRECOGNIZED);
        public static final As.c.a CLICK = new As.c.a("CLICK", 1, 0, qq.a.a.click);
        public static final As.c.a IMPRESSION = new As.c.a("IMPRESSION", 2, 1, qq.a.a.impression);
        public static final As.c.a PAGE_VIEW = new As.c.a("PAGE_VIEW", 3, 2, qq.a.a.pageview);
        public static final As.c.a PAGE_HIDE = new As.c.a("PAGE_HIDE", 4, 3, qq.a.a.pagehide);
        public static final As.c.a REFRESH = new As.c.a("REFRESH", 5, 4, qq.a.a.refresh);
        public static final As.c.a LOAD_MORE = new As.c.a("LOAD_MORE", 6, 5, qq.a.a.loadmore);
        public static final As.c.a FOREGROUND = new As.c.a("FOREGROUND", 7, 6, qq.a.a.foreground);
        public static final As.c.a BACKGROUND = new As.c.a("BACKGROUND", 8, 7, qq.a.a.background);

        @kotlin.jvm.internal.r0({"SMAP\nWebHostTrackCallback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebHostTrackCallback.kt\ncom/mihoyo/hyperion/web2/util/WebHostTrackCallback$TrackType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,83:1\n1#2:84\n*E\n"})
        /* renamed from: As.c$a$a, reason: collision with other inner class name */
        public static final class C0001a {
            public /* synthetic */ C0001a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @D60.l
            public final As.c.a a(int i, int i2) {
                As.c.a aVar;
                As.c.a aVar2;
                As.c.a[] aVarArrValues = As.c.a.values();
                int length = aVarArrValues.length;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    aVar = null;
                    if (i4 >= length) {
                        aVar2 = null;
                        break;
                    }
                    aVar2 = aVarArrValues[i4];
                    if (aVar2.getId() == i) {
                        break;
                    }
                    i4++;
                }
                if (aVar2 == null) {
                    aVar2 = As.c.a.UNKNOWN;
                }
                if (aVar2 != As.c.a.UNKNOWN) {
                    return aVar2;
                }
                As.c.a[] aVarArrValues2 = As.c.a.values();
                int length2 = aVarArrValues2.length;
                while (true) {
                    if (i3 >= length2) {
                        break;
                    }
                    As.c.a aVar3 = aVarArrValues2[i3];
                    if (aVar3.getId() == i2) {
                        aVar = aVar3;
                        break;
                    }
                    i3++;
                }
                return aVar == null ? As.c.a.UNKNOWN : aVar;
            }

            public C0001a() {
            }
        }

        private static final /* synthetic */ As.c.a[] $values() {
            return new As.c.a[]{UNKNOWN, CLICK, IMPRESSION, PAGE_VIEW, PAGE_HIDE, REFRESH, LOAD_MORE, FOREGROUND, BACKGROUND};
        }

        static {
            As.c.a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = az.b.c(aVarArr$values);
            Companion = new As.c.a.C0001a(null);
        }

        private a(java.lang.String str, int i, int i2, qq.a.a aVar) {
            this.id = i2;
            this.trackActionType = aVar;
        }

        @D60.l
        public static kotlin.enums.EnumEntries<As.c.a> getEntries() {
            return $ENTRIES;
        }

        public static As.c.a valueOf(java.lang.String str) {
            return (As.c.a) java.lang.Enum.valueOf(As.c.a.class, str);
        }

        public static As.c.a[] values() {
            return (As.c.a[]) $VALUES.clone();
        }

        public final int getId() {
            return this.id;
        }

        @D60.l
        public final qq.a.a getTrackActionType() {
            return this.trackActionType;
        }
    }

    void u(@D60.l As.c.a aVar, @D60.l com.mihoyo.hyperion.web2.bean.PageInfo pageInfo, @D60.l com.mihoyo.hyperion.web2.bean.EventInfo eventInfo, @D60.l com.mihoyo.hyperion.web2.bean.CommonInfo commonInfo);
}
