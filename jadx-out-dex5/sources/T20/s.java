package T20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class s {
    public java.util.IdentityHashMap a = new java.util.IdentityHashMap(1000);
    public java.util.List b;
    public java.lang.String[] c;
    public java.lang.String d;

    public class a {
        public java.lang.String[] a;
        public int b;
        public java.util.HashMap c;

        public a(java.lang.String[] strArr) {
            this.a = strArr;
            this.b = strArr.length;
            this.c = new java.util.HashMap(this.b);
            a();
        }

        public void a() {
            int i = 0;
            while (true) {
                java.lang.String[] strArr = this.a;
                if (i >= strArr.length) {
                    return;
                }
                java.lang.String str = strArr[i];
                if (!this.c.containsKey(str)) {
                    this.c.put(str, new java.util.ArrayList());
                }
                ((java.util.ArrayList) this.c.get(str)).add(java.lang.Integer.valueOf(i));
                i++;
            }
        }

        public java.util.List b(java.lang.String str) {
            return !this.c.containsKey(str) ? java.util.Collections.EMPTY_LIST : (java.util.List) this.c.get(str);
        }

        public int c() {
            return this.b;
        }
    }

    public boolean a(java.lang.String[] strArr) {
        return this.a.containsKey(strArr) && ((T20.s.a) this.a.get(strArr)).c() == strArr.length;
    }

    public void b(java.lang.String[] strArr) {
        if (a(strArr)) {
            throw new java.lang.IllegalArgumentException("Trying to cache an array that already exists");
        }
        this.a.put(strArr, new T20.s.a(strArr));
        this.c = null;
    }

    public java.util.List c(java.lang.String[] strArr, java.lang.String str) {
        if (!a(strArr)) {
            b(strArr);
        }
        if (this.c == strArr && this.d == str) {
            return this.b;
        }
        this.c = strArr;
        this.d = str;
        java.util.List listB = ((T20.s.a) this.a.get(strArr)).b(str);
        this.b = listB;
        return listB;
    }
}
