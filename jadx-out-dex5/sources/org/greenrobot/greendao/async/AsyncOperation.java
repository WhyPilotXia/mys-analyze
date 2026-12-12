package org.greenrobot.greendao.async;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class AsyncOperation {
    public static final int FLAG_MERGE_TX = 1;
    public static final int FLAG_STOP_QUEUE_ON_EXCEPTION = 2;
    public static final int FLAG_TRACK_CREATOR_STACKTRACE = 4;
    private volatile boolean completed;
    final java.lang.Exception creatorStacktrace;
    final org.greenrobot.greendao.AbstractDao<java.lang.Object, java.lang.Object> dao;
    private final org.greenrobot.greendao.database.Database database;
    final int flags;
    volatile int mergedOperationsCount;
    final java.lang.Object parameter;
    volatile java.lang.Object result;
    int sequenceNumber;
    volatile java.lang.Throwable throwable;
    volatile long timeCompleted;
    volatile long timeStarted;
    final org.greenrobot.greendao.async.AsyncOperation.OperationType type;

    public enum OperationType {
        Insert,
        InsertInTxIterable,
        InsertInTxArray,
        InsertOrReplace,
        InsertOrReplaceInTxIterable,
        InsertOrReplaceInTxArray,
        Update,
        UpdateInTxIterable,
        UpdateInTxArray,
        Delete,
        DeleteInTxIterable,
        DeleteInTxArray,
        DeleteByKey,
        DeleteAll,
        TransactionRunnable,
        TransactionCallable,
        QueryList,
        QueryUnique,
        Load,
        LoadAll,
        Count,
        Refresh
    }

    public AsyncOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType operationType, org.greenrobot.greendao.AbstractDao<?, ?> abstractDao, org.greenrobot.greendao.database.Database database, java.lang.Object obj, int i) {
        this.type = operationType;
        this.flags = i;
        this.dao = abstractDao;
        this.database = database;
        this.parameter = obj;
        this.creatorStacktrace = (i & 4) != 0 ? new java.lang.Exception("AsyncOperation was created here") : null;
    }

    public java.lang.Exception getCreatorStacktrace() {
        return this.creatorStacktrace;
    }

    public org.greenrobot.greendao.database.Database getDatabase() {
        org.greenrobot.greendao.database.Database database = this.database;
        return database != null ? database : this.dao.getDatabase();
    }

    public long getDuration() {
        if (this.timeCompleted != 0) {
            return this.timeCompleted - this.timeStarted;
        }
        throw new org.greenrobot.greendao.DaoException("This operation did not yet complete");
    }

    public int getMergedOperationsCount() {
        return this.mergedOperationsCount;
    }

    public java.lang.Object getParameter() {
        return this.parameter;
    }

    public synchronized java.lang.Object getResult() {
        try {
            if (!this.completed) {
                waitForCompletion();
            }
            if (this.throwable != null) {
                throw new org.greenrobot.greendao.async.AsyncDaoException(this, this.throwable);
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.result;
    }

    public int getSequenceNumber() {
        return this.sequenceNumber;
    }

    public java.lang.Throwable getThrowable() {
        return this.throwable;
    }

    public long getTimeCompleted() {
        return this.timeCompleted;
    }

    public long getTimeStarted() {
        return this.timeStarted;
    }

    public org.greenrobot.greendao.async.AsyncOperation.OperationType getType() {
        return this.type;
    }

    public boolean isCompleted() {
        return this.completed;
    }

    public boolean isCompletedSucessfully() {
        return this.completed && this.throwable == null;
    }

    public boolean isFailed() {
        return this.throwable != null;
    }

    public boolean isMergeTx() {
        return (this.flags & 1) != 0;
    }

    public boolean isMergeableWith(org.greenrobot.greendao.async.AsyncOperation asyncOperation) {
        return asyncOperation != null && isMergeTx() && asyncOperation.isMergeTx() && getDatabase() == asyncOperation.getDatabase();
    }

    public void reset() {
        this.timeStarted = 0L;
        this.timeCompleted = 0L;
        this.completed = false;
        this.throwable = null;
        this.result = null;
        this.mergedOperationsCount = 0;
    }

    public synchronized void setCompleted() {
        this.completed = true;
        notifyAll();
    }

    public void setThrowable(java.lang.Throwable th) {
        this.throwable = th;
    }

    public synchronized java.lang.Object waitForCompletion() {
        while (!this.completed) {
            try {
                wait();
            } catch (java.lang.InterruptedException e) {
                throw new org.greenrobot.greendao.DaoException("Interrupted while waiting for operation to complete", e);
            }
        }
        return this.result;
    }

    public synchronized boolean waitForCompletion(int i) {
        if (!this.completed) {
            try {
                wait(i);
            } catch (java.lang.InterruptedException e) {
                throw new org.greenrobot.greendao.DaoException("Interrupted while waiting for operation to complete", e);
            }
        }
        return this.completed;
    }
}
