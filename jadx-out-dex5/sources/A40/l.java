package A40;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class l {
    public byte[] A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public byte[] H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public byte[] Z;
    public int b;
    public byte[] d;
    public int g;
    public boolean h;
    public boolean i;
    public boolean j;
    public int w;
    public int x;
    public int y;
    public byte[] z;
    public int a = 0;
    public final A40.a c = new A40.a();
    public final int[] e = new int[3240];
    public final int[] f = new int[3240];
    public final A40.h k = new A40.h();
    public final A40.h l = new A40.h();
    public final A40.h m = new A40.h();
    public final int[] n = new int[3];
    public final int[] o = new int[3];
    public final int[] p = new int[6];
    public final int[] q = {16, 15, 11, 4};
    public int r = 0;
    public int s = 0;
    public int t = 0;
    public boolean u = false;
    public int v = 0;
    public int Q = 0;
    public long R = 0;
    public byte[] S = new byte[0];
    public int T = 0;

    public static void a(A40.l lVar) throws java.io.IOException {
        int i = lVar.a;
        if (i == 0) {
            throw new java.lang.IllegalStateException("State MUST be initialized");
        }
        if (i == 11) {
            return;
        }
        lVar.a = 11;
        A40.a.b(lVar.c);
    }

    public static int b(A40.a aVar) {
        if (A40.a.i(aVar, 1) == 0) {
            return 16;
        }
        int i = A40.a.i(aVar, 3);
        if (i != 0) {
            return i + 17;
        }
        int i2 = A40.a.i(aVar, 3);
        if (i2 != 0) {
            return i2 + 8;
        }
        return 17;
    }

    public static void c(A40.l lVar, java.io.InputStream inputStream) throws java.io.IOException {
        if (lVar.a != 0) {
            throw new java.lang.IllegalStateException("State MUST be uninitialized");
        }
        A40.a.e(lVar.c, inputStream);
        int iB = b(lVar.c);
        if (iB == 9) {
            throw new A40.c("Invalid 'windowBits' code");
        }
        int i = 1 << iB;
        lVar.P = i;
        lVar.O = i - 16;
        lVar.a = 1;
    }
}
