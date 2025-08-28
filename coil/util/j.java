package coil.util;

import I1.c;
import U7.a;
import U7.l;
import android.graphics.Bitmap.Config;
import android.graphics.PostProcessor;
import android.graphics.drawable.Animatable2.AnimationCallback;
import coil.size.Scale;
import coil.size.b;
import coil.size.e;
import coil.transform.PixelOpacity;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

public abstract class j {
    public static final Animatable2.AnimationCallback animatable2CallbackOf(a a0, a a1) {
        return new h(a0, a1);
    }

    public static final c animatable2CompatCallbackOf(a a0, a a1) {
        return new i(a0, a1);
    }

    public static final PostProcessor asPostProcessor(k2.a a0) {
        return new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final void forEachIndices(List list0, l l0) {
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            l0.invoke(list0.get(v1));
        }
    }

    public static final int getFlag(PixelOpacity pixelOpacity0) {
        switch(g.$EnumSwitchMapping$0[pixelOpacity0.ordinal()]) {
            case 1: {
                return 0;
            }
            case 2: {
                return -3;
            }
            case 3: {
                return -1;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    // 去混淆评级： 低(20)
    public static final int heightPx(coil.size.j j0, Scale scale0, a a0) {
        return b.isOriginal(j0) ? ((Number)a0.invoke()).intValue() : j.toPx(j0.getHeight(), scale0);
    }

    public static final boolean isHardware(Bitmap.Config bitmap$Config0) {
        return bitmap$Config0 == Bitmap.Config.HARDWARE;
    }

    public static final int toPx(e e0, Scale scale0) {
        if(e0 instanceof coil.size.c) {
            return ((coil.size.c)e0).px;
        }
        switch(g.$EnumSwitchMapping$1[scale0.ordinal()]) {
            case 1: {
                return 0x80000000;
            }
            case 2: {
                return 0x7FFFFFFF;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    // 去混淆评级： 低(20)
    public static final int widthPx(coil.size.j j0, Scale scale0, a a0) {
        return b.isOriginal(j0) ? ((Number)a0.invoke()).intValue() : j.toPx(j0.getWidth(), scale0);
    }
}

