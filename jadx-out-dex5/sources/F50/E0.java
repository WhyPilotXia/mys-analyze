package f50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class E0 extends f50.AbstractC0885Z {
    public java.lang.Boolean e;

    public E0(org.chromium.base.FeatureMap featureMap, java.lang.String featureName) {
        super(featureMap, featureName);
    }

    @Override // f50.AbstractC0885Z
    public void b() {
        this.e = null;
    }

    @Override // f50.AbstractC0885Z
    public boolean e() {
        java.lang.Boolean bool = this.e;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (org.chromium.base.FeatureOverrides.hasTestFeature(this.b)) {
            return this.a.isEnabledInNative(this.b);
        }
        java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(this.a.isEnabledInNative(this.b));
        this.e = boolValueOf;
        return boolValueOf.booleanValue();
    }
}
