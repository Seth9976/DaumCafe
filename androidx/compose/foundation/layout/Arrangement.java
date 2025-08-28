package androidx.compose.foundation.layout;

import androidx.compose.ui.e;
import androidx.compose.ui.f;
import androidx.compose.ui.g;
import androidx.compose.ui.k;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.jvm.internal.Lambda;

public final class Arrangement {
    public static final int $stable;
    public static final Arrangement INSTANCE;
    public static final y a;
    public static final r b;
    public static final z c;
    public static final p d;
    public static final q e;
    public static final w f;
    public static final v g;
    public static final u h;

    static {
        Arrangement.INSTANCE = new Arrangement();  // 初始化器: Ljava/lang/Object;-><init>()V
        Arrangement.a = new y();  // 初始化器: Ljava/lang/Object;-><init>()V
        Arrangement.b = new r();  // 初始化器: Ljava/lang/Object;-><init>()V
        Arrangement.c = new z();  // 初始化器: Ljava/lang/Object;-><init>()V
        Arrangement.d = new p();  // 初始化器: Ljava/lang/Object;-><init>()V
        Arrangement.e = new q();
        Arrangement.f = new w();
        Arrangement.g = new v();
        Arrangement.h = new u();
    }

    public final A aligned(f f0) {
        return new x(0.0f, false, new U7.p() {
            final f $alignment;

            {
                this.$alignment = f0;
                super(2);
            }

            public final Integer invoke(int v, LayoutDirection layoutDirection0) {
                return ((k)this.$alignment).align(0, v);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Number)object0).intValue(), ((LayoutDirection)object1));
            }
        }, null);
    }

    public final s aligned(e e0) {
        return new x(0.0f, true, new U7.p() {
            final e $alignment;

            {
                this.$alignment = e0;
                super(2);
            }

            public final Integer invoke(int v, LayoutDirection layoutDirection0) {
                return this.$alignment.align(0, v, layoutDirection0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Number)object0).intValue(), ((LayoutDirection)object1));
            }
        }, null);
    }

    public final A getBottom() {
        return Arrangement.d;
    }

    public static void getBottom$annotations() {
    }

    public final t getCenter() {
        return Arrangement.e;
    }

    public static void getCenter$annotations() {
    }

    public final s getEnd() {
        return Arrangement.b;
    }

    public static void getEnd$annotations() {
    }

    public final t getSpaceAround() {
        return Arrangement.h;
    }

    public static void getSpaceAround$annotations() {
    }

    public final t getSpaceBetween() {
        return Arrangement.g;
    }

    public static void getSpaceBetween$annotations() {
    }

    public final t getSpaceEvenly() {
        return Arrangement.f;
    }

    public static void getSpaceEvenly$annotations() {
    }

    public final s getStart() {
        return Arrangement.a;
    }

    public static void getStart$annotations() {
    }

    public final A getTop() {
        return Arrangement.c;
    }

    public static void getTop$annotations() {
    }

    public final void placeCenter$foundation_layout_release(int v, int[] arr_v, int[] arr_v1, boolean z) {
        int v1 = 0;
        int v3 = 0;
        for(int v2 = 0; v2 < arr_v.length; ++v2) {
            v3 += arr_v[v2];
        }
        float f = ((float)(v - v3)) / 2.0f;
        if(!z) {
            for(int v4 = 0; v1 < arr_v.length; ++v4) {
                int v5 = arr_v[v1];
                arr_v1[v4] = Math.round(f);
                f += (float)v5;
                ++v1;
            }
            return;
        }
        for(int v6 = arr_v.length - 1; -1 < v6; --v6) {
            int v7 = arr_v[v6];
            arr_v1[v6] = Math.round(f);
            f += (float)v7;
        }
    }

    public final void placeLeftOrTop$foundation_layout_release(int[] arr_v, int[] arr_v1, boolean z) {
        int v = 0;
        if(!z) {
            int v2 = 0;
            for(int v1 = 0; v < arr_v.length; ++v1) {
                int v3 = arr_v[v];
                arr_v1[v1] = v2;
                v2 += v3;
                ++v;
            }
            return;
        }
        for(int v4 = arr_v.length - 1; -1 < v4; --v4) {
            int v5 = arr_v[v4];
            arr_v1[v4] = v;
            v += v5;
        }
    }

    public final void placeRightOrBottom$foundation_layout_release(int v, int[] arr_v, int[] arr_v1, boolean z) {
        int v1 = 0;
        int v3 = 0;
        for(int v2 = 0; v2 < arr_v.length; ++v2) {
            v3 += arr_v[v2];
        }
        int v4 = v - v3;
        if(!z) {
            for(int v5 = 0; v1 < arr_v.length; ++v5) {
                int v6 = arr_v[v1];
                arr_v1[v5] = v4;
                v4 += v6;
                ++v1;
            }
            return;
        }
        for(int v7 = arr_v.length - 1; -1 < v7; --v7) {
            int v8 = arr_v[v7];
            arr_v1[v7] = v4;
            v4 += v8;
        }
    }

    public final void placeSpaceAround$foundation_layout_release(int v, int[] arr_v, int[] arr_v1, boolean z) {
        int v1 = 0;
        int v3 = 0;
        for(int v2 = 0; v2 < arr_v.length; ++v2) {
            v3 += arr_v[v2];
        }
        float f = arr_v.length == 0 ? 0.0f : ((float)(v - v3)) / ((float)arr_v.length);
        float f1 = f / 2.0f;
        if(!z) {
            for(int v4 = 0; v1 < arr_v.length; ++v4) {
                int v5 = arr_v[v1];
                arr_v1[v4] = Math.round(f1);
                f1 += ((float)v5) + f;
                ++v1;
            }
            return;
        }
        for(int v6 = arr_v.length - 1; -1 < v6; --v6) {
            int v7 = arr_v[v6];
            arr_v1[v6] = Math.round(f1);
            f1 += ((float)v7) + f;
        }
    }

    public final void placeSpaceBetween$foundation_layout_release(int v, int[] arr_v, int[] arr_v1, boolean z) {
        if(arr_v.length == 0) {
            return;
        }
        int v1 = 0;
        int v3 = 0;
        for(int v2 = 0; v2 < arr_v.length; ++v2) {
            v3 += arr_v[v2];
        }
        float f = ((float)(v - v3)) / ((float)Math.max(b0.getLastIndex(arr_v), 1));
        float f1 = !z || arr_v.length != 1 ? 0.0f : f;
        if(!z) {
            for(int v4 = 0; v1 < arr_v.length; ++v4) {
                int v5 = arr_v[v1];
                arr_v1[v4] = Math.round(f1);
                f1 += ((float)v5) + f;
                ++v1;
            }
            return;
        }
        for(int v6 = arr_v.length - 1; -1 < v6; --v6) {
            int v7 = arr_v[v6];
            arr_v1[v6] = Math.round(f1);
            f1 += ((float)v7) + f;
        }
    }

    public final void placeSpaceEvenly$foundation_layout_release(int v, int[] arr_v, int[] arr_v1, boolean z) {
        int v1 = 0;
        int v3 = 0;
        for(int v2 = 0; v2 < arr_v.length; ++v2) {
            v3 += arr_v[v2];
        }
        float f = ((float)(v - v3)) / ((float)(arr_v.length + 1));
        if(!z) {
            float f1 = f;
            for(int v4 = 0; v1 < arr_v.length; ++v4) {
                int v5 = arr_v[v1];
                arr_v1[v4] = Math.round(f1);
                f1 += ((float)v5) + f;
                ++v1;
            }
            return;
        }
        int v6 = arr_v.length - 1;
        float f2 = f;
        while(-1 < v6) {
            int v7 = arr_v[v6];
            arr_v1[v6] = Math.round(f2);
            f2 += ((float)v7) + f;
            --v6;
        }
    }

    public final t spacedBy-0680j_4(float f) {
        return new x(f, true, androidx.compose.foundation.layout.Arrangement.spacedBy.1.INSTANCE, null);

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u0010\u0003\u001A\u00020\u0004H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "size", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "invoke", "(ILandroidx/compose/ui/unit/LayoutDirection;)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.layout.Arrangement.spacedBy.1 extends Lambda implements U7.p {
            public static final androidx.compose.foundation.layout.Arrangement.spacedBy.1 INSTANCE;

            static {
                androidx.compose.foundation.layout.Arrangement.spacedBy.1.INSTANCE = new androidx.compose.foundation.layout.Arrangement.spacedBy.1();
            }

            public androidx.compose.foundation.layout.Arrangement.spacedBy.1() {
                super(2);
            }

            public final Integer invoke(int v, LayoutDirection layoutDirection0) {
                return g.Companion.getStart().align(0, v, layoutDirection0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Number)object0).intValue(), ((LayoutDirection)object1));
            }
        }

    }

    public final A spacedBy-D5KLDUw(float f, f f1) {
        return new x(f, false, new U7.p() {
            final f $alignment;

            {
                this.$alignment = f0;
                super(2);
            }

            public final Integer invoke(int v, LayoutDirection layoutDirection0) {
                return ((k)this.$alignment).align(0, v);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Number)object0).intValue(), ((LayoutDirection)object1));
            }
        }, null);
    }

    public final s spacedBy-D5KLDUw(float f, e e0) {
        return new x(f, true, new U7.p() {
            final e $alignment;

            {
                this.$alignment = e0;
                super(2);
            }

            public final Integer invoke(int v, LayoutDirection layoutDirection0) {
                return this.$alignment.align(0, v, layoutDirection0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Number)object0).intValue(), ((LayoutDirection)object1));
            }
        }, null);
    }
}

