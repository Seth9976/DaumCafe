package androidx.compose.ui.graphics;

import android.graphics.ColorSpace.Named;
import android.graphics.ColorSpace.Rgb.TransferParameters;
import android.graphics.ColorSpace.Rgb;
import android.graphics.ColorSpace;
import androidx.compose.ui.graphics.colorspace.D;
import androidx.compose.ui.graphics.colorspace.E;
import androidx.compose.ui.graphics.colorspace.Rgb;
import androidx.compose.ui.graphics.colorspace.i;
import androidx.compose.ui.graphics.colorspace.k;
import kotlin.jvm.internal.A;

public final class l0 {
    public static final l0 INSTANCE;

    static {
        l0.INSTANCE = new l0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final ColorSpace androidColorSpace(i i0) {
        k k0 = k.INSTANCE;
        if(A.areEqual(i0, k0.getSrgb())) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        if(A.areEqual(i0, k0.getAces())) {
            return ColorSpace.get(ColorSpace.Named.ACES);
        }
        if(A.areEqual(i0, k0.getAcescg())) {
            return ColorSpace.get(ColorSpace.Named.ACESCG);
        }
        if(A.areEqual(i0, k0.getAdobeRgb())) {
            return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        }
        if(A.areEqual(i0, k0.getBt2020())) {
            return ColorSpace.get(ColorSpace.Named.BT2020);
        }
        if(A.areEqual(i0, k0.getBt709())) {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
        if(A.areEqual(i0, k0.getCieLab())) {
            return ColorSpace.get(ColorSpace.Named.CIE_LAB);
        }
        if(A.areEqual(i0, k0.getCieXyz())) {
            return ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        }
        if(A.areEqual(i0, k0.getDciP3())) {
            return ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        if(A.areEqual(i0, k0.getDisplayP3())) {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
        if(A.areEqual(i0, k0.getExtendedSrgb())) {
            return ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        }
        if(A.areEqual(i0, k0.getLinearExtendedSrgb())) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        }
        if(A.areEqual(i0, k0.getLinearSrgb())) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        }
        if(A.areEqual(i0, k0.getNtsc1953())) {
            return ColorSpace.get(ColorSpace.Named.NTSC_1953);
        }
        if(A.areEqual(i0, k0.getProPhotoRgb())) {
            return ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        }
        if(A.areEqual(i0, k0.getSmpteC())) {
            return ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        if(i0 instanceof Rgb) {
            float[] arr_f = ((Rgb)i0).getWhitePoint().toXyz$ui_graphics_release();
            D d0 = ((Rgb)i0).getTransferParameters();
            ColorSpace.Rgb.TransferParameters colorSpace$Rgb$TransferParameters0 = d0 == null ? null : new ColorSpace.Rgb.TransferParameters(d0.getA(), d0.getB(), d0.getC(), d0.getD(), d0.getE(), d0.getF(), d0.getGamma());
            return colorSpace$Rgb$TransferParameters0 == null ? new ColorSpace.Rgb(i0.getName(), ((Rgb)i0).getPrimaries$ui_graphics_release(), arr_f, new j0(((Rgb)i0).getOetf(), 0), new j0(((Rgb)i0).getEotf(), 1), i0.getMinValue(0), i0.getMaxValue(0)) : new ColorSpace.Rgb(i0.getName(), ((Rgb)i0).getPrimaries$ui_graphics_release(), arr_f, colorSpace$Rgb$TransferParameters0);
        }
        return ColorSpace.get(ColorSpace.Named.SRGB);
    }

    public static final i composeColorSpace(ColorSpace colorSpace0) {
        int v = colorSpace0.getId();
        if(v == ColorSpace.Named.SRGB.ordinal()) {
            return k.INSTANCE.getSrgb();
        }
        if(v == ColorSpace.Named.ACES.ordinal()) {
            return k.INSTANCE.getAces();
        }
        if(v == ColorSpace.Named.ACESCG.ordinal()) {
            return k.INSTANCE.getAcescg();
        }
        if(v == ColorSpace.Named.ADOBE_RGB.ordinal()) {
            return k.INSTANCE.getAdobeRgb();
        }
        if(v == ColorSpace.Named.BT2020.ordinal()) {
            return k.INSTANCE.getBt2020();
        }
        if(v == ColorSpace.Named.BT709.ordinal()) {
            return k.INSTANCE.getBt709();
        }
        if(v == ColorSpace.Named.CIE_LAB.ordinal()) {
            return k.INSTANCE.getCieLab();
        }
        if(v == ColorSpace.Named.CIE_XYZ.ordinal()) {
            return k.INSTANCE.getCieXyz();
        }
        if(v == ColorSpace.Named.DCI_P3.ordinal()) {
            return k.INSTANCE.getDciP3();
        }
        if(v == ColorSpace.Named.DISPLAY_P3.ordinal()) {
            return k.INSTANCE.getDisplayP3();
        }
        if(v == ColorSpace.Named.EXTENDED_SRGB.ordinal()) {
            return k.INSTANCE.getExtendedSrgb();
        }
        if(v == ColorSpace.Named.LINEAR_EXTENDED_SRGB.ordinal()) {
            return k.INSTANCE.getLinearExtendedSrgb();
        }
        if(v == ColorSpace.Named.LINEAR_SRGB.ordinal()) {
            return k.INSTANCE.getLinearSrgb();
        }
        if(v == ColorSpace.Named.NTSC_1953.ordinal()) {
            return k.INSTANCE.getNtsc1953();
        }
        if(v == ColorSpace.Named.PRO_PHOTO_RGB.ordinal()) {
            return k.INSTANCE.getProPhotoRgb();
        }
        if(v == ColorSpace.Named.SMPTE_C.ordinal()) {
            return k.INSTANCE.getSmpteC();
        }
        if(colorSpace0 instanceof ColorSpace.Rgb) {
            ColorSpace.Rgb.TransferParameters colorSpace$Rgb$TransferParameters0 = ((ColorSpace.Rgb)colorSpace0).getTransferParameters();
            E e0 = ((ColorSpace.Rgb)colorSpace0).getWhitePoint().length == 3 ? new E(((ColorSpace.Rgb)colorSpace0).getWhitePoint()[0], ((ColorSpace.Rgb)colorSpace0).getWhitePoint()[1], ((ColorSpace.Rgb)colorSpace0).getWhitePoint()[2]) : new E(((ColorSpace.Rgb)colorSpace0).getWhitePoint()[0], ((ColorSpace.Rgb)colorSpace0).getWhitePoint()[1]);
            if(colorSpace$Rgb$TransferParameters0 != null) {
                D d0 = new D(colorSpace$Rgb$TransferParameters0.g, colorSpace$Rgb$TransferParameters0.a, colorSpace$Rgb$TransferParameters0.b, colorSpace$Rgb$TransferParameters0.c, colorSpace$Rgb$TransferParameters0.d, colorSpace$Rgb$TransferParameters0.e, colorSpace$Rgb$TransferParameters0.f);
                return new Rgb(((ColorSpace.Rgb)colorSpace0).getName(), ((ColorSpace.Rgb)colorSpace0).getPrimaries(), e0, ((ColorSpace.Rgb)colorSpace0).getTransform(), new k0(colorSpace0, 0), new k0(colorSpace0, 1), colorSpace0.getMinValue(0), colorSpace0.getMaxValue(0), d0, ((ColorSpace.Rgb)colorSpace0).getId());
            }
            return new Rgb(((ColorSpace.Rgb)colorSpace0).getName(), ((ColorSpace.Rgb)colorSpace0).getPrimaries(), e0, ((ColorSpace.Rgb)colorSpace0).getTransform(), new k0(colorSpace0, 0), new k0(colorSpace0, 1), colorSpace0.getMinValue(0), colorSpace0.getMaxValue(0), null, ((ColorSpace.Rgb)colorSpace0).getId());
        }
        return k.INSTANCE.getSrgb();
    }
}

