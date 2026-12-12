package n40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class p implements a40.InterfaceC0500h {
    @Override // a40.InterfaceC0500h
    public long getKeepAliveDuration(P30.w wVar, y40.InterfaceC1890f interfaceC1890f) {
        if (wVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP response may not be null");
        }
        v40.C1655d c1655d = new v40.C1655d(wVar.w(y40.C1889e.q));
        while (c1655d.hasNext()) {
            P30.InterfaceC0307g interfaceC0307gNextElement = c1655d.nextElement();
            java.lang.String name = interfaceC0307gNextElement.getName();
            java.lang.String value = interfaceC0307gNextElement.getValue();
            if (value != null && name.equalsIgnoreCase(org.eclipse.jgit.transport.W0.u)) {
                try {
                    return java.lang.Long.parseLong(value) * 1000;
                } catch (java.lang.NumberFormatException unused) {
                    continue;
                }
            }
        }
        return -1L;
    }
}
