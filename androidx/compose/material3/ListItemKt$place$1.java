package androidx.compose.material3;

import U7.l;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.ui.g;
import androidx.compose.ui.k;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ListItemKt.place.1 extends Lambda implements l {
    final int $endPadding;
    final N0 $headlinePlaceable;
    final int $height;
    final boolean $isThreeLine;
    final N0 $leadingPlaceable;
    final N0 $overlinePlaceable;
    final int $startPadding;
    final N0 $supportingPlaceable;
    final int $topPadding;
    final N0 $trailingPlaceable;
    final int $width;

    public ListItemKt.place.1(N0 n00, N0 n01, int v, boolean z, int v1, N0 n02, N0 n03, N0 n04, int v2, int v3, int v4) {
        this.$leadingPlaceable = n00;
        this.$trailingPlaceable = n01;
        this.$startPadding = v;
        this.$isThreeLine = z;
        this.$topPadding = v1;
        this.$headlinePlaceable = n02;
        this.$overlinePlaceable = n03;
        this.$supportingPlaceable = n04;
        this.$height = v2;
        this.$width = v3;
        this.$endPadding = v4;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((M0)object0));
        return L.INSTANCE;
    }

    public final void invoke(M0 m00) {
        int v6;
        N0 n00 = this.$leadingPlaceable;
        if(n00 != null) {
            int v = this.$startPadding;
            int v1 = this.$topPadding;
            int v2 = this.$height;
            if(!this.$isThreeLine) {
                v1 = ((k)g.Companion.getCenterVertically()).align(n00.getHeight(), v2);
            }
            M0.placeRelative$default(m00, n00, v, v1, 0.0f, 4, null);
        }
        N0 n01 = this.$trailingPlaceable;
        if(n01 != null) {
            int v3 = this.$isThreeLine ? this.$topPadding : ((k)g.Companion.getCenterVertically()).align(n01.getHeight(), this.$height);
            M0.placeRelative$default(m00, n01, this.$width - this.$endPadding - n01.getWidth(), v3, 0.0f, 4, null);
        }
        int v4 = TextFieldImplKt.widthOrZero(this.$leadingPlaceable);
        int v5 = this.$startPadding + v4;
        if(this.$isThreeLine) {
            v6 = this.$topPadding;
        }
        else {
            int v7 = TextFieldImplKt.heightOrZero(this.$headlinePlaceable);
            int v8 = TextFieldImplKt.heightOrZero(this.$overlinePlaceable);
            int v9 = TextFieldImplKt.heightOrZero(this.$supportingPlaceable);
            v6 = ((k)g.Companion.getCenterVertically()).align(v9 + (v8 + v7), this.$height);
        }
        N0 n02 = this.$overlinePlaceable;
        if(n02 != null) {
            M0.placeRelative$default(m00, n02, v5, v6, 0.0f, 4, null);
        }
        int v10 = v6 + TextFieldImplKt.heightOrZero(this.$overlinePlaceable);
        N0 n03 = this.$headlinePlaceable;
        if(n03 != null) {
            M0.placeRelative$default(m00, n03, v5, v10, 0.0f, 4, null);
        }
        int v11 = TextFieldImplKt.heightOrZero(this.$headlinePlaceable);
        N0 n04 = this.$supportingPlaceable;
        if(n04 != null) {
            M0.placeRelative$default(m00, n04, v5, v11 + v10, 0.0f, 4, null);
        }
    }
}

