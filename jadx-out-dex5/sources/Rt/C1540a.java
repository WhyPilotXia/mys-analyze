package rt;

/* renamed from: rt.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1540a implements yt.l {

    @D60.l
    public final nt.f a;

    @D60.m
    public final g.a<androidx.activity.result.ActivityResult> b;

    public C1540a(@D60.l nt.f fVar, @D60.m g.a<androidx.activity.result.ActivityResult> aVar) {
        kotlin.jvm.internal.K.p(fVar, "handler");
        this.a = fVar;
        this.b = aVar;
    }

    @Override // yt.l
    @D60.m
    public java.lang.Object a(@D60.l yt.l.a aVar, @D60.l Wy.f<? super yt.e> fVar) throws yt.f {
        Ky.V<java.lang.Integer, java.lang.Integer> vB;
        Ky.V<java.lang.Integer, java.lang.Integer> vB2;
        yt.d dVarA = aVar.a();
        yt.o oVarB = aVar.b();
        if (oVarB == null) {
            return new yt.e.a(new yt.n("error,route meta is null"));
        }
        try {
            java.lang.Class<?> clsM = oVarB.m();
            android.content.Context context = aVar.getContext();
            android.content.Intent intent = new android.content.Intent(context, clsM);
            intent.setData(dVarA.c());
            intent.setAction(dVarA.a());
            java.lang.Integer numE = dVarA.e();
            if (numE != null) {
                intent.setFlags(numE.intValue());
            }
            intent.putExtras(dVarA.d());
            java.lang.Integer numG = dVarA.g();
            int iIntValue = numG != null ? numG.intValue() : -1;
            if (context instanceof android.app.Activity) {
                g.a<androidx.activity.result.ActivityResult> aVar2 = this.b;
                if (aVar2 != null) {
                    this.a.n((android.app.Activity) context, intent, aVar2);
                } else if (iIntValue >= 0) {
                    ((android.app.Activity) context).startActivityForResult(intent, iIntValue, dVarA.f());
                } else {
                    context.startActivity(intent, dVarA.f());
                }
            } else {
                intent.addFlags(x60.c.C);
                context.startActivity(intent, dVarA.f());
            }
            if ((context instanceof android.app.Activity) && dVarA.b() != null && ((vB = dVarA.b()) == null || ((java.lang.Number) vB.e()).intValue() != -1 || (vB2 = dVarA.b()) == null || ((java.lang.Number) vB2.f()).intValue() != -1)) {
                Ky.V<java.lang.Integer, java.lang.Integer> vB3 = dVarA.b();
                kotlin.jvm.internal.K.m(vB3);
                int iIntValue2 = ((java.lang.Number) vB3.e()).intValue();
                Ky.V<java.lang.Integer, java.lang.Integer> vB4 = dVarA.b();
                kotlin.jvm.internal.K.m(vB4);
                ((android.app.Activity) context).overridePendingTransition(iIntValue2, ((java.lang.Number) vB4.f()).intValue());
            }
            return yt.e.c.a;
        } catch (android.content.ActivityNotFoundException e) {
            return new yt.e.a(new yt.n(e.getMessage()));
        }
    }

    @Override // yt.l
    public int getPriority() {
        return Integer.MAX_VALUE;
    }
}
