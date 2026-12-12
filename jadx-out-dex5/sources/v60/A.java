package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class A {
    public static int a(java.nio.channels.ReadableByteChannel readableByteChannel, byte[] bArr, int i, int i2) throws java.io.IOException {
        int i3 = 0;
        if (i2 == 0) {
            return 0;
        }
        while (i2 > 0) {
            int i4 = readableByteChannel.read(java.nio.ByteBuffer.wrap(bArr, i, i2));
            if (i4 <= 0) {
                break;
            }
            i += i4;
            i2 -= i4;
            i3 += i4;
        }
        if (i3 != 0) {
            return i3;
        }
        return -1;
    }

    public static int b(java.io.InputStream inputStream, byte[] bArr, int i) throws java.io.IOException {
        int i2 = 0;
        while (true) {
            int i3 = inputStream.read(bArr, i, bArr.length - i);
            if (i3 < 0 || i2 >= bArr.length) {
                break;
            }
            i += i3;
            i2 += i3;
        }
        return i2;
    }

    public static void c(java.io.InputStream inputStream, byte[] bArr, int i, int i2) throws java.io.IOException {
        while (i2 > 0) {
            int i3 = inputStream.read(bArr, i, i2);
            if (i3 <= 0) {
                throw new java.io.EOFException(P50.a.d().Ra);
            }
            i += i3;
            i2 -= i3;
        }
    }

    public static final byte[] d(java.io.File file) throws java.io.IOException {
        return e(file, Integer.MAX_VALUE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        if (r4 >= r2.length) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        r6 = new byte[r4];
        java.lang.System.arraycopy(r2, 0, r6, 0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
    
        r2 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        return r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0062 A[LOOP:0: B:7:0x001a->B:29:0x0062, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0053 A[EDGE_INSN: B:41:0x0053->B:21:0x0053 BREAK  A[LOOP:0: B:7:0x001a->B:29:0x0062], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final byte[] e(java.io.File file, int i) throws java.io.IOException {
        int i2;
        try {
            w60.q qVar = new w60.q(file);
            try {
                long jMax = java.lang.Math.max(file.length(), 1L);
                if (jMax > i) {
                    throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().J4, file));
                }
                byte[] bArr = new byte[(int) jMax];
                int i3 = 0;
                while (true) {
                    if (bArr.length != i3) {
                        i2 = qVar.read(bArr, i3, bArr.length - i3);
                        if (i2 >= 0) {
                            break;
                        }
                        i3 += i2;
                    } else if (bArr.length != i) {
                        byte[] bArr2 = new byte[java.lang.Math.min(bArr.length * 2, i)];
                        java.lang.System.arraycopy(bArr, 0, bArr2, 0, i3);
                        bArr = bArr2;
                        i2 = qVar.read(bArr, i3, bArr.length - i3);
                        if (i2 >= 0) {
                        }
                    } else if (qVar.read() >= 0) {
                        throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().J4, file));
                    }
                }
            } catch (java.lang.Throwable th) {
                qVar.close();
                throw th;
            }
        } finally {
        }
    }

    public static java.lang.String f(java.io.Reader reader, int i) throws java.io.IOException {
        char c;
        if (!reader.markSupported()) {
            java.lang.StringBuilder sb = i > 0 ? new java.lang.StringBuilder(i) : new java.lang.StringBuilder();
            do {
                int i2 = reader.read();
                if (i2 == -1) {
                    break;
                }
                c = (char) i2;
                sb.append(c);
            } while (c != '\n');
            return sb.toString();
        }
        if (i <= 0) {
            i = 1024;
        }
        int i3 = i;
        java.lang.StringBuilder sb2 = new java.lang.StringBuilder(i3);
        char[] cArr = new char[i3];
        while (true) {
            reader.mark(i3);
            int i4 = reader.read(cArr);
            if (i4 < 0) {
                reader.reset();
                return sb2.toString();
            }
            for (int i5 = 0; i5 < i4; i5++) {
                if (cArr[i5] == '\n') {
                    int i6 = i5 + 1;
                    j(reader, i6);
                    sb2.append(cArr, 0, i6);
                    return sb2.toString();
                }
            }
            if (i4 > 0) {
                sb2.append(cArr, 0, i4);
            }
            j(reader, i4);
        }
    }

    public static java.util.List<java.lang.String> g(java.lang.String str) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int i = 0;
        while (true) {
            if (i >= str.length()) {
                break;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt == '\n') {
                arrayList.add(sb.toString());
                sb.setLength(0);
            } else if (cCharAt == '\r') {
                i++;
                if (i >= str.length()) {
                    arrayList.add(sb.toString());
                    break;
                }
                char cCharAt2 = str.charAt(i);
                arrayList.add(sb.toString());
                sb.setLength(0);
                if (cCharAt2 != '\n') {
                    sb.append(cCharAt2);
                }
            } else {
                sb.append(cCharAt);
            }
            i++;
        }
        arrayList.add(sb.toString());
        return arrayList;
    }

    public static final byte[] h(java.io.File file, int i) throws java.io.IOException {
        try {
            w60.q qVar = new w60.q(file);
            try {
                byte[] bArr = new byte[i];
                int i2 = 0;
                while (true) {
                    int i3 = qVar.read(bArr, i2, i - i2);
                    if (i3 <= 0) {
                        break;
                    }
                    i2 += i3;
                }
                if (i2 == i) {
                    qVar.close();
                    return bArr;
                }
                byte[] bArr2 = new byte[i2];
                java.lang.System.arraycopy(bArr, 0, bArr2, 0, i2);
                qVar.close();
                return bArr2;
            } catch (java.lang.Throwable th) {
                qVar.close();
                throw th;
            }
        } finally {
        }
    }

    public static java.nio.ByteBuffer i(java.io.InputStream inputStream, int i) throws java.io.IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 < 0) {
                return java.nio.ByteBuffer.wrap(bArr, 0, i2);
            }
            i2 += i3;
        }
        int i4 = inputStream.read();
        if (i4 < 0) {
            return java.nio.ByteBuffer.wrap(bArr, 0, i2);
        }
        try {
            v60.h0.d dVar = new v60.h0.d(Integer.MAX_VALUE);
            try {
                dVar.write(bArr);
                dVar.write(i4);
                dVar.a(inputStream);
                return java.nio.ByteBuffer.wrap(dVar.x());
            } finally {
                dVar.close();
            }
        } finally {
        }
    }

    public static void j(java.io.Reader reader, long j) throws java.io.IOException {
        reader.reset();
        while (j > 0) {
            long jSkip = reader.skip(j);
            if (jSkip <= 0) {
                throw new java.io.EOFException(P50.a.d().Ta);
            }
            j -= jSkip;
        }
    }

    public static void k(java.io.InputStream inputStream, long j) throws java.io.IOException {
        while (j > 0) {
            long jSkip = inputStream.skip(j);
            if (jSkip <= 0) {
                throw new java.io.EOFException(P50.a.d().Ta);
            }
            j -= jSkip;
        }
    }
}
