package o4;

import com.google.android.gms.common.api.Scope;
import java.util.Comparator;

public final class c implements Comparator {
    public static final c zaa;

    static {
        c.zaa = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return ((Scope)object0).getScopeUri().compareTo(((Scope)object1).getScopeUri());
    }
}

