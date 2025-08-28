package zb;

import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.write.AttachableImage;
import net.daum.android.cafe.model.write.WriteArticleSettingInfo;

public interface d {
    void goToEditPhoto(AttachableImage arg1);

    void goToWriteArticleSetting(WriteArticleSettingInfo arg1);

    void onSelectBoard(Board arg1);

    void previewPhoto(AttachableImage arg1);

    void requestArticleTemplateBoard(String arg1);

    void saveTempWriteArticle(boolean arg1);

    void startPickPhotoActivity(int arg1);

    void startTempWriteArticleListActivity();
}

