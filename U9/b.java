package u9;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.model.ShareAppInfo;
import vd.a;
import vd.f;
import vd.g;

public final class b extends LinearLayout implements f {
    public final TextView b;

    public b(Context context0) {
        super(context0);
        View.inflate(this.getContext(), V0.item_share_dialog_list, this);
        this.b = (TextView)this.findViewById(T0.item_share_dialog_name);
    }

    @Override  // vd.f
    public void bind(a a0, Object object0, int v) {
        this.bind(a0, ((ShareAppInfo)object0), v);
    }

    public void bind(a a0, ShareAppInfo shareAppInfo0, int v) {
        String s = shareAppInfo0.getName();
        this.b.setText(s);
    }

    public static g getBuilder() {
        return new u9.a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }
}

