package com.kakao.keditor.toolbar;

import Bb.h;
import Bd.e;
import U7.a;
import U7.l;
import U7.p;
import U7.v;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation.Bounds;
import android.view.WindowInsetsAnimation.Callback;
import android.view.WindowInsetsAnimation;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.core.view.ViewGroupKt;
import androidx.databinding.W;
import androidx.databinding.i;
import androidx.lifecycle.F;
import androidx.lifecycle.G;
import androidx.lifecycle.L0;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.N0;
import androidx.lifecycle.P0;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.kakao.common.view.SoftInputInfo;
import com.kakao.common.view.SoftInputKt;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.R.layout;
import com.kakao.keditor.R.string;
import com.kakao.keditor.R.styleable;
import com.kakao.keditor.databinding.KeToolbarLayoutBinding;
import com.kakao.keditor.plugin.attrs.Alignment.Left;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.itemspec.ItemSpecs;
import com.kakao.keditor.plugin.itemspec.RootItemSpec;
import com.kakao.keditor.plugin.pluginspec.PluginSpec;
import com.kakao.keditor.plugin.pluginspec.PluginSpecs;
import com.kakao.keditor.standard.ViewStandardKt;
import com.kakao.keditor.toolbar.category.OverlayCategory.MorePlugin;
import com.kakao.keditor.toolbar.category.OverlayCategory;
import com.kakao.keditor.toolbar.category.ToolbarCategory.Idle;
import com.kakao.keditor.toolbar.category.ToolbarCategory.Text;
import com.kakao.keditor.toolbar.category.ToolbarCategory;
import com.kakao.keditor.toolbar.toolbaroverlay.ExtraCandidateItem;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlay;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenu;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuCandidatesKt;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuClickedListener;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuItem;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.PluginSpecRequest.ApplyOverlayCategory;
import com.kakao.keditor.util.eventbus.ToolbarRequest.FocusCategory;
import com.kakao.keditor.util.eventbus.ToolbarRequest.FocusChanged;
import com.kakao.keditor.util.eventbus.ToolbarRequest.HideSoftInputOverlay;
import com.kakao.keditor.util.eventbus.ToolbarRequest.InitToolbar;
import com.kakao.keditor.util.eventbus.ToolbarRequest.OnToolbarExtraClicked;
import com.kakao.keditor.util.eventbus.ToolbarRequest.ShowSoftInputOverlay;
import com.kakao.keditor.util.eventbus.ToolbarRequest;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000\u00AF\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001v\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u00A2\u0006\u0004\b\u0004\u0010\u0005B\u001B\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001A\u00020\t\u00A2\u0006\u0004\b\u0004\u0010\u000BB+\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001A\u00020\t\u0012\u0006\u0010\f\u001A\u00020\t\u00A2\u0006\u0004\b\u0004\u0010\rJ\u0019\u0010\u0011\u001A\u00020\u00102\b\u0010\u000F\u001A\u0004\u0018\u00010\u000EH\u0014\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001A\u00020\u00102\u0006\u0010\u0014\u001A\u00020\u0013\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u001F\u0010\u001D\u001A\u00020\u00102\u0006\u0010\u0018\u001A\u00020\u00172\u0006\u0010\u001A\u001A\u00020\u0019H\u0000\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u001F\u0010\u001F\u001A\u00020\u00102\u0006\u0010\u0018\u001A\u00020\u00172\u0006\u0010\u001A\u001A\u00020\u0019H\u0000\u00A2\u0006\u0004\b\u001E\u0010\u001CJ\u0019\u0010$\u001A\u00020\u00102\b\b\u0002\u0010!\u001A\u00020 H\u0000\u00A2\u0006\u0004\b\"\u0010#J\u000F\u0010\'\u001A\u00020\u0010H\u0000\u00A2\u0006\u0004\b%\u0010&J\r\u0010(\u001A\u00020 \u00A2\u0006\u0004\b(\u0010)J\u0017\u0010.\u001A\u00020\u00102\u0006\u0010+\u001A\u00020*H\u0000\u00A2\u0006\u0004\b,\u0010-J\u000F\u00100\u001A\u00020\u0010H\u0000\u00A2\u0006\u0004\b/\u0010&J\u000F\u00101\u001A\u00020\u0010H\u0014\u00A2\u0006\u0004\b1\u0010&J\u000F\u00103\u001A\u00020\u0010H\u0000\u00A2\u0006\u0004\b2\u0010&J%\u00107\u001A\u00020\u00102\u0016\u00107\u001A\u0012\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001004j\u0002`6\u00A2\u0006\u0004\b7\u00108JK\u0010A\u001A\u00020\u00102\u0006\u0010:\u001A\u0002092\b\b\u0001\u0010;\u001A\u00020\t2\b\b\u0001\u0010<\u001A\u00020\t2\b\b\u0001\u0010=\u001A\u00020\t2\b\b\u0001\u0010>\u001A\u00020\t2\f\u0010@\u001A\b\u0012\u0004\u0012\u00020\u00100?\u00A2\u0006\u0004\bA\u0010BJ\u0019\u0010C\u001A\u00020\u00102\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006H\u0002\u00A2\u0006\u0004\bC\u0010DJ\u000F\u0010E\u001A\u00020\u0010H\u0002\u00A2\u0006\u0004\bE\u0010&J\u000F\u0010F\u001A\u00020\u0010H\u0002\u00A2\u0006\u0004\bF\u0010&J\u0019\u0010H\u001A\u00020\u00102\b\b\u0002\u0010G\u001A\u00020 H\u0002\u00A2\u0006\u0004\bH\u0010#J\u000F\u0010I\u001A\u00020\u0010H\u0002\u00A2\u0006\u0004\bI\u0010&J\u000F\u0010J\u001A\u00020\u0010H\u0003\u00A2\u0006\u0004\bJ\u0010&J\u000F\u0010K\u001A\u00020\u0010H\u0003\u00A2\u0006\u0004\bK\u0010&J\u0019\u0010M\u001A\u00020\u00102\b\u0010L\u001A\u0004\u0018\u00010\u0019H\u0002\u00A2\u0006\u0004\bM\u0010NR$\u0010\u0014\u001A\u0004\u0018\u00010\u00138\u0000@\u0000X\u0080\u000E\u00A2\u0006\u0012\n\u0004\b\u0014\u0010O\u001A\u0004\bP\u0010Q\"\u0004\bR\u0010\u0016R\u0016\u0010S\u001A\u00020\t8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010V\u001A\u00020U8\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\bV\u0010WR\"\u0010Y\u001A\u00020X8\u0000@\u0000X\u0080.\u00A2\u0006\u0012\n\u0004\bY\u0010Z\u001A\u0004\b[\u0010\\\"\u0004\b]\u0010^RN\u0010a\u001A<\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00100_j\u0002``8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010d\u001A\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010f\u001A\u00020*8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010h\u001A\u00020 8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010j\u001A\u00020 8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bj\u0010iR\u0016\u0010k\u001A\u00020\t8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bk\u0010TR\u0016\u0010l\u001A\u00020\t8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bl\u0010TR*\u0010m\u001A\u0016\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u0010\u0018\u000104j\u0004\u0018\u0001`68\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bm\u0010nR\"\u0010p\u001A\u00020o8\u0000@\u0000X\u0080\u000E\u00A2\u0006\u0012\n\u0004\bp\u0010q\u001A\u0004\br\u0010s\"\u0004\bt\u0010uR\u0014\u0010y\u001A\u00020v8CX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bw\u0010xR\u0014\u0010}\u001A\u00020z8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b{\u0010|\u00A8\u0006~"}, d2 = {"Lcom/kakao/keditor/toolbar/KeditorToolbar;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/content/res/Configuration;", "newConfig", "Lkotlin/L;", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lcom/kakao/keditor/KeditorView;", "keditorView", "attachTo", "(Lcom/kakao/keditor/KeditorView;)V", "Landroid/view/View;", "content", "Lcom/kakao/keditor/toolbar/category/OverlayCategory;", "category", "toggleSoftInputOverlay$keditor_release", "(Landroid/view/View;Lcom/kakao/keditor/toolbar/category/OverlayCategory;)V", "toggleSoftInputOverlay", "requestShowSoftInputOverlay$keditor_release", "requestShowSoftInputOverlay", "", "showSoftInput", "requestHideSoftInputOverlay$keditor_release", "(Z)V", "requestHideSoftInputOverlay", "requestHideSoftInputOverlayIfShowing$keditor_release", "()V", "requestHideSoftInputOverlayIfShowing", "onBackPressed", "()Z", "Lcom/kakao/keditor/toolbar/category/ToolbarCategory;", "toolbarCategory", "changeCategory$keditor_release", "(Lcom/kakao/keditor/toolbar/category/ToolbarCategory;)V", "changeCategory", "backCategory$keditor_release", "backCategory", "onDetachedFromWindow", "openTextMenu$keditor_release", "openTextMenu", "Lkotlin/Function1;", "Landroid/widget/ImageView;", "Lcom/kakao/keditor/toolbar/OnExtraButtonClick;", "onExtraClicked", "(LU7/l;)V", "", "name", "id", "imageSrc", "accessibilityDescResId", "textResId", "Lkotlin/Function0;", "action", "addMoreMenu", "(Ljava/lang/String;IIIILU7/a;)V", "readAttributes", "(Landroid/util/AttributeSet;)V", "initViewModel", "registViewRequestController", "hideInput", "onFocusedItemChanged", "initViews", "doOnPrepareSoftInputShown", "doOnPrepareSoftInputHidden", "overlayCategory", "onChangeToolbarOverlayCategory", "(Lcom/kakao/keditor/toolbar/category/OverlayCategory;)V", "Lcom/kakao/keditor/KeditorView;", "getKeditorView$keditor_release", "()Lcom/kakao/keditor/KeditorView;", "setKeditorView$keditor_release", "keditorViewId", "I", "Lcom/kakao/keditor/toolbar/KeditorToolbarViewModel;", "viewModel", "Lcom/kakao/keditor/toolbar/KeditorToolbarViewModel;", "Lcom/kakao/keditor/databinding/KeToolbarLayoutBinding;", "binding", "Lcom/kakao/keditor/databinding/KeToolbarLayoutBinding;", "getBinding$keditor_release", "()Lcom/kakao/keditor/databinding/KeToolbarLayoutBinding;", "setBinding$keditor_release", "(Lcom/kakao/keditor/databinding/KeToolbarLayoutBinding;)V", "Lkotlin/Function8;", "Lcom/kakao/keditor/delegate/FrameChangedListener;", "frameChangedListener", "LU7/v;", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlay;", "softInputOverlay", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlay;", "previousCategory", "Lcom/kakao/keditor/toolbar/category/ToolbarCategory;", "isEnableImageEdit", "Z", "isEnableExtraButton", "extraButtonSrc", "extraButtonContentDescriptionSrc", "onExtraButtonClicked", "LU7/l;", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "sort", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "getSort$keditor_release", "()Lcom/kakao/keditor/plugin/attrs/Alignment;", "setSort$keditor_release", "(Lcom/kakao/keditor/plugin/attrs/Alignment;)V", "com/kakao/keditor/toolbar/KeditorToolbar$windowInsetsAnimationCallback$1", "getWindowInsetsAnimationCallback", "()Lcom/kakao/keditor/toolbar/KeditorToolbar$windowInsetsAnimationCallback$1;", "windowInsetsAnimationCallback", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenu;", "getOverlayMenu", "()Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenu;", "overlayMenu", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class KeditorToolbar extends FrameLayout {
    public KeToolbarLayoutBinding binding;
    private int extraButtonContentDescriptionSrc;
    private int extraButtonSrc;
    private final v frameChangedListener;
    private boolean isEnableExtraButton;
    private boolean isEnableImageEdit;
    private KeditorView keditorView;
    private int keditorViewId;
    private l onExtraButtonClicked;
    private ToolbarCategory previousCategory;
    private ToolbarOverlay softInputOverlay;
    private Alignment sort;
    private KeditorToolbarViewModel viewModel;

    public KeditorToolbar(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
        this.keditorViewId = -1;
        this.frameChangedListener = new v() {
            {
                KeditorToolbar.this = keditorToolbar0;
                super(8);
            }

            @Override  // U7.v
            public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
                this.invoke(((Number)object0).intValue(), ((Number)object1).intValue(), ((Number)object2).intValue(), ((Number)object3).intValue(), ((Number)object4).intValue(), ((Number)object5).intValue(), ((Number)object6).intValue(), ((Number)object7).intValue());
                return L.INSTANCE;
            }

            public final void invoke(int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7) {
                int v8 = v7 >= v3 ? 0 : 1;
                if((v3 >= v7 ? 0 : 1) != v8) {
                    if(v8 == 0) {
                        KeditorToolbar.requestHideSoftInputOverlay$keditor_release$default(KeditorToolbar.this, false, 1, null);
                        return;
                    }
                    KeditorToolbar.this.requestHideSoftInputOverlayIfShowing$keditor_release();
                }
            }
        };
        this.previousCategory = Idle.INSTANCE;
        this.extraButtonSrc = -1;
        this.extraButtonContentDescriptionSrc = -1;
        this.sort = Left.INSTANCE;
    }

    public KeditorToolbar(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0);
        this.keditorViewId = -1;
        this.frameChangedListener = new com.kakao.keditor.toolbar.KeditorToolbar.frameChangedListener.1(this);
        this.previousCategory = Idle.INSTANCE;
        this.extraButtonSrc = -1;
        this.extraButtonContentDescriptionSrc = -1;
        this.sort = Left.INSTANCE;
        this.readAttributes(attributeSet0);
    }

    public KeditorToolbar(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.keditorViewId = -1;
        this.frameChangedListener = new com.kakao.keditor.toolbar.KeditorToolbar.frameChangedListener.1(this);
        this.previousCategory = Idle.INSTANCE;
        this.extraButtonSrc = -1;
        this.extraButtonContentDescriptionSrc = -1;
        this.sort = Left.INSTANCE;
        this.readAttributes(attributeSet0);
    }

    public KeditorToolbar(Context context0, AttributeSet attributeSet0, int v, int v1) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v, v1);
        this.keditorViewId = -1;
        this.frameChangedListener = new com.kakao.keditor.toolbar.KeditorToolbar.frameChangedListener.1(this);
        this.previousCategory = Idle.INSTANCE;
        this.extraButtonSrc = -1;
        this.extraButtonContentDescriptionSrc = -1;
        this.sort = Left.INSTANCE;
        this.readAttributes(attributeSet0);
    }

    public final void addMoreMenu(String s, int v, int v1, int v2, int v3, a a0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(a0, "action");
        ToolbarOverlayMenuCandidatesKt.getExtraCandidates().put(s, new ExtraCandidateItem(new ToolbarOverlayMenuItem(v, v1, v2, v3, null, 16, null), a0));
    }

    public final void attachTo(KeditorView keditorView0) {
        A.checkNotNullParameter(keditorView0, "keditorView");
        if(this.keditorView == null) {
            this.keditorView = keditorView0;
            if(SoftInputInfo.INSTANCE.useInsetListenerMethod()) {
                View view0 = this.getRootView();
                if(view0 != null) {
                    view0.setWindowInsetsAnimationCallback(this.getWindowInsetsAnimationCallback());
                }
            }
            else {
                keditorView0.getSoftInputDetector().setFrameChangeListener(this.frameChangedListener);
            }
            this.softInputOverlay = new ToolbarOverlay(keditorView0.getSoftInputDetector());
            this.initViews();
            return;
        }
        Keditor.INSTANCE.log(this, "Already attached KeditorView");
    }

    public final void backCategory$keditor_release() {
        this.changeCategory$keditor_release(this.previousCategory);
    }

    public final void changeCategory$keditor_release(ToolbarCategory toolbarCategory0) {
        ToolbarCategory toolbarCategory1;
        A.checkNotNullParameter(toolbarCategory0, "toolbarCategory");
        Idle toolbarCategory$Idle0 = Idle.INSTANCE;
        if(A.areEqual(toolbarCategory0, toolbarCategory$Idle0)) {
            toolbarCategory1 = toolbarCategory$Idle0;
        }
        else {
            toolbarCategory1 = this.getBinding$keditor_release().getActiveCategory();
            if(toolbarCategory1 == null) {
                toolbarCategory1 = toolbarCategory$Idle0;
            }
            A.checkNotNull(toolbarCategory1);
        }
        this.previousCategory = toolbarCategory1;
        this.getBinding$keditor_release().setActiveCategory(toolbarCategory0);
        if(A.areEqual(toolbarCategory0, toolbarCategory$Idle0)) {
            KeToolbarLayoutBinding keToolbarLayoutBinding0 = this.getBinding$keditor_release();
            A.checkNotNullExpressionValue(keToolbarLayoutBinding0.keMenuRoot, "keMenuRoot");
            int v = 0;
            for(Object object0: ViewGroupKt.getChildren(keToolbarLayoutBinding0.keMenuRoot)) {
                if(v < 0) {
                    h0.throwIndexOverflow();
                }
                if(v > 0) {
                    ((View)object0).setVisibility(8);
                }
                ++v;
            }
        }
    }

    private final void doOnPrepareSoftInputHidden() {
        if(this.softInputOverlay != null && this.softInputOverlay.isShowing()) {
            this.getBinding$keditor_release().overlay.setVisibility(0);
        }
    }

    private final void doOnPrepareSoftInputShown() {
        if(A.areEqual(this.getBinding$keditor_release().getActiveOverlayCategory(), MorePlugin.INSTANCE)) {
            this.changeCategory$keditor_release(Idle.INSTANCE);
        }
        this.onChangeToolbarOverlayCategory(null);
        ToolbarOverlay toolbarOverlay0 = this.softInputOverlay;
        if(toolbarOverlay0 != null) {
            ToolbarOverlay.dismiss$default(toolbarOverlay0, null, 1, null);
        }
        this.getBinding$keditor_release().overlay.setVisibility(8);
    }

    public final KeToolbarLayoutBinding getBinding$keditor_release() {
        KeToolbarLayoutBinding keToolbarLayoutBinding0 = this.binding;
        if(keToolbarLayoutBinding0 != null) {
            return keToolbarLayoutBinding0;
        }
        A.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final KeditorView getKeditorView$keditor_release() {
        return this.keditorView;
    }

    private final ToolbarOverlayMenu getOverlayMenu() {
        Context context0 = this.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        ToolbarOverlayMenu toolbarOverlayMenu0 = new ToolbarOverlayMenu(context0, null, 0, 0, new ToolbarOverlayMenuClickedListener() {
            {
                KeditorToolbar.this = keditorToolbar0;
                super();
            }

            public void onOverlayMenuClicked(ToolbarOverlayMenuItem toolbarOverlayMenuItem0) {
                A.checkNotNullParameter(toolbarOverlayMenuItem0, "item");
                KeditorView keditorView0 = KeditorToolbar.this.getKeditorView$keditor_release();
                if(keditorView0 != null) {
                    PluginSpecs pluginSpecs0 = keditorView0.getPluginSpecs();
                    if(pluginSpecs0 != null) {
                        List list0 = pluginSpecs0.getPlugins();
                        if(list0 != null) {
                            for(Object object0: list0) {
                                PluginSpec pluginSpec0 = (PluginSpec)object0;
                                ToolbarOverlayMenuItem toolbarOverlayMenuItem1 = pluginSpec0.getToolbarOverlayMenuItem();
                                if(toolbarOverlayMenuItem1 != null && toolbarOverlayMenuItem1.getId() == toolbarOverlayMenuItem0.getId()) {
                                    pluginSpec0.runIconClick();
                                }
                            }
                        }
                    }
                }
                Object object1 = null;
                for(Object object2: ToolbarOverlayMenuCandidatesKt.getExtraCandidates().values()) {
                    if(((ExtraCandidateItem)object2).getMenu().getId() == toolbarOverlayMenuItem0.getId()) {
                        object1 = object2;
                        break;
                    }
                }
                if(((ExtraCandidateItem)object1) != null) {
                    a a0 = ((ExtraCandidateItem)object1).getOnClickAction();
                    if(a0 != null) {
                        a0.invoke();
                    }
                }
                KeditorToolbar.this.requestHideSoftInputOverlayIfShowing$keditor_release();
            }

            @Override  // com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuClickedListener
            public void onOverlayMenuClicked(Object object0) {
                this.onOverlayMenuClicked(((ToolbarOverlayMenuItem)object0));
            }
        }, 14, null);
        ArrayList arrayList0 = new ArrayList();
        KeditorView keditorView0 = this.keditorView;
        if(keditorView0 != null) {
            PluginSpecs pluginSpecs0 = keditorView0.getPluginSpecs();
            if(pluginSpecs0 != null) {
                List list0 = pluginSpecs0.getPlugins();
                if(list0 != null) {
                    for(Object object0: list0) {
                        PluginSpec pluginSpec0 = (PluginSpec)object0;
                        if(pluginSpec0.addToolbarOverlayMenu()) {
                            ToolbarOverlayMenuItem toolbarOverlayMenuItem0 = pluginSpec0.getToolbarOverlayMenuItem();
                            if(toolbarOverlayMenuItem0 != null) {
                                arrayList0.add(toolbarOverlayMenuItem0);
                            }
                        }
                    }
                }
            }
        }
        Iterable iterable0 = ToolbarOverlayMenuCandidatesKt.getExtraCandidates().values();
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object1: iterable0) {
            arrayList1.add(((ExtraCandidateItem)object1).getMenu());
        }
        arrayList0.addAll(arrayList1);
        toolbarOverlayMenu0.setItems(arrayList0);
        return toolbarOverlayMenu0;
    }

    public final Alignment getSort$keditor_release() {
        return this.sort;
    }

    private final com.kakao.keditor.toolbar.KeditorToolbar.windowInsetsAnimationCallback.1 getWindowInsetsAnimationCallback() {
        return new WindowInsetsAnimation.Callback() {
            {
                KeditorToolbar.this = keditorToolbar0;
                super(1);
            }

            public static void a(View view0) {
                com.kakao.keditor.toolbar.KeditorToolbar.windowInsetsAnimationCallback.1.onStart$lambda$2$lambda$1$lambda$0(view0);
            }

            @Override  // android.view.WindowInsetsAnimation$Callback
            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation0) {
                A.checkNotNullParameter(windowInsetsAnimation0, "animation");
                if(windowInsetsAnimation0.getTypeMask() != SoftInputInfo.INSTANCE.getTypeIme()) {
                    return;
                }
                if(!SoftInputKt.imeVisible(KeditorToolbar.this)) {
                    KeditorToolbar.this.doOnPrepareSoftInputShown();
                    return;
                }
                KeditorToolbar.this.doOnPrepareSoftInputHidden();
            }

            @Override  // android.view.WindowInsetsAnimation$Callback
            public WindowInsets onProgress(WindowInsets windowInsets0, List list0) {
                A.checkNotNullParameter(windowInsets0, "insets");
                A.checkNotNullParameter(list0, "runningAnimations");
                return windowInsets0;
            }

            @Override  // android.view.WindowInsetsAnimation$Callback
            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation0, WindowInsetsAnimation.Bounds windowInsetsAnimation$Bounds0) {
                A.checkNotNullParameter(windowInsetsAnimation0, "animation");
                A.checkNotNullParameter(windowInsetsAnimation$Bounds0, "bounds");
                KeditorView keditorView0 = KeditorToolbar.this.getKeditorView$keditor_release();
                if(keditorView0 != null) {
                    KeditorView keditorView1 = KeditorToolbar.this.getKeditorView$keditor_release();
                    View view0 = null;
                    Context context0 = keditorView1 == null ? null : keditorView1.getContext();
                    Activity activity0 = context0 instanceof Activity ? ((Activity)context0) : null;
                    if(activity0 != null) {
                        view0 = activity0.getCurrentFocus();
                    }
                    if(view0 instanceof EditText && ViewStandardKt.isDescendentOf(view0, keditorView0)) {
                        keditorView0.post(new e(29, ((EditText)view0), keditorView0));
                    }
                }
                WindowInsetsAnimation.Bounds windowInsetsAnimation$Bounds1 = super.onStart(windowInsetsAnimation0, windowInsetsAnimation$Bounds0);
                A.checkNotNullExpressionValue(windowInsetsAnimation$Bounds1, "onStart(...)");
                return windowInsetsAnimation$Bounds1;
            }

            private static final void onStart$lambda$2$lambda$1(View view0, KeditorView keditorView0) {
                A.checkNotNullParameter(keditorView0, "$this_run");
                if(!((EditText)view0).bringPointIntoView(((EditText)view0).getSelectionStart())) {
                    keditorView0.postDelayed(new T4.a(view0, 3), 200L);
                }
            }

            private static final void onStart$lambda$2$lambda$1$lambda$0(View view0) {
                ((EditText)view0).bringPointIntoView(((EditText)view0).getSelectionStart());
            }
        };
    }

    private final void initViewModel() {
        Context context0 = this.getContext();
        A.checkNotNull(context0, "null cannot be cast to non-null type androidx.lifecycle.ViewModelStoreOwner");
        KeditorToolbarViewModel keditorToolbarViewModel0 = (KeditorToolbarViewModel)new N0(((P0)context0), new L0()).get(KeditorToolbarViewModel.class);
        this.viewModel = keditorToolbarViewModel0;
        if(keditorToolbarViewModel0 == null) {
            A.throwUninitializedPropertyAccessException("viewModel");
            keditorToolbarViewModel0 = null;
        }
        Context context1 = this.getContext();
        A.checkNotNull(context1, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        keditorToolbarViewModel0.getToolbarCategory().observe(((F)context1), new KeditorToolbar.sam.androidx_lifecycle_Observer.0(com.kakao.keditor.toolbar.KeditorToolbar.initViewModel.1.INSTANCE));

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u00032\u000E\u0010\u0002\u001A\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/kakao/keditor/toolbar/category/ToolbarCategory;", "kotlin.jvm.PlatformType", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/keditor/toolbar/category/ToolbarCategory;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.keditor.toolbar.KeditorToolbar.initViewModel.1 extends Lambda implements l {
            public static final com.kakao.keditor.toolbar.KeditorToolbar.initViewModel.1 INSTANCE;

            static {
                com.kakao.keditor.toolbar.KeditorToolbar.initViewModel.1.INSTANCE = new com.kakao.keditor.toolbar.KeditorToolbar.initViewModel.1();
            }

            public com.kakao.keditor.toolbar.KeditorToolbar.initViewModel.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((ToolbarCategory)object0));
                return L.INSTANCE;
            }

            public final void invoke(ToolbarCategory toolbarCategory0) {
            }
        }

    }

    private final void initViews() {
        PluginSpecs pluginSpecs0 = this.keditorView == null ? null : this.keditorView.getPluginSpecs();
        A.checkNotNull(pluginSpecs0);
        for(Object object0: pluginSpecs0.getPlugins()) {
            View view0 = ((PluginSpec)object0).getContextMenuIcon();
            if(view0 != null) {
                this.getBinding$keditor_release().keMenuContainer.addView(view0);
            }
        }
        KeditorView keditorView0 = this.keditorView;
        if(keditorView0 != null) {
            ItemSpecs itemSpecs0 = keditorView0.getItemSpecs();
            if(itemSpecs0 != null) {
                List list0 = itemSpecs0.getItemSpecList();
                if(list0 != null) {
                    for(Object object1: list0) {
                        View view1 = ((RootItemSpec)object1).getContextMenuLayoutView();
                        view1.setVisibility(8);
                        this.getBinding$keditor_release().keMenuRoot.addView(view1);
                    }
                }
            }
        }
        this.getBinding$keditor_release().setIsEnableExtra(this.isEnableExtraButton);
        this.getBinding$keditor_release().setExtraButtonSrc(this.extraButtonSrc);
        this.getBinding$keditor_release().setExtraButtonContentDescriptionSrc(this.extraButtonContentDescriptionSrc);
    }

    public final boolean onBackPressed() {
        if(this.softInputOverlay != null && this.softInputOverlay.isShowing()) {
            this.requestHideSoftInputOverlay$keditor_release(false);
            this.backCategory$keditor_release();
            return true;
        }
        return false;
    }

    private final void onChangeToolbarOverlayCategory(OverlayCategory overlayCategory0) {
        this.getBinding$keditor_release().setActiveOverlayCategory(overlayCategory0);
        ApplyOverlayCategory pluginSpecRequest$ApplyOverlayCategory0 = new ApplyOverlayCategory(overlayCategory0);
        KeEvent.INSTANCE.postInScope(pluginSpecRequest$ApplyOverlayCategory0);
    }

    @Override  // android.view.View
    public void onConfigurationChanged(Configuration configuration0) {
        super.onConfigurationChanged(configuration0);
        KeEvent.INSTANCE.postInScope(HideSoftInputOverlay.INSTANCE);
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.requestHideSoftInputOverlayIfShowing$keditor_release();
        this.onExtraButtonClicked = null;
    }

    public final void onExtraClicked(l l0) {
        A.checkNotNullParameter(l0, "onExtraClicked");
        this.onExtraButtonClicked = l0;
    }

    private final void onFocusedItemChanged(boolean z) {
        this.requestHideSoftInputOverlayIfShowing$keditor_release();
        if(z) {
            KeditorView keditorView0 = this.keditorView;
            if(keditorView0 != null) {
                keditorView0.requestHideInput();
            }
        }
    }

    public static void onFocusedItemChanged$default(KeditorToolbar keditorToolbar0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        keditorToolbar0.onFocusedItemChanged(z);
    }

    public final void openTextMenu$keditor_release() {
        this.getBinding$keditor_release().setActiveCategory(Text.INSTANCE);
        this.requestHideSoftInputOverlayIfShowing$keditor_release();
    }

    private final void readAttributes(AttributeSet attributeSet0) {
        TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, styleable.KeditorToolbar);
        this.keditorViewId = typedArray0.getResourceId(styleable.KeditorToolbar_ke_keditor_view, -1);
        this.isEnableImageEdit = typedArray0.getBoolean(styleable.KeditorToolbar_ke_image_edit_enable, false);
        this.isEnableExtraButton = typedArray0.getBoolean(styleable.KeditorToolbar_ke_extra_button_enable, false);
        this.extraButtonSrc = typedArray0.getResourceId(styleable.KeditorToolbar_ke_extra_button_src, -1);
        this.extraButtonContentDescriptionSrc = typedArray0.getResourceId(styleable.KeditorToolbar_ke_extra_button_content_description_src, -1);
        W w0 = i.inflate(LayoutInflater.from(this.getContext()), layout.ke_toolbar_layout, this, true);
        A.checkNotNullExpressionValue(w0, "inflate(...)");
        this.setBinding$keditor_release(((KeToolbarLayoutBinding)w0));
        KeToolbarLayoutBinding keToolbarLayoutBinding0 = this.getBinding$keditor_release();
        h h0 = new h(this, 17);
        keToolbarLayoutBinding0.keMenuMore.setOnClickListener(h0);
        this.getBinding$keditor_release().setActiveCategory(Idle.INSTANCE);
        this.initViewModel();
        this.registViewRequestController();
    }

    private static final void readAttributes$lambda$5(KeditorToolbar keditorToolbar0, View view0) {
        A.checkNotNullParameter(keditorToolbar0, "this$0");
        ToolbarCategory toolbarCategory0 = keditorToolbar0.getBinding$keditor_release().getActiveCategory();
        Idle toolbarCategory$Idle0 = Idle.INSTANCE;
        if(A.areEqual(toolbarCategory0, toolbarCategory$Idle0)) {
            Keditor.clickEvent$default(Keditor.INSTANCE, "toolbar", "moremenu", null, 4, null);
            OverlayCategory overlayCategory0 = keditorToolbar0.getBinding$keditor_release().getActiveOverlayCategory();
            MorePlugin overlayCategory$MorePlugin0 = MorePlugin.INSTANCE;
            if(A.areEqual(overlayCategory0, overlayCategory$MorePlugin0)) {
                keditorToolbar0.backCategory$keditor_release();
                keditorToolbar0.requestHideSoftInputOverlayIfShowing$keditor_release();
                return;
            }
            keditorToolbar0.requestShowSoftInputOverlay$keditor_release(keditorToolbar0.getOverlayMenu(), overlayCategory$MorePlugin0);
            return;
        }
        keditorToolbar0.getBinding$keditor_release().setActiveCategory(toolbarCategory$Idle0);
    }

    private final void registViewRequestController() {
        Context context0 = this.getContext();
        F f0 = context0 instanceof F ? ((F)context0) : null;
        if(f0 != null) {
            kotlinx.coroutines.l.launch$default(G.getLifecycleScope(f0), null, null, new p(this, null) {
                final F $owner;
                int label;

                {
                    this.$owner = f0;
                    KeditorToolbar.this = keditorToolbar0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1(this.$owner, KeditorToolbar.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1 keditorToolbar$registViewRequestController$1$1$10 = new p(null) {
                                private Object L$0;
                                int label;

                                {
                                    KeditorToolbar.this = keditorToolbar0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    d d1 = new com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1(KeditorToolbar.this, d0);
                                    d1.L$0 = object0;
                                    return d1;
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            V v0 = (V)this.L$0;
                                            com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1.invokeSuspend..inlined.subscribe.2 keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$20 = new kotlinx.coroutines.flow.h() {
                                                final kotlinx.coroutines.flow.h $this_unsafeTransform$inlined;

                                                {
                                                    this.$this_unsafeTransform$inlined = h0;
                                                    super();
                                                }

                                                @Override  // kotlinx.coroutines.flow.h
                                                public Object collect(kotlinx.coroutines.flow.i i0, d d0) {
                                                    com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1.invokeSuspend..inlined.subscribe.2.2 keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$2$20 = new kotlinx.coroutines.flow.i() {
                                                        final kotlinx.coroutines.flow.i $this_unsafeFlow;

                                                        {
                                                            this.$this_unsafeFlow = i0;
                                                            super();
                                                        }

                                                        @Override  // kotlinx.coroutines.flow.i
                                                        public final Object emit(Object object0, d d0) {
                                                            com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1.invokeSuspend..inlined.subscribe.2.2.1 keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$2$2$10;
                                                            if(d0 instanceof com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1.invokeSuspend..inlined.subscribe.2.2.1) {
                                                                keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$2$2$10 = (com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1.invokeSuspend..inlined.subscribe.2.2.1)d0;
                                                                int v = keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$2$2$10.label;
                                                                if((v & 0x80000000) == 0) {
                                                                    keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$2$2$10 = new ContinuationImpl(d0) {
                                                                        Object L$0;
                                                                        int label;
                                                                        Object result;

                                                                        {
                                                                            com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1.invokeSuspend..inlined.subscribe.2.2.this = keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$2$20;
                                                                            super(d0);
                                                                        }

                                                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                        public final Object invokeSuspend(Object object0) {
                                                                            this.result = object0;
                                                                            this.label |= 0x80000000;
                                                                            return com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1.invokeSuspend..inlined.subscribe.2.2.this.emit(null, this);
                                                                        }
                                                                    };
                                                                }
                                                                else {
                                                                    keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$2$2$10.label = v ^ 0x80000000;
                                                                }
                                                            }
                                                            else {
                                                                keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$2$2$10 = new ContinuationImpl(d0) {
                                                                    Object L$0;
                                                                    int label;
                                                                    Object result;

                                                                    {
                                                                        com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1.invokeSuspend..inlined.subscribe.2.2.this = keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$2$20;
                                                                        super(d0);
                                                                    }

                                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                    public final Object invokeSuspend(Object object0) {
                                                                        this.result = object0;
                                                                        this.label |= 0x80000000;
                                                                        return com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1.invokeSuspend..inlined.subscribe.2.2.this.emit(null, this);
                                                                    }
                                                                };
                                                            }
                                                            Object object1 = keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$2$2$10.result;
                                                            Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                            switch(keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$2$2$10.label) {
                                                                case 0: {
                                                                    r.throwOnFailure(object1);
                                                                    kotlinx.coroutines.flow.i i0 = this.$this_unsafeFlow;
                                                                    if(object0 == null) {
                                                                        throw new NullPointerException("null cannot be cast to non-null type com.kakao.keditor.util.eventbus.ToolbarRequest");
                                                                    }
                                                                    keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$2$2$10.label = 1;
                                                                    return i0.emit(((ToolbarRequest)object0), keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$2$2$10) == object2 ? object2 : L.INSTANCE;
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
                                                    Object object0 = this.$this_unsafeTransform$inlined.collect(keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$2$20, d0);
                                                    return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
                                                }
                                            };
                                            com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1.1 keditorToolbar$registViewRequestController$1$1$1$10 = new kotlinx.coroutines.flow.i(KeditorToolbar.this) {
                                                final V $$this$repeatOnLifecycle;

                                                {
                                                    this.$$this$repeatOnLifecycle = v0;
                                                    KeditorToolbar.this = keditorToolbar0;
                                                    super();
                                                }

                                                public final Object emit(ToolbarRequest toolbarRequest0, d d0) {
                                                    Keditor.INSTANCE.log(this.$$this$repeatOnLifecycle, "ToolbarRequest : " + toolbarRequest0);
                                                    if(!(toolbarRequest0 instanceof InitToolbar)) {
                                                        if(toolbarRequest0 instanceof FocusCategory) {
                                                            ToolbarCategory toolbarCategory0 = ((FocusCategory)toolbarRequest0).getCategory();
                                                            KeditorToolbar.this.changeCategory$keditor_release(toolbarCategory0);
                                                            return L.INSTANCE;
                                                        }
                                                        if(toolbarRequest0 instanceof FocusChanged) {
                                                            boolean z = ((FocusChanged)toolbarRequest0).getHideInput();
                                                            KeditorToolbar.this.onFocusedItemChanged(z);
                                                            return L.INSTANCE;
                                                        }
                                                        if(toolbarRequest0 instanceof ShowSoftInputOverlay) {
                                                            if(((ShowSoftInputOverlay)toolbarRequest0).getNeedToggle()) {
                                                                View view0 = ((ShowSoftInputOverlay)toolbarRequest0).getOverlay();
                                                                OverlayCategory overlayCategory0 = ((ShowSoftInputOverlay)toolbarRequest0).getOverlayCategory();
                                                                KeditorToolbar.this.toggleSoftInputOverlay$keditor_release(view0, overlayCategory0);
                                                                return L.INSTANCE;
                                                            }
                                                            View view1 = ((ShowSoftInputOverlay)toolbarRequest0).getOverlay();
                                                            OverlayCategory overlayCategory1 = ((ShowSoftInputOverlay)toolbarRequest0).getOverlayCategory();
                                                            KeditorToolbar.this.requestShowSoftInputOverlay$keditor_release(view1, overlayCategory1);
                                                            return L.INSTANCE;
                                                        }
                                                        if(toolbarRequest0 instanceof HideSoftInputOverlay) {
                                                            KeditorToolbar.this.requestHideSoftInputOverlayIfShowing$keditor_release();
                                                            return L.INSTANCE;
                                                        }
                                                        if(toolbarRequest0 instanceof OnToolbarExtraClicked) {
                                                            l l0 = KeditorToolbar.this.onExtraButtonClicked;
                                                            if(l0 != null) {
                                                                KeToolbarLayoutBinding keToolbarLayoutBinding0 = KeditorToolbar.this.getBinding$keditor_release();
                                                                A.checkNotNullExpressionValue(keToolbarLayoutBinding0.keBtnExtra, "keBtnExtra");
                                                                l0.invoke(keToolbarLayoutBinding0.keBtnExtra);
                                                            }
                                                        }
                                                    }
                                                    else if(KeditorToolbar.this.keditorViewId != -1 && KeditorToolbar.this.getContext() instanceof Activity) {
                                                        Context context0 = KeditorToolbar.this.getContext();
                                                        A.checkNotNull(context0, "null cannot be cast to non-null type android.app.Activity");
                                                        KeditorView keditorView0 = (KeditorView)((Activity)context0).findViewById(KeditorToolbar.this.keditorViewId);
                                                        if(keditorView0 != null) {
                                                            KeditorToolbar.this.attachTo(keditorView0);
                                                            return L.INSTANCE;
                                                        }
                                                    }
                                                    return L.INSTANCE;
                                                }

                                                @Override  // kotlinx.coroutines.flow.i
                                                public Object emit(Object object0, d d0) {
                                                    return this.emit(((ToolbarRequest)object0), d0);
                                                }
                                            };
                                            this.label = 1;
                                            return keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$20.collect(keditorToolbar$registViewRequestController$1$1$1$10, this) == object1 ? object1 : L.INSTANCE;
                                        }
                                        case 1: {
                                            r.throwOnFailure(object0);
                                            return L.INSTANCE;
                                        }
                                        default: {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                    }

                                    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001A\u00020\u00042\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/h;", "Lkotlinx/coroutines/flow/i;", "collector", "Lkotlin/L;", "collect", "(Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/d;)Ljava/lang/Object;", "com/kakao/keditor/util/eventbus/KeEvent$subscribe$$inlined$filter$1", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
                                    public final class com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1.invokeSuspend..inlined.subscribe.1 implements kotlinx.coroutines.flow.h {
                                        final kotlinx.coroutines.flow.h $this_unsafeTransform$inlined;

                                        public com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1.invokeSuspend..inlined.subscribe.1(kotlinx.coroutines.flow.h h0) {
                                            this.$this_unsafeTransform$inlined = h0;
                                            super();
                                        }

                                        @Override  // kotlinx.coroutines.flow.h
                                        public Object collect(kotlinx.coroutines.flow.i i0, d d0) {
                                            com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1.invokeSuspend..inlined.subscribe.1.2 keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$1$20 = new kotlinx.coroutines.flow.i() {
                                                final kotlinx.coroutines.flow.i $this_unsafeFlow;

                                                {
                                                    this.$this_unsafeFlow = i0;
                                                    super();
                                                }

                                                @Override  // kotlinx.coroutines.flow.i
                                                public final Object emit(Object object0, d d0) {
                                                    com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1.invokeSuspend..inlined.subscribe.1.2.1 keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$1$2$10;
                                                    if(d0 instanceof com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1.invokeSuspend..inlined.subscribe.1.2.1) {
                                                        keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$1$2$10 = (com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1.invokeSuspend..inlined.subscribe.1.2.1)d0;
                                                        int v = keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$1$2$10.label;
                                                        if((v & 0x80000000) == 0) {
                                                            keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$1$2$10 = new ContinuationImpl(d0) {
                                                                Object L$0;
                                                                Object L$1;
                                                                int label;
                                                                Object result;

                                                                {
                                                                    com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1.invokeSuspend..inlined.subscribe.1.2.this = keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$1$20;
                                                                    super(d0);
                                                                }

                                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                public final Object invokeSuspend(Object object0) {
                                                                    this.result = object0;
                                                                    this.label |= 0x80000000;
                                                                    return com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1.invokeSuspend..inlined.subscribe.1.2.this.emit(null, this);
                                                                }
                                                            };
                                                        }
                                                        else {
                                                            keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$1$2$10.label = v ^ 0x80000000;
                                                        }
                                                    }
                                                    else {
                                                        keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$1$2$10 = new ContinuationImpl(d0) {
                                                            Object L$0;
                                                            Object L$1;
                                                            int label;
                                                            Object result;

                                                            {
                                                                com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1.invokeSuspend..inlined.subscribe.1.2.this = keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$1$20;
                                                                super(d0);
                                                            }

                                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                            public final Object invokeSuspend(Object object0) {
                                                                this.result = object0;
                                                                this.label |= 0x80000000;
                                                                return com.kakao.keditor.toolbar.KeditorToolbar.registViewRequestController.1.1.1.invokeSuspend..inlined.subscribe.1.2.this.emit(null, this);
                                                            }
                                                        };
                                                    }
                                                    Object object1 = keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$1$2$10.result;
                                                    Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                    switch(keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$1$2$10.label) {
                                                        case 0: {
                                                            r.throwOnFailure(object1);
                                                            kotlinx.coroutines.flow.i i0 = this.$this_unsafeFlow;
                                                            if(object0 instanceof ToolbarRequest) {
                                                                keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$1$2$10.label = 1;
                                                                if(i0.emit(object0, keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$1$2$10) == object2) {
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
                                            Object object0 = this.$this_unsafeTransform$inlined.collect(keditorToolbar$registViewRequestController$1$1$1$invokeSuspend$$inlined$subscribe$1$20, d0);
                                            return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
                                        }
                                    }

                                }
                            };
                            this.label = 1;
                            return RepeatOnLifecycleKt.repeatOnLifecycle(this.$owner, Lifecycle.State.STARTED, keditorToolbar$registViewRequestController$1$1$10, this) == object1 ? object1 : L.INSTANCE;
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
    }

    public final void requestHideSoftInputOverlay$keditor_release(boolean z) {
        if(this.softInputOverlay != null && this.softInputOverlay.isShowing()) {
            this.announceForAccessibility(this.getResources().getString(string.cd_alert_list_closed));
        }
        boolean z1 = false;
        if(SoftInputInfo.INSTANCE.useInsetListenerMethod()) {
            if(z) {
                Context context0 = this.getContext();
                A.checkNotNullExpressionValue(context0, "getContext(...)");
                z1 = SoftInputKt.showSoftInput$default(context0, false, 1, null);
            }
            if(!z1) {
                this.doOnPrepareSoftInputShown();
            }
        }
        else {
            ToolbarOverlay toolbarOverlay0 = this.softInputOverlay;
            if(toolbarOverlay0 != null) {
                ToolbarOverlay.dismiss$default(toolbarOverlay0, null, 1, null);
            }
            if(A.areEqual(this.getBinding$keditor_release().getActiveOverlayCategory(), MorePlugin.INSTANCE)) {
                this.changeCategory$keditor_release(Idle.INSTANCE);
            }
            this.onChangeToolbarOverlayCategory(null);
        }
    }

    public static void requestHideSoftInputOverlay$keditor_release$default(KeditorToolbar keditorToolbar0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        keditorToolbar0.requestHideSoftInputOverlay$keditor_release(z);
    }

    public final void requestHideSoftInputOverlayIfShowing$keditor_release() {
        if(this.softInputOverlay != null && this.softInputOverlay.isShowing()) {
            KeditorToolbar.requestHideSoftInputOverlay$keditor_release$default(this, false, 1, null);
        }
    }

    public final void requestShowSoftInputOverlay$keditor_release(View view0, OverlayCategory overlayCategory0) {
        A.checkNotNullParameter(view0, "content");
        A.checkNotNullParameter(overlayCategory0, "category");
        this.onChangeToolbarOverlayCategory(overlayCategory0);
        ToolbarOverlay toolbarOverlay0 = this.softInputOverlay;
        if(toolbarOverlay0 != null) {
            KeToolbarLayoutBinding keToolbarLayoutBinding0 = this.getBinding$keditor_release();
            A.checkNotNullExpressionValue(keToolbarLayoutBinding0.overlay, "overlay");
            toolbarOverlay0.show(this, keToolbarLayoutBinding0.overlay, view0);
        }
        this.announceForAccessibility(this.getResources().getString(string.cd_alert_list_opened));
        if(SoftInputInfo.INSTANCE.useInsetListenerMethod()) {
            Context context0 = this.getContext();
            A.checkNotNullExpressionValue(context0, "getContext(...)");
            if(!SoftInputKt.hideSoftInput(context0)) {
                this.doOnPrepareSoftInputHidden();
            }
        }
    }

    public final void setBinding$keditor_release(KeToolbarLayoutBinding keToolbarLayoutBinding0) {
        A.checkNotNullParameter(keToolbarLayoutBinding0, "<set-?>");
        this.binding = keToolbarLayoutBinding0;
    }

    public final void setKeditorView$keditor_release(KeditorView keditorView0) {
        this.keditorView = keditorView0;
    }

    public final void setSort$keditor_release(Alignment alignment0) {
        A.checkNotNullParameter(alignment0, "<set-?>");
        this.sort = alignment0;
    }

    public final void toggleSoftInputOverlay$keditor_release(View view0, OverlayCategory overlayCategory0) {
        A.checkNotNullParameter(view0, "content");
        A.checkNotNullParameter(overlayCategory0, "category");
        if(A.areEqual(this.getBinding$keditor_release().getActiveOverlayCategory(), overlayCategory0)) {
            this.requestHideSoftInputOverlayIfShowing$keditor_release();
            return;
        }
        this.requestShowSoftInputOverlay$keditor_release(view0, overlayCategory0);
    }
}

