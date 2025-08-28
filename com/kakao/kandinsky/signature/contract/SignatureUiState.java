package com.kakao.kandinsky.signature.contract;

import B.e;
import U7.a;
import U7.l;
import androidx.compose.animation.j0;
import com.kakao.kandinsky.core.kdphoto.Decoration;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.core.kdphoto.Signature.Image;
import com.kakao.kandinsky.core.kdphoto.Signature.Text;
import com.kakao.kandinsky.core.kdphoto.Signature;
import com.kakao.kandinsky.core.kdphoto.TextData;
import com.kakao.kandinsky.decoration.DecorationStatus;
import com.kakao.kandinsky.preview.PreviewUiState;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u0000\n\u0002\b\'\b\u0087\b\u0018\u00002\u00020\u0001B\u00D1\u0002\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0005\u0012\u0014\b\u0002\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000B\u001A\u00020\n\u0012\b\b\u0002\u0010\r\u001A\u00020\f\u0012\u000E\b\u0002\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u000F0\u000E\u0012\b\b\u0002\u0010\u0012\u001A\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001A\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001A\u0004\u0018\u00010\u0015\u0012\u000E\b\u0002\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\b0\u0017\u0012\u000E\b\u0002\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\b0\u0017\u0012\u000E\b\u0002\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\b0\u0017\u0012\u0016\b\u0002\u0010\u001C\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001B\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000E\b\u0002\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\b0\u0017\u0012\u000E\b\u0002\u0010\u001E\u001A\b\u0012\u0004\u0012\u00020\b0\u0017\u0012\u000E\b\u0002\u0010\u001F\u001A\b\u0012\u0004\u0012\u00020\b0\u0017\u0012\u0014\b\u0002\u0010!\u001A\u000E\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\b0\u0007\u0012\u0014\b\u0002\u0010\"\u001A\u000E\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0014\b\u0002\u0010$\u001A\u000E\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0014\b\u0002\u0010&\u001A\u000E\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\b0\u0007\u00A2\u0006\u0004\b\'\u0010(J\u0017\u0010,\u001A\u00020+2\u0006\u0010*\u001A\u00020)H\u0016\u00A2\u0006\u0004\b,\u0010-J\u0010\u0010.\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b.\u0010/J\u0010\u00100\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b0\u00101J\u001C\u00102\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007H\u00C6\u0003\u00A2\u0006\u0004\b2\u00103J\u0010\u00104\u001A\u00020\nH\u00C6\u0003\u00A2\u0006\u0004\b4\u00105J\u0010\u00106\u001A\u00020\fH\u00C6\u0003\u00A2\u0006\u0004\b6\u00107J\u0016\u00108\u001A\b\u0012\u0004\u0012\u00020\u000F0\u000EH\u00C6\u0003\u00A2\u0006\u0004\b8\u00109J\u0010\u0010:\u001A\u00020\u0011H\u00C6\u0003\u00A2\u0006\u0004\b:\u0010;J\u0012\u0010<\u001A\u0004\u0018\u00010\u0013H\u00C6\u0003\u00A2\u0006\u0004\b<\u0010=J\u0012\u0010>\u001A\u0004\u0018\u00010\u0015H\u00C6\u0003\u00A2\u0006\u0004\b>\u0010?J\u0016\u0010@\u001A\b\u0012\u0004\u0012\u00020\b0\u0017H\u00C6\u0003\u00A2\u0006\u0004\b@\u0010AJ\u0016\u0010B\u001A\b\u0012\u0004\u0012\u00020\b0\u0017H\u00C6\u0003\u00A2\u0006\u0004\bB\u0010AJ\u0016\u0010C\u001A\b\u0012\u0004\u0012\u00020\b0\u0017H\u00C6\u0003\u00A2\u0006\u0004\bC\u0010AJ\u001E\u0010D\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001B\u0012\u0004\u0012\u00020\b0\u0007H\u00C6\u0003\u00A2\u0006\u0004\bD\u00103J\u0016\u0010E\u001A\b\u0012\u0004\u0012\u00020\b0\u0017H\u00C6\u0003\u00A2\u0006\u0004\bE\u0010AJ\u0016\u0010F\u001A\b\u0012\u0004\u0012\u00020\b0\u0017H\u00C6\u0003\u00A2\u0006\u0004\bF\u0010AJ\u0016\u0010G\u001A\b\u0012\u0004\u0012\u00020\b0\u0017H\u00C6\u0003\u00A2\u0006\u0004\bG\u0010AJ\u001C\u0010H\u001A\u000E\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\b0\u0007H\u00C6\u0003\u00A2\u0006\u0004\bH\u00103J\u001C\u0010I\u001A\u000E\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u0007H\u00C6\u0003\u00A2\u0006\u0004\bI\u00103J\u001C\u0010J\u001A\u000E\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\b0\u0007H\u00C6\u0003\u00A2\u0006\u0004\bJ\u00103J\u001C\u0010K\u001A\u000E\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\b0\u0007H\u00C6\u0003\u00A2\u0006\u0004\bK\u00103J\u00DA\u0002\u0010L\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0004\u001A\u00020\u00022\b\b\u0002\u0010\u0006\u001A\u00020\u00052\u0014\b\u0002\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000B\u001A\u00020\n2\b\b\u0002\u0010\r\u001A\u00020\f2\u000E\b\u0002\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u000F0\u000E2\b\b\u0002\u0010\u0012\u001A\u00020\u00112\n\b\u0002\u0010\u0014\u001A\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001A\u0004\u0018\u00010\u00152\u000E\b\u0002\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\b0\u00172\u000E\b\u0002\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\b0\u00172\u000E\b\u0002\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\b0\u00172\u0016\b\u0002\u0010\u001C\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001B\u0012\u0004\u0012\u00020\b0\u00072\u000E\b\u0002\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\b0\u00172\u000E\b\u0002\u0010\u001E\u001A\b\u0012\u0004\u0012\u00020\b0\u00172\u000E\b\u0002\u0010\u001F\u001A\b\u0012\u0004\u0012\u00020\b0\u00172\u0014\b\u0002\u0010!\u001A\u000E\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0002\u0010\"\u001A\u000E\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0002\u0010$\u001A\u000E\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0002\u0010&\u001A\u000E\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\b0\u0007H\u00C6\u0001\u00A2\u0006\u0004\bL\u0010MJ\u0010\u0010N\u001A\u00020\fH\u00D6\u0001\u00A2\u0006\u0004\bN\u00107J\u0010\u0010O\u001A\u00020%H\u00D6\u0001\u00A2\u0006\u0004\bO\u0010PJ\u001A\u0010S\u001A\u00020\n2\b\u0010R\u001A\u0004\u0018\u00010QH\u00D6\u0003\u00A2\u0006\u0004\bS\u0010TJ\u0010\u0010U\u001A\u00020\u0002H\u00C2\u0003\u00A2\u0006\u0004\bU\u0010/R\u001A\u0010\u0003\u001A\u00020\u00028\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0003\u0010V\u001A\u0004\bW\u0010/R\u0014\u0010\u0004\u001A\u00020\u00028\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0004\u0010VR\u001A\u0010\u0006\u001A\u00020\u00058\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0006\u0010X\u001A\u0004\bY\u00101R#\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00078\u0006\u00A2\u0006\f\n\u0004\b\t\u0010Z\u001A\u0004\b[\u00103R\u0017\u0010\u000B\u001A\u00020\n8\u0006\u00A2\u0006\f\n\u0004\b\u000B\u0010\\\u001A\u0004\b\u000B\u00105R\u0017\u0010\r\u001A\u00020\f8\u0006\u00A2\u0006\f\n\u0004\b\r\u0010]\u001A\u0004\b^\u00107R\u001D\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u000F0\u000E8\u0006\u00A2\u0006\f\n\u0004\b\u0010\u0010_\u001A\u0004\b`\u00109R\u0017\u0010\u0012\u001A\u00020\u00118\u0006\u00A2\u0006\f\n\u0004\b\u0012\u0010a\u001A\u0004\bb\u0010;R\u0019\u0010\u0014\u001A\u0004\u0018\u00010\u00138\u0006\u00A2\u0006\f\n\u0004\b\u0014\u0010c\u001A\u0004\bd\u0010=R\u0019\u0010\u0016\u001A\u0004\u0018\u00010\u00158\u0006\u00A2\u0006\f\n\u0004\b\u0016\u0010e\u001A\u0004\bf\u0010?R\u001D\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\b0\u00178\u0006\u00A2\u0006\f\n\u0004\b\u0018\u0010g\u001A\u0004\bh\u0010AR\u001D\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\b0\u00178\u0006\u00A2\u0006\f\n\u0004\b\u0019\u0010g\u001A\u0004\bi\u0010AR\u001D\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\b0\u00178\u0006\u00A2\u0006\f\n\u0004\b\u001A\u0010g\u001A\u0004\bj\u0010AR%\u0010\u001C\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001B\u0012\u0004\u0012\u00020\b0\u00078\u0006\u00A2\u0006\f\n\u0004\b\u001C\u0010Z\u001A\u0004\bk\u00103R\u001D\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\b0\u00178\u0006\u00A2\u0006\f\n\u0004\b\u001D\u0010g\u001A\u0004\bl\u0010AR\u001D\u0010\u001E\u001A\b\u0012\u0004\u0012\u00020\b0\u00178\u0006\u00A2\u0006\f\n\u0004\b\u001E\u0010g\u001A\u0004\bm\u0010AR\u001D\u0010\u001F\u001A\b\u0012\u0004\u0012\u00020\b0\u00178\u0006\u00A2\u0006\f\n\u0004\b\u001F\u0010g\u001A\u0004\bn\u0010AR#\u0010!\u001A\u000E\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\b0\u00078\u0006\u00A2\u0006\f\n\u0004\b!\u0010Z\u001A\u0004\bo\u00103R#\u0010\"\u001A\u000E\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u00078\u0006\u00A2\u0006\f\n\u0004\b\"\u0010Z\u001A\u0004\bp\u00103R#\u0010$\u001A\u000E\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\b0\u00078\u0006\u00A2\u0006\f\n\u0004\b$\u0010Z\u001A\u0004\bq\u00103R#\u0010&\u001A\u000E\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\b0\u00078\u0006\u00A2\u0006\f\n\u0004\b&\u0010Z\u001A\u0004\br\u00103R\u0017\u0010s\u001A\u00020\n8\u0006\u00A2\u0006\f\n\u0004\bs\u0010\\\u001A\u0004\bt\u00105R\u0013\u0010w\u001A\u0004\u0018\u00010#8F\u00A2\u0006\u0006\u001A\u0004\bu\u0010v\u00A8\u0006x"}, d2 = {"Lcom/kakao/kandinsky/signature/contract/SignatureUiState;", "Lcom/kakao/kandinsky/preview/PreviewUiState;", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "photo", "savedPhoto", "LO/l;", "contentBounds", "Lkotlin/Function1;", "Lkotlin/L;", "onChangedContentBounds", "", "isSingleImage", "", "defaultSignature", "", "Lcom/kakao/kandinsky/textedit/contract/FontData;", "fonts", "Lcom/kakao/kandinsky/signature/contract/SignatureState;", "state", "Lcom/kakao/kandinsky/core/kdphoto/Signature$Image;", "savedImageSignature", "Lcom/kakao/kandinsky/core/kdphoto/Signature$Text;", "savedTextSignature", "Lkotlin/Function0;", "onClickMenuText", "onClickMenuImage", "onClickMenuHistory", "Lcom/kakao/kandinsky/core/kdphoto/TextData;", "onConfirmTextEdit", "onClickCancel", "onClickConfirm", "onClickMultipleConfirm", "", "onChangeSignAlpha", "addSignImage", "Lcom/kakao/kandinsky/core/kdphoto/Signature;", "changeSign", "", "deleteHistory", "<init>", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;LO/l;LU7/l;ZLjava/lang/String;Ljava/util/List;Lcom/kakao/kandinsky/signature/contract/SignatureState;Lcom/kakao/kandinsky/core/kdphoto/Signature$Image;Lcom/kakao/kandinsky/core/kdphoto/Signature$Text;LU7/a;LU7/a;LU7/a;LU7/l;LU7/a;LU7/a;LU7/a;LU7/l;LU7/l;LU7/l;LU7/l;)V", "Lcom/kakao/kandinsky/core/kdphoto/Decoration;", "decoration", "Lcom/kakao/kandinsky/decoration/DecorationStatus;", "getDecorationStatus", "(Lcom/kakao/kandinsky/core/kdphoto/Decoration;)Lcom/kakao/kandinsky/decoration/DecorationStatus;", "component1", "()Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "component3", "()LO/l;", "component4", "()LU7/l;", "component5", "()Z", "component6", "()Ljava/lang/String;", "component7", "()Ljava/util/List;", "component8", "()Lcom/kakao/kandinsky/signature/contract/SignatureState;", "component9", "()Lcom/kakao/kandinsky/core/kdphoto/Signature$Image;", "component10", "()Lcom/kakao/kandinsky/core/kdphoto/Signature$Text;", "component11", "()LU7/a;", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;LO/l;LU7/l;ZLjava/lang/String;Ljava/util/List;Lcom/kakao/kandinsky/signature/contract/SignatureState;Lcom/kakao/kandinsky/core/kdphoto/Signature$Image;Lcom/kakao/kandinsky/core/kdphoto/Signature$Text;LU7/a;LU7/a;LU7/a;LU7/l;LU7/a;LU7/a;LU7/a;LU7/l;LU7/l;LU7/l;LU7/l;)Lcom/kakao/kandinsky/signature/contract/SignatureUiState;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "component2", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "getPhoto", "LO/l;", "getContentBounds", "LU7/l;", "getOnChangedContentBounds", "Z", "Ljava/lang/String;", "getDefaultSignature", "Ljava/util/List;", "getFonts", "Lcom/kakao/kandinsky/signature/contract/SignatureState;", "getState", "Lcom/kakao/kandinsky/core/kdphoto/Signature$Image;", "getSavedImageSignature", "Lcom/kakao/kandinsky/core/kdphoto/Signature$Text;", "getSavedTextSignature", "LU7/a;", "getOnClickMenuText", "getOnClickMenuImage", "getOnClickMenuHistory", "getOnConfirmTextEdit", "getOnClickCancel", "getOnClickConfirm", "getOnClickMultipleConfirm", "getOnChangeSignAlpha", "getAddSignImage", "getChangeSign", "getDeleteHistory", "changed", "getChanged", "getSelectedSignature", "()Lcom/kakao/kandinsky/core/kdphoto/Signature;", "selectedSignature", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class SignatureUiState extends PreviewUiState {
    public static final int $stable = 8;
    private final l addSignImage;
    private final l changeSign;
    private final boolean changed;
    private final O.l contentBounds;
    private final String defaultSignature;
    private final l deleteHistory;
    private final List fonts;
    private final boolean isSingleImage;
    private final l onChangeSignAlpha;
    private final l onChangedContentBounds;
    private final a onClickCancel;
    private final a onClickConfirm;
    private final a onClickMenuHistory;
    private final a onClickMenuImage;
    private final a onClickMenuText;
    private final a onClickMultipleConfirm;
    private final l onConfirmTextEdit;
    private final KDPhoto photo;
    private final Image savedImageSignature;
    private final KDPhoto savedPhoto;
    private final Text savedTextSignature;
    private final SignatureState state;

    public SignatureUiState() {
        this(null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFFFF, null);
    }

    public SignatureUiState(KDPhoto kDPhoto0, KDPhoto kDPhoto1, O.l l0, l l1, boolean z, String s, List list0, SignatureState signatureState0, Image signature$Image0, Text signature$Text0, a a0, a a1, a a2, l l2, a a3, a a4, a a5, l l3, l l4, l l5, l l6) {
        A.checkNotNullParameter(kDPhoto0, "photo");
        A.checkNotNullParameter(kDPhoto1, "savedPhoto");
        A.checkNotNullParameter(l0, "contentBounds");
        A.checkNotNullParameter(l1, "onChangedContentBounds");
        A.checkNotNullParameter(s, "defaultSignature");
        A.checkNotNullParameter(list0, "fonts");
        A.checkNotNullParameter(signatureState0, "state");
        A.checkNotNullParameter(a0, "onClickMenuText");
        A.checkNotNullParameter(a1, "onClickMenuImage");
        A.checkNotNullParameter(a2, "onClickMenuHistory");
        A.checkNotNullParameter(l2, "onConfirmTextEdit");
        A.checkNotNullParameter(a3, "onClickCancel");
        A.checkNotNullParameter(a4, "onClickConfirm");
        A.checkNotNullParameter(a5, "onClickMultipleConfirm");
        A.checkNotNullParameter(l3, "onChangeSignAlpha");
        A.checkNotNullParameter(l4, "addSignImage");
        A.checkNotNullParameter(l5, "changeSign");
        A.checkNotNullParameter(l6, "deleteHistory");
        super();
        this.photo = kDPhoto0;
        this.savedPhoto = kDPhoto1;
        this.contentBounds = l0;
        this.onChangedContentBounds = l1;
        this.isSingleImage = z;
        this.defaultSignature = s;
        this.fonts = list0;
        this.state = signatureState0;
        this.savedImageSignature = signature$Image0;
        this.savedTextSignature = signature$Text0;
        this.onClickMenuText = a0;
        this.onClickMenuImage = a1;
        this.onClickMenuHistory = a2;
        this.onConfirmTextEdit = l2;
        this.onClickCancel = a3;
        this.onClickConfirm = a4;
        this.onClickMultipleConfirm = a5;
        this.onChangeSignAlpha = l3;
        this.addSignImage = l4;
        this.changeSign = l5;
        this.deleteHistory = l6;
        boolean z1 = true;
        boolean z2 = false;
        if((A.areEqual(signatureState0, com.kakao.kandinsky.signature.contract.SignatureState.Text.INSTANCE) ? true : signatureState0 instanceof TextEditor)) {
            z2 = true;
            if(!A.areEqual(kDPhoto1.getSignature(), signature$Text0)) {
            }
        }
        else if(A.areEqual(signatureState0, com.kakao.kandinsky.signature.contract.SignatureState.Image.INSTANCE)) {
            z2 = true;
            if(!A.areEqual(kDPhoto1.getSignature(), signature$Image0)) {
            }
        }
        else if(z2) {
            z1 = false;
        }
        else if(!A.areEqual(signatureState0, None.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        else if(kDPhoto1.getSignature() == null) {
            z1 = false;
        }
        this.changed = z1;
    }

    public SignatureUiState(KDPhoto kDPhoto0, KDPhoto kDPhoto1, O.l l0, l l1, boolean z, String s, List list0, SignatureState signatureState0, Image signature$Image0, Text signature$Text0, a a0, a a1, a a2, l l2, a a3, a a4, a a5, l l3, l l4, l l5, l l6, int v, s s1) {
        KDPhoto kDPhoto2 = (v & 1) == 0 ? kDPhoto0 : KDPhoto.Companion.getEmpty();
        KDPhoto kDPhoto3 = (v & 2) == 0 ? kDPhoto1 : KDPhoto.Companion.getEmpty();
        O.l l7 = (v & 4) == 0 ? l0 : O.l.Companion.getZero();
        l l8 = (v & 8) == 0 ? l1 : com.kakao.kandinsky.signature.contract.SignatureUiState.1.INSTANCE;
        List list1 = (v & 0x40) == 0 ? list0 : h0.emptyList();
        SignatureState signatureState1 = (v & 0x80) == 0 ? signatureState0 : None.INSTANCE;
        a a6 = (v & 0x400) == 0 ? a0 : com.kakao.kandinsky.signature.contract.SignatureUiState.2.INSTANCE;
        a a7 = (v & 0x800) == 0 ? a1 : com.kakao.kandinsky.signature.contract.SignatureUiState.3.INSTANCE;
        a a8 = (v & 0x1000) == 0 ? a2 : com.kakao.kandinsky.signature.contract.SignatureUiState.4.INSTANCE;
        l l9 = (v & 0x2000) == 0 ? l2 : com.kakao.kandinsky.signature.contract.SignatureUiState.5.INSTANCE;
        a a9 = (v & 0x4000) == 0 ? a3 : com.kakao.kandinsky.signature.contract.SignatureUiState.6.INSTANCE;
        a a10 = (v & 0x8000) == 0 ? a4 : com.kakao.kandinsky.signature.contract.SignatureUiState.7.INSTANCE;
        a a11 = (v & 0x10000) == 0 ? a5 : com.kakao.kandinsky.signature.contract.SignatureUiState.8.INSTANCE;
        l l10 = (v & 0x20000) == 0 ? l3 : com.kakao.kandinsky.signature.contract.SignatureUiState.9.INSTANCE;
        l l11 = (v & 0x40000) == 0 ? l4 : com.kakao.kandinsky.signature.contract.SignatureUiState.10.INSTANCE;
        l l12 = (v & 0x80000) == 0 ? l5 : com.kakao.kandinsky.signature.contract.SignatureUiState.11.INSTANCE;
        l l13 = (v & 0x100000) == 0 ? l6 : com.kakao.kandinsky.signature.contract.SignatureUiState.12.INSTANCE;
        this(kDPhoto2, kDPhoto3, l7, l8, ((v & 16) == 0 ? z : true), ((v & 0x20) == 0 ? s : ""), list1, signatureState1, ((v & 0x100) == 0 ? signature$Image0 : null), ((v & 0x200) == 0 ? signature$Text0 : null), a6, a7, a8, l9, a9, a10, a11, l10, l11, l12, l13);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.signature.contract.SignatureUiState.10 extends Lambda implements l {
            public static final com.kakao.kandinsky.signature.contract.SignatureUiState.10 INSTANCE;

            static {
                com.kakao.kandinsky.signature.contract.SignatureUiState.10.INSTANCE = new com.kakao.kandinsky.signature.contract.SignatureUiState.10();
            }

            public com.kakao.kandinsky.signature.contract.SignatureUiState.10() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((String)object0));
                return L.INSTANCE;
            }

            public final void invoke(String s) {
                A.checkNotNullParameter(s, "it");
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Signature;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/kandinsky/core/kdphoto/Signature;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.signature.contract.SignatureUiState.11 extends Lambda implements l {
            public static final com.kakao.kandinsky.signature.contract.SignatureUiState.11 INSTANCE;

            static {
                com.kakao.kandinsky.signature.contract.SignatureUiState.11.INSTANCE = new com.kakao.kandinsky.signature.contract.SignatureUiState.11();
            }

            public com.kakao.kandinsky.signature.contract.SignatureUiState.11() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Signature)object0));
                return L.INSTANCE;
            }

            public final void invoke(Signature signature0) {
                A.checkNotNullParameter(signature0, "it");
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.signature.contract.SignatureUiState.12 extends Lambda implements l {
            public static final com.kakao.kandinsky.signature.contract.SignatureUiState.12 INSTANCE;

            static {
                com.kakao.kandinsky.signature.contract.SignatureUiState.12.INSTANCE = new com.kakao.kandinsky.signature.contract.SignatureUiState.12();
            }

            public com.kakao.kandinsky.signature.contract.SignatureUiState.12() {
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


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO/l;", "it", "Lkotlin/L;", "invoke", "(LO/l;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.signature.contract.SignatureUiState.1 extends Lambda implements l {
            public static final com.kakao.kandinsky.signature.contract.SignatureUiState.1 INSTANCE;

            static {
                com.kakao.kandinsky.signature.contract.SignatureUiState.1.INSTANCE = new com.kakao.kandinsky.signature.contract.SignatureUiState.1();
            }

            public com.kakao.kandinsky.signature.contract.SignatureUiState.1() {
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


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.signature.contract.SignatureUiState.2 extends Lambda implements a {
            public static final com.kakao.kandinsky.signature.contract.SignatureUiState.2 INSTANCE;

            static {
                com.kakao.kandinsky.signature.contract.SignatureUiState.2.INSTANCE = new com.kakao.kandinsky.signature.contract.SignatureUiState.2();
            }

            public com.kakao.kandinsky.signature.contract.SignatureUiState.2() {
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
        final class com.kakao.kandinsky.signature.contract.SignatureUiState.3 extends Lambda implements a {
            public static final com.kakao.kandinsky.signature.contract.SignatureUiState.3 INSTANCE;

            static {
                com.kakao.kandinsky.signature.contract.SignatureUiState.3.INSTANCE = new com.kakao.kandinsky.signature.contract.SignatureUiState.3();
            }

            public com.kakao.kandinsky.signature.contract.SignatureUiState.3() {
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
        final class com.kakao.kandinsky.signature.contract.SignatureUiState.4 extends Lambda implements a {
            public static final com.kakao.kandinsky.signature.contract.SignatureUiState.4 INSTANCE;

            static {
                com.kakao.kandinsky.signature.contract.SignatureUiState.4.INSTANCE = new com.kakao.kandinsky.signature.contract.SignatureUiState.4();
            }

            public com.kakao.kandinsky.signature.contract.SignatureUiState.4() {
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
        final class com.kakao.kandinsky.signature.contract.SignatureUiState.5 extends Lambda implements l {
            public static final com.kakao.kandinsky.signature.contract.SignatureUiState.5 INSTANCE;

            static {
                com.kakao.kandinsky.signature.contract.SignatureUiState.5.INSTANCE = new com.kakao.kandinsky.signature.contract.SignatureUiState.5();
            }

            public com.kakao.kandinsky.signature.contract.SignatureUiState.5() {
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
        final class com.kakao.kandinsky.signature.contract.SignatureUiState.6 extends Lambda implements a {
            public static final com.kakao.kandinsky.signature.contract.SignatureUiState.6 INSTANCE;

            static {
                com.kakao.kandinsky.signature.contract.SignatureUiState.6.INSTANCE = new com.kakao.kandinsky.signature.contract.SignatureUiState.6();
            }

            public com.kakao.kandinsky.signature.contract.SignatureUiState.6() {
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
        final class com.kakao.kandinsky.signature.contract.SignatureUiState.7 extends Lambda implements a {
            public static final com.kakao.kandinsky.signature.contract.SignatureUiState.7 INSTANCE;

            static {
                com.kakao.kandinsky.signature.contract.SignatureUiState.7.INSTANCE = new com.kakao.kandinsky.signature.contract.SignatureUiState.7();
            }

            public com.kakao.kandinsky.signature.contract.SignatureUiState.7() {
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
        final class com.kakao.kandinsky.signature.contract.SignatureUiState.8 extends Lambda implements a {
            public static final com.kakao.kandinsky.signature.contract.SignatureUiState.8 INSTANCE;

            static {
                com.kakao.kandinsky.signature.contract.SignatureUiState.8.INSTANCE = new com.kakao.kandinsky.signature.contract.SignatureUiState.8();
            }

            public com.kakao.kandinsky.signature.contract.SignatureUiState.8() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(F)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.signature.contract.SignatureUiState.9 extends Lambda implements l {
            public static final com.kakao.kandinsky.signature.contract.SignatureUiState.9 INSTANCE;

            static {
                com.kakao.kandinsky.signature.contract.SignatureUiState.9.INSTANCE = new com.kakao.kandinsky.signature.contract.SignatureUiState.9();
            }

            public com.kakao.kandinsky.signature.contract.SignatureUiState.9() {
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

    }

    public final KDPhoto component1() {
        return this.photo;
    }

    public final Text component10() {
        return this.savedTextSignature;
    }

    public final a component11() {
        return this.onClickMenuText;
    }

    public final a component12() {
        return this.onClickMenuImage;
    }

    public final a component13() {
        return this.onClickMenuHistory;
    }

    public final l component14() {
        return this.onConfirmTextEdit;
    }

    public final a component15() {
        return this.onClickCancel;
    }

    public final a component16() {
        return this.onClickConfirm;
    }

    public final a component17() {
        return this.onClickMultipleConfirm;
    }

    public final l component18() {
        return this.onChangeSignAlpha;
    }

    public final l component19() {
        return this.addSignImage;
    }

    private final KDPhoto component2() {
        return this.savedPhoto;
    }

    public final l component20() {
        return this.changeSign;
    }

    public final l component21() {
        return this.deleteHistory;
    }

    public final O.l component3() {
        return this.contentBounds;
    }

    public final l component4() {
        return this.onChangedContentBounds;
    }

    public final boolean component5() {
        return this.isSingleImage;
    }

    public final String component6() {
        return this.defaultSignature;
    }

    public final List component7() {
        return this.fonts;
    }

    public final SignatureState component8() {
        return this.state;
    }

    public final Image component9() {
        return this.savedImageSignature;
    }

    public final SignatureUiState copy(KDPhoto kDPhoto0, KDPhoto kDPhoto1, O.l l0, l l1, boolean z, String s, List list0, SignatureState signatureState0, Image signature$Image0, Text signature$Text0, a a0, a a1, a a2, l l2, a a3, a a4, a a5, l l3, l l4, l l5, l l6) {
        A.checkNotNullParameter(kDPhoto0, "photo");
        A.checkNotNullParameter(kDPhoto1, "savedPhoto");
        A.checkNotNullParameter(l0, "contentBounds");
        A.checkNotNullParameter(l1, "onChangedContentBounds");
        A.checkNotNullParameter(s, "defaultSignature");
        A.checkNotNullParameter(list0, "fonts");
        A.checkNotNullParameter(signatureState0, "state");
        A.checkNotNullParameter(a0, "onClickMenuText");
        A.checkNotNullParameter(a1, "onClickMenuImage");
        A.checkNotNullParameter(a2, "onClickMenuHistory");
        A.checkNotNullParameter(l2, "onConfirmTextEdit");
        A.checkNotNullParameter(a3, "onClickCancel");
        A.checkNotNullParameter(a4, "onClickConfirm");
        A.checkNotNullParameter(a5, "onClickMultipleConfirm");
        A.checkNotNullParameter(l3, "onChangeSignAlpha");
        A.checkNotNullParameter(l4, "addSignImage");
        A.checkNotNullParameter(l5, "changeSign");
        A.checkNotNullParameter(l6, "deleteHistory");
        return new SignatureUiState(kDPhoto0, kDPhoto1, l0, l1, z, s, list0, signatureState0, signature$Image0, signature$Text0, a0, a1, a2, l2, a3, a4, a5, l3, l4, l5, l6);
    }

    public static SignatureUiState copy$default(SignatureUiState signatureUiState0, KDPhoto kDPhoto0, KDPhoto kDPhoto1, O.l l0, l l1, boolean z, String s, List list0, SignatureState signatureState0, Image signature$Image0, Text signature$Text0, a a0, a a1, a a2, l l2, a a3, a a4, a a5, l l3, l l4, l l5, l l6, int v, Object object0) {
        KDPhoto kDPhoto2 = (v & 1) == 0 ? kDPhoto0 : signatureUiState0.photo;
        KDPhoto kDPhoto3 = (v & 2) == 0 ? kDPhoto1 : signatureUiState0.savedPhoto;
        O.l l7 = (v & 4) == 0 ? l0 : signatureUiState0.contentBounds;
        l l8 = (v & 8) == 0 ? l1 : signatureUiState0.onChangedContentBounds;
        boolean z1 = (v & 16) == 0 ? z : signatureUiState0.isSingleImage;
        String s1 = (v & 0x20) == 0 ? s : signatureUiState0.defaultSignature;
        List list1 = (v & 0x40) == 0 ? list0 : signatureUiState0.fonts;
        SignatureState signatureState1 = (v & 0x80) == 0 ? signatureState0 : signatureUiState0.state;
        Image signature$Image1 = (v & 0x100) == 0 ? signature$Image0 : signatureUiState0.savedImageSignature;
        Text signature$Text1 = (v & 0x200) == 0 ? signature$Text0 : signatureUiState0.savedTextSignature;
        a a6 = (v & 0x400) == 0 ? a0 : signatureUiState0.onClickMenuText;
        a a7 = (v & 0x800) == 0 ? a1 : signatureUiState0.onClickMenuImage;
        a a8 = (v & 0x1000) == 0 ? a2 : signatureUiState0.onClickMenuHistory;
        l l9 = (v & 0x2000) == 0 ? l2 : signatureUiState0.onConfirmTextEdit;
        a a9 = (v & 0x4000) == 0 ? a3 : signatureUiState0.onClickCancel;
        a a10 = (v & 0x8000) == 0 ? a4 : signatureUiState0.onClickConfirm;
        a a11 = (v & 0x10000) == 0 ? a5 : signatureUiState0.onClickMultipleConfirm;
        l l10 = (v & 0x20000) == 0 ? l3 : signatureUiState0.onChangeSignAlpha;
        l l11 = (v & 0x40000) == 0 ? l4 : signatureUiState0.addSignImage;
        l l12 = (v & 0x80000) == 0 ? l5 : signatureUiState0.changeSign;
        return (v & 0x100000) == 0 ? signatureUiState0.copy(kDPhoto2, kDPhoto3, l7, l8, z1, s1, list1, signatureState1, signature$Image1, signature$Text1, a6, a7, a8, l9, a9, a10, a11, l10, l11, l12, l6) : signatureUiState0.copy(kDPhoto2, kDPhoto3, l7, l8, z1, s1, list1, signatureState1, signature$Image1, signature$Text1, a6, a7, a8, l9, a9, a10, a11, l10, l11, l12, signatureUiState0.deleteHistory);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof SignatureUiState)) {
            return false;
        }
        SignatureUiState signatureUiState0 = (SignatureUiState)object0;
        if(!A.areEqual(this.photo, signatureUiState0.photo)) {
            return false;
        }
        if(!A.areEqual(this.savedPhoto, signatureUiState0.savedPhoto)) {
            return false;
        }
        if(!A.areEqual(this.contentBounds, signatureUiState0.contentBounds)) {
            return false;
        }
        if(!A.areEqual(this.onChangedContentBounds, signatureUiState0.onChangedContentBounds)) {
            return false;
        }
        if(this.isSingleImage != signatureUiState0.isSingleImage) {
            return false;
        }
        if(!A.areEqual(this.defaultSignature, signatureUiState0.defaultSignature)) {
            return false;
        }
        if(!A.areEqual(this.fonts, signatureUiState0.fonts)) {
            return false;
        }
        if(!A.areEqual(this.state, signatureUiState0.state)) {
            return false;
        }
        if(!A.areEqual(this.savedImageSignature, signatureUiState0.savedImageSignature)) {
            return false;
        }
        if(!A.areEqual(this.savedTextSignature, signatureUiState0.savedTextSignature)) {
            return false;
        }
        if(!A.areEqual(this.onClickMenuText, signatureUiState0.onClickMenuText)) {
            return false;
        }
        if(!A.areEqual(this.onClickMenuImage, signatureUiState0.onClickMenuImage)) {
            return false;
        }
        if(!A.areEqual(this.onClickMenuHistory, signatureUiState0.onClickMenuHistory)) {
            return false;
        }
        if(!A.areEqual(this.onConfirmTextEdit, signatureUiState0.onConfirmTextEdit)) {
            return false;
        }
        if(!A.areEqual(this.onClickCancel, signatureUiState0.onClickCancel)) {
            return false;
        }
        if(!A.areEqual(this.onClickConfirm, signatureUiState0.onClickConfirm)) {
            return false;
        }
        if(!A.areEqual(this.onClickMultipleConfirm, signatureUiState0.onClickMultipleConfirm)) {
            return false;
        }
        if(!A.areEqual(this.onChangeSignAlpha, signatureUiState0.onChangeSignAlpha)) {
            return false;
        }
        if(!A.areEqual(this.addSignImage, signatureUiState0.addSignImage)) {
            return false;
        }
        return A.areEqual(this.changeSign, signatureUiState0.changeSign) ? A.areEqual(this.deleteHistory, signatureUiState0.deleteHistory) : false;
    }

    public final l getAddSignImage() {
        return this.addSignImage;
    }

    public final l getChangeSign() {
        return this.changeSign;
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
        if(decoration0 instanceof Text && (((Text)decoration0).getWatermark() || this.state instanceof TextEditor)) {
            return DecorationStatus.OnlyView;
        }
        return decoration0 instanceof Signature ? DecorationStatus.Selected : DecorationStatus.Disabled;
    }

    public final String getDefaultSignature() {
        return this.defaultSignature;
    }

    public final l getDeleteHistory() {
        return this.deleteHistory;
    }

    public final List getFonts() {
        return this.fonts;
    }

    public final l getOnChangeSignAlpha() {
        return this.onChangeSignAlpha;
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

    public final a getOnClickMenuHistory() {
        return this.onClickMenuHistory;
    }

    public final a getOnClickMenuImage() {
        return this.onClickMenuImage;
    }

    public final a getOnClickMenuText() {
        return this.onClickMenuText;
    }

    public final a getOnClickMultipleConfirm() {
        return this.onClickMultipleConfirm;
    }

    public final l getOnConfirmTextEdit() {
        return this.onConfirmTextEdit;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public KDPhoto getPhoto() {
        return this.photo;
    }

    public final Image getSavedImageSignature() {
        return this.savedImageSignature;
    }

    public final Text getSavedTextSignature() {
        return this.savedTextSignature;
    }

    public final Signature getSelectedSignature() {
        SignatureState signatureState0 = this.state;
        if((signatureState0 instanceof com.kakao.kandinsky.signature.contract.SignatureState.Text ? true : signatureState0 instanceof TextEditor)) {
            return this.savedTextSignature;
        }
        return signatureState0 instanceof com.kakao.kandinsky.signature.contract.SignatureState.Image ? this.savedImageSignature : null;
    }

    public final SignatureState getState() {
        return this.state;
    }

    @Override
    public int hashCode() {
        int v = j0.i(this.fonts, j0.e(j0.f(e.b((this.contentBounds.hashCode() + (this.savedPhoto.hashCode() + this.photo.hashCode() * 0x1F) * 0x1F) * 0x1F, 0x1F, this.onChangedContentBounds), 0x1F, this.isSingleImage), 0x1F, this.defaultSignature), 0x1F);
        int v1 = this.state.hashCode();
        int v2 = 0;
        int v3 = this.savedImageSignature == null ? 0 : this.savedImageSignature.hashCode();
        Text signature$Text0 = this.savedTextSignature;
        if(signature$Text0 != null) {
            v2 = signature$Text0.hashCode();
        }
        return this.deleteHistory.hashCode() + e.b(e.b(e.b(e.c(this.onClickMultipleConfirm, e.c(this.onClickConfirm, e.c(this.onClickCancel, e.b(e.c(this.onClickMenuHistory, e.c(this.onClickMenuImage, e.c(this.onClickMenuText, (((v1 + v) * 0x1F + v3) * 0x1F + v2) * 0x1F, 0x1F), 0x1F), 0x1F), 0x1F, this.onConfirmTextEdit), 0x1F), 0x1F), 0x1F), 0x1F, this.onChangeSignAlpha), 0x1F, this.addSignImage), 0x1F, this.changeSign);
    }

    public final boolean isSingleImage() {
        return this.isSingleImage;
    }

    @Override
    public String toString() {
        return "SignatureUiState(photo=" + this.photo + ", savedPhoto=" + this.savedPhoto + ", contentBounds=" + this.contentBounds + ", onChangedContentBounds=" + this.onChangedContentBounds + ", isSingleImage=" + this.isSingleImage + ", defaultSignature=" + this.defaultSignature + ", fonts=" + this.fonts + ", state=" + this.state + ", savedImageSignature=" + this.savedImageSignature + ", savedTextSignature=" + this.savedTextSignature + ", onClickMenuText=" + this.onClickMenuText + ", onClickMenuImage=" + this.onClickMenuImage + ", onClickMenuHistory=" + this.onClickMenuHistory + ", onConfirmTextEdit=" + this.onConfirmTextEdit + ", onClickCancel=" + this.onClickCancel + ", onClickConfirm=" + this.onClickConfirm + ", onClickMultipleConfirm=" + this.onClickMultipleConfirm + ", onChangeSignAlpha=" + this.onChangeSignAlpha + ", addSignImage=" + this.addSignImage + ", changeSign=" + this.changeSign + ", deleteHistory=" + this.deleteHistory + ")";
    }
}

