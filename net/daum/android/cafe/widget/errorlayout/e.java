package net.daum.android.cafe.widget.errorlayout;

import android.text.Spanned;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.MainApplication;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.util.p0;

public final class e {
    public e(s s0) {
        super();
    }

    public final ErrorLayoutType getNoPermLayout(CafeInfo cafeInfo0, Board board0, Member member0, int v) {
        Spanned spanned0 = p0.getReadNoPermString(MainApplication.Companion.getInstance().getApplicationContext(), cafeInfo0, board0, member0, v);
        ErrorLayoutType.NO_PERMISSION.setDesc(spanned0);
        return ErrorLayoutType.NO_PERMISSION;
    }
}

