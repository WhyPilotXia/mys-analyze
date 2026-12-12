package E60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e extends java.lang.RuntimeException {
    public e(java.io.IOException iOException) {
        super(iOException);
    }

    public java.io.IOException a() {
        return (java.io.IOException) getCause();
    }

    public e(java.lang.String str) {
        super(new java.io.IOException(str));
    }
}
