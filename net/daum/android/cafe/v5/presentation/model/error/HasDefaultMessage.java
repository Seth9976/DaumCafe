package net.daum.android.cafe.v5.presentation.model.error;

import Fa.W;
import U7.p;
import android.content.Context;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.F0;
import kotlin.jvm.internal.A;
import kotlin.t;
import net.daum.android.cafe.Z0;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0002\b\u0003\bf\u0018\u0000 \u000B2\u00020\u0001:\u0001\u000BJF\u0010\u0002\u001A@\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u001F\u0012\u001D\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0003H\u0016¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/HasDefaultMessage;", "", "defaultMessage", "Lkotlin/Function2;", "Landroid/content/Context;", "Lkotlin/ParameterName;", "name", "context", "", "", "messageParam", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface HasDefaultMessage {
    @Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005*\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001A\u00020\bH\u0002¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/error/HasDefaultMessage$Companion;", "", "<init>", "()V", "defaultMaxCount", "", "", "count", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        static final Companion $$INSTANCE;

        static {
            Companion.$$INSTANCE = new Companion();
        }

        private Companion() {
            super();
        }

        public static final Map access$defaultMaxCount(Companion hasDefaultMessage$Companion0, Map map0, int v) {
            return hasDefaultMessage$Companion0.defaultMaxCount(map0, v);
        }

        // 去混淆评级： 低(20)
        private final Map defaultMaxCount(Map map0, int v) {
            return map0.isEmpty() ? F0.mapOf(t.to("maxCount", String.valueOf(v))) : map0;
        }

        public static Map defaultMaxCount$default(Companion hasDefaultMessage$Companion0, Map map0, int v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = 30;
            }
            return hasDefaultMessage$Companion0.defaultMaxCount(map0, v);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class DefaultImpls {
        @Deprecated
        public static p defaultMessage(HasDefaultMessage hasDefaultMessage0) {
            return hasDefaultMessage0.super.defaultMessage();
        }
    }

    public static final Companion Companion;

    static {
        HasDefaultMessage.Companion = Companion.$$INSTANCE;
    }

    static String a(HasDefaultMessage hasDefaultMessage0, Context context0, Map map0) {
        return HasDefaultMessage.defaultMessage$lambda$0(hasDefaultMessage0, context0, map0);
    }

    default p defaultMessage() {
        return new W(this, 9);
    }

    private static String defaultMessage$lambda$0(HasDefaultMessage hasDefaultMessage0, Context context0, Map map0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(map0, "messageParam");
        if(hasDefaultMessage0 instanceof NetworkError) {
            return context0.getString(Z0.error_toast_bad_network);
        }
        if(hasDefaultMessage0 instanceof OldCafeError) {
            return context0.getString(Z0.ErrorLayout_description_common_exception_dao);
        }
        if(hasDefaultMessage0 instanceof TemporaryRestrictedTableAccess) {
            return context0.getString(Z0.ocafe_error_message_for_temporary_restricted_table_access);
        }
        if(hasDefaultMessage0 instanceof AdminDeletedTableAccess) {
            return context0.getString(Z0.ocafe_error_message_for_admin_deleted_table_access);
        }
        if(hasDefaultMessage0 instanceof DailyTableCreationLimitReached) {
            Companion.access$defaultMaxCount(HasDefaultMessage.Companion, map0, 30);
            return context0.getString(Z0.ocafe_error_message_for_daily_table_creation_limit_reached);
        }
        if(hasDefaultMessage0 instanceof TotalTableCreationLimitReached) {
            Companion.access$defaultMaxCount(HasDefaultMessage.Companion, map0, 30);
            return context0.getString(Z0.ocafe_error_message_for_total_table_creation_limit_reached);
        }
        if(hasDefaultMessage0 instanceof UserFavoriteTableCountLimit) {
            Companion.access$defaultMaxCount(HasDefaultMessage.Companion, map0, 30);
            return context0.getString(Z0.ocafe_error_message_for_user_favorite_table_count_limit);
        }
        if(hasDefaultMessage0 instanceof UserBlockProfileCountLimit) {
            Companion.access$defaultMaxCount(HasDefaultMessage.Companion, map0, 30);
            return context0.getString(Z0.ocafe_error_message_for_user_block_profile_count_limit);
        }
        if(hasDefaultMessage0 instanceof CannotActionByAdminDeletedProfile) {
            return context0.getString(Z0.ocafe_error_message_for_cannot_action_by_admin_deleted_profile);
        }
        if(hasDefaultMessage0 instanceof PostExceededFileMaxCount) {
            Companion.access$defaultMaxCount(HasDefaultMessage.Companion, map0, 50);
            return context0.getString(Z0.ocafe_error_message_for_post_exceeded_file_max_count);
        }
        if(hasDefaultMessage0 instanceof PostExceededWriteRateLimit) {
            return context0.getString(Z0.toast_fail_publish_posts_60094);
        }
        if(hasDefaultMessage0 instanceof PostWriteRequireTerm) {
            return context0.getString(Z0.toast_fail_publish_posts_60095);
        }
        if(hasDefaultMessage0 instanceof PostExceededImageMaxCount) {
            Companion.access$defaultMaxCount(HasDefaultMessage.Companion, map0, 50);
            return context0.getString(Z0.ocafe_error_message_for_post_exceeded_image_max_count);
        }
        if(hasDefaultMessage0 instanceof PostExceededVideoMaxCount) {
            Companion.access$defaultMaxCount(HasDefaultMessage.Companion, map0, 5);
            return context0.getString(Z0.ocafe_error_message_for_post_exceeded_video_max_count);
        }
        if(hasDefaultMessage0 instanceof CommentExceededWriteRateLimit) {
            return context0.getString(Z0.MCAFE_BBS_SHORTCOMMENT_WRITE_LIMIT_EXCEEDED);
        }
        if(hasDefaultMessage0 instanceof CommentWriteRequireTerm) {
            return context0.getString(Z0.MCAFE_BBS_SHORTCOMMENT_WRITE_CONTINUOUS_ATTEMPT_FAILED);
        }
        if(hasDefaultMessage0 instanceof ForbiddenKeywordSearch) {
            return context0.getString(Z0.cafe_error_code_60086);
        }
        return hasDefaultMessage0 instanceof AdultKeywordSearch ? context0.getString(Z0.cafe_error_code_60088) : null;
    }
}

