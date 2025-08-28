package com.kakao.kandinsky.crop;

import O.i;
import O.l;
import com.kakao.kandinsky.crop.contract.TouchCirclePoint;
import com.kakao.kandinsky.crop.contract.TouchLinePoint;
import com.kakao.kandinsky.crop.contract.TouchPoint;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.t;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001A\u0019\u0010\u0004\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001A\'\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\b*\u00020\u00002\u0006\u0010\u0007\u001A\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"LO/l;", "Lcom/kakao/kandinsky/crop/contract/TouchPoint;", "touchPoint", "LO/i;", "getFixPoint", "(LO/l;Lcom/kakao/kandinsky/crop/contract/TouchPoint;)J", "", "isVertical", "Lkotlin/Pair;", "split", "(LO/l;Z)Lkotlin/Pair;", "crop_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class CropControllerKt {
    public static final long getFixPoint(l l0, TouchPoint touchPoint0) {
        A.checkNotNullParameter(l0, "<this>");
        A.checkNotNullParameter(touchPoint0, "touchPoint");
        if(touchPoint0 == TouchCirclePoint.TopLeft) {
            return l0.getBottomRight-F1C5BW0();
        }
        if(touchPoint0 == TouchCirclePoint.TopRight) {
            return l0.getBottomLeft-F1C5BW0();
        }
        if(touchPoint0 == TouchCirclePoint.BottomLeft) {
            return l0.getTopRight-F1C5BW0();
        }
        if(touchPoint0 == TouchCirclePoint.BottomRight) {
            return l0.getTopLeft-F1C5BW0();
        }
        if(touchPoint0 == TouchLinePoint.Top) {
            return l0.getBottomCenter-F1C5BW0();
        }
        if(touchPoint0 == TouchLinePoint.Left) {
            return l0.getCenterRight-F1C5BW0();
        }
        if(touchPoint0 == TouchLinePoint.Right) {
            return l0.getCenterLeft-F1C5BW0();
        }
        return touchPoint0 == TouchLinePoint.Bottom ? l0.getTopCenter-F1C5BW0() : l0.getCenter-F1C5BW0();
    }

    // 去混淆评级： 低(20)
    private static final Pair split(l l0, boolean z) {
        return z ? t.to(new l(l0.getLeft(), l0.getTop(), i.getX-impl(l0.getCenter-F1C5BW0()), l0.getBottom()), new l(i.getX-impl(l0.getCenter-F1C5BW0()), l0.getTop(), l0.getRight(), l0.getBottom())) : t.to(new l(l0.getLeft(), l0.getTop(), l0.getRight(), i.getY-impl(l0.getCenter-F1C5BW0())), new l(l0.getLeft(), i.getY-impl(l0.getCenter-F1C5BW0()), l0.getRight(), l0.getBottom()));
    }
}

