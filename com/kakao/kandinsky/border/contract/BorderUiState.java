package com.kakao.kandinsky.border.contract;

import D8.e;
import D8.l;
import U7.a;
import androidx.compose.animation.j0;
import com.kakao.kandinsky.border.R.drawable;
import com.kakao.kandinsky.core.kdphoto.Border;
import com.kakao.kandinsky.core.kdphoto.Decoration;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.decoration.DecorationStatus;
import com.kakao.kandinsky.preview.PreviewUiState;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u0000 A2\u00020\u0001:\u0001AB{\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0005\u0012\u0014\b\u0002\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000B\u001A\u00020\n\u0012\u000E\b\u0002\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0014\b\u0002\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000E\b\u0002\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\b0\u0010\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001A\u00020\u0002H\u00C2\u0003\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001A\u00020\u00182\u0006\u0010\u0017\u001A\u00020\u0016H\u0016\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0010\u0010\u001B\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u001B\u0010\u0015J\u0010\u0010\u001C\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u001C\u0010\u001E\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007H\u00C6\u0003\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0010\u0010 \u001A\u00020\nH\u00C6\u0003\u00A2\u0006\u0004\b \u0010!J\u0016\u0010\"\u001A\b\u0012\u0004\u0012\u00020\r0\fH\u00C6\u0003\u00A2\u0006\u0004\b\"\u0010#J\u001C\u0010$\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0007H\u00C6\u0003\u00A2\u0006\u0004\b$\u0010\u001FJ\u0016\u0010%\u001A\b\u0012\u0004\u0012\u00020\b0\u0010H\u00C6\u0003\u00A2\u0006\u0004\b%\u0010&J\u0084\u0001\u0010\'\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0004\u001A\u00020\u00022\b\b\u0002\u0010\u0006\u001A\u00020\u00052\u0014\b\u0002\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000B\u001A\u00020\n2\u000E\b\u0002\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\r0\f2\u0014\b\u0002\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u00072\u000E\b\u0002\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\b0\u0010H\u00C6\u0001\u00A2\u0006\u0004\b\'\u0010(J\u0010\u0010*\u001A\u00020)H\u00D6\u0001\u00A2\u0006\u0004\b*\u0010+J\u0010\u0010-\u001A\u00020,H\u00D6\u0001\u00A2\u0006\u0004\b-\u0010.J\u001A\u00101\u001A\u00020\n2\b\u00100\u001A\u0004\u0018\u00010/H\u00D6\u0003\u00A2\u0006\u0004\b1\u00102R\u001A\u0010\u0003\u001A\u00020\u00028\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0003\u00103\u001A\u0004\b4\u0010\u0015R\u0014\u0010\u0004\u001A\u00020\u00028\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0004\u00103R\u001A\u0010\u0006\u001A\u00020\u00058\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0006\u00105\u001A\u0004\b6\u0010\u001DR#\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00078\u0006\u00A2\u0006\f\n\u0004\b\t\u00107\u001A\u0004\b8\u0010\u001FR\u0017\u0010\u000B\u001A\u00020\n8\u0006\u00A2\u0006\f\n\u0004\b\u000B\u00109\u001A\u0004\b\u000B\u0010!R\u001D\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\r0\f8\u0006\u00A2\u0006\f\n\u0004\b\u000E\u0010:\u001A\u0004\b;\u0010#R#\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u00078\u0006\u00A2\u0006\f\n\u0004\b\u000F\u00107\u001A\u0004\b<\u0010\u001FR\u001D\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\b0\u00108\u0006\u00A2\u0006\f\n\u0004\b\u0011\u0010=\u001A\u0004\b>\u0010&R\u0017\u0010?\u001A\u00020\n8\u0006\u00A2\u0006\f\n\u0004\b?\u00109\u001A\u0004\b@\u0010!\u00A8\u0006B"}, d2 = {"Lcom/kakao/kandinsky/border/contract/BorderUiState;", "Lcom/kakao/kandinsky/preview/PreviewUiState;", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "photo", "savedPhoto", "LO/l;", "contentBounds", "Lkotlin/Function1;", "Lkotlin/L;", "onChangedContentBounds", "", "isSingleImage", "LD8/e;", "Lcom/kakao/kandinsky/core/kdphoto/Border;", "borderList", "onSelectBorder", "Lkotlin/Function0;", "onClickCancel", "<init>", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;LO/l;LU7/l;ZLD8/e;LU7/l;LU7/a;)V", "component2", "()Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "Lcom/kakao/kandinsky/core/kdphoto/Decoration;", "decoration", "Lcom/kakao/kandinsky/decoration/DecorationStatus;", "getDecorationStatus", "(Lcom/kakao/kandinsky/core/kdphoto/Decoration;)Lcom/kakao/kandinsky/decoration/DecorationStatus;", "component1", "component3", "()LO/l;", "component4", "()LU7/l;", "component5", "()Z", "component6", "()LD8/e;", "component7", "component8", "()LU7/a;", "copy", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;LO/l;LU7/l;ZLD8/e;LU7/l;LU7/a;)Lcom/kakao/kandinsky/border/contract/BorderUiState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "getPhoto", "LO/l;", "getContentBounds", "LU7/l;", "getOnChangedContentBounds", "Z", "LD8/e;", "getBorderList", "getOnSelectBorder", "LU7/a;", "getOnClickCancel", "changed", "getChanged", "Companion", "border_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class BorderUiState extends PreviewUiState {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001A\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/kandinsky/border/contract/BorderUiState$Companion;", "", "<init>", "()V", "LD8/l;", "Lcom/kakao/kandinsky/core/kdphoto/Border;", "BORDER_LIST", "LD8/l;", "border_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final int $stable;
    private static final l BORDER_LIST;
    public static final Companion Companion;
    private final e borderList;
    private final boolean changed;
    private final O.l contentBounds;
    private final boolean isSingleImage;
    private final U7.l onChangedContentBounds;
    private final a onClickCancel;
    private final U7.l onSelectBorder;
    private final KDPhoto photo;
    private final KDPhoto savedPhoto;

    static {
        BorderUiState.Companion = new Companion(null);
        BorderUiState.BORDER_LIST = D8.a.persistentListOf(new Border[]{new Border(1, drawable.frame1_t_l, drawable.frame1_t, drawable.frame1_t_r, drawable.frame1_l, drawable.frame1_r, drawable.frame1_b_l, drawable.frame1_b, drawable.frame1_b_r), new Border(2, drawable.frame2_t_l, drawable.frame2_t, drawable.frame2_t_r, drawable.frame2_l, drawable.frame2_r, drawable.frame2_b_l, drawable.frame2_b, drawable.frame2_b_r), new Border(3, drawable.frame3_t_l, drawable.frame3_t, drawable.frame3_t_r, drawable.frame3_l, drawable.frame3_r, drawable.frame3_b_l, drawable.frame3_b, drawable.frame3_b_r), new Border(4, drawable.frame4_t_l, drawable.frame4_t, drawable.frame4_t_r, drawable.frame4_l, drawable.frame4_r, drawable.frame4_b_l, drawable.frame4_b, drawable.frame4_b_r), new Border(5, drawable.frame5_t_l, drawable.frame5_t, drawable.frame5_t_r, drawable.frame5_l, drawable.frame5_r, drawable.frame5_b_l, drawable.frame5_b, drawable.frame5_b_r), new Border(6, drawable.frame6_t_l, drawable.frame6_t, drawable.frame6_t_r, drawable.frame6_l, drawable.frame6_r, drawable.frame6_b_l, drawable.frame6_b, drawable.frame6_b_r), new Border(7, drawable.frame7_t_l, drawable.frame7_t, drawable.frame7_t_r, drawable.frame7_l, drawable.frame7_r, drawable.frame7_b_l, drawable.frame7_b, drawable.frame7_b_r), new Border(8, drawable.frame8_t_l, drawable.frame8_t, drawable.frame8_t_r, drawable.frame8_l, drawable.frame8_r, drawable.frame8_b_l, drawable.frame8_b, drawable.frame8_b_r)});
    }

    public BorderUiState() {
        this(null, null, null, null, false, null, null, null, 0xFF, null);
    }

    public BorderUiState(KDPhoto kDPhoto0, KDPhoto kDPhoto1, O.l l0, U7.l l1, boolean z, e e0, U7.l l2, a a0) {
        A.checkNotNullParameter(kDPhoto0, "photo");
        A.checkNotNullParameter(kDPhoto1, "savedPhoto");
        A.checkNotNullParameter(l0, "contentBounds");
        A.checkNotNullParameter(l1, "onChangedContentBounds");
        A.checkNotNullParameter(e0, "borderList");
        A.checkNotNullParameter(l2, "onSelectBorder");
        A.checkNotNullParameter(a0, "onClickCancel");
        super();
        this.photo = kDPhoto0;
        this.savedPhoto = kDPhoto1;
        this.contentBounds = l0;
        this.onChangedContentBounds = l1;
        this.isSingleImage = z;
        this.borderList = e0;
        this.onSelectBorder = l2;
        this.onClickCancel = a0;
        this.changed = !A.areEqual(this.getPhoto(), kDPhoto1);
    }

    public BorderUiState(KDPhoto kDPhoto0, KDPhoto kDPhoto1, O.l l0, U7.l l1, boolean z, e e0, U7.l l2, a a0, int v, s s0) {
        KDPhoto kDPhoto2 = (v & 1) == 0 ? kDPhoto0 : KDPhoto.Companion.getEmpty();
        KDPhoto kDPhoto3 = (v & 2) == 0 ? kDPhoto1 : KDPhoto.Companion.getEmpty();
        O.l l3 = (v & 4) == 0 ? l0 : O.l.Companion.getZero();
        U7.l l4 = (v & 8) == 0 ? l1 : com.kakao.kandinsky.border.contract.BorderUiState.1.INSTANCE;
        e e1 = (v & 0x20) == 0 ? e0 : BorderUiState.BORDER_LIST;
        U7.l l5 = (v & 0x40) == 0 ? l2 : com.kakao.kandinsky.border.contract.BorderUiState.2.INSTANCE;
        a a1 = (v & 0x80) == 0 ? a0 : com.kakao.kandinsky.border.contract.BorderUiState.3.INSTANCE;
        this(kDPhoto2, kDPhoto3, l3, l4, ((v & 16) == 0 ? z : true), e1, l5, a1);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO/l;", "it", "Lkotlin/L;", "invoke", "(LO/l;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.border.contract.BorderUiState.1 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.border.contract.BorderUiState.1 INSTANCE;

            static {
                com.kakao.kandinsky.border.contract.BorderUiState.1.INSTANCE = new com.kakao.kandinsky.border.contract.BorderUiState.1();
            }

            public com.kakao.kandinsky.border.contract.BorderUiState.1() {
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


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Border;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/kandinsky/core/kdphoto/Border;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.border.contract.BorderUiState.2 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.border.contract.BorderUiState.2 INSTANCE;

            static {
                com.kakao.kandinsky.border.contract.BorderUiState.2.INSTANCE = new com.kakao.kandinsky.border.contract.BorderUiState.2();
            }

            public com.kakao.kandinsky.border.contract.BorderUiState.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Border)object0));
                return L.INSTANCE;
            }

            public final void invoke(Border border0) {
                A.checkNotNullParameter(border0, "it");
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.border.contract.BorderUiState.3 extends Lambda implements a {
            public static final com.kakao.kandinsky.border.contract.BorderUiState.3 INSTANCE;

            static {
                com.kakao.kandinsky.border.contract.BorderUiState.3.INSTANCE = new com.kakao.kandinsky.border.contract.BorderUiState.3();
            }

            public com.kakao.kandinsky.border.contract.BorderUiState.3() {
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

    private final KDPhoto component2() {
        return this.savedPhoto;
    }

    public final O.l component3() {
        return this.contentBounds;
    }

    public final U7.l component4() {
        return this.onChangedContentBounds;
    }

    public final boolean component5() {
        return this.isSingleImage;
    }

    public final e component6() {
        return this.borderList;
    }

    public final U7.l component7() {
        return this.onSelectBorder;
    }

    public final a component8() {
        return this.onClickCancel;
    }

    public final BorderUiState copy(KDPhoto kDPhoto0, KDPhoto kDPhoto1, O.l l0, U7.l l1, boolean z, e e0, U7.l l2, a a0) {
        A.checkNotNullParameter(kDPhoto0, "photo");
        A.checkNotNullParameter(kDPhoto1, "savedPhoto");
        A.checkNotNullParameter(l0, "contentBounds");
        A.checkNotNullParameter(l1, "onChangedContentBounds");
        A.checkNotNullParameter(e0, "borderList");
        A.checkNotNullParameter(l2, "onSelectBorder");
        A.checkNotNullParameter(a0, "onClickCancel");
        return new BorderUiState(kDPhoto0, kDPhoto1, l0, l1, z, e0, l2, a0);
    }

    public static BorderUiState copy$default(BorderUiState borderUiState0, KDPhoto kDPhoto0, KDPhoto kDPhoto1, O.l l0, U7.l l1, boolean z, e e0, U7.l l2, a a0, int v, Object object0) {
        KDPhoto kDPhoto2 = (v & 1) == 0 ? kDPhoto0 : borderUiState0.photo;
        KDPhoto kDPhoto3 = (v & 2) == 0 ? kDPhoto1 : borderUiState0.savedPhoto;
        O.l l3 = (v & 4) == 0 ? l0 : borderUiState0.contentBounds;
        U7.l l4 = (v & 8) == 0 ? l1 : borderUiState0.onChangedContentBounds;
        boolean z1 = (v & 16) == 0 ? z : borderUiState0.isSingleImage;
        e e1 = (v & 0x20) == 0 ? e0 : borderUiState0.borderList;
        U7.l l5 = (v & 0x40) == 0 ? l2 : borderUiState0.onSelectBorder;
        return (v & 0x80) == 0 ? borderUiState0.copy(kDPhoto2, kDPhoto3, l3, l4, z1, e1, l5, a0) : borderUiState0.copy(kDPhoto2, kDPhoto3, l3, l4, z1, e1, l5, borderUiState0.onClickCancel);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof BorderUiState)) {
            return false;
        }
        if(!A.areEqual(this.photo, ((BorderUiState)object0).photo)) {
            return false;
        }
        if(!A.areEqual(this.savedPhoto, ((BorderUiState)object0).savedPhoto)) {
            return false;
        }
        if(!A.areEqual(this.contentBounds, ((BorderUiState)object0).contentBounds)) {
            return false;
        }
        if(!A.areEqual(this.onChangedContentBounds, ((BorderUiState)object0).onChangedContentBounds)) {
            return false;
        }
        if(this.isSingleImage != ((BorderUiState)object0).isSingleImage) {
            return false;
        }
        if(!A.areEqual(this.borderList, ((BorderUiState)object0).borderList)) {
            return false;
        }
        return A.areEqual(this.onSelectBorder, ((BorderUiState)object0).onSelectBorder) ? A.areEqual(this.onClickCancel, ((BorderUiState)object0).onClickCancel) : false;
    }

    public final e getBorderList() {
        return this.borderList;
    }

    public final boolean getChanged() {
        return this.changed;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public O.l getContentBounds() {
        return this.contentBounds;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public DecorationStatus getDecorationStatus(Decoration decoration0) {
        A.checkNotNullParameter(decoration0, "decoration");
        return decoration0 instanceof Border ? DecorationStatus.Enabled : DecorationStatus.Disabled;
    }

    public final U7.l getOnChangedContentBounds() {
        return this.onChangedContentBounds;
    }

    public final a getOnClickCancel() {
        return this.onClickCancel;
    }

    public final U7.l getOnSelectBorder() {
        return this.onSelectBorder;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public KDPhoto getPhoto() {
        return this.photo;
    }

    @Override
    public int hashCode() {
        return this.onClickCancel.hashCode() + B.e.b((this.borderList.hashCode() + j0.f(B.e.b((this.contentBounds.hashCode() + (this.savedPhoto.hashCode() + this.photo.hashCode() * 0x1F) * 0x1F) * 0x1F, 0x1F, this.onChangedContentBounds), 0x1F, this.isSingleImage)) * 0x1F, 0x1F, this.onSelectBorder);
    }

    public final boolean isSingleImage() {
        return this.isSingleImage;
    }

    @Override
    public String toString() {
        return "BorderUiState(photo=" + this.photo + ", savedPhoto=" + this.savedPhoto + ", contentBounds=" + this.contentBounds + ", onChangedContentBounds=" + this.onChangedContentBounds + ", isSingleImage=" + this.isSingleImage + ", borderList=" + this.borderList + ", onSelectBorder=" + this.onSelectBorder + ", onClickCancel=" + this.onClickCancel + ")";
    }
}

