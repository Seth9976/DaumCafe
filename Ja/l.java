package Ja;

import android.os.Bundle;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.profile.ProfileModel;
import net.daum.android.cafe.util.s;

public final class l extends s {
    public static final int $stable = 8;
    public final ProfileModel m;
    public boolean n;

    public l(O o0, List list0, ProfileModel profileModel0) {
        A.checkNotNullParameter(o0, "fragmentActivity");
        A.checkNotNullParameter(list0, "clazzList");
        A.checkNotNullParameter(profileModel0, "profileModel");
        super(o0, list0, new Pair[0]);
        this.m = profileModel0;
        this.n = profileModel0.isFriendAndBlockTabVisible();
    }

    @Override  // net.daum.android.cafe.util.s
    public J createFragment(int v) {
        J j0 = super.createFragment(v);
        Bundle bundle0 = new Bundle();
        bundle0.putSerializable("PROFILE_MODEL", this.m);
        j0.setArguments(bundle0);
        return j0;
    }

    // 去混淆评级： 低(20)
    @Override  // net.daum.android.cafe.util.s
    public int getItemCount() {
        return this.n ? 4 : 2;
    }

    public final boolean isFriendAndBlockTabVisible() {
        return this.n;
    }

    public final void setFriendAndBlockTabVisible(boolean z) {
        boolean z1 = this.n;
        this.n = z;
        if(z1 != z) {
            switch(z) {
                case 0: {
                    this.notifyItemRangeRemoved(2, 2);
                    break;
                }
                case 1: {
                    this.notifyItemRangeInserted(2, 2);
                    return;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
    }
}

