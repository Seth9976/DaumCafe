package r;

import android.graphics.drawable.Drawable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public abstract class y0 {
    public static final boolean a;
    public static final Method b;
    public static final Field c;
    public static final Field d;
    public static final Field e;
    public static final Field f;

    static {
        boolean z;
        Field field3;
        Field field1;
        Field field0;
        Method method0;
        Class class0;
        try {
            class0 = Class.forName("android.graphics.Insets");
            method0 = null;
            method0 = Drawable.class.getMethod("getOpticalInsets", null);
        }
        catch(NoSuchMethodException unused_ex) {
            method0 = null;
            field0 = null;
            field1 = null;
            goto label_22;
        }
        catch(ClassNotFoundException unused_ex) {
            method0 = null;
            field0 = null;
            field1 = null;
            goto label_22;
        }
        catch(NoSuchFieldException unused_ex) {
            field0 = null;
            field1 = null;
            goto label_22;
        }
        try {
            field0 = null;
            field0 = class0.getField("left");
            field1 = null;
            field1 = class0.getField("top");
            goto label_24;
        }
        catch(NoSuchMethodException | ClassNotFoundException unused_ex) {
            field1 = null;
            goto label_22;
        }
        catch(NoSuchFieldException unused_ex) {
        }
        field1 = null;
        goto label_22;
        try {
            field1 = null;
            field1 = class0.getField("top");
            goto label_24;
        }
        catch(NoSuchMethodException | ClassNotFoundException | NoSuchFieldException unused_ex) {
        }
    label_22:
        Field field2 = null;
        goto label_31;
        try {
        label_24:
            field2 = class0.getField("right");
        }
        catch(NoSuchMethodException | ClassNotFoundException | NoSuchFieldException unused_ex) {
            field2 = null;
            goto label_31;
        }
        try {
            field3 = class0.getField("bottom");
            z = true;
            goto label_33;
        }
        catch(NoSuchMethodException | ClassNotFoundException | NoSuchFieldException unused_ex) {
        }
    label_31:
        field3 = null;
        z = false;
    label_33:
        if(z) {
            y0.b = method0;
            y0.c = field0;
            y0.d = field1;
            y0.e = field2;
            y0.f = field3;
            y0.a = true;
            return;
        }
        y0.b = null;
        y0.c = null;
        y0.d = null;
        y0.e = null;
        y0.f = null;
        y0.a = false;
    }
}

