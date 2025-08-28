package net.daum.android.cafe.v5.presentation.screen.otable.post;

import Ic.a;
import Kc.k;
import Kc.m;
import Qc.c;
import U7.l;
import U7.p;
import U7.q;
import androidx.lifecycle.r0;
import java.util.List;
import java.util.Set;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.N0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.comment.LastReadCommentId;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.model.history.ReadUnreadCheckable.Table;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.util.h0;
import net.daum.android.cafe.v5.data.repository.V;
import net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl;
import net.daum.android.cafe.v5.domain.feature.OtableProfileSuspendFeature;
import net.daum.android.cafe.v5.domain.feature.i;
import net.daum.android.cafe.v5.domain.feature.n;
import net.daum.android.cafe.v5.domain.model.BlockedUserModel;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.CommentRecommendResultModel;
import net.daum.android.cafe.v5.domain.model.EmptyModel;
import net.daum.android.cafe.v5.domain.model.ErrorHandleParam;
import net.daum.android.cafe.v5.domain.model.OtablePostRecommendResultModel;
import net.daum.android.cafe.v5.domain.model.OtablePostUnRecommendResultModel;
import net.daum.android.cafe.v5.domain.model.PostIdModel;
import net.daum.android.cafe.v5.domain.model.WebViewPostModel;
import net.daum.android.cafe.v5.domain.usecase.block.DefaultCheckBlockedProfileUseCase;
import net.daum.android.cafe.v5.domain.usecase.block.h;
import net.daum.android.cafe.v5.domain.usecase.post.f;
import net.daum.android.cafe.v5.domain.usecase.post.g;
import net.daum.android.cafe.v5.domain.usecase.post.j;
import net.daum.android.cafe.v5.domain.usecase.readunread.d;
import net.daum.android.cafe.v5.domain.usecase.readunread.e;
import net.daum.android.cafe.v5.domain.usecase.user.GetUserSideMenuUseCase;
import net.daum.android.cafe.v5.domain.usecase.user.b;
import net.daum.android.cafe.v5.domain.usecase.user.s;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Companion;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;
import net.daum.android.cafe.v5.presentation.model.PostOption;
import net.daum.android.cafe.v5.presentation.model.WriterSuspendStatus;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u0000\u00F2\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u001A\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004:\u0002\u00C2\u0001B\u00D7\u0001\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\u0006\u0010\u0011\u001A\u00020\u0012\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u0012\u0006\u0010\u0015\u001A\u00020\u0016\u0012\u0006\u0010\u0017\u001A\u00020\u0018\u0012\u0006\u0010\u0019\u001A\u00020\u001A\u0012\u0006\u0010\u001B\u001A\u00020\u001C\u0012\u0006\u0010\u001D\u001A\u00020\u001E\u0012\u0006\u0010\u001F\u001A\u00020 \u0012\b\b\u0001\u0010!\u001A\u00020\"\u0012\u0006\u0010#\u001A\u00020$\u0012\u0006\u0010%\u001A\u00020&\u0012\u0006\u0010\'\u001A\u00020(\u0012\u0006\u0010)\u001A\u00020*\u0012\u0006\u0010+\u001A\u00020,\u0012\u0006\u0010-\u001A\u00020.\u0012\u0006\u0010/\u001A\u000200\u0012\u0006\u00101\u001A\u000202\u0012\b\b\u0001\u00103\u001A\u000204\u0012\b\b\u0001\u00105\u001A\u000206\u00A2\u0006\u0004\b7\u00108J\u0007\u0010\u0080\u0001\u001A\u00020LJ\f\u0010\u0081\u0001\u001A\u0005\u0018\u00010\u0082\u0001H\u0002J\u0007\u0010\u0083\u0001\u001A\u00020BJ\u001E\u0010\u0084\u0001\u001A\u00030\u0085\u00012\u0014\u0010\u0086\u0001\u001A\u000F\u0012\u0005\u0012\u00030\u0085\u00010\u0087\u0001j\u0003`\u0088\u0001J\u001C\u0010\u0089\u0001\u001A\u00030\u008A\u00012\u0007\u0010\u008B\u0001\u001A\u00020B2\t\b\u0002\u0010\u008C\u0001\u001A\u00020BJ\u001B\u0010\u008D\u0001\u001A\u00030\u008A\u00012\u0007\u0010\u008E\u0001\u001A\u0002062\b\u0010\u008F\u0001\u001A\u00030\u0090\u0001J\u0012\u0010\u0091\u0001\u001A\u00030\u008A\u00012\b\u0010\u0092\u0001\u001A\u00030\u0093\u0001J\u001A\u0010\u0094\u0001\u001A\u00030\u0085\u00012\u0007\u0010\u0095\u0001\u001A\u000206H\u0082@\u00A2\u0006\u0003\u0010\u0096\u0001J\u001A\u0010\u0097\u0001\u001A\u00030\u008A\u00012\u0007\u0010\u0098\u0001\u001A\u0002062\u0007\u0010\u0099\u0001\u001A\u00020BJ\u0015\u0010\u009A\u0001\u001A\u00030\u008A\u00012\u000B\b\u0002\u0010\u009B\u0001\u001A\u0004\u0018\u000106J\u0015\u0010\u009C\u0001\u001A\u00030\u008A\u00012\u000B\b\u0002\u0010\u009D\u0001\u001A\u0004\u0018\u000106J\u001E\u0010\u009E\u0001\u001A\u00030\u0085\u00012\u000B\b\u0002\u0010\u009D\u0001\u001A\u0004\u0018\u000106H\u0082@\u00A2\u0006\u0003\u0010\u0096\u0001J\u0011\u0010\u009F\u0001\u001A\u00030\u0085\u00012\u0007\u0010\u0099\u0001\u001A\u00020BJ\u0011\u0010\u00A0\u0001\u001A\u00030\u0085\u00012\u0007\u0010\u00A1\u0001\u001A\u00020BJ\b\u0010\u00A2\u0001\u001A\u00030\u0085\u0001J\u0011\u0010\u00A3\u0001\u001A\u00030\u008A\u00012\u0007\u0010\u00A4\u0001\u001A\u00020\\J\u0011\u0010\u00A5\u0001\u001A\u00030\u008A\u00012\u0007\u0010\u00A6\u0001\u001A\u00020BJ\u0012\u0010\u00A7\u0001\u001A\u00030\u008A\u00012\b\u0010\u00A8\u0001\u001A\u00030\u00A9\u0001J\u0011\u0010\u00AA\u0001\u001A\u00030\u008A\u00012\u0007\u0010\u00AB\u0001\u001A\u00020BJ\b\u0010\u00AC\u0001\u001A\u00030\u0085\u0001J\b\u0010\u00AD\u0001\u001A\u00030\u0085\u0001J\u0011\u0010\u00AE\u0001\u001A\u00030\u0085\u00012\u0007\u0010\u0098\u0001\u001A\u000206J\b\u0010\u00AF\u0001\u001A\u00030\u008A\u0001J\u0011\u0010\u00B0\u0001\u001A\u00030\u008A\u00012\u0007\u0010\u008E\u0001\u001A\u000206J\u0011\u0010\u00B1\u0001\u001A\u00030\u008A\u00012\u0007\u0010\u008E\u0001\u001A\u000206J\u0012\u0010\u00B2\u0001\u001A\u00030\u008A\u00012\b\u0010\u00A8\u0001\u001A\u00030\u00A9\u0001J\u001B\u0010\u00B3\u0001\u001A\u00030\u008A\u00012\b\u0010\u00B4\u0001\u001A\u00030\u00A9\u00012\u0007\u0010\u0099\u0001\u001A\u00020BJ\u0011\u0010\u00B5\u0001\u001A\u00030\u008A\u00012\u0007\u0010\u00B6\u0001\u001A\u00020rJ\b\u0010\u00B7\u0001\u001A\u00030\u008A\u0001J\u0012\u0010\u00B8\u0001\u001A\u00030\u0085\u00012\b\u0010\u00B9\u0001\u001A\u00030\u0090\u0001J\u001B\u0010\u00BA\u0001\u001A\u00030\u008A\u00012\u0007\u0010\u008E\u0001\u001A\u0002062\b\u0010\u00B9\u0001\u001A\u00030\u0090\u0001J\u0012\u0010\u00BB\u0001\u001A\u00030\u008A\u00012\b\u0010\u00B9\u0001\u001A\u00030\u0082\u0001J\u0011\u0010\u00BC\u0001\u001A\u00030\u008A\u00012\u0007\u0010\u00BD\u0001\u001A\u00020BJ\u0013\u0010\u00BE\u0001\u001A\u00030\u008A\u00012\t\u0010\u00BF\u0001\u001A\u0004\u0018\u000106J\u0012\u0010\u00C0\u0001\u001A\u00030\u008A\u00012\b\u0010\u00C1\u0001\u001A\u00030\u0082\u0001R\u000E\u0010\u0005\u001A\u00020\u0006X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\bX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\nX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\fX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\r\u001A\u00020\u000EX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000F\u001A\u00020\u0010X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0011\u001A\u00020\u0012X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0013\u001A\u00020\u0014X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0015\u001A\u00020\u0016X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0017\u001A\u00020\u0018X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0019\u001A\u00020\u001AX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001B\u001A\u00020\u001CX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001D\u001A\u00020\u001EX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001F\u001A\u00020 X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010!\u001A\u00020\"X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010#\u001A\u00020$X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010%\u001A\u00020&X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\'\u001A\u00020(X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010)\u001A\u00020*X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010+\u001A\u00020,X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010-\u001A\u00020.X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010/\u001A\u000200X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u00101\u001A\u000202X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0011\u00103\u001A\u000204\u00A2\u0006\b\n\u0000\u001A\u0004\b9\u0010:R\u0011\u00105\u001A\u000206\u00A2\u0006\b\n\u0000\u001A\u0004\b;\u0010<R\u0011\u0010=\u001A\u00020>\u00A2\u0006\b\n\u0000\u001A\u0004\b?\u0010@R\u0011\u0010A\u001A\u00020B\u00A2\u0006\b\n\u0000\u001A\u0004\bA\u0010CR\u000E\u0010D\u001A\u000206X\u0082\u0004\u00A2\u0006\u0002\n\u0000R(\u0010F\u001A\u0004\u0018\u0001062\b\u0010E\u001A\u0004\u0018\u0001068F@FX\u0086\u000E\u00A2\u0006\f\u001A\u0004\bG\u0010<\"\u0004\bH\u0010IR\u0019\u0010J\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010L0K\u00A2\u0006\b\n\u0000\u001A\u0004\bM\u0010NR\u0017\u0010O\u001A\b\u0012\u0004\u0012\u00020P0K\u00A2\u0006\b\n\u0000\u001A\u0004\bQ\u0010NR\u001F\u0010R\u001A\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020L\u0018\u00010T0S\u00A2\u0006\b\n\u0000\u001A\u0004\bU\u0010VR\u0017\u0010W\u001A\b\u0012\u0004\u0012\u00020X0K\u00A2\u0006\b\n\u0000\u001A\u0004\bY\u0010NR\u0017\u0010Z\u001A\b\u0012\u0004\u0012\u00020\\0[\u00A2\u0006\b\n\u0000\u001A\u0004\b]\u0010^R\u0017\u0010_\u001A\b\u0012\u0004\u0012\u00020B0K\u00A2\u0006\b\n\u0000\u001A\u0004\b_\u0010NR\u0017\u0010`\u001A\b\u0012\u0004\u0012\u00020a0K\u00A2\u0006\b\n\u0000\u001A\u0004\bb\u0010NR\u0017\u0010c\u001A\b\u0012\u0004\u0012\u00020B0[\u00A2\u0006\b\n\u0000\u001A\u0004\bd\u0010^R\u0017\u0010e\u001A\b\u0012\u0004\u0012\u00020f0[\u00A2\u0006\b\n\u0000\u001A\u0004\bg\u0010^R\u0017\u0010h\u001A\b\u0012\u0004\u0012\u00020i0[\u00A2\u0006\b\n\u0000\u001A\u0004\bj\u0010^R\u0017\u0010k\u001A\b\u0012\u0004\u0012\u00020l0[\u00A2\u0006\b\n\u0000\u001A\u0004\bm\u0010^R\u0017\u0010n\u001A\b\u0012\u0004\u0012\u00020o0[\u00A2\u0006\b\n\u0000\u001A\u0004\bp\u0010^R\u0017\u0010q\u001A\b\u0012\u0004\u0012\u00020r0[\u00A2\u0006\b\n\u0000\u001A\u0004\bs\u0010^R\u001A\u0010t\u001A\u00020uX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bv\u0010w\"\u0004\bx\u0010yR\u0011\u0010z\u001A\u00020{\u00A2\u0006\b\n\u0000\u001A\u0004\b|\u0010}R\u000E\u0010~\u001A\u00020\u007FX\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006\u00C3\u0001"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OtablePostViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "getWebViewPostUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/post/GetWebViewPostUseCase;", "getWebViewCommentsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/post/GetWebViewCommentsUseCase;", "setRecommendPostUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/post/SetRecommendPostUseCase;", "setUnRecommendPostUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/post/SetUnRecommendPostUseCase;", "recommendCommentUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/comment/AddOtablePostCommentRecommendUseCase;", "unRecommendCommentUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/comment/DeleteOtablePostCommentRecommendUseCase;", "deletePostUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/post/DeleteOtablePostUseCase;", "blockUserUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/block/OcafeBlockProfileUseCase;", "unblockUserUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/block/OcafeUnblockProfileUseCase;", "checkBlockedProfileUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/block/DefaultCheckBlockedProfileUseCase;", "updateReadPostAndCommentUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/readunread/UpdateReadPostAndCommentUseCase;", "getReadPostLatestCommentIdUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/readunread/GetReadPostLatestCommentIdUseCase;", "otableProfileSuspendFeature", "Lnet/daum/android/cafe/v5/domain/feature/OtableProfileSuspendFeature;", "ocafeFavoriteGuideRepository", "Lnet/daum/android/cafe/v5/domain/feature/OcafeFavoriteGuideRepository;", "openCommentInputUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/OpenCommentInputUseCase;", "closeCommentInputUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/CloseCommentInputUseCase;", "registerNoticeUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/otable/RegisterNoticeUseCase;", "unregisterNoticeUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/otable/UnregisterNoticeUseCase;", "postUpdateEventBus", "Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;", "otableEventBus", "Lnet/daum/android/cafe/v5/presentation/screen/OtableEventBus;", "visitLogRepository", "Lnet/daum/android/cafe/v5/data/repository/VisitLogRepository;", "getFavoriteTableListUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/GetUserSideMenuUseCase;", "tableId", "", "postId", "", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lnet/daum/android/cafe/v5/domain/usecase/post/GetWebViewPostUseCase;Lnet/daum/android/cafe/v5/domain/usecase/post/GetWebViewCommentsUseCase;Lnet/daum/android/cafe/v5/domain/usecase/post/SetRecommendPostUseCase;Lnet/daum/android/cafe/v5/domain/usecase/post/SetUnRecommendPostUseCase;Lnet/daum/android/cafe/v5/domain/usecase/comment/AddOtablePostCommentRecommendUseCase;Lnet/daum/android/cafe/v5/domain/usecase/comment/DeleteOtablePostCommentRecommendUseCase;Lnet/daum/android/cafe/v5/domain/usecase/post/DeleteOtablePostUseCase;Lnet/daum/android/cafe/v5/domain/usecase/block/OcafeBlockProfileUseCase;Lnet/daum/android/cafe/v5/domain/usecase/block/OcafeUnblockProfileUseCase;Lnet/daum/android/cafe/v5/domain/usecase/block/DefaultCheckBlockedProfileUseCase;Lnet/daum/android/cafe/v5/domain/usecase/readunread/UpdateReadPostAndCommentUseCase;Lnet/daum/android/cafe/v5/domain/usecase/readunread/GetReadPostLatestCommentIdUseCase;Lnet/daum/android/cafe/v5/domain/feature/OtableProfileSuspendFeature;Lnet/daum/android/cafe/v5/domain/feature/OcafeFavoriteGuideRepository;Lnet/daum/android/cafe/v5/domain/usecase/user/OpenCommentInputUseCase;Lnet/daum/android/cafe/v5/domain/usecase/user/CloseCommentInputUseCase;Lnet/daum/android/cafe/v5/domain/usecase/otable/RegisterNoticeUseCase;Lnet/daum/android/cafe/v5/domain/usecase/otable/UnregisterNoticeUseCase;Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;Lnet/daum/android/cafe/v5/presentation/screen/OtableEventBus;Lnet/daum/android/cafe/v5/data/repository/VisitLogRepository;Lnet/daum/android/cafe/v5/domain/usecase/user/GetUserSideMenuUseCase;JLjava/lang/String;)V", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "viewType", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OtablePostViewType;", "getViewType", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OtablePostViewType;", "isNormalViewType", "", "()Z", "searchCtx", "value", "fileSrc", "getFileSrc", "setFileSrc", "(Ljava/lang/String;)V", "postInfoFlow", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/WebViewPostInfo;", "getPostInfoFlow", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "errorLayoutStatusFlow", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "getErrorLayoutStatusFlow", "uiState", "Lkotlinx/coroutines/flow/Flow;", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState;", "getUiState", "()Lkotlinx/coroutines/flow/Flow;", "commentsFlow", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/WebViewComments;", "getCommentsFlow", "pageTypeEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OtablePostPageType;", "getPageTypeEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "isNightMode", "bottomTabBarState", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/composable/OtablePostBottomTabBarState;", "getBottomTabBarState", "unRecommendToggleEvent", "getUnRecommendToggleEvent", "updateCommentEvent", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/event/OtableCommentUpdateEvent;", "getUpdateCommentEvent", "openCommentWriterEvent", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/event/OpenCommentWriterEvent;", "getOpenCommentWriterEvent", "otablePostDeletedEvent", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/event/OtablePostDeletedEvent;", "getOtablePostDeletedEvent", "reportEvent", "Lnet/daum/android/cafe/v5/presentation/report/OcafeReportData;", "getReportEvent", "showFavoriteGuidePopupEvent", "Lnet/daum/android/cafe/favorite/FavoriteState;", "getShowFavoriteGuidePopupEvent", "previousLatestCommentId", "Lnet/daum/android/cafe/activity/comment/LastReadCommentId;", "getPreviousLatestCommentId", "()Lnet/daum/android/cafe/activity/comment/LastReadCommentId;", "setPreviousLatestCommentId", "(Lnet/daum/android/cafe/activity/comment/LastReadCommentId;)V", "json", "Lkotlinx/serialization/json/Json;", "getJson", "()Lkotlinx/serialization/json/Json;", "errorHandler", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/error/OtablePostErrorHandler;", "requirePostInfo", "commentInputClosed", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/CommentInputStatus;", "isCommentInputClosed", "checkCommentInputClosedAndAlert", "", "doNext", "Lkotlin/Function0;", "Lnet/daum/android/cafe/extension/CafeAction;", "loadPost", "Lkotlinx/coroutines/Job;", "finishViewOnError", "resetIsNightMode", "updatePostWithSuspendProfile", "profileId", "status", "Lnet/daum/android/cafe/v5/presentation/model/WriterSuspendStatus;", "updateLatestCommentid", "postComment", "Lnet/daum/android/cafe/v5/presentation/model/OtablePostComment;", "loadAndUpdateLatestCommentId", "latestCommentId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommendComment", "commentId", "didIRecommend", "startWriteComment", "parentCommentId", "requestComments", "focusRequestedCommentId", "fetchComments", "toggleRecommendPost", "toggleUnRecommendPost", "didIUnRecommend", "toggleNightMode", "setBottomTabBarType", "pageType", "setBottomTabBarVisible", "isVisible", "setBottomTabBarCommentCount", "commentCount", "", "setBottomTabBarMoreEnabled", "enabled", "deleteThisPost", "reportThisPost", "reportComment", "blockThisPost", "blockUserProfile", "unblockUserProfile", "onUpdateCommentCount", "onUpdateRecommendCount", "recommendCount", "visitOtablePost", "favoriteState", "postponeFavoriteGuidePopup", "requestSuspendPostWriter", "toStatus", "requestSuspendProfile", "requestChangeCommentInput", "requestNoticePost", "toNotice", "onUpdateNotice", "noticePostId", "onUpdateCommentInputClosed", "commentInputStatus", "Factory", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtablePostViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final h A;
    public final DefaultCheckBlockedProfileUseCase B;
    public final e C;
    public final d D;
    public final OtableProfileSuspendFeature E;
    public final i F;
    public final s G;
    public final b H;
    public final k I;
    public final m J;
    public final Qc.e K;
    public final c L;
    public final V M;
    public final GetUserSideMenuUseCase N;
    public final long O;
    public final String P;
    public final OtablePostViewType Q;
    public final boolean R;
    public final String S;
    public final t T;
    public final t U;
    public final kotlinx.coroutines.flow.h V;
    public final t W;
    public final r X;
    public final t Y;
    public final t Z;
    public final r a0;
    public final r b0;
    public final r c0;
    public final r d0;
    public final r e0;
    public final r f0;
    public LastReadCommentId g0;
    public final kotlinx.serialization.json.b h0;
    public final pd.b i0;
    public final r0 r;
    public final g s;
    public final f t;
    public final net.daum.android.cafe.v5.domain.usecase.post.i u;
    public final j v;
    public final a w;
    public final Ic.d x;
    public final net.daum.android.cafe.v5.domain.usecase.post.b y;
    public final net.daum.android.cafe.v5.domain.usecase.block.g z;

    public OtablePostViewModel(r0 r00, g g0, f f0, net.daum.android.cafe.v5.domain.usecase.post.i i0, j j0, a a0, Ic.d d0, net.daum.android.cafe.v5.domain.usecase.post.b b0, net.daum.android.cafe.v5.domain.usecase.block.g g1, h h0, DefaultCheckBlockedProfileUseCase defaultCheckBlockedProfileUseCase0, e e0, d d1, OtableProfileSuspendFeature otableProfileSuspendFeature0, i i1, s s0, b b1, k k0, m m0, Qc.e e1, c c0, V v0, GetUserSideMenuUseCase getUserSideMenuUseCase0, long v1, String s1) {
        A.checkNotNullParameter(r00, "handle");
        A.checkNotNullParameter(g0, "getWebViewPostUseCase");
        A.checkNotNullParameter(f0, "getWebViewCommentsUseCase");
        A.checkNotNullParameter(i0, "setRecommendPostUseCase");
        A.checkNotNullParameter(j0, "setUnRecommendPostUseCase");
        A.checkNotNullParameter(a0, "recommendCommentUseCase");
        A.checkNotNullParameter(d0, "unRecommendCommentUseCase");
        A.checkNotNullParameter(b0, "deletePostUseCase");
        A.checkNotNullParameter(g1, "blockUserUseCase");
        A.checkNotNullParameter(h0, "unblockUserUseCase");
        A.checkNotNullParameter(defaultCheckBlockedProfileUseCase0, "checkBlockedProfileUseCase");
        A.checkNotNullParameter(e0, "updateReadPostAndCommentUseCase");
        A.checkNotNullParameter(d1, "getReadPostLatestCommentIdUseCase");
        A.checkNotNullParameter(otableProfileSuspendFeature0, "otableProfileSuspendFeature");
        A.checkNotNullParameter(i1, "ocafeFavoriteGuideRepository");
        A.checkNotNullParameter(s0, "openCommentInputUseCase");
        A.checkNotNullParameter(b1, "closeCommentInputUseCase");
        A.checkNotNullParameter(k0, "registerNoticeUseCase");
        A.checkNotNullParameter(m0, "unregisterNoticeUseCase");
        A.checkNotNullParameter(e1, "postUpdateEventBus");
        A.checkNotNullParameter(c0, "otableEventBus");
        A.checkNotNullParameter(v0, "visitLogRepository");
        A.checkNotNullParameter(getUserSideMenuUseCase0, "getFavoriteTableListUseCase");
        A.checkNotNullParameter(s1, "postId");
        super(null, 1, null);
        this.r = r00;
        this.s = g0;
        this.t = f0;
        this.u = i0;
        this.v = j0;
        this.w = a0;
        this.x = d0;
        this.y = b0;
        this.z = g1;
        this.A = h0;
        this.B = defaultCheckBlockedProfileUseCase0;
        this.C = e0;
        this.D = d1;
        this.E = otableProfileSuspendFeature0;
        this.F = i1;
        this.G = s0;
        this.H = b1;
        this.I = k0;
        this.J = m0;
        this.K = e1;
        this.L = c0;
        this.M = v0;
        this.N = getUserSideMenuUseCase0;
        this.O = v1;
        this.P = s1;
        Object object0 = r00.get("VIEW_TYPE");
        A.checkNotNull(object0);
        this.Q = (OtablePostViewType)object0;
        this.R = ((OtablePostViewType)object0).isNormal();
        Object object1 = r00.get("SEARCH_CTX");
        A.checkNotNull(object1);
        this.S = (String)object1;
        t t0 = CafeFlow.Companion.stateFlow(null);
        this.T = t0;
        t t1 = CafeFlow.Companion.stateFlow(ErrorLayoutType.NONE);
        this.U = t1;
        this.V = kotlinx.coroutines.flow.j.combine(t0, t1, new q() {
            Object L$0;
            Object L$1;
            int label;

            {
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((U0)object0), ((ErrorLayoutType)object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(U0 u00, ErrorLayoutType errorLayoutType0, kotlin.coroutines.d d0) {
                net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.uiState.1 otablePostViewModel$uiState$10 = new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.uiState.1(d0);
                otablePostViewModel$uiState$10.L$0 = u00;
                otablePostViewModel$uiState$10.L$1 = errorLayoutType0;
                return otablePostViewModel$uiState$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                U0 u00 = (U0)this.L$0;
                ErrorLayoutType errorLayoutType0 = (ErrorLayoutType)this.L$1;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                if(u00 != null && errorLayoutType0 == ErrorLayoutType.NONE) {
                    return new Success(u00);
                }
                return errorLayoutType0 != ErrorLayoutType.NONE ? new Error(Companion.error$default(OcafeError.Companion, errorLayoutType0, null, 2, null), null, false, 6, null) : null;
            }
        });
        S0 s00 = new S0(null, null, 0, null, null, 0x1F, null);
        this.W = CafeFlow.Companion.stateFlow(s00);
        this.X = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        Boolean boolean0 = Boolean.valueOf(h0.INSTANCE.isNightMode());
        this.Y = CafeFlow.Companion.stateFlow(boolean0);
        od.d d2 = new od.d(null, false, 0, false, 15, null);
        this.Z = CafeFlow.Companion.stateFlow(d2);
        this.a0 = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.b0 = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.c0 = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.d0 = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.e0 = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.f0 = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.g0 = new LastReadCommentId(null, false, 3, null);
        this.h0 = kotlinx.serialization.json.t.Json$default(null, new S(2), 1, null);
        this.i0 = new pd.b(new T(this, 1));
        kotlinx.coroutines.flow.j.launchIn(kotlinx.coroutines.flow.j.onEach(((net.daum.android.cafe.v5.domain.feature.m)otableProfileSuspendFeature0.connectFlow(this)).getResultEvent(), new p(null) {
            Object L$0;
            int label;

            {
                OtablePostViewModel.this = otablePostViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.1.1(OtablePostViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((n)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(n n0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.1.1)this.create(n0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                n n0 = (n)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                OtablePostViewModel.this.updatePostWithSuspendProfile(n0.getProfileId(), n0.getStatus());
                return L.INSTANCE;
            }
        }), this.getScope());
    }

    public static final Object access$loadAndUpdateLatestCommentId(OtablePostViewModel otablePostViewModel0, String s, kotlin.coroutines.d d0) {
        OtablePostViewModel otablePostViewModel1;
        String s2;
        Table readUnreadCheckable$Table1;
        OtablePostViewModel.loadAndUpdateLatestCommentId.1 otablePostViewModel$loadAndUpdateLatestCommentId$10;
        otablePostViewModel0.getClass();
        if(d0 instanceof OtablePostViewModel.loadAndUpdateLatestCommentId.1) {
            otablePostViewModel$loadAndUpdateLatestCommentId$10 = (OtablePostViewModel.loadAndUpdateLatestCommentId.1)d0;
            int v = otablePostViewModel$loadAndUpdateLatestCommentId$10.label;
            if((v & 0x80000000) == 0) {
                otablePostViewModel$loadAndUpdateLatestCommentId$10 = new OtablePostViewModel.loadAndUpdateLatestCommentId.1(otablePostViewModel0, d0);
            }
            else {
                otablePostViewModel$loadAndUpdateLatestCommentId$10.label = v ^ 0x80000000;
            }
        }
        else {
            otablePostViewModel$loadAndUpdateLatestCommentId$10 = new OtablePostViewModel.loadAndUpdateLatestCommentId.1(otablePostViewModel0, d0);
        }
        Object object0 = otablePostViewModel$loadAndUpdateLatestCommentId$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(otablePostViewModel$loadAndUpdateLatestCommentId$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                readUnreadCheckable$Table1 = ReadUnreadCheckable.Companion.createTableParam(otablePostViewModel0.O, otablePostViewModel0.P);
                otablePostViewModel$loadAndUpdateLatestCommentId$10.L$0 = s;
                otablePostViewModel$loadAndUpdateLatestCommentId$10.L$1 = readUnreadCheckable$Table1;
                otablePostViewModel$loadAndUpdateLatestCommentId$10.L$2 = otablePostViewModel0;
                otablePostViewModel$loadAndUpdateLatestCommentId$10.label = 1;
                object0 = otablePostViewModel0.D.invoke(readUnreadCheckable$Table1, otablePostViewModel$loadAndUpdateLatestCommentId$10);
                if(object0 != object1) {
                    s2 = s;
                    otablePostViewModel1 = otablePostViewModel0;
                    goto label_33;
                }
                break;
            }
            case 1: {
                otablePostViewModel1 = (OtablePostViewModel)otablePostViewModel$loadAndUpdateLatestCommentId$10.L$2;
                readUnreadCheckable$Table1 = (Table)otablePostViewModel$loadAndUpdateLatestCommentId$10.L$1;
                s2 = (String)otablePostViewModel$loadAndUpdateLatestCommentId$10.L$0;
                kotlin.r.throwOnFailure(object0);
            label_33:
                otablePostViewModel1.g0 = (LastReadCommentId)object0;
                otablePostViewModel$loadAndUpdateLatestCommentId$10.L$0 = null;
                otablePostViewModel$loadAndUpdateLatestCommentId$10.L$1 = null;
                otablePostViewModel$loadAndUpdateLatestCommentId$10.L$2 = null;
                otablePostViewModel$loadAndUpdateLatestCommentId$10.label = 2;
                if(otablePostViewModel0.C.invoke(readUnreadCheckable$Table1, s2, otablePostViewModel$loadAndUpdateLatestCommentId$10) != object1) {
                    return L.INSTANCE;
                }
                break;
            }
            case 2: {
                Table readUnreadCheckable$Table0 = (Table)otablePostViewModel$loadAndUpdateLatestCommentId$10.L$1;
                String s1 = (String)otablePostViewModel$loadAndUpdateLatestCommentId$10.L$0;
                kotlin.r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return object1;
    }

    public final Object b(String s, kotlin.coroutines.d d0) {
        Object object0 = CafeAsyncStateFlow.collectWithState$default(this, this.onSuccess(this.showLoading(this.t.invoke(this.O, this.P)), new OtablePostViewModel.fetchComments.2(this, s, null)), null, d0, 1, null);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final N0 blockThisPost() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            Object L$0;
            int label;

            {
                OtablePostViewModel.this = otablePostViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.blockThisPost.1(OtablePostViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.blockThisPost.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        U0 u00 = (U0)((net.daum.android.cafe.v5.presentation.base.i)OtablePostViewModel.this.getPostInfoFlow()).getValue();
                        if(u00 != null) {
                            String s = u00.getWriterProfileId();
                            if(s != null) {
                                kotlinx.coroutines.flow.h h0 = OtablePostViewModel.this.z.invoke(s);
                                net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.blockThisPost.1.1 otablePostViewModel$blockThisPost$1$10 = new p(null) {
                                    int label;

                                    {
                                        OtablePostViewModel.this = otablePostViewModel0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                        return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.blockThisPost.1.1(OtablePostViewModel.this, d0);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((BlockedUserModel)object0), ((kotlin.coroutines.d)object1));
                                    }

                                    public final Object invoke(BlockedUserModel blockedUserModel0, kotlin.coroutines.d d0) {
                                        return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.blockThisPost.1.1)this.create(blockedUserModel0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        kotlin.r.throwOnFailure(object0);
                                        OtablePostViewModel.this.tryEmit(OtablePostViewModel.this.getOnBackPressEvent(), L.INSTANCE);
                                        return L.INSTANCE;
                                    }
                                };
                                kotlinx.coroutines.flow.h h1 = OtablePostViewModel.this.onSuccess(h0, otablePostViewModel$blockThisPost$1$10);
                                this.L$0 = null;
                                this.label = 1;
                                return CafeAsyncStateFlow.collectWithState$default(OtablePostViewModel.this, h1, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: {
                        String s1 = (String)this.L$0;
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

    public final N0 blockUserProfile(String s) {
        A.checkNotNullParameter(s, "profileId");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $profileId;
            int label;

            {
                OtablePostViewModel.this = otablePostViewModel0;
                this.$profileId = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.blockUserProfile.1(OtablePostViewModel.this, this.$profileId, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.blockUserProfile.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        kotlinx.coroutines.flow.h h0 = OtablePostViewModel.this.z.invoke(this.$profileId);
                        net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.blockUserProfile.1.1 otablePostViewModel$blockUserProfile$1$10 = new p(null) {
                            int label;

                            {
                                OtablePostViewModel.this = otablePostViewModel0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.blockUserProfile.1.1(OtablePostViewModel.this, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((BlockedUserModel)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(BlockedUserModel blockedUserModel0, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.blockUserProfile.1.1)this.create(blockedUserModel0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        this.label = 1;
                                        if(OtablePostViewModel.this.B.reload(this) == object1) {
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
                                this.label = 2;
                                return OtablePostViewModel.this.b(null, this) == object1 ? object1 : L.INSTANCE;
                            }
                        };
                        kotlinx.coroutines.flow.h h1 = OtablePostViewModel.this.onSuccess(h0, otablePostViewModel$blockUserProfile$1$10);
                        this.label = 1;
                        return CafeAsyncStateFlow.collectWithState$default(OtablePostViewModel.this, h1, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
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

    public final void checkCommentInputClosedAndAlert(U7.a a0) {
        A.checkNotNullParameter(a0, "doNext");
        if(this.isCommentInputClosed()) {
            this.tryEmit(this.getShowAlertMessageEvent(), new E(OcafeError.Companion.message(Z0.OtableDetailsFragment_alert_message_comment_input_closed, new Object[0]), null, null, false, 0, 0, 62, null));
            return;
        }
        a0.invoke();
    }

    public final void deleteThisPost() {
        CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(this.y.invoke(this.O, this.P), new p(null) {
            int label;

            {
                OtablePostViewModel.this = otablePostViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.deleteThisPost.1(OtablePostViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((PostIdModel)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(PostIdModel postIdModel0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.deleteThisPost.1)this.create(postIdModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        qd.c c0 = new qd.c(OtablePostViewModel.this.getPostId());
                        this.label = 1;
                        return OtablePostViewModel.this.emit(OtablePostViewModel.this.getOtablePostDeletedEvent(), c0, this) == object1 ? object1 : L.INSTANCE;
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
        }), null, 1, null);
    }

    public final t getBottomTabBarState() {
        return this.Z;
    }

    public final t getCommentsFlow() {
        return this.W;
    }

    public final t getErrorLayoutStatusFlow() {
        return this.U;
    }

    public final String getFileSrc() {
        return (String)this.r.remove("FILE_SRC");
    }

    public final kotlinx.serialization.json.b getJson() {
        return this.h0;
    }

    public final r getOpenCommentWriterEvent() {
        return this.c0;
    }

    public final r getOtablePostDeletedEvent() {
        return this.d0;
    }

    public final r getPageTypeEvent() {
        return this.X;
    }

    public final String getPostId() {
        return this.P;
    }

    public final t getPostInfoFlow() {
        return this.T;
    }

    public final LastReadCommentId getPreviousLatestCommentId() {
        return this.g0;
    }

    public final r getReportEvent() {
        return this.e0;
    }

    public final r getShowFavoriteGuidePopupEvent() {
        return this.f0;
    }

    public final long getTableId() {
        return this.O;
    }

    public final kotlinx.coroutines.flow.h getUiState() {
        return this.V;
    }

    public final r getUnRecommendToggleEvent() {
        return this.a0;
    }

    public final r getUpdateCommentEvent() {
        return this.b0;
    }

    public final OtablePostViewType getViewType() {
        return this.Q;
    }

    public final boolean isCommentInputClosed() {
        U0 u00 = (U0)((net.daum.android.cafe.v5.presentation.base.i)this.T).getValue();
        return (u00 == null ? null : u00.getCommentInputClosed()) == CommentInputStatus.CLOSED;
    }

    public final t isNightMode() {
        return this.Y;
    }

    public final boolean isNormalViewType() {
        return this.R;
    }

    public final N0 loadPost(boolean z, boolean z1) {
        return CafeStateViewModel.launch$default(this, null, new p(this, z, null) {
            final boolean $finishViewOnError;
            final boolean $resetIsNightMode;
            int label;

            {
                this.$resetIsNightMode = z;
                OtablePostViewModel.this = otablePostViewModel0;
                this.$finishViewOnError = z1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.loadPost.1(this.$resetIsNightMode, OtablePostViewModel.this, this.$finishViewOnError, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.loadPost.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        if(this.$resetIsNightMode) {
                            Boolean boolean0 = O7.a.boxBoolean(h0.INSTANCE.isNightMode());
                            this.label = 1;
                            if(OtablePostViewModel.this.emit(OtablePostViewModel.this.isNightMode(), boolean0, this) == object1) {
                                return object1;
                            }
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
                String s = OtablePostViewModel.this.getViewType().getReference();
                boolean z = ((Boolean)((net.daum.android.cafe.v5.presentation.base.i)OtablePostViewModel.this.isNightMode()).getValue()).booleanValue();
                kotlinx.coroutines.flow.h h0 = OtablePostViewModel.this.s.invoke(OtablePostViewModel.this.getTableId(), OtablePostViewModel.this.getPostId(), s, OtablePostViewModel.this.S, z);
                kotlinx.coroutines.flow.h h1 = OtablePostViewModel.this.onError(h0, OtablePostViewModel.this.i0);
                net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.loadPost.1.1 otablePostViewModel$loadPost$1$10 = new p(null) {
                    Object L$0;
                    Object L$1;
                    int label;

                    {
                        OtablePostViewModel.this = otablePostViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.loadPost.1.1(OtablePostViewModel.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((WebViewPostModel)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(WebViewPostModel webViewPostModel0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.loadPost.1.1)this.create(webViewPostModel0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        U0 u01;
                        WebViewPostModel webViewPostModel0 = (WebViewPostModel)this.L$0;
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                u01 = U0.Companion.from(webViewPostModel0);
                                w0 w00 = w0.Companion.from(u01, OtablePostViewModel.this.isNormalViewType(), OtablePostViewModel.this.getViewType());
                                this.L$0 = null;
                                this.L$1 = u01;
                                this.label = 1;
                                if(OtablePostViewModel.this.emit(OtablePostViewModel.this.getPageTypeEvent(), w00, this) == object1) {
                                    return object1;
                                }
                            label_24:
                                this.L$0 = null;
                                this.L$1 = u01;
                                this.label = 2;
                                if(OtablePostViewModel.this.emit(OtablePostViewModel.this.getPostInfoFlow(), u01, this) == object1) {
                                    return object1;
                                }
                            label_29:
                                this.L$0 = null;
                                this.L$1 = u01;
                                this.label = 3;
                                if(OtablePostViewModel.this.emit(OtablePostViewModel.this.getErrorLayoutStatusFlow(), ErrorLayoutType.NONE, this) == object1) {
                                    return object1;
                                }
                                break;
                            }
                            case 1: {
                                u01 = (U0)this.L$1;
                                kotlin.r.throwOnFailure(object0);
                                goto label_24;
                            }
                            case 2: {
                                u01 = (U0)this.L$1;
                                kotlin.r.throwOnFailure(object0);
                                goto label_29;
                            }
                            case 3: {
                                u01 = (U0)this.L$1;
                                kotlin.r.throwOnFailure(object0);
                                break;
                            }
                            case 4: {
                                U0 u00 = (U0)this.L$1;
                                kotlin.r.throwOnFailure(object0);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 4;
                        return OtablePostViewModel.access$loadAndUpdateLatestCommentId(OtablePostViewModel.this, u01.getLatestCommentId(), this) == object1 ? object1 : L.INSTANCE;
                    }
                };
                kotlinx.coroutines.flow.h h2 = OtablePostViewModel.this.onSuccess(h1, otablePostViewModel$loadPost$1$10);
                ErrorHandleParam errorHandleParam0 = ErrorHandleParam.Companion.finishViewOnError(this.$finishViewOnError);
                OtablePostViewModel.this.launchInScopeWithState(h2, errorHandleParam0);
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public static N0 loadPost$default(OtablePostViewModel otablePostViewModel0, boolean z, boolean z1, int v, Object object0) {
        if((v & 2) != 0) {
            z1 = false;
        }
        return otablePostViewModel0.loadPost(z, z1);
    }

    public final N0 onUpdateCommentCount(int v) {
        return CafeStateViewModel.launch$default(this, null, new p(v, null) {
            final int $commentCount;
            int label;

            {
                OtablePostViewModel.this = otablePostViewModel0;
                this.$commentCount = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateCommentCount.1(OtablePostViewModel.this, this.$commentCount, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateCommentCount.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateCommentCount.1.1 otablePostViewModel$onUpdateCommentCount$1$10 = new p(null) {
                            final int $commentCount;
                            private Object L$0;
                            int label;

                            {
                                this.$commentCount = v;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateCommentCount.1.1(this.$commentCount, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((U0)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(U0 u00, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateCommentCount.1.1)this.create(u00, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                U0 u00 = (U0)this.L$0;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                u00.setCommentCount(this.$commentCount);
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return OtablePostViewModel.this.update(OtablePostViewModel.this.getPostInfoFlow(), otablePostViewModel$onUpdateCommentCount$1$10, this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 onUpdateCommentInputClosed(CommentInputStatus commentInputStatus0) {
        A.checkNotNullParameter(commentInputStatus0, "commentInputStatus");
        return CafeStateViewModel.launch$default(this, null, new p(this, null) {
            final CommentInputStatus $commentInputStatus;
            int label;

            {
                this.$commentInputStatus = commentInputStatus0;
                OtablePostViewModel.this = otablePostViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateCommentInputClosed.1(this.$commentInputStatus, OtablePostViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateCommentInputClosed.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        switch(y0.$EnumSwitchMapping$0[this.$commentInputStatus.ordinal()]) {
                            case 1: {
                                net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateCommentInputClosed.1.1 otablePostViewModel$onUpdateCommentInputClosed$1$10 = new p() {
                                    private Object L$0;
                                    int label;

                                    {
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateCommentInputClosed.1.1(d0);
                                        d1.L$0 = object0;
                                        return d1;
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((U0)object0), ((kotlin.coroutines.d)object1));
                                    }

                                    public final Object invoke(U0 u00, kotlin.coroutines.d d0) {
                                        return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateCommentInputClosed.1.1)this.create(u00, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        U0 u00 = (U0)this.L$0;
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        kotlin.r.throwOnFailure(object0);
                                        List list0 = s0.toMutableList(u00.getOptions());
                                        list0.remove(PostOption.COMMENT_CLOSED);
                                        u00.setOptions(list0);
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                if(OtablePostViewModel.this.update(OtablePostViewModel.this.getPostInfoFlow(), otablePostViewModel$onUpdateCommentInputClosed$1$10, this) == object1) {
                                    return object1;
                                }
                                break;
                            }
                            case 2: {
                                net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateCommentInputClosed.1.2 otablePostViewModel$onUpdateCommentInputClosed$1$20 = new p() {
                                    private Object L$0;
                                    int label;

                                    {
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateCommentInputClosed.1.2(d0);
                                        d1.L$0 = object0;
                                        return d1;
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((U0)object0), ((kotlin.coroutines.d)object1));
                                    }

                                    public final Object invoke(U0 u00, kotlin.coroutines.d d0) {
                                        return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateCommentInputClosed.1.2)this.create(u00, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        U0 u00 = (U0)this.L$0;
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        kotlin.r.throwOnFailure(object0);
                                        Set set0 = s0.toMutableSet(u00.getOptions());
                                        set0.add(PostOption.COMMENT_CLOSED);
                                        u00.setOptions(s0.toList(set0));
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 2;
                                if(OtablePostViewModel.this.update(OtablePostViewModel.this.getPostInfoFlow(), otablePostViewModel$onUpdateCommentInputClosed$1$20, this) == object1) {
                                    return object1;
                                }
                                break;
                            }
                            default: {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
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

    public final N0 onUpdateNotice(String s) {
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $noticePostId;
            int label;

            {
                OtablePostViewModel.this = otablePostViewModel0;
                this.$noticePostId = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateNotice.1(OtablePostViewModel.this, this.$noticePostId, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateNotice.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateNotice.1.1 otablePostViewModel$onUpdateNotice$1$10 = new p(null) {
                            final String $noticePostId;
                            private Object L$0;
                            int label;

                            {
                                this.$noticePostId = s;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateNotice.1.1(this.$noticePostId, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((U0)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(U0 u00, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateNotice.1.1)this.create(u00, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                U0 u00 = (U0)this.L$0;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                u00.setNoticePostId(this.$noticePostId);
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return OtablePostViewModel.this.update(OtablePostViewModel.this.getPostInfoFlow(), otablePostViewModel$onUpdateNotice$1$10, this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 onUpdateRecommendCount(int v, boolean z) {
        return CafeStateViewModel.launch$default(this, null, new p(v, z, null) {
            final boolean $didIRecommend;
            final int $recommendCount;
            int label;

            {
                OtablePostViewModel.this = otablePostViewModel0;
                this.$recommendCount = v;
                this.$didIRecommend = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateRecommendCount.1(OtablePostViewModel.this, this.$recommendCount, this.$didIRecommend, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateRecommendCount.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateRecommendCount.1.1 otablePostViewModel$onUpdateRecommendCount$1$10 = new p(this.$didIRecommend, null) {
                            final boolean $didIRecommend;
                            final int $recommendCount;
                            private Object L$0;
                            int label;

                            {
                                this.$recommendCount = v;
                                this.$didIRecommend = z;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateRecommendCount.1.1(this.$recommendCount, this.$didIRecommend, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((U0)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(U0 u00, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.onUpdateRecommendCount.1.1)this.create(u00, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                U0 u00 = (U0)this.L$0;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                u00.setRecommendCount(this.$recommendCount);
                                u00.setDidIRecommend(this.$didIRecommend);
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return OtablePostViewModel.this.update(OtablePostViewModel.this.getPostInfoFlow(), otablePostViewModel$onUpdateRecommendCount$1$10, this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 postponeFavoriteGuidePopup() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OtablePostViewModel.this = otablePostViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.postponeFavoriteGuidePopup.1(OtablePostViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.postponeFavoriteGuidePopup.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return OtablePostViewModel.this.F.postponeFavoriteGuidePopup(OtablePostViewModel.this.getTableId(), this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 recommendComment(String s, boolean z) {
        A.checkNotNullParameter(s, "commentId");
        return CafeStateViewModel.launch$default(this, null, new p(z, s, null) {
            final String $commentId;
            final boolean $didIRecommend;
            int label;

            {
                OtablePostViewModel.this = otablePostViewModel0;
                this.$didIRecommend = z;
                this.$commentId = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.recommendComment.1(OtablePostViewModel.this, this.$didIRecommend, this.$commentId, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.recommendComment.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        kotlinx.coroutines.flow.h h0 = this.$didIRecommend ? OtablePostViewModel.this.x.invoke(OtablePostViewModel.this.getTableId(), OtablePostViewModel.this.getPostId(), this.$commentId) : OtablePostViewModel.this.w.invoke(OtablePostViewModel.this.getTableId(), OtablePostViewModel.this.getPostId(), this.$commentId);
                        kotlinx.coroutines.flow.h h1 = OtablePostViewModel.this.onSuccess(h0, new p(this.$commentId, this.$didIRecommend, null) {
                            final String $commentId;
                            final boolean $didIRecommend;
                            Object L$0;
                            int label;

                            {
                                OtablePostViewModel.this = otablePostViewModel0;
                                this.$commentId = s;
                                this.$didIRecommend = z;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.recommendComment.1.1(OtablePostViewModel.this, this.$commentId, this.$didIRecommend, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((CommentRecommendResultModel)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(CommentRecommendResultModel commentRecommendResultModel0, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.recommendComment.1.1)this.create(commentRecommendResultModel0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                CommentRecommendResultModel commentRecommendResultModel0 = (CommentRecommendResultModel)this.L$0;
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        qd.b b0 = new qd.b(this.$commentId, commentRecommendResultModel0.getRecommendCount(), !this.$didIRecommend, false, 8, null);
                                        this.L$0 = null;
                                        this.label = 1;
                                        return OtablePostViewModel.this.emit(OtablePostViewModel.this.getUpdateCommentEvent(), b0, this) == object1 ? object1 : L.INSTANCE;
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
                        this.label = 1;
                        return CafeAsyncStateFlow.collectWithState$default(OtablePostViewModel.this, h1, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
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

    public final void reportComment(String s) {
        A.checkNotNullParameter(s, "commentId");
        Oc.a a0 = new Oc.a(this.O, this.P, s, false, 8, null);
        this.tryEmit(this.e0, a0);
    }

    public final void reportThisPost() {
        Oc.c c0 = new Oc.c(this.O, this.P, false, 4, null);
        this.tryEmit(this.e0, c0);
    }

    public final N0 requestChangeCommentInput(CommentInputStatus commentInputStatus0) {
        A.checkNotNullParameter(commentInputStatus0, "toStatus");
        return CafeStateViewModel.launch$default(this, null, new p(commentInputStatus0, null) {
            final CommentInputStatus $toStatus;
            int label;

            {
                OtablePostViewModel.this = otablePostViewModel0;
                this.$toStatus = commentInputStatus0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.requestChangeCommentInput.1(OtablePostViewModel.this, this.$toStatus, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.requestChangeCommentInput.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                kotlinx.coroutines.flow.h h0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        OtablePostViewModel otablePostViewModel0 = OtablePostViewModel.this;
                        switch(A0.$EnumSwitchMapping$0[this.$toStatus.ordinal()]) {
                            case 1: {
                                h0 = OtablePostViewModel.this.G.invoke(OtablePostViewModel.this.getTableId(), OtablePostViewModel.this.getPostId());
                                break;
                            }
                            case 2: {
                                h0 = OtablePostViewModel.this.H.invoke(OtablePostViewModel.this.getTableId(), OtablePostViewModel.this.getPostId());
                                break;
                            }
                            default: {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        kotlinx.coroutines.flow.h h1 = otablePostViewModel0.onSuccess(h0, new p(OtablePostViewModel.this, null) {
                            final CommentInputStatus $toStatus;
                            int label;

                            {
                                this.$toStatus = commentInputStatus0;
                                OtablePostViewModel.this = otablePostViewModel0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.requestChangeCommentInput.1.1(this.$toStatus, OtablePostViewModel.this, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((EmptyModel)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(EmptyModel emptyModel0, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.requestChangeCommentInput.1.1)this.create(emptyModel0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            alab1:
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        switch(z0.$EnumSwitchMapping$0[this.$toStatus.ordinal()]) {
                                            case 1: {
                                                this.label = 1;
                                                if(OtablePostViewModel.this.emit(OtablePostViewModel.this.getShowToastMessageIdEvent(), O7.a.boxInt(Z0.OtablePostFragment_toast_message_for_open_comment_input), this) == object1) {
                                                    return object1;
                                                }
                                                break alab1;
                                            }
                                            case 2: {
                                                this.label = 2;
                                                if(OtablePostViewModel.this.emit(OtablePostViewModel.this.getShowToastMessageIdEvent(), O7.a.boxInt(Z0.OtablePostFragment_toast_message_for_close_comment_input), this) == object1) {
                                                    return object1;
                                                }
                                                break alab1;
                                            }
                                            default: {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        }
                                    }
                                    case 1: 
                                    case 2: {
                                        kotlin.r.throwOnFailure(object0);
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
                                OtablePostViewModel.this.onUpdateCommentInputClosed(this.$toStatus);
                                Mc.d d0 = new Mc.d(OtablePostViewModel.this.getTableId(), OtablePostViewModel.this.getPostId(), this.$toStatus);
                                this.label = 3;
                                return OtablePostViewModel.this.K.produceEvent(d0, this) == object1 ? object1 : L.INSTANCE;
                            }
                        });
                        this.label = 1;
                        return CafeAsyncStateFlow.collectWithState$default(otablePostViewModel0, h1, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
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

    public final N0 requestComments(String s) {
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $focusRequestedCommentId;
            int label;

            {
                OtablePostViewModel.this = otablePostViewModel0;
                this.$focusRequestedCommentId = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.requestComments.1(OtablePostViewModel.this, this.$focusRequestedCommentId, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.requestComments.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return OtablePostViewModel.this.b(this.$focusRequestedCommentId, this) == object1 ? object1 : L.INSTANCE;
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

    public static N0 requestComments$default(OtablePostViewModel otablePostViewModel0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        return otablePostViewModel0.requestComments(s);
    }

    public final N0 requestNoticePost(boolean z) {
        return CafeStateViewModel.launch$default(this, null, new p(z, null) {
            final boolean $toNotice;
            int label;

            {
                OtablePostViewModel.this = otablePostViewModel0;
                this.$toNotice = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.requestNoticePost.1(OtablePostViewModel.this, this.$toNotice, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.requestNoticePost.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        kotlinx.coroutines.flow.h h0 = this.$toNotice ? OtablePostViewModel.this.I.invoke(OtablePostViewModel.this.getTableId(), OtablePostViewModel.this.getPostId()) : OtablePostViewModel.this.J.invoke(OtablePostViewModel.this.getTableId());
                        kotlinx.coroutines.flow.h h1 = OtablePostViewModel.this.onSuccess(h0, new p(OtablePostViewModel.this, null) {
                            final boolean $toNotice;
                            int label;

                            {
                                this.$toNotice = z;
                                OtablePostViewModel.this = otablePostViewModel0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.requestNoticePost.1.1(this.$toNotice, OtablePostViewModel.this, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((EmptyModel)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(EmptyModel emptyModel0, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.requestNoticePost.1.1)this.create(emptyModel0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        if(this.$toNotice) {
                                            this.label = 1;
                                            if(OtablePostViewModel.this.emit(OtablePostViewModel.this.getShowToastMessageIdEvent(), O7.a.boxInt(Z0.OtablePostFragment_toast_message_for_register_notice), this) == object1) {
                                                return object1;
                                            }
                                        }
                                        else {
                                            this.label = 2;
                                            if(OtablePostViewModel.this.emit(OtablePostViewModel.this.getShowToastMessageIdEvent(), O7.a.boxInt(Z0.OtablePostFragment_toast_message_for_unregister_notice), this) == object1) {
                                                return object1;
                                            }
                                        }
                                        break;
                                    }
                                    case 1: 
                                    case 2: {
                                        kotlin.r.throwOnFailure(object0);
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
                                Mc.b b0 = new Mc.b(OtablePostViewModel.this.getTableId(), (this.$toNotice ? OtablePostViewModel.this.getPostId() : null));
                                this.label = 3;
                                return OtablePostViewModel.this.L.produceEvent(b0, this) == object1 ? object1 : L.INSTANCE;
                            }
                        });
                        this.label = 1;
                        return CafeAsyncStateFlow.collectWithState$default(OtablePostViewModel.this, h1, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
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

    public final void requestSuspendPostWriter(WriterSuspendStatus writerSuspendStatus0) {
        A.checkNotNullParameter(writerSuspendStatus0, "toStatus");
        U0 u00 = (U0)((net.daum.android.cafe.v5.presentation.base.i)this.T).getValue();
        if(u00 != null) {
            String s = u00.getWriterProfileId();
            if(s != null) {
                this.requestSuspendProfile(s, writerSuspendStatus0);
            }
        }
    }

    public final N0 requestSuspendProfile(String s, WriterSuspendStatus writerSuspendStatus0) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(writerSuspendStatus0, "toStatus");
        return CafeStateViewModel.launch$default(this, null, new p(this, s, null) {
            final String $profileId;
            final WriterSuspendStatus $toStatus;
            int label;

            {
                this.$toStatus = writerSuspendStatus0;
                OtablePostViewModel.this = otablePostViewModel0;
                this.$profileId = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.requestSuspendProfile.1(this.$toStatus, OtablePostViewModel.this, this.$profileId, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.requestSuspendProfile.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        switch(B0.$EnumSwitchMapping$0[this.$toStatus.ordinal()]) {
                            case 1: {
                                this.label = 1;
                                if(OtablePostViewModel.this.E.suspendProfile(OtablePostViewModel.this.getTableId(), this.$profileId, this) == object1) {
                                    return object1;
                                }
                                break;
                            }
                            case 2: {
                                this.label = 2;
                                if(OtablePostViewModel.this.E.unsuspendProfile(OtablePostViewModel.this.getTableId(), this.$profileId, this) == object1) {
                                    return object1;
                                }
                                break;
                            }
                            default: {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: 
                    case 2: {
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

    public final U0 requirePostInfo() {
        Object object0 = ((net.daum.android.cafe.v5.presentation.base.i)this.T).getValue();
        A.checkNotNull(object0);
        return (U0)object0;
    }

    public final N0 setBottomTabBarCommentCount(int v) {
        return CafeStateViewModel.launch$default(this, null, new p(v, null) {
            final int $commentCount;
            int label;

            {
                OtablePostViewModel.this = otablePostViewModel0;
                this.$commentCount = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.setBottomTabBarCommentCount.1(OtablePostViewModel.this, this.$commentCount, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.setBottomTabBarCommentCount.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        od.d d0 = od.d.copy$default(((od.d)((net.daum.android.cafe.v5.presentation.base.i)OtablePostViewModel.this.getBottomTabBarState()).getValue()), null, false, this.$commentCount, false, 11, null);
                        this.label = 1;
                        return OtablePostViewModel.this.emit(OtablePostViewModel.this.getBottomTabBarState(), d0, this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 setBottomTabBarMoreEnabled(boolean z) {
        return CafeStateViewModel.launch$default(this, null, new p(z, null) {
            final boolean $enabled;
            int label;

            {
                OtablePostViewModel.this = otablePostViewModel0;
                this.$enabled = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.setBottomTabBarMoreEnabled.1(OtablePostViewModel.this, this.$enabled, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.setBottomTabBarMoreEnabled.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        od.d d0 = od.d.copy$default(((od.d)((net.daum.android.cafe.v5.presentation.base.i)OtablePostViewModel.this.getBottomTabBarState()).getValue()), null, false, 0, this.$enabled, 7, null);
                        this.label = 1;
                        return OtablePostViewModel.this.emit(OtablePostViewModel.this.getBottomTabBarState(), d0, this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 setBottomTabBarType(w0 w00) {
        A.checkNotNullParameter(w00, "pageType");
        return CafeStateViewModel.launch$default(this, null, new p(w00, null) {
            final w0 $pageType;
            int label;

            {
                OtablePostViewModel.this = otablePostViewModel0;
                this.$pageType = w00;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.setBottomTabBarType.1(OtablePostViewModel.this, this.$pageType, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.setBottomTabBarType.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        od.d d0 = od.d.copy$default(((od.d)((net.daum.android.cafe.v5.presentation.base.i)OtablePostViewModel.this.getBottomTabBarState()).getValue()), this.$pageType, false, 0, false, 14, null);
                        this.label = 1;
                        return OtablePostViewModel.this.emit(OtablePostViewModel.this.getBottomTabBarState(), d0, this) == object1 ? object1 : L.INSTANCE;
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
                OtablePostViewModel.this = otablePostViewModel0;
                this.$isVisible = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.setBottomTabBarVisible.1(OtablePostViewModel.this, this.$isVisible, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.setBottomTabBarVisible.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        od.d d0 = od.d.copy$default(((od.d)((net.daum.android.cafe.v5.presentation.base.i)OtablePostViewModel.this.getBottomTabBarState()).getValue()), null, this.$isVisible, 0, false, 13, null);
                        this.label = 1;
                        return OtablePostViewModel.this.emit(OtablePostViewModel.this.getBottomTabBarState(), d0, this) == object1 ? object1 : L.INSTANCE;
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

    public final void setFileSrc(String s) {
        this.r.set("FILE_SRC", s);
    }

    public final void setPreviousLatestCommentId(LastReadCommentId lastReadCommentId0) {
        A.checkNotNullParameter(lastReadCommentId0, "<set-?>");
        this.g0 = lastReadCommentId0;
    }

    public final N0 startWriteComment(String s) {
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $parentCommentId;
            Object L$0;
            int label;

            {
                OtablePostViewModel.this = otablePostViewModel0;
                this.$parentCommentId = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.startWriteComment.1(OtablePostViewModel.this, this.$parentCommentId, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.startWriteComment.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                OtablePostComment otablePostComment0 = null;
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        if(OtablePostViewModel.this.b(null, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        OtablePostComment otablePostComment1 = (OtablePostComment)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                if(this.$parentCommentId != null) {
                    Iterable iterable0 = ((S0)((net.daum.android.cafe.v5.presentation.base.i)OtablePostViewModel.this.getCommentsFlow()).getValue()).getComments();
                    String s = this.$parentCommentId;
                    for(Object object2: iterable0) {
                        if(A.areEqual(((OtablePostComment)object2).getCommentId(), s)) {
                            otablePostComment0 = object2;
                            break;
                        }
                        if(false) {
                            break;
                        }
                    }
                }
                qd.a a0 = new qd.a(otablePostComment0);
                this.L$0 = null;
                this.label = 2;
                return OtablePostViewModel.this.emit(OtablePostViewModel.this.getOpenCommentWriterEvent(), a0, this) == object1 ? object1 : L.INSTANCE;
            }
        }, 1, null);
    }

    public static N0 startWriteComment$default(OtablePostViewModel otablePostViewModel0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        return otablePostViewModel0.startWriteComment(s);
    }

    public final void toggleNightMode() {
        Boolean boolean0 = Boolean.valueOf(!((Boolean)((net.daum.android.cafe.v5.presentation.base.i)this.Y).getValue()).booleanValue());
        this.tryEmit(this.Y, boolean0);
    }

    public final void toggleRecommendPost(boolean z) {
        U0 u00 = (U0)((net.daum.android.cafe.v5.presentation.base.i)this.T).getValue();
        if(u00 == null) {
            return;
        }
        CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(this.u.invoke(this.O, this.P, !z), new p(!z, this, null) {
            final boolean $newRecommendValue;
            final U0 $post;
            Object L$0;
            int label;

            {
                this.$post = u00;
                this.$newRecommendValue = z;
                OtablePostViewModel.this = otablePostViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.toggleRecommendPost.1(this.$post, this.$newRecommendValue, OtablePostViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OtablePostRecommendResultModel)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(OtablePostRecommendResultModel otablePostRecommendResultModel0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.toggleRecommendPost.1)this.create(otablePostRecommendResultModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OtablePostRecommendResultModel otablePostRecommendResultModel0 = (OtablePostRecommendResultModel)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.$post.setDidIRecommend(this.$newRecommendValue);
                        Mc.f f0 = new Mc.f(OtablePostViewModel.this.getTableId(), OtablePostViewModel.this.getPostId(), otablePostRecommendResultModel0.getDidIRecommend(), otablePostRecommendResultModel0.getRecommendCount());
                        this.L$0 = null;
                        this.label = 1;
                        return OtablePostViewModel.this.K.produceEvent(f0, this) == object1 ? object1 : L.INSTANCE;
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
        }), null, 1, null);
    }

    public final void toggleUnRecommendPost(boolean z) {
        CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(this.v.invoke(this.O, this.P, !z), new p(!z, null) {
            final boolean $newUnRecommendValue;
            int label;

            {
                OtablePostViewModel.this = otablePostViewModel0;
                this.$newUnRecommendValue = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.toggleUnRecommendPost.1(OtablePostViewModel.this, this.$newUnRecommendValue, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OtablePostUnRecommendResultModel)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(OtablePostUnRecommendResultModel otablePostUnRecommendResultModel0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.toggleUnRecommendPost.1)this.create(otablePostUnRecommendResultModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return OtablePostViewModel.this.emit(OtablePostViewModel.this.getUnRecommendToggleEvent(), O7.a.boxBoolean(this.$newUnRecommendValue), this) == object1 ? object1 : L.INSTANCE;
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
        }), null, 1, null);
    }

    public final N0 unblockUserProfile(String s) {
        A.checkNotNullParameter(s, "profileId");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $profileId;
            Object L$0;
            Object L$1;
            int label;

            {
                OtablePostViewModel.this = otablePostViewModel0;
                this.$profileId = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.unblockUserProfile.1(OtablePostViewModel.this, this.$profileId, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.unblockUserProfile.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                CafeAsyncStateFlow cafeAsyncStateFlow0;
                OtablePostViewModel otablePostViewModel0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        otablePostViewModel0 = OtablePostViewModel.this;
                        this.L$0 = otablePostViewModel0;
                        this.L$1 = otablePostViewModel0;
                        this.label = 1;
                        object0 = otablePostViewModel0.A.invoke(this.$profileId, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        cafeAsyncStateFlow0 = otablePostViewModel0;
                        break;
                    }
                    case 1: {
                        otablePostViewModel0 = (OtablePostViewModel)this.L$1;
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
                kotlinx.coroutines.flow.h h0 = otablePostViewModel0.onSuccess(((kotlinx.coroutines.flow.h)object0), new p(null) {
                    int label;

                    {
                        OtablePostViewModel.this = otablePostViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.unblockUserProfile.1.1(OtablePostViewModel.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((EmptyModel)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(EmptyModel emptyModel0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.unblockUserProfile.1.1)this.create(emptyModel0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                this.label = 1;
                                if(OtablePostViewModel.this.B.reload(this) == object1) {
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
                        this.label = 2;
                        return OtablePostViewModel.this.b(null, this) == object1 ? object1 : L.INSTANCE;
                    }
                });
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                return CafeAsyncStateFlow.collectWithState$default(cafeAsyncStateFlow0, h0, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
            }
        }, 1, null);
    }

    public final N0 updateLatestCommentid(OtablePostComment otablePostComment0) {
        A.checkNotNullParameter(otablePostComment0, "postComment");
        return CafeStateViewModel.launch$default(this, null, new p(otablePostComment0, null) {
            final OtablePostComment $postComment;
            int label;

            {
                OtablePostViewModel.this = otablePostViewModel0;
                this.$postComment = otablePostComment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.updateLatestCommentid.1(OtablePostViewModel.this, this.$postComment, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.updateLatestCommentid.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return OtablePostViewModel.access$loadAndUpdateLatestCommentId(OtablePostViewModel.this, this.$postComment.getRootCommentId(), this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 updatePostWithSuspendProfile(String s, WriterSuspendStatus writerSuspendStatus0) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(writerSuspendStatus0, "status");
        return CafeStateViewModel.launch$default(this, null, new p(s, writerSuspendStatus0, null) {
            final String $profileId;
            final WriterSuspendStatus $status;
            int label;

            {
                OtablePostViewModel.this = otablePostViewModel0;
                this.$profileId = s;
                this.$status = writerSuspendStatus0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.updatePostWithSuspendProfile.1(OtablePostViewModel.this, this.$profileId, this.$status, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.updatePostWithSuspendProfile.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.updatePostWithSuspendProfile.1.1 otablePostViewModel$updatePostWithSuspendProfile$1$10 = new p(this.$status, null) {
                            final String $profileId;
                            final WriterSuspendStatus $status;
                            private Object L$0;
                            int label;

                            {
                                this.$profileId = s;
                                this.$status = writerSuspendStatus0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.updatePostWithSuspendProfile.1.1(this.$profileId, this.$status, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((U0)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(U0 u00, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.updatePostWithSuspendProfile.1.1)this.create(u00, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                U0 u00 = (U0)this.L$0;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                if(A.areEqual(u00.getWriterProfileId(), this.$profileId)) {
                                    u00.setWriterSuspendStatus(this.$status);
                                }
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        if(OtablePostViewModel.this.update(OtablePostViewModel.this.getPostInfoFlow(), otablePostViewModel$updatePostWithSuspendProfile$1$10, this) == object1) {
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
                OtablePostViewModel.requestComments$default(OtablePostViewModel.this, null, 1, null);
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final N0 visitOtablePost(FavoriteState favoriteState0) {
        A.checkNotNullParameter(favoriteState0, "favoriteState");
        return CafeStateViewModel.launch$default(this, null, new p(favoriteState0, null) {
            final FavoriteState $favoriteState;
            int label;

            {
                OtablePostViewModel.this = otablePostViewModel0;
                this.$favoriteState = favoriteState0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.visitOtablePost.1(OtablePostViewModel.this, this.$favoriteState, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.visitOtablePost.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        if(((VisitLogRepositoryImpl)OtablePostViewModel.this.M).visitOcafePost(OtablePostViewModel.this.getTableId(), OtablePostViewModel.this.getPostId(), this) == object1) {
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
                if(!this.$favoriteState.isFavorite() && !OtablePostViewModel.this.N.isLimitFavoriteTable()) {
                    net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.visitOtablePost.1.1 otablePostViewModel$visitOtablePost$1$10 = new l(this.$favoriteState, null) {
                        final FavoriteState $favoriteState;
                        int label;

                        {
                            OtablePostViewModel.this = otablePostViewModel0;
                            this.$favoriteState = favoriteState0;
                            super(1, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                            return new net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.visitOtablePost.1.1(OtablePostViewModel.this, this.$favoriteState, d0);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((kotlin.coroutines.d)object0));
                        }

                        public final Object invoke(kotlin.coroutines.d d0) {
                            return ((net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewModel.visitOtablePost.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    kotlin.r.throwOnFailure(object0);
                                    this.label = 1;
                                    if(DelayKt.delay(1000L, this) == object1) {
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
                            this.label = 2;
                            return OtablePostViewModel.this.emit(OtablePostViewModel.this.getShowFavoriteGuidePopupEvent(), this.$favoriteState, this) == object1 ? object1 : L.INSTANCE;
                        }
                    };
                    this.label = 2;
                    if(OtablePostViewModel.this.F.visitOcafePost(OtablePostViewModel.this.getTableId(), OtablePostViewModel.this.getPostId(), otablePostViewModel$visitOtablePost$1$10, this) == object1) {
                        return object1;
                    }
                }
                return L.INSTANCE;
            }
        }, 1, null);
    }
}

