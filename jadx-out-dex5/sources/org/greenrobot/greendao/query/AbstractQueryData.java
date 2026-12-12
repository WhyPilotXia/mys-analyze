package org.greenrobot.greendao.query;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
abstract class AbstractQueryData<T, Q extends org.greenrobot.greendao.query.AbstractQuery<T>> {
    final org.greenrobot.greendao.AbstractDao<T, ?> dao;
    final java.lang.String[] initialValues;
    final java.util.Map<java.lang.Long, java.lang.ref.WeakReference<Q>> queriesForThreads = new java.util.HashMap();
    final java.lang.String sql;

    public AbstractQueryData(org.greenrobot.greendao.AbstractDao<T, ?> abstractDao, java.lang.String str, java.lang.String[] strArr) {
        this.dao = abstractDao;
        this.sql = str;
        this.initialValues = strArr;
    }

    public abstract Q createQuery();

    public Q forCurrentThread(Q q) {
        if (java.lang.Thread.currentThread() != q.ownerThread) {
            return (Q) forCurrentThread();
        }
        java.lang.String[] strArr = this.initialValues;
        java.lang.System.arraycopy(strArr, 0, q.parameters, 0, strArr.length);
        return q;
    }

    public void gc() {
        synchronized (this.queriesForThreads) {
            try {
                java.util.Iterator<java.util.Map.Entry<java.lang.Long, java.lang.ref.WeakReference<Q>>> it = this.queriesForThreads.entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getValue().get() == null) {
                        it.remove();
                    }
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public Q forCurrentThread() {
        Q q;
        long id = java.lang.Thread.currentThread().getId();
        synchronized (this.queriesForThreads) {
            try {
                java.lang.ref.WeakReference<Q> weakReference = this.queriesForThreads.get(java.lang.Long.valueOf(id));
                q = weakReference != null ? weakReference.get() : null;
                if (q == null) {
                    gc();
                    q = (Q) createQuery();
                    this.queriesForThreads.put(java.lang.Long.valueOf(id), new java.lang.ref.WeakReference<>(q));
                } else {
                    java.lang.String[] strArr = this.initialValues;
                    java.lang.System.arraycopy(strArr, 0, q.parameters, 0, strArr.length);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return q;
    }
}
