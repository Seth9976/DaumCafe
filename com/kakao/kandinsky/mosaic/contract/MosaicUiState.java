package com.kakao.kandinsky.mosaic.contract;

import B.e;
import O.l;
import U7.a;
import com.kakao.kandinsky.core.kdphoto.Blur.Type;
import com.kakao.kandinsky.core.kdphoto.Blur;
import com.kakao.kandinsky.core.kdphoto.Decoration.Absolute;
import com.kakao.kandinsky.core.kdphoto.Decoration;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.core.kdphoto.Mosaic;
import com.kakao.kandinsky.decoration.DecorationStatus;
import com.kakao.kandinsky.mosaic.BlurMenu;
import com.kakao.kandinsky.mosaic.MosaicMenu;
import com.kakao.kandinsky.mosaic.ViewType;
import com.kakao.kandinsky.preview.PreviewUiState;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u001B\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u00CD\u0001\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001A\u00020\u0007\u0012\b\b\u0002\u0010\n\u001A\u00020\t\u0012\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u000B\u0012\b\b\u0002\u0010\u000E\u001A\u00020\r\u0012\b\b\u0002\u0010\u000F\u001A\u00020\r\u0012\b\b\u0002\u0010\u0011\u001A\u00020\u0010\u0012\u0014\b\u0002\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0014\b\u0002\u0010\u0014\u001A\u000E\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0014\b\u0002\u0010\u0016\u001A\u000E\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0014\b\u0002\u0010\u0018\u001A\u000E\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000E\b\u0002\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\u00050\u0019\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u0017\u0010 \u001A\u00020\u001F2\u0006\u0010\u001E\u001A\u00020\u001DH\u0016\u00A2\u0006\u0004\b \u0010!J\u0010\u0010\"\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\"\u0010#J\u001C\u0010$\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u00C6\u0003\u00A2\u0006\u0004\b$\u0010%J\u0010\u0010&\u001A\u00020\u0007H\u00C6\u0003\u00A2\u0006\u0004\b&\u0010\'J\u0010\u0010(\u001A\u00020\tH\u00C6\u0003\u00A2\u0006\u0004\b(\u0010)J\u0012\u0010*\u001A\u0004\u0018\u00010\u000BH\u00C6\u0003\u00A2\u0006\u0004\b*\u0010+J\u0010\u0010,\u001A\u00020\rH\u00C6\u0003\u00A2\u0006\u0004\b,\u0010-J\u0010\u0010.\u001A\u00020\u0010H\u00C6\u0003\u00A2\u0006\u0004\b.\u0010/J\u001C\u00100\u001A\u000E\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u0004H\u00C6\u0003\u00A2\u0006\u0004\b0\u0010%J\u001C\u00101\u001A\u000E\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0004H\u00C6\u0003\u00A2\u0006\u0004\b1\u0010%J\u001C\u00102\u001A\u000E\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0004H\u00C6\u0003\u00A2\u0006\u0004\b2\u0010%J\u001C\u00103\u001A\u000E\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00050\u0004H\u00C6\u0003\u00A2\u0006\u0004\b3\u0010%J\u0016\u00104\u001A\b\u0012\u0004\u0012\u00020\u00050\u0019H\u00C6\u0003\u00A2\u0006\u0004\b4\u00105J\u00D6\u0001\u00106\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\u0014\b\u0002\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001A\u00020\u00072\b\b\u0002\u0010\n\u001A\u00020\t2\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u000B2\b\b\u0002\u0010\u000E\u001A\u00020\r2\b\b\u0002\u0010\u000F\u001A\u00020\r2\b\b\u0002\u0010\u0011\u001A\u00020\u00102\u0014\b\u0002\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u00042\u0014\b\u0002\u0010\u0014\u001A\u000E\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u00042\u0014\b\u0002\u0010\u0016\u001A\u000E\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u00042\u0014\b\u0002\u0010\u0018\u001A\u000E\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00050\u00042\u000E\b\u0002\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\u00050\u0019H\u00C6\u0001\u00A2\u0006\u0004\b6\u00107J\u0010\u00109\u001A\u000208H\u00D6\u0001\u00A2\u0006\u0004\b9\u0010:J\u0010\u0010;\u001A\u00020\u000BH\u00D6\u0001\u00A2\u0006\u0004\b;\u0010<J\u001A\u0010@\u001A\u00020?2\b\u0010>\u001A\u0004\u0018\u00010=H\u00D6\u0003\u00A2\u0006\u0004\b@\u0010AJ\u0010\u0010B\u001A\u00020\rH\u00C2\u0003\u00A2\u0006\u0004\bB\u0010-R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010C\u001A\u0004\bD\u0010#R#\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010E\u001A\u0004\bF\u0010%R\u0017\u0010\b\u001A\u00020\u00078\u0006\u00A2\u0006\f\n\u0004\b\b\u0010G\u001A\u0004\bH\u0010\'R\u0017\u0010\n\u001A\u00020\t8\u0006\u00A2\u0006\f\n\u0004\b\n\u0010I\u001A\u0004\bJ\u0010)R\u001C\u0010\f\u001A\u0004\u0018\u00010\u000B8\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\f\u0010K\u001A\u0004\bL\u0010+R\u001A\u0010\u000E\u001A\u00020\r8\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u000E\u0010M\u001A\u0004\bN\u0010-R\u0014\u0010\u000F\u001A\u00020\r8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u000F\u0010MR\u001A\u0010\u0011\u001A\u00020\u00108\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0011\u0010O\u001A\u0004\bP\u0010/R#\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0012\u0010E\u001A\u0004\bQ\u0010%R#\u0010\u0014\u001A\u000E\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0014\u0010E\u001A\u0004\bR\u0010%R#\u0010\u0016\u001A\u000E\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0016\u0010E\u001A\u0004\bS\u0010%R#\u0010\u0018\u001A\u000E\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0018\u0010E\u001A\u0004\bT\u0010%R\u001D\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\u00050\u00198\u0006\u00A2\u0006\f\n\u0004\b\u001A\u0010U\u001A\u0004\bV\u00105R\u0017\u0010W\u001A\u00020?8\u0006\u00A2\u0006\f\n\u0004\bW\u0010X\u001A\u0004\bY\u0010ZR\u0019\u0010\\\u001A\u0004\u0018\u00010[8\u0006\u00A2\u0006\f\n\u0004\b\\\u0010]\u001A\u0004\b^\u0010_R\u0017\u0010`\u001A\u00020\u00138\u0006\u00A2\u0006\f\n\u0004\b`\u0010a\u001A\u0004\bb\u0010c\u00A8\u0006d"}, d2 = {"Lcom/kakao/kandinsky/mosaic/contract/MosaicUiState;", "Lcom/kakao/kandinsky/preview/PreviewUiState;", "Lcom/kakao/kandinsky/mosaic/ViewType;", "viewType", "Lkotlin/Function1;", "Lkotlin/L;", "onChangeViewType", "Lcom/kakao/kandinsky/core/kdphoto/Mosaic$Type;", "selectedMosaicType", "Lcom/kakao/kandinsky/core/kdphoto/Blur$Type;", "selectedBlurType", "", "selectedNo", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "photo", "savedPhoto", "LO/l;", "contentBounds", "onChangedContentBounds", "", "onChangeIntensity", "Lcom/kakao/kandinsky/mosaic/MosaicMenu;", "onClickMosaicMenu", "Lcom/kakao/kandinsky/mosaic/BlurMenu;", "onClickBlurMenu", "Lkotlin/Function0;", "onClickCancel", "<init>", "(Lcom/kakao/kandinsky/mosaic/ViewType;LU7/l;Lcom/kakao/kandinsky/core/kdphoto/Mosaic$Type;Lcom/kakao/kandinsky/core/kdphoto/Blur$Type;Ljava/lang/Integer;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;LO/l;LU7/l;LU7/l;LU7/l;LU7/l;LU7/a;)V", "Lcom/kakao/kandinsky/core/kdphoto/Decoration;", "decoration", "Lcom/kakao/kandinsky/decoration/DecorationStatus;", "getDecorationStatus", "(Lcom/kakao/kandinsky/core/kdphoto/Decoration;)Lcom/kakao/kandinsky/decoration/DecorationStatus;", "component1", "()Lcom/kakao/kandinsky/mosaic/ViewType;", "component2", "()LU7/l;", "component3", "()Lcom/kakao/kandinsky/core/kdphoto/Mosaic$Type;", "component4", "()Lcom/kakao/kandinsky/core/kdphoto/Blur$Type;", "component5", "()Ljava/lang/Integer;", "component6", "()Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "component8", "()LO/l;", "component9", "component10", "component11", "component12", "component13", "()LU7/a;", "copy", "(Lcom/kakao/kandinsky/mosaic/ViewType;LU7/l;Lcom/kakao/kandinsky/core/kdphoto/Mosaic$Type;Lcom/kakao/kandinsky/core/kdphoto/Blur$Type;Ljava/lang/Integer;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;LO/l;LU7/l;LU7/l;LU7/l;LU7/l;LU7/a;)Lcom/kakao/kandinsky/mosaic/contract/MosaicUiState;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "component7", "Lcom/kakao/kandinsky/mosaic/ViewType;", "getViewType", "LU7/l;", "getOnChangeViewType", "Lcom/kakao/kandinsky/core/kdphoto/Mosaic$Type;", "getSelectedMosaicType", "Lcom/kakao/kandinsky/core/kdphoto/Blur$Type;", "getSelectedBlurType", "Ljava/lang/Integer;", "getSelectedNo", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "getPhoto", "LO/l;", "getContentBounds", "getOnChangedContentBounds", "getOnChangeIntensity", "getOnClickMosaicMenu", "getOnClickBlurMenu", "LU7/a;", "getOnClickCancel", "changed", "Z", "getChanged", "()Z", "Lcom/kakao/kandinsky/core/kdphoto/Decoration$Absolute;", "selectedItem", "Lcom/kakao/kandinsky/core/kdphoto/Decoration$Absolute;", "getSelectedItem", "()Lcom/kakao/kandinsky/core/kdphoto/Decoration$Absolute;", "selectedItemIntensity", "F", "getSelectedItemIntensity", "()F", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class MosaicUiState extends PreviewUiState {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[ViewType.values().length];
            try {
                arr_v[ViewType.Mosaic.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[ViewType.Blur.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    public static final int $stable;
    private final boolean changed;
    private final l contentBounds;
    private final U7.l onChangeIntensity;
    private final U7.l onChangeViewType;
    private final U7.l onChangedContentBounds;
    private final U7.l onClickBlurMenu;
    private final a onClickCancel;
    private final U7.l onClickMosaicMenu;
    private final KDPhoto photo;
    private final KDPhoto savedPhoto;
    private final Type selectedBlurType;
    private final Absolute selectedItem;
    private final float selectedItemIntensity;
    private final com.kakao.kandinsky.core.kdphoto.Mosaic.Type selectedMosaicType;
    private final Integer selectedNo;
    private final ViewType viewType;

    public MosaicUiState() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFF, null);
    }

    public MosaicUiState(ViewType viewType0, U7.l l0, com.kakao.kandinsky.core.kdphoto.Mosaic.Type mosaic$Type0, Type blur$Type0, Integer integer0, KDPhoto kDPhoto0, KDPhoto kDPhoto1, l l1, U7.l l2, U7.l l3, U7.l l4, U7.l l5, a a0) {
        A.checkNotNullParameter(viewType0, "viewType");
        float f;
        A.checkNotNullParameter(l0, "onChangeViewType");
        A.checkNotNullParameter(mosaic$Type0, "selectedMosaicType");
        A.checkNotNullParameter(blur$Type0, "selectedBlurType");
        A.checkNotNullParameter(kDPhoto0, "photo");
        A.checkNotNullParameter(kDPhoto1, "savedPhoto");
        A.checkNotNullParameter(l1, "contentBounds");
        A.checkNotNullParameter(l2, "onChangedContentBounds");
        A.checkNotNullParameter(l3, "onChangeIntensity");
        A.checkNotNullParameter(l4, "onClickMosaicMenu");
        A.checkNotNullParameter(l5, "onClickBlurMenu");
        A.checkNotNullParameter(a0, "onClickCancel");
        super();
        this.viewType = viewType0;
        this.onChangeViewType = l0;
        this.selectedMosaicType = mosaic$Type0;
        this.selectedBlurType = blur$Type0;
        this.selectedNo = integer0;
        this.photo = kDPhoto0;
        this.savedPhoto = kDPhoto1;
        this.contentBounds = l1;
        this.onChangedContentBounds = l2;
        this.onChangeIntensity = l3;
        this.onClickMosaicMenu = l4;
        this.onClickBlurMenu = l5;
        this.onClickCancel = a0;
        this.changed = !A.areEqual(this.getPhoto(), kDPhoto1);
        Integer integer1 = this.getSelectedNo();
        Absolute decoration$Absolute0 = null;
        if(integer1 != null) {
            Object object0 = null;
            int v = integer1.intValue();
            for(Object object1: this.getPhoto().getDecorationList()) {
                if(((Absolute)object1).getNo() == v) {
                    object0 = object1;
                    break;
                }
            }
            switch(WhenMappings.$EnumSwitchMapping$0[this.viewType.ordinal()]) {
                case 1: {
                    if(((Absolute)object0) instanceof Mosaic) {
                        decoration$Absolute0 = (Mosaic)(((Absolute)object0));
                    }
                    break;
                }
                case 2: {
                    if(((Absolute)object0) instanceof Blur) {
                        decoration$Absolute0 = (Blur)(((Absolute)object0));
                    }
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        this.selectedItem = decoration$Absolute0;
        if(decoration$Absolute0 instanceof Mosaic) {
            f = ((Mosaic)decoration$Absolute0).getIntensity();
        }
        else {
            f = decoration$Absolute0 instanceof Blur ? ((Blur)decoration$Absolute0).getIntensity() : 1.0f;
        }
        this.selectedItemIntensity = f;
    }

    public MosaicUiState(ViewType viewType0, U7.l l0, com.kakao.kandinsky.core.kdphoto.Mosaic.Type mosaic$Type0, Type blur$Type0, Integer integer0, KDPhoto kDPhoto0, KDPhoto kDPhoto1, l l1, U7.l l2, U7.l l3, U7.l l4, U7.l l5, a a0, int v, s s0) {
        ViewType viewType1 = (v & 1) == 0 ? viewType0 : ViewType.Mosaic;
        U7.l l6 = (v & 2) == 0 ? l0 : com.kakao.kandinsky.mosaic.contract.MosaicUiState.1.INSTANCE;
        com.kakao.kandinsky.core.kdphoto.Mosaic.Type mosaic$Type1 = (v & 4) == 0 ? mosaic$Type0 : com.kakao.kandinsky.core.kdphoto.Mosaic.Type.Circle;
        Type blur$Type1 = (v & 8) == 0 ? blur$Type0 : Type.Circle;
        KDPhoto kDPhoto2 = (v & 0x20) == 0 ? kDPhoto0 : KDPhoto.Companion.getEmpty();
        KDPhoto kDPhoto3 = (v & 0x40) == 0 ? kDPhoto1 : KDPhoto.Companion.getEmpty();
        l l7 = (v & 0x80) == 0 ? l1 : l.Companion.getZero();
        U7.l l8 = (v & 0x100) == 0 ? l2 : com.kakao.kandinsky.mosaic.contract.MosaicUiState.2.INSTANCE;
        U7.l l9 = (v & 0x200) == 0 ? l3 : com.kakao.kandinsky.mosaic.contract.MosaicUiState.3.INSTANCE;
        U7.l l10 = (v & 0x400) == 0 ? l4 : com.kakao.kandinsky.mosaic.contract.MosaicUiState.4.INSTANCE;
        U7.l l11 = (v & 0x800) == 0 ? l5 : com.kakao.kandinsky.mosaic.contract.MosaicUiState.5.INSTANCE;
        a a1 = (v & 0x1000) == 0 ? a0 : com.kakao.kandinsky.mosaic.contract.MosaicUiState.6.INSTANCE;
        this(viewType1, l6, mosaic$Type1, blur$Type1, ((v & 16) == 0 ? integer0 : null), kDPhoto2, kDPhoto3, l7, l8, l9, l10, l11, a1);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/kandinsky/mosaic/ViewType;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/kandinsky/mosaic/ViewType;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.mosaic.contract.MosaicUiState.1 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.mosaic.contract.MosaicUiState.1 INSTANCE;

            static {
                com.kakao.kandinsky.mosaic.contract.MosaicUiState.1.INSTANCE = new com.kakao.kandinsky.mosaic.contract.MosaicUiState.1();
            }

            public com.kakao.kandinsky.mosaic.contract.MosaicUiState.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((ViewType)object0));
                return L.INSTANCE;
            }

            public final void invoke(ViewType viewType0) {
                A.checkNotNullParameter(viewType0, "it");
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO/l;", "it", "Lkotlin/L;", "invoke", "(LO/l;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.mosaic.contract.MosaicUiState.2 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.mosaic.contract.MosaicUiState.2 INSTANCE;

            static {
                com.kakao.kandinsky.mosaic.contract.MosaicUiState.2.INSTANCE = new com.kakao.kandinsky.mosaic.contract.MosaicUiState.2();
            }

            public com.kakao.kandinsky.mosaic.contract.MosaicUiState.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((l)object0));
                return L.INSTANCE;
            }

            public final void invoke(l l0) {
                A.checkNotNullParameter(l0, "it");
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(F)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.mosaic.contract.MosaicUiState.3 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.mosaic.contract.MosaicUiState.3 INSTANCE;

            static {
                com.kakao.kandinsky.mosaic.contract.MosaicUiState.3.INSTANCE = new com.kakao.kandinsky.mosaic.contract.MosaicUiState.3();
            }

            public com.kakao.kandinsky.mosaic.contract.MosaicUiState.3() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(float f) {
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/kandinsky/mosaic/MosaicMenu;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/kandinsky/mosaic/MosaicMenu;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.mosaic.contract.MosaicUiState.4 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.mosaic.contract.MosaicUiState.4 INSTANCE;

            static {
                com.kakao.kandinsky.mosaic.contract.MosaicUiState.4.INSTANCE = new com.kakao.kandinsky.mosaic.contract.MosaicUiState.4();
            }

            public com.kakao.kandinsky.mosaic.contract.MosaicUiState.4() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((MosaicMenu)object0));
                return L.INSTANCE;
            }

            public final void invoke(MosaicMenu mosaicMenu0) {
                A.checkNotNullParameter(mosaicMenu0, "it");
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/kandinsky/mosaic/BlurMenu;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/kandinsky/mosaic/BlurMenu;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.mosaic.contract.MosaicUiState.5 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.mosaic.contract.MosaicUiState.5 INSTANCE;

            static {
                com.kakao.kandinsky.mosaic.contract.MosaicUiState.5.INSTANCE = new com.kakao.kandinsky.mosaic.contract.MosaicUiState.5();
            }

            public com.kakao.kandinsky.mosaic.contract.MosaicUiState.5() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((BlurMenu)object0));
                return L.INSTANCE;
            }

            public final void invoke(BlurMenu blurMenu0) {
                A.checkNotNullParameter(blurMenu0, "it");
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.mosaic.contract.MosaicUiState.6 extends Lambda implements a {
            public static final com.kakao.kandinsky.mosaic.contract.MosaicUiState.6 INSTANCE;

            static {
                com.kakao.kandinsky.mosaic.contract.MosaicUiState.6.INSTANCE = new com.kakao.kandinsky.mosaic.contract.MosaicUiState.6();
            }

            public com.kakao.kandinsky.mosaic.contract.MosaicUiState.6() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    public final ViewType component1() {
        return this.viewType;
    }

    public final U7.l component10() {
        return this.onChangeIntensity;
    }

    public final U7.l component11() {
        return this.onClickMosaicMenu;
    }

    public final U7.l component12() {
        return this.onClickBlurMenu;
    }

    public final a component13() {
        return this.onClickCancel;
    }

    public final U7.l component2() {
        return this.onChangeViewType;
    }

    public final com.kakao.kandinsky.core.kdphoto.Mosaic.Type component3() {
        return this.selectedMosaicType;
    }

    public final Type component4() {
        return this.selectedBlurType;
    }

    public final Integer component5() {
        return this.selectedNo;
    }

    public final KDPhoto component6() {
        return this.photo;
    }

    private final KDPhoto component7() {
        return this.savedPhoto;
    }

    public final l component8() {
        return this.contentBounds;
    }

    public final U7.l component9() {
        return this.onChangedContentBounds;
    }

    public final MosaicUiState copy(ViewType viewType0, U7.l l0, com.kakao.kandinsky.core.kdphoto.Mosaic.Type mosaic$Type0, Type blur$Type0, Integer integer0, KDPhoto kDPhoto0, KDPhoto kDPhoto1, l l1, U7.l l2, U7.l l3, U7.l l4, U7.l l5, a a0) {
        A.checkNotNullParameter(viewType0, "viewType");
        A.checkNotNullParameter(l0, "onChangeViewType");
        A.checkNotNullParameter(mosaic$Type0, "selectedMosaicType");
        A.checkNotNullParameter(blur$Type0, "selectedBlurType");
        A.checkNotNullParameter(kDPhoto0, "photo");
        A.checkNotNullParameter(kDPhoto1, "savedPhoto");
        A.checkNotNullParameter(l1, "contentBounds");
        A.checkNotNullParameter(l2, "onChangedContentBounds");
        A.checkNotNullParameter(l3, "onChangeIntensity");
        A.checkNotNullParameter(l4, "onClickMosaicMenu");
        A.checkNotNullParameter(l5, "onClickBlurMenu");
        A.checkNotNullParameter(a0, "onClickCancel");
        return new MosaicUiState(viewType0, l0, mosaic$Type0, blur$Type0, integer0, kDPhoto0, kDPhoto1, l1, l2, l3, l4, l5, a0);
    }

    public static MosaicUiState copy$default(MosaicUiState mosaicUiState0, ViewType viewType0, U7.l l0, com.kakao.kandinsky.core.kdphoto.Mosaic.Type mosaic$Type0, Type blur$Type0, Integer integer0, KDPhoto kDPhoto0, KDPhoto kDPhoto1, l l1, U7.l l2, U7.l l3, U7.l l4, U7.l l5, a a0, int v, Object object0) {
        ViewType viewType1 = (v & 1) == 0 ? viewType0 : mosaicUiState0.viewType;
        U7.l l6 = (v & 2) == 0 ? l0 : mosaicUiState0.onChangeViewType;
        com.kakao.kandinsky.core.kdphoto.Mosaic.Type mosaic$Type1 = (v & 4) == 0 ? mosaic$Type0 : mosaicUiState0.selectedMosaicType;
        Type blur$Type1 = (v & 8) == 0 ? blur$Type0 : mosaicUiState0.selectedBlurType;
        Integer integer1 = (v & 16) == 0 ? integer0 : mosaicUiState0.selectedNo;
        KDPhoto kDPhoto2 = (v & 0x20) == 0 ? kDPhoto0 : mosaicUiState0.photo;
        KDPhoto kDPhoto3 = (v & 0x40) == 0 ? kDPhoto1 : mosaicUiState0.savedPhoto;
        l l7 = (v & 0x80) == 0 ? l1 : mosaicUiState0.contentBounds;
        U7.l l8 = (v & 0x100) == 0 ? l2 : mosaicUiState0.onChangedContentBounds;
        U7.l l9 = (v & 0x200) == 0 ? l3 : mosaicUiState0.onChangeIntensity;
        U7.l l10 = (v & 0x400) == 0 ? l4 : mosaicUiState0.onClickMosaicMenu;
        U7.l l11 = (v & 0x800) == 0 ? l5 : mosaicUiState0.onClickBlurMenu;
        return (v & 0x1000) == 0 ? mosaicUiState0.copy(viewType1, l6, mosaic$Type1, blur$Type1, integer1, kDPhoto2, kDPhoto3, l7, l8, l9, l10, l11, a0) : mosaicUiState0.copy(viewType1, l6, mosaic$Type1, blur$Type1, integer1, kDPhoto2, kDPhoto3, l7, l8, l9, l10, l11, mosaicUiState0.onClickCancel);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof MosaicUiState)) {
            return false;
        }
        if(this.viewType != ((MosaicUiState)object0).viewType) {
            return false;
        }
        if(!A.areEqual(this.onChangeViewType, ((MosaicUiState)object0).onChangeViewType)) {
            return false;
        }
        if(this.selectedMosaicType != ((MosaicUiState)object0).selectedMosaicType) {
            return false;
        }
        if(this.selectedBlurType != ((MosaicUiState)object0).selectedBlurType) {
            return false;
        }
        if(!A.areEqual(this.selectedNo, ((MosaicUiState)object0).selectedNo)) {
            return false;
        }
        if(!A.areEqual(this.photo, ((MosaicUiState)object0).photo)) {
            return false;
        }
        if(!A.areEqual(this.savedPhoto, ((MosaicUiState)object0).savedPhoto)) {
            return false;
        }
        if(!A.areEqual(this.contentBounds, ((MosaicUiState)object0).contentBounds)) {
            return false;
        }
        if(!A.areEqual(this.onChangedContentBounds, ((MosaicUiState)object0).onChangedContentBounds)) {
            return false;
        }
        if(!A.areEqual(this.onChangeIntensity, ((MosaicUiState)object0).onChangeIntensity)) {
            return false;
        }
        if(!A.areEqual(this.onClickMosaicMenu, ((MosaicUiState)object0).onClickMosaicMenu)) {
            return false;
        }
        return A.areEqual(this.onClickBlurMenu, ((MosaicUiState)object0).onClickBlurMenu) ? A.areEqual(this.onClickCancel, ((MosaicUiState)object0).onClickCancel) : false;
    }

    public final boolean getChanged() {
        return this.changed;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public l getContentBounds() {
        return this.contentBounds;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public DecorationStatus getDecorationStatus(Decoration decoration0) {
        A.checkNotNullParameter(decoration0, "decoration");
        switch(WhenMappings.$EnumSwitchMapping$0[this.viewType.ordinal()]) {
            case 1: {
                if(decoration0 instanceof Mosaic) {
                    Integer integer0 = this.getSelectedNo();
                    if(integer0 != null && ((int)integer0) == ((Mosaic)decoration0).getNo()) {
                        return DecorationStatus.Selected;
                    }
                }
                if(decoration0 instanceof Mosaic) {
                    return DecorationStatus.Enabled;
                }
                return decoration0 instanceof Blur ? DecorationStatus.OnlyView : DecorationStatus.Disabled;
            }
            case 2: {
                if(decoration0 instanceof Blur) {
                    Integer integer1 = this.getSelectedNo();
                    if(integer1 != null && ((int)integer1) == ((Blur)decoration0).getNo()) {
                        return DecorationStatus.Selected;
                    }
                }
                if(decoration0 instanceof Blur) {
                    return DecorationStatus.Enabled;
                }
                return decoration0 instanceof Mosaic ? DecorationStatus.OnlyView : DecorationStatus.Disabled;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final U7.l getOnChangeIntensity() {
        return this.onChangeIntensity;
    }

    public final U7.l getOnChangeViewType() {
        return this.onChangeViewType;
    }

    public final U7.l getOnChangedContentBounds() {
        return this.onChangedContentBounds;
    }

    public final U7.l getOnClickBlurMenu() {
        return this.onClickBlurMenu;
    }

    public final a getOnClickCancel() {
        return this.onClickCancel;
    }

    public final U7.l getOnClickMosaicMenu() {
        return this.onClickMosaicMenu;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public KDPhoto getPhoto() {
        return this.photo;
    }

    public final Type getSelectedBlurType() {
        return this.selectedBlurType;
    }

    public final Absolute getSelectedItem() {
        return this.selectedItem;
    }

    public final float getSelectedItemIntensity() {
        return this.selectedItemIntensity;
    }

    public final com.kakao.kandinsky.core.kdphoto.Mosaic.Type getSelectedMosaicType() {
        return this.selectedMosaicType;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public Integer getSelectedNo() {
        return this.selectedNo;
    }

    public final ViewType getViewType() {
        return this.viewType;
    }

    @Override
    public int hashCode() {
        int v = e.b(this.viewType.hashCode() * 0x1F, 0x1F, this.onChangeViewType);
        int v1 = this.selectedMosaicType.hashCode();
        int v2 = this.selectedBlurType.hashCode();
        return this.selectedNo == null ? this.onClickCancel.hashCode() + e.b(e.b(e.b(e.b((this.contentBounds.hashCode() + (this.savedPhoto.hashCode() + (this.photo.hashCode() + (v2 + (v1 + v) * 0x1F) * 961) * 0x1F) * 0x1F) * 0x1F, 0x1F, this.onChangedContentBounds), 0x1F, this.onChangeIntensity), 0x1F, this.onClickMosaicMenu), 0x1F, this.onClickBlurMenu) : this.onClickCancel.hashCode() + e.b(e.b(e.b(e.b((this.contentBounds.hashCode() + (this.savedPhoto.hashCode() + (this.photo.hashCode() + ((v2 + (v1 + v) * 0x1F) * 0x1F + this.selectedNo.hashCode()) * 0x1F) * 0x1F) * 0x1F) * 0x1F, 0x1F, this.onChangedContentBounds), 0x1F, this.onChangeIntensity), 0x1F, this.onClickMosaicMenu), 0x1F, this.onClickBlurMenu);
    }

    @Override
    public String toString() {
        return "MosaicUiState(viewType=" + this.viewType + ", onChangeViewType=" + this.onChangeViewType + ", selectedMosaicType=" + this.selectedMosaicType + ", selectedBlurType=" + this.selectedBlurType + ", selectedNo=" + this.selectedNo + ", photo=" + this.photo + ", savedPhoto=" + this.savedPhoto + ", contentBounds=" + this.contentBounds + ", onChangedContentBounds=" + this.onChangedContentBounds + ", onChangeIntensity=" + this.onChangeIntensity + ", onClickMosaicMenu=" + this.onClickMosaicMenu + ", onClickBlurMenu=" + this.onClickBlurMenu + ", onClickCancel=" + this.onClickCancel + ")";
    }
}

