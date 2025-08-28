package androidx.compose.foundation.lazy.layout;

import U7.l;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "index", "", "invoke", "(I)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class LazyLayoutSemanticsModifierNode.updateCachedSemanticsValues.3 extends Lambda implements l {
    public LazyLayoutSemanticsModifierNode.updateCachedSemanticsValues.3(LazyLayoutSemanticsModifierNode lazyLayoutSemanticsModifierNode0) {
        LazyLayoutSemanticsModifierNode.this = lazyLayoutSemanticsModifierNode0;
        super(1);
    }

    public final Boolean invoke(int v) {
        J j0 = (J)LazyLayoutSemanticsModifierNode.access$getItemProviderLambda$p(LazyLayoutSemanticsModifierNode.this).invoke();
        if(v >= 0 && v < j0.getItemCount()) {
            kotlinx.coroutines.l.launch$default(LazyLayoutSemanticsModifierNode.this.getCoroutineScope(), null, null, new p(v, null) {
                final int $index;
                int label;

                {
                    LazyLayoutSemanticsModifierNode.this = lazyLayoutSemanticsModifierNode0;
                    this.$index = v;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode.updateCachedSemanticsValues.3.2(LazyLayoutSemanticsModifierNode.this, this.$index, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode.updateCachedSemanticsValues.3.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            this.label = 1;
                            return LazyLayoutSemanticsModifierNode.access$getState$p(LazyLayoutSemanticsModifierNode.this).scrollToItem(this.$index, this) == object1 ? object1 : L.INSTANCE;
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
            }, 3, null);
            return true;
        }
        StringBuilder stringBuilder0 = net.daum.android.cafe.widget.errorlayout.d.f(v, "Can\'t scroll to index ", ", it is out of bounds [0, ");
        stringBuilder0.append(j0.getItemCount());
        stringBuilder0.append(')');
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Number)object0).intValue());
    }
}

