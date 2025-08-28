package u4;

import android.os.Bundle;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.api.f;

public final class y implements d, f {
    public final String b;
    public static final y zaa;

    static {
        y.zaa = y.builder().build();
    }

    public y(String s) {
        super();
        this.b = s;
    }

    public static x builder() {
        return new x();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override
    public final boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return object0 instanceof y ? r.equal(this.b, ((y)object0).b) : false;
    }

    @Override
    public final int hashCode() {
        return r.hashCode(new Object[]{this.b});
    }

    public final Bundle zaa() {
        Bundle bundle0 = new Bundle();
        String s = this.b;
        if(s != null) {
            bundle0.putString("api", s);
        }
        return bundle0;
    }
}

