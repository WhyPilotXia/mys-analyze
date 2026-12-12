package M20;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class d {
    private static final /* synthetic */ M20.d[] $VALUES;
    public static final M20.d IN_MEMORY;
    public static final M20.d TEMP_FILE;

    public enum a extends M20.d {
        public a(java.lang.String str, int i) {
            super(str, i, null);
        }

        @Override // M20.d
        public M20.f newStreamBridge() {
            return new M20.a();
        }
    }

    static {
        M20.d.a aVar = new M20.d.a("IN_MEMORY", 0);
        IN_MEMORY = aVar;
        M20.d dVar = new M20.d("TEMP_FILE", 1) { // from class: M20.d.b
            {
                M20.d.a aVar2 = null;
            }

            @Override // M20.d
            public M20.f newStreamBridge() throws java.io.IOException {
                return new M20.g();
            }
        };
        TEMP_FILE = dVar;
        $VALUES = new M20.d[]{aVar, dVar};
    }

    private d(java.lang.String str, int i) {
    }

    public static M20.d valueOf(java.lang.String str) {
        return (M20.d) java.lang.Enum.valueOf(M20.d.class, str);
    }

    public static M20.d[] values() {
        return (M20.d[]) $VALUES.clone();
    }

    public abstract M20.f newStreamBridge() throws java.io.IOException;

    public /* synthetic */ d(java.lang.String str, int i, M20.d.a aVar) {
        this(str, i);
    }
}
