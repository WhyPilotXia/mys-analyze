package A60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i implements java.io.Closeable {
    public final int a = 1179403647;
    public final java.nio.channels.FileChannel b;

    public i(java.io.File file) {
        if (file == null || !file.exists()) {
            throw new java.lang.IllegalArgumentException("File is null or does not exist");
        }
        this.b = new java.io.FileInputStream(file).getChannel();
    }

    public final long a(A60.d dVar, long j, long j2) {
        for (long j3 = 0; j3 < j; j3++) {
            A60.e eVarB = dVar.b(j3);
            if (eVarB.a == 1) {
                long j4 = eVarB.c;
                if (j4 <= j2 && j2 <= eVarB.d + j4) {
                    return (j2 - j4) + eVarB.b;
                }
            }
        }
        throw new java.lang.IllegalStateException("Could not map vma to file offset!");
    }

    public A60.d b() throws java.io.IOException {
        this.b.position(0L);
        java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(8);
        byteBufferAllocate.order(java.nio.ByteOrder.LITTLE_ENDIAN);
        if (o(byteBufferAllocate, 0L) != 1179403647) {
            throw new java.lang.IllegalArgumentException("Invalid ELF Magic!");
        }
        short sC = c(byteBufferAllocate, 4L);
        boolean z = c(byteBufferAllocate, 5L) == 2;
        if (sC == 1) {
            return new A60.g(z, this);
        }
        if (sC == 2) {
            return new A60.h(z, this);
        }
        throw new java.lang.IllegalStateException("Invalid class type!");
    }

    public short c(java.nio.ByteBuffer byteBuffer, long j) throws java.io.IOException {
        d(byteBuffer, j, 1);
        return (short) (byteBuffer.get() & v60.C1740a.b);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.b.close();
    }

    public void d(java.nio.ByteBuffer byteBuffer, long j, int i) throws java.io.IOException {
        byteBuffer.position(0);
        byteBuffer.limit(i);
        long j2 = 0;
        while (j2 < i) {
            int i2 = this.b.read(byteBuffer, j + j2);
            if (i2 == -1) {
                throw new java.io.EOFException();
            }
            j2 += i2;
        }
        byteBuffer.position(0);
    }

    public int e(java.nio.ByteBuffer byteBuffer, long j) throws java.io.IOException {
        d(byteBuffer, j, 2);
        return byteBuffer.getShort() & 65535;
    }

    public java.util.List f() throws java.io.IOException {
        long j;
        A60.c cVarA;
        this.b.position(0L);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        A60.d dVarB = b();
        java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(8);
        byteBufferAllocate.order(dVarB.a ? java.nio.ByteOrder.BIG_ENDIAN : java.nio.ByteOrder.LITTLE_ENDIAN);
        long j2 = dVarB.f;
        int i = 0;
        if (j2 == 65535) {
            j2 = dVarB.c(0).a;
        }
        long j3 = 0;
        while (true) {
            if (j3 >= j2) {
                j = 0;
                break;
            }
            A60.e eVarB = dVarB.b(j3);
            if (eVarB.a == 2) {
                j = eVarB.b;
                break;
            }
            j3++;
        }
        if (j == 0) {
            return java.util.Collections.unmodifiableList(arrayList);
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        long j4 = 0;
        do {
            cVarA = dVarB.a(j, i);
            long j5 = cVarA.a;
            if (j5 == 1) {
                arrayList2.add(java.lang.Long.valueOf(cVarA.b));
            } else if (j5 == 5) {
                j4 = cVarA.b;
            }
            i++;
        } while (cVarA.a != 0);
        if (j4 == 0) {
            throw new java.lang.IllegalStateException("String table offset not found!");
        }
        long jA = a(dVarB, j2, j4);
        java.util.Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(j(byteBufferAllocate, ((java.lang.Long) it.next()).longValue() + jA));
        }
        return arrayList;
    }

    public long g(java.nio.ByteBuffer byteBuffer, long j) throws java.io.IOException {
        d(byteBuffer, j, 8);
        return byteBuffer.getLong();
    }

    public java.lang.String j(java.nio.ByteBuffer byteBuffer, long j) throws java.io.IOException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        while (true) {
            long j2 = 1 + j;
            short sC = c(byteBuffer, j);
            if (sC == 0) {
                return sb.toString();
            }
            sb.append((char) sC);
            j = j2;
        }
    }

    public long o(java.nio.ByteBuffer byteBuffer, long j) throws java.io.IOException {
        d(byteBuffer, j, 4);
        return byteBuffer.getInt() & 4294967295L;
    }
}
