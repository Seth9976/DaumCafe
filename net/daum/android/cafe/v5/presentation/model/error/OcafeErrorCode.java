package net.daum.android.cafe.v5.presentation.model.error;

import U7.p;
import android.text.SpannableString;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.v5.domain.base.B;
import net.daum.android.cafe.v5.domain.base.g;
import net.daum.android.cafe.v5.domain.base.m;
import net.daum.android.cafe.v5.domain.base.q;
import net.daum.android.cafe.v5.domain.base.x;
import net.daum.android.cafe.v5.domain.model.OcafeProfileModel;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 +2\u00020\u0001:(\u0004\u0005\u0006\u0007\b\t\n\u000B\f\r\u000E\u000F\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001A\u001B\u001C\u001D\u001E\u001F !\"#$%&\'()*+B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\',-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQR¨\u0006S"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "", "<init>", "()V", "NetworkError", "OldCafeError", "MovieInfoExtractNotComplete", "CannotUseIllegalityFilming", "NotLogin", "BlackUser", "NotNamecheckedUser", "TableNotFound", "ForbiddenTableName", "ForbiddenTableDesc", "TableNameAlreadyInUse", "NoLoginUserAccessCertifiedTable", "TemporaryRestrictedTableAccess", "AdminDeletedTableAccess", "DailyTableCreationLimitReached", "TotalTableCreationLimitReached", "TemporaryRestrictedTableItemAccess", "AdminDeletedTableItemAccess", "DeletedTableItemAccess", "PublicProfileNotFound", "UserNotJoinedCertifiedTable", "UserFavoriteTableCountLimit", "UserBlockProfileCountLimit", "ProfileNicknameAlreadyExist", "CannotActionByAdminDeletedProfile", "PostNotFound", "TemporalRestrictedPostAccess", "AdminDeletedPostAccess", "PostExceededFileMaxCount", "PostExceededImageMaxCount", "PostExceededVideoMaxCount", "PostExceededWriteRateLimit", "PostWriteRequireTerm", "CommentNotFound", "CommentExceededWriteRateLimit", "CommentWriteRequireTerm", "ForbiddenKeywordSearch", "AdultKeywordSearch", "InternalError", "Companion", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$AdminDeletedPostAccess;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$AdminDeletedTableAccess;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$AdminDeletedTableItemAccess;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$AdultKeywordSearch;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$BlackUser;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$CannotActionByAdminDeletedProfile;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$CannotUseIllegalityFilming;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$CommentExceededWriteRateLimit;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$CommentNotFound;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$CommentWriteRequireTerm;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$DailyTableCreationLimitReached;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$DeletedTableItemAccess;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$ForbiddenKeywordSearch;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$ForbiddenTableDesc;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$ForbiddenTableName;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$InternalError;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$MovieInfoExtractNotComplete;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$NetworkError;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$NoLoginUserAccessCertifiedTable;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$NotLogin;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$NotNamecheckedUser;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$OldCafeError;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$PostExceededFileMaxCount;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$PostExceededImageMaxCount;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$PostExceededVideoMaxCount;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$PostExceededWriteRateLimit;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$PostNotFound;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$PostWriteRequireTerm;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$ProfileNicknameAlreadyExist;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$PublicProfileNotFound;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$TableNameAlreadyInUse;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$TableNotFound;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$TemporalRestrictedPostAccess;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$TemporaryRestrictedTableAccess;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$TemporaryRestrictedTableItemAccess;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$TotalTableCreationLimitReached;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$UserBlockProfileCountLimit;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$UserFavoriteTableCountLimit;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$UserNotJoinedCertifiedTable;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class OcafeErrorCode {
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$AdminDeletedPostAccess;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class AdminDeletedPostAccess extends OcafeErrorCode {
        public static final int $stable;
        public static final AdminDeletedPostAccess INSTANCE;

        static {
            AdminDeletedPostAccess.INSTANCE = new AdminDeletedPostAccess();
        }

        private AdminDeletedPostAccess() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof AdminDeletedPostAccess;
        }

        @Override
        public int hashCode() {
            return 0x3EF656B9;
        }

        @Override
        public String toString() {
            return "AdminDeletedPostAccess";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001A\u00020\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001A\u00020\nHÖ\u0001J\t\u0010\u000B\u001A\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$AdminDeletedTableAccess;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "Lnet/daum/android/cafe/v5/presentation/model/error/HasDefaultMessage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class AdminDeletedTableAccess extends OcafeErrorCode implements HasDefaultMessage {
        public static final int $stable;
        public static final AdminDeletedTableAccess INSTANCE;

        static {
            AdminDeletedTableAccess.INSTANCE = new AdminDeletedTableAccess();
        }

        private AdminDeletedTableAccess() {
            super(null);
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.error.HasDefaultMessage
        public p defaultMessage() {
            return HasDefaultMessage.super.defaultMessage();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof AdminDeletedTableAccess;
        }

        @Override
        public int hashCode() {
            return 0xB628C8DD;
        }

        @Override
        public String toString() {
            return "AdminDeletedTableAccess";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$AdminDeletedTableItemAccess;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class AdminDeletedTableItemAccess extends OcafeErrorCode {
        public static final int $stable;
        public static final AdminDeletedTableItemAccess INSTANCE;

        static {
            AdminDeletedTableItemAccess.INSTANCE = new AdminDeletedTableItemAccess();
        }

        private AdminDeletedTableItemAccess() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof AdminDeletedTableItemAccess;
        }

        @Override
        public int hashCode() {
            return 0xC74F150;
        }

        @Override
        public String toString() {
            return "AdminDeletedTableItemAccess";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001A\u00020\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001A\u00020\nHÖ\u0001J\t\u0010\u000B\u001A\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$AdultKeywordSearch;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "Lnet/daum/android/cafe/v5/presentation/model/error/HasDefaultMessage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class AdultKeywordSearch extends OcafeErrorCode implements HasDefaultMessage {
        public static final int $stable;
        public static final AdultKeywordSearch INSTANCE;

        static {
            AdultKeywordSearch.INSTANCE = new AdultKeywordSearch();
        }

        private AdultKeywordSearch() {
            super(null);
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.error.HasDefaultMessage
        public p defaultMessage() {
            return HasDefaultMessage.super.defaultMessage();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof AdultKeywordSearch;
        }

        @Override
        public int hashCode() {
            return 0x38E94602;
        }

        @Override
        public String toString() {
            return "AdultKeywordSearch";
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$BlackUser;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "redirectUrl", "", "<init>", "(Ljava/lang/String;)V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class BlackUser extends OcafeErrorCode {
        public static final int $stable;
        private final String redirectUrl;

        public BlackUser(String s) {
            A.checkNotNullParameter(s, "redirectUrl");
            super(null);
            this.redirectUrl = s;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0003\u001A\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$CannotActionByAdminDeletedProfile;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "Lnet/daum/android/cafe/v5/presentation/model/error/HasDefaultMessage;", "profile", "Lnet/daum/android/cafe/v5/domain/model/OcafeProfileModel;", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/OcafeProfileModel;)V", "getProfile", "()Lnet/daum/android/cafe/v5/domain/model/OcafeProfileModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class CannotActionByAdminDeletedProfile extends OcafeErrorCode implements HasDefaultMessage {
        public static final int $stable;
        private final OcafeProfileModel profile;

        public CannotActionByAdminDeletedProfile(OcafeProfileModel ocafeProfileModel0) {
            super(null);
            this.profile = ocafeProfileModel0;
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.error.HasDefaultMessage
        public p defaultMessage() {
            return HasDefaultMessage.super.defaultMessage();
        }

        public final OcafeProfileModel getProfile() {
            return this.profile;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$CannotUseIllegalityFilming;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "blackImages", "", "Lnet/daum/android/cafe/v5/domain/model/error/BlackImageModel;", "<init>", "(Ljava/util/List;)V", "getBlackImages", "()Ljava/util/List;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class CannotUseIllegalityFilming extends OcafeErrorCode {
        public static final int $stable = 8;
        private final List blackImages;

        public CannotUseIllegalityFilming(List list0) {
            A.checkNotNullParameter(list0, "blackImages");
            super(null);
            this.blackImages = list0;
        }

        public final List getBlackImages() {
            return this.blackImages;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001A\u00020\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001A\u00020\nHÖ\u0001J\t\u0010\u000B\u001A\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$CommentExceededWriteRateLimit;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "Lnet/daum/android/cafe/v5/presentation/model/error/HasDefaultMessage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class CommentExceededWriteRateLimit extends OcafeErrorCode implements HasDefaultMessage {
        public static final int $stable;
        public static final CommentExceededWriteRateLimit INSTANCE;

        static {
            CommentExceededWriteRateLimit.INSTANCE = new CommentExceededWriteRateLimit();
        }

        private CommentExceededWriteRateLimit() {
            super(null);
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.error.HasDefaultMessage
        public p defaultMessage() {
            return HasDefaultMessage.super.defaultMessage();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof CommentExceededWriteRateLimit;
        }

        @Override
        public int hashCode() {
            return 0x3C5B383;
        }

        @Override
        public String toString() {
            return "CommentExceededWriteRateLimit";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$CommentNotFound;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class CommentNotFound extends OcafeErrorCode {
        public static final int $stable;
        public static final CommentNotFound INSTANCE;

        static {
            CommentNotFound.INSTANCE = new CommentNotFound();
        }

        private CommentNotFound() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof CommentNotFound;
        }

        @Override
        public int hashCode() {
            return 0x5CF00723;
        }

        @Override
        public String toString() {
            return "CommentNotFound";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001A\u00020\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001A\u00020\nHÖ\u0001J\t\u0010\u000B\u001A\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$CommentWriteRequireTerm;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "Lnet/daum/android/cafe/v5/presentation/model/error/HasDefaultMessage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class CommentWriteRequireTerm extends OcafeErrorCode implements HasDefaultMessage {
        public static final int $stable;
        public static final CommentWriteRequireTerm INSTANCE;

        static {
            CommentWriteRequireTerm.INSTANCE = new CommentWriteRequireTerm();
        }

        private CommentWriteRequireTerm() {
            super(null);
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.error.HasDefaultMessage
        public p defaultMessage() {
            return HasDefaultMessage.super.defaultMessage();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof CommentWriteRequireTerm;
        }

        @Override
        public int hashCode() {
            return 0xF151C8C6;
        }

        @Override
        public String toString() {
            return "CommentWriteRequireTerm";
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$Companion;", "", "<init>", "()V", "from", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "error", "Lnet/daum/android/cafe/v5/domain/base/CafeError;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final OcafeErrorCode from(B b0) {
            A.checkNotNullParameter(b0, "error");
            if(b0 instanceof q) {
                return new OldCafeError(((q)b0).getThrowable());
            }
            if(b0 instanceof x) {
                return NetworkError.INSTANCE;
            }
            m m0 = null;
            Integer integer0 = b0.getApiError().getCode();
            if(integer0 != null && ((int)integer0) == 90001) {
                return MovieInfoExtractNotComplete.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 90002) {
                if(b0 instanceof m) {
                    m0 = (m)b0;
                }
                if(m0 != null) {
                    List list0 = m0.getBlackImages();
                    return list0 == null ? new CannotUseIllegalityFilming(h0.emptyList()) : new CannotUseIllegalityFilming(list0);
                }
                return new CannotUseIllegalityFilming(h0.emptyList());
            }
            if(integer0 != null && ((int)integer0) == 90003) {
                return NotLogin.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 90004) {
                if(b0 instanceof net.daum.android.cafe.v5.domain.base.p) {
                    m0 = (net.daum.android.cafe.v5.domain.base.p)b0;
                }
                if(m0 != null) {
                    String s = ((net.daum.android.cafe.v5.domain.base.p)m0).getRedirectUrl();
                    return s == null ? new BlackUser("") : new BlackUser(s);
                }
                return new BlackUser("");
            }
            if(integer0 != null && ((int)integer0) == 90006) {
                return NotNamecheckedUser.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 10000) {
                return TableNotFound.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 10006) {
                return ForbiddenTableName.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 10007) {
                return ForbiddenTableDesc.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 10008) {
                return TableNameAlreadyInUse.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 10010) {
                return NoLoginUserAccessCertifiedTable.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 10011) {
                return TemporaryRestrictedTableAccess.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 10012) {
                return AdminDeletedTableAccess.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 10013) {
                return DailyTableCreationLimitReached.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 10014) {
                return TotalTableCreationLimitReached.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 10017) {
                return TemporaryRestrictedTableItemAccess.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 10018) {
                return AdminDeletedTableItemAccess.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 10019) {
                return DeletedTableItemAccess.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 20002) {
                return PublicProfileNotFound.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 20006) {
                return UserNotJoinedCertifiedTable.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 20007) {
                return UserFavoriteTableCountLimit.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 20009) {
                return UserBlockProfileCountLimit.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 20010) {
                return ProfileNicknameAlreadyExist.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 20020) {
                g g0 = b0 instanceof g ? ((g)b0) : null;
                if(g0 != null) {
                    m0 = g0.getProfile();
                }
                return new CannotActionByAdminDeletedProfile(((OcafeProfileModel)m0));
            }
            if(integer0 != null && ((int)integer0) == 30000) {
                return PostNotFound.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 30006) {
                return TemporalRestrictedPostAccess.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 30007) {
                return AdminDeletedPostAccess.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 30019) {
                return PostExceededFileMaxCount.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 30020) {
                return PostExceededImageMaxCount.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 30021) {
                return PostExceededVideoMaxCount.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 30029) {
                return PostExceededWriteRateLimit.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 30030) {
                return PostWriteRequireTerm.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 40000) {
                return CommentNotFound.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 40016) {
                return CommentExceededWriteRateLimit.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 40017) {
                return CommentWriteRequireTerm.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 50000) {
                return ForbiddenKeywordSearch.INSTANCE;
            }
            if(integer0 != null && ((int)integer0) == 50001) {
                return AdultKeywordSearch.INSTANCE;
            }
            Integer integer1 = b0.getApiError().getCode();
            int v = integer1 == null ? -1 : ((int)integer1);
            if(v <= 0) {
                v = b0.getHttpErrorCode();
            }
            return new InternalError(v);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001A\u00020\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001A\u00020\nHÖ\u0001J\t\u0010\u000B\u001A\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$DailyTableCreationLimitReached;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "Lnet/daum/android/cafe/v5/presentation/model/error/HasDefaultMessage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class DailyTableCreationLimitReached extends OcafeErrorCode implements HasDefaultMessage {
        public static final int $stable;
        public static final DailyTableCreationLimitReached INSTANCE;

        static {
            DailyTableCreationLimitReached.INSTANCE = new DailyTableCreationLimitReached();
        }

        private DailyTableCreationLimitReached() {
            super(null);
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.error.HasDefaultMessage
        public p defaultMessage() {
            return HasDefaultMessage.super.defaultMessage();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof DailyTableCreationLimitReached;
        }

        @Override
        public int hashCode() {
            return 0xCD8F2696;
        }

        @Override
        public String toString() {
            return "DailyTableCreationLimitReached";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$DeletedTableItemAccess;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class DeletedTableItemAccess extends OcafeErrorCode {
        public static final int $stable;
        public static final DeletedTableItemAccess INSTANCE;

        static {
            DeletedTableItemAccess.INSTANCE = new DeletedTableItemAccess();
        }

        private DeletedTableItemAccess() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof DeletedTableItemAccess;
        }

        @Override
        public int hashCode() {
            return 147640983;
        }

        @Override
        public String toString() {
            return "DeletedTableItemAccess";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001A\u00020\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001A\u00020\nHÖ\u0001J\t\u0010\u000B\u001A\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$ForbiddenKeywordSearch;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "Lnet/daum/android/cafe/v5/presentation/model/error/HasDefaultMessage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class ForbiddenKeywordSearch extends OcafeErrorCode implements HasDefaultMessage {
        public static final int $stable;
        public static final ForbiddenKeywordSearch INSTANCE;

        static {
            ForbiddenKeywordSearch.INSTANCE = new ForbiddenKeywordSearch();
        }

        private ForbiddenKeywordSearch() {
            super(null);
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.error.HasDefaultMessage
        public p defaultMessage() {
            return HasDefaultMessage.super.defaultMessage();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof ForbiddenKeywordSearch;
        }

        @Override
        public int hashCode() {
            return 0xCCC75CA3;
        }

        @Override
        public String toString() {
            return "ForbiddenKeywordSearch";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$ForbiddenTableDesc;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class ForbiddenTableDesc extends OcafeErrorCode {
        public static final int $stable;
        public static final ForbiddenTableDesc INSTANCE;

        static {
            ForbiddenTableDesc.INSTANCE = new ForbiddenTableDesc();
        }

        private ForbiddenTableDesc() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof ForbiddenTableDesc;
        }

        @Override
        public int hashCode() {
            return 0xED8A8031;
        }

        @Override
        public String toString() {
            return "ForbiddenTableDesc";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$ForbiddenTableName;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class ForbiddenTableName extends OcafeErrorCode {
        public static final int $stable;
        public static final ForbiddenTableName INSTANCE;

        static {
            ForbiddenTableName.INSTANCE = new ForbiddenTableName();
        }

        private ForbiddenTableName() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof ForbiddenTableName;
        }

        @Override
        public int hashCode() {
            return 0xED8EFC2B;
        }

        @Override
        public String toString() {
            return "ForbiddenTableName";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001A\u00020\u0004HÆ\u0003J\u0013\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0004HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0004HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001A\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u000B\u0010\f¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$InternalError;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "Lnet/daum/android/cafe/v5/presentation/model/error/ErrorLayoutTypeCompat;", "errorCode", "", "<init>", "(I)V", "getErrorCode", "()I", "layoutType", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "getLayoutType", "()Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class InternalError extends OcafeErrorCode implements ErrorLayoutTypeCompat {
        public static final int $stable;
        private final int errorCode;

        public InternalError(int v) {
            super(null);
            this.errorCode = v;
        }

        public final int component1() {
            return this.errorCode;
        }

        public final InternalError copy(int v) {
            return new InternalError(v);
        }

        public static InternalError copy$default(InternalError ocafeErrorCode$InternalError0, int v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = ocafeErrorCode$InternalError0.errorCode;
            }
            return ocafeErrorCode$InternalError0.copy(v);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof InternalError ? this.errorCode == ((InternalError)object0).errorCode : false;
        }

        public final int getErrorCode() {
            return this.errorCode;
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.error.ErrorLayoutTypeCompat
        public ErrorLayoutType getLayoutType() {
            SpannableString spannableString0 = new SpannableString(String.valueOf(this.errorCode));
            ErrorLayoutType.INTERNAL.setDesc(spannableString0);
            return ErrorLayoutType.INTERNAL;
        }

        @Override
        public int hashCode() {
            return this.errorCode;
        }

        @Override
        public String toString() {
            return "InternalError(errorCode=" + this.errorCode + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$MovieInfoExtractNotComplete;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class MovieInfoExtractNotComplete extends OcafeErrorCode {
        public static final int $stable;
        public static final MovieInfoExtractNotComplete INSTANCE;

        static {
            MovieInfoExtractNotComplete.INSTANCE = new MovieInfoExtractNotComplete();
        }

        private MovieInfoExtractNotComplete() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof MovieInfoExtractNotComplete;
        }

        @Override
        public int hashCode() {
            return 103672382;
        }

        @Override
        public String toString() {
            return "MovieInfoExtractNotComplete";
        }
    }

    @Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001A\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$NetworkError;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "Lnet/daum/android/cafe/v5/presentation/model/error/ErrorLayoutTypeCompat;", "Lnet/daum/android/cafe/v5/presentation/model/error/HasDefaultMessage;", "<init>", "()V", "layoutType", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "getLayoutType", "()Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class NetworkError extends OcafeErrorCode implements ErrorLayoutTypeCompat, HasDefaultMessage {
        public static final int $stable;
        public static final NetworkError INSTANCE;

        static {
            NetworkError.INSTANCE = new NetworkError();
        }

        private NetworkError() {
            super(null);
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.error.HasDefaultMessage
        public p defaultMessage() {
            return HasDefaultMessage.super.defaultMessage();
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.error.ErrorLayoutTypeCompat
        public ErrorLayoutType getLayoutType() {
            return ErrorLayoutType.BAD_NETWORK;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$NoLoginUserAccessCertifiedTable;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class NoLoginUserAccessCertifiedTable extends OcafeErrorCode {
        public static final int $stable;
        public static final NoLoginUserAccessCertifiedTable INSTANCE;

        static {
            NoLoginUserAccessCertifiedTable.INSTANCE = new NoLoginUserAccessCertifiedTable();
        }

        private NoLoginUserAccessCertifiedTable() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof NoLoginUserAccessCertifiedTable;
        }

        @Override
        public int hashCode() {
            return 0x49064D93;
        }

        @Override
        public String toString() {
            return "NoLoginUserAccessCertifiedTable";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$NotLogin;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class NotLogin extends OcafeErrorCode {
        public static final int $stable;
        public static final NotLogin INSTANCE;

        static {
            NotLogin.INSTANCE = new NotLogin();
        }

        private NotLogin() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof NotLogin;
        }

        @Override
        public int hashCode() {
            return 0xC20A66C1;
        }

        @Override
        public String toString() {
            return "NotLogin";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$NotNamecheckedUser;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class NotNamecheckedUser extends OcafeErrorCode {
        public static final int $stable;
        public static final NotNamecheckedUser INSTANCE;

        static {
            NotNamecheckedUser.INSTANCE = new NotNamecheckedUser();
        }

        private NotNamecheckedUser() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof NotNamecheckedUser;
        }

        @Override
        public int hashCode() {
            return 0xC0633DFF;
        }

        @Override
        public String toString() {
            return "NotNamecheckedUser";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0011\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0014\u0010\n\u001A\u00020\u000B8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\f\u0010\r¨\u0006\u000E"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$OldCafeError;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "Lnet/daum/android/cafe/v5/presentation/model/error/HasDefaultMessage;", "Lnet/daum/android/cafe/v5/presentation/model/error/ErrorLayoutTypeCompat;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "getCause", "()Ljava/lang/Throwable;", "layoutType", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "getLayoutType", "()Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class OldCafeError extends OcafeErrorCode implements ErrorLayoutTypeCompat, HasDefaultMessage {
        public static final int $stable = 8;
        private final Throwable cause;

        public OldCafeError(Throwable throwable0) {
            super(null);
            this.cause = throwable0;
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.error.HasDefaultMessage
        public p defaultMessage() {
            return HasDefaultMessage.super.defaultMessage();
        }

        public final Throwable getCause() {
            return this.cause;
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.error.ErrorLayoutTypeCompat
        public ErrorLayoutType getLayoutType() {
            ErrorLayoutType errorLayoutType0 = ExceptionCode.getErrorLayoutType(this.cause);
            A.checkNotNullExpressionValue(errorLayoutType0, "getErrorLayoutType(...)");
            return errorLayoutType0;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001A\u00020\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001A\u00020\nHÖ\u0001J\t\u0010\u000B\u001A\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$PostExceededFileMaxCount;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "Lnet/daum/android/cafe/v5/presentation/model/error/HasDefaultMessage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class PostExceededFileMaxCount extends OcafeErrorCode implements HasDefaultMessage {
        public static final int $stable;
        public static final PostExceededFileMaxCount INSTANCE;

        static {
            PostExceededFileMaxCount.INSTANCE = new PostExceededFileMaxCount();
        }

        private PostExceededFileMaxCount() {
            super(null);
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.error.HasDefaultMessage
        public p defaultMessage() {
            return HasDefaultMessage.super.defaultMessage();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof PostExceededFileMaxCount;
        }

        @Override
        public int hashCode() {
            return 0xC13FC7C5;
        }

        @Override
        public String toString() {
            return "PostExceededFileMaxCount";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001A\u00020\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001A\u00020\nHÖ\u0001J\t\u0010\u000B\u001A\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$PostExceededImageMaxCount;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "Lnet/daum/android/cafe/v5/presentation/model/error/HasDefaultMessage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class PostExceededImageMaxCount extends OcafeErrorCode implements HasDefaultMessage {
        public static final int $stable;
        public static final PostExceededImageMaxCount INSTANCE;

        static {
            PostExceededImageMaxCount.INSTANCE = new PostExceededImageMaxCount();
        }

        private PostExceededImageMaxCount() {
            super(null);
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.error.HasDefaultMessage
        public p defaultMessage() {
            return HasDefaultMessage.super.defaultMessage();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof PostExceededImageMaxCount;
        }

        @Override
        public int hashCode() {
            return 0x33EDD028;
        }

        @Override
        public String toString() {
            return "PostExceededImageMaxCount";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001A\u00020\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001A\u00020\nHÖ\u0001J\t\u0010\u000B\u001A\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$PostExceededVideoMaxCount;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "Lnet/daum/android/cafe/v5/presentation/model/error/HasDefaultMessage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class PostExceededVideoMaxCount extends OcafeErrorCode implements HasDefaultMessage {
        public static final int $stable;
        public static final PostExceededVideoMaxCount INSTANCE;

        static {
            PostExceededVideoMaxCount.INSTANCE = new PostExceededVideoMaxCount();
        }

        private PostExceededVideoMaxCount() {
            super(null);
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.error.HasDefaultMessage
        public p defaultMessage() {
            return HasDefaultMessage.super.defaultMessage();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof PostExceededVideoMaxCount;
        }

        @Override
        public int hashCode() {
            return 0xD2961B48;
        }

        @Override
        public String toString() {
            return "PostExceededVideoMaxCount";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001A\u00020\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001A\u00020\nHÖ\u0001J\t\u0010\u000B\u001A\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$PostExceededWriteRateLimit;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "Lnet/daum/android/cafe/v5/presentation/model/error/HasDefaultMessage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class PostExceededWriteRateLimit extends OcafeErrorCode implements HasDefaultMessage {
        public static final int $stable;
        public static final PostExceededWriteRateLimit INSTANCE;

        static {
            PostExceededWriteRateLimit.INSTANCE = new PostExceededWriteRateLimit();
        }

        private PostExceededWriteRateLimit() {
            super(null);
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.error.HasDefaultMessage
        public p defaultMessage() {
            return HasDefaultMessage.super.defaultMessage();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof PostExceededWriteRateLimit;
        }

        @Override
        public int hashCode() {
            return 1668673082;
        }

        @Override
        public String toString() {
            return "PostExceededWriteRateLimit";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$PostNotFound;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class PostNotFound extends OcafeErrorCode {
        public static final int $stable;
        public static final PostNotFound INSTANCE;

        static {
            PostNotFound.INSTANCE = new PostNotFound();
        }

        private PostNotFound() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof PostNotFound;
        }

        @Override
        public int hashCode() {
            return -289194470;
        }

        @Override
        public String toString() {
            return "PostNotFound";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001A\u00020\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001A\u00020\nHÖ\u0001J\t\u0010\u000B\u001A\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$PostWriteRequireTerm;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "Lnet/daum/android/cafe/v5/presentation/model/error/HasDefaultMessage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class PostWriteRequireTerm extends OcafeErrorCode implements HasDefaultMessage {
        public static final int $stable;
        public static final PostWriteRequireTerm INSTANCE;

        static {
            PostWriteRequireTerm.INSTANCE = new PostWriteRequireTerm();
        }

        private PostWriteRequireTerm() {
            super(null);
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.error.HasDefaultMessage
        public p defaultMessage() {
            return HasDefaultMessage.super.defaultMessage();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof PostWriteRequireTerm;
        }

        @Override
        public int hashCode() {
            return 2106988733;
        }

        @Override
        public String toString() {
            return "PostWriteRequireTerm";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$ProfileNicknameAlreadyExist;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class ProfileNicknameAlreadyExist extends OcafeErrorCode {
        public static final int $stable;
        public static final ProfileNicknameAlreadyExist INSTANCE;

        static {
            ProfileNicknameAlreadyExist.INSTANCE = new ProfileNicknameAlreadyExist();
        }

        private ProfileNicknameAlreadyExist() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof ProfileNicknameAlreadyExist;
        }

        @Override
        public int hashCode() {
            return 0xEBA3EC0B;
        }

        @Override
        public String toString() {
            return "ProfileNicknameAlreadyExist";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$PublicProfileNotFound;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class PublicProfileNotFound extends OcafeErrorCode {
        public static final int $stable;
        public static final PublicProfileNotFound INSTANCE;

        static {
            PublicProfileNotFound.INSTANCE = new PublicProfileNotFound();
        }

        private PublicProfileNotFound() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof PublicProfileNotFound;
        }

        @Override
        public int hashCode() {
            return 0x7A968304;
        }

        @Override
        public String toString() {
            return "PublicProfileNotFound";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$TableNameAlreadyInUse;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class TableNameAlreadyInUse extends OcafeErrorCode {
        public static final int $stable;
        public static final TableNameAlreadyInUse INSTANCE;

        static {
            TableNameAlreadyInUse.INSTANCE = new TableNameAlreadyInUse();
        }

        private TableNameAlreadyInUse() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof TableNameAlreadyInUse;
        }

        @Override
        public int hashCode() {
            return -502070728;
        }

        @Override
        public String toString() {
            return "TableNameAlreadyInUse";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$TableNotFound;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class TableNotFound extends OcafeErrorCode {
        public static final int $stable;
        public static final TableNotFound INSTANCE;

        static {
            TableNotFound.INSTANCE = new TableNotFound();
        }

        private TableNotFound() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof TableNotFound;
        }

        @Override
        public int hashCode() {
            return -463946030;
        }

        @Override
        public String toString() {
            return "TableNotFound";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$TemporalRestrictedPostAccess;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class TemporalRestrictedPostAccess extends OcafeErrorCode {
        public static final int $stable;
        public static final TemporalRestrictedPostAccess INSTANCE;

        static {
            TemporalRestrictedPostAccess.INSTANCE = new TemporalRestrictedPostAccess();
        }

        private TemporalRestrictedPostAccess() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof TemporalRestrictedPostAccess;
        }

        @Override
        public int hashCode() {
            return 0x733D4A0C;
        }

        @Override
        public String toString() {
            return "TemporalRestrictedPostAccess";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001A\u00020\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001A\u00020\nHÖ\u0001J\t\u0010\u000B\u001A\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$TemporaryRestrictedTableAccess;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "Lnet/daum/android/cafe/v5/presentation/model/error/HasDefaultMessage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class TemporaryRestrictedTableAccess extends OcafeErrorCode implements HasDefaultMessage {
        public static final int $stable;
        public static final TemporaryRestrictedTableAccess INSTANCE;

        static {
            TemporaryRestrictedTableAccess.INSTANCE = new TemporaryRestrictedTableAccess();
        }

        private TemporaryRestrictedTableAccess() {
            super(null);
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.error.HasDefaultMessage
        public p defaultMessage() {
            return HasDefaultMessage.super.defaultMessage();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof TemporaryRestrictedTableAccess;
        }

        @Override
        public int hashCode() {
            return 0x367425D1;
        }

        @Override
        public String toString() {
            return "TemporaryRestrictedTableAccess";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$TemporaryRestrictedTableItemAccess;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class TemporaryRestrictedTableItemAccess extends OcafeErrorCode {
        public static final int $stable;
        public static final TemporaryRestrictedTableItemAccess INSTANCE;

        static {
            TemporaryRestrictedTableItemAccess.INSTANCE = new TemporaryRestrictedTableItemAccess();
        }

        private TemporaryRestrictedTableItemAccess() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof TemporaryRestrictedTableItemAccess;
        }

        @Override
        public int hashCode() {
            return 0x8D20B444;
        }

        @Override
        public String toString() {
            return "TemporaryRestrictedTableItemAccess";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001A\u00020\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001A\u00020\nHÖ\u0001J\t\u0010\u000B\u001A\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$TotalTableCreationLimitReached;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "Lnet/daum/android/cafe/v5/presentation/model/error/HasDefaultMessage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class TotalTableCreationLimitReached extends OcafeErrorCode implements HasDefaultMessage {
        public static final int $stable;
        public static final TotalTableCreationLimitReached INSTANCE;

        static {
            TotalTableCreationLimitReached.INSTANCE = new TotalTableCreationLimitReached();
        }

        private TotalTableCreationLimitReached() {
            super(null);
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.error.HasDefaultMessage
        public p defaultMessage() {
            return HasDefaultMessage.super.defaultMessage();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof TotalTableCreationLimitReached;
        }

        @Override
        public int hashCode() {
            return 0xE52EBFCB;
        }

        @Override
        public String toString() {
            return "TotalTableCreationLimitReached";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001A\u00020\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001A\u00020\nHÖ\u0001J\t\u0010\u000B\u001A\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$UserBlockProfileCountLimit;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "Lnet/daum/android/cafe/v5/presentation/model/error/HasDefaultMessage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class UserBlockProfileCountLimit extends OcafeErrorCode implements HasDefaultMessage {
        public static final int $stable;
        public static final UserBlockProfileCountLimit INSTANCE;

        static {
            UserBlockProfileCountLimit.INSTANCE = new UserBlockProfileCountLimit();
        }

        private UserBlockProfileCountLimit() {
            super(null);
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.error.HasDefaultMessage
        public p defaultMessage() {
            return HasDefaultMessage.super.defaultMessage();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof UserBlockProfileCountLimit;
        }

        @Override
        public int hashCode() {
            return 0x605988BE;
        }

        @Override
        public String toString() {
            return "UserBlockProfileCountLimit";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001A\u00020\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001A\u00020\nHÖ\u0001J\t\u0010\u000B\u001A\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$UserFavoriteTableCountLimit;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "Lnet/daum/android/cafe/v5/presentation/model/error/HasDefaultMessage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class UserFavoriteTableCountLimit extends OcafeErrorCode implements HasDefaultMessage {
        public static final int $stable;
        public static final UserFavoriteTableCountLimit INSTANCE;

        static {
            UserFavoriteTableCountLimit.INSTANCE = new UserFavoriteTableCountLimit();
        }

        private UserFavoriteTableCountLimit() {
            super(null);
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.error.HasDefaultMessage
        public p defaultMessage() {
            return HasDefaultMessage.super.defaultMessage();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof UserFavoriteTableCountLimit;
        }

        @Override
        public int hashCode() {
            return -1809975160;
        }

        @Override
        public String toString() {
            return "UserFavoriteTableCountLimit";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode$UserNotJoinedCertifiedTable;", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class UserNotJoinedCertifiedTable extends OcafeErrorCode {
        public static final int $stable;
        public static final UserNotJoinedCertifiedTable INSTANCE;

        static {
            UserNotJoinedCertifiedTable.INSTANCE = new UserNotJoinedCertifiedTable();
        }

        private UserNotJoinedCertifiedTable() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof UserNotJoinedCertifiedTable;
        }

        @Override
        public int hashCode() {
            return 0x703541AD;
        }

        @Override
        public String toString() {
            return "UserNotJoinedCertifiedTable";
        }
    }

    public static final int $stable;
    public static final Companion Companion;

    static {
        OcafeErrorCode.Companion = new Companion(null);
    }

    private OcafeErrorCode() {
        super();
    }

    public OcafeErrorCode(s s0) {
        this();
    }
}

