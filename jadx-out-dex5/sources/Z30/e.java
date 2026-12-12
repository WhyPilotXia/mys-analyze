package z30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class e {
    public static final java.util.Comparator<z30.e> c = java.util.Comparator.comparingLong(new java.util.function.ToLongFunction() { // from class: z30.d
        @Override // java.util.function.ToLongFunction
        public final long applyAsLong(java.lang.Object obj) {
            return ((z30.e) obj).a;
        }
    });
    public final long a;
    public final int b;

    public static abstract class a extends z30.e {
        public final byte[] d;

        public a(long j, int i, byte[] bArr) {
            super(j, i);
            this.d = bArr;
        }

        public byte[] d() {
            return (byte[]) this.d.clone();
        }

        public int e() {
            return this.d.length;
        }
    }

    public static final class b extends z30.e {
        public b(long j, int i) {
            super(j, i);
        }

        @Override // z30.e
        public java.lang.String b() {
            return "Element, offset: " + this.a + ", length: " + this.b + ", last: " + (this.a + this.b);
        }
    }

    public e(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public abstract java.lang.String b();
}
