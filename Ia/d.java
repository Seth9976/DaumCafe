package ia;

import android.content.Intent;
import androidx.activity.G;
import net.daum.android.cafe.activity.lock.LockScreenActivity;
import net.daum.android.cafe.extension.M;

public final class d extends G {
    public final LockScreenActivity a;

    public d(LockScreenActivity lockScreenActivity0) {
        this.a = lockScreenActivity0;
        super(true);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        LockScreenActivity lockScreenActivity0 = this.a;
        lockScreenActivity0.setResult(0);
        if(!LockScreenActivity.access$enableCancel(lockScreenActivity0) && !LockScreenActivity.access$isRestMember$p(lockScreenActivity0)) {
            Intent intent0 = new Intent("android.intent.action.MAIN");
            intent0.addCategory("android.intent.category.HOME");
            intent0.setFlags(0x10000000);
            lockScreenActivity0.startActivity(intent0);
            return;
        }
        M.onForceBackPressed(lockScreenActivity0.getOnBackPressedDispatcher(), this);
    }
}

