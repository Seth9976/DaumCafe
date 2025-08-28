package com.google.accompanist.drawablepainter;

import O.r;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import kotlin.jvm.internal.A;

public final class d extends Painter {
    public static final d INSTANCE;

    static {
        d.INSTANCE = new d();  // 初始化器: Landroidx/compose/ui/graphics/painter/Painter;-><init>()V
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final void d(DrawScope drawScope0) {
        A.checkNotNullParameter(drawScope0, "<this>");
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public long getIntrinsicSize-NH-jbRc() {
        return r.Companion.getUnspecified-NH-jbRc();
    }
}

