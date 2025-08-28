package net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter;

import Ib.Z1;
import Qb.m;
import Qb.z;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.model.image.ImageItem;
import net.daum.android.cafe.v5.presentation.model.OtableCommentAttachment;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ$\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u001B2\f\u0010\u001C\u001A\b\u0012\u0004\u0012\u00020\u001D0\u000FJ\u0016\u0010\u001E\u001A\u00020\u00172\f\u0010\u001C\u001A\b\u0012\u0004\u0012\u00020\u001D0\u000FH\u0002R\u0011\u0010\n\u001A\u00020\u000B¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0017\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00100\u000F¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00100\u0014¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0012¨\u0006\u001F"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/adapter/OtableCommentPhotoLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lnet/daum/android/cafe/databinding/ItemOtableCommentPhotoBinding;", "getBinding", "()Lnet/daum/android/cafe/databinding/ItemOtableCommentPhotoBinding;", "allPhotoViewList", "", "Landroid/widget/ImageView;", "getAllPhotoViewList", "()Ljava/util/List;", "photoViewList", "", "getPhotoViewList", "setPhoto", "", "tableId", "", "postId", "", "list", "Lnet/daum/android/cafe/v5/presentation/model/OtableCommentAttachment;", "prepareSpace", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableCommentPhotoLayout extends ConstraintLayout {
    public static final int $stable = 8;
    public final Z1 b;
    public final List c;
    public final ArrayList d;

    public OtableCommentPhotoLayout(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public OtableCommentPhotoLayout(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public OtableCommentPhotoLayout(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        Z1 z10 = Z1.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(z10, "inflate(...)");
        this.b = z10;
        Iterable iterable0 = h0.listOf(new ImageView[]{z10.ivPhoto1, z10.ivPhoto2, z10.ivPhoto3, z10.ivPhoto4, z10.ivPhoto5, z10.ivPhotoBig1, z10.ivPhotoBig2});
        for(Object object0: iterable0) {
            ViewKt.setGone(((ImageView)object0));
        }
        this.c = (List)iterable0;
        this.d = new ArrayList();
    }

    public OtableCommentPhotoLayout(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final List getAllPhotoViewList() {
        return this.c;
    }

    public final Z1 getBinding() {
        return this.b;
    }

    public final List getPhotoViewList() {
        return this.d;
    }

    public final void setPhoto(long v, String s, List list0) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(list0, "list");
        ViewKt.setVisibleOrGone(this, !list0.isEmpty());
        ArrayList arrayList0 = this.d;
        if(arrayList0.size() != list0.size()) {
            arrayList0.clear();
            List list1 = this.c;
            for(Object object0: list1) {
                ViewKt.setGone(((ImageView)object0));
            }
            switch(list0.size()) {
                case 1: {
                    Object object1 = list1.get(0);
                    A.checkNotNullExpressionValue(object1, "get(...)");
                    arrayList0.add(object1);
                    ViewKt.setInvisible(((View)list1.get(1)));
                    ViewKt.setInvisible(((View)list1.get(2)));
                    break;
                }
                case 2: {
                    Object object2 = list1.get(0);
                    A.checkNotNullExpressionValue(object2, "get(...)");
                    arrayList0.add(object2);
                    Object object3 = list1.get(1);
                    A.checkNotNullExpressionValue(object3, "get(...)");
                    arrayList0.add(object3);
                    ViewKt.setInvisible(((View)list1.get(2)));
                    break;
                }
                case 3: {
                    arrayList0.addAll(list1.subList(0, 3));
                    break;
                }
                case 4: {
                    arrayList0.addAll(h0.listOf(new ImageView[]{list1.get(0), list1.get(1), list1.get(3), list1.get(4)}));
                    ViewKt.setInvisible(((View)list1.get(2)));
                    break;
                }
                case 5: {
                    arrayList0.addAll(h0.listOf(new ImageView[]{list1.get(0), list1.get(1), list1.get(2), list1.get(5), list1.get(6)}));
                }
            }
        }
        for(Object object4: arrayList0) {
            ViewKt.setVisible(((ImageView)object4));
        }
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object5: list0) {
            arrayList1.add(new ImageItem(((OtableCommentAttachment)object5).getImage().getOrigin()));
        }
        ArrayList arrayList2 = new ArrayList(arrayList1);
        int v1 = 0;
        for(Object object6: arrayList0) {
            if(v1 < 0) {
                h0.throwIndexOverflow();
            }
            m.loadImage$default(((ImageView)object6), ((OtableCommentAttachment)list0.get(v1)).getImage().getMedium(), z.Companion.getBorderCrop(), null, null, null, 28, null);
            ((ImageView)object6).setOnClickListener(new f(this, arrayList2, v1, v, s));
            ++v1;
        }
    }
}

