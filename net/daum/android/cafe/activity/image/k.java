package net.daum.android.cafe.activity.image;

import ac.d;
import androidx.lifecycle.D0;
import androidx.lifecycle.r0;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Addfiles.Addfile;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.image.ImageItem;
import net.daum.android.cafe.model.image.ImageViewerItem;
import net.daum.android.cafe.util.X;
import net.daum.android.cafe.util.z;

public final class k extends D0 {
    public static final int $stable = 8;
    public final r0 e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final ArrayList i;
    public final ArrayList j;
    public final Mode k;
    public final Comment l;
    public final ArrayList m;
    public final d n;

    public k(r0 r00) {
        A.checkNotNullParameter(r00, "handle");
        super();
        this.e = r00;
        Boolean boolean0 = (Boolean)r00.get("IS_COPY_ENABLED");
        boolean z = true;
        this.f = boolean0 == null ? true : boolean0.booleanValue();
        Boolean boolean1 = (Boolean)r00.get("SHOW_DOWNLOAD_BUTTON");
        if(boolean1 != null) {
            z = boolean1.booleanValue();
        }
        this.g = z;
        Boolean boolean2 = (Boolean)r00.get("IS_FROM_COMMENT");
        this.h = boolean2 == null ? false : boolean2.booleanValue();
        String s = (String)r00.get("IMAGE_ITEM_LIST_KEY");
        String s1 = (String)r00.get("COMMENT_LIST_KEY");
        X x0 = X.INSTANCE;
        ArrayList arrayList0 = (ArrayList)x0.consume(s);
        if(arrayList0 == null) {
            arrayList0 = new ArrayList();
        }
        this.i = arrayList0;
        ArrayList arrayList1 = (ArrayList)x0.consume(s1);
        if(arrayList1 == null) {
            arrayList1 = new ArrayList();
        }
        this.j = arrayList1;
        Mode imageViewerActivity$Mode0 = (Mode)r00.get("MODE");
        if(imageViewerActivity$Mode0 == null) {
            imageViewerActivity$Mode0 = Mode.GALLERY;
        }
        this.k = imageViewerActivity$Mode0;
        this.l = (Comment)r00.get("SELECTED_COMMENT");
        this.m = new ArrayList();
        this.n = new d();
    }

    public final ImageViewerItem getCurrentGalleryItem() {
        return this.getGalleryItem(this.getCurrentIndex());
    }

    public final int getCurrentIndex() {
        Integer integer0 = (Integer)this.e.get("CURRENT_INDEX");
        return integer0 == null ? 0 : ((int)integer0);
    }

    public final String getDataId() {
        return (String)this.e.get("DATAID");
    }

    public final d getFinishEvent() {
        return this.n;
    }

    public final String getFldId() {
        return (String)this.e.get("FLDID");
    }

    public final ImageViewerItem getGalleryItem(int v) {
        return (ImageViewerItem)s0.getOrNull(this.m, v);
    }

    public final List getGalleryItemList() {
        return this.m;
    }

    public final String getGrpCode() {
        return (String)this.e.get("GRPCODE");
    }

    public final Mode getMode() {
        return this.k;
    }

    public final String getPostId() {
        return (String)this.e.get("POSTID");
    }

    public final boolean getShowDownloadButton() {
        return this.g;
    }

    public final Long getTableId() {
        return (Long)this.e.get("TABLEID");
    }

    public final void init() {
        int v = j.$EnumSwitchMapping$0[this.k.ordinal()];
        ArrayList arrayList0 = this.m;
        d d0 = this.n;
        String s = "";
        int v1 = 0;
        if(v != 1 && v != 2) {
            if(v != 3) {
                throw new NoWhenBranchMatchedException();
            }
            ArrayList arrayList1 = this.j;
            Comment comment0 = this.l;
            if(comment0 == null) {
                comment0 = (Comment)s0.getOrNull(arrayList1, 0);
                if(comment0 != null) {
                    s = comment0.seq;
                }
            }
            else {
                s = comment0.seq;
            }
            ArrayList arrayList2 = new ArrayList();
            for(Object object0: arrayList1) {
                Comment comment1 = (Comment)object0;
                if(comment1.getReadable() && (comment1.hasImage() || comment1.hasGifImage()) && !comment1.isDeleted() && !z.isNotShowingImageContent(((Addfile)comment1.addfiles.getAddfile().get(0)).getDownurl()) && !comment1.hasEmoticon()) {
                    arrayList2.add(object0);
                }
            }
            ArrayList arrayList3 = new ArrayList(i0.collectionSizeOrDefault(arrayList2, 10));
            int v2 = 0;
            for(Object object1: arrayList2) {
                if(v2 < 0) {
                    h0.throwIndexOverflow();
                }
                if(A.areEqual(s, ((Comment)object1).seq)) {
                    this.setCurrentIndex(v2);
                }
                String s1 = ((Addfile)((Comment)object1).addfiles.getAddfile().get(0)).getDownurl();
                A.checkNotNullExpressionValue(s1, "getDownurl(...)");
                arrayList3.add(new ImageViewerItem(s1, ((Comment)object1)));
                ++v2;
            }
            if(!arrayList3.isEmpty()) {
                arrayList0.clear();
                arrayList0.addAll(arrayList3);
                return;
            }
            d0.call();
            return;
        }
        int v3 = this.getCurrentIndex();
        ArrayList arrayList4 = this.i;
        ImageItem imageItem0 = (ImageItem)s0.getOrNull(arrayList4, v3);
        if(imageItem0 != null) {
            String s2 = imageItem0.getImageUrl();
            if(s2 != null) {
                s = s2;
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for(Object object2: arrayList4) {
            if(!z.isNotShowingImageContent(((ImageItem)object2).getImageUrl())) {
                arrayList5.add(object2);
            }
        }
        ArrayList arrayList6 = new ArrayList(i0.collectionSizeOrDefault(arrayList5, 10));
        for(Object object3: arrayList5) {
            if(v1 < 0) {
                h0.throwIndexOverflow();
            }
            if(((ImageItem)object3).getImageUrl() != null && A.areEqual(((ImageItem)object3).getImageUrl(), s)) {
                this.setCurrentIndex(v1);
            }
            String s3 = ((ImageItem)object3).getImageUrl();
            A.checkNotNullExpressionValue(s3, "getImageUrl(...)");
            arrayList6.add(new ImageViewerItem(s3, null, 2, null));
            ++v1;
        }
        if(!arrayList6.isEmpty()) {
            arrayList0.clear();
            arrayList0.addAll(arrayList6);
            return;
        }
        d0.call();
    }

    public final boolean isCopyEnabled() {
        return this.f;
    }

    public final boolean isFromComment() {
        return this.h;
    }

    public final void setCurrentIndex(int v) {
        this.e.set("CURRENT_INDEX", v);
    }
}

