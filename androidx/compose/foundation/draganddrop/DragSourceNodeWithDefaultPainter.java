package androidx.compose.foundation.draganddrop;

import U7.l;
import U7.p;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.i;
import androidx.compose.ui.draw.j;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.m;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;

public final class DragSourceNodeWithDefaultPainter extends m {
    public p q;

    public DragSourceNodeWithDefaultPainter(p p0) {
        super();
        this.q = p0;
        CacheDrawScopeDragShadowCallback cacheDrawScopeDragShadowCallback0 = new CacheDrawScopeDragShadowCallback();
        this.b(i.CacheDrawModifierNode(new l() {
            {
                super(1, object0, CacheDrawScopeDragShadowCallback.class, "cachePicture", "cachePicture(Landroidx/compose/ui/draw/CacheDrawScope;)Landroidx/compose/ui/draw/DrawResult;", 0);
            }

            public final j invoke(CacheDrawScope cacheDrawScope0) {
                return ((CacheDrawScopeDragShadowCallback)this.receiver).cachePicture(cacheDrawScope0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((CacheDrawScope)object0));
            }
        }));
        this.b(new DragAndDropSourceNode(new l() {
            final CacheDrawScopeDragShadowCallback $cacheDrawScopeDragShadowCallback;

            {
                this.$cacheDrawScopeDragShadowCallback = cacheDrawScopeDragShadowCallback0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((DrawScope)object0));
                return L.INSTANCE;
            }

            public final void invoke(DrawScope drawScope0) {
                this.$cacheDrawScopeDragShadowCallback.drawDragShadow(drawScope0);
            }
        }, new p(null) {
            private Object L$0;
            int label;

            {
                DragSourceNodeWithDefaultPainter.this = dragSourceNodeWithDefaultPainter0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.draganddrop.DragSourceNodeWithDefaultPainter.2(DragSourceNodeWithDefaultPainter.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(b b0, d d0) {
                return ((androidx.compose.foundation.draganddrop.DragSourceNodeWithDefaultPainter.2)this.create(b0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((b)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return DragSourceNodeWithDefaultPainter.this.getDragAndDropSourceHandler().invoke(((b)this.L$0), this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }));
    }

    public final p getDragAndDropSourceHandler() {
        return this.q;
    }

    public final void setDragAndDropSourceHandler(p p0) {
        this.q = p0;
    }
}

