package Z20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c {
    public static final java.util.logging.Logger a = java.util.logging.Logger.getLogger(Z20.c.class.getName());

    public final java.lang.String a(java.awt.color.ColorSpace colorSpace) {
        int type = colorSpace.getType();
        if (type == 5) {
            return "TYPE_RGB";
        }
        if (type == 9) {
            return "TYPE_CMYK";
        }
        switch (type) {
            case 1000:
                return "CS_sRGB";
            case 1001:
                return "CS_CIEXYZ";
            case 1002:
                return "CS_PYCC";
            case 1003:
                return "CS_GRAY";
            case 1004:
                return "CS_LINEAR_RGB";
            default:
                return "unknown";
        }
    }

    public void b(java.awt.image.BufferedImage bufferedImage) {
        c("", bufferedImage);
    }

    public void c(java.lang.String str, java.awt.image.BufferedImage bufferedImage) {
        a.fine(str + ": dump");
        e(str, bufferedImage.getColorModel().getColorSpace());
        d(str, bufferedImage);
    }

    public void d(java.lang.String str, java.awt.image.BufferedImage bufferedImage) {
        java.lang.String[] propertyNames = bufferedImage.getPropertyNames();
        if (propertyNames == null) {
            a.fine(str + ": no props");
            return;
        }
        for (java.lang.String str2 : propertyNames) {
            a.fine(str + ": " + str2 + ": " + bufferedImage.getProperty(str2));
        }
    }

    public void e(java.lang.String str, java.awt.color.ColorSpace colorSpace) {
        java.util.logging.Logger logger = a;
        logger.fine(str + ": type: " + colorSpace.getType() + " (" + a(colorSpace) + ")");
        if (colorSpace instanceof java.awt.color.ICC_ColorSpace) {
            new K30.d().r(((java.awt.color.ICC_ColorSpace) colorSpace).getProfile().getData()).a(str);
            return;
        }
        logger.fine(str + ": Unknown ColorSpace: " + colorSpace.getClass().getName());
    }
}
