package k50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class s<E> extends k50.f<E> implements g50.InterfaceC0970b, f50.a1 {
    public final f50.c1<k50.s<E>> e;
    public final g50.C0969a f = new g50.C0969a();

    /* JADX WARN: Multi-variable type inference failed */
    public s(f50.c1<? extends k50.s<E>> uudKey) {
        this.e = uudKey;
    }

    @Override // g50.InterfaceC0970b
    @i.i
    public void destroy() {
        this.f.destroy();
        this.e.c(this);
    }

    public void q(org.chromium.base.m host) {
        this.f.a();
        this.e.b(host, this);
    }
}
