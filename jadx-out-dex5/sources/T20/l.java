package T20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class l extends T20.e {
    public T20.m[] c;
    public final java.lang.String[] d;
    public final java.lang.String[] e;
    public java.util.Map f;
    public java.util.Map g;

    public l(T20.q qVar) {
        super(qVar);
        this.e = qVar.f().S();
        this.d = qVar.f().d0();
    }

    public static /* synthetic */ int E(java.lang.Object obj, java.lang.Object obj2) {
        return java.lang.Integer.valueOf(((T20.m) obj).g()).compareTo(java.lang.Integer.valueOf(((T20.m) obj2).g()));
    }

    public T20.m[] C() {
        return this.c;
    }

    public T20.m[] D(java.lang.String str, U20.z zVar) {
        T20.m mVar;
        java.util.HashSet hashSet = new java.util.HashSet();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.List list = (java.util.List) this.g.get(str);
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                T20.m mVar2 = (T20.m) list.get(i);
                hashSet.add(mVar2);
                arrayList.add(mVar2);
            }
        }
        java.util.List listG = zVar.g();
        for (int i2 = 0; i2 < listG.size(); i2++) {
            U20.D d = (U20.D) listG.get(i2);
            if ((d instanceof U20.C0363f) && (mVar = (T20.m) this.f.get(((U20.C0363f) d).q)) != null && hashSet.add(mVar)) {
                arrayList.add(mVar);
            }
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList(arrayList);
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        while (arrayList2.size() > 0) {
            arrayList3.clear();
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                T20.m mVar3 = (T20.m) arrayList2.get(i3);
                T20.m mVar4 = (T20.m) this.f.get(mVar3.p());
                if (mVar4 != null && !mVar3.q()) {
                    arrayList3.add(mVar4);
                }
            }
            arrayList2.clear();
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                T20.m mVar5 = (T20.m) arrayList3.get(i4);
                if (hashSet.add(mVar5)) {
                    arrayList.add(mVar5);
                    arrayList2.add(mVar5);
                }
            }
        }
        java.util.Collections.sort(arrayList, new java.util.Comparator() { // from class: T20.k
            @Override // java.util.Comparator
            public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                return T20.l.E(obj, obj2);
            }
        });
        int size = arrayList.size();
        T20.m[] mVarArr = new T20.m[size];
        for (int i5 = 0; i5 < size; i5++) {
            mVarArr[i5] = (T20.m) arrayList.get(i5);
        }
        return mVarArr;
    }

    @Override // T20.e
    public void y(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        java.lang.String str;
        java.lang.String str2;
        int i;
        int i2;
        int iX = this.b.x();
        int[] iArrA = a("ic_this_class", inputStream, S20.u.i, iX);
        java.lang.String[] strArrC = c(iArrA, this.e);
        int[] iArrA2 = a("ic_flags", inputStream, S20.u.j, iX);
        int iC = T20.v.c(iArrA2);
        int[] iArrA3 = a("ic_outer_class", inputStream, S20.u.f, iC);
        java.lang.String[] strArr = new java.lang.String[iC];
        for (int i3 = 0; i3 < iC; i3++) {
            int i4 = iArrA3[i3];
            if (i4 == 0) {
                strArr[i3] = null;
            } else {
                strArr[i3] = this.e[i4 - 1];
            }
        }
        int[] iArrA4 = a("ic_name", inputStream, S20.u.f, iC);
        java.lang.String[] strArr2 = new java.lang.String[iC];
        for (int i5 = 0; i5 < iC; i5++) {
            int i6 = iArrA4[i5];
            if (i6 == 0) {
                strArr2[i5] = null;
            } else {
                strArr2[i5] = this.d[i6 - 1];
            }
        }
        this.c = new T20.m[strArrC.length];
        int i7 = 0;
        for (int i8 = 0; i8 < strArrC.length; i8++) {
            java.lang.String str3 = strArrC[i8];
            int i9 = iArrA2[i8];
            int i10 = iArrA[i8];
            if ((65536 & i9) != 0) {
                java.lang.String str4 = strArr[i7];
                java.lang.String str5 = strArr2[i7];
                int i11 = iArrA3[i7] - 1;
                int i12 = iArrA4[i7] - 1;
                i7++;
                i2 = i12;
                i = i11;
                str2 = str5;
                str = str4;
            } else {
                str = null;
                str2 = null;
                i = -1;
                i2 = -1;
            }
            this.c[i8] = new T20.m(str3, i9, str, str2, i10, i, i2, i8);
        }
    }

    @Override // T20.e
    public void z() throws S20.G, java.io.IOException {
        T20.m[] mVarArrC = C();
        this.f = new java.util.HashMap(mVarArrC.length);
        this.g = new java.util.HashMap(mVarArrC.length);
        for (T20.m mVar : mVarArrC) {
            if (this.f.put(mVar.v(), mVar) != null) {
                throw new java.lang.Error("Collision detected in <thisClassString, IcTuple> mapping. There are at least two inner clases with the same name.");
            }
            if ((!mVar.k() && !mVar.q()) || mVar.m()) {
                java.lang.String strP = mVar.p();
                java.util.List arrayList = (java.util.List) this.g.get(strP);
                if (arrayList == null) {
                    arrayList = new java.util.ArrayList();
                    this.g.put(strP, arrayList);
                }
                arrayList.add(mVar);
            }
        }
    }
}
