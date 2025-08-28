package Fd;

import A9.b;
import Ib.g3;
import Ib.v3;
import Qb.m;
import Qb.z;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.LinearLayout.LayoutParams;
import android.widget.RelativeLayout;
import com.kakao.emoticon.model.EmoticonViewParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.extension.D;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.model.commentwrite.CommentAttachment.CafeImage;
import net.daum.android.cafe.model.commentwrite.CommentAttachment.Image;
import net.daum.android.cafe.model.commentwrite.CommentAttachment;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.v5.domain.model.error.BlackImageModel;
import net.daum.android.cafe.v5.presentation.model.OtableCommentAttachment.Emoticon;

public final class d extends RelativeLayout {
    public static final int $stable = 8;
    public final g3 b;
    public final ArrayList c;
    public View.OnClickListener d;

    public d(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public d(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public d(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        g3 g30 = g3.inflate(LayoutInflater.from(context0), this);
        A.checkNotNullExpressionValue(g30, "inflate(...)");
        this.b = g30;
        this.c = new ArrayList();
    }

    public d(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final void a(boolean z) {
        g3 g30 = this.b;
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = g30.commentWriterAttachRemove.getLayoutParams();
        A.checkNotNull(viewGroup$LayoutParams0, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        int v = 5;
        ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).topMargin = D.dp2px(((int)(z ? 5 : 14)));
        if(!z) {
            v = 12;
        }
        ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).setMarginEnd(D.dp2px(v));
        g30.commentWriterAttachRemove.setLayoutParams(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0));
        this.setPadding(0, 0, 0, (z ? 0 : z0.dp2px(14)));
    }

    public final void addMultipleAttachImages(List list0) {
        g3 g30;
        A.checkNotNullParameter(list0, "attachments");
        if(!list0.isEmpty()) {
            F9.d d0 = new F9.d(4);
            n0.removeAll(this.c, d0);
            this.c.addAll(list0);
            Context context0 = this.getContext();
            A.checkNotNullExpressionValue(context0, "getContext(...)");
            int v = D.getDimenToPixel(context0, R0.ocafe_comment_attachment_image_width);
            Context context1 = this.getContext();
            A.checkNotNullExpressionValue(context1, "getContext(...)");
            int v1 = D.getDimenToPixel(context1, R0.ocafe_comment_attachment_image_height);
            Iterator iterator0 = list0.iterator();
            for(int v2 = 0; true; ++v2) {
                boolean z = iterator0.hasNext();
                g30 = this.b;
                if(!z) {
                    break;
                }
                Object object0 = iterator0.next();
                if(v2 < 0) {
                    h0.throwIndexOverflow();
                }
                v3 v30 = v3.inflate(LayoutInflater.from(this.getContext()));
                A.checkNotNullExpressionValue(v30, "inflate(...)");
                A.checkNotNullExpressionValue(v30.ivImage, "ivImage");
                String s = ((CommentAttachment)object0).toOcafeImage().getSmall();
                z z1 = new z().centerCrop();
                m.loadBitmap$default(v30.ivImage, s, z1, null, null, 12, null);
                b b0 = new b(this, 1, ((CommentAttachment)object0), v30);
                v30.ivRemove.setOnClickListener(b0);
                LinearLayout.LayoutParams linearLayout$LayoutParams0 = new LinearLayout.LayoutParams(v, v1);
                linearLayout$LayoutParams0.setMarginStart(D.dp2px(2.5));
                g30.llCommentWriterMultiPhotos.addView(v30.getRoot(), linearLayout$LayoutParams0);
            }
            ViewKt.setVisible(g30.svCommentWriterMultiAttachImage);
            ViewKt.setGone(g30.commentWriterAttachImage);
            ViewKt.setGone(g30.commentWriterAttachEmoticon);
            this.a(true);
            ViewKt.setVisible(this);
            a a0 = new a(this, 1);
            g30.svCommentWriterMultiAttachImage.postDelayed(a0, 1000L);
            return;
        }
        ViewKt.setGone(this);
    }

    public final void clear() {
        this.c.clear();
        this.b.llCommentWriterMultiPhotos.removeAllViews();
        ViewKt.setGone(this.b.commentWriterAttachImage);
        ViewKt.setGone(this.b.commentWriterAttachEmoticon);
        ViewKt.setGone(this.b.svCommentWriterMultiAttachImage);
        ViewKt.setGone(this);
    }

    public final List getAllAttachObjects() {
        return this.c;
    }

    public final int getAttachImageCount() {
        ArrayList arrayList0 = this.c;
        int v = 0;
        if(arrayList0 == null || !arrayList0.isEmpty()) {
            for(Object object0: arrayList0) {
                if(((CommentAttachment)object0) instanceof Image) {
                    ++v;
                    if(v < 0) {
                        h0.throwCountOverflow();
                    }
                }
            }
        }
        return v;
    }

    public final g3 getBinding() {
        return this.b;
    }

    public final boolean hasAttach() {
        return !this.c.isEmpty();
    }

    public final boolean hasBlackImages() {
        ArrayList arrayList0 = this.c;
        if(arrayList0 == null || !arrayList0.isEmpty()) {
            for(Object object0: arrayList0) {
                if(((CommentAttachment)object0).isBlackImage()) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    public final void markBlackImages(List list0) {
        A.checkNotNullParameter(list0, "blackImages");
        for(Object object0: this.c) {
            CommentAttachment commentAttachment0 = (CommentAttachment)object0;
            int v = 0;
            Iterator iterator1 = list0.iterator();
            while(true) {
                if(iterator1.hasNext()) {
                    Object object1 = iterator1.next();
                    if(A.areEqual(((BlackImageModel)object1).getUrl(), commentAttachment0.getUrl())) {
                        break;
                    }
                    else {
                        ++v;
                        continue;
                    }
                }
                v = -1;
                break;
            }
            if(v >= 0) {
                commentAttachment0.setBlackImage(true);
            }
        }
        this.postDelayed(new a(this, 0), 500L);
    }

    @Override  // android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewKt.setGone(this);
        this.setBackgroundResource(Q0.dim_page_50);
        this.b.commentWriterAttachImageProgress.setProgressColor(Q0.ic_white);
        this.b.commentWriterAttachEmoticon.enableAutoSoundPlay(true);
        this.setOnTouchListener(new c(0));
    }

    public final void restoreFromOtableAttachments(List list0) {
        L l0;
        A.checkNotNullParameter(list0, "attachments");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            if(object0 instanceof Emoticon) {
                arrayList0.add(object0);
            }
        }
        Emoticon otableCommentAttachment$Emoticon0 = (Emoticon)s0.firstOrNull(arrayList0);
        if(otableCommentAttachment$Emoticon0 == null) {
            l0 = null;
        }
        else {
            this.setEmoticonViewParam(Pb.d.urlToParam(otableCommentAttachment$Emoticon0.getImage().getOrigin()));
            l0 = L.INSTANCE;
        }
        if(l0 == null) {
            ArrayList arrayList1 = new ArrayList();
            for(Object object1: list0) {
                if(object1 instanceof net.daum.android.cafe.v5.presentation.model.OtableCommentAttachment.Image) {
                    arrayList1.add(object1);
                }
            }
            ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(arrayList1, 10));
            for(Object object2: arrayList1) {
                arrayList2.add(new Image(((net.daum.android.cafe.v5.presentation.model.OtableCommentAttachment.Image)object2).getImage().originOrEmpty(), ((net.daum.android.cafe.v5.presentation.model.OtableCommentAttachment.Image)object2).getName(), ((net.daum.android.cafe.v5.presentation.model.OtableCommentAttachment.Image)object2).getSize(), ((net.daum.android.cafe.v5.presentation.model.OtableCommentAttachment.Image)object2).getMimeType()));
            }
            this.addMultipleAttachImages(arrayList2);
        }
    }

    public final void setAttachImage(CommentAttachment commentAttachment0) {
        A.checkNotNullParameter(commentAttachment0, "attachment");
        if(!commentAttachment0.isValidUrl()) {
            return;
        }
        this.c.clear();
        this.c.add(commentAttachment0);
        this.b.commentWriterAttachImageProgress.setProgressing(true);
        A.checkNotNullExpressionValue(this.b.commentWriterAttachImage, "commentWriterAttachImage");
        z z0 = new z().centerCrop();
        Fd.b b0 = new Fd.b(this, 0);
        Fd.b b1 = new Fd.b(this, 1);
        m.loadBitmap(this.b.commentWriterAttachImage, commentAttachment0.getUrl(), z0, b0, b1);
        ViewKt.setVisible(this.b.commentWriterAttachImage);
        ViewKt.setGone(this.b.commentWriterAttachEmoticon);
        ViewKt.setGone(this.b.svCommentWriterMultiAttachImage);
        this.a(false);
        ViewKt.setVisible(this);
    }

    public final void setAttachment(CommentAttachment commentAttachment0) {
        A.checkNotNullParameter(commentAttachment0, "attachment");
        if(commentAttachment0 instanceof net.daum.android.cafe.model.commentwrite.CommentAttachment.Emoticon) {
            this.setEmoticonViewParam(Pb.d.urlToParam(commentAttachment0.getUrl()));
            return;
        }
        if(!(commentAttachment0 instanceof Image) && !(commentAttachment0 instanceof CafeImage)) {
            throw new NoWhenBranchMatchedException();
        }
        this.setAttachImage(commentAttachment0);
    }

    public final void setChildClickListener(View.OnClickListener view$OnClickListener0) {
        A.checkNotNullParameter(view$OnClickListener0, "clickListener");
        this.d = view$OnClickListener0;
        this.b.commentWriterAttachImageProgress.setOnClickListener(view$OnClickListener0);
        this.b.commentWriterAttachRemove.setOnClickListener(view$OnClickListener0);
    }

    public final void setEmoticonViewParam(EmoticonViewParam emoticonViewParam0) {
        A.checkNotNullExpressionValue(this.b.commentWriterAttachImage, "commentWriterAttachImage");
        m.clearImage(this.b.commentWriterAttachImage);
        this.b.llCommentWriterMultiPhotos.removeAllViews();
        this.b.commentWriterAttachImageProgress.setProgressing(false);
        this.c.clear();
        String s = Pb.d.paramToUrl(emoticonViewParam0);
        A.checkNotNullExpressionValue(s, "paramToUrl(...)");
        net.daum.android.cafe.model.commentwrite.CommentAttachment.Emoticon commentAttachment$Emoticon0 = new net.daum.android.cafe.model.commentwrite.CommentAttachment.Emoticon(s);
        this.c.add(commentAttachment$Emoticon0);
        this.b.commentWriterAttachEmoticon.loadEmoticon(emoticonViewParam0, null);
        ViewKt.setVisible(this.b.commentWriterAttachEmoticon);
        ViewKt.setGone(this.b.commentWriterAttachImage);
        ViewKt.setGone(this.b.svCommentWriterMultiAttachImage);
        this.a(false);
        ViewKt.setVisible(this);
    }

    public final void showIfHasAttach() {
        if(this.hasAttach()) {
            ViewKt.setVisible(this);
        }
    }
}

