package androidx.compose.ui.focus;

import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/focus/FocusProperties;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/focus/FocusProperties;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class FocusOrderModifierKt.focusOrder.1 extends Lambda implements l {
    final p $scope;

    public FocusOrderModifierKt.focusOrder.1(p p0) {
        this.$scope = p0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((FocusProperties)object0));
        return L.INSTANCE;
    }

    public final void invoke(FocusProperties focusProperties0) {
        this.$scope.apply(focusProperties0);
    }
}

