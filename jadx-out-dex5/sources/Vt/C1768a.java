package vt;

/* renamed from: vt.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1768a {

    @D60.l
    public static final vt.C1768a a = new vt.C1768a();

    @D60.l
    public final java.util.List<yt.j> a(@D60.l java.util.List<? extends yt.j> list) throws yt.f {
        kotlin.jvm.internal.K.p(list, "taskList");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.HashMap map = new java.util.HashMap();
        java.util.ArrayDeque arrayDeque = new java.util.ArrayDeque();
        java.util.HashMap map2 = new java.util.HashMap();
        java.util.HashMap map3 = new java.util.HashMap();
        for (yt.j jVar : list) {
            java.lang.String strC = nt.j.c(jVar.getClass());
            if (map.containsKey(strC)) {
                throw new yt.f("task " + jVar + " multiple add.");
            }
            map.put(strC, jVar);
            map3.put(strC, java.lang.Integer.valueOf(jVar.getDependencies().size()));
            java.util.List<java.lang.Class<? extends yt.j>> dependencies = jVar.getDependencies();
            if (dependencies == null || dependencies.isEmpty()) {
                arrayDeque.offer(strC);
            } else {
                java.util.Iterator<T> it = jVar.getDependencies().iterator();
                while (it.hasNext()) {
                    java.lang.String strC2 = nt.j.c((java.lang.Class) it.next());
                    if (map2.get(strC2) == null) {
                        map2.put(strC2, new java.util.ArrayList());
                    }
                    java.util.List list2 = (java.util.List) map2.get(strC2);
                    if (list2 != null) {
                        list2.add(strC);
                    }
                }
            }
        }
        while (!arrayDeque.isEmpty()) {
            java.lang.String str = (java.lang.String) arrayDeque.poll();
            if (str != null) {
                yt.j jVar2 = (yt.j) map.get(str);
                if (jVar2 != null) {
                    kotlin.jvm.internal.K.o(jVar2, "androidIInitializeTaskAction");
                    arrayList.add(jVar2);
                }
                java.util.List<java.lang.String> list3 = (java.util.List) map2.get(str);
                if (list3 != null) {
                    kotlin.jvm.internal.K.o(list3, "taskChildrenMap[it]");
                    for (java.lang.String str2 : list3) {
                        map3.put(str2, java.lang.Integer.valueOf(((java.lang.Integer) map3.get(str2)) != null ? r7.intValue() - 1 : 0));
                        java.lang.Integer num = (java.lang.Integer) map3.get(str2);
                        if (num != null && num.intValue() == 0) {
                            arrayDeque.offer(str2);
                        }
                    }
                }
            }
        }
        if (arrayList.size() == list.size()) {
            return arrayList;
        }
        throw new yt.f("task lack of dependencies or have circle dependencies.");
    }

    @D60.l
    public final java.util.List<wt.C1852b> b(@D60.l java.util.List<wt.C1852b> list) throws yt.f {
        kotlin.jvm.internal.K.p(list, "list");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.HashMap map = new java.util.HashMap();
        java.util.ArrayDeque arrayDeque = new java.util.ArrayDeque();
        java.util.HashMap map2 = new java.util.HashMap();
        java.util.HashMap map3 = new java.util.HashMap();
        for (wt.C1852b c1852b : list) {
            java.util.List<java.lang.String> listC = a.c(c1852b.f().h(), list);
            java.lang.String strK = c1852b.f().k();
            if (map.containsKey(strK)) {
                throw new yt.f("bootstrapV2 " + c1852b + " multiple add.");
            }
            map.put(strK, c1852b);
            map3.put(strK, java.lang.Integer.valueOf(listC.size()));
            if (listC.isEmpty()) {
                arrayDeque.offer(strK);
            } else {
                for (java.lang.String str : listC) {
                    if (map2.get(str) == null) {
                        map2.put(str, new java.util.ArrayList());
                    }
                    java.util.List list2 = (java.util.List) map2.get(str);
                    if (list2 != null) {
                        list2.add(strK);
                    }
                }
            }
        }
        while (!arrayDeque.isEmpty()) {
            java.lang.String str2 = (java.lang.String) arrayDeque.poll();
            if (str2 != null) {
                wt.C1852b c1852b2 = (wt.C1852b) map.get(str2);
                if (c1852b2 != null) {
                    kotlin.jvm.internal.K.o(c1852b2, "androidIInitializeTaskAction");
                    arrayList.add(c1852b2);
                }
                java.util.List<java.lang.String> list3 = (java.util.List) map2.get(str2);
                if (list3 != null) {
                    kotlin.jvm.internal.K.o(list3, "taskChildrenMap[it]");
                    for (java.lang.String str3 : list3) {
                        map3.put(str3, java.lang.Integer.valueOf(((java.lang.Integer) map3.get(str3)) != null ? r7.intValue() - 1 : 0));
                        java.lang.Integer num = (java.lang.Integer) map3.get(str3);
                        if (num != null && num.intValue() == 0) {
                            arrayDeque.offer(str3);
                        }
                    }
                }
            }
        }
        if (arrayList.size() == list.size()) {
            return arrayList;
        }
        throw new yt.f("bootstrapV2 lack of dependencies or have circle dependencies.");
    }

    public final java.util.List<java.lang.String> c(java.lang.String[] strArr, java.util.List<wt.C1852b> list) {
        java.lang.Object next;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.String str : strArr) {
            java.util.Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.K.g(((wt.C1852b) next).f().k(), str)) {
                    break;
                }
            }
            if (next != null) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }
}
