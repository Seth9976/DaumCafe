package com.kakao.kandinsky.text.contract;

import B.e;
import U7.a;
import U7.l;
import androidx.compose.animation.j0;
import com.kakao.kandinsky.core.kdphoto.Decoration.Absolute;
import com.kakao.kandinsky.core.kdphoto.Decoration;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.core.kdphoto.Text;
import com.kakao.kandinsky.core.kdphoto.TextData;
import com.kakao.kandinsky.decoration.DecorationStatus;
import com.kakao.kandinsky.preview.PreviewUiState;
import java.util.Iterator;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u001B\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u00CF\u0001\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0002\u0012\b\b\u0002\u0010\b\u001A\u00020\u0007\u0012\u0014\b\u0002\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t\u0012\u000E\b\u0002\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\r0\f\u0012\b\b\u0002\u0010\u0010\u001A\u00020\u000F\u0012\u0014\b\u0002\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\t\u0012\u000E\b\u0002\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\n0\u0013\u0012\u0016\b\u0002\u0010\u0016\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\n0\t\u0012\u000E\b\u0002\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\n0\u0013\u0012\u000E\b\u0002\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\n0\u0013\u0012\u000E\b\u0002\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\n0\u0013\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0017\u0010\u001F\u001A\u00020\u001E2\u0006\u0010\u001D\u001A\u00020\u001CH\u0016\u00A2\u0006\u0004\b\u001F\u0010 J\u0010\u0010!\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003\u00A2\u0006\u0004\b#\u0010$J\u0010\u0010%\u001A\u00020\u0007H\u00C6\u0003\u00A2\u0006\u0004\b%\u0010&J\u001C\u0010\'\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tH\u00C6\u0003\u00A2\u0006\u0004\b\'\u0010(J\u0016\u0010)\u001A\b\u0012\u0004\u0012\u00020\r0\fH\u00C6\u0003\u00A2\u0006\u0004\b)\u0010*J\u0010\u0010+\u001A\u00020\u000FH\u00C6\u0003\u00A2\u0006\u0004\b+\u0010,J\u001C\u0010-\u001A\u000E\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\tH\u00C6\u0003\u00A2\u0006\u0004\b-\u0010(J\u0016\u0010.\u001A\b\u0012\u0004\u0012\u00020\n0\u0013H\u00C6\u0003\u00A2\u0006\u0004\b.\u0010/J\u001E\u00100\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\n0\tH\u00C6\u0003\u00A2\u0006\u0004\b0\u0010(J\u0016\u00101\u001A\b\u0012\u0004\u0012\u00020\n0\u0013H\u00C6\u0003\u00A2\u0006\u0004\b1\u0010/J\u0016\u00102\u001A\b\u0012\u0004\u0012\u00020\n0\u0013H\u00C6\u0003\u00A2\u0006\u0004\b2\u0010/J\u0016\u00103\u001A\b\u0012\u0004\u0012\u00020\n0\u0013H\u00C6\u0003\u00A2\u0006\u0004\b3\u0010/J\u00D8\u0001\u00104\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00022\b\b\u0002\u0010\b\u001A\u00020\u00072\u0014\b\u0002\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t2\u000E\b\u0002\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0010\u001A\u00020\u000F2\u0014\b\u0002\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\t2\u000E\b\u0002\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\n0\u00132\u0016\b\u0002\u0010\u0016\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\n0\t2\u000E\b\u0002\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\n0\u00132\u000E\b\u0002\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\n0\u00132\u000E\b\u0002\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\n0\u0013H\u00C6\u0001\u00A2\u0006\u0004\b4\u00105J\u0010\u00107\u001A\u000206H\u00D6\u0001\u00A2\u0006\u0004\b7\u00108J\u0010\u00109\u001A\u00020\u0004H\u00D6\u0001\u00A2\u0006\u0004\b9\u0010:J\u001A\u0010=\u001A\u00020\u00112\b\u0010<\u001A\u0004\u0018\u00010;H\u00D6\u0003\u00A2\u0006\u0004\b=\u0010>J\u0010\u0010?\u001A\u00020\u0002H\u00C2\u0003\u00A2\u0006\u0004\b?\u0010\"R\u001A\u0010\u0003\u001A\u00020\u00028\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0003\u0010@\u001A\u0004\bA\u0010\"R\u001C\u0010\u0005\u001A\u0004\u0018\u00010\u00048\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0005\u0010B\u001A\u0004\bC\u0010$R\u0014\u0010\u0006\u001A\u00020\u00028\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0006\u0010@R\u001A\u0010\b\u001A\u00020\u00078\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\b\u0010D\u001A\u0004\bE\u0010&R#\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t8\u0006\u00A2\u0006\f\n\u0004\b\u000B\u0010F\u001A\u0004\bG\u0010(R\u001D\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\r0\f8\u0006\u00A2\u0006\f\n\u0004\b\u000E\u0010H\u001A\u0004\bI\u0010*R\u0017\u0010\u0010\u001A\u00020\u000F8\u0006\u00A2\u0006\f\n\u0004\b\u0010\u0010J\u001A\u0004\bK\u0010,R#\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\t8\u0006\u00A2\u0006\f\n\u0004\b\u0012\u0010F\u001A\u0004\bL\u0010(R\u001D\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\n0\u00138\u0006\u00A2\u0006\f\n\u0004\b\u0014\u0010M\u001A\u0004\bN\u0010/R%\u0010\u0016\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\n0\t8\u0006\u00A2\u0006\f\n\u0004\b\u0016\u0010F\u001A\u0004\bO\u0010(R\u001D\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\n0\u00138\u0006\u00A2\u0006\f\n\u0004\b\u0017\u0010M\u001A\u0004\bP\u0010/R\u001D\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\n0\u00138\u0006\u00A2\u0006\f\n\u0004\b\u0018\u0010M\u001A\u0004\bQ\u0010/R\u001D\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\n0\u00138\u0006\u00A2\u0006\f\n\u0004\b\u0019\u0010M\u001A\u0004\bR\u0010/R\u0017\u0010S\u001A\u00020\u00118\u0006\u00A2\u0006\f\n\u0004\bS\u0010T\u001A\u0004\bU\u0010VR\u0019\u0010X\u001A\u0004\u0018\u00010W8\u0006\u00A2\u0006\f\n\u0004\bX\u0010Y\u001A\u0004\bZ\u0010[\u00A8\u0006\\"}, d2 = {"Lcom/kakao/kandinsky/text/contract/TextUiState;", "Lcom/kakao/kandinsky/preview/PreviewUiState;", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "photo", "", "selectedNo", "savedPhoto", "LO/l;", "contentBounds", "Lkotlin/Function1;", "Lkotlin/L;", "onChangedContentBounds", "", "Lcom/kakao/kandinsky/textedit/contract/FontData;", "fonts", "Lcom/kakao/kandinsky/text/contract/TextMode;", "textMode", "", "changeModeToInput", "Lkotlin/Function0;", "changeModeToControl", "Lcom/kakao/kandinsky/core/kdphoto/TextData;", "updateTextData", "removeAllDeco", "onClickCancel", "onClickConfirm", "<init>", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;Ljava/lang/Integer;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;LO/l;LU7/l;Ljava/util/List;Lcom/kakao/kandinsky/text/contract/TextMode;LU7/l;LU7/a;LU7/l;LU7/a;LU7/a;LU7/a;)V", "Lcom/kakao/kandinsky/core/kdphoto/Decoration;", "decoration", "Lcom/kakao/kandinsky/decoration/DecorationStatus;", "getDecorationStatus", "(Lcom/kakao/kandinsky/core/kdphoto/Decoration;)Lcom/kakao/kandinsky/decoration/DecorationStatus;", "component1", "()Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "component2", "()Ljava/lang/Integer;", "component4", "()LO/l;", "component5", "()LU7/l;", "component6", "()Ljava/util/List;", "component7", "()Lcom/kakao/kandinsky/text/contract/TextMode;", "component8", "component9", "()LU7/a;", "component10", "component11", "component12", "component13", "copy", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;Ljava/lang/Integer;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;LO/l;LU7/l;Ljava/util/List;Lcom/kakao/kandinsky/text/contract/TextMode;LU7/l;LU7/a;LU7/l;LU7/a;LU7/a;LU7/a;)Lcom/kakao/kandinsky/text/contract/TextUiState;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "component3", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "getPhoto", "Ljava/lang/Integer;", "getSelectedNo", "LO/l;", "getContentBounds", "LU7/l;", "getOnChangedContentBounds", "Ljava/util/List;", "getFonts", "Lcom/kakao/kandinsky/text/contract/TextMode;", "getTextMode", "getChangeModeToInput", "LU7/a;", "getChangeModeToControl", "getUpdateTextData", "getRemoveAllDeco", "getOnClickCancel", "getOnClickConfirm", "changed", "Z", "getChanged", "()Z", "Lcom/kakao/kandinsky/core/kdphoto/Text;", "selectedText", "Lcom/kakao/kandinsky/core/kdphoto/Text;", "getSelectedText", "()Lcom/kakao/kandinsky/core/kdphoto/Text;", "text_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TextUiState extends PreviewUiState {
    public static final int $stable = 8;
    private final a changeModeToControl;
    private final l changeModeToInput;
    private final boolean changed;
    private final O.l contentBounds;
    private final List fonts;
    private final l onChangedContentBounds;
    private final a onClickCancel;
    private final a onClickConfirm;
    private final KDPhoto photo;
    private final a removeAllDeco;
    private final KDPhoto savedPhoto;
    private final Integer selectedNo;
    private final Text selectedText;
    private final TextMode textMode;
    private final l updateTextData;

    public TextUiState() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFF, null);
    }

    public TextUiState(KDPhoto kDPhoto0, Integer integer0, KDPhoto kDPhoto1, O.l l0, l l1, List list0, TextMode textMode0, l l2, a a0, l l3, a a1, a a2, a a3) {
        A.checkNotNullParameter(kDPhoto0, "photo");
        Object object0;
        Text text0;
        A.checkNotNullParameter(kDPhoto1, "savedPhoto");
        A.checkNotNullParameter(l0, "contentBounds");
        A.checkNotNullParameter(l1, "onChangedContentBounds");
        A.checkNotNullParameter(list0, "fonts");
        A.checkNotNullParameter(textMode0, "textMode");
        A.checkNotNullParameter(l2, "changeModeToInput");
        A.checkNotNullParameter(a0, "changeModeToControl");
        A.checkNotNullParameter(l3, "updateTextData");
        A.checkNotNullParameter(a1, "removeAllDeco");
        A.checkNotNullParameter(a2, "onClickCancel");
        A.checkNotNullParameter(a3, "onClickConfirm");
        super();
        this.photo = kDPhoto0;
        this.selectedNo = integer0;
        this.savedPhoto = kDPhoto1;
        this.contentBounds = l0;
        this.onChangedContentBounds = l1;
        this.fonts = list0;
        this.textMode = textMode0;
        this.changeModeToInput = l2;
        this.changeModeToControl = a0;
        this.updateTextData = l3;
        this.removeAllDeco = a1;
        this.onClickCancel = a2;
        this.onClickConfirm = a3;
        this.changed = !A.areEqual(this.getPhoto(), kDPhoto1) || this.getSelectedNo() != null;
        Iterator iterator0 = this.getPhoto().getDecorationList().iterator();
        do {
            text0 = null;
            if(!iterator0.hasNext()) {
                goto label_34;
            }
            object0 = iterator0.next();
            Integer integer1 = this.getSelectedNo();
        }
        while(integer1 == null || ((Absolute)object0).getNo() != ((int)integer1));
        goto label_35;
    label_34:
        object0 = null;
    label_35:
        if(object0 instanceof Text) {
            text0 = (Text)object0;
        }
        this.selectedText = text0;
    }

    public TextUiState(KDPhoto kDPhoto0, Integer integer0, KDPhoto kDPhoto1, O.l l0, l l1, List list0, TextMode textMode0, l l2, a a0, l l3, a a1, a a2, a a3, int v, s s0) {
        KDPhoto kDPhoto2 = (v & 1) == 0 ? kDPhoto0 : KDPhoto.Companion.getEmpty();
        KDPhoto kDPhoto3 = (v & 4) == 0 ? kDPhoto1 : KDPhoto.Companion.getEmpty();
        O.l l4 = (v & 8) == 0 ? l0 : O.l.Companion.getZero();
        l l5 = (v & 16) == 0 ? l1 : com.kakao.kandinsky.text.contract.TextUiState.1.INSTANCE;
        List list1 = (v & 0x20) == 0 ? list0 : h0.emptyList();
        TextMode textMode1 = (v & 0x40) == 0 ? textMode0 : Control.INSTANCE;
        l l6 = (v & 0x80) == 0 ? l2 : com.kakao.kandinsky.text.contract.TextUiState.2.INSTANCE;
        a a4 = (v & 0x100) == 0 ? a0 : com.kakao.kandinsky.text.contract.TextUiState.3.INSTANCE;
        l l7 = (v & 0x200) == 0 ? l3 : com.kakao.kandinsky.text.contract.TextUiState.4.INSTANCE;
        a a5 = (v & 0x400) == 0 ? a1 : com.kakao.kandinsky.text.contract.TextUiState.5.INSTANCE;
        a a6 = (v & 0x800) == 0 ? a2 : com.kakao.kandinsky.text.contract.TextUiState.6.INSTANCE;
        a a7 = (v & 0x1000) == 0 ? a3 : com.kakao.kandinsky.text.contract.TextUiState.7.INSTANCE;
        this(kDPhoto2, ((v & 2) == 0 ? integer0 : null), kDPhoto3, l4, l5, list1, textMode1, l6, a4, l7, a5, a6, a7);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO/l;", "it", "Lkotlin/L;", "invoke", "(LO/l;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.text.contract.TextUiState.1 extends Lambda implements l {
            public static final com.kakao.kandinsky.text.contract.TextUiState.1 INSTANCE;

            static {
                com.kakao.kandinsky.text.contract.TextUiState.1.INSTANCE = new com.kakao.kandinsky.text.contract.TextUiState.1();
            }

            public com.kakao.kandinsky.text.contract.TextUiState.1() {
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


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(Z)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.text.contract.TextUiState.2 extends Lambda implements l {
            public static final com.kakao.kandinsky.text.contract.TextUiState.2 INSTANCE;

            static {
                com.kakao.kandinsky.text.contract.TextUiState.2.INSTANCE = new com.kakao.kandinsky.text.contract.TextUiState.2();
            }

            public com.kakao.kandinsky.text.contract.TextUiState.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }

            public final void invoke(boolean z) {
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.text.contract.TextUiState.3 extends Lambda implements a {
            public static final com.kakao.kandinsky.text.contract.TextUiState.3 INSTANCE;

            static {
                com.kakao.kandinsky.text.contract.TextUiState.3.INSTANCE = new com.kakao.kandinsky.text.contract.TextUiState.3();
            }

            public com.kakao.kandinsky.text.contract.TextUiState.3() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\b\u0010\u0001\u001A\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/TextData;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/kandinsky/core/kdphoto/TextData;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.text.contract.TextUiState.4 extends Lambda implements l {
            public static final com.kakao.kandinsky.text.contract.TextUiState.4 INSTANCE;

            static {
                com.kakao.kandinsky.text.contract.TextUiState.4.INSTANCE = new com.kakao.kandinsky.text.contract.TextUiState.4();
            }

            public com.kakao.kandinsky.text.contract.TextUiState.4() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((TextData)object0));
                return L.INSTANCE;
            }

            public final void invoke(TextData textData0) {
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.text.contract.TextUiState.5 extends Lambda implements a {
            public static final com.kakao.kandinsky.text.contract.TextUiState.5 INSTANCE;

            static {
                com.kakao.kandinsky.text.contract.TextUiState.5.INSTANCE = new com.kakao.kandinsky.text.contract.TextUiState.5();
            }

            public com.kakao.kandinsky.text.contract.TextUiState.5() {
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
        final class com.kakao.kandinsky.text.contract.TextUiState.6 extends Lambda implements a {
            public static final com.kakao.kandinsky.text.contract.TextUiState.6 INSTANCE;

            static {
                com.kakao.kandinsky.text.contract.TextUiState.6.INSTANCE = new com.kakao.kandinsky.text.contract.TextUiState.6();
            }

            public com.kakao.kandinsky.text.contract.TextUiState.6() {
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
        final class com.kakao.kandinsky.text.contract.TextUiState.7 extends Lambda implements a {
            public static final com.kakao.kandinsky.text.contract.TextUiState.7 INSTANCE;

            static {
                com.kakao.kandinsky.text.contract.TextUiState.7.INSTANCE = new com.kakao.kandinsky.text.contract.TextUiState.7();
            }

            public com.kakao.kandinsky.text.contract.TextUiState.7() {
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

    public final l component10() {
        return this.updateTextData;
    }

    public final a component11() {
        return this.removeAllDeco;
    }

    public final a component12() {
        return this.onClickCancel;
    }

    public final a component13() {
        return this.onClickConfirm;
    }

    public final Integer component2() {
        return this.selectedNo;
    }

    private final KDPhoto component3() {
        return this.savedPhoto;
    }

    public final O.l component4() {
        return this.contentBounds;
    }

    public final l component5() {
        return this.onChangedContentBounds;
    }

    public final List component6() {
        return this.fonts;
    }

    public final TextMode component7() {
        return this.textMode;
    }

    public final l component8() {
        return this.changeModeToInput;
    }

    public final a component9() {
        return this.changeModeToControl;
    }

    public final TextUiState copy(KDPhoto kDPhoto0, Integer integer0, KDPhoto kDPhoto1, O.l l0, l l1, List list0, TextMode textMode0, l l2, a a0, l l3, a a1, a a2, a a3) {
        A.checkNotNullParameter(kDPhoto0, "photo");
        A.checkNotNullParameter(kDPhoto1, "savedPhoto");
        A.checkNotNullParameter(l0, "contentBounds");
        A.checkNotNullParameter(l1, "onChangedContentBounds");
        A.checkNotNullParameter(list0, "fonts");
        A.checkNotNullParameter(textMode0, "textMode");
        A.checkNotNullParameter(l2, "changeModeToInput");
        A.checkNotNullParameter(a0, "changeModeToControl");
        A.checkNotNullParameter(l3, "updateTextData");
        A.checkNotNullParameter(a1, "removeAllDeco");
        A.checkNotNullParameter(a2, "onClickCancel");
        A.checkNotNullParameter(a3, "onClickConfirm");
        return new TextUiState(kDPhoto0, integer0, kDPhoto1, l0, l1, list0, textMode0, l2, a0, l3, a1, a2, a3);
    }

    public static TextUiState copy$default(TextUiState textUiState0, KDPhoto kDPhoto0, Integer integer0, KDPhoto kDPhoto1, O.l l0, l l1, List list0, TextMode textMode0, l l2, a a0, l l3, a a1, a a2, a a3, int v, Object object0) {
        KDPhoto kDPhoto2 = (v & 1) == 0 ? kDPhoto0 : textUiState0.photo;
        Integer integer1 = (v & 2) == 0 ? integer0 : textUiState0.selectedNo;
        KDPhoto kDPhoto3 = (v & 4) == 0 ? kDPhoto1 : textUiState0.savedPhoto;
        O.l l4 = (v & 8) == 0 ? l0 : textUiState0.contentBounds;
        l l5 = (v & 16) == 0 ? l1 : textUiState0.onChangedContentBounds;
        List list1 = (v & 0x20) == 0 ? list0 : textUiState0.fonts;
        TextMode textMode1 = (v & 0x40) == 0 ? textMode0 : textUiState0.textMode;
        l l6 = (v & 0x80) == 0 ? l2 : textUiState0.changeModeToInput;
        a a4 = (v & 0x100) == 0 ? a0 : textUiState0.changeModeToControl;
        l l7 = (v & 0x200) == 0 ? l3 : textUiState0.updateTextData;
        a a5 = (v & 0x400) == 0 ? a1 : textUiState0.removeAllDeco;
        a a6 = (v & 0x800) == 0 ? a2 : textUiState0.onClickCancel;
        return (v & 0x1000) == 0 ? textUiState0.copy(kDPhoto2, integer1, kDPhoto3, l4, l5, list1, textMode1, l6, a4, l7, a5, a6, a3) : textUiState0.copy(kDPhoto2, integer1, kDPhoto3, l4, l5, list1, textMode1, l6, a4, l7, a5, a6, textUiState0.onClickConfirm);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TextUiState)) {
            return false;
        }
        if(!A.areEqual(this.photo, ((TextUiState)object0).photo)) {
            return false;
        }
        if(!A.areEqual(this.selectedNo, ((TextUiState)object0).selectedNo)) {
            return false;
        }
        if(!A.areEqual(this.savedPhoto, ((TextUiState)object0).savedPhoto)) {
            return false;
        }
        if(!A.areEqual(this.contentBounds, ((TextUiState)object0).contentBounds)) {
            return false;
        }
        if(!A.areEqual(this.onChangedContentBounds, ((TextUiState)object0).onChangedContentBounds)) {
            return false;
        }
        if(!A.areEqual(this.fonts, ((TextUiState)object0).fonts)) {
            return false;
        }
        if(!A.areEqual(this.textMode, ((TextUiState)object0).textMode)) {
            return false;
        }
        if(!A.areEqual(this.changeModeToInput, ((TextUiState)object0).changeModeToInput)) {
            return false;
        }
        if(!A.areEqual(this.changeModeToControl, ((TextUiState)object0).changeModeToControl)) {
            return false;
        }
        if(!A.areEqual(this.updateTextData, ((TextUiState)object0).updateTextData)) {
            return false;
        }
        if(!A.areEqual(this.removeAllDeco, ((TextUiState)object0).removeAllDeco)) {
            return false;
        }
        return A.areEqual(this.onClickCancel, ((TextUiState)object0).onClickCancel) ? A.areEqual(this.onClickConfirm, ((TextUiState)object0).onClickConfirm) : false;
    }

    public final a getChangeModeToControl() {
        return this.changeModeToControl;
    }

    public final l getChangeModeToInput() {
        return this.changeModeToInput;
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
        if(decoration0 instanceof Text) {
            Integer integer0 = this.getSelectedNo();
            if(integer0 != null && ((int)integer0) == ((Text)decoration0).getNo()) {
                return this.textMode instanceof Input ? DecorationStatus.OnlyView : DecorationStatus.Selected;
            }
        }
        return decoration0 instanceof Text ? DecorationStatus.Enabled : DecorationStatus.Disabled;
    }

    public final List getFonts() {
        return this.fonts;
    }

    public final l getOnChangedContentBounds() {
        return this.onChangedContentBounds;
    }

    public final a getOnClickCancel() {
        return this.onClickCancel;
    }

    public final a getOnClickConfirm() {
        return this.onClickConfirm;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public KDPhoto getPhoto() {
        return this.photo;
    }

    public final a getRemoveAllDeco() {
        return this.removeAllDeco;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public Integer getSelectedNo() {
        return this.selectedNo;
    }

    public final Text getSelectedText() {
        return this.selectedText;
    }

    public final TextMode getTextMode() {
        return this.textMode;
    }

    public final l getUpdateTextData() {
        return this.updateTextData;
    }

    @Override
    public int hashCode() {
        int v = this.photo.hashCode();
        return this.selectedNo == null ? this.onClickConfirm.hashCode() + e.c(this.onClickCancel, e.c(this.removeAllDeco, e.b(e.c(this.changeModeToControl, e.b((this.textMode.hashCode() + j0.i(this.fonts, e.b((this.contentBounds.hashCode() + (this.savedPhoto.hashCode() + v * 961) * 0x1F) * 0x1F, 0x1F, this.onChangedContentBounds), 0x1F)) * 0x1F, 0x1F, this.changeModeToInput), 0x1F), 0x1F, this.updateTextData), 0x1F), 0x1F) : this.onClickConfirm.hashCode() + e.c(this.onClickCancel, e.c(this.removeAllDeco, e.b(e.c(this.changeModeToControl, e.b((this.textMode.hashCode() + j0.i(this.fonts, e.b((this.contentBounds.hashCode() + (this.savedPhoto.hashCode() + (v * 0x1F + this.selectedNo.hashCode()) * 0x1F) * 0x1F) * 0x1F, 0x1F, this.onChangedContentBounds), 0x1F)) * 0x1F, 0x1F, this.changeModeToInput), 0x1F), 0x1F, this.updateTextData), 0x1F), 0x1F);
    }

    @Override
    public String toString() {
        return "TextUiState(photo=" + this.photo + ", selectedNo=" + this.selectedNo + ", savedPhoto=" + this.savedPhoto + ", contentBounds=" + this.contentBounds + ", onChangedContentBounds=" + this.onChangedContentBounds + ", fonts=" + this.fonts + ", textMode=" + this.textMode + ", changeModeToInput=" + this.changeModeToInput + ", changeModeToControl=" + this.changeModeToControl + ", updateTextData=" + this.updateTextData + ", removeAllDeco=" + this.removeAllDeco + ", onClickCancel=" + this.onClickCancel + ", onClickConfirm=" + this.onClickConfirm + ")";
    }
}

