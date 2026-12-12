package org.slf4j.helpers;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class n implements R60.c, java.io.Serializable {
    public static final long b = 7535258609338176893L;
    public java.lang.String a;

    @Override // R60.c
    public java.lang.String getName() {
        return this.a;
    }

    public java.lang.Object o0() throws java.io.ObjectStreamException {
        return R60.e.m(getName());
    }
}
