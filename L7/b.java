package l7;

import android.content.Context;
import java.util.Set;
import net.daum.android.cafe.F;
import r7.d;

public abstract class b {
    public static boolean isFragmentGetContextFixDisabled(Context context0) {
        Set set0 = ((F)(((a)j7.b.fromApplication(context0, a.class)))).getDisableFragmentGetContextFix();
        d.checkState(set0.size() <= 1, "Cannot bind the flag @DisableFragmentGetContextFix more than once.", new Object[0]);
        if(set0.isEmpty()) {
            return true;
        }
        Object object0 = set0.iterator().next();
        return ((Boolean)object0).booleanValue();
    }
}

