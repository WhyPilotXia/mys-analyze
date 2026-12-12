package F60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g extends java.lang.IllegalArgumentException {
    public static final java.lang.String a = F60.f.class.getName();

    public g(java.lang.String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public synchronized java.lang.Throwable fillInStackTrace() {
        try {
            super.fillInStackTrace();
            java.lang.StackTraceElement[] stackTrace = getStackTrace();
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.lang.StackTraceElement stackTraceElement : stackTrace) {
                if (!stackTraceElement.getClassName().equals(a)) {
                    arrayList.add(stackTraceElement);
                }
            }
            setStackTrace((java.lang.StackTraceElement[]) arrayList.toArray(new java.lang.StackTraceElement[0]));
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this;
    }
}
