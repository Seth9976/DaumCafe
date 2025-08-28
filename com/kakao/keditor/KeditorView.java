package com.kakao.keditor;

import U7.a;
import U7.p;
import Z7.B;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalFocusChangeListener;
import android.widget.EditText;
import androidx.lifecycle.F;
import androidx.lifecycle.G;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.i;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.Y0;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.o0;
import androidx.recyclerview.widget.z1;
import com.google.common.base.z;
import com.google.gson.e;
import com.kakao.common.view.SoftInputKt;
import com.kakao.common.view.SoftInputWindowFrameDetector;
import com.kakao.keditor.cdm.CDM.Item;
import com.kakao.keditor.cdm.CDM;
import com.kakao.keditor.cdm.CDMKt;
import com.kakao.keditor.config.KeditorConfigKt;
import com.kakao.keditor.delegate.InputMethodRequest.Hide;
import com.kakao.keditor.delegate.InputMethodRequest.Show;
import com.kakao.keditor.delegate.InputMethodRequest;
import com.kakao.keditor.delegate.JsonConverterKt;
import com.kakao.keditor.exception.InvalidInputException;
import com.kakao.keditor.exception.MissingJsonConverterException;
import com.kakao.keditor.exception.NotMatchedModelException;
import com.kakao.keditor.internal.KeditorAdapter;
import com.kakao.keditor.plugin.ActivityResultHandler;
import com.kakao.keditor.plugin.HasItemDecoration;
import com.kakao.keditor.plugin.attrs.Alignment.Justify;
import com.kakao.keditor.plugin.attrs.Alignment.Left;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.item.Aligned;
import com.kakao.keditor.plugin.attrs.item.HasExtraUploadable;
import com.kakao.keditor.plugin.attrs.item.Location;
import com.kakao.keditor.plugin.attrs.item.NoUpdateWhenAlignmentChanged;
import com.kakao.keditor.plugin.attrs.item.NoUpdateWhenGotFocus;
import com.kakao.keditor.plugin.attrs.item.RepresentativeImageProvider;
import com.kakao.keditor.plugin.attrs.item.Styled;
import com.kakao.keditor.plugin.attrs.item.Uploadable;
import com.kakao.keditor.plugin.itemspec.ItemSpecs;
import com.kakao.keditor.plugin.itemspec.ModelConverter;
import com.kakao.keditor.plugin.itemspec.RenderingRequestHandler.DefaultImpls;
import com.kakao.keditor.plugin.itemspec.RootItemSpec;
import com.kakao.keditor.plugin.itemspec.grammarcheck.GrammarViewRequest;
import com.kakao.keditor.plugin.itemspec.paragraph.GrammarCheckTextItem;
import com.kakao.keditor.plugin.itemspec.paragraph.ParagraphItem.Companion;
import com.kakao.keditor.plugin.itemspec.paragraph.ParagraphItem;
import com.kakao.keditor.plugin.itemspec.paragraph.ParagraphItemKt;
import com.kakao.keditor.plugin.itemspec.paragraph.SingleTextItem;
import com.kakao.keditor.plugin.itemspec.paragraph.TextItem;
import com.kakao.keditor.plugin.itemspec.unsupport.UnSupportedItem;
import com.kakao.keditor.plugin.pluginspec.PluginSpec;
import com.kakao.keditor.plugin.pluginspec.PluginSpecRequester;
import com.kakao.keditor.plugin.pluginspec.PluginSpecs;
import com.kakao.keditor.request.common.ScrollTo;
import com.kakao.keditor.standard.IntStandardKt;
import com.kakao.keditor.standard.KeditorStandardKt;
import com.kakao.keditor.standard.ViewStandardKt;
import com.kakao.keditor.toolbar.category.ToolbarCategory.Idle;
import com.kakao.keditor.util.OnClickBetweenViewListener.OnClickListener;
import com.kakao.keditor.util.OnClickBetweenViewListener;
import com.kakao.keditor.util.eventbus.ItemSpecRequest.FocusCategory;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.ToolbarRequest.FocusChanged;
import com.kakao.keditor.util.eventbus.ToolbarRequest.InitToolbar;
import com.kakao.keditor.util.eventbus.ViewRequest.AddKeditorItems;
import com.kakao.keditor.util.eventbus.ViewRequest.AdjustItem;
import com.kakao.keditor.util.eventbus.ViewRequest.EditorSortRequest;
import com.kakao.keditor.util.eventbus.ViewRequest.GetFocusedItem;
import com.kakao.keditor.util.eventbus.ViewRequest.InsertKeditorItem;
import com.kakao.keditor.util.eventbus.ViewRequest.MergeText;
import com.kakao.keditor.util.eventbus.ViewRequest.RefreshAll;
import com.kakao.keditor.util.eventbus.ViewRequest.RefreshFocus;
import com.kakao.keditor.util.eventbus.ViewRequest.RefreshPosition;
import com.kakao.keditor.util.eventbus.ViewRequest.RemoveFocusItem;
import com.kakao.keditor.util.eventbus.ViewRequest.RemoveItem;
import com.kakao.keditor.util.eventbus.ViewRequest.ReplaceItems;
import com.kakao.keditor.util.eventbus.ViewRequest.RequestFocus;
import com.kakao.keditor.util.eventbus.ViewRequest.RequestFocusToFirstTextItem;
import com.kakao.keditor.util.eventbus.ViewRequest.ResetAllItems;
import com.kakao.keditor.util.eventbus.ViewRequest.ScrollToSpecificTextIndex;
import com.kakao.keditor.util.eventbus.ViewRequest.UpdateRepresentState;
import com.kakao.keditor.util.eventbus.ViewRequest;
import com.kakao.keditor.widget.KeditorLayoutManager;
import com.kakao.keditor.widget.extention.ItemTouchHelperCallback;
import com.kakao.keditor.widget.extention.KeditorRecyclerView;
import com.squareup.moshi.e0;
import com.squareup.moshi.h0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.collections.i0;
import kotlin.collections.n0;
import kotlin.collections.p0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.r;
import kotlinx.coroutines.V;
import l.w;
import u0.h;

