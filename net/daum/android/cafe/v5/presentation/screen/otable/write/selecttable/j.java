package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class j {
    public j(s s0) {
        super();
    }

    public final Intent newIntent(Context context0, String s, String s1, String s2) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "contents");
        A.checkNotNullParameter(s2, "selectTableActionPositionName");
        Intent intent0 = new Intent(context0, OtableWriteSelectTableActivity.class);
        intent0.putExtra("TITLE", s);
        intent0.putExtra("CONTENT", s1);
        intent0.putExtra("SELECT_TABLE_ACTION_POSITION_NAME", s2);
        return intent0;
    }
}

