package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import Dd.b;
import Fd.d;
import Ib.w3;
import android.content.Context;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.compose.ui.contentcapture.a;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.J;
import com.kakao.emoticon.ui.KeyboardDetectorLayout;
import java.util.Arrays;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.z;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.k;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.j0;
import net.daum.android.cafe.v5.presentation.model.OtableCommentWriter;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;
import net.daum.android.cafe.v5.presentation.model.request.CommentRequest.Create;
import net.daum.android.cafe.v5.presentation.model.request.CommentRequest.Modify;
import net.daum.android.cafe.v5.presentation.model.request.CommentRequest.Reply;
import net.daum.android.cafe.v5.presentation.model.request.CommentRequest;
import y6.f;

@Metadata(d1 = {"\u0000\u009C\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001A\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001lB\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\u0004\b\b\u0010\tJ\b\u0010>\u001A\u00020?H\u0014J\u0006\u0010@\u001A\u00020?J\u0006\u0010A\u001A\u00020?J\u000E\u0010B\u001A\u0002012\u0006\u0010C\u001A\u00020DJ\u0010\u0010E\u001A\u00020?2\u0006\u0010F\u001A\u00020GH\u0002J\b\u0010H\u001A\u00020?H\u0002J\b\u0010I\u001A\u00020JH\u0002J\u0006\u0010K\u001A\u00020LJ\b\u0010M\u001A\u00020?H\u0002J\u0010\u0010N\u001A\u00020?2\u0006\u0010O\u001A\u000201H\u0002J\u0010\u0010P\u001A\u00020?2\u0006\u0010Q\u001A\u000201H\u0002J\b\u0010R\u001A\u00020?H\u0002J\b\u0010S\u001A\u00020?H\u0002J\u0006\u0010T\u001A\u00020?J\b\u0010U\u001A\u00020?H\u0002J\b\u0010V\u001A\u00020?H\u0002J\u0006\u0010W\u001A\u00020?J\u000E\u0010X\u001A\u00020?2\u0006\u0010Y\u001A\u000201J\u0006\u0010Z\u001A\u000201J\u0010\u0010[\u001A\u00020?2\u0006\u0010T\u001A\u000201H\u0002J\u000E\u0010\\\u001A\u00020?2\u0006\u0010T\u001A\u000201J\u0006\u0010]\u001A\u00020?J\u0006\u0010^\u001A\u00020?J\u0006\u0010_\u001A\u00020?J\b\u0010`\u001A\u00020?H\u0002J\b\u0010a\u001A\u000201H\u0002J\u000E\u0010b\u001A\u00020?2\u0006\u0010c\u001A\u000201J\u0006\u0010d\u001A\u00020\u0007J\u0014\u0010e\u001A\u00020?2\f\u0010f\u001A\b\u0012\u0004\u0012\u00020h0gJ\u0014\u0010i\u001A\u00020?2\f\u0010j\u001A\b\u0012\u0004\u0012\u00020k0gR\u000E\u0010\n\u001A\u00020\u000BX\u0082.\u00A2\u0006\u0002\n\u0000R\u001E\u0010\f\u001A\u00020\r8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u000E\u0010\u000F\"\u0004\b\u0010\u0010\u0011R\u001B\u0010\u0012\u001A\u00020\u00138BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0016\u0010\u0017\u001A\u0004\b\u0014\u0010\u0015R\u001B\u0010\u0018\u001A\u00020\u00198BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u001C\u0010\u0017\u001A\u0004\b\u001A\u0010\u001BR\u001E\u0010\u001D\u001A\u00020\u001E8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001F\u0010 \"\u0004\b!\u0010\"R/\u0010%\u001A\u0004\u0018\u00010$2\b\u0010#\u001A\u0004\u0018\u00010$8F@FX\u0086\u008E\u0002\u00A2\u0006\u0012\n\u0004\b*\u0010+\u001A\u0004\b&\u0010\'\"\u0004\b(\u0010)R/\u0010,\u001A\u0004\u0018\u00010$2\b\u0010#\u001A\u0004\u0018\u00010$8F@FX\u0086\u008E\u0002\u00A2\u0006\u0012\n\u0004\b/\u0010+\u001A\u0004\b-\u0010\'\"\u0004\b.\u0010)R\u000E\u00100\u001A\u000201X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001C\u00102\u001A\u0004\u0018\u000103X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b4\u00105\"\u0004\b6\u00107R\u001C\u00108\u001A\u0004\u0018\u000109X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b:\u0010;\"\u0004\b<\u0010=\u00A8\u0006m"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentWriterView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "attachLayout", "Lnet/daum/android/cafe/widget/commentwriter/view/CommentAttachLayout;", "fragment", "Landroidx/fragment/app/Fragment;", "getFragment", "()Landroidx/fragment/app/Fragment;", "setFragment", "(Landroidx/fragment/app/Fragment;)V", "binding", "Lnet/daum/android/cafe/databinding/ViewOtableCommentWriterBinding;", "getBinding", "()Lnet/daum/android/cafe/databinding/ViewOtableCommentWriterBinding;", "binding$delegate", "Lkotlin/Lazy;", "keyboardEmoticonManager", "Lcom/kakao/emoticon/ui/KeyboardEmoticonManager;", "getKeyboardEmoticonManager", "()Lcom/kakao/emoticon/ui/KeyboardEmoticonManager;", "keyboardEmoticonManager$delegate", "inputManager", "Landroid/view/inputmethod/InputMethodManager;", "getInputManager", "()Landroid/view/inputmethod/InputMethodManager;", "setInputManager", "(Landroid/view/inputmethod/InputMethodManager;)V", "<set-?>", "Lnet/daum/android/cafe/v5/presentation/model/OtablePostComment;", "parentComment", "getParentComment", "()Lnet/daum/android/cafe/v5/presentation/model/OtablePostComment;", "setParentComment", "(Lnet/daum/android/cafe/v5/presentation/model/OtablePostComment;)V", "parentComment$delegate", "Lkotlin/properties/ReadWriteProperty;", "originComment", "getOriginComment", "setOriginComment", "originComment$delegate", "currentEditStateWriting", "", "commentWriteViewStateListener", "Lnet/daum/android/cafe/widget/commentwriter/listener/CommentWriteViewStateListener;", "getCommentWriteViewStateListener", "()Lnet/daum/android/cafe/widget/commentwriter/listener/CommentWriteViewStateListener;", "setCommentWriteViewStateListener", "(Lnet/daum/android/cafe/widget/commentwriter/listener/CommentWriteViewStateListener;)V", "listener", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentWriterView$Listener;", "getListener", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentWriterView$Listener;", "setListener", "(Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentWriterView$Listener;)V", "onAttachedToWindow", "", "initView", "clearInput", "needToConfirmToChangingReplyTarget", "targetCommentId", "", "applyHintTextSize", "s", "", "initAttachLayout", "createCommentRequest", "Lnet/daum/android/cafe/v5/presentation/model/request/CommentRequest;", "createEmoticonListener", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/KeyboardEmoticonListener;", "updateSubmitButtonState", "updateEditState", "isWriting", "submitButtonEnabled", "enabled", "updateAllViewState", "updateStateTextView", "show", "toggleKeyboard", "writeViewStateToShow", "requestEditTextFocus", "showKeyboard", "isImmediately", "ifShowingThenHide", "stateDispatch", "display", "fold", "hideKeyboard", "resetFieldData", "resetViews", "isSubmitProgressing", "setSubmitProgress", "isProgressing", "getAttachImageCount", "attachImages", "imageList", "", "Lnet/daum/android/cafe/model/commentwrite/CommentAttachment;", "markBlackImages", "blackImages", "Lnet/daum/android/cafe/v5/domain/model/error/BlackImageModel;", "Listener", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableCommentWriterView extends h {
    public static final int $stable;
    public d d;
    public final l e;
    public final l f;
    public J fragment;
    public final s g;
    public final t h;
    public boolean i;
    public InputMethodManager inputManager;
    public b j;
    public p k;
    public static final z[] l;

    static {
        OtableCommentWriterView.l = new z[]{a.z(OtableCommentWriterView.class, "parentComment", "getParentComment()Lnet/daum/android/cafe/v5/presentation/model/OtablePostComment;", 0), a.z(OtableCommentWriterView.class, "originComment", "getOriginComment()Lnet/daum/android/cafe/v5/presentation/model/OtablePostComment;", 0)};
        OtableCommentWriterView.$stable = 8;
    }

    public OtableCommentWriterView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public OtableCommentWriterView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public OtableCommentWriterView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        if(!this.isInEditMode() && !this.c) {
            this.c = true;
            ((j0)(((D)this.generatedComponent()))).injectOtableCommentWriterView(this);
        }
        this.e = n.lazy(new U(2, context0, this));
        this.f = n.lazy(new net.daum.android.cafe.v5.presentation.screen.otable.comment.l(this, 0));
        this.g = new s(null, this);
        this.h = new t(null, this);
    }

    public OtableCommentWriterView(Context context0, AttributeSet attributeSet0, int v, int v1, kotlin.jvm.internal.s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public static L a(OtableCommentWriterView otableCommentWriterView0) {
        if(otableCommentWriterView0.e()) {
            return L.INSTANCE;
        }
        if(otableCommentWriterView0.getKeyboardEmoticonManager().isShowing()) {
            otableCommentWriterView0.getKeyboardEmoticonManager().hide();
            otableCommentWriterView0.i();
            otableCommentWriterView0.showKeyboard(true);
        }
        else {
            otableCommentWriterView0.getKeyboardEmoticonManager().show();
        }
        net.daum.android.cafe.external.tiara.t.click$default(Section.table, Page.comment_write, Layer.emoticon_add_btn, null, null, null, 56, null);
        return L.INSTANCE;
    }

    public static final void access$applyHintTextSize(OtableCommentWriterView otableCommentWriterView0, CharSequence charSequence0) {
        w3 w30 = otableCommentWriterView0.getBinding();
        A.checkNotNullExpressionValue(w30.commentWriterEditContent, "commentWriterEditContent");
        net.daum.android.cafe.extension.s.applyHintTextSize$default(w30.commentWriterEditContent, charSequence0, Z0.OtableCommentsActivity_hint, 0.0f, 0, 0.0f, 28, null);
    }

    public static final void access$updateEditState(OtableCommentWriterView otableCommentWriterView0, boolean z) {
        if(otableCommentWriterView0.i != z) {
            otableCommentWriterView0.i = z;
            otableCommentWriterView0.f(z);
            otableCommentWriterView0.g();
        }
    }

    public final void attachImages(List list0) {
        A.checkNotNullParameter(list0, "imageList");
        d d0 = this.d;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("attachLayout");
            d0 = null;
        }
        d0.addMultipleAttachImages(list0);
        this.showKeyboard(false);
        this.h();
        this.g();
    }

    public static w3 b(Context context0, OtableCommentWriterView otableCommentWriterView0) {
        w3 w30 = w3.inflate(LayoutInflater.from(k.scanForActivity(context0)), otableCommentWriterView0, true);
        otableCommentWriterView0.getKeyboardEmoticonManager().inflateEmoticonLayout(w30.emoticonLayout);
        A.checkNotNullExpressionValue(w30, "apply(...)");
        return w30;
    }

    public static void c(OtableCommentWriterView otableCommentWriterView0) {
        if(otableCommentWriterView0.getContext() != null) {
            otableCommentWriterView0.getBinding().commentWriterEditContent.requestFocus();
            otableCommentWriterView0.getInputManager().showSoftInput(otableCommentWriterView0.getBinding().commentWriterEditContent, 1);
        }
    }

    public final void clearInput() {
        this.getBinding().commentWriterEditContent.setText("");
    }

    public final j createEmoticonListener() {
        return new q(this);
    }

    public final CommentRequest d() {
        String s2;
        String s = this.getBinding().commentWriterEditContent.getText().toString();
        d d0 = this.d;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("attachLayout");
            d0 = null;
        }
        List list0 = d0.getAllAttachObjects();
        OtablePostComment otablePostComment0 = this.getParentComment();
        if(otablePostComment0 == null) {
            s2 = "0";
        }
        else {
            String s1 = otablePostComment0.getCommentId();
            s2 = s1 == null ? "0" : s1;
        }
        if(this.getOriginComment() != null) {
            OtablePostComment otablePostComment1 = this.getOriginComment();
            A.checkNotNull(otablePostComment1);
            return new Modify(otablePostComment1.getCommentId(), s, list0, s2, false, 16, null);
        }
        return !A.areEqual(s2, "0") ? new Reply(s, list0, s2, false, 8, null) : new Create(s, list0, false, 4, null);
    }

    public final void display(boolean z) {
        this.setVisibility((z ? 0 : 8));
        if(z) {
            b b0 = this.j;
            if(b0 != null) {
                b0.onShow();
            }
        }
        else {
            b b1 = this.j;
            if(b1 != null) {
                b1.onHide();
            }
        }
        if(!z) {
            this.fold();
            this.resetFieldData();
            this.f(false);
            this.getBinding().commentWriterEditContent.getText().clear();
            d d0 = this.d;
            if(d0 == null) {
                A.throwUninitializedPropertyAccessException("attachLayout");
                d0 = null;
            }
            d0.clear();
        }
    }

    public final boolean e() {
        return this.getBinding().commentWriterSubmit.isProgressing();
    }

    public final void f(boolean z) {
        this.getBinding().commentWriterSubmitText.setEnabled(z);
        this.getBinding().commentWriterSubmitText.setTypeface((z ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT));
    }

    public final void fold() {
        this.hideKeyboard();
        ViewKt.setGone(this.getBinding().emoticonLayout);
        this.getBinding().commentWriterImageEmoticon.setImageResource(S0.ico_56_emoticon_off);
    }

    public final void g() {
        String s2;
        String s;
        boolean z = false;
        boolean z1 = this.getOriginComment() != null;
        OtablePostComment otablePostComment0 = this.getParentComment();
        if(otablePostComment0 == null) {
            s = null;
        }
        else {
            OtableCommentWriter otableCommentWriter0 = otablePostComment0.getWriter();
            s = otableCommentWriter0 == null ? null : otableCommentWriter0.getNickname();
        }
        boolean z2 = s == null || s.length() == 0;
        TextView textView0 = this.getBinding().commentWriterTextState;
        if(!z2 || z1) {
            z = true;
        }
        textView0.setClickable(z);
        if(!z2) {
            TextView textView1 = this.getBinding().commentWriterTextState;
            OtablePostComment otablePostComment1 = this.getParentComment();
            if(otablePostComment1 == null) {
                s2 = "";
            }
            else {
                OtableCommentWriter otableCommentWriter1 = otablePostComment1.getWriter();
                if(otableCommentWriter1 == null) {
                    s2 = "";
                }
                else {
                    String s1 = otableCommentWriter1.getNickname();
                    if(s1 == null) {
                        s2 = "";
                    }
                    else {
                        Spanned spanned0 = net.daum.android.cafe.extension.U.fromHtml$default(s1, null, 1, null);
                        if(spanned0 == null) {
                            s2 = "";
                        }
                        else {
                            s2 = spanned0.toString();
                            if(s2 == null) {
                                s2 = "";
                            }
                        }
                    }
                }
            }
            String s3 = String.format("@%s", Arrays.copyOf(new Object[]{s2}, 1));
            A.checkNotNullExpressionValue(s3, "format(...)");
            textView1.setText(s3);
            return;
        }
        int v = Z0.CommentWriter_state_default;
        if(z1) {
            v = Z0.CommentWriter_state_editing;
        }
        else if(this.i) {
            v = Z0.CommentWriter_state_writing;
        }
        this.getBinding().commentWriterTextState.setText(v);
    }

    public final int getAttachImageCount() {
        d d0 = this.d;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("attachLayout");
            d0 = null;
        }
        return d0.getAttachImageCount();
    }

    private final w3 getBinding() {
        return (w3)this.e.getValue();
    }

    public final b getCommentWriteViewStateListener() {
        return this.j;
    }

    public final J getFragment() {
        J j0 = this.fragment;
        if(j0 != null) {
            return j0;
        }
        A.throwUninitializedPropertyAccessException("fragment");
        return null;
    }

    public final InputMethodManager getInputManager() {
        InputMethodManager inputMethodManager0 = this.inputManager;
        if(inputMethodManager0 != null) {
            return inputMethodManager0;
        }
        A.throwUninitializedPropertyAccessException("inputManager");
        return null;
    }

    private final U6.p getKeyboardEmoticonManager() {
        return (U6.p)this.f.getValue();
    }

    public final p getListener() {
        return this.k;
    }

    public final OtablePostComment getOriginComment() {
        return (OtablePostComment)this.h.getValue(this, OtableCommentWriterView.l[1]);
    }

    public final OtablePostComment getParentComment() {
        return (OtablePostComment)this.g.getValue(this, OtableCommentWriterView.l[0]);
    }

    public final void h() {
        boolean z;
        d d0 = null;
        if(net.daum.android.cafe.util.z.isNotEmpty(this.getBinding().commentWriterEditContent.getText().toString())) {
        label_9:
            d d2 = this.d;
            if(d2 == null) {
                A.throwUninitializedPropertyAccessException("attachLayout");
            }
            else {
                d0 = d2;
            }
            z = !d0.hasBlackImages();
        }
        else {
            d d1 = this.d;
            if(d1 == null) {
                A.throwUninitializedPropertyAccessException("attachLayout");
                d1 = null;
            }
            if(!d1.hasAttach()) {
                z = false;
                this.f(z);
                this.i = z;
                return;
            }
            goto label_9;
        }
        this.f(z);
        this.i = z;
    }

    public final void hideKeyboard() {
        this.getInputManager().hideSoftInputFromWindow(this.getBinding().commentWriterEditContent.getWindowToken(), 0);
    }

    public final void i() {
        net.daum.android.cafe.extension.z.hideIfShowing(this.getKeyboardEmoticonManager());
        d d0 = this.d;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("attachLayout");
            d0 = null;
        }
        d0.showIfHasAttach();
    }

    public final boolean ifShowingThenHide() {
        if(ViewKt.isVisible(this)) {
            this.display(false);
            return true;
        }
        return false;
    }

    public final void initView() {
        this.setDuplicateParentStateEnabled(false);
        this.setBackgroundResource(S0.selector_white_selected_bgmyitem);
        w3 w30 = this.getBinding();
        A.checkNotNullExpressionValue(w30.commentWriterEditContent, "commentWriterEditContent");
        net.daum.android.cafe.extension.s.applyHintTextSize$default(w30.commentWriterEditContent, "", Z0.OtableCommentsActivity_hint, 0.0f, 0, 0.0f, 28, null);
        w3 w31 = this.getBinding();
        A.checkNotNullExpressionValue(w31.commentWriterEditContent, "commentWriterEditContent");
        r r0 = new r(this);
        w31.commentWriterEditContent.addTextChangedListener(r0);
        w3 w32 = this.getBinding();
        A.checkNotNullExpressionValue(w32.commentWriterEditContent, "commentWriterEditContent");
        w6.a a0 = f.focusChanges(w32.commentWriterEditContent);
        A.checkExpressionValueIsNotNull(a0, "RxView.focusChanges(this)");
        a0.subscribe(new o(new net.daum.android.cafe.v5.presentation.screen.otable.comment.n(this, 0), 0));
        w3 w33 = this.getBinding();
        A.checkNotNullExpressionValue(w33.commentWriterTextState, "commentWriterTextState");
        boolean z = this.getBinding().commentWriterTextState.isClickable();
        net.daum.android.cafe.v5.presentation.screen.otable.comment.l l0 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.l(this, 1);
        ViewKt.onClick$default(w33.commentWriterTextState, 0L, 0, false, z, false, l0, 23, null);
        w3 w34 = this.getBinding();
        A.checkNotNullExpressionValue(w34.commentWriterImagePhoto, "commentWriterImagePhoto");
        net.daum.android.cafe.v5.presentation.screen.otable.comment.l l1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.l(this, 2);
        ViewKt.onClick$default(w34.commentWriterImagePhoto, 0L, 0, false, false, false, l1, 0x1F, null);
        w3 w35 = this.getBinding();
        A.checkNotNullExpressionValue(w35.commentWriterEditContent, "commentWriterEditContent");
        net.daum.android.cafe.v5.presentation.screen.otable.comment.l l2 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.l(this, 3);
        ViewKt.onClick$default(w35.commentWriterEditContent, 0L, 0, false, false, false, l2, 0x1F, null);
        w3 w36 = this.getBinding();
        A.checkNotNullExpressionValue(w36.commentWriterImageEmoticon, "commentWriterImageEmoticon");
        net.daum.android.cafe.v5.presentation.screen.otable.comment.l l3 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.l(this, 4);
        ViewKt.onClick$default(w36.commentWriterImageEmoticon, 0L, 0, false, false, false, l3, 0x1F, null);
        w3 w37 = this.getBinding();
        A.checkNotNullExpressionValue(w37.commentWriterSubmitText, "commentWriterSubmitText");
        net.daum.android.cafe.v5.presentation.screen.otable.comment.l l4 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.l(this, 5);
        ViewKt.onClick$default(w37.commentWriterSubmitText, 0L, 0, false, false, false, l4, 0x1F, null);
    }

    public final void markBlackImages(List list0) {
        A.checkNotNullParameter(list0, "blackImages");
        if(!list0.isEmpty()) {
            d d0 = this.d;
            if(d0 == null) {
                A.throwUninitializedPropertyAccessException("attachLayout");
                d0 = null;
            }
            d0.markBlackImages(s0.toMutableList(list0));
        }
        this.h();
        this.hideKeyboard();
    }

    public final boolean needToConfirmToChangingReplyTarget(String s) {
        A.checkNotNullParameter(s, "targetCommentId");
        if(this.getParentComment() != null) {
            OtablePostComment otablePostComment0 = this.getParentComment();
            if(A.areEqual((otablePostComment0 == null ? null : otablePostComment0.getCommentId()), s)) {
                return false;
            }
        }
        Editable editable0 = this.getBinding().commentWriterEditContent.getText();
        A.checkNotNullExpressionValue(editable0, "getText(...)");
        return editable0.length() > 0;
    }

    @Override  // android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.initView();
        ViewParent viewParent0 = this.getParent();
        A.checkNotNull(viewParent0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        Context context0 = this.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        d d0 = new d(context0, null, 0, 6, null);
        this.d = d0;
        d0.setId(T0.attached_layout);
        for(Object object0: ViewGroupKt.getChildren(((ConstraintLayout)viewParent0))) {
            View view0 = (View)object0;
            if(view0 instanceof KeyboardDetectorLayout && ((KeyboardDetectorLayout)view0).getId() == -1) {
                ((KeyboardDetectorLayout)view0).setId(T0.keyboard_detector_layout);
            }
        }
        d d1 = this.d;
        d d2 = null;
        if(d1 == null) {
            A.throwUninitializedPropertyAccessException("attachLayout");
            d1 = null;
        }
        ((ConstraintLayout)viewParent0).addView(d1);
        androidx.constraintlayout.widget.r r0 = new androidx.constraintlayout.widget.r();
        r0.clone(((ConstraintLayout)viewParent0));
        d d3 = this.d;
        if(d3 == null) {
            A.throwUninitializedPropertyAccessException("attachLayout");
            d3 = null;
        }
        r0.connect(d3.getId(), 6, 0, 6);
        d d4 = this.d;
        if(d4 == null) {
            A.throwUninitializedPropertyAccessException("attachLayout");
            d4 = null;
        }
        r0.connect(d4.getId(), 7, 0, 7);
        d d5 = this.d;
        if(d5 == null) {
            A.throwUninitializedPropertyAccessException("attachLayout");
            d5 = null;
        }
        r0.connect(d5.getId(), 4, this.getId(), 3);
        r0.applyTo(((ConstraintLayout)viewParent0));
        d d6 = this.d;
        if(d6 == null) {
            A.throwUninitializedPropertyAccessException("attachLayout");
        }
        else {
            d2 = d6;
        }
        d2.setChildClickListener(new net.daum.android.cafe.v5.presentation.screen.otable.comment.k(this));
        this.h();
        this.g();
    }

    public final void requestEditTextFocus() {
        this.getBinding().commentWriterEditContent.requestFocus();
    }

    public final void resetFieldData() {
        this.setParentComment(null);
        this.setOriginComment(null);
        this.i = false;
    }

    public final void setCommentWriteViewStateListener(b b0) {
        this.j = b0;
    }

    public final void setFragment(J j0) {
        A.checkNotNullParameter(j0, "<set-?>");
        this.fragment = j0;
    }

    public final void setInputManager(InputMethodManager inputMethodManager0) {
        A.checkNotNullParameter(inputMethodManager0, "<set-?>");
        this.inputManager = inputMethodManager0;
    }

    public final void setListener(p p0) {
        this.k = p0;
    }

    public final void setOriginComment(OtablePostComment otablePostComment0) {
        this.h.setValue(this, OtableCommentWriterView.l[1], otablePostComment0);
    }

    public final void setParentComment(OtablePostComment otablePostComment0) {
        this.g.setValue(this, OtableCommentWriterView.l[0], otablePostComment0);
    }

    public final void setSubmitProgress(boolean z) {
        this.getBinding().commentWriterSubmit.setProgressing(z);
    }

    public final void show() {
        this.getKeyboardEmoticonManager().show();
    }

    public final void showKeyboard(boolean z) {
        this.postDelayed(new m(this, 0), (z ? 0L : 100L));
    }
}

