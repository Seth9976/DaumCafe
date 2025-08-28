package Cc;

import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.model.home.HomeCategoryTypeDTO;
import net.daum.android.cafe.v5.data.model.request.AppHomeMigrationRequestDTO;
import net.daum.android.cafe.v5.data.model.request.CafeRescoreRequestDTO;
import re.b;
import re.f;
import re.o;
import re.s;
import re.t;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001E\u0010\u0002\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001A\u00020\u0007H\'J\u0018\u0010\b\u001A\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\n\u001A\u00020\u000BH\'J\u0018\u0010\f\u001A\b\u0012\u0004\u0012\u00020\r0\u00032\b\b\u0001\u0010\u000E\u001A\u00020\u000FH\'J\u0018\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\r0\u00032\b\b\u0001\u0010\u000E\u001A\u00020\u0011H\'J\u000E\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u000B0\u0003H\'J\u000E\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\r0\u0003H\'J\u000E\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00150\u0003H\'J\u000E\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00170\u0003H\'J\u001E\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\u00170\u00032\u000E\b\u0001\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\u001A0\u0004H\'J,\u0010\u001B\u001A\b\u0012\u0004\u0012\u00020\u001C0\u00032\b\b\u0001\u0010\u001D\u001A\u00020\u001E2\b\b\u0001\u0010\u001F\u001A\u00020 2\b\b\u0001\u0010!\u001A\u00020\u001AH\'J\u0018\u0010\"\u001A\b\u0012\u0004\u0012\u00020#0\u00032\b\b\u0001\u0010$\u001A\u00020\u001AH\'¨\u0006%À\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/v5/data/network/HomeApi;", "", "getAppHome", "Lkotlinx/coroutines/flow/Flow;", "", "Lnet/daum/android/cafe/v5/data/model/home/HomeItemDTO;", "page", "", "getAppHomeQuickIcons", "Lnet/daum/android/cafe/v5/data/model/home/HomeQuickIconsItemDTO$Content;", "clearCache", "", "rescoreQuickIcon", "Lnet/daum/android/cafe/v5/data/model/EmptyDTO;", "param", "Lnet/daum/android/cafe/v5/data/model/request/CafeRescoreRequestDTO;", "migration", "Lnet/daum/android/cafe/v5/data/model/request/AppHomeMigrationRequestDTO;", "checkMigrated", "deleteMigrated", "getTrends", "Lnet/daum/android/cafe/v5/data/model/home/HomeTrendKeywordContentDTO;", "getHotPlaces", "Lnet/daum/android/cafe/v5/data/model/home/HomeHotPlaceContentDTO;", "getHotPlacesWithGrpCodes", "grpCodes", "", "getSpecificCategoryPopularArticle", "Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryPopularArticleContentDTO;", "categoryType", "Lnet/daum/android/cafe/v5/data/model/home/HomeCategoryTypeDTO;", "categoryId", "", "date", "checkCafeMemberExist", "Lnet/daum/android/cafe/v5/data/model/cafe/CafeMemberExistDTO;", "grpId", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface a {
    @f("member/exist")
    h checkCafeMemberExist(@t("grpid") String arg1);

    @f("app-home/quick-icon/migrated")
    h checkMigrated();

    @b("app-home/quick-icon/migrated")
    h deleteMigrated();

    @f("app-home")
    h getAppHome(@t("page") int arg1);

    @f("app-home/quick-icon")
    h getAppHomeQuickIcons(@t("clearCache") boolean arg1);

    @f("hot-place")
    h getHotPlaces();

    @f("hot-place/specific")
    h getHotPlacesWithGrpCodes(@t("grpcodes") List arg1);

    @f("category-popular-article/{categoryType}/{categoryId}/{date}")
    h getSpecificCategoryPopularArticle(@s("categoryType") HomeCategoryTypeDTO arg1, @s("categoryId") long arg2, @s("date") String arg3);

    @f("trend")
    h getTrends();

    @o("app-home/quick-icon/migration")
    h migration(@re.a AppHomeMigrationRequestDTO arg1);

    @o("app-home/quick-icon/rescore")
    h rescoreQuickIcon(@re.a CafeRescoreRequestDTO arg1);
}

