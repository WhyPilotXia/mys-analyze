package c40;

@Q30.b
/* renamed from: c40.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0546a implements c40.InterfaceC0548c {
    @Override // c40.InterfaceC0548c
    public int a(c40.InterfaceC0550e interfaceC0550e, c40.InterfaceC0550e interfaceC0550e2) {
        if (interfaceC0550e != null) {
            return (interfaceC0550e2 == null || interfaceC0550e2.c() < 1) ? c(interfaceC0550e) : interfaceC0550e.c() > 1 ? d(interfaceC0550e, interfaceC0550e2) : b(interfaceC0550e, interfaceC0550e2);
        }
        throw new java.lang.IllegalArgumentException("Planned route may not be null.");
    }

    public int b(c40.InterfaceC0550e interfaceC0550e, c40.InterfaceC0550e interfaceC0550e2) {
        if (interfaceC0550e2.c() <= 1 && interfaceC0550e.t().equals(interfaceC0550e2.t()) && interfaceC0550e.h() == interfaceC0550e2.h()) {
            return (interfaceC0550e.getLocalAddress() == null || interfaceC0550e.getLocalAddress().equals(interfaceC0550e2.getLocalAddress())) ? 0 : -1;
        }
        return -1;
    }

    public int c(c40.InterfaceC0550e interfaceC0550e) {
        return interfaceC0550e.c() > 1 ? 2 : 1;
    }

    public int d(c40.InterfaceC0550e interfaceC0550e, c40.InterfaceC0550e interfaceC0550e2) {
        int iC;
        int iC2;
        if (interfaceC0550e2.c() <= 1 || !interfaceC0550e.t().equals(interfaceC0550e2.t()) || (iC = interfaceC0550e.c()) < (iC2 = interfaceC0550e2.c())) {
            return -1;
        }
        for (int i = 0; i < iC2 - 1; i++) {
            if (!interfaceC0550e.d(i).equals(interfaceC0550e2.d(i))) {
                return -1;
            }
        }
        if (iC > iC2) {
            return 4;
        }
        if ((interfaceC0550e2.a() && !interfaceC0550e.a()) || (interfaceC0550e2.g() && !interfaceC0550e.g())) {
            return -1;
        }
        if (interfaceC0550e.a() && !interfaceC0550e2.a()) {
            return 3;
        }
        if (!interfaceC0550e.g() || interfaceC0550e2.g()) {
            return interfaceC0550e.h() != interfaceC0550e2.h() ? -1 : 0;
        }
        return 5;
    }
}
