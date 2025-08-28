package Cc;

import java.util.Map;
import kotlin.Metadata;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.model.LimitTypeOfUserDTO;
import net.daum.android.cafe.v5.data.model.request.CheckShotCleanRequestDTO;
import net.daum.android.cafe.v5.data.model.request.CommentCreateRequestDTO;
import net.daum.android.cafe.v5.data.model.request.GetExploreCategoryTablesRequest;
import net.daum.android.cafe.v5.data.model.request.GetExplorePopularTablesRequest;
import net.daum.android.cafe.v5.data.model.request.OcafeProfileCreateRequestDTO;
import net.daum.android.cafe.v5.data.model.request.OtableCreateRequestDTO;
import net.daum.android.cafe.v5.data.model.request.OtableGrammarCheckRequestDTO;
import net.daum.android.cafe.v5.data.model.request.OtableModifyRequestDTO;
import net.daum.android.cafe.v5.data.model.request.OtableModifyTypeRequestDTO;
import net.daum.android.cafe.v5.data.model.request.OtableNameHintRequestDTO;
import net.daum.android.cafe.v5.data.model.request.OtableNicknameExistCheckDTO;
import net.daum.android.cafe.v5.data.model.request.PostCreateRequestDTO;
import net.daum.android.cafe.v5.data.model.request.PostModifyRequestDTO;
import net.daum.android.cafe.v5.data.model.request.ShotSuggestRequestDTO;
import net.daum.android.cafe.v5.data.model.request.ShotsRequestDTO;
import net.daum.android.cafe.v5.data.model.request.WriteSelectTableRequestDTO;
import re.a;
import re.f;
import re.i;
import re.k;
import re.o;
import re.p;
import re.s;
import re.t;
import re.u;

