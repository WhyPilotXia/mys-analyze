package wt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class l implements wt.i {

    @D60.l
    public final java.util.Map<java.lang.Class<? extends yt.g>, java.util.List<yt.q>> a = new java.util.LinkedHashMap();

    @D60.l
    public final java.util.concurrent.locks.ReentrantReadWriteLock b = new java.util.concurrent.locks.ReentrantReadWriteLock();

    @D60.l
    public final java.util.Map<java.lang.Class<? extends yt.g>, java.util.List<yt.q>> a() {
        return this.a;
    }

    @Override // wt.i
    public void d(@D60.l java.lang.Class<? extends yt.g> cls, @D60.l yt.q qVar) {
        kotlin.jvm.internal.K.p(cls, "bootStrap");
        kotlin.jvm.internal.K.p(qVar, "taskMeta");
        java.util.concurrent.locks.ReentrantReadWriteLock reentrantReadWriteLock = this.b;
        java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            if (this.a.containsKey(cls)) {
                java.util.List<yt.q> arrayList = this.a.get(cls);
                if (arrayList == null) {
                    arrayList = new java.util.ArrayList<>();
                }
                arrayList.add(qVar);
            } else {
                java.util.Map<java.lang.Class<? extends yt.g>, java.util.List<yt.q>> map = this.a;
                java.util.ArrayList arrayList2 = new java.util.ArrayList();
                arrayList2.add(qVar);
                map.put(cls, arrayList2);
                Ky.N0 n0 = Ky.N0.a;
            }
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        } catch (java.lang.Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }
}
