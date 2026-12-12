package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class L {
    public static final v60.L.c a;
    public static final v60.L b;
    public static final v60.L.a c = new v60.L.a();
    public static final v60.L.b d = new v60.L.b();

    public static class a extends v60.L {
        @Override // v60.L
        public java.lang.String b(byte[] bArr, int i, int i2) {
            int i3;
            byte[] bArr2 = new byte[i2 - i];
            int i4 = 0;
            boolean z = false;
            while (i < i2) {
                int i5 = i + 1;
                byte b = bArr[i];
                if (b != 39) {
                    if (b != 92) {
                        i3 = i4 + 1;
                        bArr2[i4] = b;
                    } else if (z || i5 == i2) {
                        i3 = i4 + 1;
                        bArr2[i4] = b;
                    } else {
                        i += 2;
                        bArr2[i4] = bArr[i5];
                        i4++;
                    }
                    i4 = i3;
                } else {
                    z = !z;
                }
                i = i5;
            }
            return v60.O.g(java.nio.charset.StandardCharsets.UTF_8, bArr2, 0, i4);
        }

        @Override // v60.L
        public java.lang.String c(java.lang.String str) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append('\'');
            int i = 0;
            int i2 = 0;
            while (i < str.length()) {
                char cCharAt = str.charAt(i);
                if (cCharAt == '!' || cCharAt == '\'') {
                    sb.append((java.lang.CharSequence) str, i2, i);
                    sb.append('\'');
                    sb.append('\\');
                    sb.append(str.charAt(i));
                    sb.append('\'');
                    i2 = i + 1;
                }
                i++;
            }
            sb.append((java.lang.CharSequence) str, i2, i);
            sb.append('\'');
            return sb.toString();
        }
    }

    public static class b extends v60.L.a {
        @Override // v60.L.a, v60.L
        public java.lang.String c(java.lang.String str) {
            if (str.matches("^~[A-Za-z0-9_-]+$")) {
                return str + K50.c.r;
            }
            if (!str.matches("^~[A-Za-z0-9_-]*/.*$")) {
                return super.c(str);
            }
            int iIndexOf = str.indexOf(47) + 1;
            if (iIndexOf == str.length()) {
                return str;
            }
            return java.lang.String.valueOf(str.substring(0, iIndexOf)) + super.c(str.substring(iIndexOf));
        }
    }

    static {
        v60.L.c cVar = null;
        a = new v60.L.c(true, cVar);
        b = new v60.L.c(false, cVar);
    }

    public java.lang.String a(java.lang.String str) {
        byte[] bArrB = e60.C0805v.b(str);
        return b(bArrB, 0, bArrB.length);
    }

    public abstract java.lang.String b(byte[] bArr, int i, int i2);

    public abstract java.lang.String c(java.lang.String str);

    public static final class c extends v60.L {
        public static final byte[] f;
        public final boolean e;

        static {
            byte[] bArr = new byte[128];
            f = bArr;
            java.util.Arrays.fill(bArr, (byte) -1);
            for (int i = 48; i <= 57; i++) {
                f[i] = 0;
            }
            for (int i2 = 97; i2 <= 122; i2++) {
                f[i2] = 0;
            }
            for (int i3 = 65; i3 <= 90; i3++) {
                f[i3] = 0;
            }
            byte[] bArr2 = f;
            bArr2[32] = 0;
            bArr2[36] = 0;
            bArr2[37] = 0;
            bArr2[38] = 0;
            bArr2[42] = 0;
            bArr2[43] = 0;
            bArr2[44] = 0;
            bArr2[45] = 0;
            bArr2[46] = 0;
            bArr2[47] = 0;
            bArr2[58] = 0;
            bArr2[59] = 0;
            bArr2[61] = 0;
            bArr2[63] = 0;
            bArr2[64] = 0;
            bArr2[95] = 0;
            bArr2[94] = 0;
            bArr2[124] = 0;
            bArr2[126] = 0;
            bArr2[7] = 97;
            bArr2[8] = 98;
            bArr2[12] = 102;
            bArr2[10] = 110;
            bArr2[13] = X50.r.f;
            bArr2[9] = 116;
            bArr2[11] = 118;
            bArr2[92] = 92;
            bArr2[34] = 34;
        }

        public c(boolean z) {
            this.e = z;
        }

        public static java.lang.String d(byte[] bArr, int i, int i2) {
            int i3;
            byte b;
            byte[] bArr2 = new byte[i2 - i];
            int i4 = 0;
            while (true) {
                if (i < i2) {
                    int i5 = i + 1;
                    byte b2 = bArr[i];
                    if (b2 != 92) {
                        bArr2[i4] = b2;
                        i4++;
                        i = i5;
                    } else if (i5 == i2) {
                        bArr2[i4] = 92;
                        i4++;
                    } else {
                        int i6 = i + 2;
                        byte b3 = bArr[i5];
                        if (b3 == 34 || b3 == 92) {
                            bArr2[i4] = bArr[i + 1];
                            i4++;
                            i = i6;
                        } else {
                            if (b3 == 102) {
                                i3 = i4 + 1;
                                bArr2[i4] = U20.D.m;
                            } else if (b3 == 110) {
                                i3 = i4 + 1;
                                bArr2[i4] = 10;
                            } else if (b3 == 114) {
                                i3 = i4 + 1;
                                bArr2[i4] = 13;
                            } else if (b3 == 116) {
                                i3 = i4 + 1;
                                bArr2[i4] = 9;
                            } else if (b3 == 118) {
                                i3 = i4 + 1;
                                bArr2[i4] = U20.D.j;
                            } else if (b3 == 97) {
                                i3 = i4 + 1;
                                bArr2[i4] = 7;
                            } else if (b3 != 98) {
                                switch (b3) {
                                    case 48:
                                    case 49:
                                    case 50:
                                    case 51:
                                        int i7 = bArr[i + 1] - A20.i.Q0;
                                        i = i6;
                                        for (int i8 = 1; i8 < 3 && i < i2 && 48 <= (b = bArr[i]) && b <= 55; i8++) {
                                            i7 = (i7 << 3) | (b - 48);
                                            i++;
                                        }
                                        bArr2[i4] = (byte) i7;
                                        i4++;
                                        continue;
                                    default:
                                        int i9 = i4 + 1;
                                        bArr2[i4] = 92;
                                        i4 += 2;
                                        bArr2[i9] = bArr[i + 1];
                                        break;
                                }
                                i = i6;
                            } else {
                                i3 = i4 + 1;
                                bArr2[i4] = 8;
                            }
                            i4 = i3;
                            i = i6;
                        }
                    }
                }
            }
            return v60.O.g(java.nio.charset.StandardCharsets.UTF_8, bArr2, 0, i4);
        }

        @Override // v60.L
        public java.lang.String b(byte[] bArr, int i, int i2) {
            if (2 <= i2 - i && bArr[i] == 34) {
                int i3 = i2 - 1;
                if (bArr[i3] == 34) {
                    return d(bArr, i + 1, i3);
                }
            }
            return v60.O.g(java.nio.charset.StandardCharsets.UTF_8, bArr, i, i2);
        }

        @Override // v60.L
        public java.lang.String c(java.lang.String str) {
            int i;
            if (str.isEmpty()) {
                return "\"\"";
            }
            byte[] bArrB = e60.C0805v.b(str);
            byte[] bArr = new byte[(bArrB.length * 4) + 2];
            bArr[0] = 34;
            boolean z = true;
            int i2 = 1;
            for (byte b : bArrB) {
                int i3 = b & v60.C1740a.b;
                byte[] bArr2 = f;
                if (i3 < bArr2.length) {
                    byte b2 = bArr2[i3];
                    if (b2 == 0) {
                        i = i2 + 1;
                        bArr[i2] = (byte) i3;
                        i2 = i;
                    } else {
                        if (b2 > 0) {
                            int i4 = i2 + 1;
                            bArr[i2] = 92;
                            i2 += 2;
                            bArr[i4] = b2;
                        } else {
                            bArr[i2] = 92;
                            bArr[i2 + 1] = (byte) (((i3 >> 6) & 3) + 48);
                            int i5 = i2 + 3;
                            bArr[i2 + 2] = (byte) (((i3 >> 3) & 7) + 48);
                            i2 += 4;
                            bArr[i5] = (byte) ((b & 7) + 48);
                        }
                        z = false;
                    }
                } else {
                    if (!this.e) {
                        i = i2 + 1;
                        bArr[i2] = (byte) i3;
                        i2 = i;
                    }
                    bArr[i2] = 92;
                    bArr[i2 + 1] = (byte) (((i3 >> 6) & 3) + 48);
                    int i52 = i2 + 3;
                    bArr[i2 + 2] = (byte) (((i3 >> 3) & 7) + 48);
                    i2 += 4;
                    bArr[i52] = (byte) ((b & 7) + 48);
                    z = false;
                }
            }
            if (z) {
                return str;
            }
            bArr[i2] = 34;
            return new java.lang.String(bArr, 0, i2 + 1, java.nio.charset.StandardCharsets.UTF_8);
        }

        public /* synthetic */ c(boolean z, v60.L.c cVar) {
            this(z);
        }
    }
}
