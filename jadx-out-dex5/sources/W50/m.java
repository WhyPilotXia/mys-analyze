package W50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class m {
    public W50.m a;
    public W50.m b;
    public W50.p c;
    public byte[] d;
    public W50.h e;

    public static W50.m a(int i) {
        W50.m mVar = new W50.m();
        int i2 = 0;
        W50.m mVar2 = mVar;
        while (i2 < i) {
            W50.m mVar3 = new W50.m();
            mVar3.a = mVar2;
            mVar2.b = mVar3;
            i2++;
            mVar2 = mVar3;
        }
        mVar2.b = mVar;
        mVar.a = mVar2;
        return mVar;
    }

    public final int b() {
        return this.c.i1();
    }

    public final boolean c() {
        return this.c == null;
    }

    public final void d(W50.m mVar) {
        W50.m mVar2 = mVar.a;
        mVar2.b = mVar.b;
        mVar.b.a = mVar2;
        mVar.b = this.b;
        mVar.a = this;
        this.b.a = mVar;
        this.b = mVar;
    }

    public final void e(W50.p pVar) {
        this.c = pVar;
        this.e = null;
        this.d = null;
    }

    public final int f() {
        return this.c.m1();
    }

    public final int g() {
        return this.c.U0();
    }
}
