package Cb;

import net.daum.android.cafe.model.write.AttachableImage;
import net.daum.android.cafe.model.write.WritableData;
import zb.a;

public interface g extends a {
    boolean isUpdateArticleMode();

    @Override  // zb.a
    void onDeleteClick(Cb.a arg1);

    @Override  // zb.a
    void onEmptySpaceClick(Cb.a arg1, boolean arg2);

    void onImageEditClick(AttachableImage arg1);

    @Override  // zb.a
    void onPreviewClick(WritableData arg1);

    @Override  // zb.a
    void onThumbClick();
}

