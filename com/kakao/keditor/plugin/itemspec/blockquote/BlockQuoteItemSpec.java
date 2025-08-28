package com.kakao.keditor.plugin.itemspec.blockquote;

import U7.l;
import android.content.Context;
import android.graphics.Color;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.text.style.CharacterStyle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.W;
import androidx.databinding.i;
import androidx.recyclerview.widget.a1;
import com.google.common.base.z;
import com.kakao.keditor.BR;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.KeditorState;
import com.kakao.keditor.cdm.CDM.Item;
import com.kakao.keditor.plugin.HasItemDecoration;
import com.kakao.keditor.plugin.KeditorItemType;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.R.string;
import com.kakao.keditor.plugin.attrs.Alignment.Left;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.text.CharacterSize;
import com.kakao.keditor.plugin.attrs.text.ColorType;
import com.kakao.keditor.plugin.attrs.text.FontStyle;
import com.kakao.keditor.plugin.attrs.text.ParagraphStyle;
import com.kakao.keditor.plugin.attrs.text.spans.KeBackgroundColorSpan;
import com.kakao.keditor.plugin.attrs.text.spans.KeBoldSpan;
import com.kakao.keditor.plugin.attrs.text.spans.KeForegroundColorSpan;
import com.kakao.keditor.plugin.attrs.text.spans.KeItalicSpan;
import com.kakao.keditor.plugin.attrs.text.spans.KeStrikethroughSpan;
import com.kakao.keditor.plugin.attrs.text.spans.KeTypefaceSpan;
import com.kakao.keditor.plugin.attrs.text.spans.KeURLSpan;
import com.kakao.keditor.plugin.attrs.text.spans.KeUnderlineSpan;
import com.kakao.keditor.plugin.attrs.text.spans.Selection;
import com.kakao.keditor.plugin.attrs.text.spans.SpanUtil;
import com.kakao.keditor.plugin.databinding.KeItemBlockQuoteBinding;
import com.kakao.keditor.plugin.databinding.KeToolbarBlockquoteMenuBinding;
import com.kakao.keditor.plugin.itemspec.ItemValidatorKt;
import com.kakao.keditor.plugin.itemspec.RootItemSpec;
import com.kakao.keditor.plugin.itemspec.grammarcheck.ClearGrammarError;
import com.kakao.keditor.plugin.itemspec.grammarcheck.HighlightGrammarError;
import com.kakao.keditor.plugin.itemspec.grammarcheck.ReplaceText;
import com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener.DefaultImpls;
import com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener;
import com.kakao.keditor.plugin.itemspec.paragraph.CommonTextStyle.Bold;
import com.kakao.keditor.plugin.itemspec.paragraph.CommonTextStyle.Italic;
import com.kakao.keditor.plugin.itemspec.paragraph.CommonTextStyle.Strikethrough;
import com.kakao.keditor.plugin.itemspec.paragraph.CommonTextStyle.Underline;
import com.kakao.keditor.plugin.itemspec.paragraph.GrammarCheckTextItem;
import com.kakao.keditor.plugin.itemspec.paragraph.ParagraphItem;
import com.kakao.keditor.plugin.itemspec.paragraph.ParagraphPluginExtKt;
import com.kakao.keditor.plugin.itemspec.paragraph.TextItem;
import com.kakao.keditor.plugin.itemspec.paragraph.overlay.ColorPickerOverlayMenu;
import com.kakao.keditor.plugin.itemspec.paragraph.overlay.FontStyleOverlayMenu;
import com.kakao.keditor.plugin.itemspec.paragraph.request.SetFont;
import com.kakao.keditor.plugin.itemspec.paragraph.request.SetStyle;
import com.kakao.keditor.plugin.itemspec.paragraph.request.SetTextBackgroundColor;
import com.kakao.keditor.plugin.itemspec.paragraph.request.SetTextColor;
import com.kakao.keditor.plugin.itemspec.paragraph.request.SetTextLink;
import com.kakao.keditor.plugin.itemspec.paragraph.span.SpannableParser;
import com.kakao.keditor.plugin.itemspec.paragraph.span.SpannableToCDM;
import com.kakao.keditor.standard.EditTextStandardKt;
import com.kakao.keditor.standard.IntStandardKt;
import com.kakao.keditor.standard.KeditorStandardKt;
import com.kakao.keditor.toolbar.category.OverlayCategory.MorePlugin;
import com.kakao.keditor.toolbar.category.OverlayCategory.TextBackgroundColor;
import com.kakao.keditor.toolbar.category.OverlayCategory.TextForegroundColor;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuClickedListener;
import com.kakao.keditor.util.eventbus.ItemSpecRequest.TextSelectionChanged;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.ToolbarRequest.HideSoftInputOverlay;
import com.kakao.keditor.util.eventbus.ToolbarRequest.ShowSoftInputOverlay;
import com.kakao.keditor.util.eventbus.ViewRequest.RefreshPosition;
import com.kakao.keditor.util.eventbus.ViewRequest.ReplaceItems;
import com.kakao.keditor.util.eventbus.ViewRequest.ScrollToSpecificTextIndex;
import com.kakao.keditor.util.eventbus.ViewRequest;
import com.kakao.keditor.widget.KeditorEditText.SelectionChangeListener;
import com.kakao.keditor.widget.KeditorEditText;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.collections.f0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.t;

