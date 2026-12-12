package U20;

/* renamed from: U20.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0359b extends U20.AbstractC0360c {

    /* renamed from: U20.b$a */
    public static class a {
        public final int a;
        public final U20.v[] b;
        public final U20.AbstractC0359b.C0065b[] c;
        public final U20.v d;
        public int e;
        public int[] f;

        public a(int i, U20.v vVar, U20.v[] vVarArr, U20.AbstractC0359b.C0065b[] c0065bArr) {
            this.a = i;
            this.d = vVar;
            this.b = vVarArr;
            this.c = c0065bArr;
        }

        public java.util.List a() {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            int i = 0;
            while (true) {
                U20.v[] vVarArr = this.b;
                if (i >= vVarArr.length) {
                    arrayList.add(this.d);
                    return arrayList;
                }
                arrayList.add(vVarArr[i]);
                arrayList.addAll(this.c[i].a());
                i++;
            }
        }

        public int b() {
            int iB = 4;
            for (int i = 0; i < this.a; i++) {
                iB = iB + 2 + this.c[i].b();
            }
            return iB;
        }

        public void c(U20.z zVar) {
            this.d.d(zVar);
            this.e = zVar.i(this.d);
            this.f = new int[this.a];
            int i = 0;
            while (true) {
                U20.v[] vVarArr = this.b;
                if (i >= vVarArr.length) {
                    return;
                }
                vVarArr[i].d(zVar);
                this.f[i] = zVar.i(this.b[i]);
                this.c[i].c(zVar);
                i++;
            }
        }

        public void d(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
            dataOutputStream.writeShort(this.e);
            dataOutputStream.writeShort(this.a);
            for (int i = 0; i < this.a; i++) {
                dataOutputStream.writeShort(this.f[i]);
                this.c[i].d(dataOutputStream);
            }
        }
    }

    /* renamed from: U20.b$b, reason: collision with other inner class name */
    public static class C0065b {
        public final java.lang.Object a;
        public final int b;
        public int c = -1;

        public C0065b(int i, java.lang.Object obj) {
            this.b = i;
            this.a = obj;
        }

        public java.util.List a() {
            java.util.ArrayList arrayList = new java.util.ArrayList(1);
            java.lang.Object obj = this.a;
            if (obj instanceof U20.C0375s) {
                arrayList.add(((U20.C0375s) obj).r);
                arrayList.add(((U20.C0375s) this.a).p);
            } else if (obj instanceof U20.B) {
                arrayList.add(obj);
            } else if (obj instanceof U20.AbstractC0359b.C0065b[]) {
                for (U20.AbstractC0359b.C0065b c0065b : (U20.AbstractC0359b.C0065b[]) obj) {
                    arrayList.addAll(c0065b.a());
                }
            } else if (obj instanceof U20.AbstractC0359b.a) {
                arrayList.addAll(((U20.AbstractC0359b.a) obj).a());
            }
            return arrayList;
        }

        public int b() {
            int i = this.b;
            if (i == 64) {
                return ((U20.AbstractC0359b.a) this.a).b() + 1;
            }
            int iB = 3;
            if (i != 70 && i != 83 && i != 99) {
                if (i == 101) {
                    return 5;
                }
                if (i != 115 && i != 73 && i != 74 && i != 90) {
                    if (i == 91) {
                        for (U20.AbstractC0359b.C0065b c0065b : (U20.AbstractC0359b.C0065b[]) this.a) {
                            iB += c0065b.b();
                        }
                        return iB;
                    }
                    switch (i) {
                        case M60.a.h /* 66 */:
                        case M60.a.i /* 67 */:
                        case 68:
                            break;
                        default:
                            return 0;
                    }
                }
            }
            return 3;
        }

        public void c(U20.z zVar) {
            java.lang.Object obj = this.a;
            if (obj instanceof U20.AbstractC0364g) {
                ((U20.AbstractC0364g) obj).d(zVar);
                this.c = zVar.i((U20.AbstractC0364g) this.a);
                return;
            }
            if (obj instanceof U20.C0363f) {
                ((U20.C0363f) obj).d(zVar);
                this.c = zVar.i((U20.C0363f) this.a);
                return;
            }
            if (obj instanceof U20.v) {
                ((U20.v) obj).d(zVar);
                this.c = zVar.i((U20.v) this.a);
                return;
            }
            if (obj instanceof U20.C0375s) {
                ((U20.C0375s) obj).d(zVar);
                return;
            }
            if (obj instanceof U20.AbstractC0359b.a) {
                ((U20.AbstractC0359b.a) obj).c(zVar);
                return;
            }
            if (obj instanceof U20.AbstractC0359b.C0065b[]) {
                for (U20.AbstractC0359b.C0065b c0065b : (U20.AbstractC0359b.C0065b[]) obj) {
                    c0065b.c(zVar);
                }
            }
        }

        public void d(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
            dataOutputStream.writeByte(this.b);
            int i = this.c;
            if (i != -1) {
                dataOutputStream.writeShort(i);
                return;
            }
            java.lang.Object obj = this.a;
            if (obj instanceof U20.C0375s) {
                ((U20.C0375s) obj).h(dataOutputStream);
                return;
            }
            if (obj instanceof U20.AbstractC0359b.a) {
                ((U20.AbstractC0359b.a) obj).d(dataOutputStream);
                return;
            }
            if (!(obj instanceof U20.AbstractC0359b.C0065b[])) {
                throw new java.lang.Error("");
            }
            U20.AbstractC0359b.C0065b[] c0065bArr = (U20.AbstractC0359b.C0065b[]) obj;
            dataOutputStream.writeShort(c0065bArr.length);
            for (U20.AbstractC0359b.C0065b c0065b : c0065bArr) {
                c0065b.d(dataOutputStream);
            }
        }
    }

    public AbstractC0359b(U20.v vVar) {
        super(vVar);
    }
}
