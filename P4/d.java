package P4;

import O4.f;
import android.util.Property;
import android.view.ViewGroup;

public final class d extends Property {
    public static final Property CHILDREN_ALPHA;

    static {
        d.CHILDREN_ALPHA = new d(Float.class, "childrenAlpha");  // 初始化器: Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V
    }

    public Float get(ViewGroup viewGroup0) {
        Float float0 = (Float)viewGroup0.getTag(f.mtrl_internal_children_alpha_tag);
        return float0 == null ? 1.0f : float0;
    }

    @Override  // android.util.Property
    public Object get(Object object0) {
        return this.get(((ViewGroup)object0));
    }

    public void set(ViewGroup viewGroup0, Float float0) {
        float f = (float)float0;
        viewGroup0.setTag(f.mtrl_internal_children_alpha_tag, float0);
        int v = viewGroup0.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            viewGroup0.getChildAt(v1).setAlpha(f);
        }
    }

    @Override  // android.util.Property
    public void set(Object object0, Object object1) {
        this.set(((ViewGroup)object0), ((Float)object1));
    }
}

