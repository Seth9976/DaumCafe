package net.daum.android.cafe.v5.data.model;

import U7.a;
import net.daum.android.cafe.v5.data.model.home.HomeAdItemDTO;
import net.daum.android.cafe.v5.data.model.home.HomeAllCafePopularArticleItemContentDTO;
import net.daum.android.cafe.v5.data.model.home.HomeBannersContentDTO;
import net.daum.android.cafe.v5.data.model.home.HomeCategoryPopularArticleContentDTO;
import net.daum.android.cafe.v5.data.model.home.HomeCategoryPopularArticleDTO;
import net.daum.android.cafe.v5.data.model.home.HomeHotPlaceContentDTO;
import net.daum.android.cafe.v5.data.model.home.HomeHotPlaceDTO;
import net.daum.android.cafe.v5.data.model.home.HomeItemType;
import net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.ArticleAddFilesDTO;
import net.daum.android.cafe.v5.data.model.home.HomeMyCafePopularArticleItemDTO.HomeMyCafePopularArticleContentDTO;
import net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.Content;

public final class d implements a {
    public final int b;

    public d(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                return TableJoinUniversityConditionOfUserDTO._childSerializers$_anonymous_$0();
            }
            case 1: {
                return TableRestrictedTypeDTO._init_$_anonymous_();
            }
            case 2: {
                return TableRestrictionStatusDTO._childSerializers$_anonymous_();
            }
            case 3: {
                return TableRestrictionStatusDTO._childSerializers$_anonymous_$0();
            }
            case 4: {
                return UniversityDigitalCardDTO._childSerializers$_anonymous_();
            }
            case 5: {
                return UniversityDigitalCardDTO._childSerializers$_anonymous_$0();
            }
            case 6: {
                return UniversityDigitalCardDTO._childSerializers$_anonymous_$1();
            }
            case 7: {
                return UniversityDigitalCardDTO._childSerializers$_anonymous_$2();
            }
            case 8: {
                return UserCommentsDTO._childSerializers$_anonymous_();
            }
            case 9: {
                return UserPostsDTO._childSerializers$_anonymous_();
            }
            case 10: {
                return UserSideMenuDTO._childSerializers$_anonymous_();
            }
            case 11: {
                return UserSideMenuDTO._childSerializers$_anonymous_$3();
            }
            case 12: {
                return UserSideMenuDTO._childSerializers$_anonymous_$4();
            }
            case 13: {
                return VideoInfoResultDTO._childSerializers$_anonymous_();
            }
            case 14: {
                return VideoUploadUrlInfoResultDTO._childSerializers$_anonymous_();
            }
            case 15: {
                return WebViewCommentsDTO._childSerializers$_anonymous_();
            }
            case 16: {
                return WebViewCommentsDTO._childSerializers$_anonymous_$2();
            }
            case 17: {
                return WriteSelectTableDTO._childSerializers$_anonymous_();
            }
            case 18: {
                return WriteSelectTableItemInfoDTO._childSerializers$_anonymous_();
            }
            case 19: {
                return HomeAdItemDTO.b();
            }
            case 20: {
                return HomeAllCafePopularArticleItemContentDTO.a();
            }
            case 21: {
                return HomeBannersContentDTO.a();
            }
            case 22: {
                return HomeCategoryPopularArticleContentDTO.a();
            }
            case 23: {
                return HomeCategoryPopularArticleDTO.a();
            }
            case 24: {
                return HomeHotPlaceContentDTO.a();
            }
            case 25: {
                return HomeHotPlaceDTO.a();
            }
            case 26: {
                return HomeItemType.a();
            }
            case 27: {
                return ArticleAddFilesDTO.a();
            }
            case 28: {
                return HomeMyCafePopularArticleContentDTO.a();
            }
            default: {
                return Content.a();
            }
        }
    }
}

