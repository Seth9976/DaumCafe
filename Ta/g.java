package ta;

import Ib.q3;
import android.view.LayoutInflater;
import android.view.View;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.extension.ViewKt;

public final class g {
    public g(s s0) {
        super();
    }

    public final i create(View view0, String s, boolean z, boolean z1) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(s, "keyword");
        q3 q30 = q3.inflate(LayoutInflater.from(view0.getContext()));
        A.checkNotNullExpressionValue(q30, "inflate(...)");
        if(z) {
            ViewKt.setVisible(q30.unsubscribeFromBoardButton);
            q30.unsubscribeFromBoardText.setText(s);
        }
        if(z1) {
            ViewKt.setVisible(q30.unsubscribeFromAllBoardButton);
            q30.unsubscribeFromAllBoardText.setText(s);
        }
        return new i(q30, view0, null);
    }
}

