package M30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i implements M30.j {
    public static final java.util.Comparator<M30.d> a = new java.util.Comparator() { // from class: M30.h
        @Override // java.util.Comparator
        public final int compare(java.lang.Object obj, java.lang.Object obj2) {
            return M30.i.d((M30.d) obj, (M30.d) obj2);
        }
    };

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

    public static /* synthetic */ int d(M30.d dVar, M30.d dVar2) {
        int i = dVar.q;
        int i2 = dVar2.q;
        return i == i2 ? dVar2.r - dVar.r : i2 - i;
    }

    @Override // M30.j
    public boolean a(java.util.List<M30.d> list, boolean z) throws Z20.i {
        int i;
        list.sort(a);
        M30.d dVar = list.get(0);
        if (dVar.q == 0) {
            return false;
        }
        if (!z && (i = dVar.m) > dVar.n && i > dVar.o && i > dVar.p) {
            c(dVar, M30.a.ALPHA, list, z);
            return true;
        }
        int i2 = dVar.n;
        int i3 = dVar.o;
        if (i2 > i3 && i2 > dVar.p) {
            c(dVar, M30.a.RED, list, z);
            return true;
        }
        if (i3 > dVar.p) {
            c(dVar, M30.a.GREEN, list, z);
            return true;
        }
        c(dVar, M30.a.BLUE, list, z);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(M30.d dVar, M30.a aVar, java.util.List<M30.d> list, boolean z) throws Z20.i {
        int i;
        int i2;
        java.util.List<M30.b> listB = dVar.b();
        listB.sort(new M30.c(aVar));
        int iRound = (int) java.lang.Math.round(dVar.s / 2.0d);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = i4;
            if (i3 >= listB.size() || (i4 = i4 + listB.get(i3).b) >= iRound) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 != listB.size() - 1) {
            if (i3 > 0) {
                if (java.lang.Math.abs(iRound - i) < java.lang.Math.abs(i4 - iRound)) {
                    i3--;
                }
            }
        }
        list.remove(dVar);
        int i5 = i3 + 1;
        java.util.ArrayList arrayList = new java.util.ArrayList(listB.subList(0, i5));
        java.util.ArrayList arrayList2 = new java.util.ArrayList(listB.subList(i5, listB.size()));
        M30.d dVar2 = new M30.d(new java.util.ArrayList(arrayList), z);
        list.add(dVar2);
        M30.d dVar3 = new M30.d(new java.util.ArrayList(arrayList2), z);
        list.add(dVar3);
        M30.b bVar = listB.get(i3);
        int i6 = M30.i.a.a[aVar.ordinal()];
        if (i6 == 1) {
            i2 = bVar.c;
        } else if (i6 == 2) {
            i2 = bVar.d;
        } else if (i6 == 3) {
            i2 = bVar.e;
        } else {
            if (i6 != 4) {
                throw new java.lang.Error("Bad mode.");
            }
            i2 = bVar.f;
        }
        dVar.a = new M30.e(dVar2, dVar3, aVar, i2);
    }
}
