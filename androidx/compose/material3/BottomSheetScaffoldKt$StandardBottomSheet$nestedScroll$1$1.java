package androidx.compose.material3;

import U7.l;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(F)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BottomSheetScaffoldKt.StandardBottomSheet.nestedScroll.1.1 extends Lambda implements l {
    final V $scope;
    final SheetState $state;

    public BottomSheetScaffoldKt.StandardBottomSheet.nestedScroll.1.1(V v0, SheetState sheetState0) {
        this.$scope = v0;
        this.$state = sheetState0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((Number)object0).floatValue());
        return L.INSTANCE;
    }

    public final void invoke(float f) {
        androidx.compose.material3.BottomSheetScaffoldKt.StandardBottomSheet.nestedScroll.1.1.1 bottomSheetScaffoldKt$StandardBottomSheet$nestedScroll$1$1$10 = new p(f, null) {
            final float $it;
            final SheetState $state;
            int label;

            {
                this.$state = sheetState0;
                this.$it = f;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.material3.BottomSheetScaffoldKt.StandardBottomSheet.nestedScroll.1.1.1(this.$state, this.$it, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.material3.BottomSheetScaffoldKt.StandardBottomSheet.nestedScroll.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return this.$state.settle$material3_release(this.$it, this) == object1 ? object1 : L.INSTANCE;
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
        };
        kotlinx.coroutines.l.launch$default(this.$scope, null, null, bottomSheetScaffoldKt$StandardBottomSheet$nestedScroll$1$1$10, 3, null);
    }
}

