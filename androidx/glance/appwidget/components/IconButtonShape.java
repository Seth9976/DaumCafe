package androidx.glance.appwidget.components;

import android.os.Build.VERSION;
import androidx.glance.appwidget.f0;
import androidx.glance.appwidget.g0;
import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000E\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B/\b\u0002\u0012\b\b\u0001\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001A\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001A\u0004\b\u000B\u0010\fR\u0017\u0010\u0004\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001A\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\n\u001A\u0004\b\u000E\u0010\fR\u001D\u0010\u0007\u001A\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0007\u0010\u000F\u001A\u0004\b\u0010\u0010\u0011j\u0002\b\u0012j\u0002\b\u0013\u0082\u0002\u000B\n\u0005\b¡\u001E0\u0001\n\u0002\b!¨\u0006\u0014"}, d2 = {"Landroidx/glance/appwidget/components/IconButtonShape;", "", "", "shape", "cornerRadius", "ripple", "Lg0/j;", "defaultSize", "<init>", "(Ljava/lang/String;IIIIF)V", "I", "getShape", "()I", "getCornerRadius", "getRipple", "F", "getDefaultSize-D9Ej5fM", "()F", "Square", "Circle", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class IconButtonShape extends Enum {
    private static final IconButtonShape[] $VALUES;
    public static final enum IconButtonShape Circle;
    public static final enum IconButtonShape Square;
    private final int cornerRadius;
    private final float defaultSize;
    private final int ripple;
    private final int shape;

    private static final IconButtonShape[] $values() [...] // Inlined contents

    static {
        int v = 0;
        IconButtonShape.Square = new IconButtonShape("Square", 0, g0.glance_component_btn_square, f0.glance_component_square_icon_button_corners, (Build.VERSION.SDK_INT >= 0x1F ? 0 : g0.glance_component_square_button_ripple), 60.0f);
        int v1 = g0.glance_component_btn_circle;
        int v2 = f0.glance_component_circle_icon_button_corners;
        if(Build.VERSION.SDK_INT < 0x1F) {
            v = g0.glance_component_circle_button_ripple;
        }
        IconButtonShape.Circle = new IconButtonShape("Circle", 1, v1, v2, v, 48.0f);
        IconButtonShape.$VALUES = new IconButtonShape[]{IconButtonShape.Square, IconButtonShape.Circle};
    }

    private IconButtonShape(String s, int v, int v1, int v2, int v3, float f) {
        super(s, v);
        this.shape = v1;
        this.cornerRadius = v2;
        this.ripple = v3;
        this.defaultSize = f;
    }

    public final int getCornerRadius() {
        return this.cornerRadius;
    }

    public final float getDefaultSize-D9Ej5fM() {
        return this.defaultSize;
    }

    public final int getRipple() {
        return this.ripple;
    }

    public final int getShape() {
        return this.shape;
    }

    public static IconButtonShape valueOf(String s) {
        return (IconButtonShape)Enum.valueOf(IconButtonShape.class, s);
    }

    public static IconButtonShape[] values() {
        return (IconButtonShape[])IconButtonShape.$VALUES.clone();
    }
}

