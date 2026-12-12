package j60;

/* renamed from: j60.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1050a implements j60.InterfaceC1059j {
    @Override // j60.InterfaceC1059j
    public j60.C1055f a(j60.C1055f c1055f, j60.C1055f c1055f2, j60.C1055f c1055f3, e60.V v, e60.T t) throws java.io.IOException {
        if (c1055f2 == null) {
            return c1055f3;
        }
        if (c1055f3 == null || c1055f2.Q0().w(c1055f3.Q0())) {
            return c1055f2;
        }
        e60.U uV = v.V(c1055f2.Q0());
        e60.U uV2 = v.V(c1055f3.Q0());
        try {
            w60.y yVar = new w60.y(uV.j(), uV2.j());
            try {
                return new j60.C1055f(c1055f2, t.g(3, uV.g() + uV2.g(), yVar));
            } finally {
                yVar.close();
            }
        } finally {
        }
    }
}
