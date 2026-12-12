package org.slf4j.helpers;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c implements R60.h {
    public static final long c = -2849567615646933777L;
    public static final java.lang.String d = "[ ";
    public static final java.lang.String e = " ]";
    public static final java.lang.String f = ", ";
    public final java.lang.String a;
    public final java.util.List<R60.h> b = new java.util.concurrent.CopyOnWriteArrayList();

    public c(java.lang.String str) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("A marker name cannot be null");
        }
        this.a = str;
    }

    @Override // R60.h
    public void F0(R60.h hVar) {
        if (hVar == null) {
            throw new java.lang.IllegalArgumentException("A null value cannot be added to a Marker as reference.");
        }
        if (R0(hVar) || hVar.R0(this)) {
            return;
        }
        this.b.add(hVar);
    }

    @Override // R60.h
    public boolean O1() {
        return this.b.size() > 0;
    }

    @Override // R60.h
    public boolean R0(R60.h hVar) {
        if (hVar == null) {
            throw new java.lang.IllegalArgumentException("Other cannot be null");
        }
        if (equals(hVar)) {
            return true;
        }
        if (!O1()) {
            return false;
        }
        java.util.Iterator<R60.h> it = this.b.iterator();
        while (it.hasNext()) {
            if (it.next().R0(hVar)) {
                return true;
            }
        }
        return false;
    }

    @Override // R60.h
    public boolean contains(java.lang.String str) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Other cannot be null");
        }
        if (this.a.equals(str)) {
            return true;
        }
        if (!O1()) {
            return false;
        }
        java.util.Iterator<R60.h> it = this.b.iterator();
        while (it.hasNext()) {
            if (it.next().contains(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // R60.h
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof R60.h)) {
            return this.a.equals(((R60.h) obj).getName());
        }
        return false;
    }

    @Override // R60.h
    public java.lang.String getName() {
        return this.a;
    }

    @Override // R60.h
    @java.lang.Deprecated
    public boolean hasChildren() {
        return O1();
    }

    @Override // R60.h
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // R60.h
    public java.util.Iterator<R60.h> iterator() {
        return this.b.iterator();
    }

    @Override // R60.h
    public boolean p0(R60.h hVar) {
        return this.b.remove(hVar);
    }

    public java.lang.String toString() {
        if (!O1()) {
            return getName();
        }
        java.util.Iterator<R60.h> it = iterator();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(getName());
        sb.append(' ');
        sb.append(d);
        while (it.hasNext()) {
            sb.append(it.next().getName());
            if (it.hasNext()) {
                sb.append(f);
            }
        }
        sb.append(e);
        return sb.toString();
    }
}
