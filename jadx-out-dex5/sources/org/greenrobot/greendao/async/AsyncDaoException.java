package org.greenrobot.greendao.async;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class AsyncDaoException extends org.greenrobot.greendao.DaoException {
    private static final long serialVersionUID = 5872157552005102382L;
    private final org.greenrobot.greendao.async.AsyncOperation failedOperation;

    public AsyncDaoException(org.greenrobot.greendao.async.AsyncOperation asyncOperation, java.lang.Throwable th) {
        super(th);
        this.failedOperation = asyncOperation;
    }

    public org.greenrobot.greendao.async.AsyncOperation getFailedOperation() {
        return this.failedOperation;
    }
}
