package org.greenrobot.greendao.async;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
class AsyncOperationExecutor implements java.lang.Runnable, android.os.Handler.Callback {
    private static java.util.concurrent.ExecutorService executorService = java.util.concurrent.Executors.newCachedThreadPool();
    private int countOperationsCompleted;
    private int countOperationsEnqueued;
    private volatile boolean executorRunning;
    private android.os.Handler handlerMainThread;
    private int lastSequenceNumber;
    private volatile org.greenrobot.greendao.async.AsyncOperationListener listener;
    private volatile org.greenrobot.greendao.async.AsyncOperationListener listenerMainThread;
    private final java.util.concurrent.BlockingQueue<org.greenrobot.greendao.async.AsyncOperation> queue = new java.util.concurrent.LinkedBlockingQueue();
    private volatile int maxOperationCountToMerge = 50;
    private volatile int waitForMergeMillis = 50;

    /* renamed from: org.greenrobot.greendao.async.AsyncOperationExecutor$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType;

        static {
            int[] iArr = new int[org.greenrobot.greendao.async.AsyncOperation.OperationType.values().length];
            $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType = iArr;
            try {
                iArr[org.greenrobot.greendao.async.AsyncOperation.OperationType.Delete.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[org.greenrobot.greendao.async.AsyncOperation.OperationType.DeleteInTxIterable.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[org.greenrobot.greendao.async.AsyncOperation.OperationType.DeleteInTxArray.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[org.greenrobot.greendao.async.AsyncOperation.OperationType.Insert.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[org.greenrobot.greendao.async.AsyncOperation.OperationType.InsertInTxIterable.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[org.greenrobot.greendao.async.AsyncOperation.OperationType.InsertInTxArray.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[org.greenrobot.greendao.async.AsyncOperation.OperationType.InsertOrReplace.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[org.greenrobot.greendao.async.AsyncOperation.OperationType.InsertOrReplaceInTxIterable.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[org.greenrobot.greendao.async.AsyncOperation.OperationType.InsertOrReplaceInTxArray.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[org.greenrobot.greendao.async.AsyncOperation.OperationType.Update.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[org.greenrobot.greendao.async.AsyncOperation.OperationType.UpdateInTxIterable.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[org.greenrobot.greendao.async.AsyncOperation.OperationType.UpdateInTxArray.ordinal()] = 12;
            } catch (java.lang.NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[org.greenrobot.greendao.async.AsyncOperation.OperationType.TransactionRunnable.ordinal()] = 13;
            } catch (java.lang.NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[org.greenrobot.greendao.async.AsyncOperation.OperationType.TransactionCallable.ordinal()] = 14;
            } catch (java.lang.NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[org.greenrobot.greendao.async.AsyncOperation.OperationType.QueryList.ordinal()] = 15;
            } catch (java.lang.NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[org.greenrobot.greendao.async.AsyncOperation.OperationType.QueryUnique.ordinal()] = 16;
            } catch (java.lang.NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[org.greenrobot.greendao.async.AsyncOperation.OperationType.DeleteByKey.ordinal()] = 17;
            } catch (java.lang.NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[org.greenrobot.greendao.async.AsyncOperation.OperationType.DeleteAll.ordinal()] = 18;
            } catch (java.lang.NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[org.greenrobot.greendao.async.AsyncOperation.OperationType.Load.ordinal()] = 19;
            } catch (java.lang.NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[org.greenrobot.greendao.async.AsyncOperation.OperationType.LoadAll.ordinal()] = 20;
            } catch (java.lang.NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[org.greenrobot.greendao.async.AsyncOperation.OperationType.Count.ordinal()] = 21;
            } catch (java.lang.NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[org.greenrobot.greendao.async.AsyncOperation.OperationType.Refresh.ordinal()] = 22;
            } catch (java.lang.NoSuchFieldError unused22) {
            }
        }
    }

    private void executeOperation(org.greenrobot.greendao.async.AsyncOperation asyncOperation) {
        asyncOperation.timeStarted = java.lang.System.currentTimeMillis();
        try {
            switch (org.greenrobot.greendao.async.AsyncOperationExecutor.AnonymousClass1.$SwitchMap$org$greenrobot$greendao$async$AsyncOperation$OperationType[asyncOperation.type.ordinal()]) {
                case 1:
                    asyncOperation.dao.delete(asyncOperation.parameter);
                    break;
                case 2:
                    asyncOperation.dao.deleteInTx((java.lang.Iterable<java.lang.Object>) asyncOperation.parameter);
                    break;
                case 3:
                    asyncOperation.dao.deleteInTx((java.lang.Object[]) asyncOperation.parameter);
                    break;
                case 4:
                    asyncOperation.dao.insert(asyncOperation.parameter);
                    break;
                case 5:
                    asyncOperation.dao.insertInTx((java.lang.Iterable<java.lang.Object>) asyncOperation.parameter);
                    break;
                case 6:
                    asyncOperation.dao.insertInTx((java.lang.Object[]) asyncOperation.parameter);
                    break;
                case 7:
                    asyncOperation.dao.insertOrReplace(asyncOperation.parameter);
                    break;
                case 8:
                    asyncOperation.dao.insertOrReplaceInTx((java.lang.Iterable<java.lang.Object>) asyncOperation.parameter);
                    break;
                case 9:
                    asyncOperation.dao.insertOrReplaceInTx((java.lang.Object[]) asyncOperation.parameter);
                    break;
                case 10:
                    asyncOperation.dao.update(asyncOperation.parameter);
                    break;
                case 11:
                    asyncOperation.dao.updateInTx((java.lang.Iterable<java.lang.Object>) asyncOperation.parameter);
                    break;
                case 12:
                    asyncOperation.dao.updateInTx((java.lang.Object[]) asyncOperation.parameter);
                    break;
                case 13:
                    executeTransactionRunnable(asyncOperation);
                    break;
                case 14:
                    executeTransactionCallable(asyncOperation);
                    break;
                case 15:
                    asyncOperation.result = ((org.greenrobot.greendao.query.Query) asyncOperation.parameter).forCurrentThread().list();
                    break;
                case 16:
                    asyncOperation.result = ((org.greenrobot.greendao.query.Query) asyncOperation.parameter).forCurrentThread().unique();
                    break;
                case 17:
                    asyncOperation.dao.deleteByKey(asyncOperation.parameter);
                    break;
                case 18:
                    asyncOperation.dao.deleteAll();
                    break;
                case 19:
                    asyncOperation.result = asyncOperation.dao.load(asyncOperation.parameter);
                    break;
                case 20:
                    asyncOperation.result = asyncOperation.dao.loadAll();
                    break;
                case 21:
                    asyncOperation.result = java.lang.Long.valueOf(asyncOperation.dao.count());
                    break;
                case 22:
                    asyncOperation.dao.refresh(asyncOperation.parameter);
                    break;
                default:
                    throw new org.greenrobot.greendao.DaoException("Unsupported operation: " + asyncOperation.type);
            }
        } catch (java.lang.Throwable th) {
            asyncOperation.throwable = th;
        }
        asyncOperation.timeCompleted = java.lang.System.currentTimeMillis();
    }

    private void executeOperationAndPostCompleted(org.greenrobot.greendao.async.AsyncOperation asyncOperation) {
        executeOperation(asyncOperation);
        handleOperationCompleted(asyncOperation);
    }

    private void executeTransactionCallable(org.greenrobot.greendao.async.AsyncOperation asyncOperation) throws java.lang.Exception {
        org.greenrobot.greendao.database.Database database = asyncOperation.getDatabase();
        database.beginTransaction();
        try {
            asyncOperation.result = ((java.util.concurrent.Callable) asyncOperation.parameter).call();
            database.setTransactionSuccessful();
        } finally {
            database.endTransaction();
        }
    }

    private void executeTransactionRunnable(org.greenrobot.greendao.async.AsyncOperation asyncOperation) {
        org.greenrobot.greendao.database.Database database = asyncOperation.getDatabase();
        database.beginTransaction();
        try {
            ((java.lang.Runnable) asyncOperation.parameter).run();
            database.setTransactionSuccessful();
        } finally {
            database.endTransaction();
        }
    }

    private void handleOperationCompleted(org.greenrobot.greendao.async.AsyncOperation asyncOperation) {
        asyncOperation.setCompleted();
        org.greenrobot.greendao.async.AsyncOperationListener asyncOperationListener = this.listener;
        if (asyncOperationListener != null) {
            asyncOperationListener.onAsyncOperationCompleted(asyncOperation);
        }
        if (this.listenerMainThread != null) {
            if (this.handlerMainThread == null) {
                this.handlerMainThread = new android.os.Handler(android.os.Looper.getMainLooper(), this);
            }
            this.handlerMainThread.sendMessage(this.handlerMainThread.obtainMessage(1, asyncOperation));
        }
        synchronized (this) {
            try {
                int i = this.countOperationsCompleted + 1;
                this.countOperationsCompleted = i;
                if (i == this.countOperationsEnqueued) {
                    notifyAll();
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private void mergeTxAndExecute(org.greenrobot.greendao.async.AsyncOperation asyncOperation, org.greenrobot.greendao.async.AsyncOperation asyncOperation2) {
        boolean z;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.add(asyncOperation);
        arrayList.add(asyncOperation2);
        org.greenrobot.greendao.database.Database database = asyncOperation.getDatabase();
        database.beginTransaction();
        boolean z2 = false;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                org.greenrobot.greendao.async.AsyncOperation asyncOperation3 = (org.greenrobot.greendao.async.AsyncOperation) arrayList.get(i);
                executeOperation(asyncOperation3);
                if (asyncOperation3.isFailed()) {
                    break;
                }
                z = true;
                if (i == arrayList.size() - 1) {
                    org.greenrobot.greendao.async.AsyncOperation asyncOperationPeek = this.queue.peek();
                    if (i >= this.maxOperationCountToMerge || !asyncOperation3.isMergeableWith(asyncOperationPeek)) {
                        database.setTransactionSuccessful();
                        break;
                    }
                    org.greenrobot.greendao.async.AsyncOperation asyncOperationRemove = this.queue.remove();
                    if (asyncOperationRemove != asyncOperationPeek) {
                        throw new org.greenrobot.greendao.DaoException("Internal error: peeked op did not match removed op");
                    }
                    arrayList.add(asyncOperationRemove);
                }
            } catch (java.lang.Throwable th) {
                try {
                    database.endTransaction();
                } catch (java.lang.RuntimeException e) {
                    org.greenrobot.greendao.DaoLog.i("Async transaction could not be ended, success so far was: false", e);
                }
                throw th;
            }
        }
        z = false;
        try {
            database.endTransaction();
            z2 = z;
        } catch (java.lang.RuntimeException e2) {
            org.greenrobot.greendao.DaoLog.i("Async transaction could not be ended, success so far was: " + z, e2);
        }
        if (z2) {
            int size = arrayList.size();
            java.util.Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                org.greenrobot.greendao.async.AsyncOperation asyncOperation4 = (org.greenrobot.greendao.async.AsyncOperation) it.next();
                asyncOperation4.mergedOperationsCount = size;
                handleOperationCompleted(asyncOperation4);
            }
            return;
        }
        org.greenrobot.greendao.DaoLog.i("Reverted merged transaction because one of the operations failed. Executing operations one by one instead...");
        java.util.Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            org.greenrobot.greendao.async.AsyncOperation asyncOperation5 = (org.greenrobot.greendao.async.AsyncOperation) it2.next();
            asyncOperation5.reset();
            executeOperationAndPostCompleted(asyncOperation5);
        }
    }

    public void enqueue(org.greenrobot.greendao.async.AsyncOperation asyncOperation) {
        synchronized (this) {
            try {
                int i = this.lastSequenceNumber + 1;
                this.lastSequenceNumber = i;
                asyncOperation.sequenceNumber = i;
                this.queue.add(asyncOperation);
                this.countOperationsEnqueued++;
                if (!this.executorRunning) {
                    this.executorRunning = true;
                    executorService.execute(this);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public org.greenrobot.greendao.async.AsyncOperationListener getListener() {
        return this.listener;
    }

    public org.greenrobot.greendao.async.AsyncOperationListener getListenerMainThread() {
        return this.listenerMainThread;
    }

    public int getMaxOperationCountToMerge() {
        return this.maxOperationCountToMerge;
    }

    public int getWaitForMergeMillis() {
        return this.waitForMergeMillis;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(android.os.Message message) {
        org.greenrobot.greendao.async.AsyncOperationListener asyncOperationListener = this.listenerMainThread;
        if (asyncOperationListener == null) {
            return false;
        }
        asyncOperationListener.onAsyncOperationCompleted((org.greenrobot.greendao.async.AsyncOperation) message.obj);
        return false;
    }

    public synchronized boolean isCompleted() {
        return this.countOperationsEnqueued == this.countOperationsCompleted;
    }

    @Override // java.lang.Runnable
    public void run() {
        org.greenrobot.greendao.async.AsyncOperation asyncOperationPoll;
        while (true) {
            try {
                try {
                    org.greenrobot.greendao.async.AsyncOperation asyncOperationPoll2 = this.queue.poll(1L, java.util.concurrent.TimeUnit.SECONDS);
                    if (asyncOperationPoll2 == null) {
                        synchronized (this) {
                            asyncOperationPoll2 = this.queue.poll();
                            if (asyncOperationPoll2 == null) {
                                this.executorRunning = false;
                                this.executorRunning = false;
                                return;
                            }
                        }
                    }
                    if (!asyncOperationPoll2.isMergeTx() || (asyncOperationPoll = this.queue.poll(this.waitForMergeMillis, java.util.concurrent.TimeUnit.MILLISECONDS)) == null) {
                        executeOperationAndPostCompleted(asyncOperationPoll2);
                    } else if (asyncOperationPoll2.isMergeableWith(asyncOperationPoll)) {
                        mergeTxAndExecute(asyncOperationPoll2, asyncOperationPoll);
                    } else {
                        executeOperationAndPostCompleted(asyncOperationPoll2);
                        executeOperationAndPostCompleted(asyncOperationPoll);
                    }
                } catch (java.lang.InterruptedException e) {
                    org.greenrobot.greendao.DaoLog.w(java.lang.Thread.currentThread().getName() + " was interruppted", e);
                    this.executorRunning = false;
                    return;
                }
            } catch (java.lang.Throwable th) {
                this.executorRunning = false;
                throw th;
            }
        }
    }

    public void setListener(org.greenrobot.greendao.async.AsyncOperationListener asyncOperationListener) {
        this.listener = asyncOperationListener;
    }

    public void setListenerMainThread(org.greenrobot.greendao.async.AsyncOperationListener asyncOperationListener) {
        this.listenerMainThread = asyncOperationListener;
    }

    public void setMaxOperationCountToMerge(int i) {
        this.maxOperationCountToMerge = i;
    }

    public void setWaitForMergeMillis(int i) {
        this.waitForMergeMillis = i;
    }

    public synchronized void waitForCompletion() {
        while (!isCompleted()) {
            try {
                wait();
            } catch (java.lang.InterruptedException e) {
                throw new org.greenrobot.greendao.DaoException("Interrupted while waiting for all operations to complete", e);
            }
        }
    }

    public synchronized boolean waitForCompletion(int i) {
        if (!isCompleted()) {
            try {
                wait(i);
            } catch (java.lang.InterruptedException e) {
                throw new org.greenrobot.greendao.DaoException("Interrupted while waiting for all operations to complete", e);
            }
        }
        return isCompleted();
    }
}
