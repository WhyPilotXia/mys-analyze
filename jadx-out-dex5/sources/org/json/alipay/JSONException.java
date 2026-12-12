package org.json.alipay;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class JSONException extends java.lang.Exception {
    public java.lang.Throwable cause;

    public JSONException(java.lang.String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public java.lang.Throwable getCause() {
        return this.cause;
    }

    public JSONException(java.lang.Throwable th) {
        super(th.getMessage());
        this.cause = th;
    }
}
