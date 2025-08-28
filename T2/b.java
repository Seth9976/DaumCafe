package t2;

import com.airbnb.lottie.model.content.Mask.MaskMode;
import com.airbnb.lottie.model.layer.Layer.LayerType;

public abstract class b {
    public static final int[] a;
    public static final int[] b;

    static {
        int[] arr_v = new int[Mask.MaskMode.values().length];
        b.b = arr_v;
        try {
            arr_v[Mask.MaskMode.MASK_MODE_NONE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.b[Mask.MaskMode.MASK_MODE_SUBTRACT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.b[Mask.MaskMode.MASK_MODE_INTERSECT.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.b[Mask.MaskMode.MASK_MODE_ADD.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        int[] arr_v1 = new int[Layer.LayerType.values().length];
        b.a = arr_v1;
        try {
            arr_v1[Layer.LayerType.SHAPE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.a[Layer.LayerType.PRE_COMP.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.a[Layer.LayerType.SOLID.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.a[Layer.LayerType.IMAGE.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.a[Layer.LayerType.NULL.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.a[Layer.LayerType.TEXT.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.a[Layer.LayerType.UNKNOWN.ordinal()] = 7;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

