package androidx.compose.ui.graphics.colorspace;

import kotlin.jvm.internal.s;

public abstract class e {
    public static final d Companion;
    public final float[] a;
    public static final a b;
    public static final c c;
    public static final b d;

    static {
        e.Companion = new d(null);
        e.b = new a(new float[]{0.8951f, -0.7502f, 0.0389f, 0.2664f, 1.7135f, -0.0685f, -0.1614f, 0.0367f, 1.0296f}, null);  // 初始化器: Landroidx/compose/ui/graphics/colorspace/e;-><init>([FLkotlin/jvm/internal/s;)V
        e.c = new c(new float[]{0.40024f, -0.2263f, 0.0f, 0.7076f, 1.16532f, 0.0f, -0.08081f, 0.0457f, 0.91822f}, null);  // 初始化器: Landroidx/compose/ui/graphics/colorspace/e;-><init>([FLkotlin/jvm/internal/s;)V
        e.d = new b(new float[]{0.7328f, -0.7036f, 0.003f, 0.4296f, 1.6975f, 0.0136f, -0.1624f, 0.0061f, 0.9834f}, null);  // 初始化器: Landroidx/compose/ui/graphics/colorspace/e;-><init>([FLkotlin/jvm/internal/s;)V
    }

    public e(float[] arr_f, s s0) {
        super();
        this.a = arr_f;
    }

    public final float[] getTransform$ui_graphics_release() {
        return this.a;
    }
}

