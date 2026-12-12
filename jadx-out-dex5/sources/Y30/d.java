package Y30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d implements Y30.c {
    public final java.lang.reflect.Method a;

    public d() throws java.lang.ClassNotFoundException {
        try {
            this.a = java.lang.Class.forName("java.net.IDN").getMethod("toUnicode", java.lang.String.class);
        } catch (java.lang.NoSuchMethodException e) {
            throw new java.lang.IllegalStateException(e.getMessage(), e);
        } catch (java.lang.SecurityException e2) {
            throw new java.lang.IllegalStateException(e2.getMessage(), e2);
        }
    }

    @Override // Y30.c
    public java.lang.String a(java.lang.String str) {
        try {
            return (java.lang.String) this.a.invoke(null, str);
        } catch (java.lang.IllegalAccessException e) {
            throw new java.lang.IllegalStateException(e.getMessage(), e);
        } catch (java.lang.reflect.InvocationTargetException e2) {
            java.lang.Throwable cause = e2.getCause();
            throw new java.lang.RuntimeException(cause.getMessage(), cause);
        }
    }
}
