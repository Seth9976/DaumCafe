package com.kakao.kandinsky.sticker.contract;

import D8.e;
import U7.a;
import U7.l;
import com.kakao.kandinsky.core.kdphoto.Blur;
import com.kakao.kandinsky.core.kdphoto.Decoration.Absolute;
import com.kakao.kandinsky.core.kdphoto.Decoration;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.core.kdphoto.Sticker;
import com.kakao.kandinsky.decoration.DecorationStatus;
import com.kakao.kandinsky.preview.PreviewUiState;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u00A3\u0001\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u0012\u0014\b\u0002\u0010\n\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b\u0012\u000E\b\u0002\u0010\r\u001A\b\u0012\u0004\u0012\u00020\f0\u000B\u0012\b\b\u0002\u0010\u000E\u001A\u00020\f\u0012\u0014\b\u0002\u0010\u0010\u001A\u000E\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020\t0\b\u0012\u0014\b\u0002\u0010\u0011\u001A\u000E\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\b\u0012\u000E\b\u0002\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\t0\u0012\u0012\u000E\b\u0002\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\t0\u0012\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001A\u001A\u00020\u00192\u0006\u0010\u0018\u001A\u00020\u0017H\u0016\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0010\u0010\u001C\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0012\u0010\u001E\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0010\u0010 \u001A\u00020\u0006H\u00C6\u0003\u00A2\u0006\u0004\b \u0010!J\u001C\u0010\"\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bH\u00C6\u0003\u00A2\u0006\u0004\b\"\u0010#J\u0016\u0010$\u001A\b\u0012\u0004\u0012\u00020\f0\u000BH\u00C6\u0003\u00A2\u0006\u0004\b$\u0010%J\u0010\u0010&\u001A\u00020\fH\u00C6\u0003\u00A2\u0006\u0004\b&\u0010\'J\u001C\u0010(\u001A\u000E\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020\t0\bH\u00C6\u0003\u00A2\u0006\u0004\b(\u0010#J\u001C\u0010)\u001A\u000E\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\bH\u00C6\u0003\u00A2\u0006\u0004\b)\u0010#J\u0016\u0010*\u001A\b\u0012\u0004\u0012\u00020\t0\u0012H\u00C6\u0003\u00A2\u0006\u0004\b*\u0010+J\u0016\u0010,\u001A\b\u0012\u0004\u0012\u00020\t0\u0012H\u00C6\u0003\u00A2\u0006\u0004\b,\u0010+J\u00AC\u0001\u0010-\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00062\u0014\b\u0002\u0010\n\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b2\u000E\b\u0002\u0010\r\u001A\b\u0012\u0004\u0012\u00020\f0\u000B2\b\b\u0002\u0010\u000E\u001A\u00020\f2\u0014\b\u0002\u0010\u0010\u001A\u000E\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020\t0\b2\u0014\b\u0002\u0010\u0011\u001A\u000E\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\b2\u000E\b\u0002\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\t0\u00122\u000E\b\u0002\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\t0\u0012H\u00C6\u0001\u00A2\u0006\u0004\b-\u0010.J\u0010\u00100\u001A\u00020/H\u00D6\u0001\u00A2\u0006\u0004\b0\u00101J\u0010\u00102\u001A\u00020\u0004H\u00D6\u0001\u00A2\u0006\u0004\b2\u00103J\u001A\u00107\u001A\u0002062\b\u00105\u001A\u0004\u0018\u000104H\u00D6\u0003\u00A2\u0006\u0004\b7\u00108R\u001A\u0010\u0003\u001A\u00020\u00028\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0003\u00109\u001A\u0004\b:\u0010\u001DR\u001C\u0010\u0005\u001A\u0004\u0018\u00010\u00048\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0005\u0010;\u001A\u0004\b<\u0010\u001FR\u001A\u0010\u0007\u001A\u00020\u00068\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0007\u0010=\u001A\u0004\b>\u0010!R#\u0010\n\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b8\u0006\u00A2\u0006\f\n\u0004\b\n\u0010?\u001A\u0004\b@\u0010#R\u001D\u0010\r\u001A\b\u0012\u0004\u0012\u00020\f0\u000B8\u0006\u00A2\u0006\f\n\u0004\b\r\u0010A\u001A\u0004\bB\u0010%R\u0017\u0010\u000E\u001A\u00020\f8\u0006\u00A2\u0006\f\n\u0004\b\u000E\u0010C\u001A\u0004\bD\u0010\'R#\u0010\u0010\u001A\u000E\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020\t0\b8\u0006\u00A2\u0006\f\n\u0004\b\u0010\u0010?\u001A\u0004\bE\u0010#R#\u0010\u0011\u001A\u000E\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\b8\u0006\u00A2\u0006\f\n\u0004\b\u0011\u0010?\u001A\u0004\bF\u0010#R\u001D\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\t0\u00128\u0006\u00A2\u0006\f\n\u0004\b\u0013\u0010G\u001A\u0004\bH\u0010+R\u001D\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\t0\u00128\u0006\u00A2\u0006\f\n\u0004\b\u0014\u0010G\u001A\u0004\bI\u0010+R\u001D\u0010J\u001A\b\u0012\u0004\u0012\u00020\u000F0\u000B8\u0006\u00A2\u0006\f\n\u0004\bJ\u0010A\u001A\u0004\bK\u0010%R\u0017\u0010O\u001A\b\u0012\u0004\u0012\u0002060L8F\u00A2\u0006\u0006\u001A\u0004\bM\u0010N\u00A8\u0006P"}, d2 = {"Lcom/kakao/kandinsky/sticker/contract/StickerUiModel;", "Lcom/kakao/kandinsky/preview/PreviewUiState;", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "photo", "", "selectedNo", "LO/l;", "contentBounds", "Lkotlin/Function1;", "Lkotlin/L;", "onChangedContentBounds", "LD8/e;", "Lcom/kakao/kandinsky/sticker/contract/StickerGroup;", "groupList", "selectStickerGroup", "Lcom/kakao/kandinsky/sticker/contract/StickerItem;", "addSticker", "onSelectStickerGroup", "Lkotlin/Function0;", "onClickRemoveAll", "onFinish", "<init>", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;Ljava/lang/Integer;LO/l;LU7/l;LD8/e;Lcom/kakao/kandinsky/sticker/contract/StickerGroup;LU7/l;LU7/l;LU7/a;LU7/a;)V", "Lcom/kakao/kandinsky/core/kdphoto/Decoration;", "decoration", "Lcom/kakao/kandinsky/decoration/DecorationStatus;", "getDecorationStatus", "(Lcom/kakao/kandinsky/core/kdphoto/Decoration;)Lcom/kakao/kandinsky/decoration/DecorationStatus;", "component1", "()Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "component2", "()Ljava/lang/Integer;", "component3", "()LO/l;", "component4", "()LU7/l;", "component5", "()LD8/e;", "component6", "()Lcom/kakao/kandinsky/sticker/contract/StickerGroup;", "component7", "component8", "component9", "()LU7/a;", "component10", "copy", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;Ljava/lang/Integer;LO/l;LU7/l;LD8/e;Lcom/kakao/kandinsky/sticker/contract/StickerGroup;LU7/l;LU7/l;LU7/a;LU7/a;)Lcom/kakao/kandinsky/sticker/contract/StickerUiModel;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "getPhoto", "Ljava/lang/Integer;", "getSelectedNo", "LO/l;", "getContentBounds", "LU7/l;", "getOnChangedContentBounds", "LD8/e;", "getGroupList", "Lcom/kakao/kandinsky/sticker/contract/StickerGroup;", "getSelectStickerGroup", "getAddSticker", "getOnSelectStickerGroup", "LU7/a;", "getOnClickRemoveAll", "getOnFinish", "itemList", "getItemList", "", "getFilter", "()Ljava/util/List;", "filter", "sticker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class StickerUiModel extends PreviewUiState {
    public static final int $stable;
    private final l addSticker;
    private final O.l contentBounds;
    private final e groupList;
    private final e itemList;
    private final l onChangedContentBounds;
    private final a onClickRemoveAll;
    private final a onFinish;
    private final l onSelectStickerGroup;
    private final KDPhoto photo;
    private final StickerGroup selectStickerGroup;
    private final Integer selectedNo;

    public StickerUiModel() {
        this(null, null, null, null, null, null, null, null, null, null, 0x3FF, null);
    }

    public StickerUiModel(KDPhoto kDPhoto0, Integer integer0, O.l l0, l l1, e e0, StickerGroup stickerGroup0, l l2, l l3, a a0, a a1) {
        A.checkNotNullParameter(kDPhoto0, "photo");
        A.checkNotNullParameter(l0, "contentBounds");
        A.checkNotNullParameter(l1, "onChangedContentBounds");
        A.checkNotNullParameter(e0, "groupList");
        A.checkNotNullParameter(stickerGroup0, "selectStickerGroup");
        A.checkNotNullParameter(l2, "addSticker");
        A.checkNotNullParameter(l3, "onSelectStickerGroup");
        A.checkNotNullParameter(a0, "onClickRemoveAll");
        A.checkNotNullParameter(a1, "onFinish");
        super();
        this.photo = kDPhoto0;
        this.selectedNo = integer0;
        this.contentBounds = l0;
        this.onChangedContentBounds = l1;
        this.groupList = e0;
        this.selectStickerGroup = stickerGroup0;
        this.addSticker = l2;
        this.onSelectStickerGroup = l3;
        this.onClickRemoveAll = a0;
        this.onFinish = a1;
        this.itemList = D8.a.toImmutableList(((Iterable)StickerObject.INSTANCE.getItemMap().getOrDefault(stickerGroup0.getName(), h0.emptyList())));
    }

    public StickerUiModel(KDPhoto kDPhoto0, Integer integer0, O.l l0, l l1, e e0, StickerGroup stickerGroup0, l l2, l l3, a a0, a a1, int v, s s0) {
        KDPhoto kDPhoto1 = (v & 1) == 0 ? kDPhoto0 : KDPhoto.Companion.getEmpty();
        O.l l4 = (v & 4) == 0 ? l0 : O.l.Companion.getZero();
        l l5 = (v & 8) == 0 ? l1 : com.kakao.kandinsky.sticker.contract.StickerUiModel.1.INSTANCE;
        e e1 = (v & 16) == 0 ? e0 : StickerObject.INSTANCE.getGroupList();
        StickerGroup stickerGroup1 = (v & 0x20) == 0 ? stickerGroup0 : ((StickerGroup)s0.first(e1));
        l l6 = (v & 0x40) == 0 ? l2 : com.kakao.kandinsky.sticker.contract.StickerUiModel.2.INSTANCE;
        l l7 = (v & 0x80) == 0 ? l3 : com.kakao.kandinsky.sticker.contract.StickerUiModel.3.INSTANCE;
        a a2 = (v & 0x100) == 0 ? a0 : com.kakao.kandinsky.sticker.contract.StickerUiModel.4.INSTANCE;
        a a3 = (v & 0x200) == 0 ? a1 : com.kakao.kandinsky.sticker.contract.StickerUiModel.5.INSTANCE;
        this(kDPhoto1, ((v & 2) == 0 ? integer0 : null), l4, l5, e1, stickerGroup1, l6, l7, a2, a3);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO/l;", "it", "Lkotlin/L;", "invoke", "(LO/l;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.sticker.contract.StickerUiModel.1 extends Lambda implements l {
            public static final com.kakao.kandinsky.sticker.contract.StickerUiModel.1 INSTANCE;

            static {
                com.kakao.kandinsky.sticker.contract.StickerUiModel.1.INSTANCE = new com.kakao.kandinsky.sticker.contract.StickerUiModel.1();
            }

            public com.kakao.kandinsky.sticker.contract.StickerUiModel.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((O.l)object0));
                return L.INSTANCE;
            }

            public final void invoke(O.l l0) {
                A.checkNotNullParameter(l0, "it");
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/kandinsky/sticker/contract/StickerItem;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/kandinsky/sticker/contract/StickerItem;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.sticker.contract.StickerUiModel.2 extends Lambda implements l {
            public static final com.kakao.kandinsky.sticker.contract.StickerUiModel.2 INSTANCE;

            static {
                com.kakao.kandinsky.sticker.contract.StickerUiModel.2.INSTANCE = new com.kakao.kandinsky.sticker.contract.StickerUiModel.2();
            }

            public com.kakao.kandinsky.sticker.contract.StickerUiModel.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((StickerItem)object0));
                return L.INSTANCE;
            }

            public final void invoke(StickerItem stickerItem0) {
                A.checkNotNullParameter(stickerItem0, "it");
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/kandinsky/sticker/contract/StickerGroup;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/kandinsky/sticker/contract/StickerGroup;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.sticker.contract.StickerUiModel.3 extends Lambda implements l {
            public static final com.kakao.kandinsky.sticker.contract.StickerUiModel.3 INSTANCE;

            static {
                com.kakao.kandinsky.sticker.contract.StickerUiModel.3.INSTANCE = new com.kakao.kandinsky.sticker.contract.StickerUiModel.3();
            }

            public com.kakao.kandinsky.sticker.contract.StickerUiModel.3() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((StickerGroup)object0));
                return L.INSTANCE;
            }

            public final void invoke(StickerGroup stickerGroup0) {
                A.checkNotNullParameter(stickerGroup0, "it");
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.sticker.contract.StickerUiModel.4 extends Lambda implements a {
            public static final com.kakao.kandinsky.sticker.contract.StickerUiModel.4 INSTANCE;

            static {
                com.kakao.kandinsky.sticker.contract.StickerUiModel.4.INSTANCE = new com.kakao.kandinsky.sticker.contract.StickerUiModel.4();
            }

            public com.kakao.kandinsky.sticker.contract.StickerUiModel.4() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.sticker.contract.StickerUiModel.5 extends Lambda implements a {
            public static final com.kakao.kandinsky.sticker.contract.StickerUiModel.5 INSTANCE;

            static {
                com.kakao.kandinsky.sticker.contract.StickerUiModel.5.INSTANCE = new com.kakao.kandinsky.sticker.contract.StickerUiModel.5();
            }

            public com.kakao.kandinsky.sticker.contract.StickerUiModel.5() {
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

    public final KDPhoto component1() {
        return this.photo;
    }

    public final a component10() {
        return this.onFinish;
    }

    public final Integer component2() {
        return this.selectedNo;
    }

    public final O.l component3() {
        return this.contentBounds;
    }

    public final l component4() {
        return this.onChangedContentBounds;
    }

    public final e component5() {
        return this.groupList;
    }

    public final StickerGroup component6() {
        return this.selectStickerGroup;
    }

    public final l component7() {
        return this.addSticker;
    }

    public final l component8() {
        return this.onSelectStickerGroup;
    }

    public final a component9() {
        return this.onClickRemoveAll;
    }

    public final StickerUiModel copy(KDPhoto kDPhoto0, Integer integer0, O.l l0, l l1, e e0, StickerGroup stickerGroup0, l l2, l l3, a a0, a a1) {
        A.checkNotNullParameter(kDPhoto0, "photo");
        A.checkNotNullParameter(l0, "contentBounds");
        A.checkNotNullParameter(l1, "onChangedContentBounds");
        A.checkNotNullParameter(e0, "groupList");
        A.checkNotNullParameter(stickerGroup0, "selectStickerGroup");
        A.checkNotNullParameter(l2, "addSticker");
        A.checkNotNullParameter(l3, "onSelectStickerGroup");
        A.checkNotNullParameter(a0, "onClickRemoveAll");
        A.checkNotNullParameter(a1, "onFinish");
        return new StickerUiModel(kDPhoto0, integer0, l0, l1, e0, stickerGroup0, l2, l3, a0, a1);
    }

    public static StickerUiModel copy$default(StickerUiModel stickerUiModel0, KDPhoto kDPhoto0, Integer integer0, O.l l0, l l1, e e0, StickerGroup stickerGroup0, l l2, l l3, a a0, a a1, int v, Object object0) {
        KDPhoto kDPhoto1 = (v & 1) == 0 ? kDPhoto0 : stickerUiModel0.photo;
        Integer integer1 = (v & 2) == 0 ? integer0 : stickerUiModel0.selectedNo;
        O.l l4 = (v & 4) == 0 ? l0 : stickerUiModel0.contentBounds;
        l l5 = (v & 8) == 0 ? l1 : stickerUiModel0.onChangedContentBounds;
        e e1 = (v & 16) == 0 ? e0 : stickerUiModel0.groupList;
        StickerGroup stickerGroup1 = (v & 0x20) == 0 ? stickerGroup0 : stickerUiModel0.selectStickerGroup;
        l l6 = (v & 0x40) == 0 ? l2 : stickerUiModel0.addSticker;
        l l7 = (v & 0x80) == 0 ? l3 : stickerUiModel0.onSelectStickerGroup;
        a a2 = (v & 0x100) == 0 ? a0 : stickerUiModel0.onClickRemoveAll;
        return (v & 0x200) == 0 ? stickerUiModel0.copy(kDPhoto1, integer1, l4, l5, e1, stickerGroup1, l6, l7, a2, a1) : stickerUiModel0.copy(kDPhoto1, integer1, l4, l5, e1, stickerGroup1, l6, l7, a2, stickerUiModel0.onFinish);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof StickerUiModel)) {
            return false;
        }
        if(!A.areEqual(this.photo, ((StickerUiModel)object0).photo)) {
            return false;
        }
        if(!A.areEqual(this.selectedNo, ((StickerUiModel)object0).selectedNo)) {
            return false;
        }
        if(!A.areEqual(this.contentBounds, ((StickerUiModel)object0).contentBounds)) {
            return false;
        }
        if(!A.areEqual(this.onChangedContentBounds, ((StickerUiModel)object0).onChangedContentBounds)) {
            return false;
        }
        if(!A.areEqual(this.groupList, ((StickerUiModel)object0).groupList)) {
            return false;
        }
        if(!A.areEqual(this.selectStickerGroup, ((StickerUiModel)object0).selectStickerGroup)) {
            return false;
        }
        if(!A.areEqual(this.addSticker, ((StickerUiModel)object0).addSticker)) {
            return false;
        }
        if(!A.areEqual(this.onSelectStickerGroup, ((StickerUiModel)object0).onSelectStickerGroup)) {
            return false;
        }
        return A.areEqual(this.onClickRemoveAll, ((StickerUiModel)object0).onClickRemoveAll) ? A.areEqual(this.onFinish, ((StickerUiModel)object0).onFinish) : false;
    }

    public final l getAddSticker() {
        return this.addSticker;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public O.l getContentBounds() {
        return this.contentBounds;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public DecorationStatus getDecorationStatus(Decoration decoration0) {
        A.checkNotNullParameter(decoration0, "decoration");
        if(decoration0 instanceof Sticker) {
            Integer integer0 = this.getSelectedNo();
            if(integer0 != null && ((int)integer0) == ((Sticker)decoration0).getNo()) {
                return DecorationStatus.Selected;
            }
        }
        return decoration0 instanceof Sticker ? DecorationStatus.Enabled : DecorationStatus.Disabled;
    }

    public final List getFilter() {
        D8.l l0 = this.getPhoto().getDecorationList();
        List list0 = new ArrayList(i0.collectionSizeOrDefault(l0, 10));
        for(Object object0: l0) {
            list0.add(Boolean.valueOf(((Absolute)object0) instanceof Blur));
        }
        return list0;
    }

    public final e getGroupList() {
        return this.groupList;
    }

    public final e getItemList() {
        return this.itemList;
    }

    public final l getOnChangedContentBounds() {
        return this.onChangedContentBounds;
    }

    public final a getOnClickRemoveAll() {
        return this.onClickRemoveAll;
    }

    public final a getOnFinish() {
        return this.onFinish;
    }

    public final l getOnSelectStickerGroup() {
        return this.onSelectStickerGroup;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public KDPhoto getPhoto() {
        return this.photo;
    }

    public final StickerGroup getSelectStickerGroup() {
        return this.selectStickerGroup;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public Integer getSelectedNo() {
        return this.selectedNo;
    }

    @Override
    public int hashCode() {
        int v = this.photo.hashCode();
        return this.selectedNo == null ? this.onFinish.hashCode() + B.e.c(this.onClickRemoveAll, B.e.b(B.e.b((this.selectStickerGroup.hashCode() + (this.groupList.hashCode() + B.e.b((this.contentBounds.hashCode() + v * 961) * 0x1F, 0x1F, this.onChangedContentBounds)) * 0x1F) * 0x1F, 0x1F, this.addSticker), 0x1F, this.onSelectStickerGroup), 0x1F) : this.onFinish.hashCode() + B.e.c(this.onClickRemoveAll, B.e.b(B.e.b((this.selectStickerGroup.hashCode() + (this.groupList.hashCode() + B.e.b((this.contentBounds.hashCode() + (v * 0x1F + this.selectedNo.hashCode()) * 0x1F) * 0x1F, 0x1F, this.onChangedContentBounds)) * 0x1F) * 0x1F, 0x1F, this.addSticker), 0x1F, this.onSelectStickerGroup), 0x1F);
    }

    @Override
    public String toString() {
        return "StickerUiModel(photo=" + this.photo + ", selectedNo=" + this.selectedNo + ", contentBounds=" + this.contentBounds + ", onChangedContentBounds=" + this.onChangedContentBounds + ", groupList=" + this.groupList + ", selectStickerGroup=" + this.selectStickerGroup + ", addSticker=" + this.addSticker + ", onSelectStickerGroup=" + this.onSelectStickerGroup + ", onClickRemoveAll=" + this.onClickRemoveAll + ", onFinish=" + this.onFinish + ")";
    }
}

