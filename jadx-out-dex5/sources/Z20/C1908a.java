package z20;

/* renamed from: z20.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1908a extends z20.AbstractC1914g {

    /* renamed from: z20.a$a, reason: collision with other inner class name */
    public class C0191a extends java.io.InputStream {
        public boolean a;
        public javax.crypto.CipherInputStream b;
        public final /* synthetic */ z20.C1913f c;
        public final /* synthetic */ java.lang.String d;
        public final /* synthetic */ byte[] e;
        public final /* synthetic */ java.io.InputStream f;

        public C0191a(z20.C1913f c1913f, java.lang.String str, byte[] bArr, java.io.InputStream inputStream) {
            this.c = c1913f;
            this.d = str;
            this.e = bArr;
            this.f = inputStream;
        }

        public final javax.crypto.CipherInputStream a() throws javax.crypto.NoSuchPaddingException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.io.IOException, java.security.InvalidAlgorithmParameterException {
            byte[] bArrDigest;
            if (this.a) {
                return this.b;
            }
            byte[] bArr = this.c.d;
            if (bArr == null) {
                throw new java.io.IOException("Missing AES256 properties in " + this.d);
            }
            if (bArr.length < 2) {
                throw new java.io.IOException("AES256 properties too short in " + this.d);
            }
            int i = bArr[0];
            int i2 = i & 255;
            int i3 = i & 63;
            int i4 = bArr[1];
            int i5 = ((i2 >> 6) & 1) + (i4 & 15);
            int i6 = ((i2 >> 7) & 1) + ((i4 & 255) >> 4);
            int i7 = i6 + 2;
            if (i7 + i5 > bArr.length) {
                throw new java.io.IOException("Salt size + IV size too long in " + this.d);
            }
            byte[] bArr2 = new byte[i6];
            java.lang.System.arraycopy(bArr, 2, bArr2, 0, i6);
            byte[] bArr3 = new byte[16];
            java.lang.System.arraycopy(this.c.d, i7, bArr3, 0, i5);
            if (this.e == null) {
                throw new s20.C1543b(this.d);
            }
            if (i3 == 63) {
                bArrDigest = new byte[32];
                java.lang.System.arraycopy(bArr2, 0, bArrDigest, 0, i6);
                byte[] bArr4 = this.e;
                java.lang.System.arraycopy(bArr4, 0, bArrDigest, i6, java.lang.Math.min(bArr4.length, 32 - i6));
            } else {
                try {
                    java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("SHA-256");
                    byte[] bArr5 = new byte[8];
                    for (long j = 0; j < (1 << i3); j++) {
                        messageDigest.update(bArr2);
                        messageDigest.update(this.e);
                        messageDigest.update(bArr5);
                        for (int i8 = 0; i8 < 8; i8++) {
                            byte b = (byte) (bArr5[i8] + 1);
                            bArr5[i8] = b;
                            if (b != 0) {
                                break;
                            }
                        }
                    }
                    bArrDigest = messageDigest.digest();
                } catch (java.security.NoSuchAlgorithmException e) {
                    throw new java.io.IOException("SHA-256 is unsupported by your Java implementation", e);
                }
            }
            javax.crypto.spec.SecretKeySpec secretKeySpec = new javax.crypto.spec.SecretKeySpec(bArrDigest, "AES");
            try {
                javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("AES/CBC/NoPadding");
                cipher.init(2, secretKeySpec, new javax.crypto.spec.IvParameterSpec(bArr3));
                javax.crypto.CipherInputStream cipherInputStream = new javax.crypto.CipherInputStream(this.f, cipher);
                this.b = cipherInputStream;
                this.a = true;
                return cipherInputStream;
            } catch (java.security.GeneralSecurityException e2) {
                throw new java.io.IOException("Decryption error (do you have the JCE Unlimited Strength Jurisdiction Policy Files installed?)", e2);
            }
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            javax.crypto.CipherInputStream cipherInputStream = this.b;
            if (cipherInputStream != null) {
                cipherInputStream.close();
            }
        }

        @Override // java.io.InputStream
        public int read() throws java.io.IOException {
            return a().read();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
            return a().read(bArr, i, i2);
        }
    }

    public C1908a() {
        super(new java.lang.Class[0]);
    }

    @Override // z20.AbstractC1914g
    public java.io.InputStream b(java.lang.String str, java.io.InputStream inputStream, long j, z20.C1913f c1913f, byte[] bArr, int i) throws java.io.IOException {
        return new z20.C1908a.C0191a(c1913f, str, bArr, inputStream);
    }
}
