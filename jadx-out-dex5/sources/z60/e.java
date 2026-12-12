package z60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e implements z60.c.b {
    @Override // z60.c.b
    public void a(java.lang.String str) {
        java.lang.System.loadLibrary(str);
    }

    @Override // z60.c.b
    public java.lang.String b(java.lang.String str) {
        return str.substring(3, str.length() - 3);
    }

    @Override // z60.c.b
    public void c(java.lang.String str) {
        java.lang.System.load(str);
    }

    @Override // z60.c.b
    public java.lang.String d(java.lang.String str) {
        return (str.startsWith("lib") && str.endsWith(".so")) ? str : java.lang.System.mapLibraryName(str);
    }

    @Override // z60.c.b
    public java.lang.String[] a() {
        java.lang.String[] strArr = android.os.Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        java.lang.String str = android.os.Build.CPU_ABI2;
        return !z60.f.a(str) ? new java.lang.String[]{android.os.Build.CPU_ABI, str} : new java.lang.String[]{android.os.Build.CPU_ABI};
    }
}
