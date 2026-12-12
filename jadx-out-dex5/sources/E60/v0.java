package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class v0 {

    public enum a implements e60.r.a {
        YES("true"),
        ON_DEMAND("on-demand"),
        NO("false");

        private final java.lang.String configValue;

        a(java.lang.String str) {
            this.configValue = str;
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static e60.v0.a[] valuesCustom() {
            e60.v0.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            e60.v0.a[] aVarArr = new e60.v0.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }

        @Override // e60.r.a
        public boolean matchConfigValue(java.lang.String str) {
            if (v60.e0.e(str)) {
                return false;
            }
            java.lang.String strReplace = str.replace(Y30.f.h, '_');
            return name().equalsIgnoreCase(strReplace) || this.configValue.equalsIgnoreCase(strReplace);
        }

        @Override // e60.r.a
        public java.lang.String toConfigValue() {
            return this.configValue;
        }
    }
}