@KeditorItemType(type = "blockquote")
@Metadata(d1 = {"\u0000\u00B0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000E\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u000F\u0010\u0007\u001A\u00020\u0006H\u0016\u00A2\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0011\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\u000B2\u0012\u0010\u0010\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u000F0\rH\u0014\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001A\u00020\u000B2\u0006\u0010\f\u001A\u00020\u0002H\u0014\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u000F\u0010\u0016\u001A\u00020\u0015H\u0016\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u001F\u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u0019\u001A\u00020\u00182\u0006\u0010\u001B\u001A\u00020\u001AH\u0016\u00A2\u0006\u0004\b\u001D\u0010\u001EJ/\u0010%\u001A\u00020$2\u0006\u0010\u001F\u001A\u00020\u001C2\u0006\u0010\f\u001A\u00020\u00062\u0006\u0010!\u001A\u00020 2\u0006\u0010#\u001A\u00020\"H\u0016\u00A2\u0006\u0004\b%\u0010&J\u0017\u0010\'\u001A\u00020$2\u0006\u0010\n\u001A\u00020\tH\u0016\u00A2\u0006\u0004\b\'\u0010(J#\u0010)\u001A\u00020$2\b\u0010\f\u001A\u0004\u0018\u00010\u00062\b\u0010\u001F\u001A\u0004\u0018\u00010\u001CH\u0016\u00A2\u0006\u0004\b)\u0010*J\u000F\u0010,\u001A\u00020+H\u0016\u00A2\u0006\u0004\b,\u0010-J!\u00101\u001A\u00020$2\b\u0010.\u001A\u0004\u0018\u00010\u001C2\u0006\u00100\u001A\u00020/H\u0016\u00A2\u0006\u0004\b1\u00102J\u000F\u00104\u001A\u000203H\u0002\u00A2\u0006\u0004\b4\u00105J\u000F\u00106\u001A\u000203H\u0002\u00A2\u0006\u0004\b6\u00105J\u0017\u00109\u001A\u00020$2\u0006\u00108\u001A\u000207H\u0002\u00A2\u0006\u0004\b9\u0010:J$\u0010>\u001A\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010;\u0018\u0001*\b\u0012\u0004\u0012\u00020=0<H\u0082\b\u00A2\u0006\u0004\b>\u0010?R\"\u0010@\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b@\u0010A\u001A\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010F\u001A\u00020 8\u0006@\u0006X\u0087\u000E\u00A2\u0006\u0012\n\u0004\bF\u0010A\u001A\u0004\bG\u0010C\"\u0004\bH\u0010ER,\u0010K\u001A\u0014\u0012\u0004\u0012\u00020\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000E0J0I8\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\bK\u0010L\u001A\u0004\bM\u0010NR \u0010P\u001A\b\u0012\u0004\u0012\u00020O0J8\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\bP\u0010Q\u001A\u0004\bR\u0010SR\"\u0010T\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bT\u0010A\u001A\u0004\bU\u0010C\"\u0004\bV\u0010ER\u0016\u0010W\u001A\u00020 8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bW\u0010AR\"\u0010X\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bX\u0010A\u001A\u0004\bY\u0010C\"\u0004\bZ\u0010ER\"\u0010[\u001A\u00020\u001C8\u0016@\u0016X\u0096.\u00A2\u0006\u0012\n\u0004\b[\u0010\\\u001A\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010b\u001A\u00020a8\u0006@\u0006X\u0086.\u00A2\u0006\u0012\n\u0004\bb\u0010c\u001A\u0004\bd\u0010e\"\u0004\bf\u0010g\u00A8\u0006h"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/blockquote/BlockQuoteItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/RootItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/blockquote/BlockQuoteItem;", "Lcom/kakao/keditor/plugin/HasItemDecoration;", "<init>", "()V", "Lcom/kakao/keditor/KeditorItem;", "createKeditorItem", "()Lcom/kakao/keditor/KeditorItem;", "Landroid/content/Context;", "context", "Lcom/kakao/keditor/cdm/CDM$Item;", "item", "", "", "", "attr", "toKeditorItem", "(Landroid/content/Context;Lcom/kakao/keditor/cdm/CDM$Item;Ljava/util/Map;)Lcom/kakao/keditor/plugin/itemspec/blockquote/BlockQuoteItem;", "toCdmItem", "(Lcom/kakao/keditor/plugin/itemspec/blockquote/BlockQuoteItem;)Lcom/kakao/keditor/cdm/CDM$Item;", "Landroidx/recyclerview/widget/a1;", "itemDecoration", "()Landroidx/recyclerview/widget/a1;", "Landroid/view/ViewGroup;", "parent", "Landroid/view/LayoutInflater;", "layoutInflater", "Landroid/view/View;", "onViewCreated", "(Landroid/view/ViewGroup;Landroid/view/LayoutInflater;)Landroid/view/View;", "view", "", "position", "Lcom/kakao/keditor/KeditorState;", "editorState", "Lkotlin/L;", "onItemBound", "(Landroid/view/View;Lcom/kakao/keditor/KeditorItem;ILcom/kakao/keditor/KeditorState;)V", "createContextMenu", "(Landroid/content/Context;)V", "bind", "(Lcom/kakao/keditor/KeditorItem;Landroid/view/View;)V", "Landroidx/databinding/W;", "getContextMenuBinding", "()Landroidx/databinding/W;", "itemView", "Lcom/kakao/keditor/util/eventbus/ViewRequest;", "request", "onRenderingRequest", "(Landroid/view/View;Lcom/kakao/keditor/util/eventbus/ViewRequest;)V", "", "fontSizeStyle1", "()F", "fontSizeDefault", "Lcom/kakao/keditor/util/eventbus/ItemSpecRequest$TextSelectionChanged;", "selectionChanged", "menuBindingSelectionChange", "(Lcom/kakao/keditor/util/eventbus/ItemSpecRequest$TextSelectionChanged;)V", "T", "", "Landroid/text/style/CharacterStyle;", "find", "(Ljava/util/List;)Ljava/lang/Object;", "editorId", "I", "getEditorId", "()I", "setEditorId", "(I)V", "placeholderRes", "getPlaceholderRes", "setPlaceholderRes", "", "", "knownEnumValues", "Ljava/util/Map;", "getKnownEnumValues", "()Ljava/util/Map;", "Lcom/kakao/keditor/plugin/itemspec/ItemValidator;", "childValidators", "Ljava/util/Set;", "getChildValidators", "()Ljava/util/Set;", "layout", "getLayout", "setLayout", "policy", "contextMenulayout", "getContextMenulayout", "setContextMenulayout", "contextMenuLayoutView", "Landroid/view/View;", "getContextMenuLayoutView", "()Landroid/view/View;", "setContextMenuLayoutView", "(Landroid/view/View;)V", "Lcom/kakao/keditor/plugin/databinding/KeToolbarBlockquoteMenuBinding;", "menuBinding", "Lcom/kakao/keditor/plugin/databinding/KeToolbarBlockquoteMenuBinding;", "getMenuBinding", "()Lcom/kakao/keditor/plugin/databinding/KeToolbarBlockquoteMenuBinding;", "setMenuBinding", "(Lcom/kakao/keditor/plugin/databinding/KeToolbarBlockquoteMenuBinding;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class BlockQuoteItemSpec extends RootItemSpec implements HasItemDecoration {
    private final Set childValidators;
    public View contextMenuLayoutView;
    private int contextMenulayout;
    private int editorId;
    private final Map knownEnumValues;
    private int layout;
    public KeToolbarBlockquoteMenuBinding menuBinding;
    private int placeholderRes;
    private int policy;

    public BlockQuoteItemSpec() {
        super();
        this.placeholderRes = string.common_input_hint;
        this.knownEnumValues = F0.mapOf(t.to("style", BlockQuoteType.Companion.typeSet()));
        this.childValidators = ItemValidatorKt.getTEXT_ITEMS_VALIDATOR();
        this.layout = layout.ke_item_block_quote;
        this.policy = 2;
        this.contextMenulayout = layout.ke_toolbar_blockquote_menu;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void bind(KeditorItem keditorItem0, View view0) {
        if(keditorItem0 instanceof BlockQuoteItem && view0 != null) {
            W w0 = i.bind(view0);
            A.checkNotNull(w0);
            ((KeItemBlockQuoteBinding)w0).keItemEdit.setSelection(((BlockQuoteItem)keditorItem0).getSelectionStart(), ((BlockQuoteItem)keditorItem0).getSelectionEnd());
            this.getMenuBinding().setBlockquote(((BlockQuoteItem)keditorItem0));
            this.getMenuBinding().setTextMenuListener(new TextMenuClickListener(keditorItem0, ((KeItemBlockQuoteBinding)w0)) {
                final KeditorItem $item;
                final KeItemBlockQuoteBinding $targetView;

                {
                    BlockQuoteItemSpec.this = blockQuoteItemSpec0;
                    this.$item = keditorItem0;
                    this.$targetView = keItemBlockQuoteBinding0;
                    super();
                }

                private final void blockQuoteToParagraphItem(BlockQuoteItem blockQuoteItem0) {
                    int v = BlockQuoteItemSpec.this.indexOf(blockQuoteItem0);
                    ParagraphItem paragraphItem0 = new ParagraphItem(blockQuoteItem0.getText(), true, false, 4, null);
                    paragraphItem0.setSelectionStart(blockQuoteItem0.getText().length());
                    paragraphItem0.setSelectionEnd(paragraphItem0.getSelectionStart());
                    paragraphItem0.setParagraphStyle(ParagraphStyle.ParagraphStyle5);
                    ReplaceItems viewRequest$ReplaceItems0 = new ReplaceItems(v, f0.listOf(paragraphItem0), v, false, 8, null);
                    KeEvent.INSTANCE.postInScope(viewRequest$ReplaceItems0);
                    Keditor.clickEvent$default(Keditor.INSTANCE, "blockquote-toolbar", "remove", null, 4, null);
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onAlignmentClicked(Alignment alignment0) {
                    DefaultImpls.onAlignmentClicked(this, alignment0);
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onBackMenuClicked() {
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onBlockQuoteClicked() {
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onBlockQuoteTypeClicked(String s) {
                    A.checkNotNullParameter(s, "blockQuoteType");
                    BlockQuoteType blockQuoteType0 = BlockQuoteTypeKt.toBlockQuoteType(s);
                    BlockQuoteItem blockQuoteItem0 = BlockQuoteItemSpec.this.getMenuBinding().getBlockquote();
                    if(blockQuoteType0.equals((blockQuoteItem0 == null ? null : blockQuoteItem0.getStyle()))) {
                        this.blockQuoteToParagraphItem(((BlockQuoteItem)this.$item));
                        return;
                    }
                    ((BlockQuoteItem)this.$item).setStyle(blockQuoteType0.name());
                    ((BlockQuoteItem)this.$item).setHasPendingFocus(true);
                    BlockQuoteItemSpec.this.getMenuBinding().setBlockquote(((BlockQuoteItem)this.$item));
                    RefreshPosition viewRequest$RefreshPosition0 = new RefreshPosition(BlockQuoteItemSpec.this.indexOf(this.$item));
                    KeEvent.INSTANCE.postInScope(viewRequest$RefreshPosition0);
                    Keditor.clickEvent$default(Keditor.INSTANCE, "blockquote-toolbar", ((BlockQuoteItem)this.$item).getStyle(), null, 4, null);
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onBoldClicked() {
                    A.checkNotNullExpressionValue(this.$targetView.keItemEdit, "keItemEdit");
                    SetStyle setStyle0 = new SetStyle(Bold.INSTANCE);
                    setStyle0.setFocusedItem(this.$item);
                    ParagraphPluginExtKt.handleCommonTextRenderingRequest(this.$targetView.keItemEdit, setStyle0);
                    Keditor.clickEvent$default(Keditor.INSTANCE, "blockquote-toolbar", "bold", null, 4, null);
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onColorPickerClicked(ColorType colorType0, int v) {
                    TextForegroundColor overlayCategory$TextForegroundColor0 = v == 0 ? TextForegroundColor.INSTANCE : TextBackgroundColor.INSTANCE;
                    if(A.areEqual(BlockQuoteItemSpec.this.getMenuBinding().getActiveOverlayCategory(), overlayCategory$TextForegroundColor0)) {
                        BlockQuoteItemSpec.this.getMenuBinding().setActiveOverlayCategory(null);
                        KeEvent.INSTANCE.postInScope(HideSoftInputOverlay.INSTANCE);
                    }
                    else {
                        Context context0 = BlockQuoteItemSpec.this.getMenuBinding().getRoot().getContext();
                        A.checkNotNullExpressionValue(context0, "getContext(...)");
                        ShowSoftInputOverlay toolbarRequest$ShowSoftInputOverlay0 = new ShowSoftInputOverlay(new ColorPickerOverlayMenu(context0, null, 0, 0, colorType0, new ToolbarOverlayMenuClickedListener(BlockQuoteItemSpec.this, this.$targetView, this.$item) {
                            final KeditorItem $item;
                            final int $target;
                            final KeItemBlockQuoteBinding $targetView;

                            {
                                this.$target = v;
                                BlockQuoteItemSpec.this = blockQuoteItemSpec0;
                                this.$targetView = keItemBlockQuoteBinding0;
                                this.$item = keditorItem0;
                                super();
                            }

                            public void onOverlayMenuClicked(ColorType colorType0) {
                                A.checkNotNullParameter(colorType0, "colorType");
                                int v = Color.parseColor(colorType0.getColorCode());
                                int v1 = this.$target;
                                if(v1 == 0) {
                                    BlockQuoteItemSpec.this.getMenuBinding().setTextColor(colorType0);
                                    A.checkNotNullExpressionValue(this.$targetView.keItemEdit, "keItemEdit");
                                    SetTextColor setTextColor0 = new SetTextColor(v);
                                    setTextColor0.setFocusedItem(this.$item);
                                    ParagraphPluginExtKt.handleCommonTextRenderingRequest(this.$targetView.keItemEdit, setTextColor0);
                                }
                                else if(v1 == 1) {
                                    BlockQuoteItemSpec.this.getMenuBinding().setTextBackgroundColor(colorType0);
                                    A.checkNotNullExpressionValue(this.$targetView.keItemEdit, "keItemEdit");
                                    SetTextBackgroundColor setTextBackgroundColor0 = new SetTextBackgroundColor(v);
                                    setTextBackgroundColor0.setFocusedItem(this.$item);
                                    ParagraphPluginExtKt.handleCommonTextRenderingRequest(this.$targetView.keItemEdit, setTextBackgroundColor0);
                                }
                                KeEvent.INSTANCE.postInScope(HideSoftInputOverlay.INSTANCE);
                                BlockQuoteItemSpec.this.getMenuBinding().setActiveOverlayCategory(null);
                            }

                            @Override  // com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuClickedListener
                            public void onOverlayMenuClicked(Object object0) {
                                this.onOverlayMenuClicked(((ColorType)object0));
                            }
                        }, 14, null), overlayCategory$TextForegroundColor0, false, 4, null);
                        KeEvent.INSTANCE.postInScope(toolbarRequest$ShowSoftInputOverlay0);
                        BlockQuoteItemSpec.this.getMenuBinding().setActiveOverlayCategory(overlayCategory$TextForegroundColor0);
                    }
                    Keditor.clickEvent$default(Keditor.INSTANCE, "blockquote-toolbar", (v == 0 ? "colorPalette" : "backColorPalette"), null, 4, null);
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onFontStyleClicked(FontStyle fontStyle0) {
                    A.checkNotNullParameter(fontStyle0, "fontStyle");
                    com.kakao.keditor.toolbar.category.OverlayCategory.FontStyle overlayCategory$FontStyle0 = com.kakao.keditor.toolbar.category.OverlayCategory.FontStyle.INSTANCE;
                    if(A.areEqual(BlockQuoteItemSpec.this.getMenuBinding().getActiveOverlayCategory(), overlayCategory$FontStyle0)) {
                        BlockQuoteItemSpec.this.getMenuBinding().setActiveOverlayCategory(null);
                        KeEvent.INSTANCE.postInScope(HideSoftInputOverlay.INSTANCE);
                    }
                    else {
                        Context context0 = BlockQuoteItemSpec.this.getMenuBinding().getRoot().getContext();
                        A.checkNotNullExpressionValue(context0, "getContext(...)");
                        ShowSoftInputOverlay toolbarRequest$ShowSoftInputOverlay0 = new ShowSoftInputOverlay(new FontStyleOverlayMenu(context0, null, 0, 0, fontStyle0, new ToolbarOverlayMenuClickedListener(this.$targetView, this.$item) {
                            final KeditorItem $item;
                            final KeItemBlockQuoteBinding $targetView;

                            {
                                BlockQuoteItemSpec.this = blockQuoteItemSpec0;
                                this.$targetView = keItemBlockQuoteBinding0;
                                this.$item = keditorItem0;
                                super();
                            }

                            public void onOverlayMenuClicked(FontStyle fontStyle0) {
                                A.checkNotNullParameter(fontStyle0, "fontStyle");
                                BlockQuoteItemSpec.this.getMenuBinding().setFontStyle(fontStyle0);
                                A.checkNotNullExpressionValue(this.$targetView.keItemEdit, "keItemEdit");
                                Context context0 = BlockQuoteItemSpec.this.getMenuBinding().getRoot().getContext();
                                A.checkNotNullExpressionValue(context0, "getContext(...)");
                                SetFont setFont0 = new SetFont(fontStyle0.getFamilyName(), fontStyle0.getTypeface(context0));
                                setFont0.setFocusedItem(this.$item);
                                ParagraphPluginExtKt.handleCommonTextRenderingRequest(this.$targetView.keItemEdit, setFont0);
                                KeEvent.INSTANCE.postInScope(HideSoftInputOverlay.INSTANCE);
                                BlockQuoteItemSpec.this.getMenuBinding().setActiveOverlayCategory(null);
                                Context context1 = BlockQuoteItemSpec.this.getMenuBinding().getRoot().getContext();
                                A.checkNotNullExpressionValue(context1, "getContext(...)");
                                String s = fontStyle0.getDescription(context1);
                                Keditor.INSTANCE.clickEvent("blockquote-toolbar", "font", s);
                            }

                            @Override  // com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuClickedListener
                            public void onOverlayMenuClicked(Object object0) {
                                this.onOverlayMenuClicked(((FontStyle)object0));
                            }
                        }, 14, null), overlayCategory$FontStyle0, false, 4, null);
                        KeEvent.INSTANCE.postInScope(toolbarRequest$ShowSoftInputOverlay0);
                        BlockQuoteItemSpec.this.getMenuBinding().setActiveOverlayCategory(overlayCategory$FontStyle0);
                    }
                    Keditor.clickEvent$default(Keditor.INSTANCE, "blockquote-toolbar", "font", null, 4, null);
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onItalicClicked() {
                    A.checkNotNullExpressionValue(this.$targetView.keItemEdit, "keItemEdit");
                    SetStyle setStyle0 = new SetStyle(Italic.INSTANCE);
                    setStyle0.setFocusedItem(this.$item);
                    ParagraphPluginExtKt.handleCommonTextRenderingRequest(this.$targetView.keItemEdit, setStyle0);
                    Keditor.clickEvent$default(Keditor.INSTANCE, "blockquote-toolbar", "italic", null, 4, null);
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onLinkTextClicked() {
                    A.checkNotNullExpressionValue(this.$targetView.keItemEdit, "keItemEdit");
                    ParagraphPluginExtKt.handleCommonTextRenderingRequest(this.$targetView.keItemEdit, SetTextLink.INSTANCE);
                    Keditor.clickEvent$default(Keditor.INSTANCE, "blockquote-toolbar", "link", null, 4, null);
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onListClicked() {
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onListTypeClicked(String s) {
                    DefaultImpls.onListTypeClicked(this, s);
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onParagraphSizeClicked(ParagraphStyle paragraphStyle0) {
                    DefaultImpls.onParagraphSizeClicked(this, paragraphStyle0);
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onRemoveMenuClicked() {
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onStrikeClicked() {
                    A.checkNotNullExpressionValue(this.$targetView.keItemEdit, "keItemEdit");
                    SetStyle setStyle0 = new SetStyle(Strikethrough.INSTANCE);
                    setStyle0.setFocusedItem(this.$item);
                    ParagraphPluginExtKt.handleCommonTextRenderingRequest(this.$targetView.keItemEdit, setStyle0);
                    Keditor.clickEvent$default(Keditor.INSTANCE, "blockquote-toolbar", "strikethrough", null, 4, null);
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onTableStylePickerClicked(String s) {
                    DefaultImpls.onTableStylePickerClicked(this, s);
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onTextSizeClicked(CharacterSize characterSize0) {
                    DefaultImpls.onTextSizeClicked(this, characterSize0);
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onUnderlineClicked() {
                    A.checkNotNullExpressionValue(this.$targetView.keItemEdit, "keItemEdit");
                    SetStyle setStyle0 = new SetStyle(Underline.INSTANCE);
                    setStyle0.setFocusedItem(this.$item);
                    ParagraphPluginExtKt.handleCommonTextRenderingRequest(this.$targetView.keItemEdit, setStyle0);
                    Keditor.clickEvent$default(Keditor.INSTANCE, "blockquote-toolbar", "underline", null, 4, null);
                }
            });
        }
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void createContextMenu(Context context0) {
        A.checkNotNullParameter(context0, "context");
        W w0 = i.inflate(LayoutInflater.from(context0), this.getContextMenulayout(), null, false);
        ((KeToolbarBlockquoteMenuBinding)w0).setActiveOverlayCategory(MorePlugin.INSTANCE);
        A.checkNotNullExpressionValue(w0, "apply(...)");
        this.setMenuBinding(((KeToolbarBlockquoteMenuBinding)w0));
        View view0 = this.getMenuBinding().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        this.setContextMenuLayoutView(view0);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem createKeditorItem() {
        KeditorItem keditorItem0 = new BlockQuoteItem(false, 1, null);
        ((BlockQuoteItem)keditorItem0).setHasPendingFocus(true);
        return keditorItem0;
    }

    private final Object find(List list0) {
        for(Object object0: list0) {
            A.reifiedOperationMarker(3, "T");
            if(((CharacterStyle)object0) == null) {
                continue;
            }
            A.reifiedOperationMarker(2, "T");
            return object0;
        }
        A.reifiedOperationMarker(2, "T");
        return null;
    }

    // 去混淆评级： 低(30)
    private final float fontSizeDefault() {
        return IntStandardKt.containsFlag(this.policy, 2) ? ((float)CharacterSize.size16.getFontSize()) : ((float)ParagraphStyle.ParagraphStyle5.getFontSize());
    }

    // 去混淆评级： 低(30)
    private final float fontSizeStyle1() {
        return IntStandardKt.containsFlag(this.policy, 2) ? ((float)CharacterSize.size18.getFontSize()) : ((float)ParagraphStyle.ParagraphStyle4.getFontSize());
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemSpec
    public Set getChildValidators() {
        return this.childValidators;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public W getContextMenuBinding() {
        return this.getMenuBinding();
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public View getContextMenuLayoutView() {
        View view0 = this.contextMenuLayoutView;
        if(view0 != null) {
            return view0;
        }
        A.throwUninitializedPropertyAccessException("contextMenuLayoutView");
        return null;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public int getContextMenulayout() {
        return this.contextMenulayout;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public int getEditorId() {
        return this.editorId;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemSpec
    public Map getKnownEnumValues() {
        return this.knownEnumValues;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public int getLayout() {
        return this.layout;
    }

    public final KeToolbarBlockquoteMenuBinding getMenuBinding() {
        KeToolbarBlockquoteMenuBinding keToolbarBlockquoteMenuBinding0 = this.menuBinding;
        if(keToolbarBlockquoteMenuBinding0 != null) {
            return keToolbarBlockquoteMenuBinding0;
        }
        A.throwUninitializedPropertyAccessException("menuBinding");
        return null;
    }

    public final int getPlaceholderRes() {
        return this.placeholderRes;
    }

    @Override  // com.kakao.keditor.plugin.HasItemDecoration
    public a1 itemDecoration() {
        return BlockQuoteItemDecoration.INSTANCE;
    }

    private final void menuBindingSelectionChange(TextSelectionChanged itemSpecRequest$TextSelectionChanged0) {
        ColorType colorType1;
        ColorType colorType0;
        FontStyle fontStyle0;
        Object object6;
        if(itemSpecRequest$TextSelectionChanged0.hasLength()) {
            this.getMenuBinding().setVariable(BR.displayMenu, Boolean.TRUE);
        }
        boolean z = false;
        KeToolbarBlockquoteMenuBinding keToolbarBlockquoteMenuBinding0 = this.getMenuBinding();
        Iterable iterable0 = itemSpecRequest$TextSelectionChanged0.getSpans();
        boolean z1 = true;
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                if(((CharacterStyle)object0) instanceof KeBoldSpan) {
                    z = true;
                    break;
                }
            }
        }
        boolean z2 = false;
        keToolbarBlockquoteMenuBinding0.setIsActiveBold(z);
        KeToolbarBlockquoteMenuBinding keToolbarBlockquoteMenuBinding1 = this.getMenuBinding();
        Iterable iterable1 = itemSpecRequest$TextSelectionChanged0.getSpans();
        if(!(iterable1 instanceof Collection) || !((Collection)iterable1).isEmpty()) {
            for(Object object1: iterable1) {
                if(((CharacterStyle)object1) instanceof KeItalicSpan) {
                    z2 = true;
                    break;
                }
            }
        }
        boolean z3 = false;
        keToolbarBlockquoteMenuBinding1.setIsActiveItalic(z2);
        KeToolbarBlockquoteMenuBinding keToolbarBlockquoteMenuBinding2 = this.getMenuBinding();
        Iterable iterable2 = itemSpecRequest$TextSelectionChanged0.getSpans();
        if(!(iterable2 instanceof Collection) || !((Collection)iterable2).isEmpty()) {
            for(Object object2: iterable2) {
                if(((CharacterStyle)object2) instanceof KeUnderlineSpan) {
                    z3 = true;
                    break;
                }
            }
        }
        boolean z4 = false;
        keToolbarBlockquoteMenuBinding2.setIsActiveUnderLine(z3);
        KeToolbarBlockquoteMenuBinding keToolbarBlockquoteMenuBinding3 = this.getMenuBinding();
        Iterable iterable3 = itemSpecRequest$TextSelectionChanged0.getSpans();
        if(!(iterable3 instanceof Collection) || !((Collection)iterable3).isEmpty()) {
            for(Object object3: iterable3) {
                if(((CharacterStyle)object3) instanceof KeStrikethroughSpan) {
                    z4 = true;
                    break;
                }
            }
        }
        keToolbarBlockquoteMenuBinding3.setIsActiveStrike(z4);
        KeToolbarBlockquoteMenuBinding keToolbarBlockquoteMenuBinding4 = this.getMenuBinding();
        Iterable iterable4 = itemSpecRequest$TextSelectionChanged0.getSpans();
        if(!(iterable4 instanceof Collection) || !((Collection)iterable4).isEmpty()) {
            for(Object object4: iterable4) {
                if(!(((CharacterStyle)object4) instanceof KeURLSpan)) {
                    continue;
                }
                goto label_52;
            }
        }
        z1 = false;
    label_52:
        Object object5 = null;
        keToolbarBlockquoteMenuBinding4.setIsActiveLink(z1);
        KeToolbarBlockquoteMenuBinding keToolbarBlockquoteMenuBinding5 = this.getMenuBinding();
        Iterator iterator5 = itemSpecRequest$TextSelectionChanged0.getSpans().iterator();
        while(true) {
            object6 = null;
            if(!iterator5.hasNext()) {
                break;
            }
            Object object7 = iterator5.next();
            if(((CharacterStyle)object7) instanceof KeTypefaceSpan) {
                object5 = object7;
                break;
            }
        }
        if(!(object5 instanceof KeTypefaceSpan)) {
            object5 = null;
        }
        if(((KeTypefaceSpan)object5) == null) {
            fontStyle0 = FontStyle.SYSTEM;
        }
        else {
            String s = ((KeTypefaceSpan)object5).getFamily();
            if(s == null) {
                fontStyle0 = FontStyle.SYSTEM;
            }
            else {
                fontStyle0 = FontStyle.Companion.getResIdByName(s);
                if(fontStyle0 == null) {
                    fontStyle0 = FontStyle.SYSTEM;
                }
            }
        }
        Object object8 = null;
        keToolbarBlockquoteMenuBinding5.setFontStyle(fontStyle0);
        KeToolbarBlockquoteMenuBinding keToolbarBlockquoteMenuBinding6 = this.getMenuBinding();
        for(Object object9: itemSpecRequest$TextSelectionChanged0.getSpans()) {
            if(((CharacterStyle)object9) instanceof KeForegroundColorSpan) {
                object8 = object9;
                break;
            }
        }
        if(!(object8 instanceof KeForegroundColorSpan)) {
            object8 = null;
        }
        if(((KeForegroundColorSpan)object8) == null) {
            colorType0 = ColorType.CLEAR;
        }
        else {
            int v = ((KeForegroundColorSpan)object8).getForegroundColor();
            colorType0 = ColorType.Companion.byLightModeColor(v);
            if(colorType0 == null) {
                colorType0 = ColorType.CLEAR;
            }
        }
        Object object10 = null;
        keToolbarBlockquoteMenuBinding6.setTextColor(colorType0);
        KeToolbarBlockquoteMenuBinding keToolbarBlockquoteMenuBinding7 = this.getMenuBinding();
        for(Object object11: itemSpecRequest$TextSelectionChanged0.getSpans()) {
            if(((CharacterStyle)object11) instanceof KeBackgroundColorSpan) {
                object10 = object11;
                break;
            }
        }
        if(object10 instanceof KeBackgroundColorSpan) {
            object6 = object10;
        }
        if(((KeBackgroundColorSpan)object6) == null) {
            colorType1 = ColorType.CLEAR;
        }
        else {
            int v1 = ((KeBackgroundColorSpan)object6).getBackgroundColor();
            colorType1 = ColorType.Companion.byLightModeColor(v1);
            if(colorType1 == null) {
                colorType1 = ColorType.CLEAR;
            }
        }
        keToolbarBlockquoteMenuBinding7.setTextBackgroundColor(colorType1);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public void onItemBound(View view0, KeditorItem keditorItem0, int v, KeditorState keditorState0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(keditorItem0, "item");
        A.checkNotNullParameter(keditorState0, "editorState");
        KeItemBlockQuoteBinding keItemBlockQuoteBinding0 = (KeItemBlockQuoteBinding)i.bind(view0);
        if(keItemBlockQuoteBinding0 != null) {
            KeditorEditText keditorEditText0 = keItemBlockQuoteBinding0.keItemEdit;
            if(keditorEditText0 != null) {
                keditorEditText0.setText(((BlockQuoteItem)keditorItem0).getText());
                BlockQuoteType blockQuoteType0 = BlockQuoteTypeKt.toBlockQuoteType(((BlockQuoteItem)keditorItem0).getStyle());
                keditorEditText0.setTypeface(blockQuoteType0.getDefaultFontStyle().getTypeface(Keditor.INSTANCE.getContext()));
                blockQuoteType0.applyQuoteType(keditorEditText0, keItemBlockQuoteBinding0.quoteImage);
                keditorEditText0.setTextSize(2, (A.areEqual(((BlockQuoteItem)keditorItem0).getStyle(), "style1") ? this.fontSizeStyle1() : this.fontSizeDefault()));
                if(!IntStandardKt.containsFlag(keditorState0.getState(), 2) && !IntStandardKt.containsFlag(keditorState0.getState(), 4)) {
                    EditTextStandardKt.restoreFocus(keditorEditText0, ((TextItem)keditorItem0));
                }
            }
        }
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public void onRenderingRequest(View view0, ViewRequest viewRequest0) {
        A.checkNotNullParameter(viewRequest0, "request");
        if(view0 == null) {
            return;
        }
        KeItemBlockQuoteBinding keItemBlockQuoteBinding0 = (KeItemBlockQuoteBinding)i.bind(view0);
        if(keItemBlockQuoteBinding0 != null) {
            BlockQuoteItem blockQuoteItem0 = null;
            KeditorEditText keditorEditText0 = keItemBlockQuoteBinding0.keItemEdit;
            if(keditorEditText0 != null) {
                if(viewRequest0 instanceof ScrollToSpecificTextIndex) {
                    this.renderEditTextScrollToOffset(keditorEditText0, ((ScrollToSpecificTextIndex)viewRequest0).getOffset());
                    return;
                }
                if(viewRequest0 instanceof ReplaceText) {
                    GrammarCheckTextItem grammarCheckTextItem0 = ((ReplaceText)viewRequest0).getItem();
                    if(grammarCheckTextItem0 instanceof BlockQuoteItem) {
                        blockQuoteItem0 = (BlockQuoteItem)grammarCheckTextItem0;
                    }
                    if(blockQuoteItem0 != null) {
                        blockQuoteItem0.getText().replace(((ReplaceText)viewRequest0).getStart(), ((ReplaceText)viewRequest0).getEnd(), ((ReplaceText)viewRequest0).getChangeText());
                    }
                }
                else if(viewRequest0 instanceof HighlightGrammarError) {
                    GrammarCheckTextItem grammarCheckTextItem1 = ((HighlightGrammarError)viewRequest0).getGrammarError().getItem();
                    if(grammarCheckTextItem1 instanceof BlockQuoteItem) {
                        blockQuoteItem0 = (BlockQuoteItem)grammarCheckTextItem1;
                    }
                    if(blockQuoteItem0 != null) {
                        blockQuoteItem0.setKeGrammarSpan(blockQuoteItem0.getText(), ((HighlightGrammarError)viewRequest0).getGrammarError().getStartIndex(), ((HighlightGrammarError)viewRequest0).getGrammarError().getLength(), ((HighlightGrammarError)viewRequest0).isFocused(), ((HighlightGrammarError)viewRequest0).getOnClickAction(), Keditor.INSTANCE.getContext());
                        RefreshPosition viewRequest$RefreshPosition0 = new RefreshPosition(this.indexOf(blockQuoteItem0));
                        KeEvent.INSTANCE.postInScope(viewRequest$RefreshPosition0);
                    }
                }
                else if(viewRequest0 instanceof ClearGrammarError) {
                    GrammarCheckTextItem grammarCheckTextItem2 = ((ClearGrammarError)viewRequest0).getGrammarError().getItem();
                    if(grammarCheckTextItem2 instanceof BlockQuoteItem) {
                        blockQuoteItem0 = (BlockQuoteItem)grammarCheckTextItem2;
                    }
                    if(blockQuoteItem0 != null) {
                        blockQuoteItem0.clearKeGrammarSpansIn(blockQuoteItem0.getText(), ((ClearGrammarError)viewRequest0).getGrammarError().getStartIndex(), ((ClearGrammarError)viewRequest0).getGrammarError().getLength());
                        RefreshPosition viewRequest$RefreshPosition1 = new RefreshPosition(this.indexOf(blockQuoteItem0));
                        KeEvent.INSTANCE.postInScope(viewRequest$RefreshPosition1);
                    }
                }
            }
        }
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public View onViewCreated(ViewGroup viewGroup0, LayoutInflater layoutInflater0) {
        Boolean boolean1;
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(layoutInflater0, "layoutInflater");
        KeItemBlockQuoteBinding keItemBlockQuoteBinding0 = (KeItemBlockQuoteBinding)i.inflate(layoutInflater0, this.getLayout(), viewGroup0, false);
        keItemBlockQuoteBinding0.keItemEdit.setHint(this.placeholderRes);
        com.kakao.keditor.plugin.itemspec.blockquote.BlockQuoteItemSpec.onViewCreated.1.1 blockQuoteItemSpec$onViewCreated$1$10 = new SelectionChangeListener(keItemBlockQuoteBinding0, keItemBlockQuoteBinding0.keItemEdit) {
            final KeItemBlockQuoteBinding $binding;
            final KeditorEditText $this_with;

            {
                BlockQuoteItemSpec.this = blockQuoteItemSpec0;
                this.$binding = keItemBlockQuoteBinding0;
                this.$this_with = keditorEditText0;
                super();
            }

            @Override  // com.kakao.keditor.widget.KeditorEditText$SelectionChangeListener
            public void selectedChanged(KeditorEditText keditorEditText0, int v, int v1) {
                A.checkNotNullParameter(keditorEditText0, "editText");
                View view0 = this.$binding.getRoot();
                A.checkNotNullExpressionValue(view0, "getRoot(...)");
                BlockQuoteItem blockQuoteItem0 = (BlockQuoteItem)BlockQuoteItemSpec.this.getItem(view0);
                if(blockQuoteItem0 != null && !blockQuoteItem0.getHasPendingFocus()) {
                    blockQuoteItem0.setSelectionStart(v);
                    blockQuoteItem0.setSelectionEnd(v1);
                }
                Editable editable0 = keditorEditText0.getText();
                if(editable0 == null) {
                    return;
                }
                BlockQuoteItemSpec blockQuoteItemSpec0 = BlockQuoteItemSpec.this;
                Selection selection0 = new Selection(v, v1);
                Iterable iterable0 = SpanUtil.INSTANCE.getSpans(editable0, selection0);
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: iterable0) {
                    int v2 = editable0.getSpanStart(((CharacterStyle)object0));
                    if(v2 <= v && (v2 != v || v != v1 || v == 0)) {
                        arrayList0.add(object0);
                    }
                }
                List list0 = s0.toMutableList(arrayList0);
                this.$this_with.updateSpanListWith(list0, this.$this_with.getPendingRequestSpans());
                List list1 = s0.toList(list0);
                Alignment alignment0 = blockQuoteItem0 == null ? Left.INSTANCE : blockQuoteItem0.getAlignment();
                blockQuoteItemSpec0.menuBindingSelectionChange(new TextSelectionChanged(list1, editable0, alignment0, v, v1));
            }
        };
        keItemBlockQuoteBinding0.keItemEdit.setOnSelectionChanged(blockQuoteItemSpec$onViewCreated$1$10);
        A.checkNotNullExpressionValue(keItemBlockQuoteBinding0.keItemEdit, "keItemEdit");
        com.kakao.keditor.plugin.itemspec.blockquote.BlockQuoteItemSpec.onViewCreated..inlined.addTextChangedListener.default.1 blockQuoteItemSpec$onViewCreated$$inlined$addTextChangedListener$default$10 = new TextWatcher(keItemBlockQuoteBinding0) {
            final KeItemBlockQuoteBinding $binding$inlined;

            {
                BlockQuoteItemSpec.this = blockQuoteItemSpec0;
                this.$binding$inlined = keItemBlockQuoteBinding0;
                super();
            }

            @Override  // android.text.TextWatcher
            public void afterTextChanged(Editable editable0) {
                View view0 = this.$binding$inlined.getRoot();
                A.checkNotNullExpressionValue(view0, "getRoot(...)");
                com.kakao.keditor.plugin.itemspec.blockquote.BlockQuoteItemSpec.onViewCreated.2.1 blockQuoteItemSpec$onViewCreated$2$10 = new com.kakao.keditor.plugin.itemspec.blockquote.BlockQuoteItemSpec.onViewCreated.2.1(editable0);
                BlockQuoteItemSpec.this.ifFoundItem(view0, blockQuoteItemSpec$onViewCreated$2$10);
            }

            @Override  // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }

            @Override  // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }
        };
        keItemBlockQuoteBinding0.keItemEdit.addTextChangedListener(blockQuoteItemSpec$onViewCreated$$inlined$addTextChangedListener$default$10);
        Keditor keditor0 = Keditor.INSTANCE;
        Integer integer0 = this.getEditorId();
        Boolean boolean0 = null;
        if(KeditorStandardKt.getOr(keditor0.getLocalConfigs(), integer0, null) == null || !((Map)z.h(keditor0, integer0)).containsKey("set_keyboard_suggestion_off")) {
            Object object1 = keditor0.getConfig().get("set_keyboard_suggestion_off");
            if(!(object1 instanceof Boolean)) {
                object1 = null;
            }
            boolean1 = (Boolean)object1;
        }
        else {
            Object object0 = ((Map)z.h(keditor0, integer0)).get("set_keyboard_suggestion_off");
            if(!(object0 instanceof Boolean)) {
                object0 = null;
            }
            boolean1 = (Boolean)object0;
        }
        if(boolean1 != null) {
            boolean0 = boolean1;
        }
        if(A.areEqual(boolean0, Boolean.TRUE)) {
            keItemBlockQuoteBinding0.keItemEdit.setSuggestionOff();
        }
        View view0 = keItemBlockQuoteBinding0.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/blockquote/BlockQuoteItem;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/keditor/plugin/itemspec/blockquote/BlockQuoteItem;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.keditor.plugin.itemspec.blockquote.BlockQuoteItemSpec.onViewCreated.2.1 extends Lambda implements l {
            final Editable $text;

            public com.kakao.keditor.plugin.itemspec.blockquote.BlockQuoteItemSpec.onViewCreated.2.1(Editable editable0) {
                this.$text = editable0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((BlockQuoteItem)object0));
                return L.INSTANCE;
            }

            public final void invoke(BlockQuoteItem blockQuoteItem0) {
                A.checkNotNullParameter(blockQuoteItem0, "it");
                A.checkNotNull(this.$text, "null cannot be cast to non-null type android.text.SpannableStringBuilder");
                blockQuoteItem0.setText(((SpannableStringBuilder)this.$text));
            }
        }

    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public void setContextMenuLayoutView(View view0) {
        A.checkNotNullParameter(view0, "<set-?>");
        this.contextMenuLayoutView = view0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public void setContextMenulayout(int v) {
        this.contextMenulayout = v;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public void setEditorId(int v) {
        this.editorId = v;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.RootItemSpec
    public void setLayout(int v) {
        this.layout = v;
    }

    public final void setMenuBinding(KeToolbarBlockquoteMenuBinding keToolbarBlockquoteMenuBinding0) {
        A.checkNotNullParameter(keToolbarBlockquoteMenuBinding0, "<set-?>");
        this.menuBinding = keToolbarBlockquoteMenuBinding0;
    }

    public final void setPlaceholderRes(int v) {
        this.placeholderRes = v;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public Item toCdmItem(KeditorItem keditorItem0) {
        return this.toCdmItem(((BlockQuoteItem)keditorItem0));
    }

    public Item toCdmItem(BlockQuoteItem blockQuoteItem0) {
        A.checkNotNullParameter(blockQuoteItem0, "item");
        Item cDM$Item0 = new Item("blockquote", G0.mutableMapOf(new Pair[]{t.to("style", blockQuoteItem0.getValueOrBypass("style", blockQuoteItem0.getStyle()))}), null, 4, null);
        return SpannableToCDM.INSTANCE.generate(cDM$Item0, blockQuoteItem0.getText());
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        return this.toKeditorItem(context0, cDM$Item0, map0);
    }

    public BlockQuoteItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(cDM$Item0, "item");
        A.checkNotNullParameter(map0, "attr");
        BlockQuoteItem blockQuoteItem0 = new BlockQuoteItem(false, 1, null);
        blockQuoteItem0.setText(SpannableParser.INSTANCE.parseTextModel(context0, cDM$Item0));
        blockQuoteItem0.setStyle(this.popValueOrDefault(map0, "style", Style1.INSTANCE.name(), true));
        return blockQuoteItem0;
    }
}

