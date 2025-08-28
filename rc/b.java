package Rc;

import Ab.f;
import U7.a;
import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import xd.m;

public final class b {
    public static final int $stable;
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void showBlock(Context context0, a a0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(a0, "onConfirm");
        new m(context0, 0, 2, null).setTitle(Z0.AlertDialog_block_table_user_title).setPositiveButton(Z0.block, new Rc.a(a0, 0)).setMessage(Z0.AlertDialog_block_table_user_message).setNegativeButton(Z0.cancel, new f(21)).show();
    }

    public final void showUnblock(Context context0, a a0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(a0, "onConfirm");
        new m(context0, 0, 2, null).setTitle(Z0.AlertDialog_unblock_table_user_title).setPositiveButton(Z0.AlertDialog_select_button_unblock, new Rc.a(a0, 1)).setMessage(Z0.AlertDialog_unblock_table_user_message).setNegativeButton(Z0.cancel, new f(22)).show();
    }
}

