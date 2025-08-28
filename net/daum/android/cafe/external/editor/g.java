package net.daum.android.cafe.external.editor;

import U7.a;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.X;
import kotlinx.serialization.internal.f;
import net.daum.android.cafe.model.OcafeFavoriteGuideLastShown;
import net.daum.android.cafe.model.OcafePostVisit;
import net.daum.android.cafe.model.RecentKeyword;
import net.daum.android.cafe.model.SearchHistory;
import net.daum.android.cafe.v5.data.model.AttachmentTypeDTO;
import net.daum.android.cafe.v5.data.model.BlockedUserResponseDTO;
import net.daum.android.cafe.v5.data.model.CategoryPopularTableTypeDTO;
import net.daum.android.cafe.v5.data.model.CheckCreateOtableLimitDTO;
import net.daum.android.cafe.v5.data.model.CommentTypeDTO;
import net.daum.android.cafe.v5.data.model.CommentWithRepresentationAttachDTO;
import net.daum.android.cafe.v5.data.model.CreatedTableDTO;
import net.daum.android.cafe.v5.data.model.CreatedTablesResponseDTO;
import net.daum.android.cafe.v5.data.model.CredentialCategoryTypeDTO;
import net.daum.android.cafe.v5.data.model.DigitalCardInfoDTO;
import net.daum.android.cafe.v5.data.model.EducationalLevelDTO;
import net.daum.android.cafe.v5.data.model.EmptyDTO;
import net.daum.android.cafe.v5.data.model.ExploreOtableDTO;
import net.daum.android.cafe.v5.data.model.FavoriteTableInfoDTO;
import net.daum.android.cafe.v5.data.model.FavoriteTableTypeDTO;
import net.daum.android.cafe.v5.data.model.GenderConditionDTO;
import net.daum.android.cafe.v5.data.model.HiddenTypesDTO;
import net.daum.android.cafe.v5.data.model.JoinConditionDTO;

public final class g implements a {
    public final int b;

    public g(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                return new CoilBitmapLoader();
            }
            case 1: {
                return new X(I0.INSTANCE, I0.INSTANCE);
            }
            case 2: {
                return null;
            }
            case 3: {
                return new f(I0.INSTANCE);
            }
            case 4: {
                return OcafeFavoriteGuideLastShown.a();
            }
            case 5: {
                return OcafePostVisit.a();
            }
            case 6: {
                return RecentKeyword.a();
            }
            case 7: {
                return SearchHistory.a();
            }
            case 8: {
                return AttachmentTypeDTO.a();
            }
            case 9: {
                return BlockedUserResponseDTO.a();
            }
            case 10: {
                return CategoryPopularTableTypeDTO.a();
            }
            case 11: {
                return CheckCreateOtableLimitDTO.a();
            }
            case 12: {
                return CommentTypeDTO.a();
            }
            case 13: {
                return CommentWithRepresentationAttachDTO.c();
            }
            case 14: {
                return CommentWithRepresentationAttachDTO.a();
            }
            case 15: {
                return CommentWithRepresentationAttachDTO.b();
            }
            case 16: {
                return CreatedTableDTO.b();
            }
            case 17: {
                return CreatedTableDTO.a();
            }
            case 18: {
                return CreatedTableDTO.c();
            }
            case 19: {
                return CreatedTablesResponseDTO.a();
            }
            case 20: {
                return CredentialCategoryTypeDTO.a();
            }
            case 21: {
                return DigitalCardInfoDTO.a();
            }
            case 22: {
                return EducationalLevelDTO.a();
            }
            case 23: {
                return EmptyDTO.a();
            }
            case 24: {
                return ExploreOtableDTO.a();
            }
            case 25: {
                return FavoriteTableInfoDTO.a();
            }
            case 26: {
                return FavoriteTableTypeDTO.a();
            }
            case 27: {
                return GenderConditionDTO.a();
            }
            case 28: {
                return HiddenTypesDTO.a();
            }
            default: {
                return JoinConditionDTO.a();
            }
        }
    }
}

