package J50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c {
    public static final java.util.List<J50.e> d = java.util.Collections.emptyList();
    public static final java.util.regex.Pattern e = java.util.regex.Pattern.compile("\\[[.:=]");
    public java.util.List<J50.e> a;
    public java.util.List<J50.e> b;
    public java.util.List<J50.e> c;

    public c(java.util.List<J50.e> list) {
        this(list, list);
    }

    public static java.util.List<J50.e> c(java.lang.String str, java.lang.Character ch) throws H50.r {
        java.util.List<J50.a> listK = k(str, ch);
        java.util.ArrayList arrayList = new java.util.ArrayList(2);
        arrayList.add(J50.f.a);
        for (int size = listK.size() - 1; size >= 0; size--) {
            J50.a aVar = listK.get(size);
            if (aVar.b()) {
                arrayList.add(aVar);
                aVar.d(arrayList);
            } else {
                aVar.d(arrayList);
                arrayList = new java.util.ArrayList(2);
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public static java.util.List<J50.a> e(java.lang.String str, java.lang.Character ch) {
        java.util.ArrayList arrayList = new java.util.ArrayList(str.length());
        boolean z = false;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (z) {
                arrayList.add(new J50.b(cCharAt));
                z = false;
            } else if (cCharAt == '*') {
                arrayList.add(f(ch, true));
            } else if (cCharAt == '?') {
                arrayList.add(f(ch, false));
            } else if (cCharAt != '\\') {
                arrayList.add(new J50.b(cCharAt));
            } else {
                z = true;
            }
        }
        return arrayList;
    }

    public static J50.a f(java.lang.Character ch, boolean z) {
        return ch != null ? new J50.g(ch.charValue(), z) : new J50.h(z);
    }

    public static int h(int i, java.lang.String str) throws H50.r {
        int i2 = i + 1;
        int i3 = i + 2;
        if (i2 >= str.length()) {
            throw new H50.C0261w(i, "[", "]", str);
        }
        if (str.charAt(i2) == '!') {
            i2 = i + 2;
            i3 = i + 3;
        }
        java.util.regex.Matcher matcher = e.matcher(str);
        int i4 = -1;
        while (i4 == -1) {
            int i5 = i(str, ']', i3);
            if (i5 == -1) {
                throw new H50.C0261w(i, "[", "]", str);
            }
            if (!matcher.find(i2) || matcher.start() >= i5) {
                i4 = i5;
            } else {
                java.lang.String strGroup = matcher.group(0);
                java.lang.String str2 = java.lang.String.valueOf(strGroup.charAt(1)) + "]";
                int iStart = matcher.start();
                int iIndexOf = str.indexOf(str2, iStart + 2);
                if (iIndexOf == -1) {
                    throw new H50.C0261w(iStart, strGroup, str2, str);
                }
                i3 = iIndexOf + 2;
                i2 = i3;
            }
        }
        return i4;
    }

    public static int i(java.lang.String str, char c, int i) {
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt == c) {
                return i;
            }
            if (cCharAt == '\\') {
                i++;
            }
            i++;
        }
        return -1;
    }

    public static java.util.List<J50.a> k(java.lang.String str, java.lang.Character ch) throws H50.r {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int length = 0;
        while (length < str.length()) {
            int i = i(str, '[', length);
            if (i == -1) {
                arrayList.addAll(e(str.substring(length), ch));
                length = str.length();
            } else {
                arrayList.addAll(e(str.substring(length, i), ch));
                int iH = h(i, str);
                arrayList.add(new J50.d(str.substring(i + 1, iH), str));
                length = iH + 1;
            }
        }
        return arrayList;
    }

    public void a(java.lang.String str) {
        for (int i = 0; i < str.length() && g(str.charAt(i)); i++) {
        }
    }

    public boolean b() {
        java.util.Iterator<J50.e> it = this.b.iterator();
        while (it.hasNext()) {
            if (it.next() != J50.f.a) {
                return true;
            }
        }
        return false;
    }

    public J50.c d() {
        java.util.ArrayList arrayList = new java.util.ArrayList(this.b.size());
        arrayList.addAll(this.b);
        return new J50.c(arrayList);
    }

    public final boolean g(char c) {
        java.util.List<J50.e> list = this.c;
        list.clear();
        java.util.List<J50.e> list2 = null;
        for (int i = 0; i < this.b.size(); i++) {
            java.util.List<J50.e> listA = this.b.get(i).a(c);
            if (listA != list2) {
                if (!listA.isEmpty()) {
                    list.addAll(listA);
                }
                list2 = listA;
            }
        }
        this.c = this.b;
        this.b = list;
        return !list.isEmpty();
    }

    public boolean j() {
        if (this.b.isEmpty()) {
            return false;
        }
        java.util.List<J50.e> list = this.b;
        java.util.ListIterator<J50.e> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (listIterator.previous() == J50.f.a) {
                return true;
            }
        }
        return false;
    }

    public void l() {
        this.b.clear();
        this.b.addAll(this.a);
    }

    public c(java.util.List<J50.e> list, java.util.List<J50.e> list2) {
        this.a = list;
        java.util.ArrayList arrayList = new java.util.ArrayList(list2.size());
        this.b = arrayList;
        arrayList.addAll(list2);
        this.c = new java.util.ArrayList(list2.size());
    }

    public c(java.lang.String str, java.lang.Character ch) throws H50.r {
        this(c(str, ch));
    }

    public c(J50.c cVar) {
        this(cVar.a, cVar.b);
    }
}
