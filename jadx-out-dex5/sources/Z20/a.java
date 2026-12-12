package Z20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a {
    public java.awt.image.BufferedImage a(java.awt.image.BufferedImage bufferedImage, java.awt.color.ColorSpace colorSpace, java.awt.color.ColorSpace colorSpace2) {
        java.awt.RenderingHints renderingHints = new java.awt.RenderingHints(java.awt.RenderingHints.KEY_RENDERING, java.awt.RenderingHints.VALUE_RENDER_QUALITY);
        renderingHints.put(java.awt.RenderingHints.KEY_COLOR_RENDERING, java.awt.RenderingHints.VALUE_COLOR_RENDER_QUALITY);
        renderingHints.put(java.awt.RenderingHints.KEY_DITHERING, java.awt.RenderingHints.VALUE_DITHER_ENABLE);
        return m(new java.awt.image.ColorConvertOp(colorSpace, colorSpace2, renderingHints).filter(m(bufferedImage, colorSpace), (java.awt.image.BufferedImage) null), colorSpace2);
    }

    public java.awt.image.BufferedImage b(java.awt.image.BufferedImage bufferedImage, java.awt.color.ColorSpace colorSpace, java.awt.color.ColorSpace colorSpace2) throws java.awt.image.ImagingOpException {
        java.awt.RenderingHints renderingHints = new java.awt.RenderingHints(java.awt.RenderingHints.KEY_RENDERING, java.awt.RenderingHints.VALUE_RENDER_QUALITY);
        renderingHints.put(java.awt.RenderingHints.KEY_COLOR_RENDERING, java.awt.RenderingHints.VALUE_COLOR_RENDER_QUALITY);
        renderingHints.put(java.awt.RenderingHints.KEY_DITHERING, java.awt.RenderingHints.VALUE_DITHER_ENABLE);
        java.awt.image.BufferedImage bufferedImageM = m(bufferedImage, colorSpace);
        java.awt.image.ColorConvertOp colorConvertOp = new java.awt.image.ColorConvertOp(colorSpace, colorSpace2, renderingHints);
        return m(colorConvertOp.filter(m(colorConvertOp.filter(bufferedImageM, (java.awt.image.BufferedImage) null), colorSpace), (java.awt.image.BufferedImage) null), colorSpace2);
    }

    public java.awt.image.BufferedImage c(java.awt.image.BufferedImage bufferedImage, java.awt.color.ICC_Profile iCC_Profile, java.awt.color.ICC_Profile iCC_Profile2) {
        return a(bufferedImage, new java.awt.color.ICC_ColorSpace(iCC_Profile), new java.awt.color.ICC_ColorSpace(iCC_Profile2));
    }

    public java.awt.image.BufferedImage d(java.awt.image.BufferedImage bufferedImage, java.awt.color.ColorSpace colorSpace) {
        return a(bufferedImage, colorSpace, java.awt.image.ColorModel.getRGBdefault().getColorSpace());
    }

    public java.awt.image.BufferedImage e(java.awt.image.BufferedImage bufferedImage, java.awt.color.ColorSpace colorSpace) {
        java.awt.color.ColorSpace colorSpace2 = bufferedImage.getColorModel().getColorSpace();
        java.awt.RenderingHints renderingHints = new java.awt.RenderingHints(java.awt.RenderingHints.KEY_RENDERING, java.awt.RenderingHints.VALUE_RENDER_QUALITY);
        renderingHints.put(java.awt.RenderingHints.KEY_COLOR_RENDERING, java.awt.RenderingHints.VALUE_COLOR_RENDER_QUALITY);
        renderingHints.put(java.awt.RenderingHints.KEY_DITHERING, java.awt.RenderingHints.VALUE_DITHER_ENABLE);
        return m(new java.awt.image.ColorConvertOp(colorSpace2, colorSpace, renderingHints).filter(bufferedImage, (java.awt.image.BufferedImage) null), colorSpace);
    }

    public java.awt.image.BufferedImage f(java.awt.image.BufferedImage bufferedImage, java.awt.color.ICC_Profile iCC_Profile) {
        return e(bufferedImage, new java.awt.color.ICC_ColorSpace(iCC_Profile));
    }

    public java.awt.image.BufferedImage g(java.awt.image.BufferedImage bufferedImage) {
        return e(bufferedImage, java.awt.image.ColorModel.getRGBdefault().getColorSpace());
    }

    public java.awt.image.BufferedImage h(java.awt.image.BufferedImage bufferedImage, java.io.File file) throws Z20.h, java.io.IOException {
        java.awt.color.ICC_Profile iCC_ProfileT = Z20.l.t(file);
        return iCC_ProfileT == null ? bufferedImage : d(bufferedImage, new java.awt.color.ICC_ColorSpace(iCC_ProfileT));
    }

    public final int i(int i) {
        int i2 = 0;
        while (i != 0) {
            i2 += i & 1;
            i >>>= 1;
        }
        return i2;
    }

    public java.awt.image.ColorModel j(java.awt.image.BufferedImage bufferedImage, java.awt.color.ColorSpace colorSpace) throws java.awt.image.ImagingOpException {
        return k(bufferedImage, colorSpace, false);
    }

    public java.awt.image.ColorModel k(java.awt.image.BufferedImage bufferedImage, java.awt.color.ColorSpace colorSpace, boolean z) throws java.awt.image.ImagingOpException {
        return l(bufferedImage.getColorModel(), colorSpace, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.awt.image.ImagingOpException */
    public java.awt.image.ColorModel l(java.awt.image.ColorModel colorModel, java.awt.color.ColorSpace colorSpace, boolean z) throws java.awt.image.ImagingOpException {
        if (colorModel instanceof java.awt.image.ComponentColorModel) {
            java.awt.image.ComponentColorModel componentColorModel = (java.awt.image.ComponentColorModel) colorModel;
            return z ? new java.awt.image.ComponentColorModel(colorSpace, false, false, 1, componentColorModel.getTransferType()) : new java.awt.image.ComponentColorModel(colorSpace, componentColorModel.hasAlpha(), componentColorModel.isAlphaPremultiplied(), componentColorModel.getTransparency(), componentColorModel.getTransferType());
        }
        if (!(colorModel instanceof java.awt.image.DirectColorModel)) {
            throw new java.awt.image.ImagingOpException("Could not clone unknown ColorModel Type.");
        }
        java.awt.image.DirectColorModel directColorModel = (java.awt.image.DirectColorModel) colorModel;
        return new java.awt.image.DirectColorModel(colorSpace, i(directColorModel.getRedMask() | directColorModel.getGreenMask() | directColorModel.getBlueMask() | directColorModel.getAlphaMask()), directColorModel.getRedMask(), directColorModel.getGreenMask(), directColorModel.getBlueMask(), directColorModel.getAlphaMask(), directColorModel.isAlphaPremultiplied(), directColorModel.getTransferType());
    }

    public java.awt.image.BufferedImage m(java.awt.image.BufferedImage bufferedImage, java.awt.color.ColorSpace colorSpace) throws java.awt.image.ImagingOpException {
        return o(bufferedImage, j(bufferedImage, colorSpace));
    }

    public java.awt.image.BufferedImage n(java.awt.image.BufferedImage bufferedImage, java.awt.color.ICC_Profile iCC_Profile) throws java.awt.image.ImagingOpException {
        return m(bufferedImage, new java.awt.color.ICC_ColorSpace(iCC_Profile));
    }

    public java.awt.image.BufferedImage o(java.awt.image.BufferedImage bufferedImage, java.awt.image.ColorModel colorModel) throws java.awt.image.ImagingOpException {
        return new java.awt.image.BufferedImage(colorModel, bufferedImage.getRaster(), false, (java.util.Hashtable) null);
    }
}
