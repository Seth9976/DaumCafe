package K2;

import D2.u;
import android.content.Context;
import com.bumptech.glide.load.engine.X;
import java.security.MessageDigest;

public final class d implements u {
    public static final d a;

    static {
        d.a = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static d get() {
        return d.a;
    }

    @Override  // D2.u
    public X transform(Context context0, X x0, int v, int v1) {
        return x0;
    }

    @Override  // D2.u
    public void updateDiskCacheKey(MessageDigest messageDigest0) {
    }
}

