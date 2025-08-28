package xd;

import U7.l;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.V0;

public final class o extends ArrayAdapter {
    public static final int $stable = 8;
    public final l b;

    public o(Context context0, List list0, l l0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(list0, "objects");
        A.checkNotNullParameter(l0, "onGetView");
        super(context0, V0.item_cafe_flatdialog_multi_choice, 0x1020014, list0);
        this.b = l0;
    }

    @Override  // android.widget.ArrayAdapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        View view1 = super.getView(v, view0, viewGroup0);
        A.checkNotNullExpressionValue(view1, "getView(...)");
        this.b.invoke(v);
        return view1;
    }
}

