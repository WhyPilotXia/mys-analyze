package B50;

/* renamed from: B50.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0197c extends B50.C<B50.C0198d> {
    public static volatile /* synthetic */ int[] d;
    public java.io.InputStream c;

    public C0197c(e60.n0 n0Var) {
        super(n0Var);
    }

    public static /* synthetic */ int[] e() {
        int[] iArr = d;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[F50.e.a.valuesCustom().length];
        try {
            iArr2[F50.e.a.ADD.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[F50.e.a.COPY.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[F50.e.a.DELETE.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[F50.e.a.MODIFY.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[F50.e.a.RENAME.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        d = iArr2;
        return iArr2;
    }

    public static boolean j(java.util.List<java.lang.String> list, java.util.List<java.lang.String> list2) {
        if (list.size() != list2.size()) {
            return true;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!list.get(i).equals(list2.get(i))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:140:?, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:?, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x008f, code lost:
    
        if (k(r20) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0091, code lost:
    
        r5.add("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0098, code lost:
    
        if (r2.o() != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009a, code lost:
    
        r3.add("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a1, code lost:
    
        if (j(r3, r5) != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a3, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a4, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a5, code lost:
    
        r3 = java.nio.file.Files.newBufferedWriter(r19.toPath(), new java.nio.file.OpenOption[r4]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00af, code lost:
    
        r5 = r5.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b7, code lost:
    
        if (r5.hasNext() != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b9, code lost:
    
        if (r3 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00bb, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bf, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c1, code lost:
    
        r2 = b().P();
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cf, code lost:
    
        if (r20.j() != e60.AbstractC0773A.m) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d1, code lost:
    
        r4 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d2, code lost:
    
        r2.a0(r19, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d5, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d6, code lost:
    
        r3.write(r5.next());
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e3, code lost:
    
        if (r5.hasNext() == false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e5, code lost:
    
        r3.write(10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00eb, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f3, code lost:
    
        if (0 != 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f5, code lost:
    
        if (null != r0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f7, code lost:
    
        r2.addSuppressed(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00fc, code lost:
    
        throw r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0180 A[PHI: r4 r12
  0x0180: PHI (r4v17 int) = (r4v10 int), (r4v7 int), (r4v7 int) binds: [B:82:0x015e, B:72:0x0144, B:74:0x014a] A[DONT_GENERATE, DONT_INLINE]
  0x0180: PHI (r12v18 int) = (r12v9 int), (r12v19 int), (r12v19 int) binds: [B:82:0x015e, B:72:0x0144, B:74:0x014a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(java.io.File file, k60.d dVar) throws java.io.IOException, C50.v {
        int i;
        F50.q qVar = new F50.q(file);
        java.util.ArrayList arrayList = new java.util.ArrayList(qVar.a());
        int i2 = 0;
        int i3 = 0;
        while (i3 < qVar.a()) {
            int i4 = i2 == true ? 1 : 0;
            arrayList.add(qVar.g(i3));
            i3++;
            i2 = i4;
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList(arrayList);
        java.util.Iterator<? extends k60.f> it = dVar.D().iterator();
        int i5 = -1;
        int i6 = i2 == true ? 1 : 0;
        int i7 = i6;
        int i8 = i2;
        while (true) {
            int i9 = 1;
            if (!it.hasNext()) {
                break;
            }
            k60.f next = it.next();
            if (next.i() <= i5) {
                throw new C50.v(java.text.MessageFormat.format(P50.a.d().V8, next));
            }
            i5 = next.i();
            int iE = next.e() - next.k();
            byte[] bArr = new byte[iE];
            java.lang.System.arraycopy(next.d(), next.k(), bArr, i8, iE);
            F50.q qVar2 = new F50.q(bArr);
            java.util.ArrayList arrayList3 = new java.util.ArrayList(qVar2.a());
            int i10 = i8;
            i8 = i8;
            while (i10 < qVar2.a()) {
                arrayList3.add(qVar2.g(i10));
                i10++;
                i8 = i8;
                i9 = i9;
            }
            if (next.i() != 0) {
                int i11 = (next.i() - i9) + i6;
                if (i11 < i7 && i6 < 0) {
                    i11 = next.i() - 1;
                    i6 = i8;
                }
                if (i11 < i7) {
                    throw new C50.v(java.text.MessageFormat.format(P50.a.d().V8, next));
                }
                int iG = next.g() + next.j().d();
                if (iG <= i9) {
                    boolean zH = h(arrayList3, arrayList2, i11);
                    i = zH;
                    i = zH;
                    if (!zH && i6 != 0) {
                        i11 = next.i() - 1;
                        i = (i11 < i7 || !h(arrayList3, arrayList2, i11)) ? i8 : i9;
                    }
                } else {
                    int i12 = i11 - i7;
                    int i13 = i8;
                    while (true) {
                        if (i13 > i12) {
                            i8 = 0;
                            break;
                        }
                        int i14 = i11 - i13;
                        if (h(arrayList3, arrayList2, i14)) {
                            i11 = i14;
                            i8 = 1;
                            break;
                        }
                        i13++;
                    }
                    if (i8 == 0) {
                        int i15 = i6 + (next.i() - 1);
                        int size = (arrayList2.size() - i15) - iG;
                        int i16 = 1;
                        while (true) {
                            if (i16 > size) {
                                i = i8;
                                i11 = i15;
                                break;
                            } else {
                                i11 = i15 + i16;
                                if (h(arrayList3, arrayList2, i11)) {
                                    i = 1;
                                    break;
                                }
                                i16++;
                            }
                        }
                    }
                }
                if (i == 0) {
                    throw new C50.v(java.text.MessageFormat.format(P50.a.d().V8, next));
                }
                int i17 = (i11 - next.i()) + 1;
                int size2 = arrayList3.size();
                i7 = i11;
                for (int i18 = 1; i18 < size2; i18++) {
                    java.lang.String str = arrayList3.get(i18);
                    char cCharAt = str.charAt(0);
                    if (cCharAt == ' ') {
                        i7++;
                    } else if (cCharAt == '+') {
                        arrayList2.add(i7, str.substring(1));
                        i7++;
                    } else if (cCharAt == '-') {
                        arrayList2.remove(i7);
                    }
                }
                i6 = i17;
                i8 = 0;
            } else {
                if (dVar.D().size() != i9 || !h(arrayList3, arrayList2, i8)) {
                    throw new C50.v(java.text.MessageFormat.format(P50.a.d().V8, next));
                }
                arrayList2.clear();
            }
        }
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public B50.C0198d call() throws C50.AbstractC0228i, java.io.IOException {
        java.io.File fileI;
        java.io.File fileI2;
        a();
        B50.C0198d c0198d = new B50.C0198d();
        try {
            k60.g gVar = new k60.g();
            try {
                gVar.g(this.c);
                this.c.close();
                if (!gVar.d().isEmpty()) {
                    throw new C50.w(gVar.d());
                }
                for (k60.d dVar : gVar.e()) {
                    int i = e()[dVar.e().ordinal()];
                    if (i == 1) {
                        fileI = i(dVar.k(), true);
                        f(fileI, dVar);
                    } else if (i != 2) {
                        if (i == 3) {
                            fileI2 = i(dVar.n(), false);
                            if (!fileI2.delete()) {
                                throw new C50.v(java.text.MessageFormat.format(P50.a.d().p0, fileI2));
                            }
                        } else if (i == 4) {
                            fileI = i(dVar.n(), false);
                            java.io.File fileI3 = i(dVar.k(), false);
                            try {
                                v60.C1758t.z(fileI3.getParentFile(), true);
                                v60.C1758t.I(fileI, fileI3, java.nio.file.StandardCopyOption.ATOMIC_MOVE);
                                f(fileI3, dVar);
                            } catch (java.io.IOException e) {
                                throw new C50.v(java.text.MessageFormat.format(P50.a.d().ca, fileI, fileI3), e);
                            }
                        } else if (i != 5) {
                            fileI2 = null;
                        } else {
                            fileI = i(dVar.n(), false);
                            java.io.File fileI4 = i(dVar.k(), false);
                            v60.C1758t.z(fileI4.getParentFile(), true);
                            java.nio.file.Files.copy(fileI.toPath(), fileI4.toPath(), new java.nio.file.CopyOption[0]);
                            f(fileI4, dVar);
                        }
                        c0198d.a(fileI2);
                    } else {
                        fileI = i(dVar.n(), false);
                        f(fileI, dVar);
                    }
                    fileI2 = fileI;
                    c0198d.a(fileI2);
                }
                c(false);
                return c0198d;
            } catch (java.lang.Throwable th) {
                this.c.close();
                throw th;
            }
        } catch (java.io.IOException e2) {
            throw new C50.v(java.text.MessageFormat.format(P50.a.d().V8, e2.getMessage()), e2);
        }
    }

    public final boolean h(java.util.List<java.lang.String> list, java.util.List<java.lang.String> list2, int i) {
        int size = list.size();
        int size2 = list2.size();
        for (int i2 = 1; i2 < size; i2++) {
            java.lang.String str = list.get(i2);
            char cCharAt = str.charAt(0);
            if (cCharAt == ' ' || cCharAt == '-') {
                if (i >= size2 || !list2.get(i).equals(str.substring(1))) {
                    return false;
                }
                i++;
            }
        }
        return true;
    }

    public final java.io.File i(java.lang.String str, boolean z) throws C50.v {
        java.io.File file = new java.io.File(b().I0(), str);
        if (z) {
            try {
                v60.C1758t.z(file.getParentFile(), true);
                v60.C1758t.c(file);
            } catch (java.io.IOException e) {
                throw new C50.v(java.text.MessageFormat.format(P50.a.d().V2, file), e);
            }
        }
        return file;
    }

    public final boolean k(k60.d dVar) {
        java.util.List<? extends k60.f> listD = dVar.D();
        if (listD == null || listD.isEmpty()) {
            return false;
        }
        return new F50.q(listD.get(listD.size() - 1).d()).g(r0.a() - 1).equals("\\ No newline at end of file");
    }

    public B50.C0197c l(java.io.InputStream inputStream) {
        a();
        this.c = inputStream;
        return this;
    }
}
