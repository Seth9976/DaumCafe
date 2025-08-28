package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import Ic.a;
import Ic.g;
import Qc.e;
import U7.l;
import U7.p;
import androidx.lifecycle.r0;
import id.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.o0;
import kotlin.collections.s0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.comment.LastReadCommentId;
import net.daum.android.cafe.extension.SuspendLazy;
import net.daum.android.cafe.extension.SuspendLazyKt.suspendLazy.1;
import net.daum.android.cafe.extension.V;
import net.daum.android.cafe.model.history.ReadUnreadCheckable.Table;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.v5.domain.feature.OtableProfileSuspendFeature;
import net.daum.android.cafe.v5.domain.feature.m;
import net.daum.android.cafe.v5.domain.feature.n;
import net.daum.android.cafe.v5.domain.model.BlockedUserModel;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.CommentRecommendResultModel;
import net.daum.android.cafe.v5.domain.model.EmptyModel;
import net.daum.android.cafe.v5.domain.model.ErrorHandleParam;
import net.daum.android.cafe.v5.domain.model.OtablePostCommentModel;
import net.daum.android.cafe.v5.domain.model.OtablePostCommentsModel;
import net.daum.android.cafe.v5.domain.model.OtablePostTargetCommentsModel;
import net.daum.android.cafe.v5.domain.usecase.block.DefaultCheckBlockedProfileUseCase;
import net.daum.android.cafe.v5.domain.usecase.block.h;
import net.daum.android.cafe.v5.domain.usecase.readunread.d;
import net.daum.android.cafe.v5.domain.usecase.readunread.f;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.base.H;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.CommentType;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment.Companion;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;
import net.daum.android.cafe.v5.presentation.model.OtablePostTargetComments;
import net.daum.android.cafe.v5.presentation.model.WriterSuspendStatus;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.TableNotFound;
import net.daum.android.cafe.v5.presentation.model.request.CommentMoreDirection;
import net.daum.android.cafe.v5.presentation.model.request.CommentSortType;
import net.daum.android.cafe.v5.presentation.model.request.OtableRequestCommentId;
import net.daum.android.cafe.v5.presentation.screen.otable.post.P0;

