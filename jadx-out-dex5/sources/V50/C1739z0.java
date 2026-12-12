package v50;

@i.n0
/* renamed from: v50.z0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1739z0 {
    public static java.util.Map<java.lang.String, java.lang.String> a;

    /* renamed from: v50.z0$a */
    public static final class a implements java.lang.AutoCloseable {
        public static final /* synthetic */ boolean a = false;

        public a(java.util.Map<java.lang.String, java.lang.String> overrides) {
            v50.C1739z0.a = overrides;
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            v50.C1739z0.a = null;
        }
    }

    public static java.lang.String c(java.lang.String key, java.lang.String def) {
        java.util.Map<java.lang.String, java.lang.String> map = a;
        if (map == null) {
            return android.os.SystemProperties.get(key, def);
        }
        java.lang.String str = map.get(key);
        return str != null ? str : def;
    }
}
