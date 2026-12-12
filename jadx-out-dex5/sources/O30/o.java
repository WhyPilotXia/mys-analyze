package O30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class o extends java.util.Hashtable {
    public static final int c = 100;
    public static final int d = 10;
    public java.lang.ref.ReferenceQueue a = new java.lang.ref.ReferenceQueue();
    public int b = 0;

    public static final class a implements java.util.Map.Entry {
        public final java.lang.Object a;
        public final java.lang.Object b;

        public /* synthetic */ a(java.lang.Object obj, java.lang.Object obj2, O30.n nVar) {
            this(obj, obj2);
        }

        @Override // java.util.Map.Entry
        public boolean equals(java.lang.Object obj) {
            if (obj == null || !(obj instanceof java.util.Map.Entry)) {
                return false;
            }
            java.util.Map.Entry entry = (java.util.Map.Entry) obj;
            if (getKey() == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!getKey().equals(entry.getKey())) {
                return false;
            }
            if (getValue() == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!getValue().equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public java.lang.Object getKey() {
            return this.a;
        }

        @Override // java.util.Map.Entry
        public java.lang.Object getValue() {
            return this.b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return (getKey() == null ? 0 : getKey().hashCode()) ^ (getValue() != null ? getValue().hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public java.lang.Object setValue(java.lang.Object obj) {
            throw new java.lang.UnsupportedOperationException("Entry.setValue is not supported.");
        }

        public a(java.lang.Object obj, java.lang.Object obj2) {
            this.a = obj;
            this.b = obj2;
        }
    }

    public static final class b {
        public final java.lang.ref.WeakReference a;
        public final int b;

        public /* synthetic */ b(java.lang.Object obj, O30.n nVar) {
            this(obj);
        }

        public final java.lang.Object b() {
            return this.a.get();
        }

        public boolean equals(java.lang.Object obj) {
            if (!(obj instanceof O30.o.b)) {
                return false;
            }
            O30.o.b bVar = (O30.o.b) obj;
            java.lang.Object objB = b();
            java.lang.Object objB2 = bVar.b();
            if (objB != null) {
                return objB.equals(objB2);
            }
            boolean z = objB2 == null;
            return z ? hashCode() == bVar.hashCode() : z;
        }

        public int hashCode() {
            return this.b;
        }

        public /* synthetic */ b(java.lang.Object obj, java.lang.ref.ReferenceQueue referenceQueue, O30.n nVar) {
            this(obj, referenceQueue);
        }

        public b(java.lang.Object obj) {
            this.a = new java.lang.ref.WeakReference(obj);
            this.b = obj.hashCode();
        }

        public b(java.lang.Object obj, java.lang.ref.ReferenceQueue referenceQueue) {
            this.a = new O30.o.c(obj, referenceQueue, this, null);
            this.b = obj.hashCode();
        }
    }

    public static final class c extends java.lang.ref.WeakReference {
        public final O30.o.b a;

        public /* synthetic */ c(java.lang.Object obj, java.lang.ref.ReferenceQueue referenceQueue, O30.o.b bVar, O30.n nVar) {
            this(obj, referenceQueue, bVar);
        }

        public final O30.o.b b() {
            return this.a;
        }

        public c(java.lang.Object obj, java.lang.ref.ReferenceQueue referenceQueue, O30.o.b bVar) {
            super(obj, referenceQueue);
            this.a = bVar;
        }
    }

    public final void a() {
        synchronized (this.a) {
            while (true) {
                try {
                    O30.o.c cVar = (O30.o.c) this.a.poll();
                    if (cVar != null) {
                        super.remove(cVar.b());
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void b() {
        synchronized (this.a) {
            try {
                O30.o.c cVar = (O30.o.c) this.a.poll();
                if (cVar != null) {
                    super.remove(cVar.b());
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.Hashtable, java.util.Map
    public boolean containsKey(java.lang.Object obj) {
        return super.containsKey(new O30.o.b(obj, (O30.n) null));
    }

    @Override // java.util.Hashtable, java.util.Dictionary
    public java.util.Enumeration elements() {
        a();
        return super.elements();
    }

    @Override // java.util.Hashtable, java.util.Map
    public java.util.Set entrySet() {
        a();
        java.util.Set<java.util.Map.Entry> setEntrySet = super.entrySet();
        java.util.HashSet hashSet = new java.util.HashSet();
        for (java.util.Map.Entry entry : setEntrySet) {
            java.lang.Object objB = ((O30.o.b) entry.getKey()).b();
            java.lang.Object value = entry.getValue();
            if (objB != null) {
                hashSet.add(new O30.o.a(objB, value, null));
            }
        }
        return hashSet;
    }

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public java.lang.Object get(java.lang.Object obj) {
        return super.get(new O30.o.b(obj, (O30.n) null));
    }

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public boolean isEmpty() {
        a();
        return super.isEmpty();
    }

    @Override // java.util.Hashtable, java.util.Map
    public java.util.Set keySet() {
        a();
        java.util.Set setKeySet = super.keySet();
        java.util.HashSet hashSet = new java.util.HashSet();
        java.util.Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            java.lang.Object objB = ((O30.o.b) it.next()).b();
            if (objB != null) {
                hashSet.add(objB);
            }
        }
        return hashSet;
    }

    @Override // java.util.Hashtable, java.util.Dictionary
    public java.util.Enumeration keys() {
        a();
        return new O30.n(this, super.keys());
    }

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public java.lang.Object put(java.lang.Object obj, java.lang.Object obj2) {
        if (obj == null) {
            throw new java.lang.NullPointerException("Null keys are not allowed");
        }
        if (obj2 == null) {
            throw new java.lang.NullPointerException("Null values are not allowed");
        }
        int i = this.b;
        int i2 = i + 1;
        this.b = i2;
        if (i > 100) {
            a();
            this.b = 0;
        } else if (i2 % 10 == 0) {
            b();
        }
        return super.put(new O30.o.b(obj, this.a, null), obj2);
    }

    @Override // java.util.Hashtable, java.util.Map
    public void putAll(java.util.Map map) {
        if (map != null) {
            for (java.util.Map.Entry entry : map.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // java.util.Hashtable
    public void rehash() {
        a();
        super.rehash();
    }

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public java.lang.Object remove(java.lang.Object obj) {
        int i = this.b;
        int i2 = i + 1;
        this.b = i2;
        if (i > 100) {
            a();
            this.b = 0;
        } else if (i2 % 10 == 0) {
            b();
        }
        return super.remove(new O30.o.b(obj, (O30.n) null));
    }

    @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
    public int size() {
        a();
        return super.size();
    }

    @Override // java.util.Hashtable
    public java.lang.String toString() {
        a();
        return super.toString();
    }

    @Override // java.util.Hashtable, java.util.Map
    public java.util.Collection values() {
        a();
        return super.values();
    }
}