@Metadata(d1 = {"\u0000\u00A6\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0012*\u0002\u00A0\u0001\b\u0007\u0018\u0000 \u00AF\u00012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004:\u0006\u00AE\u0001\u00AF\u0001\u00B0\u0001B\u0085\u0001\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\u0006\u0010\u0011\u001A\u00020\u0012\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u0012\u0006\u0010\u0015\u001A\u00020\u0016\u0012\u0006\u0010\u0017\u001A\u00020\u0018\u0012\u0006\u0010\u0019\u001A\u00020\u001A\u0012\u0006\u0010\u001B\u001A\u00020\u001C\u0012\u0006\u0010\u001D\u001A\u00020\u001E\u0012\b\b\u0001\u0010\u001F\u001A\u00020 \u0012\b\b\u0001\u0010!\u001A\u00020\"\u00A2\u0006\u0004\b#\u0010$J\u0018\u0010S\u001A\u0002062\u0010\u0010T\u001A\f\u0012\u0004\u0012\u0002060Uj\u0002`VJ\u0018\u0010f\u001A\u00020g2\u0006\u0010h\u001A\u00020\"2\u0006\u0010i\u001A\u00020jH\u0002J6\u0010k\u001A\u00020g2\'\u0010l\u001A#\b\u0001\u0012\u0004\u0012\u00020n\u0012\n\u0012\b\u0012\u0004\u0012\u0002060o\u0012\u0006\u0012\u0004\u0018\u00010p0m\u00A2\u0006\u0002\bqH\u0002\u00A2\u0006\u0002\u0010rJ\u000E\u0010s\u001A\u0002062\u0006\u0010t\u001A\u00020+J\b\u0010u\u001A\u00020gH\u0002J\"\u0010v\u001A\u00020g2\u0006\u0010w\u001A\u00020Z2\b\b\u0002\u0010^\u001A\u00020Z2\b\b\u0002\u0010x\u001A\u00020ZJ\u0006\u0010y\u001A\u00020gJ\u0012\u0010z\u001A\u000206*\u00020+H\u0082@\u00A2\u0006\u0002\u0010{J#\u0010|\u001A\u0004\u0018\u00010 *\u00020+2\u0006\u0010}\u001A\u00020 2\u0006\u0010~\u001A\u00020ZH\u0002\u00A2\u0006\u0002\u0010\u007FJ\t\u0010\u0080\u0001\u001A\u000206H\u0002J\u001A\u0010\u0081\u0001\u001A\u00020g2\b\u0010\u0082\u0001\u001A\u00030\u0083\u00012\u0007\u0010\u0084\u0001\u001A\u00020ZJ\u0007\u0010\u0085\u0001\u001A\u00020gJ8\u0010\u0086\u0001\u001A\u0002062\b\u0010\u0082\u0001\u001A\u00030\u0083\u00012\u0007\u0010\u0084\u0001\u001A\u00020Z2\t\b\u0002\u0010\u0087\u0001\u001A\u00020Z2\b\b\u0002\u0010x\u001A\u00020ZH\u0082@\u00A2\u0006\u0003\u0010\u0088\u0001J\u001C\u0010\u0089\u0001\u001A\u00020g2\b\u0010\u008A\u0001\u001A\u00030\u008B\u00012\u0007\u0010\u0084\u0001\u001A\u00020ZH\u0002J\u0007\u0010\u008C\u0001\u001A\u00020gJ\u0007\u0010\u008D\u0001\u001A\u00020gJ\u0010\u0010\u008E\u0001\u001A\u00020g2\u0007\u0010\u008F\u0001\u001A\u000203J\u0011\u0010\u0090\u0001\u001A\u00020g2\b\u0010\u0091\u0001\u001A\u00030\u0083\u0001J\u0010\u0010\u0092\u0001\u001A\u00020g2\u0007\u0010\u0093\u0001\u001A\u000203J\u001A\u0010\u0094\u0001\u001A\u0002062\u0006\u0010D\u001A\u00020E2\t\b\u0002\u0010\u0095\u0001\u001A\u00020ZJ\u0017\u0010\u0096\u0001\u001A\t\u0012\u0004\u0012\u00020p0\u0097\u0001\u00A2\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u000F\u0010\u009A\u0001\u001A\u00020g2\u0006\u0010h\u001A\u00020\"J\u0010\u0010\u009B\u0001\u001A\u0002062\u0007\u0010\u0091\u0001\u001A\u00020\"J\u000F\u0010\u009C\u0001\u001A\u00020g2\u0006\u0010h\u001A\u00020\"J\u0012\u0010\u009D\u0001\u001A\u0002062\u0007\u0010\u009E\u0001\u001A\u000203H\u0002J\u0013\u0010\u00A2\u0001\u001A\u000206*\u00020+H\u0082@\u00A2\u0006\u0002\u0010{J\u0010\u0010\u00A3\u0001\u001A\u0002062\u0007\u0010\u00A4\u0001\u001A\u00020<J\u0007\u0010\u00A5\u0001\u001A\u00020ZJ\u0010\u0010\u00A6\u0001\u001A\u000206H\u0082@\u00A2\u0006\u0003\u0010\u00A7\u0001J\u0010\u0010\u00A8\u0001\u001A\u00020g2\u0007\u0010\u00A9\u0001\u001A\u00020ZJ\u0012\u0010\u00AA\u0001\u001A\u00020g2\u0007\u0010\u00AB\u0001\u001A\u00020ZH\u0002J\u0010\u0010\u00AC\u0001\u001A\u00020g2\u0007\u0010\u008F\u0001\u001A\u000203J\u0010\u0010\u00AD\u0001\u001A\u00020g2\u0007\u0010\u008F\u0001\u001A\u000203R\u000E\u0010\u0005\u001A\u00020\u0006X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\bX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\nX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\fX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\r\u001A\u00020\u000EX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000F\u001A\u00020\u0010X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0011\u001A\u00020\u0012X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0013\u001A\u00020\u0014X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0015\u001A\u00020\u0016X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0017\u001A\u00020\u0018X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0019\u001A\u00020\u001AX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001B\u001A\u00020\u001CX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001D\u001A\u00020\u001EX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0011\u0010\u001F\u001A\u00020 \u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010&R\u0011\u0010!\u001A\u00020\"\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010(R\u0017\u0010)\u001A\b\u0012\u0004\u0012\u00020+0*\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010-R\u0017\u0010.\u001A\b\u0012\u0004\u0012\u00020 0/\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u00101R\u0017\u00102\u001A\b\u0012\u0004\u0012\u0002030/\u00A2\u0006\b\n\u0000\u001A\u0004\b4\u00101R\u0017\u00105\u001A\b\u0012\u0004\u0012\u0002060/\u00A2\u0006\b\n\u0000\u001A\u0004\b7\u00101R\u0017\u00108\u001A\b\u0012\u0004\u0012\u0002090/\u00A2\u0006\b\n\u0000\u001A\u0004\b:\u00101R\u0017\u0010;\u001A\b\u0012\u0004\u0012\u00020<0*\u00A2\u0006\b\n\u0000\u001A\u0004\b=\u0010-R\u0017\u0010>\u001A\b\u0012\u0004\u0012\u00020?0*\u00A2\u0006\b\n\u0000\u001A\u0004\b@\u0010-R\u0017\u0010A\u001A\b\u0012\u0004\u0012\u00020B0*\u00A2\u0006\b\n\u0000\u001A\u0004\bC\u0010-R\u001A\u0010D\u001A\u00020EX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001C\u0010J\u001A\u0004\u0018\u00010\"X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bK\u0010(\"\u0004\bL\u0010MR\u0017\u0010N\u001A\b\u0012\u0004\u0012\u00020P0O\u00A2\u0006\b\n\u0000\u001A\u0004\bQ\u0010RR\u0011\u0010W\u001A\u00020 8F\u00A2\u0006\u0006\u001A\u0004\bX\u0010&R\u001A\u0010Y\u001A\u00020ZX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bY\u0010[\"\u0004\b\\\u0010]R\u0014\u0010^\u001A\u00020Z8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b_\u0010[R\u0011\u0010`\u001A\u00020Z8F\u00A2\u0006\u0006\u001A\u0004\ba\u0010[R\u0011\u0010b\u001A\u00020Z8F\u00A2\u0006\u0006\u001A\u0004\bc\u0010[R\u0011\u0010d\u001A\u00020Z8F\u00A2\u0006\u0006\u001A\u0004\be\u0010[R\u0013\u0010\u009F\u0001\u001A\u00030\u00A0\u0001X\u0082\u0004\u00A2\u0006\u0005\n\u0003\u0010\u00A1\u0001\u00A8\u0006\u00B1\u0001"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentsViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "getOtablePostCommentsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/comment/GetOtablePostCommentsUseCase;", "getOtablePostMoreCommentsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/comment/GetOtablePostMoreCommentsUseCase;", "addOtablePostCommentRecommendUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/comment/AddOtablePostCommentRecommendUseCase;", "deleteOtablePostCommentRecommendUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/comment/DeleteOtablePostCommentRecommendUseCase;", "getOtablePostTargetCommentsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/comment/GetOtablePostTargetCommentsUseCase;", "blockProfileUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/block/OcafeBlockProfileUseCase;", "unblockProfileUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/block/OcafeUnblockProfileUseCase;", "checkBlockedProfileUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/block/DefaultCheckBlockedProfileUseCase;", "updateReadPostCommentUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/readunread/UpdateReadPostCommentUseCase;", "getReadPostLatestCommentIdUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/readunread/GetReadPostLatestCommentIdUseCase;", "otableProfileSuspendFeature", "Lnet/daum/android/cafe/v5/domain/feature/OtableProfileSuspendFeature;", "postUpdateEventBus", "Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;", "tableId", "", "postId", "", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lnet/daum/android/cafe/v5/domain/usecase/comment/GetOtablePostCommentsUseCase;Lnet/daum/android/cafe/v5/domain/usecase/comment/GetOtablePostMoreCommentsUseCase;Lnet/daum/android/cafe/v5/domain/usecase/comment/AddOtablePostCommentRecommendUseCase;Lnet/daum/android/cafe/v5/domain/usecase/comment/DeleteOtablePostCommentRecommendUseCase;Lnet/daum/android/cafe/v5/domain/usecase/comment/GetOtablePostTargetCommentsUseCase;Lnet/daum/android/cafe/v5/domain/usecase/block/OcafeBlockProfileUseCase;Lnet/daum/android/cafe/v5/domain/usecase/block/OcafeUnblockProfileUseCase;Lnet/daum/android/cafe/v5/domain/usecase/block/DefaultCheckBlockedProfileUseCase;Lnet/daum/android/cafe/v5/domain/usecase/readunread/UpdateReadPostCommentUseCase;Lnet/daum/android/cafe/v5/domain/usecase/readunread/GetReadPostLatestCommentIdUseCase;Lnet/daum/android/cafe/v5/domain/feature/OtableProfileSuspendFeature;Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;JLjava/lang/String;)V", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "commentsListFlow", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentsViewModel$CommentListWithMeta;", "getCommentsListFlow", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "scrollToTopEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "getScrollToTopEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "onUpdateCommentEvent", "Lnet/daum/android/cafe/v5/presentation/model/OtablePostComment;", "getOnUpdateCommentEvent", "onErrorCommentsEvent", "", "getOnErrorCommentsEvent", "reportEvent", "Lnet/daum/android/cafe/v5/presentation/report/OcafeReportData;", "getReportEvent", "goToLastReadCommentButtonState", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/GoToLastReadCommentButtonState;", "getGoToLastReadCommentButtonState", "bottomTabBarState", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/composable/CommentsBottomTabBarState;", "getBottomTabBarState", "postOptionsFlow", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/PostOptions;", "getPostOptionsFlow", "sortType", "Lnet/daum/android/cafe/v5/presentation/model/request/CommentSortType;", "getSortType", "()Lnet/daum/android/cafe/v5/presentation/model/request/CommentSortType;", "setSortType", "(Lnet/daum/android/cafe/v5/presentation/model/request/CommentSortType;)V", "targetCommentId", "getTargetCommentId", "setTargetCommentId", "(Ljava/lang/String;)V", "initLastReadCommentId", "Lnet/daum/android/cafe/extension/SuspendLazy;", "Lnet/daum/android/cafe/activity/comment/LastReadCommentId;", "getInitLastReadCommentId", "()Lnet/daum/android/cafe/extension/SuspendLazy;", "checkCommentInputClosedAndAlert", "doNext", "Lkotlin/Function0;", "Lnet/daum/android/cafe/extension/CafeAction;", "readUpToHereCommentId", "getReadUpToHereCommentId", "isFetching", "", "()Z", "setFetching", "(Z)V", "fetchDirectionOrderByLast", "getFetchDirectionOrderByLast", "canFetchPrev", "getCanFetchPrev", "canFetchNext", "getCanFetchNext", "hasNext", "getHasNext", "updateCommentWithProfileSuspendStatus", "Lkotlinx/coroutines/Job;", "profileId", "status", "Lnet/daum/android/cafe/v5/presentation/model/WriterSuspendStatus;", "launchForFetching", "block", "Lkotlin/Function2;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/Job;", "onUpdateCommentsList", "comments", "notifyCommentCountUpdate", "fetchComments", "finishViewOnError", "needReadUpToHereView", "reloadComments", "calculateReadUpToHereCommentId", "(Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentsViewModel$CommentListWithMeta;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateReadUpToHereComment", "lastReadCommentId", "hasMore", "(Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentsViewModel$CommentListWithMeta;JZ)Ljava/lang/Long;", "resetData", "fetchCommentsByTargetId", "targetId", "Lnet/daum/android/cafe/v5/presentation/model/request/OtableRequestCommentId;", "scrollToTargetPosition", "fetchCommentsWithReadUpToHereTargetId", "fetchCommentsByTargetIdBySuspend", "isClosestTarget", "(Lnet/daum/android/cafe/v5/presentation/model/request/OtableRequestCommentId;ZZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reloadCommentsByTargetId", "result", "Lnet/daum/android/cafe/v5/presentation/model/OtablePostTargetComments;", "morePrevComments", "moreNextComments", "toggleRecommendComment", "comment", "applyDeletedCommentInList", "commentId", "updateComment", "targetComment", "changeSortType", "withFetch", "toFirstComment", "Lkotlin/Result;", "toFirstComment-d1pmJ48", "()Ljava/lang/Object;", "requestBlockProfile", "requestReportComment", "requestUnblockProfile", "replaceCommentWithoutUpdatingList", "newComment", "commentsErrorHandler", "net/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentsViewModel$commentsErrorHandler$1", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentsViewModel$commentsErrorHandler$1;", "updateLatestReadCommentId", "changeGoToLastReadCommentButton", "state", "isGoToLastReadCommentButtonGone", "reloadLastReadCommentIdFromDb", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setBottomTabBarVisible", "isVisible", "setBottomTabBarToFirstCommentEnabled", "enabled", "requestSuspendProfile", "requestUnsuspendProfile", "CommentListWithMeta", "Companion", "Factory", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableCommentsViewModel extends CafeStateViewModel {
    public static final int $stable = 0;
    public final f A;
    public final d B;
    public final OtableProfileSuspendFeature C;
    public static final c0 Companion = null;
    public final e D;
    public final long E;
    public final String F;
    public static final int FETCH_COUNT_PER_PAGE = 100;
    public final t G;
    public final r H;
    public final r I;
    public final r J;
    public final r K;
    public final t L;
    public final t M;
    public final t N;
    public CommentSortType O;
    public String P;
    public final SuspendLazy Q;
    public boolean R;
    public final OtableCommentsViewModel.commentsErrorHandler.1 S;
    public final r0 r;
    public final Ic.e s;
    public final Ic.f t;
    public final a u;
    public final Ic.d v;
    public final g w;
    public final net.daum.android.cafe.v5.domain.usecase.block.g x;
    public final h y;
    public final DefaultCheckBlockedProfileUseCase z;

    static {
        OtableCommentsViewModel.Companion = new c0(null);
        OtableCommentsViewModel.$stable = 8;
    }

    public OtableCommentsViewModel(r0 r00, Ic.e e0, Ic.f f0, a a0, Ic.d d0, g g0, net.daum.android.cafe.v5.domain.usecase.block.g g1, h h0, DefaultCheckBlockedProfileUseCase defaultCheckBlockedProfileUseCase0, f f1, d d1, OtableProfileSuspendFeature otableProfileSuspendFeature0, e e1, long v, String s) {
        A.checkNotNullParameter(r00, "savedStateHandle");
        A.checkNotNullParameter(e0, "getOtablePostCommentsUseCase");
        A.checkNotNullParameter(f0, "getOtablePostMoreCommentsUseCase");
        A.checkNotNullParameter(a0, "addOtablePostCommentRecommendUseCase");
        A.checkNotNullParameter(d0, "deleteOtablePostCommentRecommendUseCase");
        A.checkNotNullParameter(g0, "getOtablePostTargetCommentsUseCase");
        A.checkNotNullParameter(g1, "blockProfileUseCase");
        A.checkNotNullParameter(h0, "unblockProfileUseCase");
        A.checkNotNullParameter(defaultCheckBlockedProfileUseCase0, "checkBlockedProfileUseCase");
        A.checkNotNullParameter(f1, "updateReadPostCommentUseCase");
        A.checkNotNullParameter(d1, "getReadPostLatestCommentIdUseCase");
        A.checkNotNullParameter(otableProfileSuspendFeature0, "otableProfileSuspendFeature");
        A.checkNotNullParameter(e1, "postUpdateEventBus");
        A.checkNotNullParameter(s, "postId");
        super(null, 1, null);
        this.r = r00;
        this.s = e0;
        this.t = f0;
        this.u = a0;
        this.v = d0;
        this.w = g0;
        this.x = g1;
        this.y = h0;
        this.z = defaultCheckBlockedProfileUseCase0;
        this.A = f1;
        this.B = d1;
        this.C = otableProfileSuspendFeature0;
        this.D = e1;
        this.E = v;
        this.F = s;
        b0 b00 = new b0(new ArrayList(), -1, false, null, 0L, false, false, 0L, 0xFC, null);
        this.G = CafeFlow.Companion.stateFlow(b00);
        this.H = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.I = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.J = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.K = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.L = CafeFlow.Companion.stateFlow(net.daum.android.cafe.v5.presentation.screen.otable.comment.d.INSTANCE);
        b b0 = new b(false, false, false, 7, null);
        this.M = CafeFlow.Companion.stateFlow(b0);
        P0 p00 = new P0(v, s, null, 4, null);
        this.N = CafeFlow.Companion.stateFlow(p00);
        CommentSortType commentSortType0 = (CommentSortType)r00.get("sort_type");
        if(commentSortType0 == null) {
            commentSortType0 = CommentSortType.OLDEST;
        }
        this.O = commentSortType0;
        this.P = (String)r00.get("TARGET_COMMENT_ID");
        this.Q = V.suspendLazy(new l(null) {
            Object L$0;
            int label;

            {
                OtableCommentsViewModel.this = otableCommentsViewModel0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.initLastReadCommentId.1(OtableCommentsViewModel.this, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.coroutines.d)object0));
            }

            public final Object invoke(kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.initLastReadCommentId.1)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        Object object2 = (LastReadCommentId)OtableCommentsViewModel.access$getSavedStateHandle$p(OtableCommentsViewModel.this).get("LAST_READ_COMMENT_ID");
                        if(object2 == null || !((LastReadCommentId)object2).isValueNotNull()) {
                            Table readUnreadCheckable$Table0 = ReadUnreadCheckable.Companion.createTableParam(OtableCommentsViewModel.this.getTableId(), OtableCommentsViewModel.this.getPostId());
                            this.L$0 = null;
                            this.label = 1;
                            object0 = OtableCommentsViewModel.access$getGetReadPostLatestCommentIdUseCase$p(OtableCommentsViewModel.this).invoke(readUnreadCheckable$Table0, this);
                            return object0 == object1 ? object1 : ((LastReadCommentId)object0);
                        }
                        return object2;
                    }
                    case 1: {
                        LastReadCommentId lastReadCommentId0 = (LastReadCommentId)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return (LastReadCommentId)object0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
        j.launchIn(j.onEach(((m)otableProfileSuspendFeature0.connectFlow(this)).getResultEvent(), new p(null) {
            Object L$0;
            int label;

            {
                OtableCommentsViewModel.this = otableCommentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.1.1(OtableCommentsViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((n)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(n n0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.1.1)this.create(n0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                n n0 = (n)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                OtableCommentsViewModel.access$updateCommentWithProfileSuspendStatus(OtableCommentsViewModel.this, n0.getProfileId(), n0.getStatus());
                return L.INSTANCE;
            }
        }), this.getScope());
        this.S = new OtableCommentsViewModel.commentsErrorHandler.1(this);
    }

    public static final Object access$calculateReadUpToHereCommentId(OtableCommentsViewModel otableCommentsViewModel0, b0 b00, kotlin.coroutines.d d0) {
        Long long1;
        Long long0;
        b0 b02;
        Object object3;
        b0 b01;
        OtableCommentsViewModel.calculateReadUpToHereCommentId.1 otableCommentsViewModel$calculateReadUpToHereCommentId$10;
        otableCommentsViewModel0.getClass();
        if(d0 instanceof OtableCommentsViewModel.calculateReadUpToHereCommentId.1) {
            otableCommentsViewModel$calculateReadUpToHereCommentId$10 = (OtableCommentsViewModel.calculateReadUpToHereCommentId.1)d0;
            int v = otableCommentsViewModel$calculateReadUpToHereCommentId$10.label;
            if((v & 0x80000000) == 0) {
                otableCommentsViewModel$calculateReadUpToHereCommentId$10 = new OtableCommentsViewModel.calculateReadUpToHereCommentId.1(otableCommentsViewModel0, d0);
            }
            else {
                otableCommentsViewModel$calculateReadUpToHereCommentId$10.label = v ^ 0x80000000;
            }
        }
        else {
            otableCommentsViewModel$calculateReadUpToHereCommentId$10 = new OtableCommentsViewModel.calculateReadUpToHereCommentId.1(otableCommentsViewModel0, d0);
        }
        Object object0 = otableCommentsViewModel$calculateReadUpToHereCommentId$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(otableCommentsViewModel$calculateReadUpToHereCommentId$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                otableCommentsViewModel$calculateReadUpToHereCommentId$10.L$0 = b00;
                otableCommentsViewModel$calculateReadUpToHereCommentId$10.L$1 = b00;
                otableCommentsViewModel$calculateReadUpToHereCommentId$10.L$2 = otableCommentsViewModel0;
                otableCommentsViewModel$calculateReadUpToHereCommentId$10.L$3 = b00;
                otableCommentsViewModel$calculateReadUpToHereCommentId$10.label = 1;
                Object object2 = ((SuspendLazyKt.suspendLazy.1)otableCommentsViewModel0.Q).invoke(otableCommentsViewModel$calculateReadUpToHereCommentId$10);
                if(object2 != object1) {
                    b01 = b00;
                    object3 = object2;
                    b02 = b01;
                    break;
                }
                return object1;
            }
            case 1: {
                b0 b03 = (b0)otableCommentsViewModel$calculateReadUpToHereCommentId$10.L$3;
                otableCommentsViewModel0 = (OtableCommentsViewModel)otableCommentsViewModel$calculateReadUpToHereCommentId$10.L$2;
                b0 b04 = (b0)otableCommentsViewModel$calculateReadUpToHereCommentId$10.L$1;
                b01 = (b0)otableCommentsViewModel$calculateReadUpToHereCommentId$10.L$0;
                kotlin.r.throwOnFailure(object0);
                b02 = b03;
                b00 = b04;
                object3 = object0;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        long v1 = ((LastReadCommentId)object3).asLong();
        boolean z = b01.getHasPrev();
        otableCommentsViewModel0.getClass();
        if(v1 == 0L) {
            long0 = 0L;
        }
        else {
            kotlin.sequences.t t0 = s0.asSequence(o0.asReversedMutable(b02));
            OtablePostComment otablePostComment0 = (OtablePostComment)SequencesKt___SequencesKt.firstOrNull(t0);
            if(otablePostComment0 != null && otablePostComment0.rootCommentIdAsLong() != v1) {
                for(Object object4: SequencesKt___SequencesKt.windowed(SequencesKt___SequencesKt.filter(t0, OtableCommentsViewModel.calculateReadUpToHereComment.1.INSTANCE), 2, 1, true)) {
                    OtablePostComment otablePostComment1 = (OtablePostComment)((List)object4).get(0);
                    OtablePostComment otablePostComment2 = (OtablePostComment)s0.getOrNull(((List)object4), 1);
                    int v2 = Long.compare(v1, Long.parseLong(otablePostComment1.getCommentId()));
                    if(v2 == 0) {
                        long0 = otablePostComment1.commentIdAsLong();
                        b00.setReadUpToHereCommentId(long0);
                        return L.INSTANCE;
                    }
                    if(otablePostComment2 == null) {
                        long1 = null;
                    }
                    else {
                        String s = otablePostComment2.getCommentId();
                        if(s != null) {
                            long1 = Long.parseLong(s);
                        }
                    }
                    if(long1 == null) {
                        if(!z) {
                            long0 = null;
                            b00.setReadUpToHereCommentId(long0);
                            return L.INSTANCE;
                        }
                        long0 = v1;
                        b00.setReadUpToHereCommentId(long0);
                        return L.INSTANCE;
                    }
                    if(((long)long1) > v1 || v2 > 0) {
                        continue;
                    }
                    long0 = otablePostComment2.commentIdAsLong();
                    b00.setReadUpToHereCommentId(long0);
                    return L.INSTANCE;
                }
                long0 = v1;
                b00.setReadUpToHereCommentId(long0);
                return L.INSTANCE;
            }
            long0 = null;
        }
        b00.setReadUpToHereCommentId(long0);
        return L.INSTANCE;
    }

    public static final Object access$fetchCommentsByTargetIdBySuspend(OtableCommentsViewModel otableCommentsViewModel0, OtableRequestCommentId otableRequestCommentId0, boolean z, boolean z1, boolean z2, kotlin.coroutines.d d0) {
        return otableCommentsViewModel0.b(otableRequestCommentId0, z, z1, z2, d0);
    }

    public static final boolean access$getFetchDirectionOrderByLast(OtableCommentsViewModel otableCommentsViewModel0) {
        return otableCommentsViewModel0.O != CommentSortType.RECOMMENDED;
    }

    public static final d access$getGetReadPostLatestCommentIdUseCase$p(OtableCommentsViewModel otableCommentsViewModel0) {
        return otableCommentsViewModel0.B;
    }

    public static final e access$getPostUpdateEventBus$p(OtableCommentsViewModel otableCommentsViewModel0) {
        return otableCommentsViewModel0.D;
    }

    public static final N0 access$reloadCommentsByTargetId(OtableCommentsViewModel otableCommentsViewModel0, OtablePostTargetComments otablePostTargetComments0, boolean z) {
        otableCommentsViewModel0.getClass();
        return CafeStateViewModel.launch$default(otableCommentsViewModel0, null, new OtableCommentsViewModel.reloadCommentsByTargetId.1(otableCommentsViewModel0, otablePostTargetComments0, z, null), 1, null);
    }

    public static final Object access$reloadLastReadCommentIdFromDb(OtableCommentsViewModel otableCommentsViewModel0, kotlin.coroutines.d d0) {
        otableCommentsViewModel0.getClass();
        OtableCommentsViewModel.reloadLastReadCommentIdFromDb.2 otableCommentsViewModel$reloadLastReadCommentIdFromDb$20 = new OtableCommentsViewModel.reloadLastReadCommentIdFromDb.2(otableCommentsViewModel0, null);
        Object object0 = ((SuspendLazyKt.suspendLazy.1)otableCommentsViewModel0.Q).reset(otableCommentsViewModel$reloadLastReadCommentIdFromDb$20, d0);
        return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public static final void access$replaceCommentWithoutUpdatingList(OtableCommentsViewModel otableCommentsViewModel0, OtablePostComment otablePostComment0) {
        int v = -1;
        b0 b00 = (b0)((i)otableCommentsViewModel0.G).getValue();
        ListIterator listIterator0 = b00.listIterator(b00.size());
        while(listIterator0.hasPrevious()) {
            if(A.areEqual(((OtablePostComment)listIterator0.previous()).getCommentId(), otablePostComment0.getCommentId())) {
                v = listIterator0.nextIndex();
                break;
            }
        }
        if(v != -1) {
            b00.set(v, otablePostComment0);
        }
    }

    public static final void access$resetData(OtableCommentsViewModel otableCommentsViewModel0) {
        b0 b00 = (b0)((i)otableCommentsViewModel0.G).getValue();
        b00.setHasPrev(false);
        b00.setHasNext(false);
        b00.setTotalCount(-1);
        b00.setNeedShowItemForOverCount(false);
        b00.clear();
    }

    public static final N0 access$updateCommentWithProfileSuspendStatus(OtableCommentsViewModel otableCommentsViewModel0, String s, WriterSuspendStatus writerSuspendStatus0) {
        otableCommentsViewModel0.getClass();
        return CafeStateViewModel.launch$default(otableCommentsViewModel0, null, new OtableCommentsViewModel.updateCommentWithProfileSuspendStatus.1(otableCommentsViewModel0, s, writerSuspendStatus0, null), 1, null);
    }

    public static final Object access$updateLatestReadCommentId(OtableCommentsViewModel otableCommentsViewModel0, b0 b00, kotlin.coroutines.d d0) {
        if(otableCommentsViewModel0.O != CommentSortType.RECOMMENDED) {
            OtablePostComment otablePostComment0 = (OtablePostComment)SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.filter(s0.asSequence(s0.reversed(b00)), OtableCommentsViewModel.updateLatestReadCommentId.2.INSTANCE));
            if(otablePostComment0 != null) {
                Table readUnreadCheckable$Table0 = ReadUnreadCheckable.Companion.createTableParam(otableCommentsViewModel0.E, otableCommentsViewModel0.F);
                Object object0 = otableCommentsViewModel0.A.invoke(readUnreadCheckable$Table0, otablePostComment0.getCommentId(), d0);
                if(object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                    return object0;
                }
            }
            return L.INSTANCE;
        }
        return L.INSTANCE;
    }

    public final N0 applyDeletedCommentInList(OtableRequestCommentId otableRequestCommentId0) {
        A.checkNotNullParameter(otableRequestCommentId0, "commentId");
        return this.d(new p(otableRequestCommentId0, null) {
            final OtableRequestCommentId $commentId;
            int I$0;
            Object L$0;
            Object L$1;
            int label;

            {
                OtableCommentsViewModel.this = otableCommentsViewModel0;
                this.$commentId = otableRequestCommentId0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.applyDeletedCommentInList.1(OtableCommentsViewModel.this, this.$commentId, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.applyDeletedCommentInList.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        Object object2 = null;
                        kotlin.r.throwOnFailure(object0);
                        b0 b00 = (b0)((i)OtableCommentsViewModel.this.getCommentsListFlow()).getValue();
                        OtableRequestCommentId otableRequestCommentId0 = this.$commentId;
                        for(Object object3: b00) {
                            if(A.areEqual(((OtablePostComment)object3).getCommentId(), otableRequestCommentId0.getId()) && ((OtablePostComment)object3).getCommentType() == CommentType.REPLY) {
                                object2 = object3;
                                break;
                            }
                        }
                        Object object4 = null;
                        OtableRequestCommentId otableRequestCommentId1 = this.$commentId;
                        for(Object object5: b00) {
                            if(A.areEqual(((OtablePostComment)object5).getCommentId(), otableRequestCommentId1.getRootCommentId()) && ((OtablePostComment)object5).isDeleted()) {
                                object4 = object5;
                                break;
                            }
                        }
                        int v = object4 == null ? 0 : 1;
                        if(((OtablePostComment)object2) == null || v != 0) {
                            kotlinx.coroutines.flow.h h0 = OtableCommentsViewModel.this.w.invoke(OtableCommentsViewModel.this.getTableId(), OtableCommentsViewModel.this.getPostId(), this.$commentId, 1, false);
                            net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.applyDeletedCommentInList.1.2 otableCommentsViewModel$applyDeletedCommentInList$1$20 = new p(null) {
                                Object L$0;
                                int label;

                                {
                                    OtableCommentsViewModel.this = otableCommentsViewModel0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                    kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.applyDeletedCommentInList.1.2(OtableCommentsViewModel.this, d0);
                                    d1.L$0 = object0;
                                    return d1;
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
                                }

                                public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                                    return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.applyDeletedCommentInList.1.2)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Api ocafeError$Api0 = (Api)this.L$0;
                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            kotlin.r.throwOnFailure(object0);
                                            this.L$0 = null;
                                            this.label = 1;
                                            object0 = OtableCommentsViewModel.this.S.invoke(ocafeError$Api0, this);
                                            if(object0 == object1) {
                                                return object1;
                                            }
                                            break;
                                        }
                                        case 1: {
                                            kotlin.r.throwOnFailure(object0);
                                            break;
                                        }
                                        default: {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                    }
                                    OtableCommentsViewModel.fetchComments$default(OtableCommentsViewModel.this, false, false, false, 6, null);
                                    return O7.a.boxBoolean(((Boolean)object0).booleanValue());
                                }
                            };
                            kotlinx.coroutines.flow.h h1 = OtableCommentsViewModel.this.onError(h0, otableCommentsViewModel$applyDeletedCommentInList$1$20);
                            net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.applyDeletedCommentInList.1.3 otableCommentsViewModel$applyDeletedCommentInList$1$30 = new p(this.$commentId, b00, null) {
                                final OtableRequestCommentId $commentId;
                                final b0 $commentsList;
                                int I$0;
                                Object L$0;
                                Object L$1;
                                int label;

                                {
                                    OtableCommentsViewModel.this = otableCommentsViewModel0;
                                    this.$commentId = otableRequestCommentId0;
                                    this.$commentsList = b00;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                    kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.applyDeletedCommentInList.1.3(OtableCommentsViewModel.this, this.$commentId, this.$commentsList, d0);
                                    d1.L$0 = object0;
                                    return d1;
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((OtablePostTargetCommentsModel)object0), ((kotlin.coroutines.d)object1));
                                }

                                public final Object invoke(OtablePostTargetCommentsModel otablePostTargetCommentsModel0, kotlin.coroutines.d d0) {
                                    return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.applyDeletedCommentInList.1.3)this.create(otablePostTargetCommentsModel0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    OtablePostTargetCommentsModel otablePostTargetCommentsModel0 = (OtablePostTargetCommentsModel)this.L$0;
                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            kotlin.r.throwOnFailure(object0);
                                            OtablePostComment otablePostComment0 = OtablePostComment.Companion.from(otablePostTargetCommentsModel0.getTargetComment(), OtableCommentsViewModel.this.z);
                                            if(A.areEqual(otablePostComment0.getCommentId(), this.$commentId.getId())) {
                                                OtableRequestCommentId otableRequestCommentId0 = this.$commentId;
                                                int v = 0;
                                                Iterator iterator0 = this.$commentsList.iterator();
                                                while(true) {
                                                    if(!iterator0.hasNext()) {
                                                        v = -1;
                                                        break;
                                                    }
                                                    Object object2 = iterator0.next();
                                                    if(A.areEqual(((OtablePostComment)object2).getCommentId(), otableRequestCommentId0.getId())) {
                                                        break;
                                                    }
                                                    ++v;
                                                }
                                                if(v > -1) {
                                                    this.$commentsList.remove(v);
                                                    this.$commentsList.add(v, otablePostComment0);
                                                }
                                                b0 b00 = new b0(this.$commentsList, otablePostTargetCommentsModel0.getCommentsTotalCount(), false, null, 0L, false, false, 0L, 0xFC, null);
                                                this.L$0 = null;
                                                this.L$1 = null;
                                                this.I$0 = v;
                                                this.label = 1;
                                                if(OtableCommentsViewModel.this.emit(OtableCommentsViewModel.this.getCommentsListFlow(), b00, this) == object1) {
                                                    return object1;
                                                }
                                            }
                                            return L.INSTANCE;
                                        }
                                        case 1: {
                                            OtablePostComment otablePostComment1 = (OtablePostComment)this.L$1;
                                            kotlin.r.throwOnFailure(object0);
                                            return L.INSTANCE;
                                        }
                                        default: {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                    }
                                }
                            };
                            kotlinx.coroutines.flow.h h2 = OtableCommentsViewModel.this.onSuccess(h1, otableCommentsViewModel$applyDeletedCommentInList$1$30);
                            this.L$0 = null;
                            this.L$1 = O7.i.nullOutSpilledVariable(((OtablePostComment)object2));
                            this.I$0 = v;
                            this.label = 2;
                            if(CafeAsyncStateFlow.collectWithState$default(OtableCommentsViewModel.this, h2, null, this, 1, null) == object1) {
                                return object1;
                            }
                        }
                        else {
                            net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.applyDeletedCommentInList.1.1 otableCommentsViewModel$applyDeletedCommentInList$1$10 = new p(null) {
                                final OtablePostComment $replyComment;
                                private Object L$0;
                                int label;

                                {
                                    this.$replyComment = otablePostComment0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                    kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.applyDeletedCommentInList.1.1(this.$replyComment, d0);
                                    d1.L$0 = object0;
                                    return d1;
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((b0)object0), ((kotlin.coroutines.d)object1));
                                }

                                public final Object invoke(b0 b00, kotlin.coroutines.d d0) {
                                    return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.applyDeletedCommentInList.1.1)this.create(b00, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    b0 b00 = (b0)this.L$0;
                                    if(this.label != 0) {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                    kotlin.r.throwOnFailure(object0);
                                    b00.remove(this.$replyComment);
                                    b00.setTotalCount(b00.getTotalCount() - 1);
                                    return L.INSTANCE;
                                }
                            };
                            this.L$0 = null;
                            this.L$1 = O7.i.nullOutSpilledVariable(((OtablePostComment)object2));
                            this.I$0 = 0;
                            this.label = 1;
                            if(OtableCommentsViewModel.this.update(OtableCommentsViewModel.this.getCommentsListFlow(), otableCommentsViewModel$applyDeletedCommentInList$1$10, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
                        OtablePostComment otablePostComment0 = (OtablePostComment)this.L$1;
                        b0 b01 = (b0)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }

    public final Object b(OtableRequestCommentId otableRequestCommentId0, boolean z, boolean z1, boolean z2, kotlin.coroutines.d d0) {
        Object object0 = CafeAsyncStateFlow.collectWithState$default(this, this.onSuccess(this.onError(this.showLoading(this.w.invoke(this.E, this.F, otableRequestCommentId0, 100, z1)), new OtableCommentsViewModel.fetchCommentsByTargetIdBySuspend.2(this, null)), new OtableCommentsViewModel.fetchCommentsByTargetIdBySuspend.3(this, z, z2, null)), null, d0, 1, null);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object c(OtableCommentsViewModel otableCommentsViewModel0, OtableRequestCommentId otableRequestCommentId0, boolean z, boolean z1, boolean z2, SuspendLambda suspendLambda0, int v) {
        boolean z3 = (v & 4) == 0 ? z1 : false;
        return (v & 8) == 0 ? otableCommentsViewModel0.b(otableRequestCommentId0, z, z3, z2, suspendLambda0) : otableCommentsViewModel0.b(otableRequestCommentId0, z, z3, false, suspendLambda0);
    }

    public final void changeGoToLastReadCommentButton(net.daum.android.cafe.v5.presentation.screen.otable.comment.g g0) {
        A.checkNotNullParameter(g0, "state");
        t t0 = this.L;
        net.daum.android.cafe.v5.presentation.screen.otable.comment.g g1 = (net.daum.android.cafe.v5.presentation.screen.otable.comment.g)((i)t0).getValue();
        net.daum.android.cafe.v5.presentation.screen.otable.comment.d d0 = net.daum.android.cafe.v5.presentation.screen.otable.comment.d.INSTANCE;
        if(A.areEqual(g1, d0) || A.areEqual(g1, net.daum.android.cafe.v5.presentation.screen.otable.comment.e.INSTANCE) || A.areEqual(g1, net.daum.android.cafe.v5.presentation.screen.otable.comment.f.INSTANCE) || A.areEqual(g1, c.INSTANCE)) {
            this.tryEmit(t0, g0);
        }
        else {
            if(!A.areEqual(g1, net.daum.android.cafe.v5.presentation.screen.otable.comment.b.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            if(A.areEqual(g0, d0)) {
                this.tryEmit(t0, g0);
            }
        }
    }

    public final void changeSortType(CommentSortType commentSortType0, boolean z) {
        A.checkNotNullParameter(commentSortType0, "sortType");
        this.O = commentSortType0;
        if(z) {
            OtableCommentsViewModel.fetchComments$default(this, false, false, true, 2, null);
        }
    }

    public static void changeSortType$default(OtableCommentsViewModel otableCommentsViewModel0, CommentSortType commentSortType0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = true;
        }
        otableCommentsViewModel0.changeSortType(commentSortType0, z);
    }

    public final void checkCommentInputClosedAndAlert(U7.a a0) {
        A.checkNotNullParameter(a0, "doNext");
        if(((P0)((i)this.N).getValue()).isCommentInputClosed()) {
            this.tryEmit(this.getShowAlertMessageEvent(), new E(OcafeError.Companion.message(Z0.OtableDetailsFragment_alert_message_comment_input_closed, new Object[0]), null, null, false, 0, 0, 62, null));
            return;
        }
        a0.invoke();
    }

    public final N0 d(p p0) {
        return CafeStateViewModel.launch$default(this, null, new OtableCommentsViewModel.launchForFetching.1(this, p0, null), 1, null);
    }

    public final N0 fetchComments(boolean z, boolean z1, boolean z2) {
        return this.d(new p(z2, z1, z, null) {
            final boolean $fetchDirectionOrderByLast;
            final boolean $finishViewOnError;
            final boolean $needReadUpToHereView;
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            int label;

            {
                OtableCommentsViewModel.this = otableCommentsViewModel0;
                this.$needReadUpToHereView = z;
                this.$fetchDirectionOrderByLast = z1;
                this.$finishViewOnError = z2;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchComments.1(OtableCommentsViewModel.this, this.$needReadUpToHereView, this.$fetchDirectionOrderByLast, this.$finishViewOnError, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchComments.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                L l1;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        OtableCommentsViewModel.access$resetData(OtableCommentsViewModel.this);
                        String s1 = (String)OtableCommentsViewModel.this.r.remove("TARGET_COMMENT_ID");
                        if(s1 == null) {
                            l1 = null;
                        }
                        else {
                            OtableRequestCommentId otableRequestCommentId0 = new OtableRequestCommentId(s1, null, 2, null);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.I$0 = 0;
                            this.label = 1;
                            if(OtableCommentsViewModel.c(OtableCommentsViewModel.this, otableRequestCommentId0, true, false, this.$needReadUpToHereView, this, 4) == object1) {
                                return object1;
                            }
                            l1 = L.INSTANCE;
                        }
                        break;
                    }
                    case 1: {
                        String s2 = (String)this.L$1;
                        String s3 = (String)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        l1 = L.INSTANCE;
                        break;
                    }
                    case 2: {
                        L l0 = (L)this.L$1;
                        String s = (String)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                OtableCommentsViewModel otableCommentsViewModel0 = OtableCommentsViewModel.this;
                boolean z = this.$fetchDirectionOrderByLast;
                boolean z1 = this.$finishViewOnError;
                boolean z2 = this.$needReadUpToHereView;
                if(l1 == null) {
                    kotlinx.coroutines.flow.h h0 = otableCommentsViewModel0.onSuccess(otableCommentsViewModel0.onError(otableCommentsViewModel0.showLoading(otableCommentsViewModel0.s.invoke(otableCommentsViewModel0.getTableId(), otableCommentsViewModel0.getPostId(), otableCommentsViewModel0.getSortType().getString(), z, 100)), new p(null) {
                        Object L$0;
                        Object L$1;
                        int label;

                        {
                            OtableCommentsViewModel.this = otableCommentsViewModel0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchComments.1.2.1(OtableCommentsViewModel.this, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
                        }

                        public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                            return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchComments.1.2.1)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Api ocafeError$Api0 = (Api)this.L$0;
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    kotlin.r.throwOnFailure(object0);
                                    try {
                                        if(A.areEqual(ocafeError$Api0.getErrorCode(), TableNotFound.INSTANCE)) {
                                            E e0 = new E(ocafeError$Api0, H.INSTANCE, null, false, 0, 0, 60, null);
                                            OtableCommentsViewModel.this.tryEmit(OtableCommentsViewModel.this.getShowAlertMessageEvent(), e0);
                                            goto label_24;
                                        }
                                        this.L$0 = null;
                                        this.label = 1;
                                        if(OtableCommentsViewModel.this.emit(OtableCommentsViewModel.this.getOnErrorCommentsEvent(), L.INSTANCE, this) != object1) {
                                            goto label_24;
                                        }
                                        return object1;
                                    label_15:
                                        kotlin.r.throwOnFailure(object0);
                                        goto label_24;
                                    }
                                    catch(Throwable throwable0) {
                                    }
                                    goto label_18;
                                }
                                case 1: {
                                    goto label_15;
                                label_18:
                                    net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchComments.1.2.1.1 otableCommentsViewModel$fetchComments$1$2$1$10 = new p() {
                                        private Object L$0;
                                        int label;

                                        {
                                            super(2, d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                            kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchComments.1.2.1.1(d0);
                                            d1.L$0 = object0;
                                            return d1;
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((b0)object0), ((kotlin.coroutines.d)object1));
                                        }

                                        public final Object invoke(b0 b00, kotlin.coroutines.d d0) {
                                            return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchComments.1.2.1.1)this.create(b00, d0)).invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            b0 b00 = (b0)this.L$0;
                                            if(this.label != 0) {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                            kotlin.r.throwOnFailure(object0);
                                            b00.clear();
                                            b00.setTotalCount(0);
                                            return L.INSTANCE;
                                        }
                                    };
                                    this.L$0 = null;
                                    this.L$1 = throwable0;
                                    this.label = 3;
                                    if(OtableCommentsViewModel.this.update(OtableCommentsViewModel.this.getCommentsListFlow(), otableCommentsViewModel$fetchComments$1$2$1$10, this) != object1) {
                                        throw throwable0;
                                    }
                                    return object1;
                                label_24:
                                    net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchComments.1.2.1.1 otableCommentsViewModel$fetchComments$1$2$1$11 = new p() {
                                        private Object L$0;
                                        int label;

                                        {
                                            super(2, d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                            kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchComments.1.2.1.1(d0);
                                            d1.L$0 = object0;
                                            return d1;
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((b0)object0), ((kotlin.coroutines.d)object1));
                                        }

                                        public final Object invoke(b0 b00, kotlin.coroutines.d d0) {
                                            return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchComments.1.2.1.1)this.create(b00, d0)).invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            b0 b00 = (b0)this.L$0;
                                            if(this.label != 0) {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                            kotlin.r.throwOnFailure(object0);
                                            b00.clear();
                                            b00.setTotalCount(0);
                                            return L.INSTANCE;
                                        }
                                    };
                                    this.L$0 = null;
                                    this.label = 2;
                                    return OtableCommentsViewModel.this.update(OtableCommentsViewModel.this.getCommentsListFlow(), otableCommentsViewModel$fetchComments$1$2$1$11, this) == object1 ? object1 : O7.a.boxBoolean(true);
                                }
                                case 2: {
                                    kotlin.r.throwOnFailure(object0);
                                    return O7.a.boxBoolean(true);
                                }
                                case 3: {
                                    throwable0 = (Throwable)this.L$1;
                                    kotlin.r.throwOnFailure(object0);
                                    throw throwable0;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                        }
                    }), new p(z, z2, null) {
                        final boolean $fetchDirectionOrderByLast;
                        final boolean $needReadUpToHereView;
                        Object L$0;
                        int label;

                        {
                            OtableCommentsViewModel.this = otableCommentsViewModel0;
                            this.$fetchDirectionOrderByLast = z;
                            this.$needReadUpToHereView = z1;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchComments.1.2.2(OtableCommentsViewModel.this, this.$fetchDirectionOrderByLast, this.$needReadUpToHereView, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((OtablePostCommentsModel)object0), ((kotlin.coroutines.d)object1));
                        }

                        public final Object invoke(OtablePostCommentsModel otablePostCommentsModel0, kotlin.coroutines.d d0) {
                            return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchComments.1.2.2)this.create(otablePostCommentsModel0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            OtablePostCommentsModel otablePostCommentsModel0 = (OtablePostCommentsModel)this.L$0;
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    kotlin.r.throwOnFailure(object0);
                                    net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchComments.1.2.2.1 otableCommentsViewModel$fetchComments$1$2$2$10 = new p(this.$fetchDirectionOrderByLast, this.$needReadUpToHereView, OtableCommentsViewModel.this, null) {
                                        final boolean $fetchDirectionOrderByLast;
                                        final OtablePostCommentsModel $it;
                                        final boolean $needReadUpToHereView;
                                        int I$0;
                                        int I$1;
                                        int I$2;
                                        private Object L$0;
                                        Object L$1;
                                        Object L$10;
                                        Object L$11;
                                        Object L$2;
                                        Object L$3;
                                        Object L$4;
                                        Object L$5;
                                        Object L$6;
                                        Object L$7;
                                        Object L$8;
                                        Object L$9;
                                        int label;

                                        {
                                            this.$it = otablePostCommentsModel0;
                                            this.$fetchDirectionOrderByLast = z;
                                            this.$needReadUpToHereView = z1;
                                            OtableCommentsViewModel.this = otableCommentsViewModel0;
                                            super(2, d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                            kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchComments.1.2.2.1(this.$it, this.$fetchDirectionOrderByLast, this.$needReadUpToHereView, OtableCommentsViewModel.this, d0);
                                            d1.L$0 = object0;
                                            return d1;
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((b0)object0), ((kotlin.coroutines.d)object1));
                                        }

                                        public final Object invoke(b0 b00, kotlin.coroutines.d d0) {
                                            return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchComments.1.2.2.1)this.create(b00, d0)).invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            int v6;
                                            int v5;
                                            int v1;
                                            OtableCommentsViewModel otableCommentsViewModel0;
                                            b0 b01;
                                            int v;
                                            Iterator iterator0;
                                            Collection collection0;
                                            b0 b00 = (b0)this.L$0;
                                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                            switch(this.label) {
                                                case 0: {
                                                    kotlin.r.throwOnFailure(object0);
                                                    b00.clear();
                                                    Iterable iterable0 = this.$it.getComments();
                                                    collection0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                                                    iterator0 = iterable0.iterator();
                                                    v = 0;
                                                    b01 = b00;
                                                    otableCommentsViewModel0 = OtableCommentsViewModel.this;
                                                    v1 = 0;
                                                    goto label_42;
                                                }
                                                case 1: {
                                                    int v2 = this.I$1;
                                                    int v3 = this.I$0;
                                                    Collection collection1 = (Collection)this.L$11;
                                                    b0 b02 = (b0)this.L$10;
                                                    Companion otablePostComment$Companion0 = (Companion)this.L$9;
                                                    OtablePostCommentModel otablePostCommentModel0 = (OtablePostCommentModel)this.L$8;
                                                    OtablePostCommentModel otablePostCommentModel1 = (OtablePostCommentModel)this.L$7;
                                                    Iterator iterator1 = (Iterator)this.L$5;
                                                    Collection collection2 = (Collection)this.L$4;
                                                    Iterable iterable1 = (Iterable)this.L$3;
                                                    OtableCommentsViewModel otableCommentsViewModel1 = (OtableCommentsViewModel)this.L$2;
                                                    Iterable iterable2 = (Iterable)this.L$1;
                                                    kotlin.r.throwOnFailure(object0);
                                                    Iterator iterator2 = iterator1;
                                                    OtablePostCommentModel otablePostCommentModel2 = otablePostCommentModel0;
                                                    Companion otablePostComment$Companion1 = otablePostComment$Companion0;
                                                    Object object2 = object0;
                                                    b01 = b00;
                                                    b00 = b02;
                                                    int v4 = v3;
                                                    otableCommentsViewModel0 = otableCommentsViewModel1;
                                                    v1 = v2;
                                                    while(true) {
                                                        collection1.add(otablePostComment$Companion1.from(otablePostCommentModel2, ((net.daum.android.cafe.v5.domain.usecase.block.b)object2)));
                                                        v = v4;
                                                        collection0 = collection2;
                                                        iterator0 = iterator2;
                                                    label_42:
                                                        if(!iterator0.hasNext()) {
                                                            break;
                                                        }
                                                        Object object3 = iterator0.next();
                                                        Companion otablePostComment$Companion2 = OtablePostComment.Companion;
                                                        this.L$0 = b01;
                                                        this.L$1 = null;
                                                        this.L$2 = otableCommentsViewModel0;
                                                        this.L$3 = null;
                                                        this.L$4 = collection0;
                                                        this.L$5 = iterator0;
                                                        this.L$6 = null;
                                                        this.L$7 = O7.i.nullOutSpilledVariable(((OtablePostCommentModel)object3));
                                                        this.L$8 = (OtablePostCommentModel)object3;
                                                        this.L$9 = otablePostComment$Companion2;
                                                        this.L$10 = b00;
                                                        this.L$11 = collection0;
                                                        this.I$0 = v;
                                                        this.I$1 = v1;
                                                        this.I$2 = 0;
                                                        this.label = 1;
                                                        object2 = otableCommentsViewModel0.z.prepare(this);
                                                        if(object2 == object1) {
                                                            return object1;
                                                        }
                                                        iterator2 = iterator0;
                                                        otablePostCommentModel2 = (OtablePostCommentModel)object3;
                                                        otablePostComment$Companion1 = otablePostComment$Companion2;
                                                        collection2 = collection0;
                                                        v4 = v;
                                                        collection1 = collection2;
                                                    }
                                                    b00.addAll(((List)collection0));
                                                    b01.setTotalCount(this.$it.getCommentsTotalCount());
                                                    v5 = !this.$it.getHasMore() || this.$it.getComments().isEmpty() ? 0 : 1;
                                                    if(this.$fetchDirectionOrderByLast) {
                                                        b01.setHasPrev(((boolean)v5));
                                                        if(this.$needReadUpToHereView) {
                                                            this.L$0 = b01;
                                                            this.L$1 = null;
                                                            this.L$2 = null;
                                                            this.L$3 = null;
                                                            this.L$4 = null;
                                                            this.L$5 = null;
                                                            this.L$6 = null;
                                                            this.L$7 = null;
                                                            this.L$8 = null;
                                                            this.L$9 = null;
                                                            this.L$10 = null;
                                                            this.L$11 = null;
                                                            this.I$0 = v5;
                                                            this.label = 2;
                                                            if(OtableCommentsViewModel.access$calculateReadUpToHereCommentId(OtableCommentsViewModel.this, b01, this) == object1) {
                                                                return object1;
                                                            }
                                                            v6 = v5;
                                                            b00 = b01;
                                                            goto label_105;
                                                        }
                                                        goto label_107;
                                                    }
                                                    else {
                                                        b01.setHasNext(v5 != 0 && OtableCommentsViewModel.this.getSortType() == CommentSortType.OLDEST);
                                                        b01.setNeedShowItemForOverCount(OtableCommentsViewModel.this.getSortType() == CommentSortType.RECOMMENDED && b01.getTotalCount() > 200);
                                                        if(OtableCommentsViewModel.this.getSortType() == CommentSortType.RECOMMENDED) {
                                                            b01.setReadUpToHereCommentId(null);
                                                            OtableCommentsViewModel.this.changeGoToLastReadCommentButton(c.INSTANCE);
                                                        }
                                                        b01.setScrollToCommentIdAfterLoaded(0L);
                                                    }
                                                    goto label_109;
                                                }
                                                case 2: {
                                                    break;
                                                }
                                                case 3: {
                                                    kotlin.r.throwOnFailure(object0);
                                                    return L.INSTANCE;
                                                }
                                                default: {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                            }
                                            v6 = this.I$0;
                                            kotlin.r.throwOnFailure(object0);
                                        label_105:
                                            b01 = b00;
                                            v5 = v6;
                                        label_107:
                                            OtablePostComment otablePostComment0 = (OtablePostComment)s0.lastOrNull(b01);
                                            b01.setScrollToCommentIdAfterLoaded((otablePostComment0 == null ? -1L : otablePostComment0.commentIdAsLong()));
                                        label_109:
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.L$3 = null;
                                            this.L$4 = null;
                                            this.L$5 = null;
                                            this.L$6 = null;
                                            this.L$7 = null;
                                            this.L$8 = null;
                                            this.L$9 = null;
                                            this.L$10 = null;
                                            this.L$11 = null;
                                            this.I$0 = v5;
                                            this.label = 3;
                                            return OtableCommentsViewModel.access$updateLatestReadCommentId(OtableCommentsViewModel.this, b01, this) == object1 ? object1 : L.INSTANCE;
                                        }
                                    };
                                    this.L$0 = otablePostCommentsModel0;
                                    this.label = 1;
                                    if(OtableCommentsViewModel.this.update(OtableCommentsViewModel.this.getCommentsListFlow(), otableCommentsViewModel$fetchComments$1$2$2$10, this) == object1) {
                                        return object1;
                                    }
                                    break;
                                }
                                case 1: {
                                    kotlin.r.throwOnFailure(object0);
                                    break;
                                }
                                case 2: {
                                    kotlin.r.throwOnFailure(object0);
                                    return L.INSTANCE;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                            P0 p00 = P0.Companion.from(otablePostCommentsModel0.getPostOptions());
                            this.L$0 = null;
                            this.label = 2;
                            return OtableCommentsViewModel.this.emit(OtableCommentsViewModel.this.getPostOptionsFlow(), p00, this) == object1 ? object1 : L.INSTANCE;
                        }
                    });
                    ErrorHandleParam errorHandleParam0 = ErrorHandleParam.Companion.finishViewOnError(z1);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 2;
                    if(otableCommentsViewModel0.collectWithState(h0, errorHandleParam0, this) == object1) {
                        return object1;
                    }
                }
                return L.INSTANCE;
            }
        });
    }

    public static N0 fetchComments$default(OtableCommentsViewModel otableCommentsViewModel0, boolean z, boolean z1, boolean z2, int v, Object object0) {
        if((v & 2) != 0) {
            z1 = otableCommentsViewModel0.O != CommentSortType.RECOMMENDED;
        }
        if((v & 4) != 0) {
            z2 = false;
        }
        return otableCommentsViewModel0.fetchComments(z, z1, z2);
    }

    public final N0 fetchCommentsByTargetId(OtableRequestCommentId otableRequestCommentId0, boolean z) {
        A.checkNotNullParameter(otableRequestCommentId0, "targetId");
        return this.d(new p(otableRequestCommentId0, z, null) {
            final boolean $scrollToTargetPosition;
            final OtableRequestCommentId $targetId;
            int label;

            {
                OtableCommentsViewModel.this = otableCommentsViewModel0;
                this.$targetId = otableRequestCommentId0;
                this.$scrollToTargetPosition = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchCommentsByTargetId.1(OtableCommentsViewModel.this, this.$targetId, this.$scrollToTargetPosition, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchCommentsByTargetId.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return OtableCommentsViewModel.c(OtableCommentsViewModel.this, this.$targetId, this.$scrollToTargetPosition, false, false, this, 12) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }

    public final N0 fetchCommentsWithReadUpToHereTargetId() {
        return this.d(new p(null) {
            long J$0;
            int label;

            {
                OtableCommentsViewModel.this = otableCommentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchCommentsWithReadUpToHereTargetId.1(OtableCommentsViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.fetchCommentsWithReadUpToHereTargetId.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        Long long0 = ((b0)((i)OtableCommentsViewModel.this.getCommentsListFlow()).getValue()).getReadUpToHereCommentId();
                        long v = long0 == null ? 0L : ((long)long0);
                        if(v > 0L) {
                            OtableRequestCommentId otableRequestCommentId0 = new OtableRequestCommentId(String.valueOf(v), null, 2, null);
                            this.J$0 = v;
                            this.label = 1;
                            if(OtableCommentsViewModel.c(OtableCommentsViewModel.this, otableRequestCommentId0, true, true, false, this, 8) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }

    public final t getBottomTabBarState() {
        return this.M;
    }

    public final boolean getCanFetchNext() {
        return ((b0)((i)this.G).getValue()).getHasNext() || this.O == CommentSortType.OLDEST;
    }

    public final boolean getCanFetchPrev() {
        return ((b0)((i)this.G).getValue()).getHasPrev();
    }

    public final t getCommentsListFlow() {
        return this.G;
    }

    public final t getGoToLastReadCommentButtonState() {
        return this.L;
    }

    public final boolean getHasNext() {
        return ((b0)((i)this.G).getValue()).getHasNext();
    }

    public final SuspendLazy getInitLastReadCommentId() {
        return this.Q;
    }

    public final r getOnErrorCommentsEvent() {
        return this.J;
    }

    public final r getOnUpdateCommentEvent() {
        return this.I;
    }

    public final String getPostId() {
        return this.F;
    }

    public final t getPostOptionsFlow() {
        return this.N;
    }

    public final long getReadUpToHereCommentId() {
        Long long0 = ((b0)((i)this.G).getValue()).getReadUpToHereCommentId();
        return long0 == null ? -1L : ((long)long0);
    }

    public final r getReportEvent() {
        return this.K;
    }

    public final r getScrollToTopEvent() {
        return this.H;
    }

    public final CommentSortType getSortType() {
        return this.O;
    }

    public final long getTableId() {
        return this.E;
    }

    public final String getTargetCommentId() {
        return this.P;
    }

    public final boolean isFetching() {
        return this.R;
    }

    public final boolean isGoToLastReadCommentButtonGone() {
        return A.areEqual(((i)this.L).getValue(), net.daum.android.cafe.v5.presentation.screen.otable.comment.b.INSTANCE);
    }

    public final N0 moreNextComments() {
        return this.d(new p(null) {
            Object L$0;
            int label;

            {
                OtableCommentsViewModel.this = otableCommentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.moreNextComments.1(OtableCommentsViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.moreNextComments.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        OtableRequestCommentId otableRequestCommentId0 = ((OtablePostComment)s0.last(((List)((i)OtableCommentsViewModel.this.getCommentsListFlow()).getValue()))).toRequestCommentId();
                        kotlinx.coroutines.flow.h h0 = OtableCommentsViewModel.this.t.invoke(OtableCommentsViewModel.this.getTableId(), OtableCommentsViewModel.this.getPostId(), OtableCommentsViewModel.this.getSortType(), otableRequestCommentId0, CommentMoreDirection.NEXT, 100);
                        kotlinx.coroutines.flow.h h1 = OtableCommentsViewModel.this.onError(h0, OtableCommentsViewModel.this.S);
                        net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.moreNextComments.1.1 otableCommentsViewModel$moreNextComments$1$10 = new p(null) {
                            Object L$0;
                            int label;

                            {
                                OtableCommentsViewModel.this = otableCommentsViewModel0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.moreNextComments.1.1(OtableCommentsViewModel.this, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((OtablePostCommentsModel)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(OtablePostCommentsModel otablePostCommentsModel0, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.moreNextComments.1.1)this.create(otablePostCommentsModel0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                OtablePostCommentsModel otablePostCommentsModel0 = (OtablePostCommentsModel)this.L$0;
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.moreNextComments.1.1.1 otableCommentsViewModel$moreNextComments$1$1$10 = new p(OtableCommentsViewModel.this, null) {
                                            final OtablePostCommentsModel $it;
                                            private Object L$0;
                                            Object L$1;
                                            int label;

                                            {
                                                this.$it = otablePostCommentsModel0;
                                                OtableCommentsViewModel.this = otableCommentsViewModel0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.moreNextComments.1.1.1(this.$it, OtableCommentsViewModel.this, d0);
                                                d1.L$0 = object0;
                                                return d1;
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((b0)object0), ((kotlin.coroutines.d)object1));
                                            }

                                            public final Object invoke(b0 b00, kotlin.coroutines.d d0) {
                                                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.moreNextComments.1.1.1)this.create(b00, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                OtablePostComment otablePostComment1;
                                                b0 b00 = (b0)this.L$0;
                                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                boolean z = true;
                                                switch(this.label) {
                                                    case 0: {
                                                        kotlin.r.throwOnFailure(object0);
                                                        Iterable iterable0 = this.$it.getComments();
                                                        OtableCommentsViewModel otableCommentsViewModel0 = OtableCommentsViewModel.this;
                                                        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                                                        for(Object object2: iterable0) {
                                                            arrayList0.add(OtablePostComment.Companion.from(((OtablePostCommentModel)object2), otableCommentsViewModel0.z));
                                                        }
                                                        b00.addAll(arrayList0);
                                                        this.L$0 = b00;
                                                        this.label = 1;
                                                        if(OtableCommentsViewModel.access$updateLatestReadCommentId(OtableCommentsViewModel.this, b00, this) == object1) {
                                                            return object1;
                                                        }
                                                        goto label_20;
                                                    }
                                                    case 1: {
                                                        kotlin.r.throwOnFailure(object0);
                                                    label_20:
                                                        if(!this.$it.getHasMore() || this.$it.getComments().isEmpty()) {
                                                            z = false;
                                                        }
                                                        b00.setHasNext(z);
                                                        if(!b00.getHasNext() && OtableCommentsViewModel.access$getFetchDirectionOrderByLast(OtableCommentsViewModel.this)) {
                                                            OtablePostComment otablePostComment0 = (OtablePostComment)s0.lastOrNull(b00);
                                                            if(otablePostComment0 != null) {
                                                                this.L$0 = b00;
                                                                this.L$1 = otablePostComment0;
                                                                this.label = 2;
                                                                Object object3 = ((SuspendLazyKt.suspendLazy.1)OtableCommentsViewModel.this.getInitLastReadCommentId()).invoke(this);
                                                                if(object3 == object1) {
                                                                    return object1;
                                                                }
                                                                otablePostComment1 = otablePostComment0;
                                                                object0 = object3;
                                                                goto label_37;
                                                            }
                                                        }
                                                        return L.INSTANCE;
                                                    }
                                                    case 2: {
                                                        break;
                                                    }
                                                    default: {
                                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                    }
                                                }
                                                otablePostComment1 = (OtablePostComment)this.L$1;
                                                kotlin.r.throwOnFailure(object0);
                                            label_37:
                                                if(((LastReadCommentId)object0).asLong() == otablePostComment1.rootCommentIdAsLong()) {
                                                    b00.setReadUpToHereCommentId(null);
                                                }
                                                return L.INSTANCE;
                                            }
                                        };
                                        this.L$0 = null;
                                        this.label = 1;
                                        return OtableCommentsViewModel.this.update(OtableCommentsViewModel.this.getCommentsListFlow(), otableCommentsViewModel$moreNextComments$1$1$10, this) == object1 ? object1 : L.INSTANCE;
                                    }
                                    case 1: {
                                        kotlin.r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        kotlinx.coroutines.flow.h h2 = OtableCommentsViewModel.this.onSuccess(h1, otableCommentsViewModel$moreNextComments$1$10);
                        this.L$0 = null;
                        this.label = 1;
                        return CafeAsyncStateFlow.collectWithState$default(OtableCommentsViewModel.this, h2, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        OtablePostComment otablePostComment0 = (OtablePostComment)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }

    public final N0 morePrevComments() {
        return this.d(new p(null) {
            Object L$0;
            int label;

            {
                OtableCommentsViewModel.this = otableCommentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.morePrevComments.1(OtableCommentsViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.morePrevComments.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        OtableRequestCommentId otableRequestCommentId0 = ((OtablePostComment)s0.first(((List)((i)OtableCommentsViewModel.this.getCommentsListFlow()).getValue()))).toRequestCommentId();
                        kotlinx.coroutines.flow.h h0 = OtableCommentsViewModel.this.t.invoke(OtableCommentsViewModel.this.getTableId(), OtableCommentsViewModel.this.getPostId(), OtableCommentsViewModel.this.getSortType(), otableRequestCommentId0, CommentMoreDirection.PREVIOUS, 100);
                        kotlinx.coroutines.flow.h h1 = OtableCommentsViewModel.this.onError(h0, OtableCommentsViewModel.this.S);
                        net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.morePrevComments.1.1 otableCommentsViewModel$morePrevComments$1$10 = new p(null) {
                            Object L$0;
                            int label;

                            {
                                OtableCommentsViewModel.this = otableCommentsViewModel0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.morePrevComments.1.1(OtableCommentsViewModel.this, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((OtablePostCommentsModel)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(OtablePostCommentsModel otablePostCommentsModel0, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.morePrevComments.1.1)this.create(otablePostCommentsModel0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                OtablePostCommentsModel otablePostCommentsModel0 = (OtablePostCommentsModel)this.L$0;
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.morePrevComments.1.1.1 otableCommentsViewModel$morePrevComments$1$1$10 = new p(OtableCommentsViewModel.this, null) {
                                            final OtablePostCommentsModel $it;
                                            private Object L$0;
                                            int label;

                                            {
                                                this.$it = otablePostCommentsModel0;
                                                OtableCommentsViewModel.this = otableCommentsViewModel0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.morePrevComments.1.1.1(this.$it, OtableCommentsViewModel.this, d0);
                                                d1.L$0 = object0;
                                                return d1;
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((b0)object0), ((kotlin.coroutines.d)object1));
                                            }

                                            public final Object invoke(b0 b00, kotlin.coroutines.d d0) {
                                                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.morePrevComments.1.1.1)this.create(b00, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                b0 b00 = (b0)this.L$0;
                                                if(this.label != 0) {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                                kotlin.r.throwOnFailure(object0);
                                                Iterable iterable0 = this.$it.getComments();
                                                OtableCommentsViewModel otableCommentsViewModel0 = OtableCommentsViewModel.this;
                                                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                                                for(Object object1: iterable0) {
                                                    arrayList0.add(OtablePostComment.Companion.from(((OtablePostCommentModel)object1), otableCommentsViewModel0.z));
                                                }
                                                boolean z = false;
                                                b00.addAll(0, arrayList0);
                                                if(this.$it.getHasMore() && !this.$it.getComments().isEmpty()) {
                                                    z = true;
                                                }
                                                b00.setHasPrev(z);
                                                return L.INSTANCE;
                                            }
                                        };
                                        this.L$0 = null;
                                        this.label = 1;
                                        return OtableCommentsViewModel.this.update(OtableCommentsViewModel.this.getCommentsListFlow(), otableCommentsViewModel$morePrevComments$1$1$10, this) == object1 ? object1 : L.INSTANCE;
                                    }
                                    case 1: {
                                        kotlin.r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        kotlinx.coroutines.flow.h h2 = OtableCommentsViewModel.this.onSuccess(h1, otableCommentsViewModel$morePrevComments$1$10);
                        this.L$0 = null;
                        this.label = 1;
                        return CafeAsyncStateFlow.collectWithState$default(OtableCommentsViewModel.this, h2, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        OtablePostComment otablePostComment0 = (OtablePostComment)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }

    public final void onUpdateCommentsList(b0 b00) {
        A.checkNotNullParameter(b00, "comments");
        CafeStateViewModel.launch$default(this, null, new OtableCommentsViewModel.setBottomTabBarToFirstCommentEnabled.1(this, !b00.isEmpty(), null), 1, null);
        CafeStateViewModel.launch$default(this, null, new OtableCommentsViewModel.notifyCommentCountUpdate.1(this, null), 1, null);
    }

    public final N0 reloadComments() {
        return this.d(new p(null) {
            int label;

            {
                OtableCommentsViewModel.this = otableCommentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.reloadComments.1(OtableCommentsViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.reloadComments.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        OtableCommentsViewModel.this.changeGoToLastReadCommentButton(net.daum.android.cafe.v5.presentation.screen.otable.comment.d.INSTANCE);
                        this.label = 1;
                        if(OtableCommentsViewModel.access$reloadLastReadCommentIdFromDb(OtableCommentsViewModel.this, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                OtableCommentsViewModel.fetchComments$default(OtableCommentsViewModel.this, false, false, true, 2, null);
                return L.INSTANCE;
            }
        });
    }

    public final N0 requestBlockProfile(String s) {
        A.checkNotNullParameter(s, "profileId");
        return this.d(new p(s, null) {
            final String $profileId;
            int label;

            {
                OtableCommentsViewModel.this = otableCommentsViewModel0;
                this.$profileId = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.requestBlockProfile.1(OtableCommentsViewModel.this, this.$profileId, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.requestBlockProfile.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        kotlinx.coroutines.flow.h h0 = OtableCommentsViewModel.this.x.invoke(this.$profileId);
                        net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.requestBlockProfile.1.1 otableCommentsViewModel$requestBlockProfile$1$10 = new p(null) {
                            int label;

                            {
                                OtableCommentsViewModel.this = otableCommentsViewModel0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                return new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.requestBlockProfile.1.1(OtableCommentsViewModel.this, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((BlockedUserModel)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(BlockedUserModel blockedUserModel0, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.requestBlockProfile.1.1)this.create(blockedUserModel0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        this.label = 1;
                                        if(OtableCommentsViewModel.this.z.reload(this) == object1) {
                                            return object1;
                                        }
                                        break;
                                    }
                                    case 1: {
                                        kotlin.r.throwOnFailure(object0);
                                        break;
                                    }
                                    case 2: {
                                        kotlin.r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.requestBlockProfile.1.1.1 otableCommentsViewModel$requestBlockProfile$1$1$10 = new p() {
                                    int label;

                                    {
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                        return new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.requestBlockProfile.1.1.1(d0);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((b0)object0), ((kotlin.coroutines.d)object1));
                                    }

                                    public final Object invoke(b0 b00, kotlin.coroutines.d d0) {
                                        return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.requestBlockProfile.1.1.1)this.create(b00, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        kotlin.r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 2;
                                return OtableCommentsViewModel.this.update(OtableCommentsViewModel.this.getCommentsListFlow(), otableCommentsViewModel$requestBlockProfile$1$1$10, this) == object1 ? object1 : L.INSTANCE;
                            }
                        };
                        kotlinx.coroutines.flow.h h1 = OtableCommentsViewModel.this.onSuccess(h0, otableCommentsViewModel$requestBlockProfile$1$10);
                        this.label = 1;
                        return CafeAsyncStateFlow.collectWithState$default(OtableCommentsViewModel.this, h1, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }

    public final void requestReportComment(String s) {
        A.checkNotNullParameter(s, "commentId");
        Oc.a a0 = new Oc.a(this.E, this.F, s, false, 8, null);
        this.tryEmit(this.K, a0);
    }

    public final N0 requestSuspendProfile(OtablePostComment otablePostComment0) {
        A.checkNotNullParameter(otablePostComment0, "comment");
        return CafeStateViewModel.launch$default(this, null, new p(otablePostComment0, null) {
            final OtablePostComment $comment;
            int label;

            {
                OtableCommentsViewModel.this = otableCommentsViewModel0;
                this.$comment = otablePostComment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.requestSuspendProfile.1(OtableCommentsViewModel.this, this.$comment, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.requestSuspendProfile.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        String s = this.$comment.getWriter().getProfileId();
                        this.label = 1;
                        return OtableCommentsViewModel.this.C.suspendProfile(OtableCommentsViewModel.this.getTableId(), s, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 requestUnblockProfile(String s) {
        A.checkNotNullParameter(s, "profileId");
        return this.d(new p(s, null) {
            final String $profileId;
            Object L$0;
            Object L$1;
            int label;

            {
                OtableCommentsViewModel.this = otableCommentsViewModel0;
                this.$profileId = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.requestUnblockProfile.1(OtableCommentsViewModel.this, this.$profileId, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.requestUnblockProfile.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                CafeAsyncStateFlow cafeAsyncStateFlow0;
                OtableCommentsViewModel otableCommentsViewModel0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        otableCommentsViewModel0 = OtableCommentsViewModel.this;
                        this.L$0 = otableCommentsViewModel0;
                        this.L$1 = otableCommentsViewModel0;
                        this.label = 1;
                        object0 = otableCommentsViewModel0.y.invoke(this.$profileId, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        cafeAsyncStateFlow0 = otableCommentsViewModel0;
                        break;
                    }
                    case 1: {
                        otableCommentsViewModel0 = (OtableCommentsViewModel)this.L$1;
                        cafeAsyncStateFlow0 = (CafeAsyncStateFlow)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                kotlinx.coroutines.flow.h h0 = otableCommentsViewModel0.onSuccess(((kotlinx.coroutines.flow.h)object0), new p(null) {
                    int label;

                    {
                        OtableCommentsViewModel.this = otableCommentsViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.requestUnblockProfile.1.1(OtableCommentsViewModel.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((EmptyModel)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(EmptyModel emptyModel0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.requestUnblockProfile.1.1)this.create(emptyModel0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                this.label = 1;
                                if(OtableCommentsViewModel.this.z.reload(this) == object1) {
                                    return object1;
                                }
                                break;
                            }
                            case 1: {
                                kotlin.r.throwOnFailure(object0);
                                break;
                            }
                            case 2: {
                                kotlin.r.throwOnFailure(object0);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.requestUnblockProfile.1.1.1 otableCommentsViewModel$requestUnblockProfile$1$1$10 = new p() {
                            int label;

                            {
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                return new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.requestUnblockProfile.1.1.1(d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((b0)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(b0 b00, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.requestUnblockProfile.1.1.1)this.create(b00, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                return L.INSTANCE;
                            }
                        };
                        this.label = 2;
                        return OtableCommentsViewModel.this.update(OtableCommentsViewModel.this.getCommentsListFlow(), otableCommentsViewModel$requestUnblockProfile$1$1$10, this) == object1 ? object1 : L.INSTANCE;
                    }
                });
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                return CafeAsyncStateFlow.collectWithState$default(cafeAsyncStateFlow0, h0, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
            }
        });
    }

    public final N0 requestUnsuspendProfile(OtablePostComment otablePostComment0) {
        A.checkNotNullParameter(otablePostComment0, "comment");
        return CafeStateViewModel.launch$default(this, null, new p(otablePostComment0, null) {
            final OtablePostComment $comment;
            int label;

            {
                OtableCommentsViewModel.this = otableCommentsViewModel0;
                this.$comment = otablePostComment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.requestUnsuspendProfile.1(OtableCommentsViewModel.this, this.$comment, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.requestUnsuspendProfile.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        String s = this.$comment.getWriter().getProfileId();
                        this.label = 1;
                        return OtableCommentsViewModel.this.C.unsuspendProfile(OtableCommentsViewModel.this.getTableId(), s, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 setBottomTabBarVisible(boolean z) {
        return CafeStateViewModel.launch$default(this, null, new p(z, null) {
            final boolean $isVisible;
            int label;

            {
                OtableCommentsViewModel.this = otableCommentsViewModel0;
                this.$isVisible = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.setBottomTabBarVisible.1(OtableCommentsViewModel.this, this.$isVisible, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.setBottomTabBarVisible.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        b b0 = b.copy$default(((b)((i)OtableCommentsViewModel.this.getBottomTabBarState()).getValue()), this.$isVisible, false, false, 6, null);
                        this.label = 1;
                        return OtableCommentsViewModel.this.emit(OtableCommentsViewModel.this.getBottomTabBarState(), b0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final void setFetching(boolean z) {
        this.R = z;
    }

    public final void setSortType(CommentSortType commentSortType0) {
        A.checkNotNullParameter(commentSortType0, "<set-?>");
        this.O = commentSortType0;
    }

    public final void setTargetCommentId(String s) {
        this.P = s;
    }

    public final Object toFirstComment-d1pmJ48() {
        try {
            OtablePostComment otablePostComment0 = (OtablePostComment)s0.firstOrNull(((List)((i)this.G).getValue()));
            return otablePostComment0 != null && otablePostComment0.isFirstComment() ? Boolean.valueOf(this.tryEmit(this.H, 0L)) : OtableCommentsViewModel.fetchComments$default(this, false, false, false, 4, null);
        }
        catch(Throwable throwable0) {
            return Result.constructor-impl(kotlin.r.createFailure(throwable0));
        }
    }

    public final N0 toggleRecommendComment(OtablePostComment otablePostComment0) {
        A.checkNotNullParameter(otablePostComment0, "comment");
        return this.d(new p(this, null) {
            final OtablePostComment $comment;
            boolean Z$0;
            int label;

            {
                this.$comment = otablePostComment0;
                OtableCommentsViewModel.this = otableCommentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.toggleRecommendComment.1(this.$comment, OtableCommentsViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.toggleRecommendComment.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        boolean z = this.$comment.getDidIRecommend();
                        kotlinx.coroutines.flow.h h0 = z ? OtableCommentsViewModel.this.v.invoke(OtableCommentsViewModel.this.getTableId(), OtableCommentsViewModel.this.getPostId(), this.$comment.getCommentId()) : OtableCommentsViewModel.this.u.invoke(OtableCommentsViewModel.this.getTableId(), OtableCommentsViewModel.this.getPostId(), this.$comment.getCommentId());
                        kotlinx.coroutines.flow.h h1 = OtableCommentsViewModel.this.onSuccess(h0, new p(this.$comment, OtableCommentsViewModel.this, null) {
                            final OtablePostComment $comment;
                            final boolean $curVal;
                            Object L$0;
                            Object L$1;
                            int label;

                            {
                                this.$curVal = z;
                                this.$comment = otablePostComment0;
                                OtableCommentsViewModel.this = otableCommentsViewModel0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.toggleRecommendComment.1.1(this.$curVal, this.$comment, OtableCommentsViewModel.this, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((CommentRecommendResultModel)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(CommentRecommendResultModel commentRecommendResultModel0, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.toggleRecommendComment.1.1)this.create(commentRecommendResultModel0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                CommentRecommendResultModel commentRecommendResultModel0 = (CommentRecommendResultModel)this.L$0;
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        OtablePostComment otablePostComment0 = OtablePostComment.copy$default(this.$comment, null, null, null, commentRecommendResultModel0.getRecommendCount(), null, null, null, null, null, null, false, null, false, !this.$curVal, false, null, false, null, null, 0x7DFF7, null);
                                        OtableCommentsViewModel.access$replaceCommentWithoutUpdatingList(OtableCommentsViewModel.this, otablePostComment0);
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.label = 1;
                                        return OtableCommentsViewModel.this.emit(OtableCommentsViewModel.this.getOnUpdateCommentEvent(), otablePostComment0, this) == object1 ? object1 : L.INSTANCE;
                                    }
                                    case 1: {
                                        OtablePostComment otablePostComment1 = (OtablePostComment)this.L$1;
                                        kotlin.r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        });
                        this.Z$0 = z;
                        this.label = 1;
                        return CafeAsyncStateFlow.collectWithState$default(OtableCommentsViewModel.this, h1, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }

    public final N0 updateComment(OtablePostComment otablePostComment0) {
        A.checkNotNullParameter(otablePostComment0, "targetComment");
        return this.d(new p(otablePostComment0, null) {
            final OtablePostComment $targetComment;
            int I$0;
            Object L$0;
            int label;

            {
                OtableCommentsViewModel.this = otableCommentsViewModel0;
                this.$targetComment = otablePostComment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.updateComment.1(OtableCommentsViewModel.this, this.$targetComment, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.updateComment.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        b0 b00 = (b0)((i)OtableCommentsViewModel.this.getCommentsListFlow()).getValue();
                        OtablePostComment otablePostComment0 = this.$targetComment;
                        int v = 0;
                        Iterator iterator0 = b00.iterator();
                        while(true) {
                            if(!iterator0.hasNext()) {
                                v = -1;
                                break;
                            }
                            Object object2 = iterator0.next();
                            if(A.areEqual(((OtablePostComment)object2).getCommentId(), otablePostComment0.getCommentId())) {
                                break;
                            }
                            ++v;
                        }
                        if(v != -1) {
                            net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.updateComment.1.1 otableCommentsViewModel$updateComment$1$10 = new p(this.$targetComment, null) {
                                final int $curIdx;
                                final OtablePostComment $targetComment;
                                private Object L$0;
                                int label;

                                {
                                    this.$curIdx = v;
                                    this.$targetComment = otablePostComment0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                    kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.updateComment.1.1(this.$curIdx, this.$targetComment, d0);
                                    d1.L$0 = object0;
                                    return d1;
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((b0)object0), ((kotlin.coroutines.d)object1));
                                }

                                public final Object invoke(b0 b00, kotlin.coroutines.d d0) {
                                    return ((net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsViewModel.updateComment.1.1)this.create(b00, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    b0 b00 = (b0)this.L$0;
                                    if(this.label != 0) {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                    kotlin.r.throwOnFailure(object0);
                                    b00.remove(this.$curIdx);
                                    b00.add(this.$curIdx, this.$targetComment);
                                    b00.setScrollToCommentIdAfterLoaded(this.$targetComment.commentIdAsLong());
                                    return L.INSTANCE;
                                }
                            };
                            this.L$0 = null;
                            this.I$0 = v;
                            this.label = 1;
                            return OtableCommentsViewModel.this.update(OtableCommentsViewModel.this.getCommentsListFlow(), otableCommentsViewModel$updateComment$1$10, this) == object1 ? object1 : L.INSTANCE;
                        }
                        OtableRequestCommentId otableRequestCommentId0 = this.$targetComment.toRequestCommentId();
                        this.L$0 = null;
                        this.I$0 = -1;
                        this.label = 2;
                        return OtableCommentsViewModel.c(OtableCommentsViewModel.this, otableRequestCommentId0, false, false, false, this, 12) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        b0 b01 = (b0)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    case 2: {
                        b0 b02 = (b0)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }
}

