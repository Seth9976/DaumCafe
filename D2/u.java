package D2;

import android.content.Context;
import com.bumptech.glide.load.engine.X;
import java.security.MessageDigest;

public interface u extends m {
    X transform(Context arg1, X arg2, int arg3, int arg4);

    @Override  // D2.m
    void updateDiskCacheKey(MessageDigest arg1);
}

