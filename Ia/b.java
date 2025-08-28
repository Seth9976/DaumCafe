package ia;

import A7.g;
import android.content.Intent;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.chat.ChatRoomActivity;
import net.daum.android.cafe.activity.comment.CommentsActivity;
import net.daum.android.cafe.activity.lock.LockScreenActivity;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.util.x0;

public final class b implements g {
    public final int b;
    public final LockScreenActivity c;

    public b(LockScreenActivity lockScreenActivity0, int v) {
        this.b = v;
        this.c = lockScreenActivity0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        if(this.b != 0) {
            x0.showErrorToast(this.c, ((Exception)(((Throwable)object0))));
            return;
        }
        A.checkNotNullParameter(((RequestResult)object0), "requestResult");
        if(((RequestResult)object0).isResultOk()) {
            LockScreenActivity lockScreenActivity0 = this.c;
            if(A.areEqual("CAFE", lockScreenActivity0.u)) {
                CafeActivity.Companion.intent(lockScreenActivity0).grpCode(lockScreenActivity0.q).start();
                return;
            }
            if(A.areEqual("CAFE_COMMENTS", lockScreenActivity0.u)) {
                String s = lockScreenActivity0.q;
                String s1 = lockScreenActivity0.r;
                String s2 = lockScreenActivity0.s;
                if(s != null && s1 != null && s2 != null) {
                    lockScreenActivity0.startActivity(net.daum.android.cafe.activity.comment.b.newIntent$default(CommentsActivity.Companion, lockScreenActivity0, s, s1, s2, null, null, 0, 0x70, null));
                }
            }
            else {
                if(A.areEqual("CAFE_UNLOCK_ONLY", lockScreenActivity0.u)) {
                    Intent intent0 = new Intent();
                    intent0.putExtra("grp_code", lockScreenActivity0.q);
                    lockScreenActivity0.i(intent0);
                    return;
                }
                if(!A.areEqual("CHAT", lockScreenActivity0.u)) {
                    if(A.areEqual("NOTIKEYWORD", lockScreenActivity0.u)) {
                        lockScreenActivity0.i(null);
                        return;
                    }
                    if(A.areEqual("FAVORITE", lockScreenActivity0.u)) {
                        Intent intent2 = new Intent();
                        intent2.putExtra("CAFE", lockScreenActivity0.v);
                        lockScreenActivity0.i(intent2);
                    }
                }
                else if(lockScreenActivity0.t != null) {
                    Intent intent1 = new Intent(lockScreenActivity0, ChatRoomActivity.class);
                    intent1.putExtra("CHAT_INFO", lockScreenActivity0.t);
                    intent1.addFlags(0x4000000);
                    lockScreenActivity0.startActivity(intent1);
                }
            }
        }
    }
}

