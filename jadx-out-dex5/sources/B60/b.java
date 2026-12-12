package B60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b implements android.os.Handler.Callback {
    public static final B60.b c = new B60.b();
    public final java.util.Map b = new java.util.HashMap();
    public final android.os.Handler a = new android.os.Handler(android.os.Looper.getMainLooper(), this);

    public static B60.b a() {
        return c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(android.view.View view) {
        if ((view.getContext() instanceof android.app.Activity) && (view instanceof B60.d)) {
            android.app.Activity activity = (android.app.Activity) view.getContext();
            if (activity.isDestroyed()) {
                return;
            }
            android.app.FragmentManager fragmentManager = activity.getFragmentManager();
            B60.c cVar = (B60.c) this.b.get(fragmentManager);
            if (cVar == null) {
                B60.c cVar2 = (B60.c) fragmentManager.findFragmentByTag("io.pag.manager");
                if (cVar2 == null) {
                    cVar2 = new B60.c();
                    this.b.put(fragmentManager, cVar2);
                    fragmentManager.beginTransaction().add(cVar2, "io.pag.manager").commitAllowingStateLoss();
                    this.a.obtainMessage(1, fragmentManager).sendToTarget();
                }
                cVar = cVar2;
            }
            cVar.a((B60.d) view);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(android.os.Message message) {
        if (message.what != 1) {
            return false;
        }
        android.app.FragmentManager fragmentManager = (android.app.FragmentManager) message.obj;
        B60.c cVar = (B60.c) fragmentManager.findFragmentByTag("io.pag.manager");
        if (fragmentManager.isDestroyed()) {
            android.util.Log.w("Lifecycle", "Parent was destroyed before our Fragment could be added.");
        } else if (cVar != this.b.get(fragmentManager)) {
            android.util.Log.w("Lifecycle", "adding Fragment failed.");
        }
        this.b.remove(fragmentManager);
        return true;
    }
}
