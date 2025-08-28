package za;

import android.content.Context;
import android.text.Spanned;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.model.Cafe;
import vd.a;
import vd.g;

public final class f extends RelativeLayout implements vd.f {
    public final TextView b;

    public f(Context context0) {
        super(context0);
        View.inflate(this.getContext(), V0.item_edit_my_cafe, this);
        this.b = (TextView)this.findViewById(T0.item_edit_my_cafe_text_title);
    }

    @Override  // vd.f
    public void bind(a a0, Object object0, int v) {
        this.bind(a0, ((Cafe)object0), v);
    }

    public void bind(a a0, Cafe cafe0, int v) {
        this.setTitle(cafe0);
    }

    public static g getBuilder() {
        return new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private void setTitle(Cafe cafe0) {
        Spanned spanned0 = cafe0.getEscapedGrpname();
        this.b.setText(spanned0);
    }
}

