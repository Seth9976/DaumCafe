package net.daum.android.cafe.v5.data.model.request;

import kotlin.L;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.X;
import kotlinx.serialization.internal.f;
import net.daum.android.cafe.v5.domain.model.BadgeTypeModel;
import net.daum.android.cafe.v5.domain.model.CommentTypeModel;
import net.daum.android.cafe.v5.domain.model.OtableCommentAttachmentModel;
import net.daum.android.cafe.v5.domain.model.OtableCommentAttachmentTypeModel;
import net.daum.android.cafe.v5.domain.model.OtablePostCommentModel;
import net.daum.android.cafe.v5.domain.model.OtableWebViewBestCommentModel;
import net.daum.android.cafe.v5.domain.model.PostOptionsModel;
import net.daum.android.cafe.v5.domain.model.error.BlackImageModel..serializer;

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
                return PostCreateRequestDTO._childSerializers$_anonymous_();
            }
            case 1: {
                return PostModifyRequestDTO._childSerializers$_anonymous_();
            }
            case 2: {
                return SearchCommentSortTypeDTO._init_$_anonymous_();
            }
            case 3: {
                return SearchNameSortTypeDTO._init_$_anonymous_();
            }
            case 4: {
                return SearchPostResultTypeDTO._init_$_anonymous_();
            }
            case 5: {
                return SearchPostSortTypeDTO._init_$_anonymous_();
            }
            case 6: {
                return SearchTargetDTO._init_$_anonymous_();
            }
            case 7: {
                return ShotSearchSortTypeDTO._init_$_anonymous_();
            }
            case 8: {
                return ShotsRequestDTO._childSerializers$_anonymous_();
            }
            case 9: {
                return ShotsRequestDTO._childSerializers$_anonymous_$0();
            }
            case 10: {
                return UniversityConditionRequestDTO._childSerializers$_anonymous_();
            }
            case 11: {
                return UniversityConditionRequestDTO._childSerializers$_anonymous_$0();
            }
            case 12: {
                return L.INSTANCE;
            }
            case 13: {
                return new X(I0.INSTANCE, I0.INSTANCE);
            }
            case 14: {
                return new f(.serializer.INSTANCE);
            }
            case 15: {
                return BadgeTypeModel.a();
            }
            case 16: {
                return CommentTypeModel.a();
            }
            case 17: {
                return OtableCommentAttachmentModel.a();
            }
            case 18: {
                return OtableCommentAttachmentTypeModel.a();
            }
            case 19: {
                return OtablePostCommentModel.b();
            }
            case 20: {
                return OtablePostCommentModel.a();
            }
            case 21: {
                return OtablePostCommentModel.d();
            }
            case 22: {
                return OtablePostCommentModel.c();
            }
            case 23: {
                return OtablePostCommentModel.e();
            }
            case 24: {
                return OtablePostCommentModel.f();
            }
            case 25: {
                return OtableWebViewBestCommentModel.c();
            }
            case 26: {
                return OtableWebViewBestCommentModel.b();
            }
            case 27: {
                return OtableWebViewBestCommentModel.a();
            }
            case 28: {
                return OtableWebViewBestCommentModel.d();
            }
            default: {
                return PostOptionsModel.a();
            }
        }
    }
}

