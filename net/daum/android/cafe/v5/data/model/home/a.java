package net.daum.android.cafe.v5.data.model.home;

import net.daum.android.cafe.v5.data.model.request.AppHomeMigrationIconDTO;
import net.daum.android.cafe.v5.data.model.request.AppHomeMigrationIconType;
import net.daum.android.cafe.v5.data.model.request.AppHomeMigrationRequestDTO;
import net.daum.android.cafe.v5.data.model.request.CafeRescoreFactorDTO;
import net.daum.android.cafe.v5.data.model.request.CafeRescoreFactorDataDTO;
import net.daum.android.cafe.v5.data.model.request.CafeRescoreRequestDTO;
import net.daum.android.cafe.v5.data.model.request.CommentCreateRequestDTO;
import net.daum.android.cafe.v5.data.model.request.CredentialCategoryRequestDTO;
import net.daum.android.cafe.v5.data.model.request.EducationalLevelRequestDTO;
import net.daum.android.cafe.v5.data.model.request.GenderConditionRequestDTO;
import net.daum.android.cafe.v5.data.model.request.GetExploreCategoryTablesRequest;
import net.daum.android.cafe.v5.data.model.request.GetExplorePopularTablesRequest;
import net.daum.android.cafe.v5.data.model.request.JoinConditionRequestDTO;
import net.daum.android.cafe.v5.data.model.request.OtableBlackRequestDTO;

public final class a implements U7.a {
    public final int b;

    public a(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                return UnknownQuickIcon._init_$_anonymous_();
            }
            case 1: {
                return UnknownIcon._init_$_anonymous_();
            }
            case 2: {
                return Cafe._childSerializers$_anonymous_();
            }
            case 3: {
                return Content._childSerializers$_anonymous_();
            }
            case 4: {
                return Recommend._childSerializers$_anonymous_();
            }
            case 5: {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content._childSerializers$_anonymous_();
            }
            case 6: {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content._childSerializers$_anonymous_$3();
            }
            case 7: {
                return net.daum.android.cafe.v5.data.model.home.HomeRecommendFanCafeItemDTO.Content._childSerializers$_anonymous_$4();
            }
            case 8: {
                return RecommendFanCafe._childSerializers$_anonymous_();
            }
            case 9: {
                return StarArticle._childSerializers$_anonymous_();
            }
            case 10: {
                return HomeRecommendTableContentDTO._childSerializers$_anonymous_();
            }
            case 11: {
                return HomeRecommendTableDTO._childSerializers$_anonymous_();
            }
            case 12: {
                return HomeTopUnknownItemDTO._init_$_anonymous_();
            }
            case 13: {
                return HomeTrendKeywordContentDTO._childSerializers$_anonymous_();
            }
            case 14: {
                return AppHomeMigrationIconDTO.a();
            }
            case 15: {
                return AppHomeMigrationIconType.a();
            }
            case 16: {
                return AppHomeMigrationRequestDTO.a();
            }
            case 17: {
                return CafeRescoreFactorDTO.a();
            }
            case 18: {
                return CafeRescoreFactorDTO.b();
            }
            case 19: {
                return CafeRescoreFactorDataDTO.a();
            }
            case 20: {
                return CafeRescoreFactorDataDTO.b();
            }
            case 21: {
                return CafeRescoreRequestDTO.a();
            }
            case 22: {
                return CommentCreateRequestDTO.a();
            }
            case 23: {
                return CredentialCategoryRequestDTO.a();
            }
            case 24: {
                return EducationalLevelRequestDTO.a();
            }
            case 25: {
                return GenderConditionRequestDTO.a();
            }
            case 26: {
                return GetExploreCategoryTablesRequest.a();
            }
            case 27: {
                return GetExplorePopularTablesRequest.a();
            }
            case 28: {
                return JoinConditionRequestDTO.a();
            }
            default: {
                return OtableBlackRequestDTO.a();
            }
        }
    }
}

