package net.daum.android.cafe.activity.comment;

import Ib.Z;
import Q9.v;
import Q9.y;
import R9.d;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.activity.G;
import androidx.activity.result.f;
import androidx.fragment.app.O;
import androidx.recyclerview.widget.C1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.Y0;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.s;
import io.reactivex.disposables.b;
import j.p;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.reflect.z;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.a;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.comment.menu.CommentMenu;
import net.daum.android.cafe.activity.comment.menu.CommentMenuOpenType;
import net.daum.android.cafe.activity.image.ImageViewerActivity.Mode;
import net.daum.android.cafe.activity.image.ImageViewerActivity;
import net.daum.android.cafe.activity.image.g;
import net.daum.android.cafe.activity.join.JoinActivity;
import net.daum.android.cafe.activity.profile.ProfileActivity;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.N;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.ArticleInfo;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.Comments;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.SpamReportInfo;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import sc.c;

@Metadata(d1 = {"\u0000\u00DB\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002*\u0001?\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00A2\u0006\u0004\b\u0003\u0010\u0004J$\u0010Z\u001A\u00020[2\u0006\u0010\\\u001A\u00020]2\b\u0010^\u001A\u0004\u0018\u00010_2\b\u0010`\u001A\u0004\u0018\u00010aH\u0016J\u001A\u0010b\u001A\u00020c2\u0006\u0010d\u001A\u00020[2\b\u0010`\u001A\u0004\u0018\u00010aH\u0016J\b\u0010e\u001A\u00020cH\u0016J\b\u0010f\u001A\u00020cH\u0016J\u0010\u0010g\u001A\u00020c2\u0006\u0010h\u001A\u00020iH\u0002J\u0010\u0010j\u001A\u00020c2\u0006\u0010k\u001A\u00020iH\u0002J\b\u0010l\u001A\u00020cH\u0002J\b\u0010m\u001A\u00020cH\u0002J\b\u0010n\u001A\u00020cH\u0002J\u0012\u0010o\u001A\u00020c2\b\u0010p\u001A\u0004\u0018\u00010qH\u0002J\u0010\u0010r\u001A\u00020c2\u0006\u0010s\u001A\u00020DH\u0002J\u0010\u0010t\u001A\u00020c2\u0006\u0010u\u001A\u00020FH\u0002J\u0010\u0010v\u001A\u00020c2\u0006\u0010w\u001A\u00020FH\u0002J\u0010\u0010x\u001A\u00020c2\u0006\u0010y\u001A\u00020FH\u0002J\u0010\u0010z\u001A\u00020c2\u0006\u0010{\u001A\u00020FH\u0002J\u0010\u0010|\u001A\u00020c2\u0006\u0010{\u001A\u00020FH\u0002J\u0010\u0010}\u001A\u00020c2\u0006\u0010{\u001A\u00020FH\u0002J5\u0010~\u001A\u00020c2\u000E\u0010\u007F\u001A\n\u0012\u0005\u0012\u00030\u0081\u00010\u0080\u00012\u0007\u0010\u0082\u0001\u001A\u00020F2\u0012\b\u0002\u0010\u0083\u0001\u001A\u000B\u0012\u0004\u0012\u00020c\u0018\u00010\u0084\u0001H\u0002J\t\u0010\u0085\u0001\u001A\u00020cH\u0002J\u001B\u0010\u0086\u0001\u001A\u00020c2\u0007\u0010\u0087\u0001\u001A\u00020D2\u0007\u0010\u0088\u0001\u001A\u00020FH\u0002J\t\u0010\u0089\u0001\u001A\u00020cH\u0002J\u001B\u0010\u008A\u0001\u001A\u00020c2\u0007\u0010\u008B\u0001\u001A\u00020D2\u0007\u0010\u008C\u0001\u001A\u00020FH\u0002J\t\u0010\u008D\u0001\u001A\u00020cH\u0002J\u0013\u0010\u008E\u0001\u001A\u00020c2\b\u0010\u008F\u0001\u001A\u00030\u0090\u0001H\u0002J\u001C\u0010\u0091\u0001\u001A\u00020c2\b\u0010\u0092\u0001\u001A\u00030\u0093\u00012\u0007\u0010\u0094\u0001\u001A\u00020FH\u0002J\u001D\u0010\u0095\u0001\u001A\u00020c2\b\u0010\u0096\u0001\u001A\u00030\u0097\u00012\b\u0010\u0092\u0001\u001A\u00030\u0093\u0001H\u0002J\u0013\u0010\u0098\u0001\u001A\u00020c2\b\u0010\u0096\u0001\u001A\u00030\u0097\u0001H\u0002J.\u0010\u0099\u0001\u001A\u00020c2\u000F\u0010\u009A\u0001\u001A\n\u0012\u0005\u0012\u00030\u0097\u00010\u0080\u00012\b\u0010\u009B\u0001\u001A\u00030\u0097\u00012\b\u0010\u0092\u0001\u001A\u00030\u009C\u0001H\u0002J)\u0010\u009D\u0001\u001A\u0005\u0018\u00010\u0097\u00012\u0011\u0010\u009A\u0001\u001A\f\u0012\u0005\u0012\u00030\u0097\u0001\u0018\u00010\u0080\u00012\b\u0010\u009B\u0001\u001A\u00030\u0097\u0001H\u0002J\u001D\u0010\u009E\u0001\u001A\u00020c2\b\u0010\u0096\u0001\u001A\u00030\u0097\u00012\b\u0010\u009F\u0001\u001A\u00030\u00A0\u0001H\u0002J\u001D\u0010\u00A1\u0001\u001A\u00020c2\b\u0010\u0096\u0001\u001A\u00030\u0097\u00012\b\u0010\u009F\u0001\u001A\u00030\u00A0\u0001H\u0002J9\u0010\u00A2\u0001\u001A\u00020c2\b\u0010\u0096\u0001\u001A\u00030\u0097\u00012\b\u0010\u0092\u0001\u001A\u00030\u009C\u00012\u0006\u0010p\u001A\u00020q2\b\u0010\u00A3\u0001\u001A\u00030\u00A4\u00012\b\u0010\u00A5\u0001\u001A\u00030\u00A6\u0001H\u0002J\u0013\u0010\u00A7\u0001\u001A\u00020c2\b\u0010\u009A\u0001\u001A\u00030\u00A8\u0001H\u0002J\u001D\u0010\u00A9\u0001\u001A\u00020c2\b\u0010\u009A\u0001\u001A\u00030\u00A8\u00012\b\u0010\u0096\u0001\u001A\u00030\u0097\u0001H\u0002J\u001D\u0010\u00AA\u0001\u001A\u00020c2\b\u0010\u009A\u0001\u001A\u00030\u00A8\u00012\b\u0010\u0096\u0001\u001A\u00030\u0097\u0001H\u0002J\u001C\u0010\u00A7\u0001\u001A\u00020c2\b\u0010\u00AB\u0001\u001A\u00030\u00AC\u00012\u0007\u0010\u00AD\u0001\u001A\u00020DH\u0002J\u0013\u0010\u00AE\u0001\u001A\u00020c2\b\u0010\u00AB\u0001\u001A\u00030\u00AC\u0001H\u0002J\t\u0010\u00AF\u0001\u001A\u00020cH\u0002J\u001D\u0010\u00B0\u0001\u001A\u00020c2\b\u0010\u0096\u0001\u001A\u00030\u0097\u00012\b\u0010\u0092\u0001\u001A\u00030\u0093\u0001H\u0002J\u0013\u0010\u00B1\u0001\u001A\u00020c2\b\u0010\u0096\u0001\u001A\u00030\u0097\u0001H\u0002J\u0013\u0010\u00B2\u0001\u001A\u00020c2\b\u0010\u0096\u0001\u001A\u00030\u0097\u0001H\u0002J\u0012\u0010\u00B3\u0001\u001A\u00020c2\u0007\u0010\u00B4\u0001\u001A\u00020DH\u0002J\t\u0010\u00B5\u0001\u001A\u00020cH\u0002J\u001C\u0010\u00B6\u0001\u001A\u00020c2\b\u0010\u0092\u0001\u001A\u00030\u0093\u00012\u0007\u0010\u0094\u0001\u001A\u00020FH\u0002J\t\u0010\u00B7\u0001\u001A\u00020FH\u0002J\u001D\u0010\u00B8\u0001\u001A\u00020c2\u0007\u0010\u00B9\u0001\u001A\u00020D2\t\u0010\u00BA\u0001\u001A\u0004\u0018\u00010\u0019H\u0002J\u0013\u0010\u00BB\u0001\u001A\u00020c2\b\u0010p\u001A\u0004\u0018\u00010qH\u0002J\u0013\u0010\u00BC\u0001\u001A\u00020c2\b\u0010\u00AB\u0001\u001A\u00030\u00BD\u0001H\u0002J\u001D\u0010\u00BE\u0001\u001A\u00020c2\b\u0010\u00BF\u0001\u001A\u00030\u00C0\u00012\b\u0010\u0096\u0001\u001A\u00030\u0097\u0001H\u0002J\u001D\u0010\u00C1\u0001\u001A\u00020c2\b\u0010\u0096\u0001\u001A\u00030\u0097\u00012\b\u0010\u0092\u0001\u001A\u00030\u0093\u0001H\u0002J\t\u0010\u00C2\u0001\u001A\u00020cH\u0002J$\u0010\u00C3\u0001\u001A\u00020c2\u0007\u0010\u00C4\u0001\u001A\u00020D2\u0007\u0010\u00C5\u0001\u001A\u00020F2\u0007\u0010\u00C6\u0001\u001A\u00020FH\u0002J-\u0010\u00C3\u0001\u001A\u00020c2\u0007\u0010\u00C4\u0001\u001A\u00020D2\u0007\u0010\u00C5\u0001\u001A\u00020F2\u0007\u0010\u00C6\u0001\u001A\u00020F2\u0007\u0010\u00C7\u0001\u001A\u00020FH\u0002J\u0012\u0010\u00C8\u0001\u001A\u00020D2\u0007\u0010\u00C4\u0001\u001A\u00020DH\u0002J$\u0010\u00C9\u0001\u001A\u00020c2\u0007\u0010\u00C4\u0001\u001A\u00020D2\u0007\u0010\u00C5\u0001\u001A\u00020F2\u0007\u0010\u00C6\u0001\u001A\u00020FH\u0002J\u001B\u0010\u00CA\u0001\u001A\u00020c2\u0007\u0010\u00C4\u0001\u001A\u00020D2\u0007\u0010\u00C6\u0001\u001A\u00020FH\u0002J\u0013\u0010\u00CB\u0001\u001A\u00020c2\b\u0010\u0096\u0001\u001A\u00030\u0097\u0001H\u0002J\t\u0010\u00CC\u0001\u001A\u00020cH\u0002J\u0012\u0010\u00CD\u0001\u001A\u00020F2\u0007\u0010\u00CE\u0001\u001A\u00020DH\u0002J\u0012\u0010\u00CF\u0001\u001A\u00020c2\u0007\u0010\u00D0\u0001\u001A\u00020FH\u0002J\u0011\u0010\u00D1\u0001\u001A\u00020c2\u0006\u0010{\u001A\u00020FH\u0002J\t\u0010\u00D2\u0001\u001A\u00020cH\u0016J\u0013\u0010\u00D3\u0001\u001A\u00020c2\b\u0010\u00D4\u0001\u001A\u00030\u00D5\u0001H\u0016R\u001E\u0010\u0005\u001A\u00020\u00068\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001E\u0010\u000B\u001A\u00020\f8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u001E\u0010\u0011\u001A\u00020\u00128\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001C\u0010\u0017\u001A\u0010\u0012\f\u0012\n \u001A*\u0004\u0018\u00010\u00190\u00190\u0018X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001C\u0010\u001B\u001A\u0010\u0012\f\u0012\n \u001A*\u0004\u0018\u00010\u00190\u00190\u0018X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001C\u001A\u00020\u001DX\u0082.\u00A2\u0006\u0002\n\u0000R\u001B\u0010\u001E\u001A\u00020\u001F8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\"\u0010#\u001A\u0004\b \u0010!R\u000E\u0010$\u001A\u00020%X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010&\u001A\u00020\'X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010(\u001A\u00020\'X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010)\u001A\u00020*X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001B\u0010+\u001A\u00020,8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b/\u00100\u001A\u0004\b-\u0010.R\u000E\u00101\u001A\u000202X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001B\u00103\u001A\u0002048BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b7\u00100\u001A\u0004\b5\u00106R\u0014\u00108\u001A\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001B\u00109\u001A\u00020:8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b=\u00100\u001A\u0004\b;\u0010<R\u0010\u0010>\u001A\u00020?X\u0082\u0004\u00A2\u0006\u0004\n\u0002\u0010@R\u0010\u0010A\u001A\u0004\u0018\u00010BX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010C\u001A\u00020DX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010E\u001A\u00020FX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010G\u001A\u00020HX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010I\u001A\u00020J8TX\u0094\u0004\u00A2\u0006\u0006\u001A\u0004\bK\u0010LR\u000E\u0010M\u001A\u00020NX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010O\u001A\u00020PX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0014\u0010Q\u001A\u00020RX\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\bS\u0010TR\u001B\u0010U\u001A\u00020V8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\bY\u00100\u001A\u0004\bW\u0010X\u00A8\u0006\u00D6\u0001\u00B2\u0006\f\u0010\u00D7\u0001\u001A\u00030\u00D8\u0001X\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/activity/comment/CommentsFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "Lnet/daum/android/cafe/ApplicationStopCallback;", "<init>", "()V", "commentsReadUpToHereButtonHelper", "Lnet/daum/android/cafe/activity/comment/readuptohere/CommentsReadUpToHereButtonHelper;", "getCommentsReadUpToHereButtonHelper", "()Lnet/daum/android/cafe/activity/comment/readuptohere/CommentsReadUpToHereButtonHelper;", "setCommentsReadUpToHereButtonHelper", "(Lnet/daum/android/cafe/activity/comment/readuptohere/CommentsReadUpToHereButtonHelper;)V", "commentsDividerHelper", "Lnet/daum/android/cafe/activity/comment/readuptohere/CommentsDividerHelper;", "getCommentsDividerHelper", "()Lnet/daum/android/cafe/activity/comment/readuptohere/CommentsDividerHelper;", "setCommentsDividerHelper", "(Lnet/daum/android/cafe/activity/comment/readuptohere/CommentsDividerHelper;)V", "mainTabBarController", "Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "getMainTabBarController", "()Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "setMainTabBarController", "(Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;)V", "commentImageResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "joinResultLauncher", "binding", "Lnet/daum/android/cafe/databinding/FragmentCommentsBinding;", "activityViewModel", "Lnet/daum/android/cafe/activity/comment/CommentsViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/comment/CommentsViewModel;", "activityViewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "commentsAdapter", "Lnet/daum/android/cafe/activity/comment/adapter/CommentsAdapter;", "loadPreviousAdapter", "Lnet/daum/android/cafe/activity/comment/adapter/CommentsLoadMoreAdapter;", "loadNextAdapter", "concatAdapter", "Landroidx/recyclerview/widget/ConcatAdapter;", "dividerItemDecoration", "Lnet/daum/android/cafe/widget/recycler/ItemDecoration/CommentsDividerItemDecoration;", "getDividerItemDecoration", "()Lnet/daum/android/cafe/widget/recycler/ItemDecoration/CommentsDividerItemDecoration;", "dividerItemDecoration$delegate", "Lkotlin/Lazy;", "commentFindPresenterListener", "Lnet/daum/android/cafe/activity/comment/commentfind/CommentFindPresenterListener;", "commentWriter", "Lnet/daum/android/cafe/widget/commentwriter/CommentWriterController;", "getCommentWriter", "()Lnet/daum/android/cafe/widget/commentwriter/CommentWriterController;", "commentWriter$delegate", "pickPhotoResultLauncher", "commentsLoader", "Lnet/daum/android/cafe/activity/comment/CommentsLoader;", "getCommentsLoader", "()Lnet/daum/android/cafe/activity/comment/CommentsLoader;", "commentsLoader$delegate", "showLastReadCommentListener", "net/daum/android/cafe/activity/comment/CommentsFragment$showLastReadCommentListener$1", "Lnet/daum/android/cafe/activity/comment/CommentsFragment$showLastReadCommentListener$1;", "windowFocusSubscription", "Lio/reactivex/disposables/Disposable;", "writeTargetCommentId", "", "highlightWriteTargetComment", "", "section", "Lnet/daum/android/cafe/external/tiara/Section;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "navigationTitleClickListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "navigationMenuClickListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "commentFindPresenter", "Lnet/daum/android/cafe/activity/comment/commentfind/CommentFindPresenter;", "getCommentFindPresenter", "()Lnet/daum/android/cafe/activity/comment/commentfind/CommentFindPresenter;", "commentFindPresenter$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onPause", "onDestroy", "startJoinActivity", "grpCode", "", "copyText", "content", "foldKeyboard", "initView", "observeViewModel", "setTiaraSection", "board", "Lnet/daum/android/cafe/model/Board;", "setTitleWithCommentCount", "commentCount", "setInterestedIcon", "interested", "setInterestedVisible", "visible", "setSearchButtonEnable", "enable", "showOrHidePreviousLoading", "show", "showOrHideNextLoading", "showOrHideRefreshIndicator", "showComments", "commentListItems", "", "Lnet/daum/android/cafe/activity/comment/model/CommentListItem;", "isInitialized", "doOnSubmit", "Lkotlin/Function0;", "hideEmpty", "showCommentToTop", "itemIndex", "highlight", "scrollImmediateToItemBottom", "showCommentInViewport", "commentId", "immediate", "showEmpty", "showError", "code", "Lnet/daum/android/cafe/exception/ExceptionCode;", "showArticle", "article", "Lnet/daum/android/cafe/model/ArticleInfo;", "modified", "showProfile", "comment", "Lnet/daum/android/cafe/model/Comment;", "showVideo", "showImageComments", "comments", "selectedComment", "Lnet/daum/android/cafe/model/Article;", "getCommentExistsInList", "showSpamReport", "spamReportInfo", "Lnet/daum/android/cafe/model/SpamReportInfo;", "showTipOff", "showMenu", "member", "Lnet/daum/android/cafe/model/Member;", "openType", "Lnet/daum/android/cafe/activity/comment/menu/CommentMenuOpenType;", "showWriteForm", "Lnet/daum/android/cafe/model/Comments;", "showReplyForm", "showEditForm", "action", "Ljava/lang/Runnable;", "targetCommentId", "showCommentWriter", "hideCommentWriter", "showDeleteDialog", "showBlockDialog", "showUnblockDialog", "showErrorDialog", "message", "goBack", "setResult", "onBack", "onCommentImageResult", "resultCode", "data", "setViewTypeMemo", "onTabAction", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/composable/CommentsTabAction;", "onCommentMenuItemClick", "menu", "Lnet/daum/android/cafe/activity/comment/menu/CommentMenu;", "showSpamDialog", "showWriteTargetCommentInViewPort", "scrollToPosition", "position", "snapToEnd", "highlightAfterScroll", "smooth", "offsetFromVisibleItemRange", "scrollToPositionSmoothly", "scrollToPositionImmediately", "unblock", "checkShowOrHideGoToLastCommentBtn", "checkDrawLineDivider", "commentAdapterPosition", "setFindMode", "find", "showOrHideGoToLastReadComment", "onApplicationStop", "usageView", "duration", "", "app_prodRelease", "state", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/composable/CommentsBottomTabBarState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CommentsFragment extends z0 implements a {
    public static final int $stable;
    public final l A;
    public final f B;
    public final l C;
    public final C D;
    public b E;
    public int F;
    public boolean G;
    public Section H;
    public final j I;
    public final n J;
    public final A K;
    public final l L;
    public static final z[] M;
    public Z9.a commentsDividerHelper;
    public Z9.b commentsReadUpToHereButtonHelper;
    public MainTabBarController mainTabBarController;
    public final f q;
    public final f r;
    public Z s;
    public final CommentsFragment.special..inlined.cafeActivityViewModels.default.1 t;
    public final v u;
    public final y v;
    public final y w;
    public final s x;
    public final l y;
    public final net.daum.android.cafe.activity.comment.y z;

    static {
        CommentsFragment.M = new z[]{com.google.common.base.z.t(CommentsFragment.class, "activityViewModel", "getActivityViewModel()Lnet/daum/android/cafe/activity/comment/CommentsViewModel;", 0)};
        CommentsFragment.$stable = 8;
    }

    public CommentsFragment() {
        super();
        f f0 = this.registerForActivityResult(new p(), new j(this, 1));
        kotlin.jvm.internal.A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        this.q = f0;
        f f1 = this.registerForActivityResult(new p(), new j(this, 2));
        kotlin.jvm.internal.A.checkNotNullExpressionValue(f1, "registerForActivityResult(...)");
        this.r = f1;
        this.t = new CommentsFragment.special..inlined.cafeActivityViewModels.default.1(new Ref.ObjectRef(), this, null, null);
        v v0 = new v(new U7.l() {
            {
                super(1, object0, CommentsFragment.class, "unblock", "unblock(Lnet/daum/android/cafe/model/Comment;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Comment)object0));
                return L.INSTANCE;
            }

            public final void invoke(Comment comment0) {
                kotlin.jvm.internal.A.checkNotNullParameter(comment0, "p0");
                CommentsFragment.access$unblock(((CommentsFragment)this.receiver), comment0);
            }
        }, new net.daum.android.cafe.activity.comment.z(this));
        this.u = v0;
        y y0 = new y();
        this.v = y0;
        y y1 = new y();
        this.w = y1;
        this.x = new s(new Q0[]{y0, v0, y1});
        this.y = kotlin.n.lazy(new m(this, 0));
        this.z = new net.daum.android.cafe.activity.comment.y(this);
        this.A = kotlin.n.lazy(new m(this, 1));
        this.B = N.pickPhotoResultLauncher$default(this, new net.daum.android.cafe.activity.comment.f(this, 1), new m(this, 2), null, 4, null);
        this.C = kotlin.n.lazy(new m(this, 3));
        this.D = new C(this);
        this.H = Section.general;
        this.I = new j(this, 3);
        this.J = new n(this);
        this.K = new A(this);
        this.L = kotlin.n.lazy(new m(this, 4));
    }

    public static final void access$checkShowOrHideGoToLastCommentBtn(CommentsFragment commentsFragment0) {
        commentsFragment0.m();
    }

    public static final void access$finish(CommentsFragment commentsFragment0) {
        commentsFragment0.f();
    }

    public static final void access$foldKeyboard(CommentsFragment commentsFragment0) {
        Z z0 = commentsFragment0.s;
        Z z1 = null;
        if(z0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        if(z0.writerView.isShowing()) {
            Z z2 = commentsFragment0.s;
            if(z2 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                z1 = z2;
            }
            z1.writerView.fold();
            return;
        }
        Z z3 = commentsFragment0.s;
        if(z3 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z3 = null;
        }
        if(z3.commentFindView.isShowing()) {
            Z z4 = commentsFragment0.s;
            if(z4 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                z1 = z4;
            }
            z1.commentFindView.foldKeyboard();
        }
    }

    public static final void access$hideCommentWriter(CommentsFragment commentsFragment0) {
        commentsFragment0.p();
    }

    public static final boolean access$onBack(CommentsFragment commentsFragment0) {
        if(commentsFragment0.o().ifShowingThenHide()) {
            commentsFragment0.F = 0;
            commentsFragment0.n().setBottomTabBarVisible(true);
            return true;
        }
        Z z0 = commentsFragment0.s;
        if(z0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        if(z0.commentFindView.isShowing()) {
            commentsFragment0.s(false);
            return true;
        }
        ArticleInfo articleInfo0 = commentsFragment0.n().getArticleInfo();
        boolean z1 = commentsFragment0.n().isModified();
        Intent intent0 = new Intent();
        intent0.putExtra("refresh_status", z1);
        intent0.putExtra("refresh_dataid", articleInfo0.getDataid());
        intent0.putExtra("refresh_fldid", articleInfo0.getFldid());
        O o0 = commentsFragment0.getActivity();
        if(o0 != null) {
            o0.setResult(-1, intent0);
        }
        return false;
    }

    public static final void access$scrollImmediateToItemBottom(CommentsFragment commentsFragment0) {
        int v = commentsFragment0.x.getItemCount();
        Z z0 = commentsFragment0.s;
        Z z1 = null;
        if(z0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        z0.recyclerView.scrollToPosition(v - 1);
        Z z2 = commentsFragment0.s;
        if(z2 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            z1 = z2;
        }
        r r0 = new r(commentsFragment0, v - 1);
        z1.recyclerView.post(r0);
    }

    public static final void access$setInterestedIcon(CommentsFragment commentsFragment0, boolean z) {
        Z z1 = commentsFragment0.s;
        if(z1 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z1 = null;
        }
        TextView textView0 = z1.naviBar.getTitleTextView();
        if(textView0 != null) {
            textView0.setSelected(z);
        }
    }

    public static final void access$setTiaraSection(CommentsFragment commentsFragment0, Board board0) {
        commentsFragment0.getClass();
        commentsFragment0.H = Section.Companion.getSectionByBoard(board0);
        Z z0 = commentsFragment0.s;
        if(z0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        z0.commentFindView.setTiaraSection(commentsFragment0.H);
    }

    public static final void access$setTitleWithCommentCount(CommentsFragment commentsFragment0, int v) {
        Z z0 = commentsFragment0.s;
        if(z0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        z0.naviBar.setTitleWithCount(Z0.comments, v);
    }

    public static final void access$setViewTypeMemo(CommentsFragment commentsFragment0, Board board0) {
        commentsFragment0.o().setBoardType(board0);
        Z z0 = commentsFragment0.s;
        Z z1 = null;
        if(z0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        z0.writerView.setBoard(board0);
        if(board0 != null && board0.isMemoBoard()) {
            Z z2 = commentsFragment0.s;
            if(z2 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                z1 = z2;
            }
            View view0 = z1.naviBar.findButtonByType(NavigationButtonType.SEARCH);
            if(view0 != null) {
                ViewKt.setGone(view0);
            }
        }
    }

    public static final void access$showArticle(CommentsFragment commentsFragment0, ArticleInfo articleInfo0, boolean z) {
        commentsFragment0.getClass();
        Intent intent0 = new Intent();
        intent0.putExtra("return_article_info", articleInfo0);
        intent0.putExtra("refresh_status", z);
        O o0 = commentsFragment0.getActivity();
        if(o0 != null) {
            o0.setResult(-1, intent0);
        }
        O o1 = commentsFragment0.getActivity();
        if(o1 != null) {
            o1.finish();
        }
    }

    public static final void access$showCommentInViewport(CommentsFragment commentsFragment0, int v, boolean z) {
        v v1 = commentsFragment0.u;
        int v2 = v1.commentIdToPosition(v);
        if(z) {
            commentsFragment0.r(v2, true);
            return;
        }
        commentsFragment0.q(v1.commentIdToPosition(v), false, true);
    }

    public static final void access$showCommentToTop(CommentsFragment commentsFragment0, int v, boolean z) {
        Z z1 = commentsFragment0.s;
        Z z2 = null;
        if(z1 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z1 = null;
        }
        f1 f10 = z1.recyclerView.getLayoutManager();
        kotlin.jvm.internal.A.checkNotNull(f10, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        Z z3 = commentsFragment0.s;
        if(z3 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z3 = null;
        }
        if(!z3.recyclerView.isLayoutFrozen()) {
            Z z4 = commentsFragment0.s;
            if(z4 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                z4 = null;
            }
            z4.recyclerView.stopScroll();
            Z z5 = commentsFragment0.s;
            if(z5 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                z2 = z5;
            }
            z2.recyclerView.scrollToPosition(v);
            ((LinearLayoutManager)f10).scrollToPositionWithOffset(v, 0);
            if(z) {
                int v1 = (int)commentsFragment0.u.getItemId(v);
                commentsFragment0.u.setHighlightCommentId(v1);
            }
        }
    }

    public static final void access$showComments(CommentsFragment commentsFragment0, List list0, boolean z, U7.a a0) {
        commentsFragment0.getClass();
        Z z1 = null;
        if(list0.isEmpty() && z) {
            commentsFragment0.t(true);
            commentsFragment0.u(false);
            commentsFragment0.s(false);
            commentsFragment0.n().setBottomTabBarVisible(true);
            commentsFragment0.n().setBottomTabBarToFirstCommentEnabled(false);
            Z z2 = commentsFragment0.s;
            if(z2 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                z2 = null;
            }
            ViewKt.setVisible(z2.errorLayout.getRoot());
            Z z3 = commentsFragment0.s;
            if(z3 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                z3 = null;
            }
            z3.errorLayout.ivIcon.setImageResource(S0.ico_56_write);
            Z z4 = commentsFragment0.s;
            if(z4 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                z4 = null;
            }
            z4.errorLayout.tvMessage.setText(Z0.ErrorLayout_description_empty_comment);
            Z z5 = commentsFragment0.s;
            if(z5 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                z1 = z5;
            }
            ViewKt.setGone(z1.errorLayout.btnBack);
            return;
        }
        commentsFragment0.t(true);
        commentsFragment0.u(true);
        Z z6 = commentsFragment0.s;
        if(z6 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z6 = null;
        }
        ViewKt.setGone(z6.errorLayout.getRoot());
        commentsFragment0.n().setBottomTabBarToFirstCommentEnabled(true);
        Z z7 = commentsFragment0.s;
        if(z7 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z7 = null;
        }
        if(z7.writerView.getHeight() == 0) {
            Z z8 = commentsFragment0.s;
            if(z8 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                z1 = z8;
            }
            if(!z1.commentFindView.isShowing()) {
                commentsFragment0.n().setBottomTabBarVisible(true);
            }
        }
        o o0 = new o(0, commentsFragment0, a0);
        commentsFragment0.u.submitList(list0, o0);
    }

    public static final void access$showDeleteDialog(CommentsFragment commentsFragment0, Comment comment0, ArticleInfo articleInfo0) {
        Context context0 = commentsFragment0.requireContext();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(context0, "requireContext(...)");
        new xd.m(context0, 0, 2, null).setTitle(Z0.comment_delete_title).setPositiveButton(Z0.comment_delete_confirm, new u(commentsFragment0, articleInfo0, comment0, 1)).setNegativeButton(Z0.cancel, new net.daum.android.cafe.activity.comment.p(2)).show();
    }

    public static final void access$showEditForm(CommentsFragment commentsFragment0, Comments comments0, Comment comment0) {
        commentsFragment0.getClass();
        commentsFragment0.v(new k(commentsFragment0, comments0, comment0, 0), comment0.seq);
    }

    public static final void access$showError(CommentsFragment commentsFragment0, ExceptionCode exceptionCode0) {
        Z z0 = commentsFragment0.s;
        Z z1 = null;
        if(z0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        View view0 = z0.naviBar.findButtonByType(NavigationButtonType.SEARCH);
        if(view0 != null) {
            view0.setEnabled(false);
        }
        Context context0 = commentsFragment0.requireContext();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(context0, "requireContext(...)");
        d d0 = d.Companion.from(context0, exceptionCode0);
        commentsFragment0.t(false);
        commentsFragment0.n().setBottomTabBarVisible(true);
        Z z2 = commentsFragment0.s;
        if(z2 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z2 = null;
        }
        ViewKt.setVisible(z2.errorLayout.getRoot());
        Z z3 = commentsFragment0.s;
        if(z3 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z3 = null;
        }
        z3.errorLayout.ivIcon.setImageResource(S0.ico_56_exception);
        Z z4 = commentsFragment0.s;
        if(z4 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z4 = null;
        }
        z4.errorLayout.tvMessage.setText(d0.getMessage());
        Z z5 = commentsFragment0.s;
        if(z5 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z5 = null;
        }
        ViewKt.setVisible(z5.errorLayout.btnBack);
        Z z6 = commentsFragment0.s;
        if(z6 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z6 = null;
        }
        z6.errorLayout.btnBack.setText(d0.getActionLabel());
        Z z7 = commentsFragment0.s;
        if(z7 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            z1 = z7;
        }
        net.daum.android.cafe.activity.comment.l l0 = new net.daum.android.cafe.activity.comment.l(d0, commentsFragment0);
        z1.errorLayout.btnBack.setOnClickListener(l0);
    }

    public static final void access$showErrorDialog(CommentsFragment commentsFragment0, int v) {
        Context context0 = commentsFragment0.requireContext();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(context0, "requireContext(...)");
        new xd.m(context0, 0, 2, null).setMessage(v).setPositiveButton(Z0.ok, new net.daum.android.cafe.activity.comment.p(0)).setCancelable(true).show();
    }

    public static final void access$showImageComments(CommentsFragment commentsFragment0, List list0, Comment comment0, Article article0) {
        commentsFragment0.getClass();
        Comment comment1 = null;
        if(list0 != null) {
            for(Object object0: list0) {
                if(((Comment)object0).seq == comment0.seq) {
                    comment1 = object0;
                    break;
                }
                if(false) {
                    break;
                }
            }
        }
        if(comment1 == null) {
            x0.showToast(commentsFragment0.requireContext(), Z0.ImageViewerActivity_comment_not_exists);
            return;
        }
        if(!comment1.getReadable()) {
            x0.showToast(commentsFragment0.requireContext(), Z0.ImageViewerActivity_comment_not_permit);
            return;
        }
        Context context0 = commentsFragment0.requireContext();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(context0, "requireContext(...)");
        g g0 = ImageViewerActivity.Companion.intent(context0).mode(Mode.COMMENTS).selectedComment(comment0).isFromComment(true).comments(new ArrayList(list0));
        g0.grpCode(article0.getGrpcode());
        g0.fldId(article0.getFldid());
        g0.dataId(article0.getDataidToString());
        commentsFragment0.q.launch(g0.build());
    }

    public static final void access$showMenu(CommentsFragment commentsFragment0, Comment comment0, Article article0, Board board0, Member member0, CommentMenuOpenType commentMenuOpenType0) {
        commentsFragment0.getClass();
        CafeBaseFragment.clickCode$default(commentsFragment0, Layer.comment_more_btn, null, null, null, 14, null);
        commentsFragment0.o().fold();
        net.daum.android.cafe.activity.comment.menu.a a0 = CommentMenu.Companion.builder().setComment(comment0).setArticle(article0).setBoard(board0).setMember(member0).setOpenType(commentMenuOpenType0).setCallback(new q(commentsFragment0, comment0));
        Context context0 = commentsFragment0.requireContext();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(context0, "requireContext(...)");
        a0.buildBottomSheetDialog(context0).show();
    }

    public static final void access$showOrHideGoToLastReadComment(CommentsFragment commentsFragment0, boolean z) {
        Z z1 = null;
        if(z) {
            Animation animation0 = AnimationUtils.loadAnimation(commentsFragment0.getContext(), N0.slide_down_fade_in);
            Z z2 = commentsFragment0.s;
            if(z2 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                z2 = null;
            }
            ViewKt.setVisible(z2.tvGoToLastReadComment);
            Z z3 = commentsFragment0.s;
            if(z3 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                z1 = z3;
            }
            z1.tvGoToLastReadComment.startAnimation(animation0);
            return;
        }
        Animation animation1 = AnimationUtils.loadAnimation(commentsFragment0.getContext(), N0.slide_up_fade_out);
        Z z4 = commentsFragment0.s;
        if(z4 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z4 = null;
        }
        z4.tvGoToLastReadComment.startAnimation(animation1);
        Z z5 = commentsFragment0.s;
        if(z5 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            z1 = z5;
        }
        ViewKt.setGone(z1.tvGoToLastReadComment);
    }

    public static final void access$showOrHideNextLoading(CommentsFragment commentsFragment0, boolean z) {
        commentsFragment0.w.setLoadMore(z);
    }

    public static final void access$showOrHidePreviousLoading(CommentsFragment commentsFragment0, boolean z) {
        commentsFragment0.v.setLoadMore(z);
    }

    public static final void access$showOrHideRefreshIndicator(CommentsFragment commentsFragment0, boolean z) {
        Z z1 = null;
        if(z) {
            Z z2 = commentsFragment0.s;
            if(z2 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                z1 = z2;
            }
            z1.progressLayout.show();
            return;
        }
        Z z3 = commentsFragment0.s;
        if(z3 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            z1 = z3;
        }
        z1.progressLayout.hide();
    }

    public static final void access$showProfile(CommentsFragment commentsFragment0, Comment comment0, ArticleInfo articleInfo0) {
        Z z0 = commentsFragment0.s;
        if(z0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        if(z0.writerView.isShowing()) {
            commentsFragment0.n().closeWriteForm();
        }
        if(comment0.userid != null && comment0.userid.length() != 0) {
            Context context0 = commentsFragment0.requireContext();
            kotlin.jvm.internal.A.checkNotNullExpressionValue(context0, "requireContext(...)");
            net.daum.android.cafe.activity.profile.d d0 = ProfileActivity.Companion.intent(context0);
            String s = comment0.userid;
            kotlin.jvm.internal.A.checkNotNull(s);
            d0.userid(s).datetime(comment0.regDateTime).grpcode(articleInfo0.getGrpcode()).start();
        }
    }

    public static final void access$showReplyForm(CommentsFragment commentsFragment0, Comments comments0, Comment comment0) {
        commentsFragment0.getClass();
        commentsFragment0.v(new k(commentsFragment0, comments0, comment0, 1), comment0.seq);
    }

    public static final void access$showSpamDialog(CommentsFragment commentsFragment0, Comment comment0, ArticleInfo articleInfo0) {
        Context context0 = commentsFragment0.requireContext();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(context0, "requireContext(...)");
        new xd.m(context0, 0, 2, null).setTitle(Z0.comment_spam_dialog_title).setMessage(Z0.comment_spam_dialog_desc).setPositiveButton(Z0.AlertDialog_select_button_spam, new u(commentsFragment0, articleInfo0, comment0, 0)).setNegativeButton(Z0.cancel, new net.daum.android.cafe.activity.comment.p(1)).show();
    }

    public static final void access$showSpamReport(CommentsFragment commentsFragment0, Comment comment0, SpamReportInfo spamReportInfo0) {
        commentsFragment0.getClass();
        P8.l l0 = new P8.l();
        Context context0 = commentsFragment0.requireContext();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(context0, "requireContext(...)");
        l0.doAction(context0, comment0, new D(spamReportInfo0));
    }

    public static final void access$showTipOff(CommentsFragment commentsFragment0, Comment comment0, SpamReportInfo spamReportInfo0) {
        commentsFragment0.getClass();
        P8.p p0 = new P8.p();
        Context context0 = commentsFragment0.requireContext();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(context0, "requireContext(...)");
        p0.doAction(context0, comment0, new E(spamReportInfo0));
    }

    public static final void access$showUnblockDialog(CommentsFragment commentsFragment0, Comment comment0) {
        Context context0 = commentsFragment0.requireContext();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(context0, "requireContext(...)");
        c.showUnblockDialog(context0, new net.daum.android.cafe.activity.comment.d(commentsFragment0, comment0, 0));
    }

    public static final void access$showVideo(CommentsFragment commentsFragment0, Comment comment0) {
        net.daum.android.cafe.activity.video.a.play(commentsFragment0.requireContext(), comment0.getMovieType(), comment0.getFileKey());
    }

    public static final void access$showWriteForm(CommentsFragment commentsFragment0, Comments comments0) {
        commentsFragment0.getClass();
        commentsFragment0.v(new o(2, commentsFragment0, comments0), 0);
    }

    public static final void access$startJoinActivity(CommentsFragment commentsFragment0, String s) {
        commentsFragment0.getClass();
        Context context0 = commentsFragment0.requireContext();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(context0, "requireContext(...)");
        Intent intent0 = JoinActivity.Companion.newIntent(context0, s);
        commentsFragment0.r.launch(intent0);
    }

    public static final void access$unblock(CommentsFragment commentsFragment0, Comment comment0) {
        commentsFragment0.n().unblock(comment0);
    }

    public final Z9.a getCommentsDividerHelper() {
        Z9.a a0 = this.commentsDividerHelper;
        if(a0 != null) {
            return a0;
        }
        kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("commentsDividerHelper");
        return null;
    }

    public final Z9.b getCommentsReadUpToHereButtonHelper() {
        Z9.b b0 = this.commentsReadUpToHereButtonHelper;
        if(b0 != null) {
            return b0;
        }
        kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("commentsReadUpToHereButtonHelper");
        return null;
    }

    public final MainTabBarController getMainTabBarController() {
        MainTabBarController mainTabBarController0 = this.mainTabBarController;
        if(mainTabBarController0 != null) {
            return mainTabBarController0;
        }
        kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("mainTabBarController");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final G h() {
        return this.K;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final net.daum.android.cafe.external.tiara.n i() {
        return new net.daum.android.cafe.external.tiara.n(this.H, Page.comment_view, null, false, true, 4, null);
    }

    public final void m() {
        Z9.b b0 = this.getCommentsReadUpToHereButtonHelper();
        Z z0 = this.s;
        Z z1 = null;
        if(z0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        boolean z2 = z0.commentFindView.isShowing();
        Z z3 = this.s;
        if(z3 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            z1 = z3;
        }
        f1 f10 = z1.recyclerView.getLayoutManager();
        kotlin.jvm.internal.A.checkNotNull(f10, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        Y9.b b1 = this.n().getFirstCommentInCurrentList();
        Y9.b b2 = this.n().getLastCommentInCurrentList();
        int v = this.u.getReadUpToHerePosition();
        boolean z4 = b0.checkShowOrHideGoToLastCommentBtn(((LastReadCommentId)((i)this.n().getLastReadCommentId()).getValue()), ((LinearLayoutManager)f10), b1, b2, v, this.u.getItemCount() + this.v.getItemCount() - 1, z2);
        this.n().showOrHideGoToLastReadComment(z4);
    }

    public final CommentsViewModel n() {
        return (CommentsViewModel)this.t.getValue(this, CommentsFragment.M[0]);
    }

    public final Bd.c o() {
        return (Bd.c)this.A.getValue();
    }

    @Override  // net.daum.android.cafe.a
    public void onApplicationStop() {
        this.finishScreen();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        kotlin.jvm.internal.A.checkNotNullParameter(layoutInflater0, "inflater");
        Z z0 = Z.inflate(this.getLayoutInflater());
        kotlin.jvm.internal.A.checkNotNullExpressionValue(z0, "inflate(...)");
        this.s = z0;
        if(z0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        View view0 = z0.getRoot();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroy() {
        this.o().destroy();
        Z z0 = this.s;
        if(z0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        z0.progressLayout.hide();
        super.onDestroy();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onPause() {
        this.o().fold();
        super.onPause();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        kotlin.jvm.internal.A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        Z z0 = this.s;
        if(z0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        l l0 = this.L;
        S9.f f0 = (S9.f)l0.getValue();
        z0.commentFindView.setPresenter(f0);
        Z z1 = this.s;
        if(z1 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z1 = null;
        }
        kotlin.jvm.internal.A.checkNotNullExpressionValue(z1.tvGoToLastReadComment, "tvGoToLastReadComment");
        m m0 = new m(this, 5);
        ViewKt.onClick$default(z1.tvGoToLastReadComment, 0L, 0, false, false, false, m0, 0x1F, null);
        Z z2 = this.s;
        if(z2 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z2 = null;
        }
        z2.naviBar.setTemplate(NavigationBarTemplate.COMMENT);
        z2.naviBar.setMenuClickListener(this.J);
        z2.naviBar.setTitleClickListener(this.I);
        Z z3 = this.s;
        if(z3 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z3 = null;
        }
        MainTabBarController mainTabBarController0 = this.getMainTabBarController();
        androidx.compose.runtime.internal.a a0 = androidx.compose.runtime.internal.b.composableLambdaInstance(670740504, true, new net.daum.android.cafe.activity.comment.v(this));
        z3.tabBar.setContent(mainTabBarController0, a0);
        Z z4 = this.s;
        if(z4 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z4 = null;
        }
        RecyclerView recyclerView0 = z4.recyclerView;
        recyclerView0.setAdapter(this.x);
        recyclerView0.addItemDecoration(((Md.a)this.y.getValue()));
        Y0 y00 = recyclerView0.getItemAnimator();
        C1 c10 = y00 instanceof C1 ? ((C1)y00) : null;
        if(c10 != null) {
            c10.setSupportsChangeAnimations(false);
        }
        recyclerView0.setOnTouchListener(new w(this));
        recyclerView0.addOnItemTouchListener(((I)this.C.getValue()));
        recyclerView0.addOnScrollListener(((I)this.C.getValue()));
        recyclerView0.addOnScrollListener(this.D);
        io.reactivex.subjects.f f1 = io.reactivex.subjects.f.create();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(f1, "create(...)");
        f1.debounce(100L, TimeUnit.MILLISECONDS).buffer(2, 1).filter(new net.daum.android.cafe.activity.comment.a(new e(0), 1)).observeOn(y7.c.mainThread()).subscribe(new net.daum.android.cafe.activity.comment.g(new net.daum.android.cafe.activity.comment.f(this, 0), 0));
        recyclerView0.addOnLayoutChangeListener(new h(f1));
        Bd.c c0 = this.o();
        c0.setStatusBarClickListener(new net.daum.android.cafe.activity.comment.i(this));
        c0.setWriteSuccessListener(new j(this, 0));
        ((S9.f)l0.getValue()).setArticleInfo(this.n().getArticleInfo());
        FlowKt.launchWithLifecycle$default(this.n().isInterestedArticle(), this, null, new CommentsFragment.observeViewModel.1(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getLastReadCommentId(), this, null, new CommentsFragment.observeViewModel.2(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getShowGoToLastReadComment(), this, null, new CommentsFragment.observeViewModel.3(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getCommentsState(), this, null, new CommentsFragment.observeViewModel.4(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().isRefreshLoadingState(), this, null, new CommentsFragment.observeViewModel.5(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().isPreviousLoadingState(), this, null, new CommentsFragment.observeViewModel.6(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().isNextLoadingStateWithDelay(), this, null, new CommentsFragment.observeViewModel.7(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getCommentsViewEvent(), this, null, new CommentsFragment.observeViewModel.8(this, null), 2, null);
    }

    public final void p() {
        this.F = 0;
        this.o().hide();
        this.n().setBottomTabBarVisible(true);
    }

    public final void q(int v, boolean z, boolean z1) {
        int v2;
        Z z2 = this.s;
        Z z3 = null;
        if(z2 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z2 = null;
        }
        f1 f10 = z2.recyclerView.getLayoutManager();
        kotlin.jvm.internal.A.checkNotNull(f10, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int v1 = ((LinearLayoutManager)f10).findFirstVisibleItemPosition();
        if(v < v1) {
            v2 = v - v1;
        }
        else {
            int v3 = ((LinearLayoutManager)f10).findLastVisibleItemPosition();
            v2 = v > v3 ? v - v3 : 0;
        }
        if(Math.abs(v2) <= 10.0) {
            Z z4 = this.s;
            if(z4 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                z4 = null;
            }
            f1 f11 = z4.recyclerView.getLayoutManager();
            kotlin.jvm.internal.A.checkNotNull(f11, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int v4 = (int)this.u.getItemId(v);
            Z z5 = this.s;
            if(z5 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                z3 = z5;
            }
            B b0 = new B(((LinearLayoutManager)f11), z, z1, this, v4, z3.recyclerView.getContext());
            b0.setTargetPosition(v);
            ((LinearLayoutManager)f11).startSmoothScroll(b0);
            return;
        }
        this.r(v, z1);
    }

    public final void r(int v, boolean z) {
        if(v < 0) {
            return;
        }
        if(z) {
            int v1 = (int)this.u.getItemId(v);
            this.u.setHighlightCommentId(v1);
        }
        Z z1 = this.s;
        if(z1 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z1 = null;
        }
        z1.recyclerView.setItemAnimator(null);
        z1.recyclerView.scrollToPosition(v);
        o o0 = new o(1, z1.recyclerView, z1.recyclerView.getItemAnimator());
        z1.recyclerView.post(o0);
    }

    public final void s(boolean z) {
        Z z1 = null;
        if(z) {
            this.o().ifShowingThenHide();
            this.getMainTabBarController().setTabBarVisible(false);
            Z z2 = this.s;
            if(z2 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                z1 = z2;
            }
            z1.commentFindView.show();
        }
        else {
            Z z3 = this.s;
            if(z3 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                z3 = null;
            }
            if(z3.commentFindView.isShowing()) {
                this.u.clearSearchQuery();
                Z z4 = this.s;
                if(z4 == null) {
                    kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    z1 = z4;
                }
                z1.commentFindView.hideBar();
            }
        }
        this.m();
    }

    public final void setCommentsDividerHelper(Z9.a a0) {
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "<set-?>");
        this.commentsDividerHelper = a0;
    }

    public final void setCommentsReadUpToHereButtonHelper(Z9.b b0) {
        kotlin.jvm.internal.A.checkNotNullParameter(b0, "<set-?>");
        this.commentsReadUpToHereButtonHelper = b0;
    }

    public final void setMainTabBarController(MainTabBarController mainTabBarController0) {
        kotlin.jvm.internal.A.checkNotNullParameter(mainTabBarController0, "<set-?>");
        this.mainTabBarController = mainTabBarController0;
    }

    public final void t(boolean z) {
        Z z1 = this.s;
        Z z2 = null;
        if(z1 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z1 = null;
        }
        TextView textView0 = z1.naviBar.getTitleTextView();
        if(textView0 != null) {
            textView0.setClickable(z);
        }
        Z z3 = this.s;
        if(z3 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            z2 = z3;
        }
        TextView textView1 = z2.naviBar.getTitleTextView();
        if(textView1 != null) {
            textView1.setCompoundDrawablesWithIntrinsicBounds((z ? S0.selector_ic_nav_24_comment_alarm : 0), 0, 0, 0);
        }
    }

    public final void u(boolean z) {
        Z z1 = this.s;
        Z z2 = null;
        if(z1 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z1 = null;
        }
        View view0 = z1.naviBar.findButtonByType(NavigationButtonType.SEARCH);
        if(view0 != null) {
            view0.setEnabled(z);
        }
        if(!z) {
            Z z3 = this.s;
            if(z3 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                z2 = z3;
            }
            if(z2.commentFindView.isShowing()) {
                this.s(false);
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void usageView(long v) {
        ArticleInfo articleInfo0 = this.n().getArticleInfo();
        Map map0 = new net.daum.android.cafe.external.tiara.a().grpCode(articleInfo0.getGrpcode()).fldId(articleInfo0.getFldid()).dataId(articleInfo0.getDataid()).build();
        t.usageView(this.i().getSection(), this.i().getPage(), v, map0);
    }

    public final void v(Runnable runnable0, int v) {
        boolean z = true;
        if(this.E != null && !this.E.isDisposed()) {
            b b0 = this.E;
            if(b0 != null) {
                b0.dispose();
            }
        }
        Z z1 = this.s;
        if(z1 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z1 = null;
        }
        if(z1.writerView.hasWindowFocus()) {
            runnable0.run();
            this.o().show();
            this.n().setBottomTabBarVisible(false);
        }
        else {
            this.E = v7.A.interval(50L, TimeUnit.MILLISECONDS).take(20L).observeOn(y7.c.mainThread()).filter(new net.daum.android.cafe.activity.comment.a(new net.daum.android.cafe.activity.comment.f(this, 2), 2)).take(1L).subscribe(new net.daum.android.cafe.activity.comment.g(new net.daum.android.cafe.activity.comment.t(this, runnable0), 1), new net.daum.android.cafe.activity.comment.g(new e(1), 2));
        }
        this.F = v;
        if(v == 0) {
            z = false;
        }
        this.G = z;
    }
}

