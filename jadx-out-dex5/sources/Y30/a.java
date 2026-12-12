package Y30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a {
    public static java.lang.Object a(java.lang.Object obj) throws java.lang.CloneNotSupportedException {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof java.lang.Cloneable)) {
            throw new java.lang.CloneNotSupportedException();
        }
        try {
            try {
                return obj.getClass().getMethod("clone", null).invoke(obj, null);
            } catch (java.lang.IllegalAccessException e) {
                throw new java.lang.IllegalAccessError(e.getMessage());
            } catch (java.lang.reflect.InvocationTargetException e2) {
                java.lang.Throwable cause = e2.getCause();
                if (cause instanceof java.lang.CloneNotSupportedException) {
                    throw ((java.lang.CloneNotSupportedException) cause);
                }
                throw new java.lang.Error("Unexpected exception", cause);
            }
        } catch (java.lang.NoSuchMethodException e3) {
            throw new java.lang.NoSuchMethodError(e3.getMessage());
        }
    }
}
