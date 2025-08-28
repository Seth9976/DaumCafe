package l9;

import android.content.Context;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.util.z0;

public final class l extends FrameLayout {
    public static final int $stable = 8;

    public l(Context context0) {
        A.checkNotNull(context0);
        super(context0);
        this.setBackgroundResource(Q0.bg_2);
        this.setLayoutParams(new ViewGroup.LayoutParams(-1, z0.dp2px(8)));
    }
}

