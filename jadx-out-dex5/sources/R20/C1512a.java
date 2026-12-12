package r20;

/* renamed from: r20.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1512a extends r20.d implements m20.i, m20.h {
    public final java.lang.String d;

    public C1512a() {
        this("UTF-8");
    }

    @Override // r20.d
    public byte[] b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return n20.C1169d.u(bArr);
    }

    @Override // r20.d
    public byte[] c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return n20.C1169d.w(bArr);
    }

    @Override // m20.h
    public java.lang.String decode(java.lang.String str) throws m20.C1121e {
        if (str == null) {
            return null;
        }
        try {
            return a(str);
        } catch (java.io.UnsupportedEncodingException e) {
            throw new m20.C1121e(e.getMessage(), e);
        }
    }

    @Override // m20.i
    public java.lang.String e(java.lang.String str) throws m20.C1123g {
        if (str == null) {
            return null;
        }
        return g(str, h());
    }

    @Override // m20.InterfaceC1122f
    public java.lang.Object encode(java.lang.Object obj) throws m20.C1123g {
        if (obj == null) {
            return null;
        }
        if (obj instanceof java.lang.String) {
            return e((java.lang.String) obj);
        }
        throw new m20.C1123g("Objects of type " + obj.getClass().getName() + " cannot be encoded using BCodec");
    }

    @Override // r20.d
    public java.lang.String f() {
        return "B";
    }

    public java.lang.String g(java.lang.String str, java.lang.String str2) throws m20.C1123g {
        if (str == null) {
            return null;
        }
        try {
            return d(str, str2);
        } catch (java.io.UnsupportedEncodingException e) {
            throw new m20.C1123g(e.getMessage(), e);
        }
    }

    public java.lang.String h() {
        return this.d;
    }

    public C1512a(java.lang.String str) {
        this.d = str;
    }

    @Override // m20.InterfaceC1120d
    public java.lang.Object decode(java.lang.Object obj) throws m20.C1121e {
        if (obj == null) {
            return null;
        }
        if (obj instanceof java.lang.String) {
            return decode((java.lang.String) obj);
        }
        throw new m20.C1121e("Objects of type " + obj.getClass().getName() + " cannot be decoded using BCodec");
    }
}
