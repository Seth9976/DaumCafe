package D2;

import android.content.Context;
import com.bumptech.glide.load.engine.X;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;

public final class n implements u {
    public final Collection a;

    public n(Collection collection0) {
        super();
        if(collection0.isEmpty()) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.a = collection0;
    }

    @SafeVarargs
    public n(u[] arr_u) {
        super();
        if(arr_u.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.a = Arrays.asList(arr_u);
    }

    // 去混淆评级： 低(20)
    @Override  // D2.m
    public boolean equals(Object object0) {
        return object0 instanceof n ? this.a.equals(((n)object0).a) : false;
    }

    @Override  // D2.m
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override  // D2.u
    public X transform(Context context0, X x0, int v, int v1) {
        X x1 = x0;
        for(Object object0: this.a) {
            X x2 = ((u)object0).transform(context0, x1, v, v1);
            if(x1 != null && !x1.equals(x0) && !x1.equals(x2)) {
                x1.recycle();
            }
            x1 = x2;
        }
        return x1;
    }

    @Override  // D2.u
    public void updateDiskCacheKey(MessageDigest messageDigest0) {
        for(Object object0: this.a) {
            ((u)object0).updateDiskCacheKey(messageDigest0);
        }
    }
}

