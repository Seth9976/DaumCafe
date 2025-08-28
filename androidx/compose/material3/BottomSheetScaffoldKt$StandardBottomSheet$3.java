package androidx.compose.material3;

import U7.p;
import U7.q;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.w1;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class BottomSheetScaffoldKt.StandardBottomSheet.3 extends Lambda implements p {
    final int $$changed;
    final int $$changed1;
    final long $containerColor;
    final q $content;
    final long $contentColor;
    final p $dragHandle;
    final float $peekHeight;
    final float $shadowElevation;
    final w1 $shape;
    final float $sheetMaxWidth;
    final boolean $sheetSwipeEnabled;
    final SheetState $state;
    final float $tonalElevation;

    public BottomSheetScaffoldKt.StandardBottomSheet.3(SheetState sheetState0, float f, float f1, boolean z, w1 w10, long v, long v1, float f2, float f3, p p0, q q0, int v2, int v3) {
        this.$state = sheetState0;
        this.$peekHeight = f;
        this.$sheetMaxWidth = f1;
        this.$sheetSwipeEnabled = z;
        this.$shape = w10;
        this.$containerColor = v;
        this.$contentColor = v1;
        this.$tonalElevation = f2;
        this.$shadowElevation = f3;
        this.$dragHandle = p0;
        this.$content = q0;
        this.$$changed = v2;
        this.$$changed1 = v3;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        BottomSheetScaffoldKt.access$StandardBottomSheet-w7I5h1o(this.$state, this.$peekHeight, this.$sheetMaxWidth, this.$sheetSwipeEnabled, this.$shape, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$shadowElevation, this.$dragHandle, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1));
    }
}

