package org.greenrobot.greendao.internal;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class LongHashMap<T> {
    private int capacity;
    private int size;
    private org.greenrobot.greendao.internal.LongHashMap.Entry<T>[] table;
    private int threshold;

    public static final class Entry<T> {
        final long key;
        org.greenrobot.greendao.internal.LongHashMap.Entry<T> next;
        T value;

        public Entry(long j, T t, org.greenrobot.greendao.internal.LongHashMap.Entry<T> entry) {
            this.key = j;
            this.value = t;
            this.next = entry;
        }
    }

    public LongHashMap() {
        this(16);
    }

    public void clear() {
        this.size = 0;
        java.util.Arrays.fill(this.table, (java.lang.Object) null);
    }

    public boolean containsKey(long j) {
        for (org.greenrobot.greendao.internal.LongHashMap.Entry<T> entry = this.table[((((int) (j >>> 32)) ^ ((int) j)) & Integer.MAX_VALUE) % this.capacity]; entry != null; entry = entry.next) {
            if (entry.key == j) {
                return true;
            }
        }
        return false;
    }

    public T get(long j) {
        for (org.greenrobot.greendao.internal.LongHashMap.Entry<T> entry = this.table[((((int) (j >>> 32)) ^ ((int) j)) & Integer.MAX_VALUE) % this.capacity]; entry != null; entry = entry.next) {
            if (entry.key == j) {
                return entry.value;
            }
        }
        return null;
    }

    public void logStats() {
        int i = 0;
        for (org.greenrobot.greendao.internal.LongHashMap.Entry<T> entry : this.table) {
            while (entry != null) {
                entry = entry.next;
                if (entry != null) {
                    i++;
                }
            }
        }
        org.greenrobot.greendao.DaoLog.d("load: " + (this.size / this.capacity) + ", size: " + this.size + ", capa: " + this.capacity + ", collisions: " + i + ", collision ratio: " + (i / this.size));
    }

    public T put(long j, T t) {
        int i = ((((int) (j >>> 32)) ^ ((int) j)) & Integer.MAX_VALUE) % this.capacity;
        org.greenrobot.greendao.internal.LongHashMap.Entry<T> entry = this.table[i];
        for (org.greenrobot.greendao.internal.LongHashMap.Entry<T> entry2 = entry; entry2 != null; entry2 = entry2.next) {
            if (entry2.key == j) {
                T t2 = entry2.value;
                entry2.value = t;
                return t2;
            }
        }
        this.table[i] = new org.greenrobot.greendao.internal.LongHashMap.Entry<>(j, t, entry);
        int i2 = this.size + 1;
        this.size = i2;
        if (i2 <= this.threshold) {
            return null;
        }
        setCapacity(this.capacity * 2);
        return null;
    }

    public T remove(long j) {
        int i = ((((int) (j >>> 32)) ^ ((int) j)) & Integer.MAX_VALUE) % this.capacity;
        org.greenrobot.greendao.internal.LongHashMap.Entry<T> entry = this.table[i];
        org.greenrobot.greendao.internal.LongHashMap.Entry<T> entry2 = null;
        while (entry != null) {
            org.greenrobot.greendao.internal.LongHashMap.Entry<T> entry3 = entry.next;
            if (entry.key == j) {
                if (entry2 == null) {
                    this.table[i] = entry3;
                } else {
                    entry2.next = entry3;
                }
                this.size--;
                return entry.value;
            }
            entry2 = entry;
            entry = entry3;
        }
        return null;
    }

    public void reserveRoom(int i) {
        setCapacity((i * 5) / 3);
    }

    public void setCapacity(int i) {
        org.greenrobot.greendao.internal.LongHashMap.Entry<T>[] entryArr = new org.greenrobot.greendao.internal.LongHashMap.Entry[i];
        int length = this.table.length;
        for (int i2 = 0; i2 < length; i2++) {
            org.greenrobot.greendao.internal.LongHashMap.Entry<T> entry = this.table[i2];
            while (entry != null) {
                long j = entry.key;
                int i3 = ((((int) j) ^ ((int) (j >>> 32))) & Integer.MAX_VALUE) % i;
                org.greenrobot.greendao.internal.LongHashMap.Entry<T> entry2 = entry.next;
                entry.next = entryArr[i3];
                entryArr[i3] = entry;
                entry = entry2;
            }
        }
        this.table = entryArr;
        this.capacity = i;
        this.threshold = (i * 4) / 3;
    }

    public int size() {
        return this.size;
    }

    public LongHashMap(int i) {
        this.capacity = i;
        this.threshold = (i * 4) / 3;
        this.table = new org.greenrobot.greendao.internal.LongHashMap.Entry[i];
    }
}
