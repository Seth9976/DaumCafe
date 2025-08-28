package ud;

import android.content.Context;
import android.content.res.TypedArray;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.e0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.b1;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.a;
import w0.v;

public abstract class e {
    public static final Z0 a;

    static {
        e.a = CompositionLocalKt.staticCompositionLocalOf(new a(9));
    }

    public static final long colorResource(Context context0, int v) {
        A.checkNotNullParameter(context0, "<this>");
        return e0.Color(context0.getResources().getColor(v, context0.getTheme()));
    }

    public static final b createCafeColors(Context context0, boolean z, boolean z1) {
        A.checkNotNullParameter(context0, "<this>");
        b b0 = e.createCafeDefaultColors(context0, z);
        if(z1) {
            TypedArray typedArray0 = context0.obtainStyledAttributes(b1.CafeColorScheme);
            A.checkNotNullExpressionValue(typedArray0, "obtainStyledAttributes(...)");
            b0 = b.copy-64gwKD8$default(b0, e.parseColor-mxwnekA(typedArray0, b1.CafeColorScheme_colorType2, b0.getType2-0d7_KjU()), e.parseColor-mxwnekA(typedArray0, b1.CafeColorScheme_colorType3, b0.getType3-0d7_KjU()), e.parseColor-mxwnekA(typedArray0, b1.CafeColorScheme_colorType4, b0.getType4-0d7_KjU()), e.parseColor-mxwnekA(typedArray0, b1.CafeColorScheme_colorTypeRed, b0.getTypeRed-0d7_KjU()), e.parseColor-mxwnekA(typedArray0, b1.CafeColorScheme_colorTypeOnlyDarkRed, b0.getTypeOnlyDarkRed-0d7_KjU()), e.parseColor-mxwnekA(typedArray0, b1.CafeColorScheme_colorBtnLineGrey, b0.getBtnLineGrey-0d7_KjU()), e.parseColor-mxwnekA(typedArray0, b1.CafeColorScheme_colorIcYellow, b0.getIcYellow-0d7_KjU()), e.parseColor-mxwnekA(typedArray0, b1.CafeColorScheme_colorIcBlankPaging, b0.getIcBlankPaging-0d7_KjU()), e.parseColor-mxwnekA(typedArray0, b1.CafeColorScheme_colorIcMildBlack, b0.getIcMildBlack-0d7_KjU()), e.parseColor-mxwnekA(typedArray0, b1.CafeColorScheme_colorIcFeedbackOnly, b0.getIcFeedbackOnly-0d7_KjU()), e.parseColor-mxwnekA(typedArray0, b1.CafeColorScheme_colorIcOnlyDarkRed, b0.getIcOnlyDarkRed-0d7_KjU()), e.parseColor-mxwnekA(typedArray0, b1.CafeColorScheme_colorDimPage50, b0.getDimPage50-0d7_KjU()), e.parseColor-mxwnekA(typedArray0, b1.CafeColorScheme_colorDim30, b0.getDim30-0d7_KjU()), e.parseColor-mxwnekA(typedArray0, b1.CafeColorScheme_colorDim20, b0.getDim20-0d7_KjU()), e.parseColor-mxwnekA(typedArray0, b1.CafeColorScheme_colorDim10, b0.getDim10-0d7_KjU()), e.parseColor-mxwnekA(typedArray0, b1.CafeColorScheme_colorTab40TextActive, b0.getTab40TextActive-0d7_KjU()), false, 0x10000, null);
            typedArray0.recycle();
        }
        return b0;
    }

    public static final b createCafeDefaultColors(Context context0, boolean z) {
        A.checkNotNullParameter(context0, "<this>");
        return new b(e.colorResource(context0, Q0.type_2), e.colorResource(context0, Q0.type_3), e.colorResource(context0, Q0.type_4), e.colorResource(context0, Q0.type_red), e.colorResource(context0, Q0.type_only_dark_red), e.colorResource(context0, Q0.btn_line_grey), e.colorResource(context0, Q0.ic_yellow), e.colorResource(context0, Q0.ic_blank_paging), e.colorResource(context0, Q0.ic_mild_black), e.colorResource(context0, Q0.ic_feedback_only), e.colorResource(context0, Q0.ic_only_dark_red), e.colorResource(context0, Q0.dim_page_50), e.colorResource(context0, Q0.dim_30), e.colorResource(context0, Q0.dim_20), e.colorResource(context0, Q0.dim_10), e.colorResource(context0, Q0.tab_40_bg_active), z, null);
    }

    public static final Z0 getLocalCafeColor() {
        return e.a;
    }

    public static final long parseColor-mxwnekA(TypedArray typedArray0, int v, long v1) {
        A.checkNotNullParameter(typedArray0, "$this$parseColor");
        return typedArray0.hasValue(v) ? e0.Color(v.getColorOrThrow(typedArray0, v)) : v1;
    }

    public static long parseColor-mxwnekA$default(TypedArray typedArray0, int v, long v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = b0.Companion.getUnspecified-0d7_KjU();
        }
        return e.parseColor-mxwnekA(typedArray0, v, v1);
    }
}

