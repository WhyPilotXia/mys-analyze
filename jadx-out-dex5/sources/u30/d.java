package U30;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d extends i40.m {
    public d(java.util.List<? extends P30.E> list, java.lang.String str) throws java.io.UnsupportedEncodingException {
        super(Y30.i.i(list, str != null ? str : y40.C1889e.t.name()), i40.C1019g.c("application/x-www-form-urlencoded", str));
    }

    public d(java.lang.Iterable<? extends P30.E> iterable, java.nio.charset.Charset charset) {
        super(Y30.i.h(iterable, charset != null ? charset : y40.C1889e.t), i40.C1019g.d("application/x-www-form-urlencoded", charset));
    }

    public d(java.util.List<? extends P30.E> list) throws java.io.UnsupportedEncodingException {
        this(list, (java.nio.charset.Charset) null);
    }

    public d(java.lang.Iterable<? extends P30.E> iterable) {
        this(iterable, (java.nio.charset.Charset) null);
    }
}
