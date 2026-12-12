package m60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum L {
    NONE,
    COMMIT_TIME_DESC,
    TOPO,
    TOPO_KEEP_BRANCH_TOGETHER,
    REVERSE,
    BOUNDARY;

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static m60.L[] valuesCustom() {
        m60.L[] lArrValuesCustom = values();
        int length = lArrValuesCustom.length;
        m60.L[] lArr = new m60.L[length];
        java.lang.System.arraycopy(lArrValuesCustom, 0, lArr, 0, length);
        return lArr;
    }
}
