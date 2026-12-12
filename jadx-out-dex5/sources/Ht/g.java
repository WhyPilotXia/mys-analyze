package ht;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class g {

    @D60.l
    public static final ht.g a = new ht.g();

    @D60.l
    public static final java.lang.String b = "MHYCrashScene";

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {
        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
        private static final /* synthetic */ ht.g.a[] $VALUES;

        @D60.l
        public static final ht.g.a.C0133a Companion;

        @D60.l
        private final java.lang.String value;
        public static final ht.g.a REACT_NATIVE_SYSTEM_INIT = new ht.g.a("REACT_NATIVE_SYSTEM_INIT", 0, "react_native_system_init");
        public static final ht.g.a REACT_NATIVE_CONTAINER_INIT = new ht.g.a("REACT_NATIVE_CONTAINER_INIT", 1, "react_native_container");
        public static final ht.g.a REACT_NATIVE_JS = new ht.g.a("REACT_NATIVE_JS", 2, "react_native_js");
        public static final ht.g.a REACT_NATIVE_NATIVE = new ht.g.a("REACT_NATIVE_NATIVE", 3, "react_native_native");
        public static final ht.g.a REACT_NATIVE_UNKNOWN = new ht.g.a("REACT_NATIVE_UNKNOWN", 4, "react_native_unknown");

        @kotlin.jvm.internal.r0({"SMAP\nMHYReactExceptionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MHYReactExceptionManager.kt\ncom/mihoyo/reactlibrary/utils/MHYReactExceptionManager$MHYReactCrashScene$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,35:1\n1#2:36\n*E\n"})
        /* renamed from: ht.g$a$a, reason: collision with other inner class name */
        public static final class C0133a {
            public /* synthetic */ C0133a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @D60.l
            public final ht.g.a a(@D60.l java.lang.String str) {
                java.lang.Object next;
                kotlin.jvm.internal.K.p(str, "value");
                java.util.Iterator it = ht.g.a.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (kotlin.jvm.internal.K.g(((ht.g.a) next).getValue(), str)) {
                        break;
                    }
                }
                ht.g.a aVar = (ht.g.a) next;
                return aVar == null ? ht.g.a.REACT_NATIVE_UNKNOWN : aVar;
            }

            public C0133a() {
            }
        }

        private static final /* synthetic */ ht.g.a[] $values() {
            return new ht.g.a[]{REACT_NATIVE_SYSTEM_INIT, REACT_NATIVE_CONTAINER_INIT, REACT_NATIVE_JS, REACT_NATIVE_NATIVE, REACT_NATIVE_UNKNOWN};
        }

        static {
            ht.g.a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = az.b.c(aVarArr$values);
            Companion = new ht.g.a.C0133a(null);
        }

        private a(java.lang.String str, int i, java.lang.String str2) {
            this.value = str2;
        }

        @D60.l
        public static kotlin.enums.EnumEntries<ht.g.a> getEntries() {
            return $ENTRIES;
        }

        public static ht.g.a valueOf(java.lang.String str) {
            return (ht.g.a) java.lang.Enum.valueOf(ht.g.a.class, str);
        }

        public static ht.g.a[] values() {
            return (ht.g.a[]) $VALUES.clone();
        }

        @D60.l
        public final java.lang.String getValue() {
            return this.value;
        }
    }

    public final void a(@D60.m android.content.Context context, @D60.l ht.g.a aVar, @D60.l java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(aVar, "scene");
        kotlin.jvm.internal.K.p(th, "exception");
        gt.InterfaceC0978b interfaceC0978bB = et.C0843B.a.b();
        if (interfaceC0978bB != null) {
            interfaceC0978bB.a(context, th, Ny.o0.M(new Ky.V[]{Ky.r0.a(b, aVar.getValue())}));
        }
    }
}
