package org.slf4j.helpers;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class o {
    public final java.lang.String a;
    public final java.lang.Object[] b;
    public final java.lang.Throwable c;

    public o(java.lang.String str, java.lang.Object[] objArr, java.lang.Throwable th) {
        this.a = str;
        this.b = objArr;
        this.c = th;
    }

    public static java.lang.Throwable d(java.lang.Object[] objArr) {
        if (objArr != null && objArr.length != 0) {
            java.lang.Object obj = objArr[objArr.length - 1];
            if (obj instanceof java.lang.Throwable) {
                return (java.lang.Throwable) obj;
            }
        }
        return null;
    }

    public static org.slf4j.helpers.o e(S60.f fVar) {
        return f(fVar.getMessage(), fVar.d(), fVar.k());
    }

    public static org.slf4j.helpers.o f(java.lang.String str, java.lang.Object[] objArr, java.lang.Throwable th) {
        if (th != null) {
            return new org.slf4j.helpers.o(str, objArr, th);
        }
        if (objArr == null || objArr.length == 0) {
            return new org.slf4j.helpers.o(str, objArr, th);
        }
        java.lang.Throwable thD = d(objArr);
        return thD != null ? new org.slf4j.helpers.o(str, org.slf4j.helpers.i.u(objArr), thD) : new org.slf4j.helpers.o(str, objArr);
    }

    public static java.lang.Object[] g(java.lang.Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            throw new java.lang.IllegalStateException("non-sensical empty or null argument array");
        }
        int length = objArr.length - 1;
        java.lang.Object[] objArr2 = new java.lang.Object[length];
        if (length > 0) {
            java.lang.System.arraycopy(objArr, 0, objArr2, 0, length);
        }
        return objArr2;
    }

    public java.lang.Object[] a() {
        return this.b;
    }

    public java.lang.String b() {
        return this.a;
    }

    public java.lang.Throwable c() {
        return this.c;
    }

    public o(java.lang.String str, java.lang.Object[] objArr) {
        this(str, objArr, null);
    }
}
