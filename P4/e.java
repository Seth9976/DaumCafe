package P4;

import android.graphics.drawable.Drawable;
import android.util.Property;
import java.util.WeakHashMap;

public final class e extends Property {
    public static final Property DRAWABLE_ALPHA_COMPAT;

    static {
        e e0 = new e(Integer.class, "drawableAlphaCompat");  // 初始化器: Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V
        new WeakHashMap();
        e.DRAWABLE_ALPHA_COMPAT = e0;
    }

    public Integer get(Drawable drawable0) {
        return drawable0.getAlpha();
    }

    @Override  // android.util.Property
    public Object get(Object object0) {
        return this.get(((Drawable)object0));
    }

    public void set(Drawable drawable0, Integer integer0) {
        drawable0.setAlpha(((int)integer0));
    }

    @Override  // android.util.Property
    public void set(Object object0, Object object1) {
        this.set(((Drawable)object0), ((Integer)object1));
    }
}

