package net.daum.android.cafe.activity.write.article;

import Dc.e;
import Nb.s;
import U7.p;
import ac.d;
import androidx.lifecycle.S;
import androidx.lifecycle.V;
import androidx.lifecycle.X;
import com.kakao.keditor.plugin.attrs.item.ImageUploadable;
import com.kakao.keditor.plugin.attrs.item.Location;
import com.kakao.keditor.plugin.attrs.item.Uploadable;
import com.kakao.keditor.plugin.attrs.text.ColorType;
import com.kakao.keditor.plugin.itemspec.file.FileItem;
import com.kakao.keditor.plugin.itemspec.video.VideoItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.text.N;
import kotlin.text.Regex;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.activity.write.article.data.LoadingStatus;
import net.daum.android.cafe.activity.write.article.data.Mode;
import net.daum.android.cafe.activity.write.article.data.Setting;
import net.daum.android.cafe.activity.write.article.data.WriteType;
import net.daum.android.cafe.activity.write.article.data.dto.ArticleForModify;
import net.daum.android.cafe.activity.write.article.data.dto.Content;
import net.daum.android.cafe.activity.write.article.data.dto.PostDraftRequest;
import net.daum.android.cafe.activity.write.article.data.dto.article.AddedFilesFromDraft;
import net.daum.android.cafe.activity.write.article.data.dto.article.AttachFile;
import net.daum.android.cafe.activity.write.article.data.dto.article.AttachFileFromDraft;
import net.daum.android.cafe.activity.write.article.data.dto.article.CafeAttachUploadable;
import net.daum.android.cafe.activity.write.article.data.dto.article.ImageFile;
import net.daum.android.cafe.activity.write.article.data.dto.article.ImageFileFromDraft;
import net.daum.android.cafe.activity.write.article.data.dto.article.MovieFile;
import net.daum.android.cafe.activity.write.article.data.dto.article.MovieFileFromDraft;
import net.daum.android.cafe.activity.write.article.data.dto.article.UploadableFile;
import net.daum.android.cafe.activity.write.article.data.dto.article.UploadableImage;
import net.daum.android.cafe.activity.write.article.data.dto.article.UploadableVideo;
import net.daum.android.cafe.activity.write.article.data.dto.article.WriteArticleRequest;
import net.daum.android.cafe.extension.B;
import net.daum.android.cafe.external.editor.plugin.attach.KeditorUploadableType;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.write.AttachableFile;
import net.daum.android.cafe.model.write.AttachableImage;
import net.daum.android.cafe.model.write.AttachableVideo;
import net.daum.android.cafe.model.write.WritableData;
import net.daum.android.cafe.model.write.WritableDataInfo;
import net.daum.android.cafe.model.write.WriteArticleEntity;
import net.daum.android.cafe.util.d0;
import net.daum.android.cafe.util.setting.PhotoSize;
import net.daum.android.cafe.v5.data.repository.w;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Success.File;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Success.Image;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Success.Video;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Success;
import net.daum.android.cafe.v5.domain.model.VideoInfoResultModel;
import net.daum.android.cafe.v5.domain.usecase.upload.keditor.KeFilesUploadUseCase;
import net.daum.android.cafe.v5.domain.usecase.upload.keditor.m;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.t;
import okhttp3.A0;
import okhttp3.B0;
import okhttp3.j0;

