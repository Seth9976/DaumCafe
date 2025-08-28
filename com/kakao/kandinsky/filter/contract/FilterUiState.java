package com.kakao.kandinsky.filter.contract;

import B.e;
import U7.a;
import U7.l;
import U7.r;
import androidx.compose.animation.j0;
import com.kakao.kandinsky.core.kdphoto.Effect;
import com.kakao.kandinsky.core.kdphoto.Filter;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.preview.PreviewUiState;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.G0;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bM\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u00C1\u0002\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0005\u0012\b\b\u0002\u0010\b\u001A\u00020\u0007\u0012\u000E\b\u0002\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0014\b\u0002\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000E0\f\u0012\b\b\u0002\u0010\u0011\u001A\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001A\u00020\u0012\u00122\b\u0002\u0010\u0019\u001A,\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0015\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014\u0012\u0014\b\u0002\u0010\u001C\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001B0\u001A\u0012\u0014\b\u0002\u0010\u001D\u001A\u000E\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001B0\u001A\u0012\u0014\b\u0002\u0010\u001E\u001A\u000E\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001B0\u001A\u0012\u0014\b\u0002\u0010\u001F\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u001B0\u001A\u0012\u0014\b\u0002\u0010 \u001A\u000E\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001B0\u001A\u0012\u000E\b\u0002\u0010\"\u001A\b\u0012\u0004\u0012\u00020\u001B0!\u0012\u0014\b\u0002\u0010#\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u001B0\u001A\u0012\u000E\b\u0002\u0010$\u001A\b\u0012\u0004\u0012\u00020\u001B0!\u00A2\u0006\u0004\b%\u0010&J\r\u0010\'\u001A\u00020\u000E\u00A2\u0006\u0004\b\'\u0010(J\u0010\u0010)\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b)\u0010*J\u0010\u0010+\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b+\u0010,J\u0010\u0010-\u001A\u00020\u0007H\u00C6\u0003\u00A2\u0006\u0004\b-\u0010.J\u0016\u0010/\u001A\b\u0012\u0004\u0012\u00020\n0\tH\u00C6\u0003\u00A2\u0006\u0004\b/\u00100J\u001C\u00101\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000E0\fH\u00C6\u0003\u00A2\u0006\u0004\b1\u00102J\u0010\u00103\u001A\u00020\u0010H\u00C6\u0003\u00A2\u0006\u0004\b3\u00104J\u0010\u00105\u001A\u00020\u0012H\u00C6\u0003\u00A2\u0006\u0004\b5\u00106J:\u00107\u001A,\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0015\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014H\u00C6\u0003\u00A2\u0006\u0004\b7\u00108J\u001C\u00109\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001B0\u001AH\u00C6\u0003\u00A2\u0006\u0004\b9\u0010:J\u001C\u0010;\u001A\u000E\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001B0\u001AH\u00C6\u0003\u00A2\u0006\u0004\b;\u0010:J\u001C\u0010<\u001A\u000E\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001B0\u001AH\u00C6\u0003\u00A2\u0006\u0004\b<\u0010:J\u001C\u0010=\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u001B0\u001AH\u00C6\u0003\u00A2\u0006\u0004\b=\u0010:J\u001C\u0010>\u001A\u000E\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001B0\u001AH\u00C6\u0003\u00A2\u0006\u0004\b>\u0010:J\u0016\u0010?\u001A\b\u0012\u0004\u0012\u00020\u001B0!H\u00C6\u0003\u00A2\u0006\u0004\b?\u0010@J\u001C\u0010A\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u001B0\u001AH\u00C6\u0003\u00A2\u0006\u0004\bA\u0010:J\u0016\u0010B\u001A\b\u0012\u0004\u0012\u00020\u001B0!H\u00C6\u0003\u00A2\u0006\u0004\bB\u0010@J\u00CA\u0002\u0010C\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0004\u001A\u00020\u00022\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00072\u000E\b\u0002\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\n0\t2\u0014\b\u0002\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000E0\f2\b\b\u0002\u0010\u0011\u001A\u00020\u00102\b\b\u0002\u0010\u0013\u001A\u00020\u001222\b\u0002\u0010\u0019\u001A,\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0015\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00142\u0014\b\u0002\u0010\u001C\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001B0\u001A2\u0014\b\u0002\u0010\u001D\u001A\u000E\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001B0\u001A2\u0014\b\u0002\u0010\u001E\u001A\u000E\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001B0\u001A2\u0014\b\u0002\u0010\u001F\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u001B0\u001A2\u0014\b\u0002\u0010 \u001A\u000E\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001B0\u001A2\u000E\b\u0002\u0010\"\u001A\b\u0012\u0004\u0012\u00020\u001B0!2\u0014\b\u0002\u0010#\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u001B0\u001A2\u000E\b\u0002\u0010$\u001A\b\u0012\u0004\u0012\u00020\u001B0!H\u00C6\u0001\u00A2\u0006\u0004\bC\u0010DJ\u0010\u0010E\u001A\u00020\rH\u00D6\u0001\u00A2\u0006\u0004\bE\u0010FJ\u0010\u0010G\u001A\u00020\u0015H\u00D6\u0001\u00A2\u0006\u0004\bG\u0010HJ\u001A\u0010J\u001A\u00020\u00072\b\u0010I\u001A\u0004\u0018\u00010\u0018H\u00D6\u0003\u00A2\u0006\u0004\bJ\u0010KJ\u0010\u0010L\u001A\u00020\u0002H\u00C2\u0003\u00A2\u0006\u0004\bL\u0010*R\u001A\u0010\u0003\u001A\u00020\u00028\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0003\u0010M\u001A\u0004\bN\u0010*R\u0014\u0010\u0004\u001A\u00020\u00028\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0004\u0010MR\u001A\u0010\u0006\u001A\u00020\u00058\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0006\u0010O\u001A\u0004\bP\u0010,R\u0017\u0010\b\u001A\u00020\u00078\u0006\u00A2\u0006\f\n\u0004\b\b\u0010Q\u001A\u0004\b\b\u0010.R\u001D\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\n0\t8\u0006\u00A2\u0006\f\n\u0004\b\u000B\u0010R\u001A\u0004\bS\u00100R#\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000E0\f8\u0006\u00A2\u0006\f\n\u0004\b\u000F\u0010T\u001A\u0004\bU\u00102R\u0017\u0010\u0011\u001A\u00020\u00108\u0006\u00A2\u0006\f\n\u0004\b\u0011\u0010V\u001A\u0004\bW\u00104R\u0017\u0010\u0013\u001A\u00020\u00128\u0006\u00A2\u0006\f\n\u0004\b\u0013\u0010X\u001A\u0004\bY\u00106RA\u0010\u0019\u001A,\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0015\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00148\u0006\u00A2\u0006\f\n\u0004\b\u0019\u0010Z\u001A\u0004\b[\u00108R#\u0010\u001C\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001B0\u001A8\u0006\u00A2\u0006\f\n\u0004\b\u001C\u0010\\\u001A\u0004\b]\u0010:R#\u0010\u001D\u001A\u000E\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001B0\u001A8\u0006\u00A2\u0006\f\n\u0004\b\u001D\u0010\\\u001A\u0004\b^\u0010:R#\u0010\u001E\u001A\u000E\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001B0\u001A8\u0006\u00A2\u0006\f\n\u0004\b\u001E\u0010\\\u001A\u0004\b_\u0010:R#\u0010\u001F\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u001B0\u001A8\u0006\u00A2\u0006\f\n\u0004\b\u001F\u0010\\\u001A\u0004\b`\u0010:R#\u0010 \u001A\u000E\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001B0\u001A8\u0006\u00A2\u0006\f\n\u0004\b \u0010\\\u001A\u0004\ba\u0010:R\u001D\u0010\"\u001A\b\u0012\u0004\u0012\u00020\u001B0!8\u0006\u00A2\u0006\f\n\u0004\b\"\u0010b\u001A\u0004\bc\u0010@R#\u0010#\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u001B0\u001A8\u0006\u00A2\u0006\f\n\u0004\b#\u0010\\\u001A\u0004\bd\u0010:R\u001D\u0010$\u001A\b\u0012\u0004\u0012\u00020\u001B0!8\u0006\u00A2\u0006\f\n\u0004\b$\u0010b\u001A\u0004\be\u0010@R\u0017\u0010f\u001A\u00020\u00078\u0006\u00A2\u0006\f\n\u0004\bf\u0010Q\u001A\u0004\bg\u0010.R\u0017\u0010h\u001A\u00020\n8\u0006\u00A2\u0006\f\n\u0004\bh\u0010i\u001A\u0004\bj\u0010kR\u0017\u0010l\u001A\u00020\u000E8\u0006\u00A2\u0006\f\n\u0004\bl\u0010m\u001A\u0004\bn\u0010(R\u0017\u0010p\u001A\u00020o8\u0006\u00A2\u0006\f\n\u0004\bp\u0010q\u001A\u0004\br\u0010s\u00A8\u0006t"}, d2 = {"Lcom/kakao/kandinsky/filter/contract/FilterUiState;", "Lcom/kakao/kandinsky/preview/PreviewUiState;", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "photo", "savedPhoto", "LO/l;", "contentBounds", "", "isSingleImage", "", "Lcom/kakao/kandinsky/core/kdphoto/Filter;", "filterList", "", "", "", "filterIntensityMap", "Lcom/kakao/kandinsky/filter/contract/FeatureMenu;", "featureMenu", "Lcom/kakao/kandinsky/filter/contract/EffectMenu;", "effectMenu", "Lkotlin/Function4;", "", "Lkotlin/coroutines/d;", "Landroid/graphics/Bitmap;", "", "getThumbnail", "Lkotlin/Function1;", "Lkotlin/L;", "updatePreviewBounds", "onClickFeatureMenu", "onClickFilter", "changeFilterIntensity", "onClickEffectMenu", "Lkotlin/Function0;", "onClickReset", "changeEffectValue", "onClickCancel", "<init>", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;LO/l;ZLjava/util/List;Ljava/util/Map;Lcom/kakao/kandinsky/filter/contract/FeatureMenu;Lcom/kakao/kandinsky/filter/contract/EffectMenu;LU7/r;LU7/l;LU7/l;LU7/l;LU7/l;LU7/l;LU7/a;LU7/l;LU7/a;)V", "getEffectValue", "()F", "component1", "()Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "component3", "()LO/l;", "component4", "()Z", "component5", "()Ljava/util/List;", "component6", "()Ljava/util/Map;", "component7", "()Lcom/kakao/kandinsky/filter/contract/FeatureMenu;", "component8", "()Lcom/kakao/kandinsky/filter/contract/EffectMenu;", "component9", "()LU7/r;", "component10", "()LU7/l;", "component11", "component12", "component13", "component14", "component15", "()LU7/a;", "component16", "component17", "copy", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;LO/l;ZLjava/util/List;Ljava/util/Map;Lcom/kakao/kandinsky/filter/contract/FeatureMenu;Lcom/kakao/kandinsky/filter/contract/EffectMenu;LU7/r;LU7/l;LU7/l;LU7/l;LU7/l;LU7/l;LU7/a;LU7/l;LU7/a;)Lcom/kakao/kandinsky/filter/contract/FilterUiState;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "component2", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "getPhoto", "LO/l;", "getContentBounds", "Z", "Ljava/util/List;", "getFilterList", "Ljava/util/Map;", "getFilterIntensityMap", "Lcom/kakao/kandinsky/filter/contract/FeatureMenu;", "getFeatureMenu", "Lcom/kakao/kandinsky/filter/contract/EffectMenu;", "getEffectMenu", "LU7/r;", "getGetThumbnail", "LU7/l;", "getUpdatePreviewBounds", "getOnClickFeatureMenu", "getOnClickFilter", "getChangeFilterIntensity", "getOnClickEffectMenu", "LU7/a;", "getOnClickReset", "getChangeEffectValue", "getOnClickCancel", "changed", "getChanged", "filter", "Lcom/kakao/kandinsky/core/kdphoto/Filter;", "getFilter", "()Lcom/kakao/kandinsky/core/kdphoto/Filter;", "filterIntensity", "F", "getFilterIntensity", "Lcom/kakao/kandinsky/core/kdphoto/Effect;", "effect", "Lcom/kakao/kandinsky/core/kdphoto/Effect;", "getEffect", "()Lcom/kakao/kandinsky/core/kdphoto/Effect;", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class FilterUiState extends PreviewUiState {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[EffectMenu.values().length];
            try {
                arr_v[EffectMenu.Brightness.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[EffectMenu.Contrast.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[EffectMenu.Saturation.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[EffectMenu.Temperature.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[EffectMenu.Vignette.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    public static final int $stable = 8;
    private final l changeEffectValue;
    private final l changeFilterIntensity;
    private final boolean changed;
    private final O.l contentBounds;
    private final Effect effect;
    private final EffectMenu effectMenu;
    private final FeatureMenu featureMenu;
    private final Filter filter;
    private final float filterIntensity;
    private final Map filterIntensityMap;
    private final List filterList;
    private final r getThumbnail;
    private final boolean isSingleImage;
    private final a onClickCancel;
    private final l onClickEffectMenu;
    private final l onClickFeatureMenu;
    private final l onClickFilter;
    private final a onClickReset;
    private final KDPhoto photo;
    private final KDPhoto savedPhoto;
    private final l updatePreviewBounds;

    public FilterUiState() {
        this(null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFFF, null);
    }

    public FilterUiState(KDPhoto kDPhoto0, KDPhoto kDPhoto1, O.l l0, boolean z, List list0, Map map0, FeatureMenu featureMenu0, EffectMenu effectMenu0, r r0, l l1, l l2, l l3, l l4, l l5, a a0, l l6, a a1) {
        A.checkNotNullParameter(kDPhoto0, "photo");
        A.checkNotNullParameter(kDPhoto1, "savedPhoto");
        A.checkNotNullParameter(l0, "contentBounds");
        A.checkNotNullParameter(list0, "filterList");
        A.checkNotNullParameter(map0, "filterIntensityMap");
        A.checkNotNullParameter(featureMenu0, "featureMenu");
        A.checkNotNullParameter(effectMenu0, "effectMenu");
        A.checkNotNullParameter(r0, "getThumbnail");
        A.checkNotNullParameter(l1, "updatePreviewBounds");
        A.checkNotNullParameter(l2, "onClickFeatureMenu");
        A.checkNotNullParameter(l3, "onClickFilter");
        A.checkNotNullParameter(l4, "changeFilterIntensity");
        A.checkNotNullParameter(l5, "onClickEffectMenu");
        A.checkNotNullParameter(a0, "onClickReset");
        A.checkNotNullParameter(l6, "changeEffectValue");
        A.checkNotNullParameter(a1, "onClickCancel");
        super();
        this.photo = kDPhoto0;
        this.savedPhoto = kDPhoto1;
        this.contentBounds = l0;
        this.isSingleImage = z;
        this.filterList = list0;
        this.filterIntensityMap = map0;
        this.featureMenu = featureMenu0;
        this.effectMenu = effectMenu0;
        this.getThumbnail = r0;
        this.updatePreviewBounds = l1;
        this.onClickFeatureMenu = l2;
        this.onClickFilter = l3;
        this.changeFilterIntensity = l4;
        this.onClickEffectMenu = l5;
        this.onClickReset = a0;
        this.changeEffectValue = l6;
        this.onClickCancel = a1;
        this.changed = !A.areEqual(this.getPhoto(), kDPhoto1);
        this.filter = this.getPhoto().getFilter();
        this.filterIntensity = this.getPhoto().getFilterIntensity();
        this.effect = this.getPhoto().getEffect();
    }

    public FilterUiState(KDPhoto kDPhoto0, KDPhoto kDPhoto1, O.l l0, boolean z, List list0, Map map0, FeatureMenu featureMenu0, EffectMenu effectMenu0, r r0, l l1, l l2, l l3, l l4, l l5, a a0, l l6, a a1, int v, s s0) {
        KDPhoto kDPhoto2 = (v & 1) == 0 ? kDPhoto0 : KDPhoto.Companion.getEmpty();
        KDPhoto kDPhoto3 = (v & 2) == 0 ? kDPhoto1 : KDPhoto.Companion.getEmpty();
        O.l l7 = (v & 4) == 0 ? l0 : O.l.Companion.getZero();
        List list1 = (v & 16) == 0 ? list0 : h0.emptyList();
        Map map1 = (v & 0x20) == 0 ? map0 : G0.emptyMap();
        FeatureMenu featureMenu1 = (v & 0x40) == 0 ? featureMenu0 : FeatureMenu.Filter;
        EffectMenu effectMenu1 = (v & 0x80) == 0 ? effectMenu0 : EffectMenu.Brightness;
        r r1 = (v & 0x100) == 0 ? r0 : new r() {
            int label;

            {
                super(4, d0);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                return this.invoke(((String)object0), ((Filter)object1), ((Number)object2).intValue(), ((d)object3));
            }

            public final Object invoke(String s, Filter filter0, int v, d d0) {
                return new com.kakao.kandinsky.filter.contract.FilterUiState.1(d0).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                return null;
            }
        };
        l l8 = (v & 0x200) == 0 ? l1 : com.kakao.kandinsky.filter.contract.FilterUiState.2.INSTANCE;
        l l9 = (v & 0x400) == 0 ? l2 : com.kakao.kandinsky.filter.contract.FilterUiState.3.INSTANCE;
        l l10 = (v & 0x800) == 0 ? l3 : com.kakao.kandinsky.filter.contract.FilterUiState.4.INSTANCE;
        l l11 = (v & 0x1000) == 0 ? l4 : com.kakao.kandinsky.filter.contract.FilterUiState.5.INSTANCE;
        l l12 = (v & 0x2000) == 0 ? l5 : com.kakao.kandinsky.filter.contract.FilterUiState.6.INSTANCE;
        a a2 = (v & 0x4000) == 0 ? a0 : com.kakao.kandinsky.filter.contract.FilterUiState.7.INSTANCE;
        l l13 = (v & 0x8000) == 0 ? l6 : com.kakao.kandinsky.filter.contract.FilterUiState.8.INSTANCE;
        a a3 = (v & 0x10000) == 0 ? a1 : com.kakao.kandinsky.filter.contract.FilterUiState.9.INSTANCE;
        this(kDPhoto2, kDPhoto3, l7, ((v & 8) == 0 ? z : true), list1, map1, featureMenu1, effectMenu1, r1, l8, l9, l10, l11, l12, a2, l13, a3);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO/l;", "<anonymous parameter 0>", "Lkotlin/L;", "invoke", "(LO/l;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.filter.contract.FilterUiState.2 extends Lambda implements l {
            public static final com.kakao.kandinsky.filter.contract.FilterUiState.2 INSTANCE;

            static {
                com.kakao.kandinsky.filter.contract.FilterUiState.2.INSTANCE = new com.kakao.kandinsky.filter.contract.FilterUiState.2();
            }

            public com.kakao.kandinsky.filter.contract.FilterUiState.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((O.l)object0));
                return L.INSTANCE;
            }

            public final void invoke(O.l l0) {
                A.checkNotNullParameter(l0, "<anonymous parameter 0>");
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/kandinsky/filter/contract/FeatureMenu;", "<anonymous parameter 0>", "Lkotlin/L;", "invoke", "(Lcom/kakao/kandinsky/filter/contract/FeatureMenu;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.filter.contract.FilterUiState.3 extends Lambda implements l {
            public static final com.kakao.kandinsky.filter.contract.FilterUiState.3 INSTANCE;

            static {
                com.kakao.kandinsky.filter.contract.FilterUiState.3.INSTANCE = new com.kakao.kandinsky.filter.contract.FilterUiState.3();
            }

            public com.kakao.kandinsky.filter.contract.FilterUiState.3() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((FeatureMenu)object0));
                return L.INSTANCE;
            }

            public final void invoke(FeatureMenu featureMenu0) {
                A.checkNotNullParameter(featureMenu0, "<anonymous parameter 0>");
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Filter;", "<anonymous parameter 0>", "Lkotlin/L;", "invoke", "(Lcom/kakao/kandinsky/core/kdphoto/Filter;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.filter.contract.FilterUiState.4 extends Lambda implements l {
            public static final com.kakao.kandinsky.filter.contract.FilterUiState.4 INSTANCE;

            static {
                com.kakao.kandinsky.filter.contract.FilterUiState.4.INSTANCE = new com.kakao.kandinsky.filter.contract.FilterUiState.4();
            }

            public com.kakao.kandinsky.filter.contract.FilterUiState.4() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Filter)object0));
                return L.INSTANCE;
            }

            public final void invoke(Filter filter0) {
                A.checkNotNullParameter(filter0, "<anonymous parameter 0>");
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "<anonymous parameter 0>", "Lkotlin/L;", "invoke", "(F)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.filter.contract.FilterUiState.5 extends Lambda implements l {
            public static final com.kakao.kandinsky.filter.contract.FilterUiState.5 INSTANCE;

            static {
                com.kakao.kandinsky.filter.contract.FilterUiState.5.INSTANCE = new com.kakao.kandinsky.filter.contract.FilterUiState.5();
            }

            public com.kakao.kandinsky.filter.contract.FilterUiState.5() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(float f) {
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/kandinsky/filter/contract/EffectMenu;", "<anonymous parameter 0>", "Lkotlin/L;", "invoke", "(Lcom/kakao/kandinsky/filter/contract/EffectMenu;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.filter.contract.FilterUiState.6 extends Lambda implements l {
            public static final com.kakao.kandinsky.filter.contract.FilterUiState.6 INSTANCE;

            static {
                com.kakao.kandinsky.filter.contract.FilterUiState.6.INSTANCE = new com.kakao.kandinsky.filter.contract.FilterUiState.6();
            }

            public com.kakao.kandinsky.filter.contract.FilterUiState.6() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((EffectMenu)object0));
                return L.INSTANCE;
            }

            public final void invoke(EffectMenu effectMenu0) {
                A.checkNotNullParameter(effectMenu0, "<anonymous parameter 0>");
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.filter.contract.FilterUiState.7 extends Lambda implements a {
            public static final com.kakao.kandinsky.filter.contract.FilterUiState.7 INSTANCE;

            static {
                com.kakao.kandinsky.filter.contract.FilterUiState.7.INSTANCE = new com.kakao.kandinsky.filter.contract.FilterUiState.7();
            }

            public com.kakao.kandinsky.filter.contract.FilterUiState.7() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "<anonymous parameter 0>", "Lkotlin/L;", "invoke", "(F)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.filter.contract.FilterUiState.8 extends Lambda implements l {
            public static final com.kakao.kandinsky.filter.contract.FilterUiState.8 INSTANCE;

            static {
                com.kakao.kandinsky.filter.contract.FilterUiState.8.INSTANCE = new com.kakao.kandinsky.filter.contract.FilterUiState.8();
            }

            public com.kakao.kandinsky.filter.contract.FilterUiState.8() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(float f) {
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.filter.contract.FilterUiState.9 extends Lambda implements a {
            public static final com.kakao.kandinsky.filter.contract.FilterUiState.9 INSTANCE;

            static {
                com.kakao.kandinsky.filter.contract.FilterUiState.9.INSTANCE = new com.kakao.kandinsky.filter.contract.FilterUiState.9();
            }

            public com.kakao.kandinsky.filter.contract.FilterUiState.9() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    public final KDPhoto component1() {
        return this.photo;
    }

    public final l component10() {
        return this.updatePreviewBounds;
    }

    public final l component11() {
        return this.onClickFeatureMenu;
    }

    public final l component12() {
        return this.onClickFilter;
    }

    public final l component13() {
        return this.changeFilterIntensity;
    }

    public final l component14() {
        return this.onClickEffectMenu;
    }

    public final a component15() {
        return this.onClickReset;
    }

    public final l component16() {
        return this.changeEffectValue;
    }

    public final a component17() {
        return this.onClickCancel;
    }

    private final KDPhoto component2() {
        return this.savedPhoto;
    }

    public final O.l component3() {
        return this.contentBounds;
    }

    public final boolean component4() {
        return this.isSingleImage;
    }

    public final List component5() {
        return this.filterList;
    }

    public final Map component6() {
        return this.filterIntensityMap;
    }

    public final FeatureMenu component7() {
        return this.featureMenu;
    }

    public final EffectMenu component8() {
        return this.effectMenu;
    }

    public final r component9() {
        return this.getThumbnail;
    }

    public final FilterUiState copy(KDPhoto kDPhoto0, KDPhoto kDPhoto1, O.l l0, boolean z, List list0, Map map0, FeatureMenu featureMenu0, EffectMenu effectMenu0, r r0, l l1, l l2, l l3, l l4, l l5, a a0, l l6, a a1) {
        A.checkNotNullParameter(kDPhoto0, "photo");
        A.checkNotNullParameter(kDPhoto1, "savedPhoto");
        A.checkNotNullParameter(l0, "contentBounds");
        A.checkNotNullParameter(list0, "filterList");
        A.checkNotNullParameter(map0, "filterIntensityMap");
        A.checkNotNullParameter(featureMenu0, "featureMenu");
        A.checkNotNullParameter(effectMenu0, "effectMenu");
        A.checkNotNullParameter(r0, "getThumbnail");
        A.checkNotNullParameter(l1, "updatePreviewBounds");
        A.checkNotNullParameter(l2, "onClickFeatureMenu");
        A.checkNotNullParameter(l3, "onClickFilter");
        A.checkNotNullParameter(l4, "changeFilterIntensity");
        A.checkNotNullParameter(l5, "onClickEffectMenu");
        A.checkNotNullParameter(a0, "onClickReset");
        A.checkNotNullParameter(l6, "changeEffectValue");
        A.checkNotNullParameter(a1, "onClickCancel");
        return new FilterUiState(kDPhoto0, kDPhoto1, l0, z, list0, map0, featureMenu0, effectMenu0, r0, l1, l2, l3, l4, l5, a0, l6, a1);
    }

    public static FilterUiState copy$default(FilterUiState filterUiState0, KDPhoto kDPhoto0, KDPhoto kDPhoto1, O.l l0, boolean z, List list0, Map map0, FeatureMenu featureMenu0, EffectMenu effectMenu0, r r0, l l1, l l2, l l3, l l4, l l5, a a0, l l6, a a1, int v, Object object0) {
        KDPhoto kDPhoto2 = (v & 1) == 0 ? kDPhoto0 : filterUiState0.photo;
        KDPhoto kDPhoto3 = (v & 2) == 0 ? kDPhoto1 : filterUiState0.savedPhoto;
        O.l l7 = (v & 4) == 0 ? l0 : filterUiState0.contentBounds;
        boolean z1 = (v & 8) == 0 ? z : filterUiState0.isSingleImage;
        List list1 = (v & 16) == 0 ? list0 : filterUiState0.filterList;
        Map map1 = (v & 0x20) == 0 ? map0 : filterUiState0.filterIntensityMap;
        FeatureMenu featureMenu1 = (v & 0x40) == 0 ? featureMenu0 : filterUiState0.featureMenu;
        EffectMenu effectMenu1 = (v & 0x80) == 0 ? effectMenu0 : filterUiState0.effectMenu;
        r r1 = (v & 0x100) == 0 ? r0 : filterUiState0.getThumbnail;
        l l8 = (v & 0x200) == 0 ? l1 : filterUiState0.updatePreviewBounds;
        l l9 = (v & 0x400) == 0 ? l2 : filterUiState0.onClickFeatureMenu;
        l l10 = (v & 0x800) == 0 ? l3 : filterUiState0.onClickFilter;
        l l11 = (v & 0x1000) == 0 ? l4 : filterUiState0.changeFilterIntensity;
        l l12 = (v & 0x2000) == 0 ? l5 : filterUiState0.onClickEffectMenu;
        a a2 = (v & 0x4000) == 0 ? a0 : filterUiState0.onClickReset;
        l l13 = (v & 0x8000) == 0 ? l6 : filterUiState0.changeEffectValue;
        return (v & 0x10000) == 0 ? filterUiState0.copy(kDPhoto2, kDPhoto3, l7, z1, list1, map1, featureMenu1, effectMenu1, r1, l8, l9, l10, l11, l12, a2, l13, a1) : filterUiState0.copy(kDPhoto2, kDPhoto3, l7, z1, list1, map1, featureMenu1, effectMenu1, r1, l8, l9, l10, l11, l12, a2, l13, filterUiState0.onClickCancel);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof FilterUiState)) {
            return false;
        }
        if(!A.areEqual(this.photo, ((FilterUiState)object0).photo)) {
            return false;
        }
        if(!A.areEqual(this.savedPhoto, ((FilterUiState)object0).savedPhoto)) {
            return false;
        }
        if(!A.areEqual(this.contentBounds, ((FilterUiState)object0).contentBounds)) {
            return false;
        }
        if(this.isSingleImage != ((FilterUiState)object0).isSingleImage) {
            return false;
        }
        if(!A.areEqual(this.filterList, ((FilterUiState)object0).filterList)) {
            return false;
        }
        if(!A.areEqual(this.filterIntensityMap, ((FilterUiState)object0).filterIntensityMap)) {
            return false;
        }
        if(this.featureMenu != ((FilterUiState)object0).featureMenu) {
            return false;
        }
        if(this.effectMenu != ((FilterUiState)object0).effectMenu) {
            return false;
        }
        if(!A.areEqual(this.getThumbnail, ((FilterUiState)object0).getThumbnail)) {
            return false;
        }
        if(!A.areEqual(this.updatePreviewBounds, ((FilterUiState)object0).updatePreviewBounds)) {
            return false;
        }
        if(!A.areEqual(this.onClickFeatureMenu, ((FilterUiState)object0).onClickFeatureMenu)) {
            return false;
        }
        if(!A.areEqual(this.onClickFilter, ((FilterUiState)object0).onClickFilter)) {
            return false;
        }
        if(!A.areEqual(this.changeFilterIntensity, ((FilterUiState)object0).changeFilterIntensity)) {
            return false;
        }
        if(!A.areEqual(this.onClickEffectMenu, ((FilterUiState)object0).onClickEffectMenu)) {
            return false;
        }
        if(!A.areEqual(this.onClickReset, ((FilterUiState)object0).onClickReset)) {
            return false;
        }
        return A.areEqual(this.changeEffectValue, ((FilterUiState)object0).changeEffectValue) ? A.areEqual(this.onClickCancel, ((FilterUiState)object0).onClickCancel) : false;
    }

    public final l getChangeEffectValue() {
        return this.changeEffectValue;
    }

    public final l getChangeFilterIntensity() {
        return this.changeFilterIntensity;
    }

    public final boolean getChanged() {
        return this.changed;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public O.l getContentBounds() {
        return this.contentBounds;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final EffectMenu getEffectMenu() {
        return this.effectMenu;
    }

    public final float getEffectValue() {
        Effect effect0 = this.effect;
        switch(WhenMappings.$EnumSwitchMapping$0[this.effectMenu.ordinal()]) {
            case 1: {
                return ((Number)this.effectMenu.getRange().getEndInclusive()).floatValue() * effect0.getBrightness();
            }
            case 2: {
                return ((Number)this.effectMenu.getRange().getEndInclusive()).floatValue() * effect0.getContrast();
            }
            case 3: {
                return ((Number)this.effectMenu.getRange().getEndInclusive()).floatValue() * effect0.getSaturation();
            }
            case 4: {
                return ((Number)this.effectMenu.getRange().getEndInclusive()).floatValue() * effect0.getTemperature();
            }
            case 5: {
                return ((Number)this.effectMenu.getRange().getEndInclusive()).floatValue() * effect0.getVignette();
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final FeatureMenu getFeatureMenu() {
        return this.featureMenu;
    }

    public final Filter getFilter() {
        return this.filter;
    }

    public final float getFilterIntensity() {
        return this.filterIntensity;
    }

    public final Map getFilterIntensityMap() {
        return this.filterIntensityMap;
    }

    public final List getFilterList() {
        return this.filterList;
    }

    public final r getGetThumbnail() {
        return this.getThumbnail;
    }

    public final a getOnClickCancel() {
        return this.onClickCancel;
    }

    public final l getOnClickEffectMenu() {
        return this.onClickEffectMenu;
    }

    public final l getOnClickFeatureMenu() {
        return this.onClickFeatureMenu;
    }

    public final l getOnClickFilter() {
        return this.onClickFilter;
    }

    public final a getOnClickReset() {
        return this.onClickReset;
    }

    @Override  // com.kakao.kandinsky.preview.PreviewUiState
    public KDPhoto getPhoto() {
        return this.photo;
    }

    public final l getUpdatePreviewBounds() {
        return this.updatePreviewBounds;
    }

    @Override
    public int hashCode() {
        return this.onClickCancel.hashCode() + e.b(e.c(this.onClickReset, e.b(e.b(e.b(e.b(e.b((this.getThumbnail.hashCode() + (this.effectMenu.hashCode() + (this.featureMenu.hashCode() + (this.filterIntensityMap.hashCode() + j0.i(this.filterList, j0.f((this.contentBounds.hashCode() + (this.savedPhoto.hashCode() + this.photo.hashCode() * 0x1F) * 0x1F) * 0x1F, 0x1F, this.isSingleImage), 0x1F)) * 0x1F) * 0x1F) * 0x1F) * 0x1F, 0x1F, this.updatePreviewBounds), 0x1F, this.onClickFeatureMenu), 0x1F, this.onClickFilter), 0x1F, this.changeFilterIntensity), 0x1F, this.onClickEffectMenu), 0x1F), 0x1F, this.changeEffectValue);
    }

    public final boolean isSingleImage() {
        return this.isSingleImage;
    }

    @Override
    public String toString() {
        return "FilterUiState(photo=" + this.photo + ", savedPhoto=" + this.savedPhoto + ", contentBounds=" + this.contentBounds + ", isSingleImage=" + this.isSingleImage + ", filterList=" + this.filterList + ", filterIntensityMap=" + this.filterIntensityMap + ", featureMenu=" + this.featureMenu + ", effectMenu=" + this.effectMenu + ", getThumbnail=" + this.getThumbnail + ", updatePreviewBounds=" + this.updatePreviewBounds + ", onClickFeatureMenu=" + this.onClickFeatureMenu + ", onClickFilter=" + this.onClickFilter + ", changeFilterIntensity=" + this.changeFilterIntensity + ", onClickEffectMenu=" + this.onClickEffectMenu + ", onClickReset=" + this.onClickReset + ", changeEffectValue=" + this.changeEffectValue + ", onClickCancel=" + this.onClickCancel + ")";
    }
}

