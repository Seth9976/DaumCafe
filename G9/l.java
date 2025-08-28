package g9;

import android.view.View;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.util.function.Supplier;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;

public final class l implements Supplier {
    public final View a;
    public final TextView b;

    public l(View view0) {
        super();
        this.a = view0;
        this.b = (TextView)view0.findViewById(T0.item_apply_list_head_applyer_count);
    }

    public View get() {
        return this.a;
    }

    @Override
    public Object get() {
        return this.get();
    }

    public void render(int v) {
        String s = this.a.getContext().getString(Z0.ApplyBoard_text_participate_cnt, new Object[]{new DecimalFormat("#,###,###").format(((long)v))});
        this.b.setText(s);
    }
}

