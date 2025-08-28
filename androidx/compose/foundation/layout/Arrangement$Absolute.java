package androidx.compose.foundation.layout;

import U7.p;
import androidx.compose.ui.e;
import androidx.compose.ui.f;
import androidx.compose.ui.unit.LayoutDirection;

public final class Arrangement.Absolute {
    public static final int $stable;
    public static final Arrangement.Absolute INSTANCE;
    public static final k a;
    public static final j b;
    public static final l c;
    public static final n d;
    public static final o e;
    public static final m f;

    static {
        Arrangement.Absolute.INSTANCE = new Arrangement.Absolute();  // 初始化器: Ljava/lang/Object;-><init>()V
        Arrangement.Absolute.a = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
        Arrangement.Absolute.b = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
        Arrangement.Absolute.c = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
        Arrangement.Absolute.d = new n();  // 初始化器: Ljava/lang/Object;-><init>()V
        Arrangement.Absolute.e = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
        Arrangement.Absolute.f = new m();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final s aligned(e e0) {
        return new x(0.0f, false, new p() {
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

    public final s getCenter() {
        return Arrangement.Absolute.b;
    }

    public static void getCenter$annotations() {
    }

    public final s getLeft() {
        return Arrangement.Absolute.a;
    }

    public static void getLeft$annotations() {
    }

    public final s getRight() {
        return Arrangement.Absolute.c;
    }

    public static void getRight$annotations() {
    }

    public final s getSpaceAround() {
        return Arrangement.Absolute.f;
    }

    public static void getSpaceAround$annotations() {
    }

    public final s getSpaceBetween() {
        return Arrangement.Absolute.d;
    }

    public static void getSpaceBetween$annotations() {
    }

    public final s getSpaceEvenly() {
        return Arrangement.Absolute.e;
    }

    public static void getSpaceEvenly$annotations() {
    }

    public final t spacedBy-0680j_4(float f) {
        return new x(f, false, null, null);
    }

    public final A spacedBy-D5KLDUw(float f, f f1) {
        return new x(f, false, new p() {
            final f $alignment;

            {
                this.$alignment = f0;
                super(2);
            }

            public final Integer invoke(int v, LayoutDirection layoutDirection0) {
                return ((androidx.compose.ui.k)this.$alignment).align(0, v);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Number)object0).intValue(), ((LayoutDirection)object1));
            }
        }, null);
    }

    public final s spacedBy-D5KLDUw(float f, e e0) {
        return new x(f, false, new p() {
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

