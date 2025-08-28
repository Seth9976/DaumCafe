package com.kakao.keditor.toolbar.toolbaroverlay;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.databinding.W;
import androidx.databinding.i;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.keditor.R.drawable;
import com.kakao.keditor.R.layout;
import com.kakao.keditor.databinding.KeToolbarOverlayBinding;
import com.kakao.keditor.plugin.itemspec.paragraph.overlay.HorizontalDividerItemDecoration;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u001FBm\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001A\u00020\u0007\u0012\b\b\u0002\u0010\t\u001A\u00020\u0007\u0012\b\b\u0002\u0010\u000B\u001A\u00020\n\u0012\f\u0010\r\u001A\b\u0012\u0004\u0012\u00028\u00000\f\u0012\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0010\u001A\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001A\u00020\u00142\u0006\u0010\u0013\u001A\u00028\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001B\u0010\u0019\u001A\u00020\u00142\f\u0010\u0018\u001A\b\u0012\u0004\u0012\u00028\u00000\u0017¢\u0006\u0004\b\u0019\u0010\u001AR\u001A\u0010\r\u001A\b\u0012\u0004\u0012\u00028\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001BR\u0014\u0010\u001D\u001A\u00020\u001C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001D\u0010\u001E¨\u0006 "}, d2 = {"Lcom/kakao/keditor/toolbar/toolbaroverlay/OverlayMenuItem;", "T", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "spanCount", "Lcom/kakao/keditor/toolbar/toolbaroverlay/OverlayMenuItem$BackgroundStyle;", "backgroundType", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuAdapter;", "adapter", "paddingHorizontal", "paddingTop", "paddingBottom", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;IILcom/kakao/keditor/toolbar/toolbaroverlay/OverlayMenuItem$BackgroundStyle;Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuAdapter;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "item", "Lkotlin/L;", "add", "(Ljava/lang/Object;)V", "", "items", "setItems", "(Ljava/util/List;)V", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuAdapter;", "Lcom/kakao/keditor/databinding/KeToolbarOverlayBinding;", "binding", "Lcom/kakao/keditor/databinding/KeToolbarOverlayBinding;", "BackgroundStyle", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public class OverlayMenuItem extends FrameLayout {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/keditor/toolbar/toolbaroverlay/OverlayMenuItem$BackgroundStyle;", "", "(Ljava/lang/String;I)V", "ShadowTop", "SecondaryColorLineTop", "PrimaryColorLineTop", "LineMiddle", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class BackgroundStyle extends Enum {
        private static final a $ENTRIES;
        private static final BackgroundStyle[] $VALUES;
        public static final enum BackgroundStyle LineMiddle;
        public static final enum BackgroundStyle PrimaryColorLineTop;
        public static final enum BackgroundStyle SecondaryColorLineTop;
        public static final enum BackgroundStyle ShadowTop;

        private static final BackgroundStyle[] $values() [...] // Inlined contents

        static {
            BackgroundStyle.ShadowTop = new BackgroundStyle("ShadowTop", 0);
            BackgroundStyle.SecondaryColorLineTop = new BackgroundStyle("SecondaryColorLineTop", 1);
            BackgroundStyle.PrimaryColorLineTop = new BackgroundStyle("PrimaryColorLineTop", 2);
            BackgroundStyle.LineMiddle = new BackgroundStyle("LineMiddle", 3);
            BackgroundStyle[] arr_overlayMenuItem$BackgroundStyle = {BackgroundStyle.ShadowTop, BackgroundStyle.SecondaryColorLineTop, BackgroundStyle.PrimaryColorLineTop, BackgroundStyle.LineMiddle};
            BackgroundStyle.$VALUES = arr_overlayMenuItem$BackgroundStyle;
            A.checkNotNullParameter(arr_overlayMenuItem$BackgroundStyle, "entries");
            BackgroundStyle.$ENTRIES = new EnumEntriesList(arr_overlayMenuItem$BackgroundStyle);
        }

        private BackgroundStyle(String s, int v) {
            super(s, v);
        }

        public static a getEntries() {
            return BackgroundStyle.$ENTRIES;
        }

        public static BackgroundStyle valueOf(String s) {
            return (BackgroundStyle)Enum.valueOf(BackgroundStyle.class, s);
        }

        public static BackgroundStyle[] values() {
            return (BackgroundStyle[])BackgroundStyle.$VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[BackgroundStyle.values().length];
            try {
                arr_v[BackgroundStyle.ShadowTop.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[BackgroundStyle.SecondaryColorLineTop.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[BackgroundStyle.PrimaryColorLineTop.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[BackgroundStyle.LineMiddle.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    private final ToolbarOverlayMenuAdapter adapter;
    private final KeToolbarOverlayBinding binding;

    public OverlayMenuItem(Context context0, AttributeSet attributeSet0, int v, int v1, BackgroundStyle overlayMenuItem$BackgroundStyle0, ToolbarOverlayMenuAdapter toolbarOverlayMenuAdapter0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(overlayMenuItem$BackgroundStyle0, "backgroundType");
        A.checkNotNullParameter(toolbarOverlayMenuAdapter0, "adapter");
        this(context0, attributeSet0, v, v1, overlayMenuItem$BackgroundStyle0, toolbarOverlayMenuAdapter0, null, null, null, 0x1C0, null);
    }

    public OverlayMenuItem(Context context0, AttributeSet attributeSet0, int v, int v1, BackgroundStyle overlayMenuItem$BackgroundStyle0, ToolbarOverlayMenuAdapter toolbarOverlayMenuAdapter0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(overlayMenuItem$BackgroundStyle0, "backgroundType");
        A.checkNotNullParameter(toolbarOverlayMenuAdapter0, "adapter");
        this(context0, attributeSet0, v, v1, overlayMenuItem$BackgroundStyle0, toolbarOverlayMenuAdapter0, integer0, null, null, 0x180, null);
    }

    public OverlayMenuItem(Context context0, AttributeSet attributeSet0, int v, int v1, BackgroundStyle overlayMenuItem$BackgroundStyle0, ToolbarOverlayMenuAdapter toolbarOverlayMenuAdapter0, Integer integer0, Integer integer1) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(overlayMenuItem$BackgroundStyle0, "backgroundType");
        A.checkNotNullParameter(toolbarOverlayMenuAdapter0, "adapter");
        this(context0, attributeSet0, v, v1, overlayMenuItem$BackgroundStyle0, toolbarOverlayMenuAdapter0, integer0, integer1, null, 0x100, null);
    }

    public OverlayMenuItem(Context context0, AttributeSet attributeSet0, int v, int v1, BackgroundStyle overlayMenuItem$BackgroundStyle0, ToolbarOverlayMenuAdapter toolbarOverlayMenuAdapter0, Integer integer0, Integer integer1, Integer integer2) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(overlayMenuItem$BackgroundStyle0, "backgroundType");
        A.checkNotNullParameter(toolbarOverlayMenuAdapter0, "adapter");
        super(context0, attributeSet0, v);
        this.adapter = toolbarOverlayMenuAdapter0;
        W w0 = i.inflate(LayoutInflater.from(context0), layout.ke_toolbar_overlay, this, true);
        A.checkNotNullExpressionValue(w0, "inflate(...)");
        this.binding = (KeToolbarOverlayBinding)w0;
        RecyclerView recyclerView0 = ((KeToolbarOverlayBinding)w0).list;
        recyclerView0.setPadding((integer0 == null ? recyclerView0.getPaddingLeft() : ((int)integer0)), (integer1 == null ? recyclerView0.getPaddingTop() : ((int)integer1)), (integer0 == null ? recyclerView0.getPaddingRight() : ((int)integer0)), (integer2 == null ? recyclerView0.getPaddingBottom() : ((int)integer2)));
        recyclerView0.setLayoutManager(new GridLayoutManager(context0, v1));
        recyclerView0.setAdapter(toolbarOverlayMenuAdapter0);
        switch(WhenMappings.$EnumSwitchMapping$0[overlayMenuItem$BackgroundStyle0.ordinal()]) {
            case 1: {
                Drawable drawable0 = context0.getDrawable(drawable.ke_bg_secondary_top_shadow);
                ((KeToolbarOverlayBinding)w0).flRoot.setBackground(drawable0);
                return;
            }
            case 2: {
                Drawable drawable1 = context0.getDrawable(drawable.ke_bg_secondary_top_line_divider);
                ((KeToolbarOverlayBinding)w0).flRoot.setBackground(drawable1);
                return;
            }
            case 3: {
                Drawable drawable2 = context0.getDrawable(drawable.ke_bg_primary_top_line_divider);
                ((KeToolbarOverlayBinding)w0).flRoot.setBackground(drawable2);
                return;
            }
            case 4: {
                ((KeToolbarOverlayBinding)w0).list.getLayoutParams().height = -1;
                Drawable drawable3 = context0.getDrawable(drawable.ke_bg_secondary_top_line_divider);
                ((KeToolbarOverlayBinding)w0).flRoot.setBackground(drawable3);
                HorizontalDividerItemDecoration horizontalDividerItemDecoration0 = new HorizontalDividerItemDecoration(context0, v1);
                ((KeToolbarOverlayBinding)w0).list.addItemDecoration(horizontalDividerItemDecoration0);
            }
        }
    }

    public OverlayMenuItem(Context context0, AttributeSet attributeSet0, int v, int v1, BackgroundStyle overlayMenuItem$BackgroundStyle0, ToolbarOverlayMenuAdapter toolbarOverlayMenuAdapter0, Integer integer0, Integer integer1, Integer integer2, int v2, s s0) {
        this(context0, ((v2 & 2) == 0 ? attributeSet0 : null), ((v2 & 4) == 0 ? v : 0), ((v2 & 8) == 0 ? v1 : 4), ((v2 & 16) == 0 ? overlayMenuItem$BackgroundStyle0 : BackgroundStyle.ShadowTop), toolbarOverlayMenuAdapter0, ((v2 & 0x40) == 0 ? integer0 : null), ((v2 & 0x80) == 0 ? integer1 : null), ((v2 & 0x100) == 0 ? integer2 : null));
    }

    public OverlayMenuItem(Context context0, AttributeSet attributeSet0, int v, int v1, ToolbarOverlayMenuAdapter toolbarOverlayMenuAdapter0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(toolbarOverlayMenuAdapter0, "adapter");
        this(context0, attributeSet0, v, v1, null, toolbarOverlayMenuAdapter0, null, null, null, 0x1D0, null);
    }

    public OverlayMenuItem(Context context0, AttributeSet attributeSet0, int v, ToolbarOverlayMenuAdapter toolbarOverlayMenuAdapter0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(toolbarOverlayMenuAdapter0, "adapter");
        this(context0, attributeSet0, v, 0, null, toolbarOverlayMenuAdapter0, null, null, null, 472, null);
    }

    public OverlayMenuItem(Context context0, AttributeSet attributeSet0, ToolbarOverlayMenuAdapter toolbarOverlayMenuAdapter0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(toolbarOverlayMenuAdapter0, "adapter");
        this(context0, attributeSet0, 0, 0, null, toolbarOverlayMenuAdapter0, null, null, null, 476, null);
    }

    public OverlayMenuItem(Context context0, ToolbarOverlayMenuAdapter toolbarOverlayMenuAdapter0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(toolbarOverlayMenuAdapter0, "adapter");
        this(context0, null, 0, 0, null, toolbarOverlayMenuAdapter0, null, null, null, 478, null);
    }

    public final void add(Object object0) {
        this.adapter.add(0, new Object[]{object0});
    }

    public final void setItems(List list0) {
        A.checkNotNullParameter(list0, "items");
        this.adapter.setItems(list0);
    }
}

