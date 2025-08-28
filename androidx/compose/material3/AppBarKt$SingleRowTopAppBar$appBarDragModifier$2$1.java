package androidx.compose.material3;

import O7.d;
import U7.q;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.z;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "androidx.compose.material3.AppBarKt$SingleRowTopAppBar$appBarDragModifier$2$1", f = "AppBar.kt", i = {}, l = {0x777}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\u008A@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/V;", "", "velocity", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;F)V"}, k = 3, mv = {1, 8, 0})
final class AppBarKt.SingleRowTopAppBar.appBarDragModifier.2.1 extends SuspendLambda implements q {
    final U2 $scrollBehavior;
    float F$0;
    int label;

    public AppBarKt.SingleRowTopAppBar.appBarDragModifier.2.1(U2 u20, kotlin.coroutines.d d0) {
        this.$scrollBehavior = u20;
        super(3, d0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((V)object0), ((Number)object1).floatValue(), ((kotlin.coroutines.d)object2));
    }

    public final Object invoke(V v0, float f, kotlin.coroutines.d d0) {
        AppBarKt.SingleRowTopAppBar.appBarDragModifier.2.1 appBarKt$SingleRowTopAppBar$appBarDragModifier$2$10 = new AppBarKt.SingleRowTopAppBar.appBarDragModifier.2.1(this.$scrollBehavior, d0);
        appBarKt$SingleRowTopAppBar$appBarDragModifier$2$10.F$0 = f;
        return appBarKt$SingleRowTopAppBar$appBarDragModifier$2$10.invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                float f = this.F$0;
                W2 w20 = this.$scrollBehavior.getState();
                z z0 = this.$scrollBehavior.getFlingAnimationSpec();
                e e0 = this.$scrollBehavior.getSnapAnimationSpec();
                this.label = 1;
                return AppBarKt.access$settleAppBar(w20, f, z0, e0, this) == object1 ? object1 : L.INSTANCE;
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
}

