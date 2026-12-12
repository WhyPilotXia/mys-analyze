package f50;

@Lw.m
@Mw.d("base::android")
/* renamed from: f50.l, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0908l extends org.chromium.base.FeatureMap {
    public static final f50.C0908l a = new f50.C0908l();

    /* renamed from: f50.l$a */
    public interface a {
        long a();
    }

    public static f50.C0908l a() {
        return a;
    }

    public static boolean c(java.lang.String featureName) {
        return a().isEnabledInNative(featureName);
    }

    public long b() {
        return f50.C0910m.b().a();
    }
}
