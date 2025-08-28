package b5;

import android.util.Property;

public final class h extends Property {
    public static final Property CIRCULAR_REVEAL_SCRIM_COLOR;

    static {
        h.CIRCULAR_REVEAL_SCRIM_COLOR = new h(Integer.class, "circularRevealScrimColor");  // 初始化器: Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V
    }

    public Integer get(j j0) {
        return j0.getCircularRevealScrimColor();
    }

    @Override  // android.util.Property
    public Object get(Object object0) {
        return this.get(((j)object0));
    }

    public void set(j j0, Integer integer0) {
        j0.setCircularRevealScrimColor(((int)integer0));
    }

    @Override  // android.util.Property
    public void set(Object object0, Object object1) {
        this.set(((j)object0), ((Integer)object1));
    }
}

