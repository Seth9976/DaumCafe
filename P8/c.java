package P8;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.comment.menu.CommentMenu;

public final class c {
    public c(s s0) {
        super();
    }

    public final d newItem(CommentMenu commentMenu0) {
        A.checkNotNullParameter(commentMenu0, "menu");
        switch(b.$EnumSwitchMapping$0[commentMenu0.ordinal()]) {
            case 1: {
                return new e();
            }
            case 2: {
                return new i();
            }
            case 3: {
                return new j();
            }
            case 4: {
                return new h();
            }
            case 5: {
                return new m();
            }
            case 6: {
                return new g();
            }
            case 7: {
                return new a();
            }
            case 8: {
                return new l();
            }
            case 9: {
                return new p();
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

