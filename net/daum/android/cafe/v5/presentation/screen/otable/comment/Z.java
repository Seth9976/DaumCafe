package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.photo.UploadedPhotoExtra;
import net.daum.android.cafe.extension.Y;
import net.daum.android.cafe.model.commentwrite.CommentAttachment.Image;

public final class z implements net.daum.android.cafe.activity.photo.z {
    public final OtableCommentWriterViewDelegator a;

    public z(OtableCommentWriterViewDelegator otableCommentWriterViewDelegator0) {
        super();
        this.a = otableCommentWriterViewDelegator0;
    }

    @Override  // net.daum.android.cafe.activity.photo.z
    public void onFailed(int v) {
        Y.toast(Z0.ResizePhotoException_attach_fail);
    }

    @Override  // net.daum.android.cafe.activity.photo.z
    public void onSucceed(List list0, List list1) {
        A.checkNotNullParameter(list0, "urlList");
        A.checkNotNullParameter(list1, "pickPhotoExtras");
        OtableCommentWriterView otableCommentWriterView0 = this.a.getCommentWriter();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list1) {
            if(object0 instanceof UploadedPhotoExtra) {
                arrayList0.add(object0);
            }
        }
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
        for(Object object1: arrayList0) {
            arrayList1.add(new Image(((UploadedPhotoExtra)object1).getUrl(), ((UploadedPhotoExtra)object1).getFileName(), ((UploadedPhotoExtra)object1).getFileSize(), ((UploadedPhotoExtra)object1).getMimeType()));
        }
        otableCommentWriterView0.attachImages(arrayList1);
    }
}

