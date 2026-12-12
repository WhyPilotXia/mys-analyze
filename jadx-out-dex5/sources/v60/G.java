package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class G {
    public static final R60.c a = R60.e.l(v60.G.class);

    public static javax.management.ObjectName a(java.lang.Class cls, java.lang.String str) throws javax.management.MalformedObjectNameException {
        return new javax.management.ObjectName(java.lang.String.format("org.eclipse.jgit/%s:type=%s", str, cls.getSimpleName()));
    }

    @A50.b
    public static javax.management.ObjectInstance b(java.lang.Object obj, java.lang.String str) {
        try {
            boolean zP = false;
            for (java.lang.Class<?> cls : obj.getClass().getInterfaces()) {
                zP = v60.g0.i().s().p(e60.C0802s.e1, cls.getSimpleName(), false);
                if (zP) {
                    break;
                }
            }
            if (!zP) {
                return null;
            }
            javax.management.MBeanServer platformMBeanServer = java.lang.management.ManagementFactory.getPlatformMBeanServer();
            try {
                javax.management.ObjectName objectNameA = a(obj.getClass(), str);
                if (platformMBeanServer.isRegistered(objectNameA)) {
                    platformMBeanServer.unregisterMBean(objectNameA);
                }
                return platformMBeanServer.registerMBean(obj, objectNameA);
            } catch (javax.management.NotCompliantMBeanException e) {
                e = e;
                a.b(e.getMessage(), e);
                return null;
            } catch (javax.management.MBeanRegistrationException e2) {
                e = e2;
                a.b(e.getMessage(), e);
                return null;
            } catch (javax.management.MalformedObjectNameException e3) {
                e = e3;
                a.b(e.getMessage(), e);
                return null;
            } catch (javax.management.InstanceAlreadyExistsException e4) {
                e = e4;
                a.b(e.getMessage(), e);
                return null;
            } catch (javax.management.InstanceNotFoundException e5) {
                e = e5;
                a.b(e.getMessage(), e);
                return null;
            }
        } catch (H50.C0246g | java.io.IOException e6) {
            a.b(e6.getMessage(), e6);
            return null;
        }
    }
}
