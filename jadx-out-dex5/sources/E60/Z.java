package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Z {
    public e60.n0 a;

    public Z(e60.n0 n0Var) {
        this.a = n0Var;
    }

    public static int a(byte[] bArr, int i, int i2) {
        while (i <= i2) {
            byte b = bArr[i];
            if (b != 32 && b != 9 && b != 13) {
                break;
            }
            i++;
        }
        if (i > i2) {
            return -1;
        }
        return i;
    }

    public static void b(byte[] bArr, int i, java.util.List<e60.C0781a0> list, int i2) {
        java.lang.String strI = v60.O.i(bArr, i, i2 + 1);
        e60.C0781a0 c0781a0 = null;
        try {
            int iA = a(bArr, i + 1, i2);
            if (iA != -1 && (c0781a0 = c(bArr, iA, i2)) != null) {
                c0781a0.f(e60.C0781a0.a.COMMENT);
                c0781a0.g(strI);
            }
            if (c0781a0 == null) {
                c0781a0 = new e60.C0781a0(strI);
            }
            list.add(c0781a0);
        } catch (java.lang.Exception unused) {
            list.add(new e60.C0781a0(strI));
        } catch (java.lang.Throwable th) {
            if (c0781a0 == null) {
                c0781a0 = new e60.C0781a0(strI);
            }
            list.add(c0781a0);
            throw th;
        }
    }

    public static e60.C0781a0 c(byte[] bArr, int i, int i2) {
        int iW = v60.O.w(bArr, i, ' ');
        int i3 = 0;
        e60.C0781a0.a aVar = null;
        e60.C0780a c0780aC = null;
        while (i3 < 3 && iW <= i2) {
            if (i3 == 0) {
                aVar = e60.C0781a0.a.parse(new java.lang.String(bArr, i, (iW - i) - 1, java.nio.charset.StandardCharsets.UTF_8));
                if (aVar == null) {
                    return null;
                }
            } else if (i3 == 1) {
                iW = v60.O.w(bArr, i, ' ');
                c0780aC = e60.C0780a.c(iW > i2 + 1 ? new java.lang.String(bArr, i, (i2 - i) + 1, java.nio.charset.StandardCharsets.UTF_8) : new java.lang.String(bArr, i, (iW - i) - 1, java.nio.charset.StandardCharsets.UTF_8));
            } else {
                if (i3 == 2) {
                    return new e60.C0781a0(aVar, c0780aC, v60.O.i(bArr, i, i2 + 1));
                }
                i3++;
            }
            i = iW;
            i3++;
        }
        if (i3 == 2) {
            return new e60.C0781a0(aVar, c0780aC, "");
        }
        return null;
    }

    public java.util.List<e60.C0781a0> d(java.lang.String str, boolean z) throws java.io.IOException {
        byte[] bArrD = v60.A.d(new java.io.File(this.a.B(), str));
        java.util.LinkedList linkedList = new java.util.LinkedList();
        int i = 0;
        while (i < bArrD.length) {
            int iX = v60.O.x(bArrD, i);
            int i2 = iX - 2;
            if (i2 >= 0 && bArrD[i2] == 13) {
                i2 = iX - 3;
            }
            if (bArrD[i] != 35) {
                int iA = a(bArrD, i, i2);
                if (iA != -1) {
                    e60.C0781a0 c0781a0C = c(bArrD, iA, i2);
                    if (c0781a0C != null) {
                        linkedList.add(c0781a0C);
                    }
                } else if (z) {
                    linkedList.add(new e60.C0781a0(v60.O.i(bArrD, i, i2 + 1)));
                }
            } else if (z) {
                b(bArrD, i, linkedList, i2);
            }
            i = iX;
        }
        return linkedList;
    }

    public void e(java.lang.String str, java.util.List<e60.C0781a0> list, boolean z) throws java.io.IOException {
        try {
            java.io.BufferedOutputStream bufferedOutputStream = new java.io.BufferedOutputStream(new java.io.FileOutputStream(new java.io.File(this.a.B(), str), z));
            try {
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                for (e60.C0781a0 c0781a0 : list) {
                    sb.setLength(0);
                    if (e60.C0781a0.a.COMMENT.equals(c0781a0.a)) {
                        sb.append(c0781a0.c());
                    } else {
                        sb.append(c0781a0.b().toToken());
                        sb.append(org.eclipse.jgit.transport.M.c);
                        sb.append(c0781a0.d().l());
                        sb.append(org.eclipse.jgit.transport.M.c);
                        sb.append(c0781a0.e().trim());
                    }
                    sb.append('\n');
                    bufferedOutputStream.write(e60.C0805v.b(sb.toString()));
                }
                bufferedOutputStream.close();
            } catch (java.lang.Throwable th) {
                bufferedOutputStream.close();
                throw th;
            }
        } finally {
        }
    }
}
