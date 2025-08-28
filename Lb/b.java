package lb;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.model.Board;
import vd.a;
import vd.f;
import vd.g;

public final class b extends RelativeLayout implements f {
    public boolean b;

    public b(Context context0) {
        super(context0);
        this.b = false;
        this.getContext();
    }

    @Override  // vd.f
    public void bind(a a0, Object object0, int v) {
        this.bind(a0, ((Board)object0), v);
    }

    public void bind(a a0, Board board0, int v) {
        ((TextView)this.findViewById(0x1020014)).setText(board0.getName());
    }

    public static b build(Context context0) {
        b b0 = new b(context0);
        b0.onFinishInflate();
        return b0;
    }

    public static g getBuilder() {
        return new lb.a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // android.view.View
    public void onFinishInflate() {
        if(!this.b) {
            this.b = true;
            View.inflate(this.getContext(), V0.item_cafe_flatdialog_list, this);
        }
        super.onFinishInflate();
    }
}

