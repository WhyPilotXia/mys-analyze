package org.greenrobot.greendao.async;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class AsyncSession {
    private final org.greenrobot.greendao.AbstractDaoSession daoSession;
    private final org.greenrobot.greendao.async.AsyncOperationExecutor executor = new org.greenrobot.greendao.async.AsyncOperationExecutor();
    private int sessionFlags;

    public AsyncSession(org.greenrobot.greendao.AbstractDaoSession abstractDaoSession) {
        this.daoSession = abstractDaoSession;
    }

    private <E> org.greenrobot.greendao.async.AsyncOperation enqueEntityOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType operationType, java.lang.Class<E> cls, java.lang.Object obj, int i) {
        org.greenrobot.greendao.async.AsyncOperation asyncOperation = new org.greenrobot.greendao.async.AsyncOperation(operationType, this.daoSession.getDao(cls), null, obj, i | this.sessionFlags);
        this.executor.enqueue(asyncOperation);
        return asyncOperation;
    }

    private org.greenrobot.greendao.async.AsyncOperation enqueueDatabaseOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType operationType, java.lang.Object obj, int i) {
        org.greenrobot.greendao.async.AsyncOperation asyncOperation = new org.greenrobot.greendao.async.AsyncOperation(operationType, null, this.daoSession.getDatabase(), obj, i | this.sessionFlags);
        this.executor.enqueue(asyncOperation);
        return asyncOperation;
    }

    private org.greenrobot.greendao.async.AsyncOperation enqueueEntityOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType operationType, java.lang.Object obj, int i) {
        return enqueEntityOperation(operationType, obj.getClass(), obj, i);
    }

    public org.greenrobot.greendao.async.AsyncOperation callInTx(java.util.concurrent.Callable<?> callable) {
        return callInTx(callable, 0);
    }

    public org.greenrobot.greendao.async.AsyncOperation count(java.lang.Class<?> cls) {
        return count(cls, 0);
    }

    public org.greenrobot.greendao.async.AsyncOperation delete(java.lang.Object obj) {
        return delete(obj, 0);
    }

    public <E> org.greenrobot.greendao.async.AsyncOperation deleteAll(java.lang.Class<E> cls) {
        return deleteAll(cls, 0);
    }

    public org.greenrobot.greendao.async.AsyncOperation deleteByKey(java.lang.Object obj) {
        return deleteByKey(obj, 0);
    }

    public <E> org.greenrobot.greendao.async.AsyncOperation deleteInTx(java.lang.Class<E> cls, E... eArr) {
        return deleteInTx(cls, 0, eArr);
    }

    public org.greenrobot.greendao.async.AsyncOperationListener getListener() {
        return this.executor.getListener();
    }

    public org.greenrobot.greendao.async.AsyncOperationListener getListenerMainThread() {
        return this.executor.getListenerMainThread();
    }

    public int getMaxOperationCountToMerge() {
        return this.executor.getMaxOperationCountToMerge();
    }

    public int getSessionFlags() {
        return this.sessionFlags;
    }

    public int getWaitForMergeMillis() {
        return this.executor.getWaitForMergeMillis();
    }

    public org.greenrobot.greendao.async.AsyncOperation insert(java.lang.Object obj) {
        return insert(obj, 0);
    }

    public <E> org.greenrobot.greendao.async.AsyncOperation insertInTx(java.lang.Class<E> cls, E... eArr) {
        return insertInTx(cls, 0, eArr);
    }

    public org.greenrobot.greendao.async.AsyncOperation insertOrReplace(java.lang.Object obj) {
        return insertOrReplace(obj, 0);
    }

    public <E> org.greenrobot.greendao.async.AsyncOperation insertOrReplaceInTx(java.lang.Class<E> cls, E... eArr) {
        return insertOrReplaceInTx(cls, 0, eArr);
    }

    public boolean isCompleted() {
        return this.executor.isCompleted();
    }

    public org.greenrobot.greendao.async.AsyncOperation load(java.lang.Class<?> cls, java.lang.Object obj) {
        return load(cls, obj, 0);
    }

    public org.greenrobot.greendao.async.AsyncOperation loadAll(java.lang.Class<?> cls) {
        return loadAll(cls, 0);
    }

    public org.greenrobot.greendao.async.AsyncOperation queryList(org.greenrobot.greendao.query.Query<?> query) {
        return queryList(query, 0);
    }

    public org.greenrobot.greendao.async.AsyncOperation queryUnique(org.greenrobot.greendao.query.Query<?> query) {
        return queryUnique(query, 0);
    }

    public org.greenrobot.greendao.async.AsyncOperation refresh(java.lang.Object obj) {
        return refresh(obj, 0);
    }

    public org.greenrobot.greendao.async.AsyncOperation runInTx(java.lang.Runnable runnable) {
        return runInTx(runnable, 0);
    }

    public void setListener(org.greenrobot.greendao.async.AsyncOperationListener asyncOperationListener) {
        this.executor.setListener(asyncOperationListener);
    }

    public void setListenerMainThread(org.greenrobot.greendao.async.AsyncOperationListener asyncOperationListener) {
        this.executor.setListenerMainThread(asyncOperationListener);
    }

    public void setMaxOperationCountToMerge(int i) {
        this.executor.setMaxOperationCountToMerge(i);
    }

    public void setSessionFlags(int i) {
        this.sessionFlags = i;
    }

    public void setWaitForMergeMillis(int i) {
        this.executor.setWaitForMergeMillis(i);
    }

    public org.greenrobot.greendao.async.AsyncOperation update(java.lang.Object obj) {
        return update(obj, 0);
    }

    public <E> org.greenrobot.greendao.async.AsyncOperation updateInTx(java.lang.Class<E> cls, E... eArr) {
        return updateInTx(cls, 0, eArr);
    }

    public void waitForCompletion() {
        this.executor.waitForCompletion();
    }

    public org.greenrobot.greendao.async.AsyncOperation callInTx(java.util.concurrent.Callable<?> callable, int i) {
        return enqueueDatabaseOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.TransactionCallable, callable, i);
    }

    public org.greenrobot.greendao.async.AsyncOperation count(java.lang.Class<?> cls, int i) {
        return enqueEntityOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.Count, cls, null, i);
    }

    public org.greenrobot.greendao.async.AsyncOperation delete(java.lang.Object obj, int i) {
        return enqueueEntityOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.Delete, obj, i);
    }

    public <E> org.greenrobot.greendao.async.AsyncOperation deleteAll(java.lang.Class<E> cls, int i) {
        return enqueEntityOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.DeleteAll, cls, null, i);
    }

    public org.greenrobot.greendao.async.AsyncOperation deleteByKey(java.lang.Object obj, int i) {
        return enqueueEntityOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.DeleteByKey, obj, i);
    }

    public <E> org.greenrobot.greendao.async.AsyncOperation deleteInTx(java.lang.Class<E> cls, int i, E... eArr) {
        return enqueEntityOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.DeleteInTxArray, cls, eArr, i);
    }

    public org.greenrobot.greendao.async.AsyncOperation insert(java.lang.Object obj, int i) {
        return enqueueEntityOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.Insert, obj, i);
    }

    public <E> org.greenrobot.greendao.async.AsyncOperation insertInTx(java.lang.Class<E> cls, int i, E... eArr) {
        return enqueEntityOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.InsertInTxArray, cls, eArr, i);
    }

    public org.greenrobot.greendao.async.AsyncOperation insertOrReplace(java.lang.Object obj, int i) {
        return enqueueEntityOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.InsertOrReplace, obj, i);
    }

    public <E> org.greenrobot.greendao.async.AsyncOperation insertOrReplaceInTx(java.lang.Class<E> cls, int i, E... eArr) {
        return enqueEntityOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.InsertOrReplaceInTxArray, cls, eArr, i);
    }

    public org.greenrobot.greendao.async.AsyncOperation load(java.lang.Class<?> cls, java.lang.Object obj, int i) {
        return enqueEntityOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.Load, cls, obj, i);
    }

    public org.greenrobot.greendao.async.AsyncOperation loadAll(java.lang.Class<?> cls, int i) {
        return enqueEntityOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.LoadAll, cls, null, i);
    }

    public org.greenrobot.greendao.async.AsyncOperation queryList(org.greenrobot.greendao.query.Query<?> query, int i) {
        return enqueueDatabaseOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.QueryList, query, i);
    }

    public org.greenrobot.greendao.async.AsyncOperation queryUnique(org.greenrobot.greendao.query.Query<?> query, int i) {
        return enqueueDatabaseOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.QueryUnique, query, i);
    }

    public org.greenrobot.greendao.async.AsyncOperation refresh(java.lang.Object obj, int i) {
        return enqueueEntityOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.Refresh, obj, i);
    }

    public org.greenrobot.greendao.async.AsyncOperation runInTx(java.lang.Runnable runnable, int i) {
        return enqueueDatabaseOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.TransactionRunnable, runnable, i);
    }

    public org.greenrobot.greendao.async.AsyncOperation update(java.lang.Object obj, int i) {
        return enqueueEntityOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.Update, obj, i);
    }

    public <E> org.greenrobot.greendao.async.AsyncOperation updateInTx(java.lang.Class<E> cls, int i, E... eArr) {
        return enqueEntityOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.UpdateInTxArray, cls, eArr, i);
    }

    public boolean waitForCompletion(int i) {
        return this.executor.waitForCompletion(i);
    }

    public <E> org.greenrobot.greendao.async.AsyncOperation deleteInTx(java.lang.Class<E> cls, java.lang.Iterable<E> iterable) {
        return deleteInTx(cls, iterable, 0);
    }

    public <E> org.greenrobot.greendao.async.AsyncOperation insertInTx(java.lang.Class<E> cls, java.lang.Iterable<E> iterable) {
        return insertInTx(cls, iterable, 0);
    }

    public <E> org.greenrobot.greendao.async.AsyncOperation insertOrReplaceInTx(java.lang.Class<E> cls, java.lang.Iterable<E> iterable) {
        return insertOrReplaceInTx(cls, iterable, 0);
    }

    public <E> org.greenrobot.greendao.async.AsyncOperation updateInTx(java.lang.Class<E> cls, java.lang.Iterable<E> iterable) {
        return updateInTx(cls, iterable, 0);
    }

    public <E> org.greenrobot.greendao.async.AsyncOperation deleteInTx(java.lang.Class<E> cls, java.lang.Iterable<E> iterable, int i) {
        return enqueEntityOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.DeleteInTxIterable, cls, iterable, i);
    }

    public <E> org.greenrobot.greendao.async.AsyncOperation insertInTx(java.lang.Class<E> cls, java.lang.Iterable<E> iterable, int i) {
        return enqueEntityOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.InsertInTxIterable, cls, iterable, i);
    }

    public <E> org.greenrobot.greendao.async.AsyncOperation insertOrReplaceInTx(java.lang.Class<E> cls, java.lang.Iterable<E> iterable, int i) {
        return enqueEntityOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.InsertOrReplaceInTxIterable, cls, iterable, i);
    }

    public <E> org.greenrobot.greendao.async.AsyncOperation updateInTx(java.lang.Class<E> cls, java.lang.Iterable<E> iterable, int i) {
        return enqueEntityOperation(org.greenrobot.greendao.async.AsyncOperation.OperationType.UpdateInTxIterable, cls, iterable, i);
    }
}
