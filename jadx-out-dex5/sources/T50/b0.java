package T50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class b0 {
    public final int a;
    public final int b;

    public static final class a extends T50.b0 {
        public final T50.a0 c;
        public final byte[] d;

        public a(T50.a0 a0Var, byte[] bArr, @A50.b W50.q qVar) {
            super((a0Var.hashCode() * 31) + java.util.Arrays.hashCode(bArr), qVar);
            this.c = a0Var;
            this.d = bArr;
        }

        @Override // T50.b0
        public boolean equals(java.lang.Object obj) {
            if (obj instanceof T50.b0.a) {
                T50.b0.a aVar = (T50.b0.a) obj;
                if (this.a == aVar.a && this.c.equals(aVar.c) && java.util.Arrays.equals(this.d, aVar.d)) {
                    return true;
                }
            }
            return false;
        }
    }

    public static final class b extends T50.b0 {
        public final T50.b0 c;

        public b(T50.b0 b0Var) {
            super(b0Var.a + 1, null);
            this.c = b0Var;
        }

        @Override // T50.b0
        public boolean equals(java.lang.Object obj) {
            return (obj instanceof T50.b0.b) && this.c.equals(((T50.b0.b) obj).c);
        }
    }

    public b0(int i, @A50.b W50.q qVar) {
        this.a = i * 31;
        this.b = qVar == null ? 0 : qVar.c();
    }

    public static T50.b0 a(T50.a0 a0Var, java.lang.String str, @A50.b W50.q qVar) {
        return new T50.b0.a(a0Var, str.getBytes(java.nio.charset.StandardCharsets.UTF_8), qVar);
    }

    public abstract boolean equals(java.lang.Object obj);

    public int hashCode() {
        return this.a;
    }

    public java.lang.String toString() {
        return java.lang.String.format("DfsStreamKey[hash=%08x]", java.lang.Integer.valueOf(this.a));
    }
}
