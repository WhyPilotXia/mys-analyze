package M30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class m implements M30.j {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[M30.a.values().length];
            a = iArr;
            try {
                iArr[M30.a.ALPHA.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[M30.a.RED.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[M30.a.GREEN.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                a[M30.a.BLUE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
    @Override // M30.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(java.util.List<M30.d> list, boolean z) throws Z20.i {
        int i;
        int i2;
        M30.a[] aVarArr;
        int i3;
        int i4;
        int i5 = 0;
        M30.a aVar = null;
        int i6 = 0;
        M30.d dVar = null;
        for (M30.d dVar2 : list) {
            if (dVar2.q > 0 && (i4 = dVar2.s) > i6) {
                dVar = dVar2;
                i6 = i4;
            }
        }
        if (dVar == null) {
            return false;
        }
        java.util.List<M30.b> listB = dVar.b();
        M30.a[] aVarArrValues = M30.a.values();
        int length = aVarArrValues.length;
        int i7 = -1;
        double d = Double.MAX_VALUE;
        int i8 = 0;
        while (i8 < length) {
            M30.a aVar2 = aVarArrValues[i8];
            if (z && aVar2 == M30.a.ALPHA) {
                aVarArr = aVarArrValues;
            } else {
                listB.sort(new M30.c(aVar2));
                int iRound = (int) java.lang.Math.round(dVar.s / 2.0d);
                int i9 = i5;
                int i10 = i9;
                while (true) {
                    i2 = i10;
                    if (i9 >= listB.size()) {
                        break;
                    }
                    int i11 = i10 + listB.get(i9).b;
                    if (i11 >= iRound) {
                        i10 = i11;
                        break;
                    }
                    i9++;
                    i10 = i11;
                }
                if (i9 != listB.size() - 1) {
                    if (i9 > 0) {
                        if (java.lang.Math.abs(iRound - i2) < java.lang.Math.abs(i10 - iRound)) {
                            i9--;
                        }
                    }
                    int i12 = i9 + 1;
                    aVarArr = aVarArrValues;
                    java.util.ArrayList arrayList = new java.util.ArrayList(listB.subList(0, i12));
                    java.util.ArrayList arrayList2 = new java.util.ArrayList(listB.subList(i12, listB.size()));
                    if (!arrayList.isEmpty() && !arrayList2.isEmpty()) {
                        M30.d dVar3 = new M30.d(arrayList, z);
                        M30.d dVar4 = new M30.d(arrayList2, z);
                        i3 = length;
                        double dAbs = java.lang.Math.abs(dVar3.s - dVar4.s) / java.lang.Math.max(dVar3.s, dVar4.s);
                        if (dAbs < d) {
                            d = dAbs;
                            i7 = i9;
                            aVar = aVar2;
                        }
                    }
                }
                i8++;
                length = i3;
                aVarArrValues = aVarArr;
                i5 = 0;
            }
            i3 = length;
            i8++;
            length = i3;
            aVarArrValues = aVarArr;
            i5 = 0;
        }
        if (aVar == null) {
            return false;
        }
        listB.sort(new M30.c(aVar));
        int i13 = i7 + 1;
        java.util.ArrayList arrayList3 = new java.util.ArrayList(listB.subList(0, i13));
        java.util.ArrayList arrayList4 = new java.util.ArrayList(listB.subList(i13, listB.size()));
        M30.d dVar5 = new M30.d(arrayList3, z);
        M30.d dVar6 = new M30.d(arrayList4, z);
        list.remove(dVar);
        list.add(dVar5);
        list.add(dVar6);
        M30.b bVar = listB.get(i7);
        int i14 = M30.m.a.a[aVar.ordinal()];
        if (i14 == 1) {
            i = bVar.c;
        } else if (i14 == 2) {
            i = bVar.d;
        } else if (i14 == 3) {
            i = bVar.e;
        } else {
            if (i14 != 4) {
                throw new java.lang.Error("Bad mode.");
            }
            i = bVar.f;
        }
        dVar.a = new M30.e(dVar5, dVar6, aVar, i);
        return true;
    }
}
