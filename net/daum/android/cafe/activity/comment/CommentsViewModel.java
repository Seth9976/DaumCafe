package net.daum.android.cafe.activity.comment;

import Hc.b;
import Hc.c;
import Hc.e;
import Hc.f;
import Hc.g;
import Hc.h;
import Hc.i;
import Hc.j;
import Hc.k;
import Hc.l;
import U7.p;
import U7.q;
import androidx.lifecycle.r0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.e0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.comment.menu.CommentMenuOpenType;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.ArticleInfo;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.Comments;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.SpamReportInfo;
import net.daum.android.cafe.model.WriteCommentEntity;
import net.daum.android.cafe.model.block.AddBlockRequestFromComment;
import net.daum.android.cafe.model.block.Block;
import net.daum.android.cafe.model.commentwrite.CommentInputData;
import net.daum.android.cafe.repository.a;
import net.daum.android.cafe.util.W;
import net.daum.android.cafe.util.p0;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.v5.domain.usecase.readunread.d;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;

@Metadata(d1 = {"\u0000\u00E8\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B\u0089\u0001\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\u0006\u0010\u0011\u001A\u00020\u0012\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u0012\u0006\u0010\u0015\u001A\u00020\u0016\u0012\u0006\u0010\u0017\u001A\u00020\u0018\u0012\u0006\u0010\u0019\u001A\u00020\u001A\u0012\u0006\u0010\u001B\u001A\u00020\u001C\u0012\u0006\u0010\u001D\u001A\u00020\u001E\u0012\u0006\u0010\u001F\u001A\u00020 \u0012\u0006\u0010!\u001A\u00020\"\u0012\u0006\u0010#\u001A\u00020$\u00A2\u0006\u0004\b%\u0010&J\b\u0010e\u001A\u00020fH\u0002J\b\u0010g\u001A\u00020fH\u0002J\u000E\u0010h\u001A\u00020O2\u0006\u0010i\u001A\u00020jJ\b\u0010k\u001A\u00020OH\u0002J\u0006\u0010l\u001A\u00020OJ\u0010\u0010m\u001A\u00020O2\u0006\u0010i\u001A\u00020jH\u0002J\u0006\u0010n\u001A\u00020oJ\b\u0010p\u001A\u00020OH\u0002J\u0010\u0010q\u001A\u00020O2\u0006\u0010i\u001A\u00020jH\u0002J\u0010\u0010r\u001A\u00020O2\u0006\u0010i\u001A\u00020jH\u0002J\u001A\u0010s\u001A\u0002032\u0006\u0010i\u001A\u00020j2\b\b\u0002\u0010t\u001A\u000203H\u0002J\u0006\u0010u\u001A\u00020OJ\b\u0010v\u001A\u00020OH\u0002J\b\u0010w\u001A\u00020OH\u0002J?\u0010x\u001A\u00020O2\u0006\u0010i\u001A\u00020j2\b\b\u0002\u0010t\u001A\u0002032#\u0010y\u001A\u001F\u0012\u0013\u0012\u00110j\u00A2\u0006\f\b{\u0012\b\b|\u0012\u0004\b\b(}\u0012\u0004\u0012\u00020O\u0018\u00010zH\u0002J\b\u0010~\u001A\u00020OH\u0002J\b\u0010\u007F\u001A\u00020oH\u0002JW\u0010x\u001A\u00020O2\u0007\u0010\u0080\u0001\u001A\u00020j2\u0006\u0010t\u001A\u0002032$\u0010\u0081\u0001\u001A\u001F\u0012\u0013\u0012\u00110j\u00A2\u0006\f\b{\u0012\b\b|\u0012\u0004\b\b(}\u0012\u0004\u0012\u00020O\u0018\u00010z2\u0016\b\u0002\u0010\u0082\u0001\u001A\u000F\u0012\u0005\u0012\u00030\u0083\u0001\u0012\u0004\u0012\u00020O0zH\u0002J\u0019\u0010\u0084\u0001\u001A\u00020O2\u0007\u0010\u0080\u0001\u001A\u00020j2\u0007\u0010\u0085\u0001\u001A\u000206J8\u0010\u0086\u0001\u001A\u00020O2\u0007\u0010\u0085\u0001\u001A\u0002062$\u0010\u0087\u0001\u001A\u001F\u0012\u0013\u0012\u00110j\u00A2\u0006\f\b{\u0012\b\b|\u0012\u0004\b\b(}\u0012\u0004\u0012\u00020O\u0018\u00010zH\u0002J\u0018\u0010\u0088\u0001\u001A\u00020O2\r\u0010\u0081\u0001\u001A\b\u0012\u0004\u0012\u00020O0NH\u0002J\u0018\u0010\u0089\u0001\u001A\u00020O2\r\u0010\u0081\u0001\u001A\b\u0012\u0004\u0012\u00020O0NH\u0002J\u001A\u0010\u008A\u0001\u001A\u00020O2\u0011\b\u0002\u0010\u0081\u0001\u001A\n\u0012\u0004\u0012\u00020O\u0018\u00010NJ\u001A\u0010\u008B\u0001\u001A\u00020O2\u0011\b\u0002\u0010\u0081\u0001\u001A\n\u0012\u0004\u0012\u00020O\u0018\u00010NJ\u001A\u0010\u008C\u0001\u001A\u00020O2\u000F\u0010\u0081\u0001\u001A\n\u0012\u0004\u0012\u00020O\u0018\u00010NH\u0002J\t\u0010\u008D\u0001\u001A\u00020OH\u0002J\u0013\u0010\u008E\u0001\u001A\u00020O2\b\u0010\u008F\u0001\u001A\u00030\u0090\u0001H\u0002J\u0013\u0010\u0091\u0001\u001A\u00020O2\b\u0010\u008F\u0001\u001A\u00030\u0090\u0001H\u0002J\u0012\u0010\u0092\u0001\u001A\u00020o2\u0007\u0010\u0093\u0001\u001A\u000203H\u0002J\u0012\u0010\u0094\u0001\u001A\u00020o2\u0007\u0010\u0095\u0001\u001A\u000203H\u0002J\u0012\u0010\u0096\u0001\u001A\u00020o2\u0007\u0010\u0097\u0001\u001A\u000203H\u0002J\u001B\u0010\u0098\u0001\u001A\u00020O2\u0007\u0010\u0085\u0001\u001A\u0002062\u0007\u0010\u0099\u0001\u001A\u000203H\u0002J\u0012\u0010\u009A\u0001\u001A\u0002032\u0007\u0010\u009B\u0001\u001A\u000206H\u0002J\t\u0010\u009C\u0001\u001A\u00020OH\u0002J\t\u0010\u009D\u0001\u001A\u00020OH\u0002J\u0013\u0010\u009E\u0001\u001A\u00020O2\b\u0010\u009F\u0001\u001A\u00030\u0083\u0001H\u0002J\u0019\u0010\u00A0\u0001\u001A\u00020O2\u0007\u0010\u0085\u0001\u001A\u0002062\u0007\u0010\u00A1\u0001\u001A\u000203J3\u0010\u00A2\u0001\u001A\u00020O2\u000E\u0010\u00A3\u0001\u001A\t\u0012\u0005\u0012\u00030\u00A4\u00010L2\u0007\u0010\u00A5\u0001\u001A\u0002032\u000F\u0010\u0081\u0001\u001A\n\u0012\u0004\u0012\u00020O\u0018\u00010NH\u0002J#\u0010\u00A6\u0001\u001A\u00020O2\u0007\u0010\u0085\u0001\u001A\u0002062\u000F\u0010\u0081\u0001\u001A\n\u0012\u0004\u0012\u00020O\u0018\u00010NH\u0002J%\u0010\u00A7\u0001\u001A\u00020o2\b\u0010\u00A8\u0001\u001A\u00030\u00A9\u00012\u0006\u0010>\u001A\u00020?2\b\u0010\u00AA\u0001\u001A\u00030\u00AB\u0001H\u0002J)\u0010\u00AC\u0001\u001A\u00020o2\r\u0010\u009B\u0001\u001A\b\u0012\u0004\u0012\u00020M0L2\u000F\u0010\u0081\u0001\u001A\n\u0012\u0004\u0012\u00020O\u0018\u00010NH\u0002J<\u0010\u00AD\u0001\u001A\u00020o2\u000E\u0010\u009B\u0001\u001A\t\u0012\u0005\u0012\u00030\u00A4\u00010L2\u0007\u0010\u00AE\u0001\u001A\u0002032\u0007\u0010\u00AF\u0001\u001A\u0002032\u000F\u0010\u0081\u0001\u001A\n\u0012\u0004\u0012\u00020O\u0018\u00010NH\u0002J3\u0010\u00B0\u0001\u001A\u00020o2\u000E\u0010\u009B\u0001\u001A\t\u0012\u0005\u0012\u00030\u00A4\u00010L2\u0007\u0010\u00AE\u0001\u001A\u0002032\u000F\u0010\u0081\u0001\u001A\n\u0012\u0004\u0012\u00020O\u0018\u00010NH\u0002J3\u0010\u00B1\u0001\u001A\u00020o2\u000E\u0010\u009B\u0001\u001A\t\u0012\u0005\u0012\u00030\u00A4\u00010L2\u0007\u0010\u00B2\u0001\u001A\u0002032\u000F\u0010\u0081\u0001\u001A\n\u0012\u0004\u0012\u00020O\u0018\u00010NH\u0002J\u0011\u0010\u00B3\u0001\u001A\u00020o2\u0006\u0010>\u001A\u00020?H\u0002J\u0010\u0010\u00B4\u0001\u001A\u00020o2\u0007\u0010\u00B5\u0001\u001A\u000203J\u0012\u0010\u00B6\u0001\u001A\u00020o2\u0007\u0010\u00B7\u0001\u001A\u000203H\u0002J\u0010\u0010\u00B8\u0001\u001A\u00020o2\u0007\u0010\u00B7\u0001\u001A\u000203J\u0013\u0010\u00B9\u0001\u001A\u00020o2\b\u0010\u00BA\u0001\u001A\u00030\u00BB\u0001H\u0002J\t\u0010\u00BC\u0001\u001A\u00020oH\u0002J\u0007\u0010\u00BD\u0001\u001A\u00020oJ\u0007\u0010\u00BE\u0001\u001A\u00020oJ\u0011\u0010\u00BF\u0001\u001A\u00020o2\b\u0010\u00C0\u0001\u001A\u00030\u00A4\u0001J\u0011\u0010\u00C1\u0001\u001A\u00020O2\b\u0010\u00C0\u0001\u001A\u00030\u00A4\u0001J\u0011\u0010\u00C2\u0001\u001A\u00020o2\b\u0010\u00C0\u0001\u001A\u00030\u00A4\u0001J\u0011\u0010\u00C3\u0001\u001A\u00020o2\b\u0010\u00C0\u0001\u001A\u00030\u00A4\u0001J\u0011\u0010\u00C4\u0001\u001A\u00020o2\b\u0010\u00C0\u0001\u001A\u00030\u00A4\u0001J\u0011\u0010\u00C5\u0001\u001A\u00020o2\b\u0010\u00C0\u0001\u001A\u00030\u00A4\u0001J\u0011\u0010\u00C6\u0001\u001A\u00020o2\u0006\u0010>\u001A\u00020?H\u0002J\n\u0010\u00C7\u0001\u001A\u00030\u00A9\u0001H\u0002J\u0015\u0010\u00C8\u0001\u001A\u00030\u00C9\u00012\t\u0010\u00CA\u0001\u001A\u0004\u0018\u00010fH\u0002J\u0007\u0010\u00CB\u0001\u001A\u00020oJ\u0011\u0010\u00CC\u0001\u001A\u00020o2\b\u0010\u00C0\u0001\u001A\u00030\u00A4\u0001J\u0011\u0010\u00CD\u0001\u001A\u00020o2\b\u0010\u00C0\u0001\u001A\u00030\u00A4\u0001J\u0007\u0010\u00CE\u0001\u001A\u00020oJ\u0011\u0010\u00CF\u0001\u001A\u00020o2\b\u0010\u00C0\u0001\u001A\u00030\u00A4\u0001J+\u0010\u00D0\u0001\u001A\u00020O2\u0007\u0010\u00D1\u0001\u001A\u00020f2\u0007\u0010\u00D2\u0001\u001A\u00020f2\u0007\u0010\u00D3\u0001\u001A\u00020f2\u0007\u0010\u00D4\u0001\u001A\u00020jJ\u0013\u0010\u00D5\u0001\u001A\u00020O2\b\u0010\u00D6\u0001\u001A\u00030\u00D7\u0001H\u0002J\u0011\u0010\u00D8\u0001\u001A\u00020o2\b\u0010\u00D9\u0001\u001A\u00030\u00DA\u0001J\u0012\u0010\u00DB\u0001\u001A\u00020O2\u0007\u0010\u00D4\u0001\u001A\u00020jH\u0002J\u0013\u0010\u00DC\u0001\u001A\u00020O2\b\u0010\u00D6\u0001\u001A\u00030\u00D7\u0001H\u0002J\u0011\u0010\u00DD\u0001\u001A\u00020O2\b\u0010\u00C0\u0001\u001A\u00030\u00A4\u0001J\u0012\u0010\u00DE\u0001\u001A\u00020O2\u0007\u0010\u00DF\u0001\u001A\u00020jH\u0002J\u0013\u0010\u00E0\u0001\u001A\u00020O2\b\u0010\u00E1\u0001\u001A\u00030\u00D7\u0001H\u0002J\u0011\u0010\u00E2\u0001\u001A\u00020o2\b\u0010\u00C0\u0001\u001A\u00030\u00A4\u0001J\u0007\u0010\u00E3\u0001\u001A\u00020oJ\u0010\u0010\u00E4\u0001\u001A\u00020o2\u0007\u0010\u00E5\u0001\u001A\u000203J\u0011\u0010\u00E6\u0001\u001A\u00020O2\b\u0010\u00C0\u0001\u001A\u00030\u00A4\u0001J\u0013\u0010\u00E7\u0001\u001A\u00020O2\b\u0010>\u001A\u0004\u0018\u00010?H\u0002J#\u0010\u00E8\u0001\u001A\u00020O2\u0007\u0010\u00E9\u0001\u001A\u00020j2\b\u0010\u00EA\u0001\u001A\u00030\u00EB\u00012\u0007\u0010\u00EC\u0001\u001A\u000203J\t\u0010\u00ED\u0001\u001A\u00020oH\u0002J\u0012\u0010\u00EE\u0001\u001A\u00020o2\u0007\u0010\u00D4\u0001\u001A\u00020jH\u0002J\u001B\u0010\u00EF\u0001\u001A\u00020o2\u0007\u0010\u00F0\u0001\u001A\u00020j2\u0007\u0010\u00F1\u0001\u001A\u000203H\u0002J-\u0010\u00F2\u0001\u001A\u00020o2\u000E\u0010\u009B\u0001\u001A\t\u0012\u0005\u0012\u00030\u00A4\u00010L2\b\u0010\u00C0\u0001\u001A\u00030\u00A4\u00012\b\u0010\u00A8\u0001\u001A\u00030\u00A9\u0001H\u0002J\u0011\u0010\u00F3\u0001\u001A\u00020o2\b\u0010\u00C0\u0001\u001A\u00030\u00A4\u0001J\u0012\u0010\u00F4\u0001\u001A\u00020o2\u0007\u0010\u00F5\u0001\u001A\u00020jH\u0002J\u0014\u0010\u00F6\u0001\u001A\u00020o2\t\b\u0001\u0010\u00F7\u0001\u001A\u00020jH\u0002J\u0012\u0010\u00F8\u0001\u001A\u00020o2\u0007\u0010\u00F9\u0001\u001A\u00020fH\u0002J\u0014\u0010\u00F8\u0001\u001A\u00020o2\t\b\u0001\u0010\u00FA\u0001\u001A\u00020jH\u0002J\u0012\u0010\u00FB\u0001\u001A\u00020o2\u0007\u0010\u0080\u0001\u001A\u00020jH\u0002J\u0012\u0010\u00FC\u0001\u001A\u00020o2\u0007\u0010\u00FD\u0001\u001A\u000203H\u0002J\u0014\u0010\u00FE\u0001\u001A\u00020o2\t\u0010\u0085\u0001\u001A\u0004\u0018\u000106H\u0002J\u001D\u0010\u00FF\u0001\u001A\u00020j2\u0007\u0010\u00D4\u0001\u001A\u00020j2\t\b\u0002\u0010\u0080\u0002\u001A\u000203H\u0002J#\u0010\u0081\u0002\u001A\t\u0012\u0005\u0012\u00030\u0082\u00020L*\b\u0012\u0004\u0012\u00020M0L2\u0007\u0010\u0083\u0002\u001A\u00020jH\u0002J\t\u0010\u0084\u0002\u001A\u00020oH\u0002J\u0018\u0010\u0085\u0002\u001A\u00020o2\r\u0010\u009B\u0001\u001A\b\u0012\u0004\u0012\u00020M0LH\u0002R\u000E\u0010\u0007\u001A\u00020\bX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\nX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\fX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\r\u001A\u00020\u000EX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000F\u001A\u00020\u0010X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0011\u001A\u00020\u0012X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0013\u001A\u00020\u0014X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0015\u001A\u00020\u0016X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0017\u001A\u00020\u0018X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0019\u001A\u00020\u001AX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001B\u001A\u00020\u001CX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001D\u001A\u00020\u001EX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001F\u001A\u00020 X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010!\u001A\u00020\"X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010#\u001A\u00020$X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\'\u001A\u00020(X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0011\u0010)\u001A\u00020*\u00A2\u0006\b\n\u0000\u001A\u0004\b+\u0010,R\u0017\u0010-\u001A\b\u0012\u0004\u0012\u00020/0.\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u00101R\u0014\u00102\u001A\u0002038BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b2\u00104R\"\u00107\u001A\u0004\u0018\u0001062\b\u00105\u001A\u0004\u0018\u000106@BX\u0082\u000E\u00A2\u0006\b\n\u0000\"\u0004\b8\u00109R\u0016\u0010:\u001A\u0004\u0018\u00010;8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b<\u0010=R\u0016\u0010>\u001A\u0004\u0018\u00010?8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b@\u0010AR\u0017\u0010B\u001A\b\u0012\u0004\u0012\u0002030.\u00A2\u0006\b\n\u0000\u001A\u0004\bB\u00101R\u0017\u0010C\u001A\b\u0012\u0004\u0012\u0002030.\u00A2\u0006\b\n\u0000\u001A\u0004\bD\u00101R\u0017\u0010E\u001A\b\u0012\u0004\u0012\u0002030.\u00A2\u0006\b\n\u0000\u001A\u0004\bE\u00101R\u0017\u0010F\u001A\b\u0012\u0004\u0012\u0002030.\u00A2\u0006\b\n\u0000\u001A\u0004\bF\u00101R\u0014\u0010G\u001A\b\u0012\u0004\u0012\u0002030HX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u0010I\u001A\b\u0012\u0004\u0012\u0002030.\u00A2\u0006\b\n\u0000\u001A\u0004\bI\u00101R.\u0010J\u001A\"\u0012\u001E\u0012\u001C\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0L\u0012\f\u0012\n\u0012\u0004\u0012\u00020O\u0018\u00010N0K0.X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0013\u0010P\u001A\u0004\u0018\u00010M8F\u00A2\u0006\u0006\u001A\u0004\bQ\u0010RR\u0013\u0010S\u001A\u0004\u0018\u00010M8F\u00A2\u0006\u0006\u001A\u0004\bT\u0010RR\u0017\u0010U\u001A\b\u0012\u0004\u0012\u00020W0V\u00A2\u0006\b\n\u0000\u001A\u0004\bX\u0010YR\u0017\u0010Z\u001A\b\u0012\u0004\u0012\u00020[0H\u00A2\u0006\b\n\u0000\u001A\u0004\b\\\u0010]R\u0017\u0010^\u001A\b\u0012\u0004\u0012\u00020_0.\u00A2\u0006\b\n\u0000\u001A\u0004\b`\u00101R\u000E\u0010a\u001A\u000203X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001A\u0010b\u001A\u000203X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bb\u00104\"\u0004\bc\u0010d\u00A8\u0006\u0086\u0002"}, d2 = {"Lnet/daum/android/cafe/activity/comment/CommentsViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "commentsReadUpToHerePositionHelper", "Lnet/daum/android/cafe/activity/comment/readuptohere/CommentsReadUpToHerePositionHelper;", "deleteCommentUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/DeleteCafeCommentUseCase;", "spamCommentUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/SpamCafeCommentUseCase;", "getIsInterestedArticleUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/GetIsInterestedArticleUseCase;", "setIsInterestedArticleUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/SetIsInterestedArticleUseCase;", "getTargetClosestCommentsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/GetTargetNearestCommentUseCase;", "getTargetExactCommentsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/GetTargetExactCommentUseCase;", "getFirstCommentsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/GetFirstCommentsUseCase;", "getLastCommentsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/GetLastCommentsUseCase;", "getPreviousCommentsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/GetPreviousCommentsUseCase;", "getNextCommentsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/GetNextCommentsUseCase;", "getMemoCommentsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/GetMemoCommentsUseCase;", "getImageCommentsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/GetImageCommentsUseCase;", "getReadPostLatestCommentIdUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/readunread/GetReadPostLatestCommentIdUseCase;", "updateReadPostCommentUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/readunread/UpdateReadPostCommentUseCase;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lnet/daum/android/cafe/activity/comment/readuptohere/CommentsReadUpToHerePositionHelper;Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/DeleteCafeCommentUseCase;Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/SpamCafeCommentUseCase;Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/GetIsInterestedArticleUseCase;Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/SetIsInterestedArticleUseCase;Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/GetTargetNearestCommentUseCase;Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/GetTargetExactCommentUseCase;Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/GetFirstCommentsUseCase;Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/GetLastCommentsUseCase;Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/GetPreviousCommentsUseCase;Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/GetNextCommentsUseCase;Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/GetMemoCommentsUseCase;Lnet/daum/android/cafe/v5/domain/usecase/cafecomment/GetImageCommentsUseCase;Lnet/daum/android/cafe/v5/domain/usecase/readunread/GetReadPostLatestCommentIdUseCase;Lnet/daum/android/cafe/v5/domain/usecase/readunread/UpdateReadPostCommentUseCase;)V", "blockMemberRepository", "Lnet/daum/android/cafe/repository/BlockMemberRepository;", "articleInfo", "Lnet/daum/android/cafe/model/ArticleInfo;", "getArticleInfo", "()Lnet/daum/android/cafe/model/ArticleInfo;", "lastReadCommentId", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/activity/comment/LastReadCommentId;", "getLastReadCommentId", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "isMemoBoard", "", "()Z", "value", "Lnet/daum/android/cafe/model/Comments;", "lastResponse", "setLastResponse", "(Lnet/daum/android/cafe/model/Comments;)V", "cafeInfo", "Lnet/daum/android/cafe/model/CafeInfo;", "getCafeInfo", "()Lnet/daum/android/cafe/model/CafeInfo;", "board", "Lnet/daum/android/cafe/model/Board;", "getBoard", "()Lnet/daum/android/cafe/model/Board;", "isInterestedArticle", "showGoToLastReadComment", "getShowGoToLastReadComment", "isRefreshLoadingState", "isPreviousLoadingState", "nextLoadingStateEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "isNextLoadingStateWithDelay", "commentsWithOnSubmit", "Lkotlin/Pair;", "", "Lnet/daum/android/cafe/activity/comment/model/CommentListItem$CommentItem;", "Lkotlin/Function0;", "", "firstCommentInCurrentList", "getFirstCommentInCurrentList", "()Lnet/daum/android/cafe/activity/comment/model/CommentListItem$CommentItem;", "lastCommentInCurrentList", "getLastCommentInCurrentList", "commentsState", "Lkotlinx/coroutines/flow/StateFlow;", "Lnet/daum/android/cafe/activity/comment/CommentsState;", "getCommentsState", "()Lkotlinx/coroutines/flow/StateFlow;", "commentsViewEvent", "Lnet/daum/android/cafe/activity/comment/CommentsViewEvent;", "getCommentsViewEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "bottomTabBarState", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/composable/CommentsBottomTabBarState;", "getBottomTabBarState", "isSendTraceLog", "isModified", "setModified", "(Z)V", "requireGrpcode", "", "requireGrpId", "loadInit", "targetCommentId", "", "loadInterested", "toggleInterested", "initComments", "refreshAll", "Lkotlinx/coroutines/Job;", "reloadComments", "toTargetExactComment", "toTargetClosestComment", "showTargetComment", "findClosest", "toFirstComment", "scrollToTop", "toLastComment", "loadTarget", "onSubmit", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "responseTargetId", "onLoadTargetUnavailable", "clearLastCommentId", "targetId", "onSubmitList", "onError", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;", "toTargetIdWithComments", "response", "onTargetLoaded", "onSuccess", "loadFirst", "loadLast", "loadPrevious", "loadNext", "loadAllMemo", "loadNextMemo", "onLoadStart", "loadType", "Lnet/daum/android/cafe/activity/comment/LoadType;", "onLoadEnd", "setIsPreviousLoading", "isPreviousLoading", "setIsNextLoading", "isNextLoading", "setIsRefreshLoading", "isRefreshing", "onLoaded", "isRefresh", "hasCommentWritePermission", "comments", "onCommentImageLoadFail", "showToastCommentImageLoadFailed", "onLoadFail", "error", "onSearchResult", "isPrev", "concatNextComments", "newComments", "Lnet/daum/android/cafe/model/Comment;", "hasLast", "concatPreviousComments", "updateArticleInfo", "article", "Lnet/daum/android/cafe/model/Article;", "member", "Lnet/daum/android/cafe/model/Member;", "setCommentItems", "setComments", "hasFirstComment", "isLastCommentLoaded", "addPreviousComments", "addNextComments", "hasLastComment", "setViewTypeMemo", "setBottomTabBarVisible", "isVisible", "setBottomTabBarWriteEnabled", "enabled", "setBottomTabBarToFirstCommentEnabled", "showError", "exceptionCode", "Lnet/daum/android/cafe/exception/ExceptionCode;", "goToRestMemberUnlock", "join", "openArticle", "openProfile", "comment", "openCommentImageViewer", "openAttachMovie", "openSpamReport", "openTipOff", "showMenu", "setTiaraSection", "convertArticleFromArticleInfo", "getOpenType", "Lnet/daum/android/cafe/activity/comment/menu/CommentMenuOpenType;", "mode", "openWriteForm", "openReplyForm", "openEditForm", "closeWriteForm", "spam", "submitSpam", "grpcode", "fldid", "dataid", "commentId", "onSpamSubmitFail", "e", "", "submitDelete", "entity", "Lnet/daum/android/cafe/model/WriteCommentEntity;", "onSuccessDeleteComment", "onSubmitFail", "submitBlock", "onSuccessBlockMember", "seq", "onFailureBlockMember", "throwable", "unblock", "goToLastReadComment", "showOrHideGoToLastReadComment", "show", "submitUnblock", "trackPageView", "refreshAfterWriteSuccess", "insertSeq", "inputData", "Lnet/daum/android/cafe/model/commentwrite/CommentInputData;", "isModify", "scrollImmediateToBottom", "scrollImmediateToComment", "showCommentToTop", "index", "highlight", "showImageComments", "delete", "setTitleWithCommentCount", "totalSize", "showErrorDialogResId", "errorRes", "showToast", "text", "textId", "showCommentInViewport", "onToggledInterested", "isInterested", "updateLastResponse", "indexOfCommentItem", "findClosestParent", "withReadUpToHere", "Lnet/daum/android/cafe/activity/comment/model/CommentListItem;", "readId", "fetchLastReadCommentFromDb", "checkAndUpdateLastReadComment", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CommentsViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final h A;
    public final g B;
    public final f C;
    public final c D;
    public final d E;
    public final net.daum.android.cafe.v5.domain.usecase.readunread.f F;
    public final a G;
    public final ArticleInfo H;
    public final t I;
    public Comments J;
    public final t K;
    public final t L;
    public final t M;
    public final t N;
    public final r O;
    public final t P;
    public final t Q;
    public final e0 R;
    public final r S;
    public final t T;
    public boolean U;
    public boolean V;
    public final Z9.c r;
    public final Hc.a s;
    public final l t;
    public final Hc.d u;
    public final k v;
    public final j w;
    public final i x;
    public final b y;
    public final e z;

    public CommentsViewModel(r0 r00, Z9.c c0, Hc.a a0, l l0, Hc.d d0, k k0, j j0, i i0, b b0, e e0, h h0, g g0, f f0, c c1, d d1, net.daum.android.cafe.v5.domain.usecase.readunread.f f1) {
        A.checkNotNullParameter(r00, "handle");
        A.checkNotNullParameter(c0, "commentsReadUpToHerePositionHelper");
        A.checkNotNullParameter(a0, "deleteCommentUseCase");
        A.checkNotNullParameter(l0, "spamCommentUseCase");
        A.checkNotNullParameter(d0, "getIsInterestedArticleUseCase");
        A.checkNotNullParameter(k0, "setIsInterestedArticleUseCase");
        A.checkNotNullParameter(j0, "getTargetClosestCommentsUseCase");
        A.checkNotNullParameter(i0, "getTargetExactCommentsUseCase");
        A.checkNotNullParameter(b0, "getFirstCommentsUseCase");
        A.checkNotNullParameter(e0, "getLastCommentsUseCase");
        A.checkNotNullParameter(h0, "getPreviousCommentsUseCase");
        A.checkNotNullParameter(g0, "getNextCommentsUseCase");
        A.checkNotNullParameter(f0, "getMemoCommentsUseCase");
        A.checkNotNullParameter(c1, "getImageCommentsUseCase");
        A.checkNotNullParameter(d1, "getReadPostLatestCommentIdUseCase");
        A.checkNotNullParameter(f1, "updateReadPostCommentUseCase");
        super(null, 1, null);
        this.r = c0;
        this.s = a0;
        this.t = l0;
        this.u = d0;
        this.v = k0;
        this.w = j0;
        this.x = i0;
        this.y = b0;
        this.z = e0;
        this.A = h0;
        this.B = g0;
        this.C = f0;
        this.D = c1;
        this.E = d1;
        this.F = f1;
        this.G = new a();
        ArticleInfo articleInfo0 = new ArticleInfo(((String)this.requireGet(r00, "GRPCODE")), ((String)this.requireGet(r00, "FLDID")), ((String)this.requireGet(r00, "DATAID")));
        articleInfo0.setMode(((String)r00.get("MODE")));
        this.H = articleInfo0;
        CafeFlow.Companion cafeFlow$Companion0 = CafeFlow.Companion;
        LastReadCommentId lastReadCommentId0 = (LastReadCommentId)r00.get("LAST_READ_COMMENT_ID");
        int v = 0;
        if(lastReadCommentId0 == null) {
            lastReadCommentId0 = new LastReadCommentId(null, false, 1, null);
        }
        t t0 = cafeFlow$Companion0.stateFlow(lastReadCommentId0);
        this.I = t0;
        this.K = cafeFlow$Companion0.stateFlow(Boolean.FALSE);
        this.L = cafeFlow$Companion0.stateFlow(Boolean.FALSE);
        this.M = cafeFlow$Companion0.stateFlow(Boolean.FALSE);
        this.N = cafeFlow$Companion0.stateFlow(Boolean.FALSE);
        this.O = CafeFlow.Companion.sharedFlow$default(cafeFlow$Companion0, 0, 0, null, 7, null);
        this.P = cafeFlow$Companion0.stateFlow(Boolean.FALSE);
        t t1 = cafeFlow$Companion0.stateFlow(new Pair(h0.emptyList(), null));
        this.Q = t1;
        kotlinx.coroutines.flow.h h1 = kotlinx.coroutines.flow.j.flowCombine(t1, t0, new q(null) {
            Object L$0;
            Object L$1;
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((Pair)object0), ((LastReadCommentId)object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(Pair pair0, LastReadCommentId lastReadCommentId0, kotlin.coroutines.d d0) {
                net.daum.android.cafe.activity.comment.CommentsViewModel.commentsState.1 commentsViewModel$commentsState$10 = new net.daum.android.cafe.activity.comment.CommentsViewModel.commentsState.1(CommentsViewModel.this, d0);
                commentsViewModel$commentsState$10.L$0 = pair0;
                commentsViewModel$commentsState$10.L$1 = lastReadCommentId0;
                return commentsViewModel$commentsState$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Pair pair0 = (Pair)this.L$0;
                LastReadCommentId lastReadCommentId0 = (LastReadCommentId)this.L$1;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                U7.a a0 = (U7.a)pair0.getSecond();
                int v = lastReadCommentId0.asInt();
                List list0 = CommentsViewModel.access$withReadUpToHere(CommentsViewModel.this, ((List)pair0.getFirst()), v);
                return CommentsViewModel.access$getLastResponse$p(CommentsViewModel.this) == null ? new J(list0, false, a0) : new J(list0, true, a0);
            }
        });
        J j1 = new J(null, false, null, 7, null);
        this.R = kotlinx.coroutines.flow.j.stateIn(h1, this.getScope(), c0.Companion.getLazily(), j1);
        this.S = CafeFlow.Companion.sharedFlow$default(cafeFlow$Companion0, 0, 12, BufferOverflow.SUSPEND, 1, null);
        this.T = cafeFlow$Companion0.stateFlow(new id.b(false, false, false, 6, null));
        CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.1(CommentsViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        kotlinx.coroutines.flow.h h0 = kotlinx.coroutines.flow.j.conflate(CommentsViewModel.access$getNextLoadingStateEvent$p(CommentsViewModel.this));
                        CommentsViewModel.1.1 commentsViewModel$1$10 = new CommentsViewModel.1.1(CommentsViewModel.this);
                        this.label = 1;
                        return h0.collect(commentsViewModel$1$10, this) == object1 ? object1 : L.INSTANCE;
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
        Integer integer0 = (Integer)r00.get("TRAGET_COMMENT_ID");
        if(integer0 != null) {
            v = (int)integer0;
        }
        this.loadInit(v);
    }

    public static final N0 access$addNextComments(CommentsViewModel commentsViewModel0, List list0, boolean z, U7.a a0) {
        commentsViewModel0.getClass();
        return CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.addNextComments.1(commentsViewModel0, list0, a0, z, null), 1, null);
    }

    public static final N0 access$addPreviousComments(CommentsViewModel commentsViewModel0, List list0, boolean z, U7.a a0) {
        commentsViewModel0.getClass();
        return CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.addPreviousComments.1(commentsViewModel0, list0, a0, z, null), 1, null);
    }

    public static final N0 access$checkAndUpdateLastReadComment(CommentsViewModel commentsViewModel0, List list0) {
        commentsViewModel0.getClass();
        return CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.checkAndUpdateLastReadComment.1(list0, commentsViewModel0, null), 1, null);
    }

    public static final N0 access$clearLastCommentId(CommentsViewModel commentsViewModel0) {
        commentsViewModel0.getClass();
        return CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.clearLastCommentId.1(commentsViewModel0, null), 1, null);
    }

    public static final Article access$convertArticleFromArticleInfo(CommentsViewModel commentsViewModel0) {
        commentsViewModel0.getClass();
        Article article0 = new Article();
        article0.setCafeInfo((commentsViewModel0.J == null ? null : commentsViewModel0.J.getCafeInfo()));
        article0.setFldid(commentsViewModel0.H.getFldid());
        article0.setDataid(Integer.parseInt(commentsViewModel0.H.getDataid()));
        article0.setMode(commentsViewModel0.H.getMode());
        return article0;
    }

    public static final Board access$getBoard(CommentsViewModel commentsViewModel0) {
        return commentsViewModel0.J == null ? null : commentsViewModel0.J.getBoard();
    }

    public static final t access$getCommentsWithOnSubmit$p(CommentsViewModel commentsViewModel0) {
        return commentsViewModel0.Q;
    }

    public static final d access$getGetReadPostLatestCommentIdUseCase$p(CommentsViewModel commentsViewModel0) {
        return commentsViewModel0.E;
    }

    public static final r access$getNextLoadingStateEvent$p(CommentsViewModel commentsViewModel0) {
        return commentsViewModel0.O;
    }

    public static final CommentMenuOpenType access$getOpenType(CommentsViewModel commentsViewModel0, String s) {
        commentsViewModel0.getClass();
        if(A.areEqual("POPULAR", s)) {
            return CommentMenuOpenType.POPULAR_COMMENT_VIEW;
        }
        return A.areEqual("OPENSEARCH", s) ? CommentMenuOpenType.SEARCH_COMMENT_VIEW : CommentMenuOpenType.COMMENT_VIEW;
    }

    public static final net.daum.android.cafe.v5.domain.usecase.readunread.f access$getUpdateReadPostCommentUseCase$p(CommentsViewModel commentsViewModel0) {
        return commentsViewModel0.F;
    }

    public static final void access$onCommentImageLoadFail(CommentsViewModel commentsViewModel0) {
        commentsViewModel0.j(Z0.ImageViewerActivity_toast_api_failed);
        CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.setIsRefreshLoading.1(commentsViewModel0, false, null), 1, null);
    }

    public static final void access$onLoadEnd(CommentsViewModel commentsViewModel0, LoadType loadType0) {
        commentsViewModel0.getClass();
        switch(s0.$EnumSwitchMapping$0[loadType0.ordinal()]) {
            case 1: {
                CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.setIsRefreshLoading.1(commentsViewModel0, false, null), 1, null);
                return;
            }
            case 2: {
                CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.setIsPreviousLoading.1(commentsViewModel0, false, null), 1, null);
                return;
            }
            case 3: {
                CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.setIsNextLoading.1(commentsViewModel0, false, null), 1, null);
                return;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final void access$onLoadStart(CommentsViewModel commentsViewModel0, LoadType loadType0) {
        commentsViewModel0.getClass();
        switch(s0.$EnumSwitchMapping$0[loadType0.ordinal()]) {
            case 1: {
                CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.setIsRefreshLoading.1(commentsViewModel0, true, null), 1, null);
                return;
            }
            case 2: {
                CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.setIsPreviousLoading.1(commentsViewModel0, true, null), 1, null);
                return;
            }
            case 3: {
                CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.setIsNextLoading.1(commentsViewModel0, true, null), 1, null);
                return;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final void access$onSpamSubmitFail(CommentsViewModel commentsViewModel0, Throwable throwable0) {
        commentsViewModel0.getClass();
        if(throwable0 instanceof NestedCafeException) {
            String s = ((NestedCafeException)throwable0).getInternalResultCode();
            if(s != null) {
                switch(s) {
                    case "60006": 
                    case "60008": 
                    case "60051": {
                        CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.showErrorDialogResId.1(commentsViewModel0, Z0.comment_spam_process_fail_aleady_removed, null), 1, null);
                        return;
                    }
                    case "60100": {
                        CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.showErrorDialogResId.1(commentsViewModel0, Z0.comment_spam_process_fail_admin, null), 1, null);
                        return;
                    }
                }
            }
            CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.showErrorDialogResId.1(commentsViewModel0, Z0.spam_process_fail_common, null), 1, null);
            return;
        }
        String s1 = throwable0.getLocalizedMessage();
        if(s1 == null) {
            s1 = "";
        }
        CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.showToast.1(commentsViewModel0, s1, null), 1, null);
    }

    public static final void access$onSubmitFail(CommentsViewModel commentsViewModel0, Throwable throwable0) {
        String s;
        commentsViewModel0.getClass();
        if(throwable0 instanceof Exception) {
            ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(((Exception)throwable0));
            if(ExceptionCode.MSLEEP_CAFE_WRITE_RESTRICTION == exceptionCode0) {
                commentsViewModel0.j(Z0.MSLEEP_CAFE_WRITE_RESTRICTION);
                return;
            }
        }
        if(throwable0 instanceof NestedCafeException) {
            s = ((NestedCafeException)throwable0).getInternalResultMessage();
            A.checkNotNull(s);
        }
        else {
            s = throwable0.getLocalizedMessage();
            if(s == null) {
                s = "";
            }
        }
        CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.showToast.1(commentsViewModel0, s, null), 1, null);
    }

    public static final void access$onSuccessDeleteComment(CommentsViewModel commentsViewModel0, int v) {
        commentsViewModel0.V = true;
        List list0 = (List)((Pair)((net.daum.android.cafe.v5.presentation.base.i)commentsViewModel0.Q).getValue()).getFirst();
        int v1 = commentsViewModel0.b(v, false);
        int v2 = v1 + 1 < list0.size() ? v1 + 1 : v1 - 1;
        Y9.b b0 = v2 < 0 ? null : ((Y9.b)list0.get(v2));
        int v3 = b0 == null || b0.getComment().isDeleted() ? 0 : b0.getComment().seq;
        if(v3 == 0) {
            commentsViewModel0.h();
            return;
        }
        if(commentsViewModel0.c()) {
            commentsViewModel0.d(null);
            return;
        }
        commentsViewModel0.e(v3, false, null);
    }

    public static final void access$onTargetLoaded(CommentsViewModel commentsViewModel0, Comments comments0, U7.l l0) {
        commentsViewModel0.g(comments0, true);
        CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.setComments.1(comments0.getComment(), commentsViewModel0, new l0(l0, comments0, 2), comments0.hasFirstComment(), comments0.hasLastComment(), null), 1, null);
    }

    public static final N0 access$onToggledInterested(CommentsViewModel commentsViewModel0, boolean z) {
        commentsViewModel0.getClass();
        return CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.onToggledInterested.1(commentsViewModel0, z, null), 1, null);
    }

    public static final String access$requireGrpId(CommentsViewModel commentsViewModel0) {
        CafeInfo cafeInfo0 = commentsViewModel0.J == null ? null : commentsViewModel0.J.getCafeInfo();
        if(cafeInfo0 != null) {
            String s = cafeInfo0.getGrpid();
            if(s != null) {
                return s;
            }
        }
        throw new RuntimeException("cafeInfo.grpid must be initialized.");
    }

    public static final String access$requireGrpcode(CommentsViewModel commentsViewModel0) {
        CafeInfo cafeInfo0 = commentsViewModel0.J == null ? null : commentsViewModel0.J.getCafeInfo();
        if(cafeInfo0 != null) {
            String s = cafeInfo0.getGrpcode();
            if(s != null) {
                return s;
            }
        }
        throw new RuntimeException("cafeInfo.grpid must be initialized.");
    }

    public static final N0 access$setCommentItems(CommentsViewModel commentsViewModel0, List list0, U7.a a0) {
        commentsViewModel0.getClass();
        return CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.setCommentItems.1(commentsViewModel0, list0, a0, null), 1, null);
    }

    public static final N0 access$setComments(CommentsViewModel commentsViewModel0, List list0, boolean z, boolean z1, U7.a a0) {
        commentsViewModel0.getClass();
        return CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.setComments.1(list0, commentsViewModel0, a0, z, z1, null), 1, null);
    }

    public static final void access$setLastResponse(CommentsViewModel commentsViewModel0, Comments comments0) {
        commentsViewModel0.J = comments0;
        if(!((LastReadCommentId)((net.daum.android.cafe.v5.presentation.base.i)commentsViewModel0.I).getValue()).isFinalized()) {
            CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.fetchLastReadCommentFromDb.1(commentsViewModel0, null), 1, null);
        }
    }

    public static final N0 access$setTitleWithCommentCount(CommentsViewModel commentsViewModel0, int v) {
        commentsViewModel0.getClass();
        return CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.setTitleWithCommentCount.1(commentsViewModel0, v, null), 1, null);
    }

    public static final N0 access$showImageComments(CommentsViewModel commentsViewModel0, List list0, Comment comment0, Article article0) {
        commentsViewModel0.getClass();
        return CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.showImageComments.1(commentsViewModel0, list0, comment0, article0, null), 1, null);
    }

    public static final N0 access$showToast(CommentsViewModel commentsViewModel0, String s) {
        commentsViewModel0.getClass();
        return CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.showToast.1(commentsViewModel0, s, null), 1, null);
    }

    public static final void access$showToastCommentImageLoadFailed(CommentsViewModel commentsViewModel0) {
        commentsViewModel0.j(Z0.ImageViewerActivity_toast_api_failed);
        CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.setIsRefreshLoading.1(commentsViewModel0, false, null), 1, null);
    }

    public static final void access$toTargetClosestComment(CommentsViewModel commentsViewModel0, int v) {
        commentsViewModel0.getClass();
        int v1 = commentsViewModel0.b(v, false);
        if(v1 >= 0) {
            commentsViewModel0.i(v1, true);
            return;
        }
        if(commentsViewModel0.c()) {
            int v2 = commentsViewModel0.b(v, true);
            if(v2 == -1) {
                commentsViewModel0.j(Z0.comments_delete_comment_toast);
                CafeStateViewModel.launch$default(commentsViewModel0, null, new CommentsViewModel.clearLastCommentId.1(commentsViewModel0, null), 1, null);
                commentsViewModel0.k();
                return;
            }
            commentsViewModel0.i(v2, true);
            return;
        }
        commentsViewModel0.e(v, true, new m0(commentsViewModel0, 4));
    }

    public static final List access$withReadUpToHere(CommentsViewModel commentsViewModel0, List list0, int v) {
        commentsViewModel0.getClass();
        CommentsViewModel.withReadUpToHere.readUpToHerePosition.1 commentsViewModel$withReadUpToHere$readUpToHerePosition$10 = new CommentsViewModel.withReadUpToHere.readUpToHerePosition.1(commentsViewModel0);
        int v1 = commentsViewModel0.r.getReadUpToHerePosition(list0, v, commentsViewModel$withReadUpToHere$readUpToHerePosition$10);
        List list1 = kotlin.collections.s0.toMutableList(list0);
        if(v1 >= 0 && v1 <= list0.size()) {
            list1.add(v1, Y9.c.INSTANCE);
        }
        return list1;
    }

    public final int b(int v, boolean z) {
        List list0 = (List)((Pair)((net.daum.android.cafe.v5.presentation.base.i)this.Q).getValue()).getFirst();
        int v1 = 0;
        if(z) {
            for(Object object0: list0) {
                if(!((Y9.b)object0).getComment().isReply() && ((Y9.b)object0).getComment().seq < v) {
                    return v1;
                }
                ++v1;
            }
            return -1;
        }
        else {
            Iterator iterator1 = list0.iterator();
            while(true) {
                if(!iterator1.hasNext()) {
                    return -1;
                }
                Object object1 = iterator1.next();
                if(((Y9.b)object1).getComment().seq == v) {
                    break;
                }
                ++v1;
            }
        }
        return v1;
    }

    public final boolean c() {
        return net.daum.android.cafe.util.p.isMemo(this.H.getMode());
    }

    public final N0 closeWriteForm() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            Object L$0;
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.closeWriteForm.1(CommentsViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.closeWriteForm.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Comments comments1;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        Comments comments0 = CommentsViewModel.this.J;
                        if(comments0 == null) {
                            return L.INSTANCE;
                        }
                        this.L$0 = comments0;
                        this.label = 1;
                        if(CommentsViewModel.this.emit(CommentsViewModel.this.getCommentsViewEvent(), net.daum.android.cafe.activity.comment.L.INSTANCE, this) == object1) {
                            return object1;
                        }
                        comments1 = comments0;
                        break;
                    }
                    case 1: {
                        comments1 = (Comments)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                CommentsViewModel.access$setTitleWithCommentCount(CommentsViewModel.this, comments1.totalSize);
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final void d(U7.a a0) {
        if(((Boolean)((net.daum.android.cafe.v5.presentation.base.i)this.M).getValue()).booleanValue()) {
            return;
        }
        CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(kotlinx.coroutines.flow.j.onCompletion(this.onStart(this.C.invoke(this.H.getGrpcode(), this.H.getFldid(), this.H.getDataid()), new CommentsViewModel.loadAllMemo.1(this, null)), new CommentsViewModel.loadAllMemo.2(this, null)), new CommentsViewModel.loadAllMemo.3(this, a0, null)), new CommentsViewModel.loadAllMemo.4(this, null)), null, 1, null);
    }

    public final N0 delete(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        return CafeStateViewModel.launch$default(this, null, new p(comment0, null) {
            final Comment $comment;
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                this.$comment = comment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.delete.1(CommentsViewModel.this, this.$comment, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.delete.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        U u0 = new U(this.$comment, CommentsViewModel.this.getArticleInfo());
                        this.label = 1;
                        return CommentsViewModel.this.emit(CommentsViewModel.this.getCommentsViewEvent(), u0, this) == object1 ? object1 : L.INSTANCE;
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

    public final void e(int v, boolean z, U7.l l0) {
        m0 m00 = new m0(this, 0);
        if(v != 0) {
            ArticleInfo articleInfo0 = this.H;
            if(!z) {
                CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(kotlinx.coroutines.flow.j.onCompletion(this.onStart(this.x.invoke(articleInfo0.getGrpcode(), articleInfo0.getFldid(), articleInfo0.getDataid(), v), new CommentsViewModel.loadTarget.3(this, null)), new CommentsViewModel.loadTarget.4(this, null)), new CommentsViewModel.loadTarget.5(this, l0, null)), new CommentsViewModel.loadTarget.6(m00, null)), null, 1, null);
                return;
            }
            CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(kotlinx.coroutines.flow.j.onCompletion(this.onStart(this.w.invoke(articleInfo0.getGrpcode(), articleInfo0.getFldid(), articleInfo0.getDataid(), v), new CommentsViewModel.loadTarget.7(this, null)), new CommentsViewModel.loadTarget.8(this, null)), new CommentsViewModel.loadTarget.9(this, l0, null)), new CommentsViewModel.loadTarget.10(m00, null)), null, 1, null);
        }
    }

    public final void f(Api ocafeError$Api0) {
        ExceptionCode exceptionCode0;
        Throwable throwable0 = ocafeError$Api0.getCause();
        if(throwable0 == null) {
            return;
        }
        if(throwable0 instanceof Exception) {
            exceptionCode0 = ExceptionCode.getExceptionCode(((Exception)throwable0));
            if(exceptionCode0 == ExceptionCode.MCAFE_MEMBER_SHRTCMTREAD_NOTMEMBER_POPUP && A.areEqual("POPULAR", this.H.getMode())) {
                exceptionCode0 = ExceptionCode.MCAFE_MEMBER_POPULAR_NOTMEMBER_POPUP;
            }
        }
        else {
            exceptionCode0 = ExceptionCode.MCAFE_INTERNAL_ERROR;
        }
        if(exceptionCode0 == ExceptionCode.MCAFE_LONG_TIME_NO_VISIT) {
            CafeStateViewModel.launch$default(this, null, new CommentsViewModel.goToRestMemberUnlock.1(this, null), 1, null);
            return;
        }
        CafeStateViewModel.launch$default(this, null, new CommentsViewModel.setTitleWithCommentCount.1(this, -1, null), 1, null);
        A.checkNotNull(exceptionCode0);
        CafeStateViewModel.launch$default(this, null, new CommentsViewModel.showError.1(this, exceptionCode0, null), 1, null);
    }

    public final void g(Comments comments0, boolean z) {
        boolean z1;
        CafeStateViewModel.launch$default(this, null, new CommentsViewModel.updateLastResponse.1(this, comments0, null), 1, null);
        if(z) {
            ArticleInfo articleInfo0 = this.H;
            W.updateCafePageInfo(articleInfo0.getGrpcode(), articleInfo0.getFldid(), articleInfo0.getDataid());
            CafeStateViewModel.launch$default(this, null, new CommentsViewModel.setTitleWithCommentCount.1(this, comments0.totalSize, null), 1, null);
            Board board0 = comments0.getBoard();
            if(board0 != null) {
                CafeStateViewModel.launch$default(this, null, new CommentsViewModel.setTiaraSection.1(this, board0, null), 1, null);
                CafeStateViewModel.launch$default(this, null, new CommentsViewModel.setViewTypeMemo.1(this, board0, null), 1, null);
                if(!this.U) {
                    Map map0 = new net.daum.android.cafe.external.tiara.a().grpCode(articleInfo0.getGrpcode()).fldId(articleInfo0.getFldid()).dataId(articleInfo0.getDataid()).build();
                    net.daum.android.cafe.external.tiara.t.pageViewWithQuery$default(Section.Companion.getSectionByBoard(board0), Page.comment_view, map0, null, 8, null);
                    this.U = true;
                }
            }
            Board board1 = comments0.getBoard();
            A.checkNotNullExpressionValue(board1, "getBoard(...)");
            Member member0 = comments0.getMember();
            A.checkNotNullExpressionValue(member0, "getMember(...)");
            CafeStateViewModel.launch$default(this, null, new CommentsViewModel.updateArticleInfo.1(this, comments0.article, board1, member0, null), 1, null);
        }
        Board board2 = comments0.getBoard();
        Member member1 = comments0.getMember();
        Article article0 = comments0.article;
        if(!p0.hasRole(board2.getShrtcmtwPerm(), member1.getRolecode())) {
            z1 = false;
        }
        else if(article0.getHidden() && !member1.isAdmin()) {
            String s = member1.getRolecode();
            A.checkNotNullExpressionValue(s, "getRolecode(...)");
            z1 = (Integer.parseInt(s) < 0x1F || !A.areEqual(member1.getUserid(), board2.getUserid())) && !A.areEqual(article0.getUserid(), member1.getUserid()) ? false : true;
        }
        else {
            z1 = true;
        }
        CafeStateViewModel.launch$default(this, null, new CommentsViewModel.setBottomTabBarWriteEnabled.1(this, z1, null), 1, null);
    }

    public final ArticleInfo getArticleInfo() {
        return this.H;
    }

    public final t getBottomTabBarState() {
        return this.T;
    }

    public final e0 getCommentsState() {
        return this.R;
    }

    public final r getCommentsViewEvent() {
        return this.S;
    }

    public final Y9.b getFirstCommentInCurrentList() {
        return (Y9.b)kotlin.collections.s0.firstOrNull(((List)((Pair)((net.daum.android.cafe.v5.presentation.base.i)this.Q).getValue()).getFirst()));
    }

    public final Y9.b getLastCommentInCurrentList() {
        return (Y9.b)kotlin.collections.s0.lastOrNull(((List)((Pair)((net.daum.android.cafe.v5.presentation.base.i)this.Q).getValue()).getFirst()));
    }

    public final t getLastReadCommentId() {
        return this.I;
    }

    public final t getShowGoToLastReadComment() {
        return this.L;
    }

    public final N0 goToLastReadComment() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.goToLastReadComment.1(CommentsViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.goToLastReadComment.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                int v = ((LastReadCommentId)((net.daum.android.cafe.v5.presentation.base.i)CommentsViewModel.this.getLastReadCommentId()).getValue()).asInt();
                if(v > 0) {
                    CommentsViewModel.access$toTargetClosestComment(CommentsViewModel.this, v);
                    return L.INSTANCE;
                }
                CommentsViewModel.this.toFirstComment();
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final void h() {
        if(this.c()) {
            this.d(new net.daum.android.cafe.activity.comment.r0(this, 0));
            return;
        }
        net.daum.android.cafe.activity.comment.r0 r00 = new net.daum.android.cafe.activity.comment.r0(this, 1);
        if(!((Boolean)((net.daum.android.cafe.v5.presentation.base.i)this.M).getValue()).booleanValue() && !this.c()) {
            CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(kotlinx.coroutines.flow.j.onCompletion(this.onStart(this.z.invoke(this.H.getGrpcode(), this.H.getFldid(), this.H.getDataid()), new CommentsViewModel.loadLast.1(this, null)), new CommentsViewModel.loadLast.2(this, null)), new CommentsViewModel.loadLast.3(this, r00, null)), new CommentsViewModel.loadLast.4(this, null)), null, 1, null);
        }
    }

    public final void i(int v, boolean z) {
        CafeStateViewModel.launch$default(this, null, new CommentsViewModel.showCommentToTop.1(this, v, z, null), 1, null);
    }

    public final t isInterestedArticle() {
        return this.K;
    }

    public final boolean isModified() {
        return this.V;
    }

    public final t isNextLoadingStateWithDelay() {
        return this.P;
    }

    public final t isPreviousLoadingState() {
        return this.N;
    }

    public final t isRefreshLoadingState() {
        return this.M;
    }

    public final N0 j(int v) {
        return CafeStateViewModel.launch$default(this, null, new CommentsViewModel.showToast.2(this, v, null), 1, null);
    }

    public final N0 join() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.join.1(CommentsViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.join.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        i0 i00 = new i0(CommentsViewModel.this.getArticleInfo().getGrpcode());
                        this.label = 1;
                        return CommentsViewModel.this.emit(CommentsViewModel.this.getCommentsViewEvent(), i00, this) == object1 ? object1 : L.INSTANCE;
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

    public final void k() {
        List list0 = (List)((Pair)((net.daum.android.cafe.v5.presentation.base.i)this.Q).getValue()).getFirst();
        if(!this.c()) {
            Y9.b b0 = (Y9.b)kotlin.collections.s0.lastOrNull(list0);
            if(b0 != null && b0.isLast()) {
                CafeStateViewModel.launch$default(this, null, new CommentsViewModel.scrollImmediateToBottom.1(this, null), 1, null);
                return;
            }
        }
        else if(!list0.isEmpty()) {
            CafeStateViewModel.launch$default(this, null, new CommentsViewModel.scrollImmediateToBottom.1(this, null), 1, null);
            return;
        }
        this.h();
    }

    public final void loadInit(int v) {
        CafeStateViewModel.launchInScopeWithState$default(this, this.ignoreCommonError(this.onSuccess(this.u.invoke(this.H.getGrpcode(), this.H.getFldid(), this.H.getDataid()), new CommentsViewModel.loadInterested.1(this, null))), null, 1, null);
        if(v != 0) {
            int v1 = this.b(v, false);
            if(v1 >= 0) {
                this.i(v1, true);
                return;
            }
            if(this.c()) {
                this.d(new net.daum.android.cafe.activity.comment.p0(this, v, 2));
                return;
            }
            this.e(v, false, new q0(this, v, 2));
            return;
        }
        this.k();
    }

    public final void loadNext(U7.a a0) {
        if(((Boolean)((net.daum.android.cafe.v5.presentation.base.i)this.P).getValue()).booleanValue()) {
            return;
        }
        ArticleInfo articleInfo0 = this.H;
        if(this.c()) {
            CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(kotlinx.coroutines.flow.j.onCompletion(this.onStart(this.C.invoke(articleInfo0.getGrpcode(), articleInfo0.getFldid(), articleInfo0.getDataid()), new CommentsViewModel.loadNextMemo.1(this, null)), new CommentsViewModel.loadNextMemo.2(this, null)), new CommentsViewModel.loadNextMemo.3(this, null)), new CommentsViewModel.loadNextMemo.4(this, null)), null, 1, null);
            return;
        }
        Y9.b b0 = (Y9.b)kotlin.collections.s0.lastOrNull(((List)((Pair)((net.daum.android.cafe.v5.presentation.base.i)this.Q).getValue()).getFirst()));
        if(b0 != null) {
            Comment comment0 = b0.getComment();
            if(comment0 != null) {
                String s = comment0.getFetchKey();
                if(s != null) {
                    CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(kotlinx.coroutines.flow.j.onCompletion(this.onStart(this.B.invoke(articleInfo0.getGrpcode(), articleInfo0.getFldid(), articleInfo0.getDataid(), s), new U7.l(null) {
                        int label;

                        {
                            CommentsViewModel.this = commentsViewModel0;
                            super(1, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                            return new net.daum.android.cafe.activity.comment.CommentsViewModel.loadNext.1(CommentsViewModel.this, d0);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return this.invoke(((kotlin.coroutines.d)object0));
                        }

                        public final Object invoke(kotlin.coroutines.d d0) {
                            return ((net.daum.android.cafe.activity.comment.CommentsViewModel.loadNext.1)this.create(d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            if(this.label != 0) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                            kotlin.r.throwOnFailure(object0);
                            CommentsViewModel.access$onLoadStart(CommentsViewModel.this, LoadType.Next);
                            return L.INSTANCE;
                        }
                    }), new q(null) {
                        int label;

                        {
                            CommentsViewModel.this = commentsViewModel0;
                            super(3, d0);
                        }

                        @Override  // U7.q
                        public Object invoke(Object object0, Object object1, Object object2) {
                            return this.invoke(((kotlinx.coroutines.flow.i)object0), ((Throwable)object1), ((kotlin.coroutines.d)object2));
                        }

                        public final Object invoke(kotlinx.coroutines.flow.i i0, Throwable throwable0, kotlin.coroutines.d d0) {
                            return new net.daum.android.cafe.activity.comment.CommentsViewModel.loadNext.2(CommentsViewModel.this, d0).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            if(this.label != 0) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                            kotlin.r.throwOnFailure(object0);
                            CommentsViewModel.access$onLoadEnd(CommentsViewModel.this, LoadType.Next);
                            return L.INSTANCE;
                        }
                    }), new p(a0, null) {
                        final U7.a $onSubmitList;
                        Object L$0;
                        int label;

                        {
                            CommentsViewModel.this = commentsViewModel0;
                            this.$onSubmitList = a0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.comment.CommentsViewModel.loadNext.3(CommentsViewModel.this, this.$onSubmitList, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((Comments)object0), ((kotlin.coroutines.d)object1));
                        }

                        public final Object invoke(Comments comments0, kotlin.coroutines.d d0) {
                            return ((net.daum.android.cafe.activity.comment.CommentsViewModel.loadNext.3)this.create(comments0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Comments comments0 = (Comments)this.L$0;
                            if(this.label != 0) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                            kotlin.r.throwOnFailure(object0);
                            CommentsViewModel.this.g(comments0, false);
                            CommentsViewModel.access$addNextComments(CommentsViewModel.this, comments0.getComment(), comments0.hasLastComment(), this.$onSubmitList);
                            return L.INSTANCE;
                        }
                    }), new p(null) {
                        Object L$0;
                        int label;

                        {
                            CommentsViewModel.this = commentsViewModel0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.comment.CommentsViewModel.loadNext.4(CommentsViewModel.this, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
                        }

                        public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                            return ((net.daum.android.cafe.activity.comment.CommentsViewModel.loadNext.4)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Api ocafeError$Api0 = (Api)this.L$0;
                            if(this.label != 0) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                            kotlin.r.throwOnFailure(object0);
                            CommentsViewModel.this.f(ocafeError$Api0);
                            return O7.a.boxBoolean(true);
                        }
                    }), null, 1, null);
                }
            }
        }
    }

    public static void loadNext$default(CommentsViewModel commentsViewModel0, U7.a a0, int v, Object object0) {
        if((v & 1) != 0) {
            a0 = null;
        }
        commentsViewModel0.loadNext(a0);
    }

    public final void loadPrevious(U7.a a0) {
        String s3;
        if(((Boolean)((net.daum.android.cafe.v5.presentation.base.i)this.N).getValue()).booleanValue()) {
            return;
        }
        if(this.c()) {
            return;
        }
        Y9.b b0 = (Y9.b)kotlin.collections.s0.firstOrNull(((List)((Pair)((net.daum.android.cafe.v5.presentation.base.i)this.Q).getValue()).getFirst()));
        if(b0 != null && b0.isFirst()) {
            return;
        }
        String s = this.H.getGrpcode();
        String s1 = this.H.getFldid();
        String s2 = this.H.getDataid();
        if(b0 == null) {
            s3 = "";
        }
        else {
            Comment comment0 = b0.getComment();
            if(comment0 == null) {
                s3 = "";
            }
            else {
                s3 = comment0.getFetchKey();
                if(s3 == null) {
                    s3 = "";
                }
            }
        }
        CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(kotlinx.coroutines.flow.j.onCompletion(this.onStart(this.A.invoke(s, s1, s2, s3), new U7.l(null) {
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.loadPrevious.1(CommentsViewModel.this, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.coroutines.d)object0));
            }

            public final Object invoke(kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.loadPrevious.1)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                CommentsViewModel.access$onLoadStart(CommentsViewModel.this, LoadType.Previous);
                return L.INSTANCE;
            }
        }), new q(null) {
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((kotlinx.coroutines.flow.i)object0), ((Throwable)object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(kotlinx.coroutines.flow.i i0, Throwable throwable0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.loadPrevious.2(CommentsViewModel.this, d0).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                CommentsViewModel.access$onLoadEnd(CommentsViewModel.this, LoadType.Previous);
                return L.INSTANCE;
            }
        }), new p(a0, null) {
            final U7.a $onSubmitList;
            Object L$0;
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                this.$onSubmitList = a0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.comment.CommentsViewModel.loadPrevious.3(CommentsViewModel.this, this.$onSubmitList, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Comments)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(Comments comments0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.loadPrevious.3)this.create(comments0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Comments comments0 = (Comments)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                CommentsViewModel.this.g(comments0, false);
                CommentsViewModel.access$addPreviousComments(CommentsViewModel.this, comments0.getComment(), comments0.hasFirstComment(), this.$onSubmitList);
                return L.INSTANCE;
            }
        }), new p(null) {
            Object L$0;
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.comment.CommentsViewModel.loadPrevious.4(CommentsViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.loadPrevious.4)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Api ocafeError$Api0 = (Api)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                CommentsViewModel.this.f(ocafeError$Api0);
                return O7.a.boxBoolean(true);
            }
        }), null, 1, null);
    }

    public static void loadPrevious$default(CommentsViewModel commentsViewModel0, U7.a a0, int v, Object object0) {
        if((v & 1) != 0) {
            a0 = null;
        }
        commentsViewModel0.loadPrevious(a0);
    }

    public final void onSearchResult(Comments comments0, boolean z) {
        Integer integer1;
        Integer integer0;
        A.checkNotNullParameter(comments0, "response");
        CafeStateViewModel.launch$default(this, null, new CommentsViewModel.updateLastResponse.1(this, comments0, null), 1, null);
        int v = -1;
        t t0 = this.Q;
        if(z) {
            l0 l00 = new l0(this, comments0, 0);
            List list0 = comments0.getComment();
            if(!list0.isEmpty()) {
                Y9.b b0 = (Y9.b)kotlin.collections.s0.firstOrNull(((List)((Pair)((net.daum.android.cafe.v5.presentation.base.i)t0).getValue()).getFirst()));
                if(b0 == null) {
                    integer0 = null;
                }
                else {
                    Comment comment0 = b0.getComment();
                    integer0 = comment0 == null ? null : comment0.seq;
                }
                int v1 = 0;
                for(Object object0: list0) {
                    if(integer0 != null && ((Comment)object0).seq == ((int)integer0)) {
                        v = v1;
                        break;
                    }
                    ++v1;
                }
                if(v >= 0 && v < list0.size()) {
                    CafeStateViewModel.launch$default(this, null, new CommentsViewModel.addPreviousComments.1(this, list0.subList(0, v), l00, comments0.hasFirstComment(), null), 1, null);
                    return;
                }
                CafeStateViewModel.launch$default(this, null, new CommentsViewModel.setComments.1(comments0.getComment(), this, l00, comments0.hasFirstComment(), comments0.hasLastComment(), null), 1, null);
            }
        }
        else {
            List list1 = comments0.getComment();
            boolean z1 = comments0.hasLastComment();
            l0 l01 = new l0(this, comments0, 1);
            if(!list1.isEmpty()) {
                Y9.b b1 = (Y9.b)kotlin.collections.s0.firstOrNull(((List)((Pair)((net.daum.android.cafe.v5.presentation.base.i)t0).getValue()).getFirst()));
                if(b1 == null) {
                    integer1 = null;
                }
                else {
                    Comment comment1 = b1.getComment();
                    integer1 = comment1 == null ? null : comment1.seq;
                }
                ListIterator listIterator0 = list1.listIterator(list1.size());
                while(listIterator0.hasPrevious()) {
                    if(integer1 != null && ((Comment)listIterator0.previous()).seq == ((int)integer1)) {
                        v = listIterator0.nextIndex();
                        break;
                    }
                    if(false) {
                        break;
                    }
                }
                if(v >= 0 && v < list1.size()) {
                    CafeStateViewModel.launch$default(this, null, new CommentsViewModel.addNextComments.1(this, list1.subList(v + 1, list1.size()), l01, z1, null), 1, null);
                    return;
                }
                CafeStateViewModel.launch$default(this, null, new CommentsViewModel.setComments.1(list1, this, l01, false, z1, null), 1, null);
            }
        }
    }

    public final N0 openArticle() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.openArticle.1(CommentsViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.openArticle.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        Q q0 = new Q(CommentsViewModel.this.getArticleInfo(), CommentsViewModel.this.isModified());
                        this.label = 1;
                        return CommentsViewModel.this.emit(CommentsViewModel.this.getCommentsViewEvent(), q0, this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 openAttachMovie(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        return CafeStateViewModel.launch$default(this, null, new p(comment0, null) {
            final Comment $comment;
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                this.$comment = comment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.openAttachMovie.1(CommentsViewModel.this, this.$comment, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.openAttachMovie.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        Board board0 = CommentsViewModel.access$getBoard(CommentsViewModel.this);
                        net.daum.android.cafe.external.tiara.t.click$default(Section.Companion.getSectionByBoard(board0), Page.comment_view, Layer.comment_image, null, null, null, 56, null);
                        g0 g00 = new g0(this.$comment);
                        this.label = 1;
                        return CommentsViewModel.this.emit(CommentsViewModel.this.getCommentsViewEvent(), g00, this) == object1 ? object1 : L.INSTANCE;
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

    public final void openCommentImageViewer(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        net.daum.android.cafe.external.tiara.t.click$default(Section.Companion.getSectionByBoard((this.J == null ? null : this.J.getBoard())), Page.comment_view, Layer.comment_image, null, null, null, 56, null);
        CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(kotlinx.coroutines.flow.j.onCompletion(this.onStart(this.D.invoke(this.H.getGrpcode(), this.H.getFldid(), this.H.getDataid()), new U7.l(null) {
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.openCommentImageViewer.1(CommentsViewModel.this, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.coroutines.d)object0));
            }

            public final Object invoke(kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.openCommentImageViewer.1)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                CommentsViewModel.access$onLoadStart(CommentsViewModel.this, LoadType.Refresh);
                return L.INSTANCE;
            }
        }), new q(null) {
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((kotlinx.coroutines.flow.i)object0), ((Throwable)object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(kotlinx.coroutines.flow.i i0, Throwable throwable0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.openCommentImageViewer.2(CommentsViewModel.this, d0).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                CommentsViewModel.access$onLoadEnd(CommentsViewModel.this, LoadType.Refresh);
                return L.INSTANCE;
            }
        }), new p(comment0, null) {
            final Comment $comment;
            Object L$0;
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                this.$comment = comment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.comment.CommentsViewModel.openCommentImageViewer.3(CommentsViewModel.this, this.$comment, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Comments)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(Comments comments0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.openCommentImageViewer.3)this.create(comments0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Comments comments0 = (Comments)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                if(comments0.getComment().isEmpty()) {
                    CommentsViewModel.access$showToastCommentImageLoadFailed(CommentsViewModel.this);
                    return L.INSTANCE;
                }
                CommentsViewModel commentsViewModel0 = CommentsViewModel.this;
                ArrayList arrayList0 = new ArrayList();
                for(Object object1: comments0.getComment()) {
                    Board board0 = CommentsViewModel.access$getBoard(commentsViewModel0);
                    if(!((Comment)object1).isBlocked((board0 == null ? false : board0.isAnonymous()))) {
                        arrayList0.add(object1);
                    }
                }
                Article article0 = CommentsViewModel.access$convertArticleFromArticleInfo(CommentsViewModel.this);
                CommentsViewModel.access$showImageComments(CommentsViewModel.this, arrayList0, this.$comment, article0);
                return L.INSTANCE;
            }
        }), new p(null) {
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.openCommentImageViewer.4(CommentsViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.openCommentImageViewer.4)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                CommentsViewModel.access$onCommentImageLoadFail(CommentsViewModel.this);
                return O7.a.boxBoolean(true);
            }
        }), null, 1, null);
    }

    public final N0 openEditForm(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        return CafeStateViewModel.launch$default(this, null, new p(comment0, null) {
            final Comment $comment;
            Object L$0;
            boolean Z$0;
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                this.$comment = comment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.openEditForm.1(CommentsViewModel.this, this.$comment, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.openEditForm.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        Comments comments0 = CommentsViewModel.this.J;
                        if(comments0 == null) {
                            return L.INSTANCE;
                        }
                        if(p0.hasRole(comments0.getBoard().getShrtcmtwPerm(), comments0.getMember().getRolecode())) {
                            String s = N.replace$default(this.$comment.getContent(), "\n", "<br/>", false, 4, null);
                            this.$comment.setContent(s);
                            net.daum.android.cafe.activity.comment.V v0 = new net.daum.android.cafe.activity.comment.V(comments0, this.$comment);
                            this.L$0 = null;
                            this.Z$0 = true;
                            this.label = 1;
                            if(CommentsViewModel.this.emit(CommentsViewModel.this.getCommentsViewEvent(), v0, this) == object1) {
                                return object1;
                            }
                        }
                        else {
                            CommentsViewModel.this.j(Z0.CommentWriteView_toast_no_perm_edit_comment);
                        }
                        return L.INSTANCE;
                    }
                    case 1: {
                        Comments comments1 = (Comments)this.L$0;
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

    public final N0 openProfile(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        return CafeStateViewModel.launch$default(this, null, new p(this, null) {
            final Comment $comment;
            int label;

            {
                this.$comment = comment0;
                CommentsViewModel.this = commentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.openProfile.1(this.$comment, CommentsViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.openProfile.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        if(!p0.isDeletedComment(this.$comment) && !this.$comment.getNickcover() && !z.isEmpty(this.$comment.username) && !z.isEmpty(this.$comment.userid)) {
                            a0 a00 = new a0(this.$comment, CommentsViewModel.this.getArticleInfo());
                            this.label = 1;
                            return CommentsViewModel.this.emit(CommentsViewModel.this.getCommentsViewEvent(), a00, this) == object1 ? object1 : L.INSTANCE;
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
        }, 1, null);
    }

    public final N0 openReplyForm(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        return CafeStateViewModel.launch$default(this, null, new p(comment0, null) {
            final Comment $comment;
            Object L$0;
            boolean Z$0;
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                this.$comment = comment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.openReplyForm.1(CommentsViewModel.this, this.$comment, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.openReplyForm.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        Comments comments0 = CommentsViewModel.this.J;
                        if(comments0 == null) {
                            return L.INSTANCE;
                        }
                        if(p0.hasRole(comments0.getBoard().getShrtcmtwPerm(), comments0.getMember().getRolecode())) {
                            b0 b00 = new b0(comments0, this.$comment);
                            this.L$0 = null;
                            this.Z$0 = true;
                            this.label = 1;
                            if(CommentsViewModel.this.emit(CommentsViewModel.this.getCommentsViewEvent(), b00, this) == object1) {
                                return object1;
                            }
                        }
                        else {
                            CommentsViewModel.this.j(Z0.comments_no_exists_comment);
                        }
                        return L.INSTANCE;
                    }
                    case 1: {
                        Comments comments1 = (Comments)this.L$0;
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

    public final N0 openSpamReport(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        return CafeStateViewModel.launch$default(this, null, new p(comment0, null) {
            final Comment $comment;
            Object L$0;
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                this.$comment = comment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.openSpamReport.1(CommentsViewModel.this, this.$comment, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.openSpamReport.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        SpamReportInfo spamReportInfo0 = new SpamReportInfo(CommentsViewModel.access$requireGrpcode(CommentsViewModel.this), CommentsViewModel.access$requireGrpId(CommentsViewModel.this), CommentsViewModel.this.getArticleInfo().getFldid(), CommentsViewModel.this.getArticleInfo().getDataid());
                        d0 d00 = new d0(this.$comment, spamReportInfo0);
                        this.L$0 = null;
                        this.label = 1;
                        return CommentsViewModel.this.emit(CommentsViewModel.this.getCommentsViewEvent(), d00, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        SpamReportInfo spamReportInfo1 = (SpamReportInfo)this.L$0;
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

    public final N0 openTipOff(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        return CafeStateViewModel.launch$default(this, null, new p(comment0, null) {
            final Comment $comment;
            Object L$0;
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                this.$comment = comment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.openTipOff.1(CommentsViewModel.this, this.$comment, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.openTipOff.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        SpamReportInfo spamReportInfo0 = new SpamReportInfo(CommentsViewModel.access$requireGrpcode(CommentsViewModel.this), CommentsViewModel.access$requireGrpId(CommentsViewModel.this), CommentsViewModel.this.getArticleInfo().getFldid(), CommentsViewModel.this.getArticleInfo().getDataid());
                        net.daum.android.cafe.activity.comment.e0 e00 = new net.daum.android.cafe.activity.comment.e0(this.$comment, spamReportInfo0);
                        this.L$0 = null;
                        this.label = 1;
                        return CommentsViewModel.this.emit(CommentsViewModel.this.getCommentsViewEvent(), e00, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        SpamReportInfo spamReportInfo1 = (SpamReportInfo)this.L$0;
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

    public final N0 openWriteForm() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            Object L$0;
            boolean Z$0;
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.openWriteForm.1(CommentsViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.openWriteForm.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        Comments comments0 = CommentsViewModel.this.J;
                        if(comments0 == null) {
                            return L.INSTANCE;
                        }
                        if(p0.hasRole(comments0.getBoard().getShrtcmtwPerm(), comments0.getMember().getRolecode())) {
                            net.daum.android.cafe.activity.comment.h0 h00 = new net.daum.android.cafe.activity.comment.h0(comments0);
                            this.L$0 = null;
                            this.Z$0 = true;
                            this.label = 1;
                            if(CommentsViewModel.this.emit(CommentsViewModel.this.getCommentsViewEvent(), h00, this) == object1) {
                                return object1;
                            }
                        }
                        else {
                            CommentsViewModel.this.j(Z0.comments_no_exists_comment);
                        }
                        return L.INSTANCE;
                    }
                    case 1: {
                        Comments comments1 = (Comments)this.L$0;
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

    public final void refreshAfterWriteSuccess(int v, CommentInputData commentInputData0, boolean z) {
        A.checkNotNullParameter(commentInputData0, "inputData");
        this.V = true;
        if(z) {
            v = commentInputData0.getSeq();
        }
        if(v <= 0) {
            this.h();
            return;
        }
        if(this.c()) {
            this.d(new net.daum.android.cafe.activity.comment.p0(this, v, 1));
            return;
        }
        this.e(v, false, new q0(this, v, 0));
    }

    public final N0 refreshAll() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.refreshAll.1(CommentsViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.refreshAll.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        LastReadCommentId lastReadCommentId0 = new LastReadCommentId(null, false);
                        this.label = 1;
                        if(CommentsViewModel.this.emit(CommentsViewModel.this.getLastReadCommentId(), lastReadCommentId0, this) == object1) {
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
                CommentsViewModel.this.h();
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final N0 setBottomTabBarToFirstCommentEnabled(boolean z) {
        return CafeStateViewModel.launch$default(this, null, new p(z, null) {
            final boolean $enabled;
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                this.$enabled = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.setBottomTabBarToFirstCommentEnabled.1(CommentsViewModel.this, this.$enabled, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.setBottomTabBarToFirstCommentEnabled.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        id.b b0 = id.b.copy$default(((id.b)((net.daum.android.cafe.v5.presentation.base.i)CommentsViewModel.this.getBottomTabBarState()).getValue()), false, false, this.$enabled, 3, null);
                        this.label = 1;
                        return CommentsViewModel.this.emit(CommentsViewModel.this.getBottomTabBarState(), b0, this) == object1 ? object1 : L.INSTANCE;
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
                CommentsViewModel.this = commentsViewModel0;
                this.$isVisible = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.setBottomTabBarVisible.1(CommentsViewModel.this, this.$isVisible, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.setBottomTabBarVisible.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        id.b b0 = id.b.copy$default(((id.b)((net.daum.android.cafe.v5.presentation.base.i)CommentsViewModel.this.getBottomTabBarState()).getValue()), this.$isVisible, false, false, 6, null);
                        this.label = 1;
                        return CommentsViewModel.this.emit(CommentsViewModel.this.getBottomTabBarState(), b0, this) == object1 ? object1 : L.INSTANCE;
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

    public final void setModified(boolean z) {
        this.V = z;
    }

    public final N0 showMenu(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        return CafeStateViewModel.launch$default(this, null, new p(comment0, null) {
            final Comment $comment;
            Object L$0;
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                this.$comment = comment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.showMenu.1(CommentsViewModel.this, this.$comment, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.showMenu.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        Comments comments0 = CommentsViewModel.this.J;
                        if(comments0 == null) {
                            return L.INSTANCE;
                        }
                        Board board0 = comments0.getBoard();
                        A.checkNotNullExpressionValue(board0, "getBoard(...)");
                        Member member0 = comments0.getMember();
                        A.checkNotNullExpressionValue(member0, "getMember(...)");
                        CommentMenuOpenType commentMenuOpenType0 = CommentsViewModel.access$getOpenType(CommentsViewModel.this, CommentsViewModel.this.getArticleInfo().getMode());
                        Z z0 = new Z(comments0.article, board0, member0, this.$comment, commentMenuOpenType0);
                        this.L$0 = null;
                        this.label = 1;
                        return CommentsViewModel.this.emit(CommentsViewModel.this.getCommentsViewEvent(), z0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        Comments comments1 = (Comments)this.L$0;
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

    public final N0 showOrHideGoToLastReadComment(boolean z) {
        return CafeStateViewModel.launch$default(this, null, new p(z, null) {
            final boolean $show;
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                this.$show = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.showOrHideGoToLastReadComment.1(CommentsViewModel.this, this.$show, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.showOrHideGoToLastReadComment.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return CommentsViewModel.this.emit(CommentsViewModel.this.getShowGoToLastReadComment(), O7.a.boxBoolean(this.$show), this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 spam(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        return CafeStateViewModel.launch$default(this, null, new p(comment0, null) {
            final Comment $comment;
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                this.$comment = comment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.spam.1(CommentsViewModel.this, this.$comment, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.spam.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.activity.comment.c0 c00 = new net.daum.android.cafe.activity.comment.c0(this.$comment, CommentsViewModel.this.getArticleInfo());
                        this.label = 1;
                        return CommentsViewModel.this.emit(CommentsViewModel.this.getCommentsViewEvent(), c00, this) == object1 ? object1 : L.INSTANCE;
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

    public final void submitBlock(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        CafeInfo cafeInfo0 = this.J == null ? null : this.J.getCafeInfo();
        if(cafeInfo0 == null) {
            return;
        }
        String s = cafeInfo0.getGrpid();
        A.checkNotNullExpressionValue(s, "getGrpid(...)");
        int v = Integer.parseInt(this.H.getDataid());
        AddBlockRequestFromComment addBlockRequestFromComment0 = new AddBlockRequestFromComment(s, this.H.getFldid(), v, comment0.seq);
        n0 n00 = new n0(this, comment0, 1);
        o0 o00 = new o0(this, 1);
        this.G.addFromComment(addBlockRequestFromComment0, n00, o00);
    }

    public final N0 submitDelete(WriteCommentEntity writeCommentEntity0) {
        A.checkNotNullParameter(writeCommentEntity0, "entity");
        return CafeStateViewModel.launch$default(this, null, new p(this, null) {
            final WriteCommentEntity $entity;
            int label;

            {
                this.$entity = writeCommentEntity0;
                CommentsViewModel.this = commentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.submitDelete.1(this.$entity, CommentsViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.submitDelete.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                int v = this.$entity.getSeq();
                if(v <= 0) {
                    return L.INSTANCE;
                }
                Hc.a a0 = CommentsViewModel.this.s;
                String s = this.$entity.getGrpcode();
                A.checkNotNullExpressionValue(s, "getGrpcode(...)");
                String s1 = this.$entity.getFldid();
                A.checkNotNullExpressionValue(s1, "getFldid(...)");
                String s2 = this.$entity.getDataid();
                A.checkNotNullExpressionValue(s2, "getDataid(...)");
                kotlinx.coroutines.flow.h h0 = a0.invoke(s, s1, s2, String.valueOf(v));
                net.daum.android.cafe.activity.comment.CommentsViewModel.submitDelete.1.1 commentsViewModel$submitDelete$1$10 = new p(v, null) {
                    final int $seq;
                    int label;

                    {
                        CommentsViewModel.this = commentsViewModel0;
                        this.$seq = v;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new net.daum.android.cafe.activity.comment.CommentsViewModel.submitDelete.1.1(CommentsViewModel.this, this.$seq, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((L)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(L l0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.activity.comment.CommentsViewModel.submitDelete.1.1)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        kotlin.r.throwOnFailure(object0);
                        CommentsViewModel.access$onSuccessDeleteComment(CommentsViewModel.this, this.$seq);
                        return L.INSTANCE;
                    }
                };
                kotlinx.coroutines.flow.h h1 = CommentsViewModel.this.onSuccess(h0, commentsViewModel$submitDelete$1$10);
                net.daum.android.cafe.activity.comment.CommentsViewModel.submitDelete.1.2 commentsViewModel$submitDelete$1$20 = new p(null) {
                    Object L$0;
                    int label;

                    {
                        CommentsViewModel.this = commentsViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.comment.CommentsViewModel.submitDelete.1.2(CommentsViewModel.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.activity.comment.CommentsViewModel.submitDelete.1.2)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Api ocafeError$Api0 = (Api)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        kotlin.r.throwOnFailure(object0);
                        Throwable throwable0 = ocafeError$Api0.getCause();
                        if(throwable0 != null) {
                            CommentsViewModel.access$onSubmitFail(CommentsViewModel.this, throwable0);
                        }
                        return O7.a.boxBoolean(true);
                    }
                };
                kotlinx.coroutines.flow.h h2 = CommentsViewModel.this.onError(h1, commentsViewModel$submitDelete$1$20);
                CafeStateViewModel.launchInScopeWithState$default(CommentsViewModel.this, h2, null, 1, null);
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final void submitSpam(String s, String s1, String s2, int v) {
        A.checkNotNullParameter(s, "grpcode");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "dataid");
        CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(this.t.invoke(s, s1, s2, String.valueOf(v)), new p(v, null) {
            final int $commentId;
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                this.$commentId = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.submitSpam.1(CommentsViewModel.this, this.$commentId, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((L)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(L l0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.submitSpam.1)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                CommentsViewModel.this.j(Z0.comment_spam_process_success);
                CommentsViewModel.access$onSuccessDeleteComment(CommentsViewModel.this, this.$commentId);
                return L.INSTANCE;
            }
        }), new p(null) {
            Object L$0;
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.comment.CommentsViewModel.submitSpam.2(CommentsViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.submitSpam.2)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Api ocafeError$Api0 = (Api)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                Throwable throwable0 = ocafeError$Api0.getCause();
                if(throwable0 != null) {
                    CommentsViewModel.access$onSpamSubmitFail(CommentsViewModel.this, throwable0);
                }
                return O7.a.boxBoolean(true);
            }
        }), null, 1, null);
    }

    public final void submitUnblock(Comment comment0) {
        String s1;
        A.checkNotNullParameter(comment0, "comment");
        CafeInfo cafeInfo0 = this.J == null ? null : this.J.getCafeInfo();
        if(cafeInfo0 == null) {
            return;
        }
        String s = cafeInfo0.getGrpid();
        A.checkNotNullExpressionValue(s, "getGrpid(...)");
        Block block0 = comment0.getBlock();
        if(block0 == null) {
            s1 = "";
        }
        else {
            s1 = block0.getBlockId();
            if(s1 == null) {
                s1 = "";
            }
        }
        n0 n00 = new n0(this, comment0, 0);
        o0 o00 = new o0(this, 0);
        this.G.remove(s, s1, n00, o00);
    }

    public final void toFirstComment() {
        boolean z = this.c();
        Y9.b b0 = (Y9.b)kotlin.collections.s0.firstOrNull(((List)((Pair)((net.daum.android.cafe.v5.presentation.base.i)this.Q).getValue()).getFirst()));
        if(!z) {
            if(b0 != null && b0.isFirst()) {
                this.i(0, false);
                return;
            }
        }
        else if(b0 != null) {
            this.i(0, false);
            return;
        }
        if(z) {
            this.d(new net.daum.android.cafe.activity.comment.r0(this, 2));
            return;
        }
        net.daum.android.cafe.activity.comment.r0 r00 = new net.daum.android.cafe.activity.comment.r0(this, 3);
        if(!((Boolean)((net.daum.android.cafe.v5.presentation.base.i)this.M).getValue()).booleanValue()) {
            CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(kotlinx.coroutines.flow.j.onCompletion(this.onStart(this.y.invoke(this.H.getGrpcode(), this.H.getFldid(), this.H.getDataid()), new CommentsViewModel.loadFirst.1(this, null)), new CommentsViewModel.loadFirst.2(this, null)), new CommentsViewModel.loadFirst.3(this, r00, null)), new CommentsViewModel.loadFirst.4(this, null)), null, 1, null);
        }
    }

    public final void toTargetIdWithComments(int v, Comments comments0) {
        A.checkNotNullParameter(comments0, "response");
        q0 q00 = new q0(this, v, 1);
        this.g(comments0, true);
        CafeStateViewModel.launch$default(this, null, new CommentsViewModel.setComments.1(comments0.getComment(), this, new l0(q00, comments0, 2), comments0.hasFirstComment(), comments0.hasLastComment(), null), 1, null);
    }

    public final void toggleInterested() {
        boolean z = ((Boolean)((net.daum.android.cafe.v5.presentation.base.i)this.K).getValue()).booleanValue();
        CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(this.v.invoke(this.H.getGrpcode(), this.H.getFldid(), this.H.getDataid(), !z), new p(!z, null) {
            final boolean $newInterestedValue;
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                this.$newInterestedValue = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.toggleInterested.1(CommentsViewModel.this, this.$newInterestedValue, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((L)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(L l0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.toggleInterested.1)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                CommentsViewModel.this.setModified(true);
                CommentsViewModel.access$onToggledInterested(CommentsViewModel.this, this.$newInterestedValue);
                return L.INSTANCE;
            }
        }), new p(null) {
            Object L$0;
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.comment.CommentsViewModel.toggleInterested.2(CommentsViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.toggleInterested.2)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Api ocafeError$Api0 = (Api)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                Throwable throwable0 = ocafeError$Api0.getCause();
                if(throwable0 instanceof NestedCafeException) {
                    String s = ((NestedCafeException)throwable0).getNestException().getResultMessage();
                    A.checkNotNullExpressionValue(s, "getResultMessage(...)");
                    CommentsViewModel.access$showToast(CommentsViewModel.this, s);
                    return O7.a.boxBoolean(true);
                }
                CommentsViewModel.this.j(Z0.InterestArticleSettingFragment_failed_to_set_interest_article);
                return O7.a.boxBoolean(true);
            }
        }), null, 1, null);
    }

    public final N0 unblock(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        return CafeStateViewModel.launch$default(this, null, new p(comment0, null) {
            final Comment $comment;
            int label;

            {
                CommentsViewModel.this = commentsViewModel0;
                this.$comment = comment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.comment.CommentsViewModel.unblock.1(CommentsViewModel.this, this.$comment, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.comment.CommentsViewModel.unblock.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        f0 f00 = new f0(this.$comment);
                        this.label = 1;
                        return CommentsViewModel.this.emit(CommentsViewModel.this.getCommentsViewEvent(), f00, this) == object1 ? object1 : L.INSTANCE;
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
}

