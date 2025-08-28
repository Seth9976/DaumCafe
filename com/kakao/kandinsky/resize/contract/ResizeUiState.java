package com.kakao.kandinsky.resize.contract;

import D8.e;
import O.l;
import U7.a;
import androidx.compose.animation.j0;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.preview.PreviewUiState;
import com.kakao.kandinsky.resize.ResizeScreenType;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001A\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u00AF\u0001\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0004\u0012\b\b\u0002\u0010\b\u001A\u00020\u0007\u0012\u0014\b\u0002\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\r\u001A\u00020\f\u0012\b\b\u0002\u0010\u000F\u001A\u00020\u000E\u0012\u000E\b\u0002\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u000E0\u0010\u0012\u0014\b\u0002\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\n0\t\u0012\u000E\b\u0002\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\n0\u0013\u0012\u000E\b\u0002\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\n0\u0013\u0012\u000E\b\u0002\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\n0\u0013\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0010\u0010\u001B\u001A\u00020\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u0010\u0010\u001D\u001A\u00020\u0007H\u00C6\u0003\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u001C\u0010\u001F\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tH\u00C6\u0003\u00A2\u0006\u0004\b\u001F\u0010 J\u0010\u0010!\u001A\u00020\fH\u00C6\u0003\u00A2\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001A\u00020\u000EH\u00C6\u0003\u00A2\u0006\u0004\b#\u0010$J\u0016\u0010%\u001A\b\u0012\u0004\u0012\u00020\u000E0\u0010H\u00C6\u0003\u00A2\u0006\u0004\b%\u0010&J\u001C\u0010\'\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\n0\tH\u00C6\u0003\u00A2\u0006\u0004\b\'\u0010 J\u0016\u0010(\u001A\b\u0012\u0004\u0012\u00020\n0\u0013H\u00C6\u0003\u00A2\u0006\u0004\b(\u0010)J\u0016\u0010*\u001A\b\u0012\u0004\u0012\u00020\n0\u0013H\u00C6\u0003\u00A2\u0006\u0004\b*\u0010)J\u0016\u0010+\u001A\b\u0012\u0004\u0012\u00020\n0\u0013H\u00C6\u0003\u00A2\u0006\u0004\b+\u0010)J\u00B8\u0001\u0010,\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\b\b\u0002\u0010\b\u001A\u00020\u00072\u0014\b\u0002\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\r\u001A\u00020\f2\b\b\u0002\u0010\u000F\u001A\u00020\u000E2\u000E\b\u0002\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u000E0\u00102\u0014\b\u0002\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\n0\t2\u000E\b\u0002\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\n0\u00132\u000E\b\u0002\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\n0\u00132\u000E\b\u0002\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\n0\u0013H\u00C6\u0001\u00A2\u0006\u0004\b,\u0010-J\u0010\u0010/\u001A\u00020.H\u00D6\u0001\u00A2\u0006\u0004\b/\u00100J\u0010\u00101\u001A\u00020\u000EH\u00D6\u0001\u00A2\u0006\u0004\b1\u0010$J\u001A\u00104\u001A\u00020\f2\b\u00103\u001A\u0004\u0018\u000102H\u00D6\u0003\u00A2\u0006\u0004\b4\u00105J\u0010\u00106\u001A\u00020\u0004H\u00C2\u0003\u00A2\u0006\u0004\b6\u0010\u001CR\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u00107\u001A\u0004\b8\u0010\u001AR\u001A\u0010\u0005\u001A\u00020\u00048\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0005\u00109\u001A\u0004\b:\u0010\u001CR\u0014\u0010\u0006\u001A\u00020\u00048\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0006\u00109R\u001A\u0010\b\u001A\u00020\u00078\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\b\u0010;\u001A\u0004\b<\u0010\u001ER#\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t8\u0006\u00A2\u0006\f\n\u0004\b\u000B\u0010=\u001A\u0004\b>\u0010 R\u0017\u0010\r\u001A\u00020\f8\u0006\u00A2\u0006\f\n\u0004\b\r\u0010?\u001A\u0004\b\r\u0010\"R\u0017\u0010\u000F\u001A\u00020\u000E8\u0006\u00A2\u0006\f\n\u0004\b\u000F\u0010@\u001A\u0004\bA\u0010$R\u001D\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u000E0\u00108\u0006\u00A2\u0006\f\n\u0004\b\u0011\u0010B\u001A\u0004\bC\u0010&R#\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\n0\t8\u0006\u00A2\u0006\f\n\u0004\b\u0012\u0010=\u001A\u0004\bD\u0010 R\u001D\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\n0\u00138\u0006\u00A2\u0006\f\n\u0004\b\u0014\u0010E\u001A\u0004\bF\u0010)R\u001D\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\n0\u00138\u0006\u00A2\u0006\f\n\u0004\b\u0015\u0010E\u001A\u0004\bG\u0010)R\u001D\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\n0\u00138\u0006\u00A2\u0006\f\n\u0004\b\u0016\u0010E\u001A\u0004\bH\u0010)R\u0017\u0010I\u001A\u00020\f8\u0006\u00A2\u0006\f\n\u0004\bI\u0010?\u001A\u0004\bJ\u0010\"R\u001D\u0010L\u001A\u00020K8\u0006\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\f\n\u0004\bL\u0010M\u001A\u0004\bN\u0010OR\u0017\u0010P\u001A\u00020\u000E8\u0006\u00A2\u0006\f\n\u0004\bP\u0010@\u001A\u0004\bQ\u0010$\u0082\u0002\u000B\n\u0005\b\u00A1\u001E0\u0001\n\u0002\b!\u00A8\u0006R"}, d2 = {"Lcom/kakao/kandinsky/resize/contract/ResizeUiState;", "Lcom/kakao/kandinsky/preview/PreviewUiState;", "Lcom/kakao/kandinsky/resize/ResizeScreenType;", "screenType", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "photo", "savedPhoto", "LO/l;", "contentBounds", "Lkotlin/Function1;", "Lkotlin/L;", "updateContentBounds", "", "isSingleImage", "", "minSize", "LD8/e;", "fixedWidthList", "onChangeWidth", "Lkotlin/Function0;", "onClickOriginalSize", "onClickCustomInput", "onBackPressed", "<init>", "(Lcom/kakao/kandinsky/resize/ResizeScreenType;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;LO/l;LU7/l;ZILD8/e;LU7/l;LU7/a;LU7/a;LU7/a;)V", "component1", "()Lcom/kakao/kandinsky/resize/ResizeScreenType;", "component2", "()Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "component4", "()LO/l;", "component5", "()LU7/l;", "component6", "()Z", "component7", "()I", "component8", "()LD8/e;", "component9", "component10", "()LU7/a;", "component11", "component12", "copy", "(Lcom/kakao/kandinsky/resize/ResizeScreenType;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;LO/l;LU7/l;ZILD8/e;LU7/l;LU7/a;LU7/a;LU7/a;)Lcom/kakao/kandinsky/resize/contract/ResizeUiState;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "component3", "Lcom/kakao/kandinsky/resize/ResizeScreenType;", "getScreenType", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "getPhoto", "LO/l;", "getContentBounds", "LU7/l;", "getUpdateContentBounds", "Z", "I", "getMinSize", "LD8/e;", "getFixedWidthList", "getOnChangeWidth", "LU7/a;", "getOnClickOriginalSize", "getOnClickCustomInput", "getOnBackPressed", "changed", "getChanged", "Lg0/A;", "originalSize", "J", "getOriginalSize-YbymL2g", "()J", "modifiedWidth", "getModifiedWidth", "resize_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ResizeUiState extends PreviewUiState {
    public static final int $stable;
    private final boolean changed;
    private final l contentBounds;
    private final e fixedWidthList;
    private final boolean isSingleImage;
    private final int minSize;
    private final int modifiedWidth;
    private final a onBackPressed;
    private final U7.l onChangeWidth;
    private final a onClickCustomInput;
    private final a onClickOriginalSize;
    private final long originalSize;
    private final KDPhoto photo;
    private final KDPhoto savedPhoto;
    private final ResizeScreenType screenType;
    private final U7.l updateContentBounds;

    public ResizeUiState() {
        this(null, null, null, null, null, false, 0, null, null, null, null, null, 0xFFF, null);
    }

    public ResizeUiState(ResizeScreenType resizeScreenType0, KDPhoto kDPhoto0, KDPhoto kDPhoto1, l l0, U7.l l1, boolean z, int v, e e0, U7.l l2, a a0, a a1, a a2) {
        A.checkNotNullParameter(resizeScreenType0, "screenType");
        A.checkNotNullParameter(kDPhoto0, "photo");
        A.checkNotNullParameter(kDPhoto1, "savedPhoto");
        A.checkNotNullParameter(l0, "contentBounds");
        A.checkNotNullParameter(l1, "updateContentBounds");
        A.checkNotNullParameter(e0, "fixedWidthList");
        A.checkNotNullParameter(l2, "onChangeWidth");
        A.checkNotNullParameter(a0, "onClickOriginalSize");
        A.checkNotNullParameter(a1, "onClickCustomInput");
        A.checkNotNullParameter(a2, "onBackPressed");
        super();
        this.screenType = resizeScreenType0;
        this.photo = kDPhoto0;
        this.savedPhoto = kDPhoto1;
        this.contentBounds = l0;
        this.updateContentBounds = l1;
        this.isSingleImage = z;
        this.minSize = v;
        this.fixedWidthList = e0;
        this.onChangeWidth = l2;
        this.onClickOriginalSize = a0;
        this.onClickCustomInput = a1;
        this.onBackPressed = a2;
        this.changed = !A.areEqual(this.getPhoto(), kDPhoto1);
        this.originalSize = this.getPhoto().getCropIntSize-YbymL2g();
        this.modifiedWidth = this.getPhoto().getRequireWidth();
    }

    public ResizeUiState(ResizeScreenType resizeScreenType0, KDPhoto kDPhoto0, KDPhoto kDPhoto1, l l0, U7.l l1, boolean z, int v, e e0, U7.l l2, a a0, a a1, a a2, int v1, s s0) {
        ResizeScreenType resizeScreenType1 = (v1 & 1) == 0 ? resizeScreenType0 : ResizeScreenType.Default;
        KDPhoto kDPhoto2 = (v1 & 2) == 0 ? kDPhoto0 : KDPhoto.Companion.getEmpty();
        KDPhoto kDPhoto3 = (v1 & 4) == 0 ? kDPhoto1 : KDPhoto.Companion.getEmpty();
        l l3 = (v1 & 8) == 0 ? l0 : l.Companion.getZero();
        U7.l l4 = (v1 & 16) == 0 ? l1 : com.kakao.kandinsky.resize.contract.ResizeUiState.1.INSTANCE;
        e e1 = (v1 & 0x80) == 0 ? e0 : D8.a.persistentListOf();
        U7.l l5 = (v1 & 0x100) == 0 ? l2 : com.kakao.kandinsky.resize.contract.ResizeUiState.2.INSTANCE;
        a a3 = (v1 & 0x200) == 0 ? a0 : com.kakao.kandinsky.resize.contract.ResizeUiState.3.INSTANCE;
        a a4 = (v1 & 0x400) == 0 ? a1 : com.kakao.kandinsky.resize.contract.ResizeUiState.4.INSTANCE;
        a a5 = (v1 & 0x800) == 0 ? a2 : com.kakao.kandinsky.resize.contract.ResizeUiState.5.INSTANCE;
        this(resizeScreenType1, kDPhoto2, kDPhoto3, l3, l4, ((v1 & 0x20) == 0 ? z : false), ((v1 & 0x40) == 0 ? v : 0), e1, l5, a3, a4, a5);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO/l;", "it", "Lkotlin/L;", "invoke", "(LO/l;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.resize.contract.ResizeUiState.1 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.resize.contract.ResizeUiState.1 INSTANCE;

            static {
                com.kakao.kandinsky.resize.contract.ResizeUiState.1.INSTANCE = new com.kakao.kandinsky.resize.contract.ResizeUiState.1();
            }

            public com.kakao.kandinsky.resize.contract.ResizeUiState.1() {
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


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.resize.contract.ResizeUiState.2 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.resize.contract.ResizeUiState.2 INSTANCE;

            static {
                com.kakao.kandinsky.resize.contract.ResizeUiState.2.INSTANCE = new com.kakao.kandinsky.resize.contract.ResizeUiState.2();
            }

            public com.kakao.kandinsky.resize.contract.ResizeUiState.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).intValue());
                return L.INSTANCE;
            }

            public final void invoke(int v) {
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.resize.contract.ResizeUiState.3 extends Lambda implements a {
            public static final com.kakao.kandinsky.resize.contract.ResizeUiState.3 INSTANCE;

            static {
                com.kakao.kandinsky.resize.contract.ResizeUiState.3.INSTANCE = new com.kakao.kandinsky.resize.contract.ResizeUiState.3();
            }

            public com.kakao.kandinsky.resize.contract.ResizeUiState.3() {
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
        final class com.kakao.kandinsky.resize.contract.ResizeUiState.4 extends Lambda implements a {
            public static final com.kakao.kandinsky.resize.contract.ResizeUiState.4 INSTANCE;

            static {
                com.kakao.kandinsky.resize.contract.ResizeUiState.4.INSTANCE = new com.kakao.kandinsky.resize.contract.ResizeUiState.4();
            }

            public com.kakao.kandinsky.resize.contract.ResizeUiState.4() {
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
        final class com.kakao.kandinsky.resize.contract.ResizeUiState.5 extends Lambda implements a {
            public static final com.kakao.kandinsky.resize.contract.ResizeUiState.5 INSTANCE;

            static {
                com.kakao.kandinsky.resize.contract.ResizeUiState.5.INSTANCE = new com.kakao.kandinsky.resize.contract.ResizeUiState.5();
            }

            public com.kakao.kandinsky.resize.contract.ResizeUiState.5() {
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

    public final ResizeScreenType component1() {
        return this.screenType;
    }

    public final a component10() {
        return this.onClickOriginalSize;
    }

    public final a component11() {
        return this.onClickCustomInput;
    }

    public final a component12() {
        return this.onBackPressed;
    }

    public final KDPhoto component2() {
        return this.photo;
    }

    private final KDPhoto component3() {
        return this.savedPhoto;
    }

    public final l component4() {
        return this.contentBounds;
    }

    public final U7.l component5() {
        return this.updateContentBounds;
    }

    public final boolean component6() {
        return this.isSingleImage;
    }

    public final int component7() {
        return this.minSize;
    }

    public final e component8() {
        return this.fixedWidthList;
    }

    public final U7.l component9() {
        return this.onChangeWidth;
    }

    public final ResizeUiState copy(ResizeScreenType resizeScreenType0, KDPhoto kDPhoto0, KDPhoto kDPhoto1, l l0, U7.l l1, boolean z, int v, e e0, U7.l l2, a a0, a a1, a a2) {
        A.checkNotNullParameter(resizeScreenType0, "screenType");
        A.checkNotNullParameter(kDPhoto0, "photo");
        A.checkNotNullParameter(kDPhoto1, "savedPhoto");
        A.checkNotNullParameter(l0, "contentBounds");
        A.checkNotNullParameter(l1, "updateContentBounds");
        A.checkNotNullParameter(e0, "fixedWidthList");
        A.checkNotNullParameter(l2, "onChangeWidth");
        A.checkNotNullParameter(a0, "onClickOriginalSize");
        A.checkNotNullParameter(a1, "onClickCustomInput");
        A.checkNotNullParameter(a2, "onBackPressed");
        return new ResizeUiState(resizeScreenType0, kDPhoto0, kDPhoto1, l0, l1, z, v, e0, l2, a0, a1, a2);
    }

    public static ResizeUiState copy$default(ResizeUiState resizeUiState0, ResizeScreenType resizeScreenType0, KDPhoto kDPhoto0, KDPhoto kDPhoto1, l l0, U7.l l1, boolean z, int v, e e0, U7.l l2, a a0, a a1, a a2, int v1, Object object0) {
        ResizeScreenType resizeScreenType1 = (v1 & 1) == 0 ? resizeScreenType0 : resizeUiState0.screenType;
        KDPhoto kDPhoto2 = (v1 & 2) == 0 ? kDPhoto0 : resizeUiState0.photo;
        KDPhoto kDPhoto3 = (v1 & 4) == 0 ? kDPhoto1 : resizeUiState0.savedPhoto;
        l l3 = (v1 & 8) == 0 ? l0 : resizeUiState0.contentBounds;
        U7.l l4 = (v1 & 16) == 0 ? l1 : resizeUiState0.updateContentBounds;
        boolean z1 = (v1 & 0x20) == 0 ? z : resizeUiState0.isSingleImage;
        int v2 = (v1 & 0x40) == 0 ? v : resizeUiState0.minSize;
        e e1 = (v1 & 0x80) == 0 ? e0 : resizeUiState0.fixedWidthList;
        U7.l l5 = (v1 & 0x100) == 0 ? l2 : resizeUiState0.onChangeWidth;
        a a3 = (v1 & 0x200) == 0 ? a0 : resizeUiState0.onClickOriginalSize;
        a a4 = (v1 & 0x400) == 0 ? a1 : resizeUiState0.onClickCustomInput;
        return (v1 & 0x800) == 0 ? resizeUiState0.copy(resizeScreenType1, kDPhoto2, kDPhoto3, l3, l4, z1, v2, e1, l5, a3, a4, a2) : resizeUiState0.copy(resizeScreenType1, kDPhoto2, kDPhoto3, l3, l4, z1, v2, e1, l5, a3, a4, resizeUiState0.onBackPressed);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ResizeUiState)) {
            return false;
        }
        if(this.screenType != ((ResizeUiState)object0).screenType) {
            return false;
        }
        if(!A.areEqual(this.photo, ((ResizeUiState)object0).photo)) {
            return false;
        }
        if(!A.areEqual(this.savedPhoto, ((ResizeUiState)object0).savedPhoto)) {
            return false;
        }
        if(!A.areEqual(this.contentBounds, ((ResizeUiState)object0).contentBounds)) {
            return false;
        }
        if(!A.areEqual(this.updateContentBounds, ((ResizeUiState)object0).updateContentBounds)) {
            return false;
        }
        if(this.isSingleImage != ((ResizeUiState)object0).isSingleImage) {
            return false;
        }
        if(this.minSize != ((ResizeUiState)object0).minSize) {
            return false;
        }
        if(!A.areEqual(this.fixedWidthList, ((ResizeUiState)object0).fixedWidthList)) {
            return false;
        }
        if(!A.areEqual(this.onChangeWidth, ((ResizeUiState)object0).onChangeWidth)) {
            return false;
        }
        if(!A.areEqual(this.onClickOriginalSize, ((ResizeUiState)object0).onClickOriginalSize)) {
            return false;
        }
        return A.areEqual(this.onClickCustomInput, ((ResizeUiState)object0).onClickCustomInput) ? A.areEqual(this.onBackPressed, ((ResizeUiState)object0).onBackPressed) : false;
    }

    public final boolean getChanged() {
        return this.changed;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public l getContentBounds() {
        return this.contentBounds;
    }

    public final e getFixedWidthList() {
        return this.fixedWidthList;
    }

    public final int getMinSize() {
        return this.minSize;
    }

    public final int getModifiedWidth() {
        return this.modifiedWidth;
    }

    public final a getOnBackPressed() {
        return this.onBackPressed;
    }

    public final U7.l getOnChangeWidth() {
        return this.onChangeWidth;
    }

    public final a getOnClickCustomInput() {
        return this.onClickCustomInput;
    }

    public final a getOnClickOriginalSize() {
        return this.onClickOriginalSize;
    }

    public final long getOriginalSize-YbymL2g() {
        return this.originalSize;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public KDPhoto getPhoto() {
        return this.photo;
    }

    public final ResizeScreenType getScreenType() {
        return this.screenType;
    }

    public final U7.l getUpdateContentBounds() {
        return this.updateContentBounds;
    }

    @Override
    public int hashCode() {
        return this.onBackPressed.hashCode() + B.e.c(this.onClickCustomInput, B.e.c(this.onClickOriginalSize, B.e.b((this.fixedWidthList.hashCode() + j0.c(this.minSize, j0.f(B.e.b((this.contentBounds.hashCode() + (this.savedPhoto.hashCode() + (this.photo.hashCode() + this.screenType.hashCode() * 0x1F) * 0x1F) * 0x1F) * 0x1F, 0x1F, this.updateContentBounds), 0x1F, this.isSingleImage), 0x1F)) * 0x1F, 0x1F, this.onChangeWidth), 0x1F), 0x1F);
    }

    public final boolean isSingleImage() {
        return this.isSingleImage;
    }

    @Override
    public String toString() {
        return "ResizeUiState(screenType=" + this.screenType + ", photo=" + this.photo + ", savedPhoto=" + this.savedPhoto + ", contentBounds=" + this.contentBounds + ", updateContentBounds=" + this.updateContentBounds + ", isSingleImage=" + this.isSingleImage + ", minSize=" + this.minSize + ", fixedWidthList=" + this.fixedWidthList + ", onChangeWidth=" + this.onChangeWidth + ", onClickOriginalSize=" + this.onClickOriginalSize + ", onClickCustomInput=" + this.onClickCustomInput + ", onBackPressed=" + this.onBackPressed + ")";
    }
}

