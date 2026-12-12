package W50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b {
    public static final byte[] a(byte[] bArr, byte[] bArr2) {
        return b(bArr, bArr2, null);
    }

    public static final byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            i = i8 + 1;
            byte b = bArr2[i8];
            i9 |= (b & 127) << i10;
            i10 += 7;
            if ((b & org.apache.commons.compress.archivers.zip.X.y) == 0) {
                break;
            }
            i8 = i;
        }
        if (bArr.length != i9) {
            throw new java.lang.IllegalArgumentException(P50.a.d().K);
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i2 = i + 1;
            int i13 = bArr2[i];
            i11 |= (i13 & 127) << i12;
            i12 += 7;
            if ((i13 & 128) == 0) {
                break;
            }
            i = i2;
        }
        if (bArr3 == null) {
            bArr3 = new byte[i11];
        } else if (bArr3.length != i11) {
            throw new java.lang.IllegalArgumentException(P50.a.d().za);
        }
        int i14 = 0;
        while (i2 < bArr2.length) {
            int i15 = i2 + 1;
            byte b2 = bArr2[i2];
            int i16 = b2 & v60.C1740a.b;
            if ((b2 & org.apache.commons.compress.archivers.zip.X.y) != 0) {
                if ((b2 & 1) != 0) {
                    i3 = i2 + 2;
                    i4 = bArr2[i15] & v60.C1740a.b;
                } else {
                    i3 = i15;
                    i4 = 0;
                }
                if ((b2 & 2) != 0) {
                    i4 |= (bArr2[i3] & v60.C1740a.b) << 8;
                    i3++;
                }
                if ((b2 & 4) != 0) {
                    i4 |= (bArr2[i3] & v60.C1740a.b) << 16;
                    i3++;
                }
                if ((b2 & 8) != 0) {
                    i4 |= (bArr2[i3] & v60.C1740a.b) << 24;
                    i3++;
                }
                if ((b2 & 16) != 0) {
                    i5 = i3 + 1;
                    i6 = bArr2[i3] & v60.C1740a.b;
                } else {
                    i5 = i3;
                    i6 = 0;
                }
                if ((b2 & 32) != 0) {
                    i6 |= (bArr2[i5] & v60.C1740a.b) << 8;
                    i5++;
                }
                if ((b2 & 64) != 0) {
                    i7 = i5 + 1;
                    i6 |= (bArr2[i5] & v60.C1740a.b) << 16;
                } else {
                    i7 = i5;
                }
                if (i6 == 0) {
                    i6 = 65536;
                }
                java.lang.System.arraycopy(bArr, i4, bArr3, i14, i6);
                i14 += i6;
                i2 = i7;
            } else {
                if (i16 == 0) {
                    throw new java.lang.IllegalArgumentException(P50.a.d().kd);
                }
                java.lang.System.arraycopy(bArr2, i15, bArr3, i14, i16);
                i2 = i15 + i16;
                i14 += i16;
            }
        }
        return bArr3;
    }

    public static java.lang.String c(byte[] bArr) {
        return d(bArr, true);
    }

    public static java.lang.String d(byte[] bArr, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        long j = 0;
        int i5 = 0;
        int i6 = 0;
        long j2 = 0;
        while (true) {
            i = i5 + 1;
            j2 |= (r4 & 127) << i6;
            i6 += 7;
            if ((bArr[i5] & org.apache.commons.compress.archivers.zip.X.y) == 0) {
                break;
            }
            i5 = i;
        }
        int i7 = 0;
        while (true) {
            i2 = i + 1;
            j |= (r8 & 127) << i7;
            i7 += 7;
            if ((bArr[i] & org.apache.commons.compress.archivers.zip.X.y) == 0) {
                break;
            }
            i = i2;
        }
        if (z) {
            sb.append("DELTA( BASE=");
            sb.append(j2);
            sb.append(" RESULT=");
            sb.append(j);
            sb.append(" )\n");
        }
        while (i2 < bArr.length) {
            int i8 = i2 + 1;
            byte b = bArr[i2];
            int i9 = b & v60.C1740a.b;
            if ((b & org.apache.commons.compress.archivers.zip.X.y) != 0) {
                if ((b & 1) != 0) {
                    i2 += 2;
                    i3 = bArr[i8] & v60.C1740a.b;
                } else {
                    i2 = i8;
                    i3 = 0;
                }
                if ((b & 2) != 0) {
                    i3 |= (bArr[i2] & v60.C1740a.b) << 8;
                    i2++;
                }
                if ((b & 4) != 0) {
                    i3 |= (bArr[i2] & v60.C1740a.b) << 16;
                    i2++;
                }
                if ((b & 8) != 0) {
                    i3 |= (bArr[i2] & v60.C1740a.b) << 24;
                    i2++;
                }
                if ((b & 16) != 0) {
                    i4 = bArr[i2] & v60.C1740a.b;
                    i2++;
                } else {
                    i4 = 0;
                }
                if ((b & 32) != 0) {
                    i4 |= (bArr[i2] & v60.C1740a.b) << 8;
                    i2++;
                }
                if ((b & 64) != 0) {
                    i4 |= (bArr[i2] & v60.C1740a.b) << 16;
                    i2++;
                }
                if (i4 == 0) {
                    i4 = 65536;
                }
                sb.append("  COPY  (");
                sb.append(i3);
                sb.append(org.slf4j.helpers.c.f);
                sb.append(i4);
                sb.append(")\n");
            } else {
                if (i9 == 0) {
                    throw new java.lang.IllegalArgumentException(P50.a.d().kd);
                }
                sb.append("  INSERT(");
                i2 = i8 + i9;
                sb.append(v60.L.a.c(v60.O.i(bArr, i8, i2)));
                sb.append(")\n");
            }
        }
        return sb.toString();
    }

    public static long e(byte[] bArr) {
        int i = 0;
        long j = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            j |= (r0 & 127) << i2;
            i2 += 7;
            if ((bArr[i] & org.apache.commons.compress.archivers.zip.X.y) == 0) {
                return j;
            }
            i = i3;
        }
    }

    public static long f(byte[] bArr) {
        int i;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = i3 + 1;
            if ((bArr[i3] & org.apache.commons.compress.archivers.zip.X.y) == 0) {
                break;
            }
            i3 = i;
        }
        long j = 0;
        while (true) {
            int i4 = i + 1;
            j |= (r2 & 127) << i2;
            i2 += 7;
            if ((bArr[i] & org.apache.commons.compress.archivers.zip.X.y) == 0) {
                return j;
            }
            i = i4;
        }
    }
}
