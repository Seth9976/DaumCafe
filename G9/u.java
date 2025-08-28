package g9;

import D6.a;
import Qb.m;
import Qb.z;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import java.util.function.Supplier;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.model.apply.ApplyImage;
import net.daum.android.cafe.util.z0;

public final class u implements Supplier {
    public final View a;
    public final ImageView b;
    public final v c;

    public u(v v0, View view0) {
        super();
        this.c = v0;
        this.a = view0;
        this.b = (ImageView)view0.findViewById(T0.item_apply_head_image_view_imageview);
    }

    public View get() {
        return this.a;
    }

    @Override
    public Object get() {
        return this.get();
    }

    public void render(ApplyImage applyImage0, int v, boolean z) {
        v v1 = this.c;
        View view0 = this.a;
        if(v1.b.size() == 2) {
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
            viewGroup$LayoutParams0.width = (v1.c.c.getMeasuredWidth() - z0.dp2px(38)) / 2;
            ViewGroup.LayoutParams viewGroup$LayoutParams1 = view0.getLayoutParams();
            viewGroup$LayoutParams1.height = (v1.c.c.getMeasuredWidth() - z0.dp2px(38)) / 2;
        }
        else if(v1.b.size() >= 3) {
            ViewGroup.LayoutParams viewGroup$LayoutParams2 = view0.getLayoutParams();
            viewGroup$LayoutParams2.width = z0.dp2px(0xA0);
        }
        if(z) {
            view0.setPadding(0, 0, 0, 0);
        }
        z z1 = new z().border().reduceLargeBitmap().placeholder(S0.img_placeholder_cafe_648_2);
        m.loadBitmap(this.b, applyImage0.getUrl(), z1);
        view0.setOnClickListener(new a(this, applyImage0, v, 4));
    }
}

