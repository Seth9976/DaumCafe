package androidx.compose.foundation.text;

import U7.l;
import U7.p;
import androidx.compose.foundation.text.modifiers.SelectionController;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class BasicTextKt.LayoutWithLinksAndInlineContent.6 extends Lambda implements p {
    final int $$changed;
    final int $$changed1;
    final int $$default;
    final i0 $color;
    final s $fontFamilyResolver;
    final boolean $hasInlineContent;
    final Map $inlineContent;
    final int $maxLines;
    final int $minLines;
    final w $modifier;
    final l $onShowTranslation;
    final l $onTextLayout;
    final int $overflow;
    final SelectionController $selectionController;
    final boolean $softWrap;
    final k0 $style;
    final i $text;

    public BasicTextKt.LayoutWithLinksAndInlineContent.6(w w0, i i0, l l0, boolean z, Map map0, k0 k00, int v, boolean z1, int v1, int v2, s s0, SelectionController selectionController0, i0 i00, l l1, int v3, int v4, int v5) {
        this.$modifier = w0;
        this.$text = i0;
        this.$onTextLayout = l0;
        this.$hasInlineContent = z;
        this.$inlineContent = map0;
        this.$style = k00;
        this.$overflow = v;
        this.$softWrap = z1;
        this.$maxLines = v1;
        this.$minLines = v2;
        this.$fontFamilyResolver = s0;
        this.$selectionController = selectionController0;
        this.$color = i00;
        this.$onShowTranslation = l1;
        this.$$changed = v3;
        this.$$changed1 = v4;
        this.$$default = v5;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        BasicTextKt.access$LayoutWithLinksAndInlineContent-vOo2fZY(this.$modifier, this.$text, this.$onTextLayout, this.$hasInlineContent, this.$inlineContent, this.$style, this.$overflow, this.$softWrap, this.$maxLines, this.$minLines, this.$fontFamilyResolver, this.$selectionController, this.$color, this.$onShowTranslation, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
    }
}