@Metadata(d1 = {"\u0000\u00D0\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J)\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\n\b\u0001\u0010\u0007\u001A\u0004\u0018\u00010\bH\'\u00A2\u0006\u0002\u0010\tJ5\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\n\b\u0001\u0010\u0007\u001A\u0004\u0018\u00010\b2\n\b\u0001\u0010\f\u001A\u0004\u0018\u00010\u0006H\'\u00A2\u0006\u0002\u0010\rJ)\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\n\b\u0001\u0010\u0007\u001A\u0004\u0018\u00010\bH\'\u00A2\u0006\u0002\u0010\tJ5\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00100\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\n\b\u0001\u0010\u0007\u001A\u0004\u0018\u00010\b2\n\b\u0001\u0010\f\u001A\u0004\u0018\u00010\u0006H\'\u00A2\u0006\u0002\u0010\rJ,\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u00062\b\b\u0001\u0010\u0014\u001A\u00020\u0015H\'J\"\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00170\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u0006H\'J\"\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\u00190\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u0006H\'J\"\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\u00190\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u0006H\'J\"\u0010\u001B\u001A\b\u0012\u0004\u0012\u00020\u001C0\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u0006H\'J\"\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u001C0\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u0006H\'J\"\u0010\u001E\u001A\b\u0012\u0004\u0012\u00020\u00170\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0014\u001A\u00020\u001FH\'J~\u0010 \u001A\b\u0012\u0004\u0012\u00020!0\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u00062\u0014\b\u0001\u0010\"\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060#2\b\b\u0001\u0010$\u001A\u00020\u00062\b\b\u0001\u0010%\u001A\u00020\u00062\b\b\u0001\u0010&\u001A\u00020\u00062\b\b\u0001\u0010\'\u001A\u00020\u00062\b\b\u0001\u0010(\u001A\u00020\u00062\b\b\u0001\u0010)\u001A\u00020\u00062\b\b\u0001\u0010*\u001A\u00020\u0006H\'J\"\u0010+\u001A\b\u0012\u0004\u0012\u00020,0\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u0006H\'J\"\u0010-\u001A\b\u0012\u0004\u0012\u00020.0\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u0006H\'J,\u0010/\u001A\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u00062\b\b\u0001\u0010\u0014\u001A\u000200H\'J\"\u00101\u001A\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u0006H\'J\"\u00102\u001A\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u0006H\'J\u0018\u00103\u001A\b\u0012\u0004\u0012\u0002040\u00032\b\b\u0001\u00105\u001A\u000206H\'J\u0018\u00107\u001A\b\u0012\u0004\u0012\u0002080\u00032\b\b\u0001\u00105\u001A\u000209H\'J\"\u0010:\u001A\b\u0012\u0004\u0012\u00020;0\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u0006H\'J$\u0010<\u001A\b\u0012\u0004\u0012\u00020=0\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\n\b\u0001\u0010\f\u001A\u0004\u0018\u00010\u0006H\'J$\u0010>\u001A\b\u0012\u0004\u0012\u00020?0\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\n\b\u0001\u0010\f\u001A\u0004\u0018\u00010\u0006H\'J\u001A\u0010@\u001A\b\u0012\u0004\u0012\u00020?0\u00032\n\b\u0001\u0010\f\u001A\u0004\u0018\u00010\u0006H\'J\u001E\u0010A\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060B0\u00032\b\b\u0001\u0010\u0014\u001A\u00020CH\'J\u0018\u0010D\u001A\b\u0012\u0004\u0012\u00020E0\u00032\b\b\u0001\u0010\u0007\u001A\u00020\bH\'J\"\u0010F\u001A\b\u0012\u0004\u0012\u00020G0\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0014\u001A\u00020HH\'J\"\u0010I\u001A\b\u0012\u0004\u0012\u00020G0\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0014\u001A\u00020JH\'J\u0018\u0010K\u001A\b\u0012\u0004\u0012\u00020G0\u00032\b\b\u0001\u0010\u0007\u001A\u00020\bH\'J\"\u0010L\u001A\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u0006H\'J\u0018\u0010M\u001A\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0007\u001A\u00020\bH\'J\u0018\u0010N\u001A\b\u0012\u0004\u0012\u00020,0\u00032\b\b\u0001\u0010\u0007\u001A\u00020\bH\'J\u000E\u0010O\u001A\b\u0012\u0004\u0012\u00020P0\u0003H\'J\u0018\u0010Q\u001A\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0007\u001A\u00020\bH\'J\u0018\u0010R\u001A\b\u0012\u0004\u0012\u00020G0\u00032\b\b\u0001\u0010\u0014\u001A\u00020SH\'J\u0018\u0010T\u001A\b\u0012\u0004\u0012\u00020U0\u00032\b\b\u0001\u0010\u0014\u001A\u00020VH\'J\u0018\u0010W\u001A\b\u0012\u0004\u0012\u00020X0\u00032\b\b\u0001\u0010\u0007\u001A\u00020\bH\'J\u0018\u0010Y\u001A\b\u0012\u0004\u0012\u00020X0\u00032\b\b\u0001\u0010\u0007\u001A\u00020\bH\'J\u000E\u0010Z\u001A\b\u0012\u0004\u0012\u00020[0\u0003H\'J\u0014\u0010\\\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020]0B0\u0003H\'J\u0018\u0010^\u001A\b\u0012\u0004\u0012\u00020_0\u00032\b\b\u0001\u0010\u0014\u001A\u00020`H\'J\u0018\u0010a\u001A\b\u0012\u0004\u0012\u00020b0\u00032\b\b\u0001\u0010\u0014\u001A\u00020cH\'J\"\u0010d\u001A\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J\u0018\u0010e\u001A\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0007\u001A\u00020\bH\'J\u0018\u0010f\u001A\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0007\u001A\u00020\bH\'J\u0018\u0010g\u001A\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0007\u001A\u00020\bH\'J\u0018\u0010h\u001A\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0007\u001A\u00020\bH\'J\u0018\u0010i\u001A\b\u0012\u0004\u0012\u00020j0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J\u0018\u0010k\u001A\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J\u0018\u0010l\u001A\b\u0012\u0004\u0012\u00020m0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J\u0018\u0010n\u001A\b\u0012\u0004\u0012\u00020o0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J\u0014\u0010p\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020q0B0\u0003H\'J\u000E\u0010r\u001A\b\u0012\u0004\u0012\u00020s0\u0003H\'J\u000E\u0010t\u001A\b\u0012\u0004\u0012\u00020u0\u0003H\'J\u0014\u0010v\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020w0B0\u0003H\'J\u0018\u0010x\u001A\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0007\u001A\u00020\bH\'J\"\u0010y\u001A\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J\"\u0010z\u001A\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J\u0018\u0010{\u001A\b\u0012\u0004\u0012\u00020|0\u00032\b\b\u0001\u0010\u0007\u001A\u00020\bH\'J7\u0010}\u001A\b\u0012\u0004\u0012\u00020~0\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u00062\b\b\u0001\u0010\u007F\u001A\u00020\u00062\t\b\u0001\u0010\u0014\u001A\u00030\u0080\u0001H\'J-\u0010\u0081\u0001\u001A\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u00062\b\b\u0001\u0010\u007F\u001A\u00020\u0006H\'J.\u0010\u0082\u0001\u001A\t\u0012\u0005\u0012\u00030\u0083\u00010\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u00062\b\b\u0001\u0010\u007F\u001A\u00020\u0006H\'J.\u0010\u0084\u0001\u001A\t\u0012\u0005\u0012\u00030\u0083\u00010\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u00062\b\b\u0001\u0010\u007F\u001A\u00020\u0006H\'JE\u0010\u0085\u0001\u001A\t\u0012\u0005\u0012\u00030\u0086\u00010\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u00062\t\b\u0001\u0010\u0087\u0001\u001A\u00020\u00062\t\b\u0001\u0010\u0088\u0001\u001A\u0002042\t\b\u0001\u0010\u0089\u0001\u001A\u00020\u0004H\'J/\u0010\u008A\u0001\u001A\t\u0012\u0005\u0012\u00030\u008B\u00010\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u00062\t\b\u0001\u0010\u0014\u001A\u00030\u0080\u0001H\'JG\u0010\u008C\u0001\u001A\t\u0012\u0005\u0012\u00030\u008D\u00010\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u00062\t\b\u0001\u0010\u008E\u0001\u001A\u00020\u00062\t\b\u0001\u0010\u0089\u0001\u001A\u00020\u00042\u000B\b\u0001\u0010\u008F\u0001\u001A\u0004\u0018\u00010\u0006H\'JG\u0010\u0090\u0001\u001A\t\u0012\u0005\u0012\u00030\u008D\u00010\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u00062\t\b\u0001\u0010\u008E\u0001\u001A\u00020\u00062\t\b\u0001\u0010\u0089\u0001\u001A\u00020\u00042\u000B\b\u0001\u0010\u008F\u0001\u001A\u0004\u0018\u00010\u0006H\'J]\u0010\u0091\u0001\u001A\t\u0012\u0005\u0012\u00030\u0086\u00010\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u00062\t\b\u0001\u0010\u0087\u0001\u001A\u00020\u00062\t\b\u0001\u0010\u008E\u0001\u001A\u00020\u00062\t\b\u0001\u0010\u0092\u0001\u001A\u00020\u00062\t\b\u0001\u0010\u0089\u0001\u001A\u00020\u00042\u000B\b\u0001\u0010\u008F\u0001\u001A\u0004\u0018\u00010\u0006H\'J$\u0010\u0093\u0001\u001A\t\u0012\u0005\u0012\u00030\u0094\u00010\u00032\b\b\u0001\u0010\u0007\u001A\u00020\b2\b\b\u0001\u0010\u0013\u001A\u00020\u0006H\'J\u001A\u0010\u0095\u0001\u001A\t\u0012\u0005\u0012\u00030\u0096\u00010\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J$\u0010\u0097\u0001\u001A\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\t\b\u0001\u0010\u0014\u001A\u00030\u0098\u0001H\'J\u0019\u0010\u0099\u0001\u001A\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J\u0016\u0010\u009A\u0001\u001A\u000F\u0012\u000B\u0012\t\u0012\u0005\u0012\u00030\u009B\u00010B0\u0003H\'J\u001B\u0010\u009C\u0001\u001A\t\u0012\u0005\u0012\u00030\u009D\u00010\u00032\t\b\u0001\u0010\u0014\u001A\u00030\u0098\u0001H\'J\u001B\u0010\u009E\u0001\u001A\t\u0012\u0005\u0012\u00030\u009F\u00010\u00032\t\b\u0001\u0010\u0014\u001A\u00030\u0098\u0001H\'J\u000F\u0010\u00A0\u0001\u001A\b\u0012\u0004\u0012\u00020\u00120\u0003H\'J\u001B\u0010\u00A1\u0001\u001A\b\u0012\u0004\u0012\u00020P0\u00032\n\b\u0001\u0010\u00A2\u0001\u001A\u00030\u00A3\u0001H\'J\u000F\u0010\u00A4\u0001\u001A\b\u0012\u0004\u0012\u0002040\u0003H\'J\u000F\u0010\u00A5\u0001\u001A\b\u0012\u0004\u0012\u00020[0\u0003H\'J\u0010\u0010\u00A6\u0001\u001A\t\u0012\u0005\u0012\u00030\u009B\u00010\u0003H\'J\u001B\u0010\u00A7\u0001\u001A\b\u0012\u0004\u0012\u0002040\u00032\n\b\u0001\u0010\u00A8\u0001\u001A\u00030\u00A9\u0001H\'J\u001A\u0010\u00AA\u0001\u001A\t\u0012\u0005\u0012\u00030\u009B\u00010\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J\u0010\u0010\u00AB\u0001\u001A\t\u0012\u0005\u0012\u00030\u00AC\u00010\u0003H\'J\u001B\u0010\u00AD\u0001\u001A\t\u0012\u0005\u0012\u00030\u00AE\u00010\u00032\t\b\u0001\u0010\u00AF\u0001\u001A\u00020\bH\'J5\u0010\u00B0\u0001\u001A\t\u0012\u0005\u0012\u00030\u00B1\u00010\u00032\u000B\b\u0001\u0010\u00B2\u0001\u001A\u0004\u0018\u00010\u00062\u000B\b\u0001\u0010\u00B3\u0001\u001A\u0004\u0018\u00010\u00062\t\b\u0003\u0010\u00B4\u0001\u001A\u00020\u0004H\'J\u0010\u0010\u00B5\u0001\u001A\t\u0012\u0005\u0012\u00030\u00B6\u00010\u0003H\'J\u001B\u0010\u00B7\u0001\u001A\t\u0012\u0005\u0012\u00030\u00B8\u00010\u00032\t\b\u0001\u00105\u001A\u00030\u00B9\u0001H\'J\u001B\u0010\u00BA\u0001\u001A\t\u0012\u0005\u0012\u00030\u00BB\u00010\u00032\t\b\u0001\u0010\u00BC\u0001\u001A\u00020\u0006H\'\u00A8\u0006\u00BD\u0001\u00C0\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/v5/data/network/OcafeApi;", "", "getProfilePostsCount", "Lkotlinx/coroutines/flow/Flow;", "", "profileId", "", "tableId", "", "(Ljava/lang/String;Ljava/lang/Long;)Lkotlinx/coroutines/flow/Flow;", "getProfilePosts", "Lnet/daum/android/cafe/v5/data/model/UserPostsDTO;", "lastPostId", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "getProfileCommentsCount", "getProfileComments", "Lnet/daum/android/cafe/v5/data/model/UserCommentsDTO;", "modifyPost", "Lnet/daum/android/cafe/v5/data/model/EmptyDTO;", "postId", "param", "Lnet/daum/android/cafe/v5/data/model/request/PostModifyRequestDTO;", "deletePost", "Lnet/daum/android/cafe/v5/data/model/PostIdDTO;", "recommendPost", "Lnet/daum/android/cafe/v5/data/model/OtablePostRecommendResultDTO;", "cancelRecommendPost", "unRecommendPost", "Lnet/daum/android/cafe/v5/data/model/OtablePostUnRecommendResultDTO;", "cancelUnRecommendPost", "createPost", "Lnet/daum/android/cafe/v5/data/model/request/PostCreateRequestDTO;", "getPostWebView", "Lnet/daum/android/cafe/v5/data/model/WebViewPostDTO;", "params", "", "fontPath", "fontWeight", "titleFontSize", "articleFontSize", "commentFontSize", "imageSize", "skinType", "getPost", "Lnet/daum/android/cafe/v5/data/model/PostDTO;", "getShots", "Lnet/daum/android/cafe/v5/data/model/ShotsResponseDTO;", "setShots", "Lnet/daum/android/cafe/v5/data/model/request/ShotsRequestDTO;", "openCommentInput", "closeCommentInput", "checkShotClean", "", "request", "Lnet/daum/android/cafe/v5/data/model/request/CheckShotCleanRequestDTO;", "getRecommendWriteTargetTables", "Lnet/daum/android/cafe/v5/data/model/WriteSelectTableDTO;", "Lnet/daum/android/cafe/v5/data/model/request/WriteSelectTableRequestDTO;", "preModifyPost", "Lnet/daum/android/cafe/v5/data/model/PostForModifyDTO;", "getOtablePopularPosts", "Lnet/daum/android/cafe/v5/data/model/OtablePopularPostsDTO;", "getOtableLatestPosts", "Lnet/daum/android/cafe/v5/data/model/LatestPostItemsDTO;", "getOcafeLatestPosts", "getShotSuggest", "", "Lnet/daum/android/cafe/v5/data/model/request/ShotSuggestRequestDTO;", "getOtableDetails", "Lnet/daum/android/cafe/v5/data/model/OtableDetailsDTO;", "modifyOtable", "Lnet/daum/android/cafe/v5/data/model/OtableIdDTO;", "Lnet/daum/android/cafe/v5/data/model/request/OtableModifyRequestDTO;", "modifyOtableType", "Lnet/daum/android/cafe/v5/data/model/request/OtableModifyTypeRequestDTO;", "closeOtable", "registerNotice", "unregisterNotice", "getNotice", "checkCreateOtableLimit", "Lnet/daum/android/cafe/v5/data/model/CheckCreateOtableLimitDTO;", "addRecentVisitTable", "createOtable", "Lnet/daum/android/cafe/v5/data/model/request/OtableCreateRequestDTO;", "getTableNameHint", "Lnet/daum/android/cafe/v5/data/model/OtableNameHintDTO;", "Lnet/daum/android/cafe/v5/data/model/request/OtableNameHintRequestDTO;", "getOtableHome", "Lnet/daum/android/cafe/v5/data/model/OtableReadHomeDTO;", "getOtableHomeWithSyncDigitalCard", "getOtableRandomProfileImage", "Lnet/daum/android/cafe/v5/data/model/OcafeRandomImageDTO;", "getExploreCategories", "Lnet/daum/android/cafe/v5/data/model/OtableCategoryDTO;", "getExplorePopularTables", "Lnet/daum/android/cafe/v5/data/model/OtableExploreRankingResultDTO;", "Lnet/daum/android/cafe/v5/data/model/request/GetExplorePopularTablesRequest;", "getExploreCategoryTables", "Lnet/daum/android/cafe/v5/data/model/OtableExploreCategoryResultDTO;", "Lnet/daum/android/cafe/v5/data/model/request/GetExploreCategoryTablesRequest;", "joinTable", "addFavoriteTable", "deleteFavoriteTable", "addOtableNewPostAlim", "deleteOtableNewPostAlim", "blockProfile", "Lnet/daum/android/cafe/v5/data/model/BlockedUserDTO;", "unblockProfile", "getJoinedTables", "Lnet/daum/android/cafe/v5/data/model/JoinedTablesDTO;", "getUserSideMenu", "Lnet/daum/android/cafe/v5/data/model/UserSideMenuDTO;", "getFavoriteTables", "Lnet/daum/android/cafe/v5/data/model/FavoriteTableInfoDTO;", "getUserCreatedTables", "Lnet/daum/android/cafe/v5/data/model/CreatedTablesResponseDTO;", "getMyBlockedProfiles", "Lnet/daum/android/cafe/v5/data/model/BlockedUserResponseDTO;", "getMyBlockedProfileIds", "Lnet/daum/android/cafe/v5/data/model/StringIdDTO;", "cancelJoinTable", "suspendProfile", "unsuspendProfile", "getSuspendProfileList", "Lnet/daum/android/cafe/v5/data/model/SuspendProfileListDTO;", "modifyComment", "Lnet/daum/android/cafe/v5/data/model/OtableModifyCommentResponseDTO;", "commentId", "Lnet/daum/android/cafe/v5/data/model/request/CommentCreateRequestDTO;", "deleteComment", "addOtablePostCommentRecommend", "Lnet/daum/android/cafe/v5/data/model/CommentRecommendResultDTO;", "deleteOtablePostCommentRecommend", "getOtablePostComments", "Lnet/daum/android/cafe/v5/data/model/OtablePostCommentsDTO;", "sort", "last", "fetchCount", "createComment", "Lnet/daum/android/cafe/v5/data/model/OtableWriteCommentResponseDTO;", "getOtablePostTargetComments", "Lnet/daum/android/cafe/v5/data/model/OtablePostTargetCommentsDTO;", "targetCommentId", "rootCommentId", "getOtablePostTargetClosestComments", "getOtablePostMoreComments", "direction", "getCommentsWebView", "Lnet/daum/android/cafe/v5/data/model/WebViewCommentsDTO;", "getOcafeProfileInfo", "Lnet/daum/android/cafe/v5/data/model/OcafeProfileInfoDTO;", "modifyProfileInfo", "Lnet/daum/android/cafe/v5/data/model/request/OcafeProfileCreateRequestDTO;", "deleteOcafeCertifiedProfile", "getUserProfileList", "Lnet/daum/android/cafe/v5/data/model/OcafeProfileDTO;", "createCertifiedProfile", "Lnet/daum/android/cafe/v5/data/model/ProfileIdDTO;", "createUser", "Lnet/daum/android/cafe/v5/data/model/CreateUserDTO;", "deleteOcafePublicProfile", "setTableCreationLimit", "customLimitType", "Lnet/daum/android/cafe/v5/data/model/LimitTypeOfUserDTO;", "getUseTermAgree", "getUserProfileRandomImage", "getOcafePublicProfile", "checkToDuplicateProfileName", "nicknameExistCheckDTO", "Lnet/daum/android/cafe/v5/data/model/request/OtableNicknameExistCheckDTO;", "getOcafeCertifiedProfile", "getUserCertifiedInfo", "Lnet/daum/android/cafe/v5/data/model/UserCertifiedInfoDTO;", "getNewRecommendCount", "Lnet/daum/android/cafe/v5/data/model/OcafeNewRecommendCountDTO;", "lastSeendTime", "getMainHomeList", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemListDTO;", "lastToken", "secondLastToken", "poolDepth", "getMainHomeTopImage", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeTopImageDTO;", "getGrammarErrors", "Lnet/daum/android/cafe/v5/data/model/OtableGrammarCheckResultDTO;", "Lnet/daum/android/cafe/v5/data/model/request/OtableGrammarCheckRequestDTO;", "loadOpenGraph", "Lnet/daum/android/cafe/v5/data/model/AttachLinkInfoDTO;", "url", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface b {
    @o("r/users/favorite-tables/{tableId}")
    h addFavoriteTable(@s("tableId") long arg1);

    @o("r/users/table-new-post-alim/{tableId}")
    h addOtableNewPostAlim(@s("tableId") long arg1);

    @o("c/tables/{tableId}/posts/{postId}/comments/{commentId}/recommend")
    h addOtablePostCommentRecommend(@s("tableId") long arg1, @s("postId") String arg2, @s("commentId") String arg3);

    @o("t/visited-tables/{tableId}")
    h addRecentVisitTable(@s("tableId") long arg1);

    @o("r/users/block-profiles/{profileId}")
    h blockProfile(@s("profileId") String arg1);

    @re.b("r/users/profiles/tables/{tableId}")
    h cancelJoinTable(@s("tableId") long arg1);

    @re.b("p/tables/{tableId}/posts/{postId}/recommend")
    h cancelRecommendPost(@s("tableId") long arg1, @s("postId") String arg2);

    @re.b("p/tables/{tableId}/posts/{postId}/unrecommend")
    h cancelUnRecommendPost(@s("tableId") long arg1, @s("postId") String arg2);

    @f("t/table-creation-limits")
    h checkCreateOtableLimit();

    @o("p/shots/clean")
    h checkShotClean(@a CheckShotCleanRequestDTO arg1);

    @o("u/users/profiles/nicknames/exists")
    h checkToDuplicateProfileName(@a OtableNicknameExistCheckDTO arg1);

    @p("/p/tables/{tableId}/posts/{postId}/close-comment")
    h closeCommentInput(@s("tableId") long arg1, @s("postId") String arg2);

    @re.b("t/tables/{tableId}")
    h closeOtable(@s("tableId") long arg1);

    @o("u/users/profiles")
    h createCertifiedProfile(@a OcafeProfileCreateRequestDTO arg1);

    @o("c/tables/{tableId}/posts/{postId}/comments")
    h createComment(@s("tableId") long arg1, @s("postId") String arg2, @a CommentCreateRequestDTO arg3);

    @o("t/tables")
    h createOtable(@a OtableCreateRequestDTO arg1);

    @o("p/tables/{tableId}/posts")
    h createPost(@s("tableId") long arg1, @a PostCreateRequestDTO arg2);

    @o("u/users")
    h createUser(@a OcafeProfileCreateRequestDTO arg1);

    @re.b("c/tables/{tableId}/posts/{postId}/comments/{commentId}")
    h deleteComment(@s("tableId") long arg1, @s("postId") String arg2, @s("commentId") String arg3);

    @re.b("r/users/favorite-tables/{tableId}")
    h deleteFavoriteTable(@s("tableId") long arg1);

    @re.b("u/users/profiles/{profileId}")
    h deleteOcafeCertifiedProfile(@s("profileId") String arg1);

    @re.b("u/users")
    h deleteOcafePublicProfile();

    @re.b("r/users/table-new-post-alim/{tableId}")
    h deleteOtableNewPostAlim(@s("tableId") long arg1);

    @re.b("c/tables/{tableId}/posts/{postId}/comments/{commentId}/recommend")
    h deleteOtablePostCommentRecommend(@s("tableId") long arg1, @s("postId") String arg2, @s("commentId") String arg3);

    @re.b("p/tables/{tableId}/posts/{postId}")
    h deletePost(@s("tableId") long arg1, @s("postId") String arg2);

    @f("c/tables/{tableId}/posts/{postId}/comments/webview")
    h getCommentsWebView(@s("tableId") long arg1, @s("postId") String arg2);

    @f("t/explore-tables/categories")
    h getExploreCategories();

    @o("t/explore-tables")
    h getExploreCategoryTables(@a GetExploreCategoryTablesRequest arg1);

    @o("t/explore-tables/popular")
    h getExplorePopularTables(@a GetExplorePopularTablesRequest arg1);

    @f("r/users/favorite-tables")
    h getFavoriteTables();

    @o("sh/grammar-check")
    h getGrammarErrors(@a OtableGrammarCheckRequestDTO arg1);

    @f("r/users/profiles/{profileId}/tables")
    h getJoinedTables(@s("profileId") String arg1);

    @f("mh/items")
    @k({"X-Table-Api-Version: 3"})
    h getMainHomeList(@t("lastToken") String arg1, @t("secondLastToken") String arg2, @t("poolDepth") int arg3);

    static h getMainHomeList$default(b b0, String s, String s1, int v, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMainHomeList");
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        return b0.getMainHomeList(s, s1, v);
    }

    @f("mh/top-image")
    h getMainHomeTopImage();

    @f("r/users/block-profiles")
    h getMyBlockedProfileIds();

    @f("r/users/block-profiles-detail")
    h getMyBlockedProfiles();

    @f("u/users/new-recommend-count")
    h getNewRecommendCount(@t("timestamp") long arg1);

    @f("p/tables/{tableId}/notice")
    h getNotice(@s("tableId") long arg1);

    @f("u/users/profiles/certified/{profileId}")
    h getOcafeCertifiedProfile(@s("profileId") String arg1);

    @f("p/all-tables/latest-posts/items")
    h getOcafeLatestPosts(@t("lastPostId") String arg1);

    @f("u/users/profiles/{profileId}")
    h getOcafeProfileInfo(@s("profileId") String arg1);

    @f("u/users/profiles/public")
    h getOcafePublicProfile();

    @f("t/tables/{tableId}")
    h getOtableDetails(@s("tableId") long arg1);

    @f("t/tables-home/{tableId}")
    h getOtableHome(@s("tableId") long arg1);

    @p("t/tables-home/{tableId}")
    h getOtableHomeWithSyncDigitalCard(@s("tableId") long arg1);

    @f("p/tables/{tableId}/latest-posts/items")
    h getOtableLatestPosts(@s("tableId") long arg1, @t("lastPostId") String arg2);

    @f("p/tables/{tableId}/popular-posts")
    h getOtablePopularPosts(@s("tableId") long arg1, @t("lastPostId") String arg2);

    @f("c/tables/{tableId}/posts/{postId}/comments")
    h getOtablePostComments(@s("tableId") long arg1, @s("postId") String arg2, @t("sort") String arg3, @t("last") boolean arg4, @t("fetchCount") int arg5);

    @f("c/tables/{tableId}/posts/{postId}/moreComments")
    h getOtablePostMoreComments(@s("tableId") long arg1, @s("postId") String arg2, @t("sort") String arg3, @t("targetCommentId") String arg4, @t("direction") String arg5, @t("fetchCount") int arg6, @t("rootCommentId") String arg7);

    @f("c/tables/{tableId}/posts/{postId}/targetClosestComments")
    h getOtablePostTargetClosestComments(@s("tableId") long arg1, @s("postId") String arg2, @t("targetCommentId") String arg3, @t("fetchCount") int arg4, @t("rootCommentId") String arg5);

    @f("c/tables/{tableId}/posts/{postId}/targetComments")
    h getOtablePostTargetComments(@s("tableId") long arg1, @s("postId") String arg2, @t("targetCommentId") String arg3, @t("fetchCount") int arg4, @t("rootCommentId") String arg5);

    @f("t/table-profile-images")
    h getOtableRandomProfileImage();

    @f("/p/tables/{tableId}/posts/{postId}")
    h getPost(@s("tableId") long arg1, @s("postId") String arg2);

    @f("p/tables/{tableId}/posts/{postId}/webview")
    h getPostWebView(@s("tableId") long arg1, @s("postId") String arg2, @u Map arg3, @i("X-CAFEAPP-FONTURL") String arg4, @i("X-CAFEAPP-FONTWEIGHT") String arg5, @i("X-CAFEAPP-TITLE-FONTSIZE") String arg6, @i("X-CAFEAPP-ARTICLE-FONTSIZE") String arg7, @i("X-CAFEAPP-COMMENT-FONTSIZE") String arg8, @i("X-CAFEAPP-IMAGESIZE") String arg9, @i("X-CAFEAPP-SKINTYPE") String arg10);

    @f("uc/users/profiles/{profileId}/comments")
    h getProfileComments(@s("profileId") String arg1, @t("tableId") Long arg2, @t("lastCommentId") String arg3);

    @f("uc/users/profiles/{profileId}/comments-count")
    h getProfileCommentsCount(@s("profileId") String arg1, @t("tableId") Long arg2);

    @f("uc/users/profiles/{profileId}/posts")
    h getProfilePosts(@s("profileId") String arg1, @t("tableId") Long arg2, @t("lastPostId") String arg3);

    @f("uc/users/profiles/{profileId}/posts-count")
    h getProfilePostsCount(@s("profileId") String arg1, @t("tableId") Long arg2);

    @o("t/to-some-place/tables")
    h getRecommendWriteTargetTables(@a WriteSelectTableRequestDTO arg1);

    @o("p/shots/suggest")
    h getShotSuggest(@a ShotSuggestRequestDTO arg1);

    @f("p/tables/{tableId}/posts/{postId}/shots")
    h getShots(@s("tableId") long arg1, @s("postId") String arg2);

    @f("/r/users/profiles/tables/{tableId}/suspend-profiles")
    h getSuspendProfileList(@s("tableId") long arg1);

    @o("t/table-name-hints")
    h getTableNameHint(@a OtableNameHintRequestDTO arg1);

    @f("u/users/use-term-agree")
    h getUseTermAgree();

    @p("u/users/certified")
    h getUserCertifiedInfo();

    @f("r/users/created-tables")
    h getUserCreatedTables();

    @f("u/users/profiles")
    h getUserProfileList();

    @f("u/users/profiles/random-image")
    h getUserProfileRandomImage();

    @f("r/users/menu/{profileId}")
    h getUserSideMenu(@s("profileId") String arg1);

    @o("r/users/profiles/{profileId}/tables/{tableId}")
    h joinTable(@s("tableId") long arg1, @s("profileId") String arg2);

    @f("sh/link/info")
    h loadOpenGraph(@t("url") String arg1);

    @p("c/tables/{tableId}/posts/{postId}/comments/{commentId}")
    h modifyComment(@s("tableId") long arg1, @s("postId") String arg2, @s("commentId") String arg3, @a CommentCreateRequestDTO arg4);

    @p("t/tables/{tableId}")
    h modifyOtable(@s("tableId") long arg1, @a OtableModifyRequestDTO arg2);

    @p("t/tables/{tableId}/type")
    h modifyOtableType(@s("tableId") long arg1, @a OtableModifyTypeRequestDTO arg2);

    @p("p/tables/{tableId}/posts/{postId}")
    h modifyPost(@s("tableId") long arg1, @s("postId") String arg2, @a PostModifyRequestDTO arg3);

    @p("u/users/profiles/{profileId}")
    h modifyProfileInfo(@s("profileId") String arg1, @a OcafeProfileCreateRequestDTO arg2);

    @p("/p/tables/{tableId}/posts/{postId}/open-comment")
    h openCommentInput(@s("tableId") long arg1, @s("postId") String arg2);

    @f("p/tables/{tableId}/posts/{postId}/modify")
    h preModifyPost(@s("tableId") long arg1, @s("postId") String arg2);

    @o("p/tables/{tableId}/posts/{postId}/recommend")
    h recommendPost(@s("tableId") long arg1, @s("postId") String arg2);

    @p("t/tables/{tableId}/notice/{postId}")
    h registerNotice(@s("tableId") long arg1, @s("postId") String arg2);

    @p("p/tables/{tableId}/posts/{postId}/shots")
    h setShots(@s("tableId") long arg1, @s("postId") String arg2, @a ShotsRequestDTO arg3);

    @p("t/table-creation-limits")
    h setTableCreationLimit(@t("customLimitType") LimitTypeOfUserDTO arg1);

    @o("r/users/profiles/{profileId}/tables/{tableId}/suspend")
    h suspendProfile(@s("tableId") long arg1, @s("profileId") String arg2);

    @o("p/tables/{tableId}/posts/{postId}/unrecommend")
    h unRecommendPost(@s("tableId") long arg1, @s("postId") String arg2);

    @re.b("r/users/block-profiles/{profileId}")
    h unblockProfile(@s("profileId") String arg1);

    @p("t/tables/{tableId}/notice/unregister")
    h unregisterNotice(@s("tableId") long arg1);

    @re.b("/r/users/profiles/{profileId}/tables/{tableId}/unsuspend")
    h unsuspendProfile(@s("tableId") long arg1, @s("profileId") String arg2);
}

