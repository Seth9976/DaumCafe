package net.daum.android.cafe.v5.presentation.screen.otable.write;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.model.TableType;
import net.daum.android.cafe.v5.presentation.model.WriteTargetTable;

public final class o {
    public o(s s0) {
        super();
    }

    public final Intent newIntentForModify(Context context0, long v, String s, TableType tableType0, String s1) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(tableType0, "tableType");
        A.checkNotNullParameter(s1, "postId");
        Intent intent0 = new Intent(context0, OtableWriteActivity.class);
        intent0.putExtra("MODE", new Modify(new WriteTargetTable(v, s, tableType0), s1));
        return intent0;
    }

    public final Intent newIntentForWrite(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "profileId");
        Intent intent0 = new Intent(context0, OtableWriteActivity.class);
        intent0.putExtra("MODE", new Write(null, 1, null));
        intent0.putExtra("PROFILE_ID", s);
        return intent0;
    }

    public final Intent newIntentForWriteWithTable(Context context0, long v, String s, TableType tableType0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(tableType0, "tableType");
        Intent intent0 = new Intent(context0, OtableWriteActivity.class);
        intent0.putExtra("MODE", new WriteWithTable(new WriteTargetTable(v, s, tableType0)));
        return intent0;
    }
}