@Metadata(d1 = {"\u0000\u00A2\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001A\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0002\u00D7\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\u0004\b\u0005\u0010\u0006B\u001B\b\u0016\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0007\u00A2\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000B\u001A\u00020\n\u00A2\u0006\u0004\b\u0005\u0010\fJ\u001D\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u0010\u001A\u00020\u000F\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001A\u00020\u00112\u0006\u0010\u0015\u001A\u00020\u0014H\u0016\u00A2\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001A\u00020\u0011\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001C\u001A\u00020\u00112\b\u0010\u001B\u001A\u0004\u0018\u00010\u001AH\u0016\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0015\u0010 \u001A\u00020\u00112\u0006\u0010\u001F\u001A\u00020\u001E\u00A2\u0006\u0004\b \u0010!J\u000F\u0010\"\u001A\u0004\u0018\u00010\u001E\u00A2\u0006\u0004\b\"\u0010#J\r\u0010$\u001A\u00020\u0011\u00A2\u0006\u0004\b$\u0010\u0019J\r\u0010%\u001A\u00020\u0011\u00A2\u0006\u0004\b%\u0010\u0019J\r\u0010&\u001A\u00020\u0011\u00A2\u0006\u0004\b&\u0010\u0019J\r\u0010\'\u001A\u00020\u0011\u00A2\u0006\u0004\b\'\u0010\u0019J\r\u0010(\u001A\u00020\u0011\u00A2\u0006\u0004\b(\u0010\u0019J\r\u0010*\u001A\u00020)\u00A2\u0006\u0004\b*\u0010+J\r\u0010,\u001A\u00020)\u00A2\u0006\u0004\b,\u0010+J\'\u00101\u001A\u00020\u00112\u0006\u0010-\u001A\u00020\n2\u0006\u0010.\u001A\u00020\n2\b\u00100\u001A\u0004\u0018\u00010/\u00A2\u0006\u0004\b1\u00102J\u0011\u00106\u001A\u0004\u0018\u000103H\u0000\u00A2\u0006\u0004\b4\u00105J\u0017\u0010;\u001A\u00020\n2\u0006\u00108\u001A\u000207H\u0000\u00A2\u0006\u0004\b9\u0010:J\u0019\u0010?\u001A\u0004\u0018\u0001072\u0006\u0010<\u001A\u00020\nH\u0000\u00A2\u0006\u0004\b=\u0010>J\u0015\u0010C\u001A\b\u0012\u0004\u0012\u0002070@H\u0000\u00A2\u0006\u0004\bA\u0010BJ\'\u0010G\u001A\u00020\u00112\u0018\u0010F\u001A\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002070E\u0012\u0004\u0012\u00020\u00110D\u00A2\u0006\u0004\bG\u0010HJ\u0013\u0010J\u001A\b\u0012\u0004\u0012\u00020I0E\u00A2\u0006\u0004\bJ\u0010BJ\u0013\u0010L\u001A\b\u0012\u0004\u0012\u00020K0E\u00A2\u0006\u0004\bL\u0010BJ\u0013\u0010M\u001A\b\u0012\u0004\u0012\u00020K0E\u00A2\u0006\u0004\bM\u0010BJ\u0013\u0010N\u001A\b\u0012\u0004\u0012\u00020K0E\u00A2\u0006\u0004\bN\u0010BJ\r\u0010O\u001A\u00020)\u00A2\u0006\u0004\bO\u0010+J\u0013\u0010P\u001A\b\u0012\u0004\u0012\u00020K0E\u00A2\u0006\u0004\bP\u0010BJ\u000F\u0010R\u001A\u0004\u0018\u00010Q\u00A2\u0006\u0004\bR\u0010SJ\r\u0010U\u001A\u00020T\u00A2\u0006\u0004\bU\u0010VJ\r\u0010W\u001A\u00020Q\u00A2\u0006\u0004\bW\u0010SJ9\u0010Z\u001A\u00020\u00112\u0006\u0010X\u001A\u00020T2\"\b\u0002\u0010Y\u001A\u001C\u0012\n\u0012\b\u0012\u0004\u0012\u0002070E\u0012\n\u0012\b\u0012\u0004\u0012\u0002070E\u0018\u00010D\u00A2\u0006\u0004\bZ\u0010[J9\u0010Z\u001A\u00020\u00112\u0006\u0010\\\u001A\u00020Q2\"\b\u0002\u0010]\u001A\u001C\u0012\n\u0012\b\u0012\u0004\u0012\u0002070E\u0012\n\u0012\b\u0012\u0004\u0012\u0002070E\u0018\u00010D\u00A2\u0006\u0004\bZ\u0010^J\u0015\u0010`\u001A\u00020\u00112\u0006\u0010_\u001A\u00020Q\u00A2\u0006\u0004\b`\u0010aJ\r\u0010b\u001A\u00020)\u00A2\u0006\u0004\bb\u0010+J\r\u0010c\u001A\u00020)\u00A2\u0006\u0004\bc\u0010+J\u0013\u0010d\u001A\b\u0012\u0004\u0012\u00020Q0E\u00A2\u0006\u0004\bd\u0010BJ\u0017\u0010i\u001A\u00020)2\u0006\u0010f\u001A\u00020eH\u0000\u00A2\u0006\u0004\bg\u0010hJ\u001C\u0010k\u001A\u00020\n\"\n\b\u0000\u0010j\u0018\u0001*\u000207H\u0086\b\u00A2\u0006\u0004\bk\u0010lJ\u0015\u0010k\u001A\u00020\n2\u0006\u0010n\u001A\u00020m\u00A2\u0006\u0004\bk\u0010oJ\u0017\u0010p\u001A\u00020\u00112\u0006\u0010\u0015\u001A\u00020\u0014H\u0016\u00A2\u0006\u0004\bp\u0010\u0017J\u000F\u0010q\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\bq\u0010\u0019J\u000F\u0010r\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\br\u0010\u0019J\u000F\u0010s\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\bs\u0010\u0019J\u000F\u0010t\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\bt\u0010\u0019J\u000F\u0010u\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\bu\u0010\u0019J\u0017\u0010v\u001A\u00020)2\u0006\u0010<\u001A\u00020\nH\u0002\u00A2\u0006\u0004\bv\u0010wJ\u0019\u0010x\u001A\u00020\u00112\b\u0010\b\u001A\u0004\u0018\u00010\u0007H\u0002\u00A2\u0006\u0004\bx\u0010yJ)\u0010}\u001A\u00020\u00112\u0006\u0010z\u001A\u00020\n2\u0006\u0010{\u001A\u00020\n2\b\b\u0002\u0010|\u001A\u00020)H\u0002\u00A2\u0006\u0004\b}\u0010~J-\u0010\u0081\u0001\u001A\u00020\u00112\u0006\u0010\u007F\u001A\u00020\n2\u0007\u0010\u0080\u0001\u001A\u00020)2\b\b\u0002\u0010|\u001A\u00020)H\u0002\u00A2\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0013\u0010\u0083\u0001\u001A\u00020\u0011H\u0082@\u00A2\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001B\u0010\u0086\u0001\u001A\u00020\n2\u0007\u0010\u0085\u0001\u001A\u00020\nH\u0002\u00A2\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J.\u0010\u008A\u0001\u001A\u00020\u00112\u0006\u0010<\u001A\u00020\n2\u0012\b\u0002\u0010\u0089\u0001\u001A\u000B\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0088\u0001H\u0002\u00A2\u0006\u0006\b\u008A\u0001\u0010\u008B\u0001J\u001C\u0010\u008E\u0001\u001A\u00020\u00112\b\u0010\u008D\u0001\u001A\u00030\u008C\u0001H\u0002\u00A2\u0006\u0006\b\u008E\u0001\u0010\u008F\u0001J\u0011\u0010\u0090\u0001\u001A\u00020\u0011H\u0002\u00A2\u0006\u0005\b\u0090\u0001\u0010\u0019J\u0011\u0010\u0091\u0001\u001A\u00020\u0011H\u0002\u00A2\u0006\u0005\b\u0091\u0001\u0010\u0019J\u001C\u0010\u0094\u0001\u001A\u00020\u00112\b\u0010\u0093\u0001\u001A\u00030\u0092\u0001H\u0002\u00A2\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u0017\u0010\u0096\u0001\u001A\b\u0012\u0004\u0012\u00020K0EH\u0002\u00A2\u0006\u0005\b\u0096\u0001\u0010BJ\u0013\u0010\u0097\u0001\u001A\u0004\u0018\u00010QH\u0002\u00A2\u0006\u0005\b\u0097\u0001\u0010SR\u001B\u0010\u0098\u0001\u001A\u00020\n8\u0006\u00A2\u0006\u000F\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001A\u0005\b\u009A\u0001\u0010lR:\u0010\u009D\u0001\u001A\u0014\u0012\u0005\u0012\u00030\u009B\u0001\u0012\u0004\u0012\u00020\u00110Dj\u0003`\u009C\u00018\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0017\n\u0006\b\u009D\u0001\u0010\u009E\u0001\u001A\u0006\b\u009F\u0001\u0010\u00A0\u0001\"\u0005\b\u00A1\u0001\u0010HR!\u0010\u00A7\u0001\u001A\u00030\u00A2\u00018FX\u0086\u0084\u0002\u00A2\u0006\u0010\n\u0006\b\u00A3\u0001\u0010\u00A4\u0001\u001A\u0006\b\u00A5\u0001\u0010\u00A6\u0001R\'\u0010\u000E\u001A\u00020\r8\u0006@\u0006X\u0086.\u00A2\u0006\u0017\n\u0005\b\u000E\u0010\u00A8\u0001\u001A\u0006\b\u00A9\u0001\u0010\u00AA\u0001\"\u0006\b\u00AB\u0001\u0010\u00AC\u0001R\'\u0010\u0010\u001A\u00020\u000F8\u0006@\u0006X\u0086.\u00A2\u0006\u0017\n\u0005\b\u0010\u0010\u00AD\u0001\u001A\u0006\b\u00AE\u0001\u0010\u00AF\u0001\"\u0006\b\u00B0\u0001\u0010\u00B1\u0001R9\u0010\u00B4\u0001\u001A\u0012\u0012\u0004\u0012\u00020Q\u0012\u0005\u0012\u00030\u00B3\u0001\u0018\u00010\u00B2\u00018\u0000@\u0000X\u0080\u000E\u00A2\u0006\u0018\n\u0006\b\u00B4\u0001\u0010\u00B5\u0001\u001A\u0006\b\u00B6\u0001\u0010\u00B7\u0001\"\u0006\b\u00B8\u0001\u0010\u00B9\u0001R(\u0010\u00BA\u0001\u001A\u00020)8\u0000@\u0000X\u0080\u000E\u00A2\u0006\u0017\n\u0006\b\u00BA\u0001\u0010\u00BB\u0001\u001A\u0005\b\u00BC\u0001\u0010+\"\u0006\b\u00BD\u0001\u0010\u00BE\u0001R!\u0010\u00C3\u0001\u001A\u00030\u00BF\u00018BX\u0082\u0084\u0002\u00A2\u0006\u0010\n\u0006\b\u00C0\u0001\u0010\u00A4\u0001\u001A\u0006\b\u00C1\u0001\u0010\u00C2\u0001R!\u0010\u00C8\u0001\u001A\u00030\u00C4\u00018BX\u0082\u0084\u0002\u00A2\u0006\u0010\n\u0006\b\u00C5\u0001\u0010\u00A4\u0001\u001A\u0006\b\u00C6\u0001\u0010\u00C7\u0001R\u0019\u0010\u00C9\u0001\u001A\u00020\n8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00C9\u0001\u0010\u0099\u0001R\u001E\u0010\u00CB\u0001\u001A\t\u0012\u0005\u0012\u00030\u00CA\u00010@8\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u00CB\u0001\u0010\u00CC\u0001R\u001B\u0010\u00CD\u0001\u001A\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00CD\u0001\u0010\u00CE\u0001R\u001B\u0010\u00CF\u0001\u001A\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00CF\u0001\u0010\u00CE\u0001R\u001C\u0010\u00D1\u0001\u001A\u0005\u0018\u00010\u00D0\u00018\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00D1\u0001\u0010\u00D2\u0001R\u0018\u0010\u00D4\u0001\u001A\u00030\u00D3\u00018\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u00D4\u0001\u0010\u00D5\u0001R\u0019\u0010\u00D6\u0001\u001A\u00020\n8\u0002@\u0002X\u0082\u000E\u00A2\u0006\b\n\u0006\b\u00D6\u0001\u0010\u0099\u0001R\u0018\u0010\u00D8\u0001\u001A\u00030\u00D7\u00018\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u00D8\u0001\u0010\u00D9\u0001R\u0013\u0010\u00DB\u0001\u001A\u00020\n8F\u00A2\u0006\u0007\u001A\u0005\b\u00DA\u0001\u0010lR\u0018\u0010\u00DF\u0001\u001A\u00030\u00DC\u00018@X\u0080\u0004\u00A2\u0006\b\u001A\u0006\b\u00DD\u0001\u0010\u00DE\u0001\u00A8\u0006\u00E0\u0001"}, d2 = {"Lcom/kakao/keditor/KeditorView;", "Lcom/kakao/keditor/widget/extention/KeditorRecyclerView;", "Landroidx/lifecycle/i;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/kakao/keditor/plugin/pluginspec/PluginSpecs;", "pluginSpecs", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "itemSpecs", "Lkotlin/L;", "initWithPlugins", "(Lcom/kakao/keditor/plugin/pluginspec/PluginSpecs;Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;)V", "Landroidx/lifecycle/F;", "owner", "onCreate", "(Landroidx/lifecycle/F;)V", "onUpdateConfigs", "()V", "Landroidx/recyclerview/widget/Y0;", "animator", "setItemAnimator", "(Landroidx/recyclerview/widget/Y0;)V", "Landroid/view/View;", "view", "setHeaderView", "(Landroid/view/View;)V", "getHeaderView", "()Landroid/view/View;", "removeHeaderView", "requestShowInput", "requestHideInput", "setReadOnly", "setRequestOnly", "", "isReadOnly", "()Z", "isRequestOnly", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Ll/w;", "activity$keditor_release", "()Ll/w;", "activity", "Lcom/kakao/keditor/KeditorItem;", "item", "indexOf$keditor_release", "(Lcom/kakao/keditor/KeditorItem;)I", "indexOf", "position", "getItem$keditor_release", "(I)Lcom/kakao/keditor/KeditorItem;", "getItem", "", "allItems$keditor_release", "()Ljava/util/List;", "allItems", "Lkotlin/Function1;", "", "callback", "getItems", "(LU7/l;)V", "Lcom/kakao/keditor/plugin/itemspec/paragraph/GrammarCheckTextItem;", "grammarCheckItems", "Lcom/kakao/keditor/plugin/attrs/item/Uploadable;", "uploadedItems", "uploadFailedItems", "localUploadableItems", "hasLocalUploadableItems", "allUploadableItems", "", "getFirstRepresentableImage", "()Ljava/lang/String;", "Lcom/kakao/keditor/cdm/CDM;", "export", "()Lcom/kakao/keditor/cdm/CDM;", "exportToJson", "input", "interceptor", "load", "(Lcom/kakao/keditor/cdm/CDM;LU7/l;)V", "cdmJson", "interpreter", "(Ljava/lang/String;LU7/l;)V", "savedCdmJson", "loadWithKeepOriginal", "(Ljava/lang/String;)V", "isEmpty", "isModified", "activeAllPluginTypes", "Landroidx/recyclerview/widget/z1;", "viewHolder", "isEnableDragAndDrop$keditor_release", "(Landroidx/recyclerview/widget/z1;)Z", "isEnableDragAndDrop", "T", "getPluginId", "()I", "Lcom/kakao/keditor/plugin/pluginspec/PluginSpec;", "pluginSpec", "(Lcom/kakao/keditor/plugin/pluginspec/PluginSpec;)I", "onDestroy", "registerLifecycleListener", "registerEditorWithSpecs", "unregisterEditor", "initToolbar", "updateDragAndDropEnabled", "isValidPosition", "(I)Z", "readAttributes", "(Landroid/util/AttributeSet;)V", "from", "to", "isEditTextFocused", "onRequestFocus", "(IIZ)V", "itemPosition", "focused", "applyFocusToView", "(IZZ)V", "startViewRequestCollector", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "requestPosition", "getTargetPosition", "(I)I", "Lkotlin/Function0;", "doAfterScroll", "internalSmoothScrollToPosition", "(ILU7/a;)V", "Lcom/kakao/keditor/request/common/ScrollTo;", "request", "scrollTo", "(Lcom/kakao/keditor/request/common/ScrollTo;)V", "refreshFocus", "adjustItems", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "alignment", "setAlignment", "(Lcom/kakao/keditor/plugin/attrs/Alignment;)V", "unzipUploadableItems", "representativeImage", "editorId", "I", "getEditorId", "Lcom/kakao/keditor/delegate/InputMethodRequest;", "Lcom/kakao/keditor/delegate/OnInputMethodRequested;", "onInputMethodRequested", "LU7/l;", "getOnInputMethodRequested", "()LU7/l;", "setOnInputMethodRequested", "Lcom/kakao/common/view/SoftInputWindowFrameDetector;", "softInputDetector$delegate", "Lkotlin/l;", "getSoftInputDetector", "()Lcom/kakao/common/view/SoftInputWindowFrameDetector;", "softInputDetector", "Lcom/kakao/keditor/plugin/pluginspec/PluginSpecs;", "getPluginSpecs", "()Lcom/kakao/keditor/plugin/pluginspec/PluginSpecs;", "setPluginSpecs", "(Lcom/kakao/keditor/plugin/pluginspec/PluginSpecs;)V", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "getItemSpecs", "()Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "setItemSpecs", "(Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;)V", "", "", "editorConfig", "Ljava/util/Map;", "getEditorConfig$keditor_release", "()Ljava/util/Map;", "setEditorConfig$keditor_release", "(Ljava/util/Map;)V", "isFocusBlocked", "Z", "isFocusBlocked$keditor_release", "setFocusBlocked$keditor_release", "(Z)V", "Lcom/kakao/keditor/widget/KeditorLayoutManager;", "keditorLayoutManager$delegate", "getKeditorLayoutManager", "()Lcom/kakao/keditor/widget/KeditorLayoutManager;", "keditorLayoutManager", "Lcom/kakao/keditor/internal/KeditorAdapter;", "keditorAdapter$delegate", "getKeditorAdapter", "()Lcom/kakao/keditor/internal/KeditorAdapter;", "keditorAdapter", "_focusedPosition", "Lcom/kakao/keditor/plugin/ActivityResultHandler;", "ativityResultHandlers", "Ljava/util/List;", "original", "Ljava/lang/String;", "backupRepresentativeImage", "Landroidx/recyclerview/widget/o0;", "itemTouchHelper", "Landroidx/recyclerview/widget/o0;", "Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;", "internalGlobalFocusChangeListener", "Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;", "internalState", "com/kakao/keditor/KeditorView$onClickBetweenViewListener$1", "onClickBetweenViewListener", "Lcom/kakao/keditor/KeditorView$onClickBetweenViewListener$1;", "getFocusedPosition", "focusedPosition", "Lcom/kakao/keditor/KeditorState;", "getState$keditor_release", "()Lcom/kakao/keditor/KeditorState;", "state", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class KeditorView extends KeditorRecyclerView implements i {
    private int _focusedPosition;
    private final List ativityResultHandlers;
    private String backupRepresentativeImage;
    private Map editorConfig;
    private final int editorId;
    private final ViewTreeObserver.OnGlobalFocusChangeListener internalGlobalFocusChangeListener;
    private int internalState;
    private boolean isFocusBlocked;
    public ItemSpecs itemSpecs;
    private o0 itemTouchHelper;
    private final l keditorAdapter$delegate;
    private final l keditorLayoutManager$delegate;
    private final com.kakao.keditor.KeditorView.onClickBetweenViewListener.1 onClickBetweenViewListener;
    private U7.l onInputMethodRequested;
    private String original;
    public PluginSpecs pluginSpecs;
    private final l softInputDetector$delegate;

    public KeditorView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
        this.registerLifecycleListener();
        this.editorId = Keditor.INSTANCE.getIdGenerator$keditor_release().getAndAdd(1);
        this.onInputMethodRequested = new U7.l() {
            {
                KeditorView.this = keditorView0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((InputMethodRequest)object0));
                return L.INSTANCE;
            }

            public final void invoke(InputMethodRequest inputMethodRequest0) {
                A.checkNotNullParameter(inputMethodRequest0, "state");
                if(A.areEqual(inputMethodRequest0, Show.INSTANCE)) {
                    Context context0 = KeditorView.this.getContext();
                    A.checkNotNullExpressionValue(context0, "getContext(...)");
                    SoftInputKt.showSoftInput$default(context0, false, 1, null);
                    return;
                }
                if(A.areEqual(inputMethodRequest0, Hide.INSTANCE)) {
                    Context context1 = KeditorView.this.getContext();
                    A.checkNotNullExpressionValue(context1, "getContext(...)");
                    SoftInputKt.hideSoftInput(context1);
                }
            }
        };
        this.softInputDetector$delegate = n.lazy(new a() {
            {
                KeditorView.this = keditorView0;
                super(0);
            }

            public final SoftInputWindowFrameDetector invoke() {
                return SoftInputWindowFrameDetector.Companion.withRootViewOf(KeditorView.this);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.keditorLayoutManager$delegate = n.lazy(new a() {
            {
                KeditorView.this = keditorView0;
                super(0);
            }

            public final KeditorLayoutManager invoke() {
                Context context0 = KeditorView.this.getContext();
                A.checkNotNullExpressionValue(context0, "getContext(...)");
                return new KeditorLayoutManager(context0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.keditorAdapter$delegate = n.lazy(new a() {
            {
                KeditorView.this = keditorView0;
                super(0);
            }

            public final KeditorAdapter invoke() {
                ItemSpecs itemSpecs0 = KeditorView.this.getItemSpecs();
                com.kakao.keditor.KeditorView.keditorAdapter.2.1 keditorView$keditorAdapter$2$10 = new a() {
                    {
                        KeditorView.this = keditorView0;
                        super(0);
                    }

                    public final Integer invoke() {
                        return KeditorView.access$getInternalState$p(KeditorView.this);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                };
                com.kakao.keditor.KeditorView.keditorAdapter.2.2 keditorView$keditorAdapter$2$20 = new a() {
                    {
                        KeditorView.this = keditorView0;
                        super(0);
                    }

                    public final Integer invoke() {
                        return KeditorView.access$get_focusedPosition$p(KeditorView.this);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                };
                return new KeditorAdapter(KeditorView.this.getEditorId(), itemSpecs0, keditorView$keditorAdapter$2$10, keditorView$keditorAdapter$2$20);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this._focusedPosition = -1;
        this.ativityResultHandlers = new ArrayList();
        this.internalGlobalFocusChangeListener = new com.kakao.keditor.a(this);
        this.internalState = 1;
        com.kakao.keditor.KeditorView.onClickBetweenViewListener.1 keditorView$onClickBetweenViewListener$10 = new OnClickListener() {
            {
                KeditorView.this = keditorView0;
                super();
            }

            @Override  // com.kakao.keditor.util.OnClickBetweenViewListener$OnClickListener
            public void onClickBetweenArea(RecyclerView recyclerView0, z1 z10, z1 z11) {
                A.checkNotNullParameter(recyclerView0, "rv");
                A.checkNotNullParameter(z10, "aboveVh");
                A.checkNotNullParameter(z11, "belowVh");
                if(!KeditorView.this.isReadOnly() && !KeditorView.this.isRequestOnly()) {
                    int v = KeditorView.access$getKeditorAdapter(KeditorView.this).itemIndexAt(z10.getAdapterPosition());
                    int v1 = KeditorView.access$getKeditorAdapter(KeditorView.this).itemIndexAt(z11.getAdapterPosition());
                    if(!(KeditorView.this.getItem$keditor_release(v) instanceof ParagraphItem) && !(KeditorView.this.getItem$keditor_release(v1) instanceof ParagraphItem)) {
                        InsertKeditorItem viewRequest$InsertKeditorItem0 = new InsertKeditorItem(Companion.newInstance$default(ParagraphItem.Companion, true, false, 2, null), v1, false, 4, null);
                        KeEvent.INSTANCE.postInScope(viewRequest$InsertKeditorItem0);
                    }
                }
            }

            @Override  // com.kakao.keditor.util.OnClickBetweenViewListener$OnClickListener
            public void onClickBottomArea(RecyclerView recyclerView0, z1 z10) {
                A.checkNotNullParameter(recyclerView0, "rv");
                A.checkNotNullParameter(z10, "lastVh");
                KeditorItem keditorItem0 = (KeditorItem)KeditorView.access$getKeditorAdapter(KeditorView.this).last();
                if(keditorItem0 instanceof ParagraphItem) {
                    ((ParagraphItem)keditorItem0).setHasPendingFocus(true);
                    RefreshPosition viewRequest$RefreshPosition0 = new RefreshPosition(KeditorView.access$getKeditorAdapter(KeditorView.this).getKeditorItemCount() - 1);
                    KeEvent.INSTANCE.postInScope(viewRequest$RefreshPosition0);
                    return;
                }
                InsertKeditorItem viewRequest$InsertKeditorItem0 = new InsertKeditorItem(Companion.newInstance$default(ParagraphItem.Companion, true, false, 2, null), B.coerceAtLeast(KeditorView.access$getKeditorAdapter(KeditorView.this).getKeditorItemCount(), 0), false, 4, null);
                KeEvent.INSTANCE.postInScope(viewRequest$InsertKeditorItem0);
            }

            @Override  // com.kakao.keditor.util.OnClickBetweenViewListener$OnClickListener
            public void onClickItem(View view0) {
                A.checkNotNullParameter(view0, "findChildView");
            }

            @Override  // com.kakao.keditor.util.OnClickBetweenViewListener$OnClickListener
            public void onClickTopArea(RecyclerView recyclerView0, z1 z10) {
                A.checkNotNullParameter(recyclerView0, "rv");
                A.checkNotNullParameter(z10, "firstVh");
                if(!KeditorView.this.isReadOnly() && !KeditorView.this.isRequestOnly() && !(KeditorView.this.getItem$keditor_release(0) instanceof ParagraphItem)) {
                    InsertKeditorItem viewRequest$InsertKeditorItem0 = new InsertKeditorItem(Companion.newInstance$default(ParagraphItem.Companion, true, false, 2, null), 0, false, 4, null);
                    KeEvent.INSTANCE.postInScope(viewRequest$InsertKeditorItem0);
                }
            }
        };
        this.onClickBetweenViewListener = keditorView$onClickBetweenViewListener$10;
        super.setItemAnimator(null);
        this.setOverScrollMode(2);
        this.setLayoutManager(this.getKeditorLayoutManager());
        this.setClipChildren(false);
        this.setClipToPadding(false);
        this.addOnItemTouchListener(new OnClickBetweenViewListener(keditorView$onClickBetweenViewListener$10));
        this.setPadding(this.getPaddingLeft(), this.getPaddingTop(), this.getPaddingRight(), this.getContext().getResources().getDimensionPixelOffset(dimen.ke_bottom_default_padding));
        this.setBackground(new ColorDrawable(h.getColor(this.getContext(), color.ke_color_primary_background)));
    }

    public KeditorView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0);
        this.registerLifecycleListener();
        this.editorId = Keditor.INSTANCE.getIdGenerator$keditor_release().getAndAdd(1);
        this.onInputMethodRequested = new com.kakao.keditor.KeditorView.onInputMethodRequested.1(this);
        this.softInputDetector$delegate = n.lazy(new com.kakao.keditor.KeditorView.softInputDetector.2(this));
        this.keditorLayoutManager$delegate = n.lazy(new com.kakao.keditor.KeditorView.keditorLayoutManager.2(this));
        this.keditorAdapter$delegate = n.lazy(new com.kakao.keditor.KeditorView.keditorAdapter.2(this));
        this._focusedPosition = -1;
        this.ativityResultHandlers = new ArrayList();
        this.internalGlobalFocusChangeListener = new com.kakao.keditor.a(this);
        this.internalState = 1;
        com.kakao.keditor.KeditorView.onClickBetweenViewListener.1 keditorView$onClickBetweenViewListener$10 = new com.kakao.keditor.KeditorView.onClickBetweenViewListener.1(this);
        this.onClickBetweenViewListener = keditorView$onClickBetweenViewListener$10;
        super.setItemAnimator(null);
        this.setOverScrollMode(2);
        this.setLayoutManager(this.getKeditorLayoutManager());
        this.setClipChildren(false);
        this.setClipToPadding(false);
        this.addOnItemTouchListener(new OnClickBetweenViewListener(keditorView$onClickBetweenViewListener$10));
        this.setPadding(this.getPaddingLeft(), this.getPaddingTop(), this.getPaddingRight(), this.getContext().getResources().getDimensionPixelOffset(dimen.ke_bottom_default_padding));
        this.setBackground(new ColorDrawable(h.getColor(this.getContext(), color.ke_color_primary_background)));
        this.readAttributes(attributeSet0);
    }

    public KeditorView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.registerLifecycleListener();
        this.editorId = Keditor.INSTANCE.getIdGenerator$keditor_release().getAndAdd(1);
        this.onInputMethodRequested = new com.kakao.keditor.KeditorView.onInputMethodRequested.1(this);
        this.softInputDetector$delegate = n.lazy(new com.kakao.keditor.KeditorView.softInputDetector.2(this));
        this.keditorLayoutManager$delegate = n.lazy(new com.kakao.keditor.KeditorView.keditorLayoutManager.2(this));
        this.keditorAdapter$delegate = n.lazy(new com.kakao.keditor.KeditorView.keditorAdapter.2(this));
        this._focusedPosition = -1;
        this.ativityResultHandlers = new ArrayList();
        this.internalGlobalFocusChangeListener = new com.kakao.keditor.a(this);
        this.internalState = 1;
        com.kakao.keditor.KeditorView.onClickBetweenViewListener.1 keditorView$onClickBetweenViewListener$10 = new com.kakao.keditor.KeditorView.onClickBetweenViewListener.1(this);
        this.onClickBetweenViewListener = keditorView$onClickBetweenViewListener$10;
        super.setItemAnimator(null);
        this.setOverScrollMode(2);
        this.setLayoutManager(this.getKeditorLayoutManager());
        this.setClipChildren(false);
        this.setClipToPadding(false);
        this.addOnItemTouchListener(new OnClickBetweenViewListener(keditorView$onClickBetweenViewListener$10));
        this.setPadding(this.getPaddingLeft(), this.getPaddingTop(), this.getPaddingRight(), this.getContext().getResources().getDimensionPixelOffset(dimen.ke_bottom_default_padding));
        this.setBackground(new ColorDrawable(h.getColor(this.getContext(), color.ke_color_primary_background)));
        this.readAttributes(attributeSet0);
    }

    public static final int access$getInternalState$p(KeditorView keditorView0) {
        return keditorView0.internalState;
    }

    public final List activeAllPluginTypes() {
        return this.getPluginSpecs().allTypes();
    }

    public final w activity$keditor_release() {
        Context context0 = this.getContext();
        return context0 instanceof w ? ((w)context0) : null;
    }

    private final void adjustItems() {
        this.getKeditorAdapter().adjustItems$keditor_release();
    }

    public final List allItems$keditor_release() {
        return this.getKeditorAdapter().getItems();
    }

    public final List allUploadableItems() {
        Iterable iterable0 = this.allItems$keditor_release();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            if(((KeditorItem)object0) instanceof Uploadable) {
                arrayList0.add(object0);
            }
        }
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
        for(Object object1: arrayList0) {
            A.checkNotNull(((KeditorItem)object1), "null cannot be cast to non-null type com.kakao.keditor.plugin.attrs.item.Uploadable");
            arrayList1.add(((Uploadable)(((KeditorItem)object1))));
        }
        List list0 = s0.toMutableList(arrayList1);
        Collection collection0 = this.unzipUploadableItems();
        if(collection0 != null && !collection0.isEmpty()) {
            list0.addAll(this.unzipUploadableItems());
        }
        List list1 = new ArrayList();
        for(Object object2: list0) {
            String s = ((Uploadable)object2).getPath();
            if(s != null && s.length() != 0) {
                list1.add(object2);
            }
        }
        return list1;
    }

    private final void applyFocusToView(int v, boolean z, boolean z1) {
        KeditorItem keditorItem0 = (KeditorItem)this.getKeditorAdapter().getOrNull(v);
        View view0 = null;
        if(keditorItem0 != null) {
            if(!(keditorItem0 instanceof NoUpdateWhenGotFocus)) {
                this.getKeditorAdapter().notifyItemChanged(this.getKeditorAdapter().viewPositionAt(v));
            }
            if(z) {
                KeEvent keEvent0 = KeEvent.INSTANCE;
                z1 z10 = this.findViewHolderForAdapterPosition(this.getKeditorAdapter().viewPositionAt(v));
                if(z10 != null) {
                    view0 = z10.itemView;
                }
                keEvent0.postInScope(new FocusCategory(keditorItem0, view0));
                keEvent0.postInScope(new FocusChanged(!z1));
            }
        }
        else if((z ? this : null) != null) {
            FocusCategory itemSpecRequest$FocusCategory0 = new FocusCategory(null, null, 3, null);
            KeEvent.INSTANCE.postInScope(itemSpecRequest$FocusCategory0);
        }
    }

    public static void applyFocusToView$default(KeditorView keditorView0, int v, boolean z, boolean z1, int v1, Object object0) {
        if((v1 & 4) != 0) {
            z1 = false;
        }
        keditorView0.applyFocusToView(v, z, z1);
    }

    public final CDM export() {
        Iterable iterable0 = this.allItems$keditor_release();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(this.getItemSpecs().byType(((KeditorItem)object0).getType()).convertToCdmItem(((KeditorItem)object0)));
        }
        return new CDM("1.4", arrayList0, this.representativeImage(), null, 8, null);
    }

    public final String exportToJson() {
        return CDMKt.toJson(this.export());
    }

    public final Map getEditorConfig$keditor_release() {
        return this.editorConfig;
    }

    public final int getEditorId() {
        return this.editorId;
    }

    public final String getFirstRepresentableImage() {
        RepresentativeImageProvider representativeImageProvider0 = (RepresentativeImageProvider)s0.firstOrNull(p0.filterIsInstance(this.allItems$keditor_release(), RepresentativeImageProvider.class));
        if(representativeImageProvider0 != null) {
            List list0 = representativeImageProvider0.getImageSrcList();
            return list0 == null ? null : ((String)s0.firstOrNull(list0));
        }
        return null;
    }

    public final int getFocusedPosition() {
        return this._focusedPosition;
    }

    public final View getHeaderView() {
        return this.getKeditorAdapter().getHeaderView();
    }

    // 去混淆评级： 低(20)
    public final KeditorItem getItem$keditor_release(int v) {
        return this.isValidPosition(v) ? ((KeditorItem)this.getKeditorAdapter().get(v)) : null;
    }

    public final ItemSpecs getItemSpecs() {
        ItemSpecs itemSpecs0 = this.itemSpecs;
        if(itemSpecs0 != null) {
            return itemSpecs0;
        }
        A.throwUninitializedPropertyAccessException("itemSpecs");
        return null;
    }

    public final void getItems(U7.l l0) {
        A.checkNotNullParameter(l0, "callback");
        l0.invoke(this.allItems$keditor_release());
    }

    private final KeditorAdapter getKeditorAdapter() {
        return (KeditorAdapter)this.keditorAdapter$delegate.getValue();
    }

    private final KeditorLayoutManager getKeditorLayoutManager() {
        return (KeditorLayoutManager)this.keditorLayoutManager$delegate.getValue();
    }

    public final U7.l getOnInputMethodRequested() {
        return this.onInputMethodRequested;
    }

    public final int getPluginId() {
        PluginSpecs pluginSpecs0 = this.getPluginSpecs();
        A.reifiedOperationMarker(4, "T");
        return pluginSpecs0.pluginId(KeditorItemKt.type(KeditorItem.class));
    }

    public final int getPluginId(PluginSpec pluginSpec0) {
        A.checkNotNullParameter(pluginSpec0, "pluginSpec");
        return this.getPluginSpecs().pluginId(pluginSpec0.type());
    }

    public final PluginSpecs getPluginSpecs() {
        PluginSpecs pluginSpecs0 = this.pluginSpecs;
        if(pluginSpecs0 != null) {
            return pluginSpecs0;
        }
        A.throwUninitializedPropertyAccessException("pluginSpecs");
        return null;
    }

    public final SoftInputWindowFrameDetector getSoftInputDetector() {
        return (SoftInputWindowFrameDetector)this.softInputDetector$delegate.getValue();
    }

    public final KeditorState getState$keditor_release() {
        return new KeditorState(this.internalState, this.getKeditorAdapter().getItemCount(), this._focusedPosition);
    }

    private final int getTargetPosition(int v) {
        int v1 = this.getKeditorAdapter().lastItemIndex();
        if(v <= v1) {
            if(v <= -1) {
                return this._focusedPosition > -1 && this._focusedPosition <= v1 ? this._focusedPosition : v1;
            }
            return v;
        }
        return v1;
    }

    public final List grammarCheckItems() {
        Iterable iterable0 = this.allItems$keditor_release();
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            if(object0 instanceof GrammarCheckTextItem) {
                list0.add(object0);
            }
        }
        return list0;
    }

    public final boolean hasLocalUploadableItems() {
        Collection collection0 = this.localUploadableItems();
        return collection0 == null || collection0.isEmpty() ? 0 : 1;
    }

    public final int indexOf$keditor_release(KeditorItem keditorItem0) {
        A.checkNotNullParameter(keditorItem0, "item");
        return this.getKeditorAdapter().indexOf(keditorItem0);
    }

    private final void initToolbar() {
        KeEvent.INSTANCE.postInScope(InitToolbar.INSTANCE);
    }

    public final void initWithPlugins(PluginSpecs pluginSpecs0, ItemSpecs itemSpecs0) {
        A.checkNotNullParameter(pluginSpecs0, "pluginSpecs");
        A.checkNotNullParameter(itemSpecs0, "itemSpecs");
        this.setPluginSpecs(pluginSpecs0);
        this.setItemSpecs(itemSpecs0);
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: itemSpecs0.getItemSpecList()) {
            if(object0 instanceof HasItemDecoration) {
                arrayList0.add(object0);
            }
        }
        for(Object object1: arrayList0) {
            this.addItemDecoration(((HasItemDecoration)object1).itemDecoration());
        }
        pluginSpecs0.initPlugins(this.editorId, itemSpecs0);
        ArrayList arrayList1 = new ArrayList();
        for(Object object2: pluginSpecs0.getPlugins()) {
            if(((PluginSpec)object2) instanceof ActivityResultHandler) {
                arrayList1.add(object2);
            }
        }
        for(Object object3: arrayList1) {
            A.checkNotNull(((PluginSpec)object3), "null cannot be cast to non-null type com.kakao.keditor.plugin.ActivityResultHandler");
            ActivityResultHandler activityResultHandler0 = (ActivityResultHandler)(((PluginSpec)object3));
            this.ativityResultHandlers.add(activityResultHandler0);
            w w0 = this.activity$keditor_release();
            if(w0 != null) {
                activityResultHandler0.registerForActivityResult(w0);
            }
        }
        this.initToolbar();
        Context context0 = this.getContext();
        F f0 = context0 instanceof F ? ((F)context0) : null;
        if(f0 != null) {
            kotlinx.coroutines.l.launch$default(G.getLifecycleScope(f0), null, null, new p(this, null) {
                final F $owner;
                int label;

                {
                    this.$owner = f0;
                    KeditorView.this = keditorView0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new com.kakao.keditor.KeditorView.initWithPlugins.4.1(this.$owner, KeditorView.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((com.kakao.keditor.KeditorView.initWithPlugins.4.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            com.kakao.keditor.KeditorView.initWithPlugins.4.1.1 keditorView$initWithPlugins$4$1$10 = new p(null) {
                                int label;

                                {
                                    KeditorView.this = keditorView0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new com.kakao.keditor.KeditorView.initWithPlugins.4.1.1(KeditorView.this, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((com.kakao.keditor.KeditorView.initWithPlugins.4.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    if(this.label != 0) {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                    r.throwOnFailure(object0);
                                    KeditorView.this.registerEditorWithSpecs();
                                    return L.INSTANCE;
                                }
                            };
                            this.label = 1;
                            return RepeatOnLifecycleKt.repeatOnLifecycle(this.$owner, Lifecycle.State.CREATED, keditorView$initWithPlugins$4$1$10, this) == object1 ? object1 : L.INSTANCE;
                        }
                        case 1: {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                }
            }, 3, null);
            kotlinx.coroutines.l.launch$default(G.getLifecycleScope(f0), null, null, new p(this, pluginSpecs0, itemSpecs0, null) {
                final ItemSpecs $itemSpecs;
                final F $owner;
                final PluginSpecs $pluginSpecs;
                int label;

                {
                    this.$owner = f0;
                    KeditorView.this = keditorView0;
                    this.$pluginSpecs = pluginSpecs0;
                    this.$itemSpecs = itemSpecs0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new com.kakao.keditor.KeditorView.initWithPlugins.4.2(this.$owner, KeditorView.this, this.$pluginSpecs, this.$itemSpecs, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((com.kakao.keditor.KeditorView.initWithPlugins.4.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            com.kakao.keditor.KeditorView.initWithPlugins.4.2.1 keditorView$initWithPlugins$4$2$10 = new p(this.$pluginSpecs, this.$itemSpecs, null) {
                                final ItemSpecs $itemSpecs;
                                final PluginSpecs $pluginSpecs;
                                private Object L$0;
                                int label;

                                {
                                    KeditorView.this = keditorView0;
                                    this.$pluginSpecs = pluginSpecs0;
                                    this.$itemSpecs = itemSpecs0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    d d1 = new com.kakao.keditor.KeditorView.initWithPlugins.4.2.1(KeditorView.this, this.$pluginSpecs, this.$itemSpecs, d0);
                                    d1.L$0 = object0;
                                    return d1;
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((com.kakao.keditor.KeditorView.initWithPlugins.4.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    if(this.label != 0) {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                    r.throwOnFailure(object0);
                                    V v0 = (V)this.L$0;
                                    kotlinx.coroutines.l.launch$default(v0, null, null, new p(null) {
                                        int label;

                                        {
                                            KeditorView.this = keditorView0;
                                            super(2, d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final d create(Object object0, d d0) {
                                            return new com.kakao.keditor.KeditorView.initWithPlugins.4.2.1.1(KeditorView.this, d0);
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((V)object0), ((d)object1));
                                        }

                                        public final Object invoke(V v0, d d0) {
                                            return ((com.kakao.keditor.KeditorView.initWithPlugins.4.2.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                            switch(this.label) {
                                                case 0: {
                                                    r.throwOnFailure(object0);
                                                    this.label = 1;
                                                    return KeditorView.this.startViewRequestCollector(this) == object1 ? object1 : L.INSTANCE;
                                                }
                                                case 1: {
                                                    r.throwOnFailure(object0);
                                                    return L.INSTANCE;
                                                }
                                                default: {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                            }
                                        }
                                    }, 3, null);
                                    kotlinx.coroutines.l.launch$default(v0, null, null, new p(null) {
                                        final PluginSpecs $pluginSpecs;
                                        int label;

                                        {
                                            this.$pluginSpecs = pluginSpecs0;
                                            super(2, d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final d create(Object object0, d d0) {
                                            return new com.kakao.keditor.KeditorView.initWithPlugins.4.2.1.2(this.$pluginSpecs, d0);
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((V)object0), ((d)object1));
                                        }

                                        public final Object invoke(V v0, d d0) {
                                            return ((com.kakao.keditor.KeditorView.initWithPlugins.4.2.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                            switch(this.label) {
                                                case 0: {
                                                    r.throwOnFailure(object0);
                                                    this.label = 1;
                                                    return this.$pluginSpecs.startFlow(this) == object1 ? object1 : L.INSTANCE;
                                                }
                                                case 1: {
                                                    r.throwOnFailure(object0);
                                                    return L.INSTANCE;
                                                }
                                                default: {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                            }
                                        }
                                    }, 3, null);
                                    kotlinx.coroutines.l.launch$default(v0, null, null, new p(null) {
                                        final ItemSpecs $itemSpecs;
                                        int label;

                                        {
                                            this.$itemSpecs = itemSpecs0;
                                            super(2, d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final d create(Object object0, d d0) {
                                            return new com.kakao.keditor.KeditorView.initWithPlugins.4.2.1.3(this.$itemSpecs, d0);
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((V)object0), ((d)object1));
                                        }

                                        public final Object invoke(V v0, d d0) {
                                            return ((com.kakao.keditor.KeditorView.initWithPlugins.4.2.1.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                            switch(this.label) {
                                                case 0: {
                                                    r.throwOnFailure(object0);
                                                    this.label = 1;
                                                    return this.$itemSpecs.startFlow(this) == object1 ? object1 : L.INSTANCE;
                                                }
                                                case 1: {
                                                    r.throwOnFailure(object0);
                                                    return L.INSTANCE;
                                                }
                                                default: {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                            }
                                        }
                                    }, 3, null);
                                    return L.INSTANCE;
                                }
                            };
                            this.label = 1;
                            return RepeatOnLifecycleKt.repeatOnLifecycle(this.$owner, Lifecycle.State.STARTED, keditorView$initWithPlugins$4$2$10, this) == object1 ? object1 : L.INSTANCE;
                        }
                        case 1: {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                }
            }, 3, null);
        }
        this.itemTouchHelper = new o0(new ItemTouchHelperCallback(this.getKeditorAdapter()));
        this.onUpdateConfigs();
        this.getKeditorAdapter().setItems(f0.listOf(new ParagraphItem(new SpannableStringBuilder(), false, false, 6, null)));
        this.setAdapter(this.getKeditorAdapter());
        this.original = this.exportToJson();
    }

    private static final void internalGlobalFocusChangeListener$lambda$2(KeditorView keditorView0, View view0, View view1) {
        z1 z10 = null;
        A.checkNotNullParameter(keditorView0, "this$0");
        if(keditorView0.isFocusBlocked) {
            return;
        }
        z1 z11 = view0 == null ? null : keditorView0.findContainingViewHolder(view0);
        if(view1 != null) {
            z10 = keditorView0.findContainingViewHolder(view1);
        }
        int v = -1;
        int v1 = keditorView0.getKeditorAdapter().itemIndexAt((z11 == null ? -1 : z11.getAdapterPosition()));
        KeditorAdapter keditorAdapter0 = keditorView0.getKeditorAdapter();
        if(z10 != null) {
            v = z10.getAdapterPosition();
        }
        keditorView0.onRequestFocus(v1, keditorAdapter0.itemIndexAt(v), view1 instanceof EditText);
    }

    private final void internalSmoothScrollToPosition(int v, a a0) {
        this.post(new c(this, v, a0, 2));
    }

    public static void internalSmoothScrollToPosition$default(KeditorView keditorView0, int v, a a0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            a0 = null;
        }
        keditorView0.internalSmoothScrollToPosition(v, a0);
    }

    private static final void internalSmoothScrollToPosition$lambda$13(KeditorView keditorView0, int v, a a0) {
        A.checkNotNullParameter(keditorView0, "this$0");
        keditorView0.scrollToPosition(keditorView0.getKeditorAdapter().viewPositionAt(v));
        if(a0 != null) {
            keditorView0.postDelayed(new b(a0, 1), 200L);
        }
    }

    private static final void internalSmoothScrollToPosition$lambda$13$lambda$12(a a0) {
        a0.invoke();
    }

    public final boolean isEmpty() {
        KeditorItem keditorItem0 = (KeditorItem)s0.singleOrNull(this.getKeditorAdapter().getItems());
        return keditorItem0 == null ? false : keditorItem0.isEmpty();
    }

    public final boolean isEnableDragAndDrop$keditor_release(z1 z10) {
        A.checkNotNullParameter(z10, "viewHolder");
        if((!this.getKeditorAdapter().getHasHeaderView() || this.getKeditorAdapter().getItemViewType(z10.getAdapterPosition()) != 0) && !this.isReadOnly() && !this.isRequestOnly()) {
            A.checkNotNullExpressionValue(z10.itemView, "itemView");
            Iterable iterable0 = ViewStandardKt.findAllEditText(z10.itemView);
            if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
                for(Object object0: iterable0) {
                    if(((EditText)object0).hasFocus()) {
                        return false;
                    }
                    if(false) {
                        break;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean isFocusBlocked$keditor_release() {
        return this.isFocusBlocked;
    }

    public final boolean isModified() {
        return !A.areEqual(this.original, this.exportToJson());
    }

    public final boolean isReadOnly() {
        return IntStandardKt.containsFlag(this.internalState, 2);
    }

    public final boolean isRequestOnly() {
        return IntStandardKt.containsFlag(this.internalState, 4);
    }

    private final boolean isValidPosition(int v) {
        return v >= 0 && v < this.getKeditorAdapter().getItems().size();
    }

    public final void load(CDM cDM0, U7.l l0) {
        Boolean boolean0;
        UnSupportedItem unSupportedItem0;
        KeditorItem keditorItem0;
        Object object0;
        String s;
        A.checkNotNullParameter(cDM0, "input");
        if(!cDM0.isValidate()) {
            Class class0 = JsonConverterKt.jsonConverterClass();
            if(A.areEqual(class0, com.google.gson.d.class)) {
                s = new e().create().toJson(cDM0);
                A.checkNotNull(s);
            }
            else {
                if(!A.areEqual(class0, h0.class)) {
                    throw new MissingJsonConverterException();
                }
                s = new e0().add(new f7.d()).build().adapter(CDM.class).toJson(cDM0);
                A.checkNotNull(s);
                throw new InvalidInputException(s);
            }
            throw new InvalidInputException(s);
        }
        cDM0.restoreRepresentationImage();
        Iterable iterable0 = s0.toMutableList(cDM0.getData());
        List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        Iterator iterator0 = iterable0.iterator();
        while(true) {
            object0 = null;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object1 = iterator0.next();
            Item cDM$Item0 = (Item)object1;
            RootItemSpec rootItemSpec0 = this.getItemSpecs().byType(cDM$Item0.getType());
            if(rootItemSpec0.isSupport(cDM$Item0)) {
                object0 = rootItemSpec0;
            }
            if(object0 == null) {
                object0 = this.getItemSpecs().byType("unsupported");
            }
            try {
                Context context0 = this.getContext();
                A.checkNotNullExpressionValue(context0, "getContext(...)");
                keditorItem0 = ((ModelConverter)object0).convertToKeditorItem(context0, cDM$Item0);
                goto label_35;
            }
            catch(NotMatchedModelException unused_ex) {
                unSupportedItem0 = new UnSupportedItem(cDM$Item0);
            }
            catch(ClassCastException unused_ex) {
                unSupportedItem0 = new UnSupportedItem(cDM$Item0);
            }
            catch(NullPointerException unused_ex) {
                unSupportedItem0 = new UnSupportedItem(cDM$Item0);
            }
            keditorItem0 = unSupportedItem0;
        label_35:
            list0.add(keditorItem0);
        }
        if(l0 != null) {
            List list1 = (List)l0.invoke(list0);
            if(list1 != null) {
                list0 = list1;
            }
        }
        this.getKeditorAdapter().setItems(list0);
        this.adjustItems();
        Keditor keditor0 = Keditor.INSTANCE;
        Integer integer0 = this.editorId;
        if(KeditorStandardKt.getOr(keditor0.getLocalConfigs(), integer0, null) == null || !((Map)z.h(keditor0, integer0)).containsKey("representative_image_enabled")) {
            Object object3 = keditor0.getConfig().get("representative_image_enabled");
            if(!(object3 instanceof Boolean)) {
                object3 = null;
            }
            boolean0 = (Boolean)object3;
        }
        else {
            Object object2 = ((Map)z.h(keditor0, integer0)).get("representative_image_enabled");
            if(!(object2 instanceof Boolean)) {
                object2 = null;
            }
            boolean0 = (Boolean)object2;
        }
        if(boolean0 == null) {
            boolean0 = Boolean.TRUE;
        }
        if(A.areEqual(boolean0, Boolean.TRUE)) {
            Map map0 = cDM0.getRepresentation();
            if(map0 != null && map0.containsKey("image")) {
                String s1 = cDM0.getRepresentationImage();
                if(s1 != null) {
                    Iterator iterator1 = p0.filterIsInstance(this.allItems$keditor_release(), RepresentativeImageProvider.class).iterator();
                label_63:
                    while(iterator1.hasNext()) {
                        Object object4 = iterator1.next();
                        Iterable iterable1 = ((RepresentativeImageProvider)object4).getImageSrcList();
                        if(!(iterable1 instanceof Collection) || !((Collection)iterable1).isEmpty()) {
                            for(Object object5: iterable1) {
                                if(!A.areEqual(((String)object5), s1)) {
                                    continue;
                                }
                                object0 = object4;
                                break label_63;
                            }
                            if(false) {
                                break;
                            }
                        }
                    }
                    if(((RepresentativeImageProvider)object0) != null) {
                        ((RepresentativeImageProvider)object0).setRepresentativeImage(s1);
                    }
                }
            }
        }
        this.post(new b(this, 2));
        this.original = this.exportToJson();
        this.backupRepresentativeImage = cDM0.getRepresentationImage();
    }

    public final void load(String s, U7.l l0) {
        Object object0;
        A.checkNotNullParameter(s, "cdmJson");
        Class class0 = JsonConverterKt.jsonConverterClass();
        boolean z = A.areEqual(class0, h0.class);
        Class class1 = CDM.class;
        if(z) {
            object0 = new e0().add(new f7.d()).build().adapter(class1).fromJson(s);
        }
        else if(A.areEqual(class0, com.google.gson.d.class)) {
            object0 = new e().create().fromJson(s, class1);
        }
        else {
            throw new MissingJsonConverterException();
        }
        if(((CDM)object0) == null) {
            throw new InvalidInputException(s);
        }
        this.load(((CDM)object0), l0);
    }

    public static void load$default(KeditorView keditorView0, CDM cDM0, U7.l l0, int v, Object object0) {
        if((v & 2) != 0) {
            l0 = null;
        }
        keditorView0.load(cDM0, l0);
    }

    public static void load$default(KeditorView keditorView0, String s, U7.l l0, int v, Object object0) {
        if((v & 2) != 0) {
            l0 = null;
        }
        keditorView0.load(s, l0);
    }

    private static final void load$lambda$36(KeditorView keditorView0) {
        A.checkNotNullParameter(keditorView0, "this$0");
        keditorView0.smoothScrollToPosition(0);
        keditorView0.scrollToPosition(0);
    }

    public final void loadWithKeepOriginal(String s) {
        A.checkNotNullParameter(s, "savedCdmJson");
        String s1 = this.original;
        KeditorView.load$default(this, s, null, 2, null);
        this.original = s1;
    }

    public final List localUploadableItems() {
        Iterable iterable0 = this.allUploadableItems();
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            if(((Uploadable)object0).getLocation() != Location.UPLOADED) {
                list0.add(object0);
            }
        }
        return list0;
    }

    public final void onActivityResult(int v, int v1, Intent intent0) {
        for(Object object0: this.ativityResultHandlers) {
            ((ActivityResultHandler)object0).onActivityResult(v, v1, intent0);
        }
    }

    @Override  // androidx.lifecycle.i
    public void onCreate(F f0) {
        A.checkNotNullParameter(f0, "owner");
        i.super.onCreate(f0);
    }

    @Override  // androidx.lifecycle.i
    public void onDestroy(F f0) {
        A.checkNotNullParameter(f0, "owner");
        i.super.onDestroy(f0);
        this.unregisterEditor();
    }

    @Override  // androidx.lifecycle.i
    public void onPause(F f0) {
        i.super.onPause(f0);
    }

    private final void onRequestFocus(int v, int v1, boolean z) {
        this._focusedPosition = v1;
        Keditor.INSTANCE.log(this, "Requested focus " + v + " to " + v1);
        if(v != v1) {
            KeditorView.applyFocusToView$default(this, v, false, false, 4, null);
            this.getKeditorLayoutManager().onChangedFocus();
        }
        this.applyFocusToView(v1, true, z);
    }

    public static void onRequestFocus$default(KeditorView keditorView0, int v, int v1, boolean z, int v2, Object object0) {
        if((v2 & 4) != 0) {
            z = false;
        }
        keditorView0.onRequestFocus(v, v1, z);
    }

    @Override  // androidx.lifecycle.i
    public void onResume(F f0) {
        i.super.onResume(f0);
    }

    @Override  // androidx.lifecycle.i
    public void onStart(F f0) {
        i.super.onStart(f0);
    }

    @Override  // androidx.lifecycle.i
    public void onStop(F f0) {
        i.super.onStop(f0);
    }

    public final void onUpdateConfigs() {
        this.updateDragAndDropEnabled();
    }

    private final void readAttributes(AttributeSet attributeSet0) {
        TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, styleable.KeditorView);
        A.checkNotNullExpressionValue(typedArray0, "obtainStyledAttributes(...)");
        String s = typedArray0.getString(styleable.KeditorView_ke_config);
        if(s != null) {
            this.editorConfig = KeditorConfigKt.loadConfig(Keditor.INSTANCE, s);
        }
        if(typedArray0.getBoolean(styleable.KeditorView_ke_read_only, false)) {
            this.setReadOnly();
        }
        typedArray0.recycle();
    }

    private final void refreshFocus() {
        KeditorView.applyFocusToView$default(this, this._focusedPosition, true, false, 4, null);
    }

    private final void registerEditorWithSpecs() {
        Keditor.INSTANCE.register$keditor_release(this);
        this.getItemSpecs().initItemSpecs(this.editorId);
        PluginSpecs pluginSpecs0 = this.getPluginSpecs();
        ItemSpecs itemSpecs0 = this.getItemSpecs();
        pluginSpecs0.initPlugins(this.editorId, itemSpecs0);
        PluginSpecs pluginSpecs1 = this.getPluginSpecs();
        PluginSpecRequester.INSTANCE.registerPlugins(this.editorId, pluginSpecs1);
        this.getViewTreeObserver().addOnGlobalFocusChangeListener(this.internalGlobalFocusChangeListener);
    }

    private final void registerLifecycleListener() {
        Context context0 = this.getContext();
        F f0 = context0 instanceof F ? ((F)context0) : null;
        if(f0 != null) {
            y y0 = f0.getLifecycle();
            if(y0 != null) {
                y0.addObserver(this);
            }
        }
    }

    public final void removeHeaderView() {
        this.getKeditorAdapter().removeHeaderView();
    }

    private final String representativeImage() {
        Object object0 = null;
        for(Object object1: p0.filterIsInstance(this.allItems$keditor_release(), RepresentativeImageProvider.class)) {
            if(((RepresentativeImageProvider)object1).containsRepresentativeImage()) {
                object0 = object1;
                break;
            }
        }
        if(((RepresentativeImageProvider)object0) != null) {
            String s = ((RepresentativeImageProvider)object0).getRepresentativeImage();
            return s == null ? this.backupRepresentativeImage : s;
        }
        return this.backupRepresentativeImage;
    }

    public final void requestHideInput() {
        this.onInputMethodRequested.invoke(Hide.INSTANCE);
    }

    public final void requestShowInput() {
        this.onInputMethodRequested.invoke(Show.INSTANCE);
    }

    private final void scrollTo(ScrollTo scrollTo0) {
        int v = this.getKeditorAdapter().viewPositionAt(scrollTo0.getPosition());
        f1 f10 = this.getLayoutManager();
        A.checkNotNull(f10, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int v1 = ((LinearLayoutManager)f10).findFirstVisibleItemPosition();
        f1 f11 = this.getLayoutManager();
        A.checkNotNull(f11, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        if(v > ((LinearLayoutManager)f11).findLastVisibleItemPosition() || v < v1) {
            this.internalSmoothScrollToPosition(scrollTo0.getPosition(), scrollTo0.getDoAfterScroll());
        }
        else {
            a a0 = scrollTo0.getDoAfterScroll();
            if(a0 != null) {
                a0.invoke();
            }
        }
    }

    private final void setAlignment(Alignment alignment0) {
        Iterable iterable0 = this.allItems$keditor_release();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            if(((KeditorItem)object0) instanceof Aligned || ((KeditorItem)object0) instanceof Styled) {
                arrayList0.add(object0);
            }
        }
        for(Object object1: arrayList0) {
            KeditorItem keditorItem0 = (KeditorItem)object1;
            if(keditorItem0 instanceof Styled) {
                ((Styled)keditorItem0).setStyle(alignment0.toStyle());
            }
            else {
                Aligned aligned0 = keditorItem0 instanceof Aligned ? ((Aligned)keditorItem0) : null;
                if(aligned0 != null) {
                    if(keditorItem0 instanceof TextItem) {
                        aligned0.setAlignment(alignment0);
                    }
                    else {
                        Alignment alignment1 = A.areEqual(alignment0, Justify.INSTANCE) ? Left.INSTANCE : alignment0;
                        aligned0.setAlignment(alignment1);
                    }
                }
            }
            if(!(keditorItem0 instanceof NoUpdateWhenAlignmentChanged)) {
                this.getKeditorAdapter().notifyItemChanged(this.getKeditorAdapter().viewPositionAt(this.indexOf$keditor_release(keditorItem0)));
            }
        }
    }

    public final void setEditorConfig$keditor_release(Map map0) {
        this.editorConfig = map0;
    }

    public final void setFocusBlocked$keditor_release(boolean z) {
        this.isFocusBlocked = z;
    }

    public final void setHeaderView(View view0) {
        A.checkNotNullParameter(view0, "view");
        this.getKeditorAdapter().setHeaderView(view0);
    }

    @Override  // androidx.recyclerview.widget.RecyclerView
    public void setItemAnimator(Y0 y00) {
    }

    public final void setItemSpecs(ItemSpecs itemSpecs0) {
        A.checkNotNullParameter(itemSpecs0, "<set-?>");
        this.itemSpecs = itemSpecs0;
    }

    public final void setOnInputMethodRequested(U7.l l0) {
        A.checkNotNullParameter(l0, "<set-?>");
        this.onInputMethodRequested = l0;
    }

    public final void setPluginSpecs(PluginSpecs pluginSpecs0) {
        A.checkNotNullParameter(pluginSpecs0, "<set-?>");
        this.pluginSpecs = pluginSpecs0;
    }

    public final void setReadOnly() {
        this.internalState |= 2;
        Q0 q00 = this.getAdapter();
        if(q00 != null) {
            q00.notifyDataSetChanged();
        }
    }

    public final void setRequestOnly() {
        this.internalState |= 4;
        Q0 q00 = this.getAdapter();
        if(q00 != null) {
            q00.notifyDataSetChanged();
        }
    }

    private final Object startViewRequestCollector(d d0) {
        Object object0 = new kotlinx.coroutines.flow.h() {
            final kotlinx.coroutines.flow.h $this_unsafeTransform$inlined;

            {
                this.$this_unsafeTransform$inlined = h0;
                super();
            }

            @Override  // kotlinx.coroutines.flow.h
            public Object collect(kotlinx.coroutines.flow.i i0, d d0) {
                com.kakao.keditor.KeditorView.startViewRequestCollector..inlined.subscribe.2.2 keditorView$startViewRequestCollector$$inlined$subscribe$2$20 = new kotlinx.coroutines.flow.i() {
                    final kotlinx.coroutines.flow.i $this_unsafeFlow;

                    {
                        this.$this_unsafeFlow = i0;
                        super();
                    }

                    @Override  // kotlinx.coroutines.flow.i
                    public final Object emit(Object object0, d d0) {
                        com.kakao.keditor.KeditorView.startViewRequestCollector..inlined.subscribe.2.2.1 keditorView$startViewRequestCollector$$inlined$subscribe$2$2$10;
                        if(d0 instanceof com.kakao.keditor.KeditorView.startViewRequestCollector..inlined.subscribe.2.2.1) {
                            keditorView$startViewRequestCollector$$inlined$subscribe$2$2$10 = (com.kakao.keditor.KeditorView.startViewRequestCollector..inlined.subscribe.2.2.1)d0;
                            int v = keditorView$startViewRequestCollector$$inlined$subscribe$2$2$10.label;
                            if((v & 0x80000000) == 0) {
                                keditorView$startViewRequestCollector$$inlined$subscribe$2$2$10 = new ContinuationImpl(d0) {
                                    Object L$0;
                                    int label;
                                    Object result;

                                    {
                                        com.kakao.keditor.KeditorView.startViewRequestCollector..inlined.subscribe.2.2.this = keditorView$startViewRequestCollector$$inlined$subscribe$2$20;
                                        super(d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        this.result = object0;
                                        this.label |= 0x80000000;
                                        return com.kakao.keditor.KeditorView.startViewRequestCollector..inlined.subscribe.2.2.this.emit(null, this);
                                    }
                                };
                            }
                            else {
                                keditorView$startViewRequestCollector$$inlined$subscribe$2$2$10.label = v ^ 0x80000000;
                            }
                        }
                        else {
                            keditorView$startViewRequestCollector$$inlined$subscribe$2$2$10 = new ContinuationImpl(d0) {
                                Object L$0;
                                int label;
                                Object result;

                                {
                                    com.kakao.keditor.KeditorView.startViewRequestCollector..inlined.subscribe.2.2.this = keditorView$startViewRequestCollector$$inlined$subscribe$2$20;
                                    super(d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    this.result = object0;
                                    this.label |= 0x80000000;
                                    return com.kakao.keditor.KeditorView.startViewRequestCollector..inlined.subscribe.2.2.this.emit(null, this);
                                }
                            };
                        }
                        Object object1 = keditorView$startViewRequestCollector$$inlined$subscribe$2$2$10.result;
                        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(keditorView$startViewRequestCollector$$inlined$subscribe$2$2$10.label) {
                            case 0: {
                                r.throwOnFailure(object1);
                                kotlinx.coroutines.flow.i i0 = this.$this_unsafeFlow;
                                if(object0 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type com.kakao.keditor.util.eventbus.ViewRequest");
                                }
                                keditorView$startViewRequestCollector$$inlined$subscribe$2$2$10.label = 1;
                                return i0.emit(((ViewRequest)object0), keditorView$startViewRequestCollector$$inlined$subscribe$2$2$10) == object2 ? object2 : L.INSTANCE;
                            }
                            case 1: {
                                r.throwOnFailure(object1);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                };
                Object object0 = this.$this_unsafeTransform$inlined.collect(keditorView$startViewRequestCollector$$inlined$subscribe$2$20, d0);
                return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
            }
        }.collect(new kotlinx.coroutines.flow.i() {
            {
                KeditorView.this = keditorView0;
                super();
            }

            public final Object emit(ViewRequest viewRequest0, d d0) {
                int v16;
                int v = -1;
                int v1 = 0;
                Keditor.INSTANCE.log(KeditorView.this, "ViewRequest : " + viewRequest0);
                if(KeditorView.this.isReadOnly()) {
                    return L.INSTANCE;
                }
                if(viewRequest0 instanceof RefreshPosition) {
                    int v2 = ((RefreshPosition)viewRequest0).getPosition() <= -1 ? KeditorView.this._focusedPosition : ((RefreshPosition)viewRequest0).getPosition();
                    KeditorView.this.getKeditorAdapter().notifyItemChanged(KeditorView.this.getKeditorAdapter().viewPositionAt(v2));
                    return L.INSTANCE;
                }
                if(viewRequest0 instanceof AdjustItem) {
                    KeditorView.this.adjustItems();
                    return L.INSTANCE;
                }
                if(viewRequest0 instanceof RequestFocus) {
                    int v3 = ((RequestFocus)viewRequest0).getPosition();
                    if(v3 == -1 && KeditorView.this._focusedPosition == -1) {
                        for(Object object0: KeditorView.this.getKeditorAdapter().getItems()) {
                            if(((KeditorItem)object0) instanceof ParagraphItem) {
                                v = v1;
                                break;
                            }
                            ++v1;
                        }
                        v3 = v;
                    }
                    if(v3 < 0) {
                        v3 = KeditorView.this._focusedPosition;
                    }
                    else if(v3 > KeditorView.this.getKeditorAdapter().lastItemIndex()) {
                        v3 = KeditorView.this.getKeditorAdapter().lastItemIndex();
                    }
                    KeditorView.internalSmoothScrollToPosition$default(KeditorView.this, v3, null, 2, null);
                    Object object1 = KeditorView.this.getKeditorAdapter().get(v3);
                    KeditorView.this.onRequestFocus(KeditorView.this._focusedPosition, v3, object1 instanceof TextItem);
                    if(((RequestFocus)viewRequest0).getNeedAdjust()) {
                        KeditorView.this.adjustItems();
                        return L.INSTANCE;
                    }
                }
                else {
                    if(viewRequest0 instanceof GetFocusedItem) {
                        ((GetFocusedItem)viewRequest0).getDoWithItem().invoke(KeditorView.this.getItem$keditor_release(KeditorView.this.getFocusedPosition()));
                        return L.INSTANCE;
                    }
                    if(A.areEqual(viewRequest0, RefreshFocus.INSTANCE)) {
                        KeditorView.this.refreshFocus();
                        return L.INSTANCE;
                    }
                    if(A.areEqual(viewRequest0, RefreshAll.INSTANCE)) {
                        KeditorAdapter keditorAdapter0 = KeditorView.this.getKeditorAdapter();
                        if(keditorAdapter0 != null) {
                            keditorAdapter0.notifyDataSetChanged();
                            return L.INSTANCE;
                        }
                    }
                    else {
                        if(viewRequest0 instanceof RemoveFocusItem) {
                            KeditorAdapter.removeItem$default(KeditorView.this.getKeditorAdapter(), KeditorView.this._focusedPosition, false, 2, null);
                            KeditorView.this._focusedPosition = -1;
                            com.kakao.keditor.util.eventbus.ToolbarRequest.FocusCategory toolbarRequest$FocusCategory0 = new com.kakao.keditor.util.eventbus.ToolbarRequest.FocusCategory(Idle.INSTANCE);
                            KeEvent.INSTANCE.postInScope(toolbarRequest$FocusCategory0);
                            return L.INSTANCE;
                        }
                        if(viewRequest0 instanceof AddKeditorItems) {
                            int v4 = ((AddKeditorItems)viewRequest0).getPosition();
                            int v5 = KeditorView.this.getTargetPosition(v4);
                            KeditorItem keditorItem0 = (KeditorItem)KeditorView.this.getKeditorAdapter().getOrNull(v5);
                            if(keditorItem0 instanceof ParagraphItem) {
                                List list0 = ParagraphItemKt.itemListAfterSplit(((ParagraphItem)keditorItem0), ((AddKeditorItems)viewRequest0).getItems(), ((AddKeditorItems)viewRequest0).getFocusOnNextParagraph());
                                List list1 = list0.subList(1, list0.size());
                                KeditorAdapter keditorAdapter2 = KeditorView.this.getKeditorAdapter();
                                KeditorItem[] arr_keditorItem1 = (KeditorItem[])list1.toArray(new KeditorItem[0]);
                                keditorAdapter2.add(v5, ((KeditorItem[])Arrays.copyOf(arr_keditorItem1, arr_keditorItem1.length)));
                                boolean z = ((AddKeditorItems)viewRequest0).getFocusOnNextParagraph();
                                int v8 = KeditorView.this.getTargetPosition(list1.size() - !z + v5);
                                KeditorView.this._focusedPosition = v8;
                                KeditorView.this.getKeditorAdapter().notifyItemChanged(v5);
                                ScrollTo scrollTo0 = new ScrollTo(KeditorView.this._focusedPosition, true, null, 4, null);
                                KeditorView.this.scrollTo(scrollTo0);
                            }
                            else {
                                KeditorAdapter keditorAdapter1 = KeditorView.this.getKeditorAdapter();
                                KeditorItem[] arr_keditorItem = (KeditorItem[])((AddKeditorItems)viewRequest0).getItems().toArray(new KeditorItem[0]);
                                keditorAdapter1.add(v5, ((KeditorItem[])Arrays.copyOf(arr_keditorItem, arr_keditorItem.length)));
                                int v6 = ((AddKeditorItems)viewRequest0).getItems().size();
                                int v7 = KeditorView.this.getTargetPosition(v6 + v5);
                                KeditorView.this._focusedPosition = v7;
                                KeditorView.internalSmoothScrollToPosition$default(KeditorView.this, KeditorView.this._focusedPosition, null, 2, null);
                                KeditorView.this.refreshFocus();
                            }
                            KeditorView.this.adjustItems();
                            return L.INSTANCE;
                        }
                        if(viewRequest0 instanceof InsertKeditorItem) {
                            int v9 = ((InsertKeditorItem)viewRequest0).getPosition() <= -1 ? KeditorView.this.getKeditorAdapter().lastItemIndex() : ((InsertKeditorItem)viewRequest0).getPosition();
                            int v10 = KeditorView.this.getKeditorAdapter().insert(v9, new KeditorItem[]{((InsertKeditorItem)viewRequest0).getItem()});
                            KeditorView.this._focusedPosition = v10;
                            if(!((InsertKeditorItem)viewRequest0).getSkipScroll() && ((InsertKeditorItem)viewRequest0).getPosition() > -1) {
                                ScrollTo scrollTo1 = new ScrollTo(((InsertKeditorItem)viewRequest0).getPosition(), false, null, 6, null);
                                KeditorView.this.scrollTo(scrollTo1);
                            }
                            KeditorView.this.refreshFocus();
                            return L.INSTANCE;
                        }
                        if(viewRequest0 instanceof ReplaceItems) {
                            int v11 = ((ReplaceItems)viewRequest0).getPosition();
                            int v12 = KeditorView.this.getTargetPosition(v11);
                            int v13 = ((ReplaceItems)viewRequest0).getToPosition();
                            int v14 = KeditorView.this.getTargetPosition(v13);
                            KeditorView.this.getKeditorAdapter().replaceItem(v12, ((ReplaceItems)viewRequest0).getItems(), ((ReplaceItems)viewRequest0).getNotify());
                            KeditorView.this._focusedPosition = v14;
                            ScrollTo scrollTo2 = new ScrollTo(v14, true, null, 4, null);
                            KeditorView.this.scrollTo(scrollTo2);
                            return L.INSTANCE;
                        }
                        if(viewRequest0 instanceof RemoveItem) {
                            int v15 = ((RemoveItem)viewRequest0).getPosition();
                            KeditorView.this.getKeditorAdapter().removeItem(v15, ((boolean)(true ^ ((RemoveItem)viewRequest0).getIgnoreAdjust())));
                            if(((RemoveItem)viewRequest0).getIgnoreAdjust()) {
                                RequestFocus viewRequest$RequestFocus0 = new RequestFocus(v15, false, 2, null);
                                KeEvent.INSTANCE.postInScope(viewRequest$RequestFocus0);
                                return L.INSTANCE;
                            }
                            if(v15 > KeditorView.this.getKeditorAdapter().getItems().size()) {
                                KeditorView.this._focusedPosition = -1;
                            }
                            com.kakao.keditor.util.eventbus.ToolbarRequest.FocusCategory toolbarRequest$FocusCategory1 = new com.kakao.keditor.util.eventbus.ToolbarRequest.FocusCategory(Idle.INSTANCE);
                            KeEvent.INSTANCE.postInScope(toolbarRequest$FocusCategory1);
                            return L.INSTANCE;
                        }
                        if(viewRequest0 instanceof ResetAllItems) {
                            KeditorView.this.getKeditorAdapter().resetAllItems();
                            return L.INSTANCE;
                        }
                        if(viewRequest0 instanceof MergeText) {
                            Object object2 = KeditorView.this.getKeditorAdapter().get(((MergeText)viewRequest0).getTo());
                            KeditorView keditorView0 = KeditorView.this;
                            if(((KeditorItem)object2) instanceof ParagraphItem) {
                                ((ParagraphItem)(((KeditorItem)object2))).setHasPendingFocus(true);
                                ((ParagraphItem)(((KeditorItem)object2))).setSelectionStart(((ParagraphItem)(((KeditorItem)object2))).getText().length());
                                ((ParagraphItem)(((KeditorItem)object2))).setSelectionEnd(((ParagraphItem)(((KeditorItem)object2))).getText().length());
                                Object object3 = keditorView0.getKeditorAdapter().get(((MergeText)viewRequest0).getFrom());
                                A.checkNotNull(object3, "null cannot be cast to non-null type com.kakao.keditor.plugin.itemspec.paragraph.ParagraphItem");
                                ParagraphItemKt.merge(((ParagraphItem)(((KeditorItem)object2))), ((ParagraphItem)object3));
                                keditorView0.getKeditorAdapter().delete(((MergeText)viewRequest0).getFrom());
                                keditorView0.getKeditorAdapter().notifyItemRangeChanged(((MergeText)viewRequest0).getTo(), 2);
                                return L.INSTANCE;
                            }
                        }
                        else {
                            if(viewRequest0 instanceof EditorSortRequest) {
                                Alignment alignment0 = ((EditorSortRequest)viewRequest0).getAlignment();
                                KeditorView.this.setAlignment(alignment0);
                                KeditorView.this.adjustItems();
                                return L.INSTANCE;
                            }
                            if(viewRequest0 instanceof com.kakao.keditor.util.eventbus.ViewRequest.ScrollTo) {
                                if(((com.kakao.keditor.util.eventbus.ViewRequest.ScrollTo)viewRequest0).getPosition() > -1) {
                                    v16 = ((com.kakao.keditor.util.eventbus.ViewRequest.ScrollTo)viewRequest0).getPosition();
                                }
                                else {
                                    KeditorItem keditorItem1 = ((com.kakao.keditor.util.eventbus.ViewRequest.ScrollTo)viewRequest0).getItem();
                                    v16 = KeditorView.this.indexOf$keditor_release(keditorItem1);
                                }
                                int v17 = KeditorView.this.getKeditorAdapter().viewPositionAt(v16);
                                f1 f10 = KeditorView.this.getLayoutManager();
                                A.checkNotNull(f10, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                                int v18 = ((LinearLayoutManager)f10).findFirstVisibleItemPosition();
                                f1 f11 = KeditorView.this.getLayoutManager();
                                A.checkNotNull(f11, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                                if(v17 <= ((LinearLayoutManager)f11).findLastVisibleItemPosition() && v17 >= v18) {
                                    b b0 = new b(viewRequest0, 0);
                                    KeditorView.this.post(b0);
                                    return L.INSTANCE;
                                }
                                a a0 = ((com.kakao.keditor.util.eventbus.ViewRequest.ScrollTo)viewRequest0).getDoAfterScroll();
                                KeditorView.this.internalSmoothScrollToPosition(v16, a0);
                                return L.INSTANCE;
                            }
                            if(viewRequest0 instanceof ScrollToSpecificTextIndex) {
                                TextItem textItem0 = ((ScrollToSpecificTextIndex)viewRequest0).getItem();
                                int v19 = KeditorView.this.indexOf$keditor_release(textItem0);
                                if(v19 < 0) {
                                    return L.INSTANCE;
                                }
                                int v20 = KeditorView.this.getKeditorAdapter().viewPositionAt(v19);
                                z1 z10 = KeditorView.this.findViewHolderForAdapterPosition(v20);
                                if(z10 != null) {
                                    KeditorView.this.getItemSpecs().byType(((ScrollToSpecificTextIndex)viewRequest0).getItem().getType()).onRenderingRequest(z10.itemView, viewRequest0);
                                    return L.INSTANCE;
                                }
                                KeditorView.this.scrollToPosition(v19);
                                c c0 = new c(KeditorView.this, v19, viewRequest0, 0);
                                KeditorView.this.post(c0);
                                return L.INSTANCE;
                            }
                            if(viewRequest0 instanceof RequestFocusToFirstTextItem) {
                                if(!(s0.firstOrNull(KeditorView.this.getKeditorAdapter().getItems()) instanceof SingleTextItem)) {
                                    goto label_175;
                                }
                                RequestFocus viewRequest$RequestFocus1 = new RequestFocus(0, false, 2, null);
                                KeEvent.INSTANCE.postInScope(viewRequest$RequestFocus1);
                                int v21 = KeditorView.this.getKeditorAdapter().viewPositionAt(0);
                                z1 z11 = KeditorView.this.findViewHolderForAdapterPosition(v21);
                                if(z11 != null) {
                                    View view0 = z11.itemView;
                                    if(view0 != null) {
                                        view0.requestFocusFromTouch();
                                        return L.INSTANCE;
                                    label_175:
                                        InsertKeditorItem viewRequest$InsertKeditorItem0 = new InsertKeditorItem(new ParagraphItem(new SpannableStringBuilder(""), true, false, 4, null), 0, false, 4, null);
                                        KeEvent.INSTANCE.postInScope(viewRequest$InsertKeditorItem0);
                                        return L.INSTANCE;
                                    }
                                }
                            }
                            else {
                                if(viewRequest0 instanceof GrammarViewRequest) {
                                    KeditorItem keditorItem2 = ((GrammarViewRequest)viewRequest0).getKeditorItem();
                                    int v22 = KeditorView.this.indexOf$keditor_release(keditorItem2);
                                    if(v22 < 0) {
                                        return L.INSTANCE;
                                    }
                                    int v23 = KeditorView.this.getKeditorAdapter().viewPositionAt(v22);
                                    z1 z12 = KeditorView.this.findViewHolderForAdapterPosition(v23);
                                    if(z12 != null) {
                                        KeditorView.this.getItemSpecs().byType(((GrammarViewRequest)viewRequest0).getKeditorItem().getType()).onRenderingRequest(z12.itemView, viewRequest0);
                                        return L.INSTANCE;
                                    }
                                    KeditorView.this.scrollToPosition(v22);
                                    c c1 = new c(KeditorView.this, v22, viewRequest0, 1);
                                    KeditorView.this.post(c1);
                                    return L.INSTANCE;
                                }
                                if(!(viewRequest0 instanceof UpdateRepresentState) || ((UpdateRepresentState)viewRequest0).getPosition() < 0) {
                                    return L.INSTANCE;
                                }
                                KeditorView.this.getKeditorAdapter().onViewRequest(viewRequest0);
                                if(!((UpdateRepresentState)viewRequest0).isSet()) {
                                    KeditorView.this.backupRepresentativeImage = null;
                                }
                                Object object4 = KeditorView.this.getKeditorAdapter().get(((UpdateRepresentState)viewRequest0).getPosition());
                                ((UpdateRepresentState)viewRequest0).setItem(((KeditorItem)object4));
                                DefaultImpls.onRenderingRequest$default(KeditorView.this.getItemSpecs().byType(((KeditorItem)object4).getType()), null, viewRequest0, 1, null);
                            }
                        }
                    }
                }
                return L.INSTANCE;
            }

            @Override  // kotlinx.coroutines.flow.i
            public Object emit(Object object0, d d0) {
                return this.emit(((ViewRequest)object0), d0);
            }

            private static final void emit$lambda$10$lambda$9(KeditorView keditorView0, int v, ViewRequest viewRequest0) {
                A.checkNotNullParameter(keditorView0, "this$0");
                A.checkNotNullParameter(viewRequest0, "$request");
                z1 z10 = keditorView0.findViewHolderForAdapterPosition(keditorView0.getKeditorAdapter().viewPositionAt(v));
                if(z10 != null) {
                    keditorView0.getItemSpecs().byType(((GrammarViewRequest)viewRequest0).getKeditorItem().getType()).onRenderingRequest(z10.itemView, viewRequest0);
                }
            }

            private static final void emit$lambda$2(ViewRequest viewRequest0) {
                A.checkNotNullParameter(viewRequest0, "$request");
                a a0 = ((com.kakao.keditor.util.eventbus.ViewRequest.ScrollTo)viewRequest0).getDoAfterScroll();
                if(a0 != null) {
                    a0.invoke();
                }
            }

            private static final void emit$lambda$6$lambda$5(KeditorView keditorView0, int v, ViewRequest viewRequest0) {
                A.checkNotNullParameter(keditorView0, "this$0");
                A.checkNotNullParameter(viewRequest0, "$request");
                z1 z10 = keditorView0.findViewHolderForAdapterPosition(keditorView0.getKeditorAdapter().viewPositionAt(v));
                if(z10 != null) {
                    keditorView0.getItemSpecs().byType(((ScrollToSpecificTextIndex)viewRequest0).getItem().getType()).onRenderingRequest(z10.itemView, viewRequest0);
                }
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001A\u00020\u00042\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/h;", "Lkotlinx/coroutines/flow/i;", "collector", "Lkotlin/L;", "collect", "(Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/d;)Ljava/lang/Object;", "com/kakao/keditor/util/eventbus/KeEvent$subscribe$$inlined$filter$1", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public final class com.kakao.keditor.KeditorView.startViewRequestCollector..inlined.subscribe.1 implements kotlinx.coroutines.flow.h {
            final kotlinx.coroutines.flow.h $this_unsafeTransform$inlined;

            public com.kakao.keditor.KeditorView.startViewRequestCollector..inlined.subscribe.1(kotlinx.coroutines.flow.h h0) {
                this.$this_unsafeTransform$inlined = h0;
                super();
            }

            @Override  // kotlinx.coroutines.flow.h
            public Object collect(kotlinx.coroutines.flow.i i0, d d0) {
                com.kakao.keditor.KeditorView.startViewRequestCollector..inlined.subscribe.1.2 keditorView$startViewRequestCollector$$inlined$subscribe$1$20 = new kotlinx.coroutines.flow.i() {
                    final kotlinx.coroutines.flow.i $this_unsafeFlow;

                    {
                        this.$this_unsafeFlow = i0;
                        super();
                    }

                    @Override  // kotlinx.coroutines.flow.i
                    public final Object emit(Object object0, d d0) {
                        com.kakao.keditor.KeditorView.startViewRequestCollector..inlined.subscribe.1.2.1 keditorView$startViewRequestCollector$$inlined$subscribe$1$2$10;
                        if(d0 instanceof com.kakao.keditor.KeditorView.startViewRequestCollector..inlined.subscribe.1.2.1) {
                            keditorView$startViewRequestCollector$$inlined$subscribe$1$2$10 = (com.kakao.keditor.KeditorView.startViewRequestCollector..inlined.subscribe.1.2.1)d0;
                            int v = keditorView$startViewRequestCollector$$inlined$subscribe$1$2$10.label;
                            if((v & 0x80000000) == 0) {
                                keditorView$startViewRequestCollector$$inlined$subscribe$1$2$10 = new ContinuationImpl(d0) {
                                    Object L$0;
                                    Object L$1;
                                    int label;
                                    Object result;

                                    {
                                        com.kakao.keditor.KeditorView.startViewRequestCollector..inlined.subscribe.1.2.this = keditorView$startViewRequestCollector$$inlined$subscribe$1$20;
                                        super(d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        this.result = object0;
                                        this.label |= 0x80000000;
                                        return com.kakao.keditor.KeditorView.startViewRequestCollector..inlined.subscribe.1.2.this.emit(null, this);
                                    }
                                };
                            }
                            else {
                                keditorView$startViewRequestCollector$$inlined$subscribe$1$2$10.label = v ^ 0x80000000;
                            }
                        }
                        else {
                            keditorView$startViewRequestCollector$$inlined$subscribe$1$2$10 = new ContinuationImpl(d0) {
                                Object L$0;
                                Object L$1;
                                int label;
                                Object result;

                                {
                                    com.kakao.keditor.KeditorView.startViewRequestCollector..inlined.subscribe.1.2.this = keditorView$startViewRequestCollector$$inlined$subscribe$1$20;
                                    super(d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    this.result = object0;
                                    this.label |= 0x80000000;
                                    return com.kakao.keditor.KeditorView.startViewRequestCollector..inlined.subscribe.1.2.this.emit(null, this);
                                }
                            };
                        }
                        Object object1 = keditorView$startViewRequestCollector$$inlined$subscribe$1$2$10.result;
                        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(keditorView$startViewRequestCollector$$inlined$subscribe$1$2$10.label) {
                            case 0: {
                                r.throwOnFailure(object1);
                                kotlinx.coroutines.flow.i i0 = this.$this_unsafeFlow;
                                if(object0 instanceof ViewRequest) {
                                    keditorView$startViewRequestCollector$$inlined$subscribe$1$2$10.label = 1;
                                    if(i0.emit(object0, keditorView$startViewRequestCollector$$inlined$subscribe$1$2$10) == object2) {
                                        return object2;
                                    }
                                }
                                return L.INSTANCE;
                            }
                            case 1: {
                                r.throwOnFailure(object1);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                };
                Object object0 = this.$this_unsafeTransform$inlined.collect(keditorView$startViewRequestCollector$$inlined$subscribe$1$20, d0);
                return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
            }
        }

    }

    private final void unregisterEditor() {
        Keditor.INSTANCE.unregister$keditor_release(this);
        PluginSpecRequester.INSTANCE.unregisterPlugins(this.editorId);
        this.getViewTreeObserver().removeOnGlobalFocusChangeListener(this.internalGlobalFocusChangeListener);
    }

    private final List unzipUploadableItems() {
        Iterable iterable0 = this.allItems$keditor_release();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            if(((KeditorItem)object0) instanceof HasExtraUploadable) {
                arrayList0.add(object0);
            }
        }
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
        for(Object object1: arrayList0) {
            A.checkNotNull(((KeditorItem)object1), "null cannot be cast to non-null type com.kakao.keditor.plugin.attrs.item.HasExtraUploadable");
            arrayList1.add(((HasExtraUploadable)(((KeditorItem)object1))));
        }
        List list0 = new ArrayList();
        for(Object object2: arrayList1) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(((HasExtraUploadable)object2).getUploadables());
            n0.addAll(list0, arrayList2);
        }
        return list0;
    }

    private final void updateDragAndDropEnabled() {
        Boolean boolean1;
        Keditor keditor0 = Keditor.INSTANCE;
        Integer integer0 = this.editorId;
        Boolean boolean0 = Boolean.TRUE;
        if(KeditorStandardKt.getOr(keditor0.getLocalConfigs(), integer0, null) == null || !((Map)z.h(keditor0, integer0)).containsKey("drag_and_drop_enabled")) {
            Object object1 = keditor0.getConfig().get("drag_and_drop_enabled");
            if(!(object1 instanceof Boolean)) {
                object1 = null;
            }
            boolean1 = (Boolean)object1;
        }
        else {
            Object object0 = ((Map)z.h(keditor0, integer0)).get("drag_and_drop_enabled");
            if(!(object0 instanceof Boolean)) {
                object0 = null;
            }
            boolean1 = (Boolean)object0;
        }
        if(boolean1 != null) {
            boolean0 = boolean1;
        }
        if(boolean0.booleanValue()) {
            o0 o00 = this.itemTouchHelper;
            if(o00 != null) {
                o00.attachToRecyclerView(this);
            }
        }
        else {
            o0 o01 = this.itemTouchHelper;
            if(o01 != null) {
                o01.attachToRecyclerView(null);
            }
        }
    }

    public final List uploadFailedItems() {
        Iterable iterable0 = this.allUploadableItems();
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            if(((Uploadable)object0).getLocation() == Location.FAILED) {
                list0.add(object0);
            }
        }
        return list0;
    }

    public final List uploadedItems() {
        Iterable iterable0 = this.allUploadableItems();
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            if(((Uploadable)object0).getLocation() == Location.UPLOADED) {
                list0.add(object0);
            }
        }
        return list0;
    }
}

