package net.daum.android.cafe.v5.presentation.screen.otable.write.setting;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.model.TableType;
import net.daum.android.cafe.v5.presentation.screen.otable.write.PostSetting;

public final class c {
    public c(s s0) {
        super();
    }

    public final Intent newIntent(Context context0, TableType tableType0, PostSetting postSetting0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(postSetting0, "postSetting");
        Intent intent0 = new Intent(context0, OtableWriteSettingActivity.class);
        intent0.putExtra("TABLE_TYPE", tableType0);
        intent0.putExtra("POST_SETTING", postSetting0);
        return intent0;
    }
}

