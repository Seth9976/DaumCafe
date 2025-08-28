package b5;

import android.util.Property;

public final class g extends Property {
    public static final Property CIRCULAR_REVEAL;

    static {
        g.CIRCULAR_REVEAL = new g(i.class, "circularReveal");  // 初始化器: Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V
    }

    public i get(j j0) {
        return j0.getRevealInfo();
    }

    @Override  // android.util.Property
    public Object get(Object object0) {
        return this.get(((j)object0));
    }

    public void set(j j0, i i0) {
        j0.setRevealInfo(i0);
    }

    @Override  // android.util.Property
    public void set(Object object0, Object object1) {
        this.set(((j)object0), ((i)object1));
    }
}

