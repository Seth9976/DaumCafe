package coil.compose;

import U7.a;
import android.content.Context;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.o;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import coil.i;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

public final class ImageLoaderProvidableCompositionLocal {
    public final Z0 a;

    public ImageLoaderProvidableCompositionLocal(Z0 z00) {
        super();
        this.a = z00;
    }

    public static final ImageLoaderProvidableCompositionLocal box-impl(Z0 z00) {
        return new ImageLoaderProvidableCompositionLocal(z00);
    }

    public static Z0 constructor-impl(Z0 z00) [...] // Inlined contents

    public static Z0 constructor-impl$default(Z0 z00, int v, s s0) {
        return (v & 1) == 0 ? z00 : CompositionLocalKt.staticCompositionLocalOf(coil.compose.ImageLoaderProvidableCompositionLocal.1.INSTANCE);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcoil/i;", "invoke", "()Lcoil/i;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class coil.compose.ImageLoaderProvidableCompositionLocal.1 extends Lambda implements a {
            public static final coil.compose.ImageLoaderProvidableCompositionLocal.1 INSTANCE;

            static {
                coil.compose.ImageLoaderProvidableCompositionLocal.1.INSTANCE = new coil.compose.ImageLoaderProvidableCompositionLocal.1();
            }

            public coil.compose.ImageLoaderProvidableCompositionLocal.1() {
                super(0);
            }

            public final i invoke() [...] // Inlined contents

            @Override  // U7.a
            public Object invoke() {
                return null;
            }
        }

    }

    @Override
    public boolean equals(Object object0) {
        return ImageLoaderProvidableCompositionLocal.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(Z0 z00, Object object0) {
        return object0 instanceof ImageLoaderProvidableCompositionLocal ? A.areEqual(z00, ((ImageLoaderProvidableCompositionLocal)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(Z0 z00, Z0 z01) {
        return A.areEqual(z00, z01);
    }

    public static final i getCurrent(Z0 z00, o o0, int v) {
        i i0 = (i)((androidx.compose.runtime.s)o0).consume(z00);
        return i0 == null ? coil.a.imageLoader(((Context)((androidx.compose.runtime.s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext()))) : i0;
    }

    @f
    public static void getCurrent$annotations() {
    }

    @Override
    public int hashCode() {
        return ImageLoaderProvidableCompositionLocal.hashCode-impl(this.a);
    }

    public static int hashCode-impl(Z0 z00) {
        return z00.hashCode();
    }

    @f
    public static final a1 provides-impl(Z0 z00, i i0) {
        return z00.provides(i0);
    }

    @Override
    public String toString() {
        return "ImageLoaderProvidableCompositionLocal(delegate=" + this.a + ')';
    }

    public static String toString-impl(Z0 z00) [...] // Inlined contents

    public final Z0 unbox-impl() {
        return this.a;
    }
}

