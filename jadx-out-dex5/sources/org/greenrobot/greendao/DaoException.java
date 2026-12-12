package org.greenrobot.greendao;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class DaoException extends android.database.SQLException {
    private static final long serialVersionUID = -5877937327907457779L;

    public DaoException() {
    }

    public void safeInitCause(java.lang.Throwable th) {
        try {
            initCause(th);
        } catch (java.lang.Throwable th2) {
            org.greenrobot.greendao.DaoLog.e("Could not set initial cause", th2);
            org.greenrobot.greendao.DaoLog.e("Initial cause is:", th);
        }
    }

    public DaoException(java.lang.String str) {
        super(str);
    }

    public DaoException(java.lang.String str, java.lang.Throwable th) {
        super(str);
        safeInitCause(th);
    }

    public DaoException(java.lang.Throwable th) {
        safeInitCause(th);
    }
}
