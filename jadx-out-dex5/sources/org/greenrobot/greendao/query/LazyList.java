package org.greenrobot.greendao.query;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class LazyList<E> implements java.util.List<E>, java.io.Closeable {
    private final android.database.Cursor cursor;
    private final org.greenrobot.greendao.InternalQueryDaoAccess<E> daoAccess;
    private final java.util.List<E> entities;
    private volatile int loadedCount;
    private final java.util.concurrent.locks.ReentrantLock lock;
    private final int size;

    public class LazyIterator implements org.greenrobot.greendao.query.CloseableListIterator<E> {
        private final boolean closeWhenDone;
        private int index;

        public LazyIterator(int i, boolean z) {
            this.index = i;
            this.closeWhenDone = z;
        }

        @Override // java.util.ListIterator
        public void add(E e) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            org.greenrobot.greendao.query.LazyList.this.close();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.index < org.greenrobot.greendao.query.LazyList.this.size;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.index > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public E next() {
            if (this.index >= org.greenrobot.greendao.query.LazyList.this.size) {
                throw new java.util.NoSuchElementException();
            }
            E e = (E) org.greenrobot.greendao.query.LazyList.this.get(this.index);
            int i = this.index + 1;
            this.index = i;
            if (i == org.greenrobot.greendao.query.LazyList.this.size && this.closeWhenDone) {
                close();
            }
            return e;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.index;
        }

        @Override // java.util.ListIterator
        public E previous() {
            int i = this.index;
            if (i <= 0) {
                throw new java.util.NoSuchElementException();
            }
            int i2 = i - 1;
            this.index = i2;
            return (E) org.greenrobot.greendao.query.LazyList.this.get(i2);
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.index - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public void set(E e) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public LazyList(org.greenrobot.greendao.InternalQueryDaoAccess<E> internalQueryDaoAccess, android.database.Cursor cursor, boolean z) {
        this.cursor = cursor;
        this.daoAccess = internalQueryDaoAccess;
        int count = cursor.getCount();
        this.size = count;
        if (z) {
            this.entities = new java.util.ArrayList(count);
            for (int i = 0; i < this.size; i++) {
                this.entities.add(null);
            }
        } else {
            this.entities = null;
        }
        if (this.size == 0) {
            cursor.close();
        }
        this.lock = new java.util.concurrent.locks.ReentrantLock();
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(E e) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(java.util.Collection<? extends E> collection) {
        throw new java.lang.UnsupportedOperationException();
    }

    public void checkCached() {
        if (this.entities == null) {
            throw new org.greenrobot.greendao.DaoException("This operation only works with cached lazy lists");
        }
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.cursor.close();
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(java.lang.Object obj) {
        loadRemaining();
        return this.entities.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(java.util.Collection<?> collection) {
        loadRemaining();
        return this.entities.containsAll(collection);
    }

    @Override // java.util.List
    public E get(int i) {
        java.util.List<E> list = this.entities;
        if (list == null) {
            this.lock.lock();
            try {
                return loadEntity(i);
            } finally {
            }
        }
        E eLoadEntity = list.get(i);
        if (eLoadEntity == null) {
            this.lock.lock();
            try {
                eLoadEntity = this.entities.get(i);
                if (eLoadEntity == null) {
                    eLoadEntity = loadEntity(i);
                    this.entities.set(i, eLoadEntity);
                    this.loadedCount++;
                    if (this.loadedCount == this.size) {
                        this.cursor.close();
                    }
                }
            } finally {
            }
        }
        return eLoadEntity;
    }

    public int getLoadedCount() {
        return this.loadedCount;
    }

    @Override // java.util.List
    public int indexOf(java.lang.Object obj) {
        loadRemaining();
        return this.entities.indexOf(obj);
    }

    public boolean isClosed() {
        return this.cursor.isClosed();
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.size == 0;
    }

    public boolean isLoadedCompletely() {
        return this.loadedCount == this.size;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public java.util.Iterator<E> iterator() {
        return new org.greenrobot.greendao.query.LazyList.LazyIterator(0, false);
    }

    @Override // java.util.List
    public int lastIndexOf(java.lang.Object obj) {
        loadRemaining();
        return this.entities.lastIndexOf(obj);
    }

    public org.greenrobot.greendao.query.CloseableListIterator<E> listIteratorAutoClose() {
        return new org.greenrobot.greendao.query.LazyList.LazyIterator(0, true);
    }

    public E loadEntity(int i) {
        if (!this.cursor.moveToPosition(i)) {
            throw new org.greenrobot.greendao.DaoException("Could not move to cursor location " + i);
        }
        E eLoadCurrent = this.daoAccess.loadCurrent(this.cursor, 0, true);
        if (eLoadCurrent != null) {
            return eLoadCurrent;
        }
        throw new org.greenrobot.greendao.DaoException("Loading of entity failed (null) at position " + i);
    }

    public void loadRemaining() {
        checkCached();
        int size = this.entities.size();
        for (int i = 0; i < size; i++) {
            get(i);
        }
    }

    public E peek(int i) {
        java.util.List<E> list = this.entities;
        if (list != null) {
            return list.get(i);
        }
        return null;
    }

    @Override // java.util.List
    public E remove(int i) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(java.util.Collection<?> collection) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(java.util.Collection<?> collection) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List
    public E set(int i, E e) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.size;
    }

    @Override // java.util.List
    public java.util.List<E> subList(int i, int i2) {
        checkCached();
        for (int i3 = i; i3 < i2; i3++) {
            get(i3);
        }
        return this.entities.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public java.lang.Object[] toArray() {
        loadRemaining();
        return this.entities.toArray();
    }

    @Override // java.util.List
    public void add(int i, E e) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List
    public boolean addAll(int i, java.util.Collection<? extends E> collection) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List
    public org.greenrobot.greendao.query.CloseableListIterator<E> listIterator() {
        return new org.greenrobot.greendao.query.LazyList.LazyIterator(0, false);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.List
    public java.util.ListIterator<E> listIterator(int i) {
        return new org.greenrobot.greendao.query.LazyList.LazyIterator(i, false);
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        loadRemaining();
        return (T[]) this.entities.toArray(tArr);
    }
}
