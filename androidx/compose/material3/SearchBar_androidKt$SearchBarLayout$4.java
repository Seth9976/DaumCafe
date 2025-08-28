package androidx.compose.material3;

import U7.p;
import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.layout.p1;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.z0;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class SearchBar_androidKt.SearchBarLayout.4 extends Lambda implements p {
    final int $$changed;
    final Animatable $animationProgress;
    final p $content;
    final D0 $currentBackEvent;
    final z0 $finalBackProgress;
    final D0 $firstBackEvent;
    final p $inputField;
    final w $modifier;
    final p $surface;
    final p1 $windowInsets;

    public SearchBar_androidKt.SearchBarLayout.4(Animatable animatable0, z0 z00, D0 d00, D0 d01, w w0, p1 p10, p p0, p p1, p p2, int v) {
        this.$animationProgress = animatable0;
        this.$finalBackProgress = z00;
        this.$firstBackEvent = d00;
        this.$currentBackEvent = d01;
        this.$modifier = w0;
        this.$windowInsets = p10;
        this.$inputField = p0;
        this.$surface = p1;
        this.$content = p2;
        this.$$changed = v;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        SearchBar_androidKt.access$SearchBarLayout(this.$animationProgress, this.$finalBackProgress, this.$firstBackEvent, this.$currentBackEvent, this.$modifier, this.$windowInsets, this.$inputField, this.$surface, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

