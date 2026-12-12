package I50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k extends I50.i<I50.l> {
    public java.util.Collection<java.lang.String> b;
    public java.util.Collection<java.lang.String> c;

    public k(java.util.Collection<java.lang.String> collection, java.util.Collection<java.lang.String> collection2) {
        this.b = collection;
        this.c = collection2;
    }

    @Override // I50.i
    public java.lang.Class<I50.l> b() {
        return I50.l.class;
    }

    @Override // I50.i
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void a(I50.l lVar) {
        lVar.f(this);
    }

    @A50.a
    public java.util.Collection<java.lang.String> f() {
        java.util.Collection<java.lang.String> collection = this.c;
        if (collection != null) {
            return collection;
        }
        java.util.List listEmptyList = java.util.Collections.emptyList();
        this.c = listEmptyList;
        return listEmptyList;
    }

    @A50.a
    public java.util.Collection<java.lang.String> g() {
        java.util.Collection<java.lang.String> collection = this.b;
        if (collection != null) {
            return collection;
        }
        java.util.List listEmptyList = java.util.Collections.emptyList();
        this.b = listEmptyList;
        return listEmptyList;
    }

    public boolean h() {
        java.util.Collection<java.lang.String> collection = this.b;
        if (collection != null && !collection.isEmpty()) {
            return false;
        }
        java.util.Collection<java.lang.String> collection2 = this.c;
        return collection2 == null || collection2.isEmpty();
    }
}
