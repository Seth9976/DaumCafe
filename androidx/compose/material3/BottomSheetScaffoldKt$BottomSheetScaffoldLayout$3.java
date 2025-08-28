package androidx.compose.material3;

import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class BottomSheetScaffoldKt.BottomSheetScaffoldLayout.3 extends Lambda implements p {
    final int $$changed;
    final p $body;
    final p $bottomSheet;
    final long $containerColor;
    final long $contentColor;
    final w $modifier;
    final a $sheetOffset;
    final SheetState $sheetState;
    final p $snackbarHost;
    final p $topBar;

    public BottomSheetScaffoldKt.BottomSheetScaffoldLayout.3(w w0, p p0, p p1, p p2, p p3, a a0, SheetState sheetState0, long v, long v1, int v2) {
        this.$modifier = w0;
        this.$topBar = p0;
        this.$body = p1;
        this.$bottomSheet = p2;
        this.$snackbarHost = p3;
        this.$sheetOffset = a0;
        this.$sheetState = sheetState0;
        this.$containerColor = v;
        this.$contentColor = v1;
        this.$$changed = v2;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        BottomSheetScaffoldKt.access$BottomSheetScaffoldLayout-2E65NiM(this.$modifier, this.$topBar, this.$body, this.$bottomSheet, this.$snackbarHost, this.$sheetOffset, this.$sheetState, this.$containerColor, this.$contentColor, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

