package o50;

/* renamed from: o50.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1251g extends o50.AbstractC1250f<org.json.JSONObject> {
    public static final o50.l g = new o50.AbstractC1251g.a();

    /* renamed from: o50.g$a */
    public class a extends o50.l {
        @Override // o50.AbstractC1249e
        public boolean f(org.chromium.net.E0 info, java.lang.String newLocationUrl) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    @Override // o50.AbstractC1250f
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public o50.AbstractC1251g g(o50.InterfaceC1247c<? super org.json.JSONObject> listener) {
        super.g(listener);
        return this;
    }

    @Override // o50.AbstractC1250f
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public org.json.JSONObject i(org.chromium.net.E0 info, byte[] bodyBytes) {
        try {
            return new org.json.JSONObject(g.i(info, bodyBytes));
        } catch (org.json.JSONException e) {
            throw new java.lang.IllegalArgumentException("Cannot parse the string as JSON!", e);
        }
    }
}
