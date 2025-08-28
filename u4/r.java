package u4;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Set;

public abstract class r {
    public static boolean checkBundlesEquality(Bundle bundle0, Bundle bundle1) {
        if(bundle0 != null && bundle1 != null) {
            if(bundle0.size() != bundle1.size()) {
                return false;
            }
            Set set0 = bundle0.keySet();
            if(!set0.containsAll(bundle1.keySet())) {
                return false;
            }
            for(Object object0: set0) {
                if(!r.equal(bundle0.get(((String)object0)), bundle1.get(((String)object0)))) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
            return true;
        }
        return bundle0 == bundle1;
    }

    // 去混淆评级： 低(20)
    public static boolean equal(Object object0, Object object1) {
        return object0 == object1 || object0 != null && object0.equals(object1);
    }

    public static int hashCode(Object[] arr_object) {
        return Arrays.hashCode(arr_object);
    }

    public static q toStringHelper(Object object0) {
        return new q(object0);
    }
}

