package w40;

@Q30.c
/* renamed from: w40.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1777b extends w40.AbstractC1776a implements java.io.Serializable, java.lang.Cloneable {
    public static final long b = -7086398485908701455L;
    public final java.util.HashMap<java.lang.String, java.lang.Object> a = new java.util.HashMap<>();

    @Override // w40.i
    public java.lang.Object a(java.lang.String str) {
        return this.a.get(str);
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        w40.C1777b c1777b = (w40.C1777b) super.clone();
        p(c1777b);
        return c1777b;
    }

    @Override // w40.i
    @java.lang.Deprecated
    public w40.i copy() {
        try {
            return (w40.i) clone();
        } catch (java.lang.CloneNotSupportedException unused) {
            throw new java.lang.UnsupportedOperationException("Cloning not supported");
        }
    }

    @Override // w40.i
    public w40.i e(java.lang.String str, java.lang.Object obj) {
        this.a.put(str, obj);
        return this;
    }

    @Override // w40.AbstractC1776a, w40.j
    public java.util.Set<java.lang.String> f() {
        return new java.util.HashSet(this.a.keySet());
    }

    @Override // w40.i
    public boolean m(java.lang.String str) {
        if (!this.a.containsKey(str)) {
            return false;
        }
        this.a.remove(str);
        return true;
    }

    public void o() {
        this.a.clear();
    }

    public void p(w40.i iVar) {
        for (java.util.Map.Entry<java.lang.String, java.lang.Object> entry : this.a.entrySet()) {
            if (entry.getKey() instanceof java.lang.String) {
                iVar.e(entry.getKey(), entry.getValue());
            }
        }
    }

    public boolean q(java.lang.String str) {
        return a(str) != null;
    }

    public boolean r(java.lang.String str) {
        return this.a.get(str) != null;
    }

    public void s(java.lang.String[] strArr, java.lang.Object obj) {
        for (java.lang.String str : strArr) {
            e(str, obj);
        }
    }
}
