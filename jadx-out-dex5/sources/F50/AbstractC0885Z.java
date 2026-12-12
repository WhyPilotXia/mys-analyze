package f50;

@Lw.m
@javax.annotation.concurrent.NotThreadSafe
/* renamed from: f50.Z, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0885Z {
    public static java.util.HashMap<java.lang.String, f50.AbstractC0885Z> c = new java.util.HashMap<>();
    public static final /* synthetic */ boolean d = false;
    public final org.chromium.base.FeatureMap a;
    public final java.lang.String b;

    public AbstractC0885Z(org.chromium.base.FeatureMap featureMap, java.lang.String featureName) {
        this.a = featureMap;
        this.b = featureName;
        if (Kw.a.h) {
            c.put(featureName, this);
        }
    }

    public static void g() {
        java.util.Iterator<f50.AbstractC0885Z> it = c.values().iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public static void h() {
        final java.util.HashMap<java.lang.String, f50.AbstractC0885Z> map = c;
        c = new java.util.HashMap<>();
        f50.N0.h(new java.lang.Runnable() { // from class: f50.Y
            @Override // java.lang.Runnable
            public final void run() {
                f50.AbstractC0885Z.c = map;
            }
        });
    }

    public abstract void b();

    public org.chromium.base.FeatureMap c() {
        return this.a;
    }

    public java.lang.String d() {
        return this.b;
    }

    public abstract boolean e();
}
