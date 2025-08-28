package net.daum.android.cafe.v5.presentation.screen.otable.write;

import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.v5.presentation.model.WriteTargetTable;

public final class n implements c {
    public final int b;
    public final OtableWriteActivity c;

    public n(OtableWriteActivity otableWriteActivity0, int v) {
        this.b = v;
        this.c = otableWriteActivity0;
        super();
    }

    @Override  // androidx.activity.result.c
    public final void onActivityResult(Object object0) {
        OtableWriteActivity otableWriteActivity0 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(((ActivityResult)object0), "result");
            Intent intent0 = ((ActivityResult)object0).getData();
            if(intent0 != null) {
                WriteTargetTable writeTargetTable0 = (WriteTargetTable)y.getParcelableExtraCompat(intent0, "SELECT_TABLE_INFO", WriteTargetTable.class);
                if(writeTargetTable0 != null) {
                    otableWriteActivity0.i().setSelectedTable(writeTargetTable0);
                }
                String s = intent0.getStringExtra("SELECT_TABLE_SECTION_NAME");
                String s1 = "";
                if(s == null) {
                    s = "";
                }
                otableWriteActivity0.D = s;
                String s2 = intent0.getStringExtra("SELECT_TABLE_ACTION_POSITION_NAME");
                if(s2 != null) {
                    s1 = s2;
                }
                otableWriteActivity0.E = s1;
            }
            return;
        }
        A.checkNotNullParameter(((ActivityResult)object0), "result");
        Intent intent1 = ((ActivityResult)object0).getData();
        if(intent1 != null) {
            PostSetting postSetting0 = (PostSetting)y.getParcelableExtraCompat(intent1, "POST_SETTING", PostSetting.class);
            if(postSetting0 != null) {
                otableWriteActivity0.i().setPostSetting(postSetting0);
            }
        }
    }
}