@Metadata(d1 = {"\u0000\u00DE\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u00D8\u00012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004:\u0004\u00D8\u0001\u00D9\u0001BC\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\b\b\u0001\u0010\t\u001A\u00020\n\u0012\b\b\u0001\u0010\u000B\u001A\u00020\f\u0012\b\b\u0001\u0010\r\u001A\u00020\f\u0012\n\b\u0001\u0010\u000E\u001A\u0004\u0018\u00010\u000F\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u000E\u0010t\u001A\u00020u2\u0006\u0010-\u001A\u00020,J\u0010\u0010v\u001A\u00020u2\u0006\u0010w\u001A\u00020\'H\u0002J\u0010\u0010x\u001A\u00020u2\u0006\u0010y\u001A\u00020\u001FH\u0002J\u0018\u0010z\u001A\u00020u2\u0006\u0010y\u001A\u00020\u001F2\b\b\u0002\u0010{\u001A\u00020\fJ\u0016\u0010|\u001A\u00020O2\u0006\u0010y\u001A\u00020\u001F2\u0006\u0010{\u001A\u00020\fJ\u0010\u0010\u0081\u0001\u001A\u00020O2\u0007\u0010\u0082\u0001\u001A\u00020\fJ\u0012\u0010\u0083\u0001\u001A\u00020O2\u0007\u0010\u0084\u0001\u001A\u00020\fH\u0002J\u0010\u0010\u0085\u0001\u001A\u00020O2\u0007\u0010\u0086\u0001\u001A\u00020\'J\u0010\u0010\u0087\u0001\u001A\u00020O2\u0007\u0010\u0088\u0001\u001A\u00020>J$\u0010\u0083\u0001\u001A\u00020u2\u0007\u0010\u0089\u0001\u001A\u00020\f2\u0007\u0010\u008A\u0001\u001A\u00020\'2\u0007\u0010\u008B\u0001\u001A\u00020>H\u0002J\u0012\u0010\u008C\u0001\u001A\u00020O2\u0007\u0010\u008D\u0001\u001A\u00020\fH\u0002J\u0011\u0010\u008E\u0001\u001A\u00020u2\u0006\u0010\r\u001A\u00020\fH\u0002J\u001B\u0010\u008F\u0001\u001A\u00020u2\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F2\u0006\u0010\r\u001A\u00020\fH\u0002J\u0012\u0010\u0090\u0001\u001A\u00020O2\u0007\u0010\u0091\u0001\u001A\u00020$H\u0002J\u0007\u0010\u0092\u0001\u001A\u00020\'J\t\u0010\u0093\u0001\u001A\u00020\'H\u0002J\u0013\u0010\u0094\u0001\u001A\u00020u2\b\u0010\u000E\u001A\u0004\u0018\u00010\u000FH\u0002J\u001F\u0010\u0095\u0001\u001A\u00020u2\u0006\u0010\u001B\u001A\u00020\u001A2\f\u0010 \u001A\b\u0012\u0004\u0012\u00020\u001F0WH\u0002J\u0019\u0010\u0096\u0001\u001A\u00020u2\u0006\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u001B\u001A\u00020\u001AH\u0002J\u0012\u0010\u0096\u0001\u001A\u00020u2\u0007\u0010\u0097\u0001\u001A\u00020$H\u0002J\u0012\u0010\u0098\u0001\u001A\u00020u2\u0007\u0010\u0099\u0001\u001A\u00020\fH\u0002J\u0018\u0010\u009A\u0001\u001A\u00020u2\u0006\u0010@\u001A\u00020\f2\u0007\u0010\u009B\u0001\u001A\u00020\'J!\u0010\u009C\u0001\u001A\u00020u2\u000E\u0010\u009D\u0001\u001A\t\u0012\u0005\u0012\u00030\u009E\u00010\u001E2\b\u0010\u009F\u0001\u001A\u00030\u00A0\u0001J\u0007\u0010\u00A1\u0001\u001A\u00020OJ\u001C\u0010\u00A2\u0001\u001A\u00020u2\b\u0010\u00A3\u0001\u001A\u00030\u00A4\u00012\u0007\u0010\u00A5\u0001\u001A\u00020\fH\u0002J,\u0010\u00A6\u0001\u001A\u00020u2\b\u0010\u00A7\u0001\u001A\u00030\u00A8\u00012\u0007\u0010\u009B\u0001\u001A\u00020\'2\u000E\u0010\u00A9\u0001\u001A\t\u0012\u0004\u0012\u00020i0\u00AA\u0001H\u0002J,\u0010\u00AB\u0001\u001A\u00020u2\b\u0010\u00A7\u0001\u001A\u00030\u00A8\u00012\u000E\u0010\u00A9\u0001\u001A\t\u0012\u0004\u0012\u00020i0\u00AA\u00012\u0007\u0010\u009B\u0001\u001A\u00020\'H\u0002J\t\u0010\u00AC\u0001\u001A\u00020\'H\u0002J\t\u0010\u00AD\u0001\u001A\u00020\'H\u0002J\u0007\u0010\u00AE\u0001\u001A\u00020\'J\u0010\u0010\u00AF\u0001\u001A\u00020u2\u0007\u0010\u00B0\u0001\u001A\u000201J\u0011\u0010\u00B1\u0001\u001A\u00020u2\b\u0010\u00B2\u0001\u001A\u00030\u00B3\u0001J\u0011\u0010\u00B4\u0001\u001A\u00020u2\b\u0010\u00B5\u0001\u001A\u00030\u00B6\u0001J\t\u0010\u00B7\u0001\u001A\u00020uH\u0002J\t\u0010\u00B8\u0001\u001A\u00020uH\u0002J\u000F\u0010\u00B9\u0001\u001A\u00020u2\u0006\u0010@\u001A\u00020\fJ!\u0010\u00BA\u0001\u001A\u00020u2\u0006\u00100\u001A\u0002012\u000E\u0010\u00BB\u0001\u001A\t\u0012\u0004\u0012\u00020u0\u00BC\u0001H\u0002J\u0012\u0010\u00BD\u0001\u001A\u00030\u00A8\u00012\u0006\u0010@\u001A\u00020\fH\u0002J\u0012\u0010\u00BE\u0001\u001A\u00030\u00BF\u00012\u0006\u0010@\u001A\u00020\fH\u0002J\u000F\u0010\u00C0\u0001\u001A\u00020uH\u0000\u00A2\u0006\u0003\b\u00C1\u0001J\u0012\u0010\u00C2\u0001\u001A\u00020O2\u0007\u0010\u00C3\u0001\u001A\u00020CH\u0002J\u001C\u0010\u00C4\u0001\u001A\u00020\'*\t\u0012\u0005\u0012\u00030\u00C5\u00010\u001E2\u0006\u00100\u001A\u000201H\u0002J\t\u0010\u00C6\u0001\u001A\u00020uH\u0002J\u0013\u0010\u00C7\u0001\u001A\u00020u2\b\u0010\u00C8\u0001\u001A\u00030\u00C9\u0001H\u0002J\u0017\u0010\u00CA\u0001\u001A\u00020u2\u000E\u0010\u00CB\u0001\u001A\t\u0012\u0005\u0012\u00030\u009E\u00010\u001EJ!\u0010\u00CC\u0001\u001A\u00020C2\b\u0010\u00CD\u0001\u001A\u00030\u00CE\u00012\u000E\u0010\u00CF\u0001\u001A\t\u0012\u0005\u0012\u00030\u009E\u00010\u001EJ5\u0010\u00D0\u0001\u001A\u00020C2\b\u0010\u00CD\u0001\u001A\u00030\u00CE\u00012\u0010\u0010\u00D1\u0001\u001A\u000B\u0012\u0005\u0012\u00030\u009E\u0001\u0018\u00010\u001E2\u0010\u0010\u00D2\u0001\u001A\u000B\u0012\u0005\u0012\u00030\u009E\u0001\u0018\u00010\u001EJ\u0007\u0010\u00D3\u0001\u001A\u00020\'J\r\u0010\u00D4\u0001\u001A\u00020\f*\u00020\fH\u0002J\r\u0010\u00D5\u0001\u001A\u00020\f*\u00020\fH\u0002J\u0010\u0010\u00D6\u0001\u001A\u00020u2\u0007\u0010\u008D\u0001\u001A\u00020\fJ\r\u0010\u00D7\u0001\u001A\u00020\f*\u00020>H\u0002R\u000E\u0010\u0005\u001A\u00020\u0006X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\bX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u000E\u0010\u000B\u001A\u00020\fX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\r\u001A\u00020\fX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u000E\u001A\u0004\u0018\u00010\u000FX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0014\u001A\u00020\fX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001E\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0015\u001A\u00020\u0016@BX\u0086.\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u001E\u0010\u001B\u001A\u00020\u001A2\u0006\u0010\u0015\u001A\u00020\u001A@BX\u0086.\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001DR*\u0010 \u001A\b\u0012\u0004\u0012\u00020\u001F0\u001E2\f\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u001F0\u001E@BX\u0086\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R\u0010\u0010#\u001A\u0004\u0018\u00010$X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010%\u001A\u0004\u0018\u00010\u000FX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001A\u0010&\u001A\u00020\'X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001E\u0010-\u001A\u00020,2\u0006\u0010\u0015\u001A\u00020,@BX\u0086.\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010/R\u000E\u00100\u001A\u000201X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0017\u00102\u001A\b\u0012\u0004\u0012\u00020403\u00A2\u0006\b\n\u0000\u001A\u0004\b5\u00106R\u0017\u00107\u001A\b\u0012\u0004\u0012\u00020\'03\u00A2\u0006\b\n\u0000\u001A\u0004\b8\u00106R\u0017\u00109\u001A\b\u0012\u0004\u0012\u00020\f03\u00A2\u0006\b\n\u0000\u001A\u0004\b:\u00106R\u0019\u0010;\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\f03\u00A2\u0006\b\n\u0000\u001A\u0004\b<\u00106R\u0017\u0010=\u001A\b\u0012\u0004\u0012\u00020>03\u00A2\u0006\b\n\u0000\u001A\u0004\b?\u00106R\u0019\u0010@\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\f03\u00A2\u0006\b\n\u0000\u001A\u0004\bA\u00106R\u0017\u0010B\u001A\b\u0012\u0004\u0012\u00020C03\u00A2\u0006\b\n\u0000\u001A\u0004\bD\u00106R\u001A\u0010E\u001A\u00020\fX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0017\u0010J\u001A\b\u0012\u0004\u0012\u00020K03\u00A2\u0006\b\n\u0000\u001A\u0004\bL\u00106R\u0014\u0010M\u001A\u00020\'8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bM\u0010)R\u0010\u0010N\u001A\u0004\u0018\u00010OX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010P\u001A\b\u0012\u0004\u0012\u00020\u001F0QX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u0010R\u001A\b\u0012\u0004\u0012\u00020\u001F0S\u00A2\u0006\b\n\u0000\u001A\u0004\bT\u0010UR\u0014\u0010V\u001A\b\u0012\u0004\u0012\u00020X0WX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0014\u0010Y\u001A\b\u0012\u0004\u0012\u00020Z0WX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0014\u0010[\u001A\b\u0012\u0004\u0012\u00020\\0WX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001E\u0010]\u001A\u00020C2\u0006\u0010\u0015\u001A\u00020C@BX\u0086\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b^\u0010_R\u0017\u0010`\u001A\b\u0012\u0004\u0012\u00020b0a\u00A2\u0006\b\n\u0000\u001A\u0004\bc\u0010dR\u0017\u0010e\u001A\b\u0012\u0004\u0012\u00020f0a\u00A2\u0006\b\n\u0000\u001A\u0004\bg\u0010dR\u0017\u0010h\u001A\b\u0012\u0004\u0012\u00020i0a\u00A2\u0006\b\n\u0000\u001A\u0004\bj\u0010dR\u0017\u0010k\u001A\b\u0012\u0004\u0012\u00020l0a\u00A2\u0006\b\n\u0000\u001A\u0004\bm\u0010dR\u0019\u0010n\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u000F0a\u00A2\u0006\b\n\u0000\u001A\u0004\bo\u0010dR#\u0010p\u001A\u0014\u0012\u0010\u0012\u000E\u0012\u0004\u0012\u00020r\u0012\u0004\u0012\u00020\f0q0a\u00A2\u0006\b\n\u0000\u001A\u0004\bs\u0010dR\u001E\u0010}\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001E0~\u00A2\u0006\t\n\u0000\u001A\u0005\b\u007F\u0010\u0080\u0001\u00A8\u0006\u00DA\u0001"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/CafeWriteArticleViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "keFilesUploadUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/upload/keditor/KeFilesUploadUseCase;", "repository", "Lnet/daum/android/cafe/v5/domain/repository/CafeWriteArticleRepository;", "writeType", "Lnet/daum/android/cafe/activity/write/article/data/WriteType;", "grpCode", "", "fldId", "article", "Lnet/daum/android/cafe/model/Article;", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/upload/keditor/KeFilesUploadUseCase;Lnet/daum/android/cafe/v5/domain/repository/CafeWriteArticleRepository;Lnet/daum/android/cafe/activity/write/article/data/WriteType;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/model/Article;)V", "getWriteType", "()Lnet/daum/android/cafe/activity/write/article/data/WriteType;", "grpId", "value", "Lnet/daum/android/cafe/model/CafeInfo;", "cafeInfo", "getCafeInfo", "()Lnet/daum/android/cafe/model/CafeInfo;", "Lnet/daum/android/cafe/model/Member;", "member", "getMember", "()Lnet/daum/android/cafe/model/Member;", "", "Lnet/daum/android/cafe/model/Board;", "boards", "getBoards", "()Ljava/util/List;", "articleForUpdate", "Lnet/daum/android/cafe/activity/write/article/data/dto/ArticleForModify;", "articleForReply", "hasOldDraftArticles", "", "getHasOldDraftArticles", "()Z", "setHasOldDraftArticles", "(Z)V", "Lnet/daum/android/cafe/activity/write/article/data/Setting;", "setting", "getSetting", "()Lnet/daum/android/cafe/activity/write/article/data/Setting;", "draftId", "", "editMode", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/activity/write/article/data/Mode;", "getEditMode", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "subjectBold", "getSubjectBold", "subjectText", "getSubjectText", "selectedHead", "getSelectedHead", "subjectColor", "Lcom/kakao/keditor/plugin/attrs/text/ColorType;", "getSubjectColor", "cdmJson", "getCdmJson", "draftsCount", "", "getDraftsCount", "inputSubjectText", "getInputSubjectText", "()Ljava/lang/String;", "setInputSubjectText", "(Ljava/lang/String;)V", "postProgressFlow", "Lnet/daum/android/cafe/activity/write/article/CafePostProgressStatus;", "getPostProgressFlow", "isPostProgressing", "uploadJob", "Lkotlinx/coroutines/Job;", "_selectedBoard", "Landroidx/lifecycle/MutableLiveData;", "selectedBoard", "Landroidx/lifecycle/LiveData;", "getSelectedBoard", "()Landroidx/lifecycle/LiveData;", "attachFiles", "", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/UploadableFile;", "attachImages", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/UploadableImage;", "attachVideos", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/UploadableVideo;", "totalAttachFileBytes", "getTotalAttachFileBytes", "()I", "eventLoadingStatus", "Lnet/daum/android/cafe/livedata/SingleLiveEvent;", "Lnet/daum/android/cafe/activity/write/article/data/LoadingStatus;", "getEventLoadingStatus", "()Lnet/daum/android/cafe/livedata/SingleLiveEvent;", "eventValidation", "Lnet/daum/android/cafe/activity/write/article/data/NotValidCause;", "getEventValidation", "eventApiError", "", "getEventApiError", "eventDraft", "Lnet/daum/android/cafe/activity/write/article/DraftEvent;", "getEventDraft", "eventComplete", "getEventComplete", "eventAskChangeBoard", "Lkotlin/Pair;", "Lnet/daum/android/cafe/activity/write/article/data/dto/BoardHasCDMTemplate;", "getEventAskChangeBoard", "setSetting", "", "updateTotalAttachFileSize", "searchOpen", "updateSettingIfNeed", "board", "requestSelected", "headCount", "applySelected", "heads", "Landroidx/lifecycle/MediatorLiveData;", "getHeads", "()Landroidx/lifecycle/MediatorLiveData;", "setSelectedHead", "head", "setSubject", "text", "setSubjectBold", "b", "setSubjectColor", "colorType", "str", "bold", "color", "setContent", "editorCDM", "initWrite", "initModify", "setEditMode", "result", "isTempSave", "isScrappedArticleWhenModify", "initReply", "setBoards", "initInfo", "articleForModify", "setSelectedBoard", "currentBoardFldId", "requestPostDraft", "successDoFinish", "uploadItems", "items", "Lcom/kakao/keditor/plugin/attrs/item/Uploadable;", "action", "Lnet/daum/android/cafe/activity/write/article/CafePostAction;", "cancelProgress", "onSingleItemUploaded", "status", "Lnet/daum/android/cafe/v5/domain/model/FileUploadStatusModel$Success;", "originalFileName", "postDraft", "body", "Lokhttp3/RequestBody;", "onError", "Lio/reactivex/functions/Consumer;", "modifyDraft", "getDraftReUpload", "isDraftLoaded", "isBoardManagerOrAdmin", "setDraftId", "id", "setDraftAddedFiles", "addedFilesFromDraft", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/AddedFilesFromDraft;", "setOldDraftAddedFiles", "writeArticleEntry", "Lnet/daum/android/cafe/model/write/WriteArticleEntity;", "clearAttachItems", "clearAddFilesInArticleForUpdate", "postArticle", "draftReuploadRequest", "function", "Lkotlin/Function0;", "getRequestBody", "getRequest", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/WriteArticleRequest;", "updateDraftsCount", "updateDraftsCount$app_prodRelease", "updateDraftCount", "count", "containDraftId", "Lnet/daum/android/cafe/activity/write/article/data/dto/DraftEntry;", "setAddFilesToAttachItems", "insertAttachItem", "uploadedItem", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/CafeAttachUploadable;", "removeNotAttachedItem", "allUploadableItems", "getCurrentAttachCount", "type", "Lnet/daum/android/cafe/external/editor/plugin/attach/KeditorUploadableType;", "localUploadableItems", "getCurrentAttachCountWhileEditing", "fixedItems", "updatedItems", "isAlbumBoard", "removeHttpScheme", "regularizeSrcScheme", "_setContentForOnlyUseDebug", "getSubjectColorString", "Companion", "Factory", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeWriteArticleViewModel extends CafeStateViewModel {
    public static final int $stable;
    public final Article A;
    public boolean B;
    public Setting C;
    public static final J Companion;
    public long D;
    public final t E;
    public final t F;
    public final t G;
    public final t H;
    public final t I;
    public final t J;
    public final t K;
    public String L;
    public final t M;
    public N0 N;
    public final X O;
    public final X P;
    public final ArrayList Q;
    public final ArrayList R;
    public final ArrayList S;
    public int T;
    public final d U;
    public final d V;
    public final d W;
    public final d X;
    public final d Y;
    public final d Z;
    public final V a0;
    public static final Regex b0;
    public final KeFilesUploadUseCase r;
    public final e s;
    public final WriteType t;
    public final String u;
    public String v;
    public CafeInfo w;
    public Member x;
    public List y;
    public ArticleForModify z;

    static {
        CafeWriteArticleViewModel.Companion = new J(null);
        CafeWriteArticleViewModel.$stable = 8;
        CafeWriteArticleViewModel.b0 = new Regex("http[s]?://");
    }

    public CafeWriteArticleViewModel(KeFilesUploadUseCase keFilesUploadUseCase0, e e0, WriteType writeType0, String s, String s1, Article article0) {
        A.checkNotNullParameter(keFilesUploadUseCase0, "keFilesUploadUseCase");
        A.checkNotNullParameter(e0, "repository");
        A.checkNotNullParameter(writeType0, "writeType");
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        super(null, 1, null);
        this.r = keFilesUploadUseCase0;
        this.s = e0;
        this.t = writeType0;
        this.u = s;
        this.v = "";
        this.y = h0.emptyList();
        this.D = -1L;
        this.E = CafeFlow.Companion.stateFlow(Mode.Editable);
        this.F = CafeFlow.Companion.stateFlow(Boolean.FALSE);
        this.G = CafeFlow.Companion.stateFlow("");
        this.H = CafeFlow.Companion.stateFlow();
        ColorType colorType0 = ColorType.CLEAR;
        this.I = CafeFlow.Companion.stateFlow(colorType0);
        this.J = CafeFlow.Companion.stateFlow();
        this.K = CafeFlow.Companion.stateFlow(0);
        this.L = "";
        this.M = CafeFlow.Companion.stateFlow(net.daum.android.cafe.activity.write.article.d.INSTANCE);
        X x0 = new X();
        this.O = x0;
        this.P = x0;
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.T = 0x1400000;
        d d0 = new d();
        this.U = d0;
        this.V = new d();
        d d1 = new d();
        this.W = d1;
        this.X = new d();
        d d2 = new d();
        this.Y = d2;
        this.Z = new d();
        V v0 = new V();
        v0.addSource(x0, new M(new v(v0, 3)));
        this.a0 = v0;
        d0.postValue(LoadingStatus.Loading);
        switch(L.$EnumSwitchMapping$0[writeType0.ordinal()]) {
            case 1: {
                ((w)e0).getBoardList(s, new H(this, s1, 0), new I(this, 2));
                return;
            }
            case 2: {
                if(article0 == null) {
                    d1.postValue(new Exception("Wrong value"));
                    d2.call();
                    return;
                }
                ((w)e0).getArticleForModify(s, s1, String.valueOf(article0.getDataid()), new H(this, article0, 2), new I(this, 3));
                return;
            }
            case 3: {
                if(article0 != null) {
                    d0.postValue(LoadingStatus.End);
                    this.A = article0;
                    CafeInfo cafeInfo0 = article0.getCafeInfo();
                    A.checkNotNullExpressionValue(cafeInfo0, "getCafeInfo(...)");
                    Member member0 = article0.getMember();
                    A.checkNotNullExpressionValue(member0, "getMember(...)");
                    this.b(cafeInfo0, member0);
                    String s2 = "RE:" + article0.getPlainTextOfName();
                    boolean z = article0.getNameBold();
                    ColorType colorType1 = ColorType.Companion.getTypeByString(article0.getNameColor());
                    if(colorType1 != null) {
                        colorType0 = colorType1;
                    }
                    CafeStateViewModel.launch$default(this, null, new CafeWriteArticleViewModel.setSubject.1(this, s2, null), 1, null);
                    this.setSubjectBold(z);
                    this.setSubjectColor(colorType0);
                    Board board0 = article0.getBoard();
                    A.checkNotNullExpressionValue(board0, "getBoard(...)");
                    CafeWriteArticleViewModel.requestSelected$default(this, board0, null, 2, null);
                    return;
                }
                return;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void _setContentForOnlyUseDebug(String s) {
        A.checkNotNullParameter(s, "editorCDM");
        CafeStateViewModel.launch$default(this, null, new CafeWriteArticleViewModel.setContent.1(this, s, null), 1, null);
    }

    public static final boolean access$isPostProgressing(CafeWriteArticleViewModel cafeWriteArticleViewModel0) {
        return !A.areEqual(((i)cafeWriteArticleViewModel0.M).getValue(), net.daum.android.cafe.activity.write.article.d.INSTANCE);
    }

    public static final void access$onSingleItemUploaded(CafeWriteArticleViewModel cafeWriteArticleViewModel0, Success fileUploadStatusModel$Success0, String s) {
        cafeWriteArticleViewModel0.getClass();
        if(fileUploadStatusModel$Success0 instanceof Video) {
            VideoInfoResultModel videoInfoResultModel0 = (VideoInfoResultModel)((Video)fileUploadStatusModel$Success0).getUploadInfo().getData();
            cafeWriteArticleViewModel0.c(new UploadableVideo(videoInfoResultModel0.getVid(), videoInfoResultModel0.getRepresentThumbnail(), fileUploadStatusModel$Success0.getSrc(), videoInfoResultModel0.getDurationSec()));
            return;
        }
        if(fileUploadStatusModel$Success0 instanceof File) {
            cafeWriteArticleViewModel0.c(new UploadableFile(fileUploadStatusModel$Success0.getSrc(), ((File)fileUploadStatusModel$Success0).getResult().getFileSize().getService(), ((File)fileUploadStatusModel$Success0).getResult().getProperty().getContentType()));
            return;
        }
        if(!(fileUploadStatusModel$Success0 instanceof Image)) {
            throw new NoWhenBranchMatchedException();
        }
        cafeWriteArticleViewModel0.c(new UploadableImage(s, ((Image)fileUploadStatusModel$Success0).getResult().getHttps().getImage(), ((Image)fileUploadStatusModel$Success0).getResult().getFileSize().getService(), ((Image)fileUploadStatusModel$Success0).getResult().getProperty().getContentType()));
    }

    public static final void access$updateSettingIfNeed(CafeWriteArticleViewModel cafeWriteArticleViewModel0, Board board0) {
        if(cafeWriteArticleViewModel0.t != WriteType.Modify) {
            cafeWriteArticleViewModel0.getSetting().change(board0);
            cafeWriteArticleViewModel0.getSetting().getSearchOpen();
            cafeWriteArticleViewModel0.T = 0x1400000;
        }
    }

    public final N0 applySelected(Board board0, String s) {
        A.checkNotNullParameter(board0, "board");
        A.checkNotNullParameter(s, "headCount");
        return CafeStateViewModel.launch$default(this, null, new p(this, s, null) {
            final Board $board;
            final String $headCount;
            boolean Z$0;
            int label;

            {
                this.$board = board0;
                CafeWriteArticleViewModel.this = cafeWriteArticleViewModel0;
                this.$headCount = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.write.article.CafeWriteArticleViewModel.applySelected.1(this.$board, CafeWriteArticleViewModel.this, this.$headCount, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.write.article.CafeWriteArticleViewModel.applySelected.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                boolean z1;
                boolean z;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        String s = CafeWriteArticleViewModel.this.getMember().getUserid();
                        z = A.areEqual(this.$board.getUserid(), s);
                        if(CafeWriteArticleViewModel.this.getWriteType() != WriteType.Modify && !z && !CafeWriteArticleViewModel.this.getMember().isAdmin()) {
                            Member member0 = CafeWriteArticleViewModel.this.getMember();
                            if(!d0.INSTANCE.hasModifyPerm(member0)) {
                                this.Z$0 = false;
                                this.label = 1;
                                if(CafeWriteArticleViewModel.this.emit(CafeWriteArticleViewModel.this.getSubjectBold(), O7.a.boxBoolean(false), this) == object1) {
                                    return object1;
                                }
                                z1 = false;
                                goto label_17;
                            }
                        }
                        goto label_26;
                    }
                    case 1: {
                        z1 = this.Z$0;
                        r.throwOnFailure(object0);
                    label_17:
                        this.Z$0 = z1;
                        this.label = 2;
                        if(CafeWriteArticleViewModel.this.emit(CafeWriteArticleViewModel.this.getSubjectColor(), ColorType.CLEAR, this) == object1) {
                            return object1;
                        }
                        z = z1;
                        goto label_26;
                    }
                    case 2: {
                        z1 = this.Z$0;
                        r.throwOnFailure(object0);
                        z = z1;
                    label_26:
                        CafeWriteArticleViewModel.this.O.setValue(this.$board);
                        this.Z$0 = z;
                        this.label = 3;
                        if(CafeWriteArticleViewModel.this.emit(CafeWriteArticleViewModel.this.getSelectedHead(), this.$headCount, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                CafeWriteArticleViewModel.access$updateSettingIfNeed(CafeWriteArticleViewModel.this, this.$board);
                return kotlin.L.INSTANCE;
            }
        }, 1, null);
    }

    public final void b(CafeInfo cafeInfo0, Member member0) {
        this.w = cafeInfo0;
        this.x = member0;
        Setting setting0 = Setting.Companion.newInstance(cafeInfo0.getPublic());
        setting0.setReply(this.t == WriteType.Reply);
        this.setSetting(setting0);
        String s = cafeInfo0.getGrpid();
        A.checkNotNullExpressionValue(s, "getGrpid(...)");
        this.v = s;
        this.updateDraftsCount$app_prodRelease();
    }

    public final void c(CafeAttachUploadable cafeAttachUploadable0) {
        if(cafeAttachUploadable0 instanceof UploadableFile) {
            this.Q.add(cafeAttachUploadable0);
            return;
        }
        if(cafeAttachUploadable0 instanceof UploadableImage) {
            this.R.add(cafeAttachUploadable0);
            return;
        }
        if(cafeAttachUploadable0 instanceof UploadableVideo) {
            this.S.add(cafeAttachUploadable0);
        }
    }

    public final N0 cancelProgress() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                CafeWriteArticleViewModel.this = cafeWriteArticleViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.write.article.CafeWriteArticleViewModel.cancelProgress.1(CafeWriteArticleViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.write.article.CafeWriteArticleViewModel.cancelProgress.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        N0 n00 = CafeWriteArticleViewModel.this.N;
                        if(n00 != null) {
                            this.label = 1;
                            if(Q0.cancelAndJoin(n00, this) == object1) {
                                return object1;
                            }
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                CafeWriteArticleViewModel.this.N = null;
                CafeWriteArticleViewModel.this.tryEmit(CafeWriteArticleViewModel.this.getPostProgressFlow(), net.daum.android.cafe.activity.write.article.d.INSTANCE);
                return kotlin.L.INSTANCE;
            }
        }, 1, null);
    }

    public static String d(String s) {
        return N.replace$default(CafeWriteArticleViewModel.b0.replaceFirst(s, ""), "?download", "", false, 4, null);
    }

    public final List getBoards() {
        return this.y;
    }

    public final CafeInfo getCafeInfo() {
        CafeInfo cafeInfo0 = this.w;
        if(cafeInfo0 != null) {
            return cafeInfo0;
        }
        A.throwUninitializedPropertyAccessException("cafeInfo");
        return null;
    }

    public final t getCdmJson() {
        return this.J;
    }

    public final int getCurrentAttachCount(KeditorUploadableType keditorUploadableType0, List list0) {
        A.checkNotNullParameter(keditorUploadableType0, "type");
        A.checkNotNullParameter(list0, "localUploadableItems");
        switch(L.$EnumSwitchMapping$1[keditorUploadableType0.ordinal()]) {
            case 1: {
                return s.filterImageUploadable(list0).size() + this.R.size();
            }
            case 2: {
                int v = this.S.size();
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: list0) {
                    if(object0 instanceof VideoItem) {
                        arrayList0.add(object0);
                    }
                }
                return arrayList0.size() + v;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final int getCurrentAttachCountWhileEditing(KeditorUploadableType keditorUploadableType0, List list0, List list1) {
        ArrayList arrayList0;
        A.checkNotNullParameter(keditorUploadableType0, "type");
        Iterable iterable0 = B.join(list0, list1);
        List list2 = new ArrayList();
        for(Object object0: iterable0) {
            if(((Uploadable)object0).getLocation() != Location.UPLOADED) {
                ((ArrayList)list2).add(object0);
            }
        }
        if(keditorUploadableType0 == KeditorUploadableType.IMAGE) {
            list2 = s.filterImageUploadable(list2);
        }
    alab1:
        switch(L.$EnumSwitchMapping$1[keditorUploadableType0.ordinal()]) {
            case 1: {
                arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.R, 10));
                for(Object object1: this.R) {
                    arrayList0.add(CafeWriteArticleViewModel.d(((UploadableImage)object1).getImgUrl()));
                }
                break;
            }
            case 2: {
                arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.S, 10));
                Iterator iterator2 = this.S.iterator();
                while(true) {
                    if(!iterator2.hasNext()) {
                        break alab1;
                    }
                    Object object2 = iterator2.next();
                    arrayList0.add(CafeWriteArticleViewModel.d(((UploadableVideo)object2).getSource()));
                }
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        for(Object object3: iterable0) {
            String s = ((Uploadable)object3).getPath();
            String s1 = s == null ? null : CafeWriteArticleViewModel.d(s);
            if(s1 != null) {
                linkedHashSet0.add(s1);
            }
        }
        return list2.size() + s0.intersect(arrayList0, linkedHashSet0).size();
    }

    public final t getDraftsCount() {
        return this.K;
    }

    public final t getEditMode() {
        return this.E;
    }

    public final d getEventApiError() {
        return this.W;
    }

    public final d getEventAskChangeBoard() {
        return this.Z;
    }

    public final d getEventComplete() {
        return this.Y;
    }

    public final d getEventDraft() {
        return this.X;
    }

    public final d getEventLoadingStatus() {
        return this.U;
    }

    public final d getEventValidation() {
        return this.V;
    }

    public final boolean getHasOldDraftArticles() {
        return this.B;
    }

    public final V getHeads() {
        return this.a0;
    }

    public final String getInputSubjectText() {
        return this.L;
    }

    public final Member getMember() {
        Member member0 = this.x;
        if(member0 != null) {
            return member0;
        }
        A.throwUninitializedPropertyAccessException("member");
        return null;
    }

    public final t getPostProgressFlow() {
        return this.M;
    }

    public final S getSelectedBoard() {
        return this.P;
    }

    public final t getSelectedHead() {
        return this.H;
    }

    public final Setting getSetting() {
        Setting setting0 = this.C;
        if(setting0 != null) {
            return setting0;
        }
        A.throwUninitializedPropertyAccessException("setting");
        return null;
    }

    public final t getSubjectBold() {
        return this.F;
    }

    public final t getSubjectColor() {
        return this.I;
    }

    public final t getSubjectText() {
        return this.G;
    }

    public final int getTotalAttachFileBytes() {
        return this.T;
    }

    public final WriteType getWriteType() {
        return this.t;
    }

    public final boolean isAlbumBoard() {
        Board board0 = (Board)this.P.getValue();
        return board0 != null && board0.isAlbumBoard();
    }

    public final boolean isBoardManagerOrAdmin() {
        if(this.x == null) {
            return false;
        }
        if(!this.getMember().isAdmin()) {
            String s = this.getMember().getUserid();
            Board board0 = (Board)this.P.getValue();
            if(!A.areEqual(s, (board0 == null ? null : board0.getUserid()))) {
                Member member0 = this.getMember();
                return d0.INSTANCE.hasModifyPerm(member0);
            }
        }
        return true;
    }

    public final boolean isTempSave() {
        int v = 0;
        if(this.t == WriteType.Modify) {
            ArticleForModify articleForModify0 = this.z;
            if(articleForModify0 != null) {
                v = articleForModify0.isScrapped();
            }
        }
        return v ^ 1;
    }

    public final void postArticle(String s) {
        A.checkNotNullParameter(s, "cdmJson");
        this.U.postValue(LoadingStatus.Loading);
        A0 a00 = B0.Companion;
        com.google.gson.d d0 = new com.google.gson.d();
        WriteArticleRequest writeArticleRequest0 = new WriteArticleRequest(null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFFFF, null);
        writeArticleRequest0.setting(this.getSetting());
        String s1 = this.getCafeInfo().getGrpcode();
        A.checkNotNullExpressionValue(s1, "getGrpcode(...)");
        writeArticleRequest0.setGrpCode(s1);
        Board board0 = (Board)this.P.getValue();
        String s2 = board0 == null ? null : board0.getFldid();
        A.checkNotNull(s2);
        writeArticleRequest0.setFldId(s2);
        writeArticleRequest0.setHeadCont(((String)((i)this.H).getValue()));
        writeArticleRequest0.setSubject(this.L);
        writeArticleRequest0.setSubjectBold(((Boolean)((i)this.F).getValue()).booleanValue());
        ColorType colorType0 = (ColorType)((i)this.I).getValue();
        writeArticleRequest0.setSubjectFontColor((colorType0 == ColorType.CLEAR ? "" : colorType0.getColorCode()));
        writeArticleRequest0.setEditorCdm(s);
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.Q, 10));
        for(Object object0: this.Q) {
            arrayList0.add(new AttachFile(((UploadableFile)object0).getSrc(), ((UploadableFile)object0).getMimeType()));
        }
        writeArticleRequest0.setAttachFiles(arrayList0);
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(this.R, 10));
        for(Object object1: this.R) {
            arrayList1.add(new ImageFile(((UploadableImage)object1).getFileName(), ((UploadableImage)object1).getImgUrl(), ((UploadableImage)object1).getImgSize(), ((UploadableImage)object1).getMimeType()));
        }
        writeArticleRequest0.setImageFiles(arrayList1);
        ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(this.S, 10));
        for(Object object2: this.S) {
            arrayList2.add(new MovieFile(((UploadableVideo)object2).getMovieKey(), ((UploadableVideo)object2).getMovieImgUrl(), ((UploadableVideo)object2).getPlaytime()));
        }
        writeArticleRequest0.setMovieFiles(arrayList2);
        int[] arr_v = L.$EnumSwitchMapping$0;
        WriteType writeType0 = this.t;
        switch(arr_v[writeType0.ordinal()]) {
            case 1: {
                break;
            }
            case 2: {
                ArticleForModify articleForModify0 = this.z;
                A.checkNotNull(articleForModify0);
                writeArticleRequest0.setDataId(String.valueOf(articleForModify0.dataid));
                break;
            }
            case 3: {
                A.checkNotNull(this.A);
                writeArticleRequest0.setParentDataId(String.valueOf(this.A.getDataid()));
                A.checkNotNull(this.A);
                writeArticleRequest0.setParentBbsDepth(this.A.getBbsdepth());
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        String s3 = d0.toJson(writeArticleRequest0);
        A.checkNotNullExpressionValue(s3, "toJson(...)");
        B0 b00 = a00.create(s3, j0.Companion.parse("application/json; charset=utf-8"));
        I i0 = new I(this, 5);
        I i1 = new I(this, 6);
        e e0 = this.s;
        switch(arr_v[writeType0.ordinal()]) {
            case 2: {
                ((w)e0).modify(b00, i0, i1);
                return;
            }
            case 1: 
            case 3: {
                ((w)e0).post(b00, i0, i1);
                return;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void removeNotAttachedItem(List list0) {
        A.checkNotNullParameter(list0, "allUploadableItems");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            if(object0 instanceof FileItem) {
                arrayList0.add(object0);
            }
        }
        ArrayList arrayList1 = this.Q;
        ArrayList arrayList2 = new ArrayList();
        Iterator iterator1 = arrayList1.iterator();
        while(true) {
            Object object1 = null;
            if(!iterator1.hasNext()) {
                break;
            }
            Object object2 = iterator1.next();
            UploadableFile uploadableFile0 = (UploadableFile)object2;
            for(Object object3: arrayList0) {
                if(A.areEqual(CafeWriteArticleViewModel.d(((FileItem)object3).getSrc()), CafeWriteArticleViewModel.d(uploadableFile0.getSrc()))) {
                    object1 = object3;
                    break;
                }
                if(false) {
                    break;
                }
            }
            if(object1 != null) {
                arrayList2.add(object2);
            }
        }
        net.daum.android.cafe.extension.J.reset(arrayList1, arrayList2);
        List list1 = s.filterImageUploadable(list0);
        ArrayList arrayList3 = this.R;
        ArrayList arrayList4 = new ArrayList();
        for(Object object4: arrayList3) {
            UploadableImage uploadableImage0 = (UploadableImage)object4;
            for(Object object5: list1) {
                String s = CafeWriteArticleViewModel.b0.replaceFirst(uploadableImage0.getImgUrl(), "");
                String s1 = ((ImageUploadable)object5).getSrc();
                if(!A.areEqual(s, CafeWriteArticleViewModel.b0.replaceFirst(s1, ""))) {
                    continue;
                }
                goto label_41;
            }
            object5 = null;
        label_41:
            if(object5 != null) {
                arrayList4.add(object4);
            }
        }
        net.daum.android.cafe.extension.J.reset(arrayList3, arrayList4);
        ArrayList arrayList5 = new ArrayList();
        for(Object object6: list0) {
            if(object6 instanceof VideoItem) {
                arrayList5.add(object6);
            }
        }
        ArrayList arrayList6 = this.S;
        ArrayList arrayList7 = new ArrayList();
        for(Object object7: arrayList6) {
            UploadableVideo uploadableVideo0 = (UploadableVideo)object7;
            for(Object object8: arrayList5) {
                if(!A.areEqual(((VideoItem)object8).getUrl(), uploadableVideo0.getSource())) {
                    continue;
                }
                goto label_64;
            }
            object8 = null;
        label_64:
            if(object8 != null) {
                arrayList7.add(object7);
            }
        }
        net.daum.android.cafe.extension.J.reset(arrayList6, arrayList7);
    }

    public final void requestPostDraft(String s, boolean z) {
        boolean z1;
        A.checkNotNullParameter(s, "cdmJson");
        com.google.gson.d d0 = new com.google.gson.d();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.Q, 10));
        for(Object object0: this.Q) {
            arrayList0.add(new AttachFileFromDraft(0, "", ((UploadableFile)object0).getSize(), "", ((UploadableFile)object0).getSrc()));
        }
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(this.R, 10));
        for(Object object1: this.R) {
            arrayList1.add(new ImageFileFromDraft(0, ((UploadableImage)object1).getFileName(), ((UploadableImage)object1).getImgSize(), "", ((UploadableImage)object1).getImgUrl(), 0, 0));
        }
        ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(this.S, 10));
        Iterator iterator2 = this.S.iterator();
        while(true) {
            z1 = false;
            if(!iterator2.hasNext()) {
                break;
            }
            Object object2 = iterator2.next();
            arrayList2.add(new MovieFileFromDraft(0, ((UploadableVideo)object2).getMovieKey(), ((UploadableVideo)object2).getMovieImgUrl(), ((UploadableVideo)object2).getPlaytime()));
        }
        String s1 = d0.toJson(new AddedFilesFromDraft(arrayList0, arrayList1, arrayList2));
        A.checkNotNull(s1);
        Content content0 = new Content(s, s1);
        if(Long.compare(this.D, 0L) > 0) {
            z1 = true;
        }
        else if(this.t == WriteType.Modify || this.t != WriteType.Write) {
            z1 = true;
        }
        PostDraftRequest postDraftRequest0 = new PostDraftRequest(content0, z1, this.L);
        String s2 = new com.google.gson.d().toJson(postDraftRequest0);
        A.checkNotNullExpressionValue(s2, "toJson(...)");
        j0 j00 = j0.Companion.parse("application/json; charset=utf-8");
        B0 b00 = B0.Companion.create(s2, j00);
        I i0 = new I(this, 7);
        long v = this.D;
        e e0 = this.s;
        if(Long.compare(v, 0L) > 0) {
            ((w)e0).modifyDraft(this.v, v, b00, new G(this, z, 1), i0);
            return;
        }
        ((w)e0).postDraft(this.v, b00, new G(this, z, 0), i0);
    }

    public final void requestSelected(Board board0, String s) {
        A.checkNotNullParameter(board0, "board");
        A.checkNotNullParameter(s, "headCount");
        Board board1 = (Board)this.P.getValue();
        if(A.areEqual(board0.getFldid(), (board1 == null ? null : board1.getFldid()))) {
            return;
        }
        this.U.postValue(LoadingStatus.Loading);
        String s1 = board0.getFldid();
        A.checkNotNullExpressionValue(s1, "getFldid(...)");
        H h0 = new H(this, s, 1);
        I i0 = new I(this, 4);
        ((w)this.s).getBoardInfo(this.u, s1, h0, i0);
    }

    public static void requestSelected$default(CafeWriteArticleViewModel cafeWriteArticleViewModel0, Board board0, String s, int v, Object object0) {
        if((v & 2) != 0) {
            s = "";
        }
        cafeWriteArticleViewModel0.requestSelected(board0, s);
    }

    public final void setDraftAddedFiles(AddedFilesFromDraft addedFilesFromDraft0) {
        A.checkNotNullParameter(addedFilesFromDraft0, "addedFilesFromDraft");
        ArrayList arrayList0 = this.Q;
        arrayList0.clear();
        ArrayList arrayList1 = this.R;
        arrayList1.clear();
        ArrayList arrayList2 = this.S;
        arrayList2.clear();
        ArticleForModify articleForModify0 = this.z;
        if(articleForModify0 != null) {
            articleForModify0.addfiles = null;
        }
        for(Object object0: addedFilesFromDraft0.getFiles()) {
            arrayList0.add(UploadableFile.Companion.convertFrom(((AttachFileFromDraft)object0)));
        }
        for(Object object1: addedFilesFromDraft0.getImages()) {
            arrayList1.add(UploadableImage.Companion.convertFrom(((ImageFileFromDraft)object1)));
        }
        for(Object object2: addedFilesFromDraft0.getVideos()) {
            arrayList2.add(UploadableVideo.Companion.convertFrom(((MovieFileFromDraft)object2)));
        }
    }

    public final void setDraftId(long v) {
        this.D = v;
    }

    public final void setHasOldDraftArticles(boolean z) {
        this.B = z;
    }

    public final void setInputSubjectText(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.L = s;
    }

    public final void setOldDraftAddedFiles(WriteArticleEntity writeArticleEntity0) {
        A.checkNotNullParameter(writeArticleEntity0, "writeArticleEntry");
        ArrayList arrayList0 = this.Q;
        arrayList0.clear();
        ArrayList arrayList1 = this.R;
        arrayList1.clear();
        ArrayList arrayList2 = this.S;
        arrayList2.clear();
        ArticleForModify articleForModify0 = this.z;
        if(articleForModify0 != null) {
            articleForModify0.addfiles = null;
        }
        List list0 = writeArticleEntity0.getWritableDataInfoList();
        A.checkNotNullExpressionValue(list0, "getWritableDataInfoList(...)");
        for(Object object0: list0) {
            WritableData writableData0 = ((WritableDataInfo)object0).getWritableData();
            if(writableData0 instanceof AttachableFile) {
                arrayList0.add(UploadableFile.Companion.convertFrom(((AttachableFile)writableData0)));
            }
            else if(writableData0 instanceof AttachableImage) {
                arrayList1.add(UploadableImage.Companion.convertFrom(((AttachableImage)writableData0)));
            }
            else if(writableData0 instanceof AttachableVideo) {
                arrayList2.add(UploadableVideo.Companion.convertFrom(((AttachableVideo)writableData0)));
            }
        }
    }

    public final N0 setSelectedHead(String s) {
        A.checkNotNullParameter(s, "head");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $head;
            int label;

            {
                CafeWriteArticleViewModel.this = cafeWriteArticleViewModel0;
                this.$head = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.write.article.CafeWriteArticleViewModel.setSelectedHead.1(CafeWriteArticleViewModel.this, this.$head, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.write.article.CafeWriteArticleViewModel.setSelectedHead.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return CafeWriteArticleViewModel.this.emit(CafeWriteArticleViewModel.this.getSelectedHead(), this.$head, this) == object1 ? object1 : kotlin.L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return kotlin.L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final void setSetting(Setting setting0) {
        A.checkNotNullParameter(setting0, "setting");
        this.C = setting0;
        setting0.getSearchOpen();
        this.T = 0x1400000;
    }

    public final N0 setSubjectBold(boolean z) {
        return CafeStateViewModel.launch$default(this, null, new p(z, null) {
            final boolean $b;
            int label;

            {
                CafeWriteArticleViewModel.this = cafeWriteArticleViewModel0;
                this.$b = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.write.article.CafeWriteArticleViewModel.setSubjectBold.1(CafeWriteArticleViewModel.this, this.$b, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.write.article.CafeWriteArticleViewModel.setSubjectBold.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return CafeWriteArticleViewModel.this.emit(CafeWriteArticleViewModel.this.getSubjectBold(), O7.a.boxBoolean(this.$b), this) == object1 ? object1 : kotlin.L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return kotlin.L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 setSubjectColor(ColorType colorType0) {
        A.checkNotNullParameter(colorType0, "colorType");
        return CafeStateViewModel.launch$default(this, null, new p(colorType0, null) {
            final ColorType $colorType;
            int label;

            {
                CafeWriteArticleViewModel.this = cafeWriteArticleViewModel0;
                this.$colorType = colorType0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.write.article.CafeWriteArticleViewModel.setSubjectColor.1(CafeWriteArticleViewModel.this, this.$colorType, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.write.article.CafeWriteArticleViewModel.setSubjectColor.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return CafeWriteArticleViewModel.this.emit(CafeWriteArticleViewModel.this.getSubjectColor(), this.$colorType, this) == object1 ? object1 : kotlin.L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return kotlin.L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final void updateDraftsCount$app_prodRelease() {
        String s = this.v;
        I i0 = new I(this, 0);
        I i1 = new I(this, 1);
        ((w)this.s).loadDraftList(s, i0, i1);
    }

    public final void uploadItems(List list0, c c0) {
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(c0, "action");
        N0 n00 = CafeStateViewModel.launch$default(this, null, new p(list0, c0, null) {
            final c $action;
            final List $items;
            int label;

            {
                CafeWriteArticleViewModel.this = cafeWriteArticleViewModel0;
                this.$items = list0;
                this.$action = c0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.write.article.CafeWriteArticleViewModel.uploadItems.1(CafeWriteArticleViewModel.this, this.$items, this.$action, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.write.article.CafeWriteArticleViewModel.uploadItems.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        if(CafeWriteArticleViewModel.access$isPostProgressing(CafeWriteArticleViewModel.this)) {
                            return kotlin.L.INSTANCE;
                        }
                        PhotoSize photoSize0 = CafeWriteArticleViewModel.this.getSetting().getPhotoSize();
                        m m0 = new m(CafeWriteArticleViewModel.this.u);
                        this.label = 1;
                        object0 = CafeWriteArticleViewModel.this.r.uploadFiles(this.$items, photoSize0, m0, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        r.throwOnFailure(object0);
                        return kotlin.L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                CafeWriteArticleViewModel.uploadItems.1.1 cafeWriteArticleViewModel$uploadItems$1$10 = new CafeWriteArticleViewModel.uploadItems.1.1(CafeWriteArticleViewModel.this, this.$action);
                this.label = 2;
                return ((h)object0).collect(cafeWriteArticleViewModel$uploadItems$1$10, this) == object1 ? object1 : kotlin.L.INSTANCE;
            }
        }, 1, null);
        n00.invokeOnCompletion(new v(this, 2));
        this.N = n00;
    }
}

