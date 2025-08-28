package com.kakao.kandinsky.crop;

import O.i;
import O.j;
import O.l;
import O.r;
import android.graphics.Matrix;
import com.kakao.kandinsky.crop.contract.CropRatioType;
import com.kakao.kandinsky.crop.contract.TouchCenterPoint;
import com.kakao.kandinsky.crop.contract.TouchCirclePoint;
import com.kakao.kandinsky.crop.contract.TouchDragPoint;
import com.kakao.kandinsky.crop.contract.TouchLinePoint;
import com.kakao.kandinsky.crop.contract.TouchPoint;
import com.kakao.kandinsky.crop.math.Line;
import com.kakao.kandinsky.crop.math.NamedVertex;
import com.kakao.kandinsky.crop.math.RectVertex;
import com.kakao.kandinsky.crop.math.RectVertexKt;
import com.kakao.kandinsky.designsystem.util.OffsetExtensionKt;
import com.kakao.kandinsky.designsystem.util.RectExtensionKt;
import com.kakao.kandinsky.gesture.ImageGestureController;
import com.kakao.kandinsky.gesture.RubberBand;
import com.kakao.kandinsky.utils.MatrixExtensionKt;
import g0.x;
import g0.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.t;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u000B\b\u0007\u0018\u0000 ]2\u00020\u0001:\u0001]B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u000B\u001A\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\b\u001A\u00020\u0007H\u0002\u00F8\u0001\u0000\u00A2\u0006\u0004\b\t\u0010\nJ+\u0010\u0010\u001A\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001A\u00020\f2\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\rH\u0002\u00A2\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0012\u001A\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\rH\u0002\u00A2\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0016\u001A\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001A\u00020\f2\u0006\u0010\u0014\u001A\u00020\r2\u0006\u0010\u0015\u001A\u00020\rH\u0002\u00A2\u0006\u0004\b\u0016\u0010\u0011J#\u0010\u001B\u001A\u00020\u001A*\u00020\u00042\u0006\u0010\u0017\u001A\u00020\r2\u0006\u0010\u0019\u001A\u00020\u0018H\u0002\u00A2\u0006\u0004\b\u001B\u0010\u001CJ7\u0010#\u001A\u00020\u00042\u0006\u0010\u0006\u001A\u00020\u001D2\u0006\u0010\u001F\u001A\u00020\u001E2\u0006\u0010 \u001A\u00020\u00042\u0006\u0010!\u001A\u00020\r2\u0006\u0010\"\u001A\u00020\u0018H\u0002\u00A2\u0006\u0004\b#\u0010$J7\u0010#\u001A\u00020\u00042\u0006\u0010\u0006\u001A\u00020%2\u0006\u0010\u001F\u001A\u00020\u001E2\u0006\u0010 \u001A\u00020\u00042\u0006\u0010!\u001A\u00020\r2\u0006\u0010\"\u001A\u00020\u0018H\u0002\u00A2\u0006\u0004\b#\u0010&J\'\u0010)\u001A\u00020\u00042\u0006\u0010(\u001A\u00020\'2\u0006\u0010!\u001A\u00020\r2\u0006\u0010\"\u001A\u00020\u0018H\u0002\u00A2\u0006\u0004\b)\u0010*J7\u0010+\u001A\u00020\u00042\u0006\u0010\u0006\u001A\u00020%2\u0006\u0010\u001F\u001A\u00020\u001E2\u0006\u0010 \u001A\u00020\u00042\u0006\u0010!\u001A\u00020\r2\u0006\u0010\"\u001A\u00020\u0018H\u0002\u00A2\u0006\u0004\b+\u0010&J\'\u0010/\u001A\u00020\u00042\u0006\u0010,\u001A\u00020%2\u0006\u0010-\u001A\u00020\u00042\u0006\u0010.\u001A\u00020\u0018H\u0002\u00A2\u0006\u0004\b/\u00100J*\u00105\u001A\u00020\u00072\u0006\u00101\u001A\u00020\u00072\u0006\u00102\u001A\u00020\u00072\u0006\u0010\"\u001A\u00020\u0018H\u0002\u00F8\u0001\u0000\u00A2\u0006\u0004\b3\u00104J\'\u00107\u001A\u00020\u00042\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010 \u001A\u00020\u00042\u0006\u00106\u001A\u00020\u0004H\u0002\u00A2\u0006\u0004\b7\u00108J \u0010>\u001A\u00020;2\u0006\u0010:\u001A\u0002092\u0006\u0010 \u001A\u00020\u0004\u00F8\u0001\u0000\u00A2\u0006\u0004\b<\u0010=JF\u0010B\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040?2\u0006\u0010\u0006\u001A\u00020\u00052\u0006\u0010\b\u001A\u00020\u00072\u0006\u0010\u001F\u001A\u00020\u001E2\u0006\u0010!\u001A\u00020\r2\u0006\u0010\"\u001A\u00020\u0018\u00F8\u0001\u0000\u00A2\u0006\u0004\b@\u0010AJ\u0015\u0010\u0010\u001A\u00020\u00042\u0006\u0010-\u001A\u00020\u0004\u00A2\u0006\u0004\b\u0010\u0010CJ-\u0010D\u001A\u00020\u00042\u0006\u0010\u0006\u001A\u00020\f2\u0006\u0010-\u001A\u00020\u00042\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\r\u00A2\u0006\u0004\bD\u0010EJ\r\u0010F\u001A\u00020;\u00A2\u0006\u0004\bF\u0010\u0003J8\u0010M\u001A\u00020G2\u0006\u0010H\u001A\u00020G2\u0006\u0010I\u001A\u00020\u00072\u0006\u0010 \u001A\u00020\u00042\u0006\u0010.\u001A\u00020\u00042\u0006\u0010J\u001A\u00020\r\u00F8\u0001\u0000\u00A2\u0006\u0004\bK\u0010LJ%\u0010N\u001A\u00020G2\u0006\u0010H\u001A\u00020G2\u0006\u0010 \u001A\u00020\u00042\u0006\u0010.\u001A\u00020\u0004\u00A2\u0006\u0004\bN\u0010OJ(\u0010R\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\u00072\u0006\u0010 \u001A\u00020\u00042\u0006\u0010.\u001A\u00020\u0004\u00F8\u0001\u0000\u00A2\u0006\u0004\bP\u0010QR\u0014\u0010T\u001A\u00020S8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bT\u0010UR\"\u00106\u001A\u00020\u00048\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b6\u0010V\u001A\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0016\u0010[\u001A\u00020\r8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b[\u0010\\\u0082\u0002\u0007\n\u0005\b\u00A1\u001E0\u0001\u00A8\u0006^"}, d2 = {"Lcom/kakao/kandinsky/crop/CropGestureController;", "", "<init>", "()V", "LO/l;", "Lcom/kakao/kandinsky/crop/contract/TouchDragPoint;", "touchPoint", "LO/i;", "moveOffset", "move-0AR0LA0", "(LO/l;Lcom/kakao/kandinsky/crop/contract/TouchDragPoint;J)LO/l;", "move", "Lcom/kakao/kandinsky/crop/contract/TouchPoint;", "", "ratioX", "ratioY", "adjustMinSize", "(LO/l;Lcom/kakao/kandinsky/crop/contract/TouchPoint;FF)LO/l;", "fitRatio", "(LO/l;Lcom/kakao/kandinsky/crop/contract/TouchDragPoint;FF)LO/l;", "scaleX", "scaleY", "adjustScale", "imageAngle", "Lcom/kakao/kandinsky/crop/math/RectVertex;", "imageRectVertex", "", "isInImageRect", "(LO/l;FLcom/kakao/kandinsky/crop/math/RectVertex;)Z", "Lcom/kakao/kandinsky/crop/contract/TouchCirclePoint;", "Lcom/kakao/kandinsky/crop/contract/CropRatioType;", "ratio", "cropRect", "rotate", "imageVertex", "adjustIntoImage", "(Lcom/kakao/kandinsky/crop/contract/TouchCirclePoint;Lcom/kakao/kandinsky/crop/contract/CropRatioType;LO/l;FLcom/kakao/kandinsky/crop/math/RectVertex;)LO/l;", "Lcom/kakao/kandinsky/crop/contract/TouchLinePoint;", "(Lcom/kakao/kandinsky/crop/contract/TouchLinePoint;Lcom/kakao/kandinsky/crop/contract/CropRatioType;LO/l;FLcom/kakao/kandinsky/crop/math/RectVertex;)LO/l;", "Lcom/kakao/kandinsky/crop/math/NamedVertex;", "cropVertex", "resizeIntoImage", "(Lcom/kakao/kandinsky/crop/math/NamedVertex;FLcom/kakao/kandinsky/crop/math/RectVertex;)LO/l;", "adjustFixedRatioIntoImage", "point", "rect", "imageRect", "adjustFreeRatioIntoImage", "(Lcom/kakao/kandinsky/crop/contract/TouchLinePoint;LO/l;Lcom/kakao/kandinsky/crop/math/RectVertex;)LO/l;", "fixPoint", "movePoint", "getAdjustMovePoint-akrDWew", "(JJLcom/kakao/kandinsky/crop/math/RectVertex;)J", "getAdjustMovePoint", "draggingRect", "getDragRubberBand", "(Lcom/kakao/kandinsky/crop/contract/TouchDragPoint;LO/l;LO/l;)LO/l;", "Lg0/A;", "originalSize", "Lkotlin/L;", "startDrag-viCIZxY", "(JLO/l;)V", "startDrag", "Lkotlin/Pair;", "drag-YqVAtuI", "(Lcom/kakao/kandinsky/crop/contract/TouchDragPoint;JLcom/kakao/kandinsky/crop/contract/CropRatioType;FLcom/kakao/kandinsky/crop/math/RectVertex;)Lkotlin/Pair;", "drag", "(LO/l;)LO/l;", "getRatioAdjustedRect", "(Lcom/kakao/kandinsky/crop/contract/TouchPoint;LO/l;FF)LO/l;", "endInteraction", "Landroid/graphics/Matrix;", "matrix", "pivot", "minScale", "adjustScaleIntoImage-YqVAtuI", "(Landroid/graphics/Matrix;JLO/l;LO/l;F)Landroid/graphics/Matrix;", "adjustScaleIntoImage", "fitMatrixIntoImage", "(Landroid/graphics/Matrix;LO/l;LO/l;)Landroid/graphics/Matrix;", "getMovableOffset-qto3Fdw", "(JLO/l;LO/l;)J", "getMovableOffset", "Lcom/kakao/kandinsky/gesture/ImageGestureController;", "gestureController", "Lcom/kakao/kandinsky/gesture/ImageGestureController;", "LO/l;", "getDraggingRect", "()LO/l;", "setDraggingRect", "(LO/l;)V", "dragMinSize", "F", "Companion", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class CropGestureController {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/kakao/kandinsky/crop/CropGestureController$Companion;", "", "()V", "CROP_MIN_SIZE_RATIO", "", "DEFAULT_CROP_MIN_SIZE", "DRAG_RUBBER_BAND_RATIO", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[TouchLinePoint.values().length];
            try {
                arr_v[TouchLinePoint.Top.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[TouchLinePoint.Bottom.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[TouchLinePoint.Left.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[TouchLinePoint.Right.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    public static final int $stable = 0;
    private static final float CROP_MIN_SIZE_RATIO = 0.2f;
    public static final Companion Companion = null;
    private static final float DEFAULT_CROP_MIN_SIZE = 200.0f;
    private static final float DRAG_RUBBER_BAND_RATIO = 0.333333f;
    private float dragMinSize;
    private l draggingRect;
    private final ImageGestureController gestureController;

    static {
        CropGestureController.Companion = new Companion(null);
        CropGestureController.$stable = 8;
    }

    public CropGestureController() {
        super();
        this.gestureController = new ImageGestureController();
        this.draggingRect = l.Companion.getZero();
        this.dragMinSize = 200.0f;
    }

    private final l adjustFixedRatioIntoImage(TouchLinePoint touchLinePoint0, CropRatioType cropRatioType0, l l0, float f, RectVertex rectVertex0) {
        List list0;
        boolean z;
        int[] arr_v = WhenMappings.$EnumSwitchMapping$0;
        switch(arr_v[touchLinePoint0.ordinal()]) {
            case 1: 
            case 2: {
                z = true;
                break;
            }
            case 3: 
            case 4: {
                z = false;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        Pair pair0 = CropControllerKt.split(l0, z);
        l l1 = (l)pair0.component1();
        l l2 = (l)pair0.component2();
        switch(arr_v[touchLinePoint0.ordinal()]) {
            case 1: {
                list0 = h0.listOf(new Pair[]{t.to(TouchCirclePoint.TopLeft, l1), t.to(TouchCirclePoint.TopRight, l2)});
                break;
            }
            case 2: {
                list0 = h0.listOf(new Pair[]{t.to(TouchCirclePoint.BottomLeft, l1), t.to(TouchCirclePoint.BottomRight, l2)});
                break;
            }
            case 3: {
                list0 = h0.listOf(new Pair[]{t.to(TouchCirclePoint.TopLeft, l1), t.to(TouchCirclePoint.BottomLeft, l2)});
                break;
            }
            case 4: {
                list0 = h0.listOf(new Pair[]{t.to(TouchCirclePoint.TopRight, l1), t.to(TouchCirclePoint.BottomRight, l2)});
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            arrayList0.add(this.adjustIntoImage(((TouchCirclePoint)((Pair)object0).component1()), cropRatioType0, ((l)((Pair)object0).component2()), f, rectVertex0));
        }
        Iterator iterator1 = arrayList0.iterator();
        if(!iterator1.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object1 = iterator1.next();
        if(iterator1.hasNext()) {
            float f1 = ((l)object1).getHeight() * ((l)object1).getWidth();
            while(true) {
                Object object2 = iterator1.next();
                float f2 = ((l)object2).getHeight() * ((l)object2).getWidth();
                if(Float.compare(f1, f2) > 0) {
                    object1 = object2;
                    f1 = f2;
                }
                if(!iterator1.hasNext()) {
                    break;
                }
            }
        }
        return this.adjustScale(l0, touchLinePoint0, ((l)object1).getWidth() / l1.getWidth(), ((l)object1).getHeight() / l1.getHeight());
    }

    private final l adjustFreeRatioIntoImage(TouchLinePoint touchLinePoint0, l l0, RectVertex rectVertex0) {
        List list0;
        switch(WhenMappings.$EnumSwitchMapping$0[touchLinePoint0.ordinal()]) {
            case 1: {
                list0 = h0.listOf(new Pair[]{t.to(i.box-impl(l0.getBottomLeft-F1C5BW0()), i.box-impl(l0.getTopLeft-F1C5BW0())), t.to(i.box-impl(l0.getBottomRight-F1C5BW0()), i.box-impl(l0.getTopRight-F1C5BW0()))});
                break;
            }
            case 2: {
                list0 = h0.listOf(new Pair[]{t.to(i.box-impl(l0.getTopLeft-F1C5BW0()), i.box-impl(l0.getBottomLeft-F1C5BW0())), t.to(i.box-impl(l0.getTopRight-F1C5BW0()), i.box-impl(l0.getBottomRight-F1C5BW0()))});
                break;
            }
            case 3: {
                list0 = h0.listOf(new Pair[]{t.to(i.box-impl(l0.getTopRight-F1C5BW0()), i.box-impl(l0.getTopLeft-F1C5BW0())), t.to(i.box-impl(l0.getBottomRight-F1C5BW0()), i.box-impl(l0.getBottomLeft-F1C5BW0()))});
                break;
            }
            case 4: {
                list0 = h0.listOf(new Pair[]{t.to(i.box-impl(l0.getTopLeft-F1C5BW0()), i.box-impl(l0.getTopRight-F1C5BW0())), t.to(i.box-impl(l0.getBottomLeft-F1C5BW0()), i.box-impl(l0.getBottomRight-F1C5BW0()))});
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            arrayList0.add(i.box-impl(this.getAdjustMovePoint-akrDWew(((i)((Pair)object0).component1()).unbox-impl(), ((i)((Pair)object0).component2()).unbox-impl(), rectVertex0)));
        }
        switch(WhenMappings.$EnumSwitchMapping$0[touchLinePoint0.ordinal()]) {
            case 1: {
                Iterator iterator1 = arrayList0.iterator();
                if(!iterator1.hasNext()) {
                    throw new NoSuchElementException();
                }
                Object object1 = iterator1.next();
                float f;
                for(f = i.getY-impl(((i)object1).unbox-impl()); iterator1.hasNext(); f = Math.max(f, i.getY-impl(((i)object2).unbox-impl()))) {
                    Object object2 = iterator1.next();
                }
                return l.copy$default(l0, 0.0f, f, 0.0f, 0.0f, 13, null);
            }
            case 2: {
                Iterator iterator2 = arrayList0.iterator();
                if(!iterator2.hasNext()) {
                    throw new NoSuchElementException();
                }
                Object object3 = iterator2.next();
                float f1;
                for(f1 = i.getY-impl(((i)object3).unbox-impl()); iterator2.hasNext(); f1 = Math.min(f1, i.getY-impl(((i)object4).unbox-impl()))) {
                    Object object4 = iterator2.next();
                }
                return l.copy$default(l0, 0.0f, 0.0f, 0.0f, f1, 7, null);
            }
            case 3: {
                Iterator iterator3 = arrayList0.iterator();
                if(!iterator3.hasNext()) {
                    throw new NoSuchElementException();
                }
                Object object5 = iterator3.next();
                float f2;
                for(f2 = i.getX-impl(((i)object5).unbox-impl()); iterator3.hasNext(); f2 = Math.max(f2, i.getX-impl(((i)object6).unbox-impl()))) {
                    Object object6 = iterator3.next();
                }
                return l.copy$default(l0, f2, 0.0f, 0.0f, 0.0f, 14, null);
            }
            case 4: {
                Iterator iterator4 = arrayList0.iterator();
                if(!iterator4.hasNext()) {
                    throw new NoSuchElementException();
                }
                Object object7 = iterator4.next();
                float f3;
                for(f3 = i.getX-impl(((i)object7).unbox-impl()); iterator4.hasNext(); f3 = Math.min(f3, i.getX-impl(((i)object8).unbox-impl()))) {
                    Object object8 = iterator4.next();
                }
                return l.copy$default(l0, 0.0f, 0.0f, f3, 0.0f, 11, null);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    private final l adjustIntoImage(TouchCirclePoint touchCirclePoint0, CropRatioType cropRatioType0, l l0, float f, RectVertex rectVertex0) {
        i i0 = null;
        Matrix matrix0 = MatrixExtensionKt.buildMatrix$default(null, new U7.l(rectVertex0.getCenter-F1C5BW0()) {
            final float $rotate;
            final long $rotatePivot;

            {
                this.$rotate = f;
                this.$rotatePivot = v;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Matrix)object0));
                return L.INSTANCE;
            }

            public final void invoke(Matrix matrix0) {
                A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                matrix0.postRotate(-this.$rotate, i.getX-impl(this.$rotatePivot), i.getY-impl(this.$rotatePivot));
            }
        }, 1, null);
        RectVertex rectVertex1 = RectVertexKt.mapVertex(matrix0, rectVertex0).sorted();
        l l1 = this.resizeIntoImage(RectVertexKt.mapVertex(matrix0, RectVertexKt.toVertex(l0)).toNamedVertex(touchCirclePoint0), f, rectVertex1);
        if(cropRatioType0.isFixedRatio()) {
            l1 = this.getRatioAdjustedRect(touchCirclePoint0, l1, l0.getWidth(), l0.getHeight());
        }
        NamedVertex namedVertex0 = RectVertexKt.mapVertex(matrix0, RectVertexKt.toVertex(l1)).toNamedVertex(touchCirclePoint0);
        i i1 = i.box-impl(this.getAdjustMovePoint-akrDWew(namedVertex0.getFixPoint-F1C5BW0(), namedVertex0.getMovePoint-F1C5BW0(), rectVertex1));
        if(new Line(namedVertex0.getFixPoint-F1C5BW0(), namedVertex0.getMovePoint-F1C5BW0(), null).inRange-k-4lQ0M(i1.unbox-impl())) {
            i0 = i1;
        }
        Iterable iterable0 = OffsetExtensionKt.mapOffsets(MatrixExtensionKt.invert(matrix0), h0.listOf(new i[]{i.box-impl((i0 == null ? namedVertex0.getMovePoint-F1C5BW0() : i0.unbox-impl())), i.box-impl(namedVertex0.getFixPoint-F1C5BW0())}));
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object0 = iterator0.next();
        float f1;
        for(f1 = i.getX-impl(((i)object0).unbox-impl()); iterator0.hasNext(); f1 = Math.min(f1, i.getX-impl(((i)object1).unbox-impl()))) {
            Object object1 = iterator0.next();
        }
        Iterator iterator1 = iterable0.iterator();
        if(!iterator1.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object2 = iterator1.next();
        float f2;
        for(f2 = i.getY-impl(((i)object2).unbox-impl()); iterator1.hasNext(); f2 = Math.min(f2, i.getY-impl(((i)object3).unbox-impl()))) {
            Object object3 = iterator1.next();
        }
        Iterator iterator2 = iterable0.iterator();
        if(!iterator2.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object4 = iterator2.next();
        float f3;
        for(f3 = i.getX-impl(((i)object4).unbox-impl()); iterator2.hasNext(); f3 = Math.max(f3, i.getX-impl(((i)object5).unbox-impl()))) {
            Object object5 = iterator2.next();
        }
        Iterator iterator3 = iterable0.iterator();
        if(!iterator3.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object6 = iterator3.next();
        float f4;
        for(f4 = i.getY-impl(((i)object6).unbox-impl()); iterator3.hasNext(); f4 = Math.max(f4, i.getY-impl(((i)object7).unbox-impl()))) {
            Object object7 = iterator3.next();
        }
        return new l(f1, f2, f3, f4);
    }

    // 去混淆评级： 低(20)
    private final l adjustIntoImage(TouchLinePoint touchLinePoint0, CropRatioType cropRatioType0, l l0, float f, RectVertex rectVertex0) {
        return cropRatioType0.isFixedRatio() ? this.adjustFixedRatioIntoImage(touchLinePoint0, cropRatioType0, l0, f, rectVertex0) : this.adjustFreeRatioIntoImage(touchLinePoint0, l0, rectVertex0);
    }

    private final l adjustMinSize(l l0, TouchPoint touchPoint0, float f, float f1) {
        Float float0 = (float)(this.dragMinSize / f1 * f);
        float f2 = this.dragMinSize;
        Float float1 = null;
        if(Float.compare(f2, float0.floatValue()) >= 0) {
            float0 = null;
        }
        if(float0 != null) {
            f2 = (float)float0;
        }
        Float float2 = (float)(this.dragMinSize / f * f1);
        float f3 = this.dragMinSize;
        if(f3 < float2.floatValue()) {
            float1 = float2;
        }
        if(float1 != null) {
            f3 = (float)float1;
        }
        float f4 = Math.max(f2 - l0.getWidth(), 0.0f);
        float f5 = Math.max(f3 - l0.getHeight(), 0.0f);
        if(touchPoint0 == TouchLinePoint.Top) {
            return RectExtensionKt.add$default(l0, null, ((float)(-f5)), null, null, 13, null);
        }
        if(touchPoint0 == TouchLinePoint.Bottom) {
            return RectExtensionKt.add$default(l0, null, null, null, f5, 7, null);
        }
        if(touchPoint0 == TouchLinePoint.Left) {
            return RectExtensionKt.add$default(l0, ((float)(-f4)), null, null, null, 14, null);
        }
        if(touchPoint0 == TouchLinePoint.Right) {
            return RectExtensionKt.add$default(l0, null, null, f4, null, 11, null);
        }
        if(touchPoint0 == TouchCirclePoint.TopLeft) {
            return RectExtensionKt.add$default(l0, ((float)(-f4)), ((float)(-f5)), null, null, 12, null);
        }
        if(touchPoint0 == TouchCirclePoint.TopRight) {
            return RectExtensionKt.add$default(l0, null, ((float)(-f5)), f4, null, 9, null);
        }
        if(touchPoint0 == TouchCirclePoint.BottomLeft) {
            return RectExtensionKt.add$default(l0, ((float)(-f4)), null, null, f5, 6, null);
        }
        if(touchPoint0 == TouchCirclePoint.BottomRight) {
            return RectExtensionKt.add$default(l0, null, null, f4, f5, 3, null);
        }
        return touchPoint0 == TouchCenterPoint.Center ? RectExtensionKt.add(l0, ((float)(-f4 / 2.0f)), ((float)(-f5 / 2.0f)), ((float)(f4 / 2.0f)), ((float)(f5 / 2.0f))) : l0;
    }

    public final l adjustMinSize(l l0) {
        A.checkNotNullParameter(l0, "rect");
        return this.adjustMinSize(l0, TouchCenterPoint.Center, l0.getWidth(), l0.getHeight());
    }

    private final l adjustScale(l l0, TouchPoint touchPoint0, float f, float f1) {
        return RectExtensionKt.mapRect(MatrixExtensionKt.buildMatrix$default(null, new U7.l(f1, CropControllerKt.getFixPoint(l0, touchPoint0)) {
            final long $fixPoint;
            final float $scaleX;
            final float $scaleY;

            {
                this.$scaleX = f;
                this.$scaleY = f1;
                this.$fixPoint = v;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Matrix)object0));
                return L.INSTANCE;
            }

            public final void invoke(Matrix matrix0) {
                A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                matrix0.postScale(this.$scaleX, this.$scaleY, i.getX-impl(this.$fixPoint), i.getY-impl(this.$fixPoint));
            }
        }, 1, null), l0);
    }

    public final Matrix adjustScaleIntoImage-YqVAtuI(Matrix matrix0, long v, l l0, l l1, float f) {
        A.checkNotNullParameter(matrix0, "matrix");
        A.checkNotNullParameter(l0, "cropRect");
        A.checkNotNullParameter(l1, "imageRect");
        return this.gestureController.adjustScaleIntoImage-YqVAtuI(matrix0, v, l0, l1, f);
    }

    public final Pair drag-YqVAtuI(TouchDragPoint touchDragPoint0, long v, CropRatioType cropRatioType0, float f, RectVertex rectVertex0) {
        l l1;
        A.checkNotNullParameter(touchDragPoint0, "touchPoint");
        A.checkNotNullParameter(cropRatioType0, "ratio");
        A.checkNotNullParameter(rectVertex0, "imageVertex");
        l l0 = this.adjustMinSize(this.move-0AR0LA0(this.draggingRect, touchDragPoint0, v), touchDragPoint0, cropRatioType0.getRatioX(), cropRatioType0.getRatioY());
        if(cropRatioType0.isFixedRatio()) {
            l0 = this.fitRatio(l0, touchDragPoint0, cropRatioType0.getRatioX(), cropRatioType0.getRatioY());
        }
        this.draggingRect = l0;
        if(this.isInImageRect(l0, f % 90.0f, rectVertex0)) {
            return t.to(this.draggingRect, null);
        }
        if(touchDragPoint0 instanceof TouchCirclePoint) {
            l1 = this.adjustIntoImage(((TouchCirclePoint)touchDragPoint0), cropRatioType0, this.draggingRect, f % 90.0f, rectVertex0);
            return t.to(l1, this.getDragRubberBand(touchDragPoint0, l1, this.draggingRect));
        }
        if(touchDragPoint0 instanceof TouchLinePoint) {
            l1 = this.adjustIntoImage(((TouchLinePoint)touchDragPoint0), cropRatioType0, this.draggingRect, f % 90.0f, rectVertex0);
            return t.to(l1, this.getDragRubberBand(touchDragPoint0, l1, this.draggingRect));
        }
        return t.to(this.draggingRect, this.getDragRubberBand(touchDragPoint0, this.draggingRect, this.draggingRect));
    }

    public final void endInteraction() {
        this.draggingRect = l.Companion.getZero();
    }

    public final Matrix fitMatrixIntoImage(Matrix matrix0, l l0, l l1) {
        A.checkNotNullParameter(matrix0, "matrix");
        A.checkNotNullParameter(l0, "cropRect");
        A.checkNotNullParameter(l1, "imageRect");
        return this.gestureController.fitMatrixIntoImage(matrix0, l0, l1, 1.0f);
    }

    private final l fitRatio(l l0, TouchDragPoint touchDragPoint0, float f, float f1) {
        float f2;
        if(touchDragPoint0 == TouchLinePoint.Top || touchDragPoint0 == TouchLinePoint.Bottom) {
            f2 = l0.getHeight() / f1;
            return this.adjustScale(l0, touchDragPoint0, f * f2 / l0.getWidth(), f2 * f1 / l0.getHeight());
        }
        if(touchDragPoint0 == TouchLinePoint.Left || touchDragPoint0 == TouchLinePoint.Right) {
            f2 = l0.getWidth() / f;
            return this.adjustScale(l0, touchDragPoint0, f * f2 / l0.getWidth(), f2 * f1 / l0.getHeight());
        }
        f2 = (l0.getHeight() + l0.getWidth()) / (f + f1);
        return this.adjustScale(l0, touchDragPoint0, f * f2 / l0.getWidth(), f2 * f1 / l0.getHeight());
    }

    private final long getAdjustMovePoint-akrDWew(long v, long v1, RectVertex rectVertex0) {
        Line line0 = new Line(v, v1, null);
        i i0 = line0.findNearestIntersection-H5M4yMg(v1, rectVertex0.getLines());
        long v2 = i0 == null ? v1 : i0.unbox-impl();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: rectVertex0.getLines()) {
            i i1 = line0.findIntersection-x-9fifI(((Line)object0));
            if(i1 == null || !((Line)object0).inRange-k-4lQ0M(i1.unbox-impl())) {
                i1 = null;
            }
            if(i1 != null) {
                arrayList0.add(i1);
            }
        }
        if(!arrayList0.isEmpty()) {
            for(Object object1: arrayList0) {
                if(new Line(v, ((i)object1).unbox-impl(), null).inRange-k-4lQ0M(v1)) {
                    return v1;
                }
                if(false) {
                    break;
                }
            }
        }
        return v2;
    }

    private final l getDragRubberBand(TouchDragPoint touchDragPoint0, l l0, l l1) {
        long v = r.times-7Ah8Wj8(O.s.Size(l0.getWidth(), l0.getHeight()), 0.333333f);
        long v1 = RubberBand.INSTANCE.calculateBandOffset-ywzJ3js(j.Offset(l1.getWidth() - l0.getWidth(), l1.getHeight() - l0.getHeight()), v);
        return this.adjustScale(l0, touchDragPoint0, (Math.abs(i.getX-impl(v1)) + l0.getWidth()) / l0.getWidth(), (Math.abs(i.getY-impl(v1)) + l0.getHeight()) / l0.getHeight());
    }

    public final l getDraggingRect() {
        return this.draggingRect;
    }

    public final long getMovableOffset-qto3Fdw(long v, l l0, l l1) {
        A.checkNotNullParameter(l0, "cropRect");
        A.checkNotNullParameter(l1, "imageRect");
        return this.gestureController.getMovableOffset-qto3Fdw(v, l0, l1);
    }

    public final l getRatioAdjustedRect(TouchPoint touchPoint0, l l0, float f, float f1) {
        A.checkNotNullParameter(touchPoint0, "touchPoint");
        A.checkNotNullParameter(l0, "rect");
        Iterator iterator0 = h0.listOf(new l[]{this.adjustScale(l0, touchPoint0, 1.0f, l0.getWidth() * (f1 / f) / l0.getHeight()), this.adjustScale(l0, touchPoint0, l0.getHeight() * (f / f1) / l0.getWidth(), 1.0f)}).iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object0 = iterator0.next();
        if(iterator0.hasNext()) {
            float f2 = ((l)object0).getHeight() * ((l)object0).getWidth();
            while(true) {
                Object object1 = iterator0.next();
                float f3 = ((l)object1).getHeight() * ((l)object1).getWidth();
                if(Float.compare(f2, f3) > 0) {
                    object0 = object1;
                    f2 = f3;
                }
                if(!iterator0.hasNext()) {
                    break;
                }
            }
        }
        return this.adjustMinSize(((l)object0), touchPoint0, f, f1);
    }

    private final boolean isInImageRect(l l0, float f, RectVertex rectVertex0) {
        Matrix matrix0 = MatrixExtensionKt.buildMatrix$default(null, new U7.l(rectVertex0.getCenter-F1C5BW0()) {
            final float $imageAngle;
            final long $rotatePivot;

            {
                this.$imageAngle = f;
                this.$rotatePivot = v;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Matrix)object0));
                return L.INSTANCE;
            }

            public final void invoke(Matrix matrix0) {
                A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                matrix0.postRotate(-this.$imageAngle, i.getX-impl(this.$rotatePivot), i.getY-impl(this.$rotatePivot));
            }
        }, 1, null);
        x x0 = y.roundToIntRect(RectExtensionKt.mapRect(matrix0, l0));
        RectVertex rectVertex1 = RectVertexKt.mapVertex(matrix0, rectVertex0);
        return A.areEqual(y.roundToIntRect(new l(rectVertex1.getLeft(), rectVertex1.getTop(), rectVertex1.getRight(), rectVertex1.getBottom())).intersect(x0), x0);
    }

    private final l move-0AR0LA0(l l0, TouchDragPoint touchDragPoint0, long v) {
        if(touchDragPoint0 == TouchLinePoint.Top) {
            return RectExtensionKt.add$default(l0, null, i.getY-impl(v), null, null, 13, null);
        }
        if(touchDragPoint0 == TouchLinePoint.Bottom) {
            return RectExtensionKt.add$default(l0, null, null, null, i.getY-impl(v), 7, null);
        }
        if(touchDragPoint0 == TouchLinePoint.Left) {
            return RectExtensionKt.add$default(l0, i.getX-impl(v), null, null, null, 14, null);
        }
        if(touchDragPoint0 == TouchLinePoint.Right) {
            return RectExtensionKt.add$default(l0, null, null, i.getX-impl(v), null, 11, null);
        }
        if(touchDragPoint0 == TouchCirclePoint.TopLeft) {
            return RectExtensionKt.add$default(l0, i.getX-impl(v), i.getY-impl(v), null, null, 12, null);
        }
        if(touchDragPoint0 == TouchCirclePoint.TopRight) {
            return RectExtensionKt.add$default(l0, null, i.getY-impl(v), i.getX-impl(v), null, 9, null);
        }
        if(touchDragPoint0 == TouchCirclePoint.BottomLeft) {
            return RectExtensionKt.add$default(l0, i.getX-impl(v), null, null, i.getY-impl(v), 6, null);
        }
        return touchDragPoint0 == TouchCirclePoint.BottomRight ? RectExtensionKt.add$default(l0, null, null, i.getX-impl(v), i.getY-impl(v), 3, null) : l0;
    }

    private final l resizeIntoImage(NamedVertex namedVertex0, float f, RectVertex rectVertex0) {
        long v = rectVertex0.getCenter-F1C5BW0();
        Iterable iterable0 = namedVertex0.getOthers();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        Iterator iterator0 = iterable0.iterator();
        while(true) {
            Line line0 = null;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            long v1 = ((i)object0).unbox-impl();
            Line line1 = new Line(namedVertex0.getFixPoint-F1C5BW0(), v1, null);
            float f1 = rectVertex0.getLeft();
            float f2 = rectVertex0.getTop();
            float f3 = rectVertex0.getRight();
            float f4 = rectVertex0.getBottom();
            Line line2 = i.getY-impl(v1) < f2 ? new Line(j.Offset(f1, f2), j.Offset(f3, f2), null) : null;
            Line line3 = i.getY-impl(v1) > f4 ? new Line(j.Offset(f1, f4), j.Offset(f3, f4), null) : null;
            Line line4 = i.getX-impl(v1) < f1 ? new Line(j.Offset(f1, f2), j.Offset(f1, f4), null) : null;
            if(i.getX-impl(v1) > f3) {
                line0 = new Line(j.Offset(f3, f2), j.Offset(f3, f4), null);
            }
            i i0 = line1.findNearestIntersection-H5M4yMg(namedVertex0.getFixPoint-F1C5BW0(), h0.listOfNotNull(new Line[]{line2, line3, line4, line0}));
            arrayList0.add(i.box-impl(i.minus-MK-Hz9U(v1, (i0 == null ? v1 : i0.unbox-impl()))));
        }
        long v2 = i.Companion.getZero-F1C5BW0();
        for(Object object1: arrayList0) {
            v2 = i.plus-MK-Hz9U(v2, ((i)object1).unbox-impl());
        }
        Iterable iterable1 = OffsetExtensionKt.mapOffsets(MatrixExtensionKt.buildMatrix$default(null, new U7.l(v) {
            final float $rotate;
            final long $rotatePivot;

            {
                this.$rotate = f;
                this.$rotatePivot = v;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Matrix)object0));
                return L.INSTANCE;
            }

            public final void invoke(Matrix matrix0) {
                A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                matrix0.postRotate(this.$rotate, i.getX-impl(this.$rotatePivot), i.getY-impl(this.$rotatePivot));
            }
        }, 1, null), h0.listOf(new i[]{i.box-impl(namedVertex0.getFixPoint-F1C5BW0()), i.box-impl(i.minus-MK-Hz9U(namedVertex0.getMovePoint-F1C5BW0(), v2))}));
        Iterator iterator2 = iterable1.iterator();
        if(!iterator2.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object2 = iterator2.next();
        float f5;
        for(f5 = i.getX-impl(((i)object2).unbox-impl()); iterator2.hasNext(); f5 = Math.min(f5, i.getX-impl(((i)object3).unbox-impl()))) {
            Object object3 = iterator2.next();
        }
        Iterator iterator3 = iterable1.iterator();
        if(!iterator3.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object4 = iterator3.next();
        float f6;
        for(f6 = i.getY-impl(((i)object4).unbox-impl()); iterator3.hasNext(); f6 = Math.min(f6, i.getY-impl(((i)object5).unbox-impl()))) {
            Object object5 = iterator3.next();
        }
        Iterator iterator4 = iterable1.iterator();
        if(!iterator4.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object6 = iterator4.next();
        float f7;
        for(f7 = i.getX-impl(((i)object6).unbox-impl()); iterator4.hasNext(); f7 = Math.max(f7, i.getX-impl(((i)object7).unbox-impl()))) {
            Object object7 = iterator4.next();
        }
        Iterator iterator5 = iterable1.iterator();
        if(!iterator5.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object8 = iterator5.next();
        float f8;
        for(f8 = i.getY-impl(((i)object8).unbox-impl()); iterator5.hasNext(); f8 = Math.max(f8, i.getY-impl(((i)object9).unbox-impl()))) {
            Object object9 = iterator5.next();
        }
        return new l(f5, f6, f7, f8);
    }

    public final void setDraggingRect(l l0) {
        A.checkNotNullParameter(l0, "<set-?>");
        this.draggingRect = l0;
    }

    public final void startDrag-viCIZxY(long v, l l0) {
        A.checkNotNullParameter(l0, "cropRect");
        this.draggingRect = l0;
        this.dragMinSize = Math.min(200.0f, Math.min(((float)g0.A.getWidth-impl(v)) * 0.2f, ((float)g0.A.getWidth-impl(v)) * 0.2f));
    }
}

