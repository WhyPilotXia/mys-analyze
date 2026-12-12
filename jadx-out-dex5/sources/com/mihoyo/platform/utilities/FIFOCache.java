package com.mihoyo.platform.utilities;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class FIFOCache<T> {
    private final int capacity;

    @D60.l
    private final java.util.LinkedList<T> list = new java.util.LinkedList<>();

    public FIFOCache(int i) {
        this.capacity = i;
    }

    public final void add(T t) {
        if (this.list.size() >= this.capacity) {
            this.list.removeFirst();
        }
        this.list.addLast(t);
    }

    public final void addAll(@D60.l java.util.List<? extends T> list) {
        kotlin.jvm.internal.K.p(list, "items");
        java.util.Iterator<? extends T> it = list.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public final void clear() {
        this.list.clear();
    }

    @D60.l
    public final java.util.List<T> getAll() {
        return Ny.S.Y5(this.list);
    }

    @D60.m
    public final T peek() {
        return this.list.peekFirst();
    }

    @D60.m
    public final T remove() {
        if (this.list.isEmpty()) {
            return null;
        }
        return this.list.removeFirst();
    }

    public final int size() {
        return this.list.size();
    }
}
