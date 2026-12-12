package h60;

/* renamed from: h60.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0995g {
    public static void a(java.util.List<java.lang.String> list, java.lang.StringBuilder sb) {
        sb.append("Conflicts:\n");
        for (java.lang.String str : list) {
            sb.append('\t');
            sb.append(str);
            sb.append('\n');
        }
    }

    public static java.lang.String d(java.util.List<java.lang.String> list, java.lang.String str, java.lang.String str2) {
        if (list.size() == 1) {
            return java.lang.String.valueOf(str) + org.eclipse.jgit.transport.M.c + list.get(0);
        }
        return java.lang.String.valueOf(str2) + org.eclipse.jgit.transport.M.c + v60.e0.g(list, org.slf4j.helpers.c.f, " and ");
    }

    public java.lang.String b(java.util.List<e60.InterfaceC0783b0> list, e60.InterfaceC0783b0 interfaceC0783b0) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("Merge ");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        java.util.ArrayList arrayList4 = new java.util.ArrayList();
        java.util.ArrayList arrayList5 = new java.util.ArrayList();
        for (e60.InterfaceC0783b0 interfaceC0783b02 : list) {
            if (interfaceC0783b02.getName().startsWith(e60.C0805v.B)) {
                arrayList.add("'" + e60.n0.I2(interfaceC0783b02.getName()) + "'");
            } else if (interfaceC0783b02.getName().startsWith(e60.C0805v.C)) {
                arrayList2.add("'" + e60.n0.I2(interfaceC0783b02.getName()) + "'");
            } else if (interfaceC0783b02.getName().startsWith(e60.C0805v.D)) {
                arrayList3.add("'" + e60.n0.I2(interfaceC0783b02.getName()) + "'");
            } else {
                e60.M mA = interfaceC0783b02.a();
                if (mA == null || !interfaceC0783b02.getName().equals(mA.getName())) {
                    arrayList5.add(interfaceC0783b02.getName());
                } else {
                    arrayList4.add("'" + interfaceC0783b02.getName() + "'");
                }
            }
        }
        java.util.ArrayList arrayList6 = new java.util.ArrayList();
        if (!arrayList.isEmpty()) {
            arrayList6.add(d(arrayList, e60.C0802s.b, "branches"));
        }
        if (!arrayList2.isEmpty()) {
            arrayList6.add(d(arrayList2, "remote-tracking branch", "remote-tracking branches"));
        }
        if (!arrayList3.isEmpty()) {
            arrayList6.add(d(arrayList3, e60.C0805v.i, "tags"));
        }
        if (!arrayList4.isEmpty()) {
            arrayList6.add(d(arrayList4, "commit", "commits"));
        }
        if (!arrayList5.isEmpty()) {
            arrayList6.add(v60.e0.g(arrayList5, org.slf4j.helpers.c.f, " and "));
        }
        sb.append(v60.e0.f(arrayList6, org.slf4j.helpers.c.f));
        java.lang.String name = interfaceC0783b0.g().getName();
        if (!name.equals("refs/heads/master")) {
            sb.append(" into " + e60.n0.I2(name));
        }
        return sb.toString();
    }

    public java.lang.String c(java.lang.String str, java.util.List<java.lang.String> list) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.lang.String[] strArrSplit = str.split(b60.C0535b.h);
        int iD = v60.C1743d.d(strArrSplit);
        for (int i = 0; i < iD; i++) {
            sb.append(strArrSplit[i]);
            sb.append('\n');
        }
        if (iD == strArrSplit.length && str.length() != 0) {
            sb.append('\n');
        }
        a(list, sb);
        if (iD < strArrSplit.length) {
            sb.append('\n');
        }
        while (iD < strArrSplit.length) {
            sb.append(strArrSplit[iD]);
            sb.append('\n');
            iD++;
        }
        return sb.toString();
    }
}
