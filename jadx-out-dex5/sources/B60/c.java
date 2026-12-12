package B60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c extends android.app.Fragment {
    public final java.util.Set a = java.util.Collections.newSetFromMap(new java.util.WeakHashMap());
    public final java.lang.Object b = new java.lang.Object();

    public void a(B60.d dVar) {
        synchronized (this.b) {
            this.a.add(dVar);
        }
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        synchronized (this.b) {
            try {
                for (B60.d dVar : this.a) {
                    if (dVar != null) {
                        dVar.onResume();
                    }
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
