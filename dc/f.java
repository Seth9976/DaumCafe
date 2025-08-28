package Dc;

import java.util.List;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.model.home.HomeCategoryTypeModel;

public interface f {
    h checkCafeMemberExist(String arg1);

    h getHomeItems(int arg1);

    h getHomeQuickIcons(boolean arg1);

    h getHotPlaces(List arg1);

    h getSpecificCategoryPopularArticle(String arg1, long arg2, HomeCategoryTypeModel arg3);

    h getTrends();
}

