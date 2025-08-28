package com.kakao.keditor.plugin.itemspec.textlist;

import U7.l;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.text.style.CharacterStyle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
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
import com.kakao.keditor.plugin.R.id;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.R.string;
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
import com.kakao.keditor.plugin.databinding.KeItemListBinding;
import com.kakao.keditor.plugin.databinding.KeItemListContentBinding;
import com.kakao.keditor.plugin.databinding.KeToolbarListMenuBinding;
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
import com.kakao.keditor.plugin.itemspec.paragraph.ParagraphItem.Companion;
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
import com.kakao.keditor.util.eventbus.ViewRequest.AddKeditorItems;
import com.kakao.keditor.util.eventbus.ViewRequest.RefreshPosition;
import com.kakao.keditor.util.eventbus.ViewRequest.RemoveItem;
import com.kakao.keditor.util.eventbus.ViewRequest.ReplaceItems;
import com.kakao.keditor.util.eventbus.ViewRequest.ScrollToSpecificTextIndex;
import com.kakao.keditor.util.eventbus.ViewRequest;
import com.kakao.keditor.widget.KeditorEditText.SelectionChangeListener;
import com.kakao.keditor.widget.KeditorEditText;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.F0;
import kotlin.collections.S0;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.t;
import kotlin.text.Regex;
import kotlin.text.T;

@KeditorItemType(type = "list")
@Metadata(d1 = {"\u0000\u00D6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000E\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u000F\u0010\u0006\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u0010\u001A\u00020\u00022\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\n2\u0012\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000E0\fH\u0014\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001A\u00020\n2\u0006\u0010\u000B\u001A\u00020\u0002H\u0014\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u000F\u0010\u0015\u001A\u00020\u0014H\u0016\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u001F\u0010\u001C\u001A\u00020\u001B2\u0006\u0010\u0018\u001A\u00020\u00172\u0006\u0010\u001A\u001A\u00020\u0019H\u0016\u00A2\u0006\u0004\b\u001C\u0010\u001DJ/\u0010%\u001A\u00020$2\u0006\u0010\u001E\u001A\u00020\u001B2\u0006\u0010\u000B\u001A\u00020\u001F2\u0006\u0010!\u001A\u00020 2\u0006\u0010#\u001A\u00020\"H\u0016\u00A2\u0006\u0004\b%\u0010&J\u0017\u0010\'\u001A\u00020$2\u0006\u0010\t\u001A\u00020\bH\u0016\u00A2\u0006\u0004\b\'\u0010(J#\u0010)\u001A\u00020$2\b\u0010\u000B\u001A\u0004\u0018\u00010\u001F2\b\u0010\u001E\u001A\u0004\u0018\u00010\u001BH\u0016\u00A2\u0006\u0004\b)\u0010*J\u000F\u0010,\u001A\u00020+H\u0016\u00A2\u0006\u0004\b,\u0010-J!\u00101\u001A\u00020$2\b\u0010.\u001A\u0004\u0018\u00010\u001B2\u0006\u00100\u001A\u00020/H\u0016\u00A2\u0006\u0004\b1\u00102J9\u00107\u001A\u0004\u0018\u0001062\u0006\u0010\u001E\u001A\u00020\u001B2\u0006\u0010\u000B\u001A\u00020\u00022\u0006\u00104\u001A\u0002032\u0006\u00105\u001A\u00020 2\u0006\u0010!\u001A\u00020 H\u0002\u00A2\u0006\u0004\b7\u00108J\'\u00109\u001A\u00020$2\u0006\u0010\u001E\u001A\u00020\u001B2\u0006\u0010\u000B\u001A\u00020\u00022\u0006\u00105\u001A\u00020 H\u0002\u00A2\u0006\u0004\b9\u0010:J\u001F\u0010;\u001A\u00020$2\u0006\u0010\u001E\u001A\u00020\u001B2\u0006\u0010\u000B\u001A\u00020\u0002H\u0002\u00A2\u0006\u0004\b;\u0010<J\u001F\u0010A\u001A\u00020@2\u0006\u0010>\u001A\u00020=2\u0006\u0010?\u001A\u00020 H\u0002\u00A2\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001A\u00020@2\u0006\u0010>\u001A\u00020=H\u0002\u00A2\u0006\u0004\bC\u0010DJ \u0010G\u001A\u00020@*\u0006\u0012\u0002\b\u00030E2\u0006\u0010F\u001A\u00020 H\u0082\u0004\u00A2\u0006\u0004\bG\u0010HJ+\u0010M\u001A\u00020$2\u0006\u0010J\u001A\u00020I2\u0012\u0010L\u001A\u000E\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020$0KH\u0002\u00A2\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001A\u00020$2\u0006\u0010P\u001A\u00020OH\u0002\u00A2\u0006\u0004\bQ\u0010RJ$\u0010U\u001A\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010S\u0018\u0001*\b\u0012\u0004\u0012\u00020T0EH\u0082\b\u00A2\u0006\u0004\bU\u0010VR\"\u0010W\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bW\u0010X\u001A\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010]\u001A\u00020 8\u0006@\u0006X\u0087\u000E\u00A2\u0006\u0012\n\u0004\b]\u0010X\u001A\u0004\b^\u0010Z\"\u0004\b_\u0010\\R,\u0010b\u001A\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0a0`8\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\bb\u0010c\u001A\u0004\bd\u0010eR \u0010g\u001A\b\u0012\u0004\u0012\u00020f0a8\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\bg\u0010h\u001A\u0004\bi\u0010jR\"\u0010k\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bk\u0010X\u001A\u0004\bl\u0010Z\"\u0004\bm\u0010\\R\"\u0010n\u001A\u00020 8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bn\u0010X\u001A\u0004\bo\u0010Z\"\u0004\bp\u0010\\R\"\u0010q\u001A\u00020\u001B8\u0016@\u0016X\u0096.\u00A2\u0006\u0012\n\u0004\bq\u0010r\u001A\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010x\u001A\u00020w8\u0006@\u0006X\u0086.\u00A2\u0006\u0012\n\u0004\bx\u0010y\u001A\u0004\bz\u0010{\"\u0004\b|\u0010}\u00A8\u0006~"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/textlist/TextListItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/RootItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/textlist/TextListItem;", "Lcom/kakao/keditor/plugin/HasItemDecoration;", "<init>", "()V", "createKeditorItem", "()Lcom/kakao/keditor/plugin/itemspec/textlist/TextListItem;", "Landroid/content/Context;", "context", "Lcom/kakao/keditor/cdm/CDM$Item;", "item", "", "", "", "attr", "toKeditorItem", "(Landroid/content/Context;Lcom/kakao/keditor/cdm/CDM$Item;Ljava/util/Map;)Lcom/kakao/keditor/plugin/itemspec/textlist/TextListItem;", "toCdmItem", "(Lcom/kakao/keditor/plugin/itemspec/textlist/TextListItem;)Lcom/kakao/keditor/cdm/CDM$Item;", "Landroidx/recyclerview/widget/a1;", "itemDecoration", "()Landroidx/recyclerview/widget/a1;", "Landroid/view/ViewGroup;", "parent", "Landroid/view/LayoutInflater;", "layoutInflater", "Landroid/view/View;", "onViewCreated", "(Landroid/view/ViewGroup;Landroid/view/LayoutInflater;)Landroid/view/View;", "view", "Lcom/kakao/keditor/KeditorItem;", "", "position", "Lcom/kakao/keditor/KeditorState;", "editorState", "Lkotlin/L;", "onItemBound", "(Landroid/view/View;Lcom/kakao/keditor/KeditorItem;ILcom/kakao/keditor/KeditorState;)V", "createContextMenu", "(Landroid/content/Context;)V", "bind", "(Lcom/kakao/keditor/KeditorItem;Landroid/view/View;)V", "Landroidx/databinding/W;", "getContextMenuBinding", "()Landroidx/databinding/W;", "itemView", "Lcom/kakao/keditor/util/eventbus/ViewRequest;", "request", "onRenderingRequest", "(Landroid/view/View;Lcom/kakao/keditor/util/eventbus/ViewRequest;)V", "Lcom/kakao/keditor/plugin/itemspec/textlist/TextListItemContent;", "itemText", "index", "Lcom/kakao/keditor/widget/KeditorEditText;", "addItemView", "(Landroid/view/View;Lcom/kakao/keditor/plugin/itemspec/textlist/TextListItem;Lcom/kakao/keditor/plugin/itemspec/textlist/TextListItemContent;II)Lcom/kakao/keditor/widget/KeditorEditText;", "removeItemView", "(Landroid/view/View;Lcom/kakao/keditor/plugin/itemspec/textlist/TextListItem;I)V", "updateItemViewIndices", "(Landroid/view/View;Lcom/kakao/keditor/plugin/itemspec/textlist/TextListItem;)V", "", "text", "start", "", "isInputEnter", "(Ljava/lang/CharSequence;I)Z", "isInputEnterWithBlank", "(Ljava/lang/CharSequence;)Z", "", "i", "isLastIndex", "(Ljava/util/List;I)Z", "Landroid/widget/LinearLayout;", "listLayout", "Lkotlin/Function1;", "itemContent", "findItemContent", "(Landroid/widget/LinearLayout;LU7/l;)V", "Lcom/kakao/keditor/util/eventbus/ItemSpecRequest$TextSelectionChanged;", "selectionChanged", "menuBindingSelectionChange", "(Lcom/kakao/keditor/util/eventbus/ItemSpecRequest$TextSelectionChanged;)V", "T", "Landroid/text/style/CharacterStyle;", "find", "(Ljava/util/List;)Ljava/lang/Object;", "editorId", "I", "getEditorId", "()I", "setEditorId", "(I)V", "placeholderRes", "getPlaceholderRes", "setPlaceholderRes", "", "", "knownEnumValues", "Ljava/util/Map;", "getKnownEnumValues", "()Ljava/util/Map;", "Lcom/kakao/keditor/plugin/itemspec/ItemValidator;", "childValidators", "Ljava/util/Set;", "getChildValidators", "()Ljava/util/Set;", "layout", "getLayout", "setLayout", "contextMenulayout", "getContextMenulayout", "setContextMenulayout", "contextMenuLayoutView", "Landroid/view/View;", "getContextMenuLayoutView", "()Landroid/view/View;", "setContextMenuLayoutView", "(Landroid/view/View;)V", "Lcom/kakao/keditor/plugin/databinding/KeToolbarListMenuBinding;", "menuBinding", "Lcom/kakao/keditor/plugin/databinding/KeToolbarListMenuBinding;", "getMenuBinding", "()Lcom/kakao/keditor/plugin/databinding/KeToolbarListMenuBinding;", "setMenuBinding", "(Lcom/kakao/keditor/plugin/databinding/KeToolbarListMenuBinding;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TextListItemSpec extends RootItemSpec implements HasItemDecoration {
    private final Set childValidators;
    public View contextMenuLayoutView;
    private int contextMenulayout;
    private int editorId;
    private final Map knownEnumValues;
    private int layout;
    public KeToolbarListMenuBinding menuBinding;
    private int placeholderRes;

    public TextListItemSpec() {
        super();
        this.placeholderRes = string.common_input_hint;
        this.knownEnumValues = F0.mapOf(t.to("style", ListType.Companion.typeSet()));
        this.childValidators = S0.setOf(TextListItemContentSpec.INSTANCE);
        this.layout = layout.ke_item_list;
        this.contextMenulayout = layout.ke_toolbar_list_menu;
    }

    private final KeditorEditText addItemView(View view0, TextListItem textListItem0, TextListItemContent textListItemContent0, int v, int v1) {
        Boolean boolean0;
        KeItemListBinding keItemListBinding0 = (KeItemListBinding)i.bind(view0);
        if(keItemListBinding0 != null) {
            LinearLayout linearLayout0 = keItemListBinding0.keListItems;
            if(linearLayout0 != null) {
                W w0 = i.inflate(LayoutInflater.from(view0.getContext()), layout.ke_item_list_content, linearLayout0, false);
                ((KeItemListContentBinding)w0).setText(textListItemContent0.getText());
                ((KeItemListContentBinding)w0).setType(ListType.Companion.getByName(textListItem0.getStyle()));
                ((KeItemListContentBinding)w0).setIndex(v);
                com.kakao.keditor.plugin.itemspec.textlist.TextListItemSpec.addItemView.1.1.1 textListItemSpec$addItemView$1$1$10 = new SelectionChangeListener(keItemListBinding0, textListItemContent0, ((KeItemListContentBinding)w0).keListItemContent) {
                    final KeItemListBinding $binding;
                    final TextListItemContent $itemText;
                    final KeditorEditText $this_with;

                    {
                        TextListItemSpec.this = textListItemSpec0;
                        this.$binding = keItemListBinding0;
                        this.$itemText = textListItemContent0;
                        this.$this_with = keditorEditText0;
                        super();
                    }

                    @Override  // com.kakao.keditor.widget.KeditorEditText$SelectionChangeListener
                    public void selectedChanged(KeditorEditText keditorEditText0, int v, int v1) {
                        A.checkNotNullParameter(keditorEditText0, "editText");
                        View view0 = this.$binding.getRoot();
                        A.checkNotNullExpressionValue(view0, "getRoot(...)");
                        TextListItem textListItem0 = (TextListItem)TextListItemSpec.this.getItem(view0);
                        if(textListItem0 == null) {
                            return;
                        }
                        if(!textListItem0.getHasPendingFocus()) {
                            textListItem0.setSelectionStart(v);
                            textListItem0.setSelectionEnd(v1);
                        }
                        if(textListItem0.isDead()) {
                            return;
                        }
                        this.$itemText.setSelectionStart(v);
                        this.$itemText.setSelectionEnd(v1);
                        TextListItemContent textListItemContent0 = this.$itemText;
                        ArrayList arrayList0 = new ArrayList();
                        for(Object object0: textListItem0.getItems()) {
                            if(!A.areEqual(((TextListItemContent)object0), textListItemContent0)) {
                                arrayList0.add(object0);
                            }
                        }
                        for(Object object1: arrayList0) {
                            ((TextListItemContent)object1).setSelectionEnd(-1);
                            ((TextListItemContent)object1).setSelectionStart(-1);
                        }
                        Editable editable0 = keditorEditText0.getText();
                        if(editable0 == null) {
                            return;
                        }
                        TextListItemSpec textListItemSpec0 = TextListItemSpec.this;
                        Selection selection0 = new Selection(v, v1);
                        Iterable iterable0 = SpanUtil.INSTANCE.getSpans(editable0, selection0);
                        ArrayList arrayList1 = new ArrayList();
                        for(Object object2: iterable0) {
                            int v2 = editable0.getSpanStart(((CharacterStyle)object2));
                            if(v2 <= v && (v2 != v || v != v1 || v == 0)) {
                                arrayList1.add(object2);
                            }
                        }
                        List list0 = s0.toMutableList(arrayList1);
                        this.$this_with.updateSpanListWith(list0, this.$this_with.getPendingRequestSpans());
                        textListItemSpec0.menuBindingSelectionChange(new TextSelectionChanged(s0.toList(list0), editable0, textListItem0.getAlignment(), v, v1));
                    }
                };
                ((KeItemListContentBinding)w0).keListItemContent.setOnSelectionChanged(textListItemSpec$addItemView$1$1$10);
                A.checkNotNull(((KeItemListContentBinding)w0).keListItemContent);
                com.kakao.keditor.plugin.itemspec.textlist.TextListItemSpec.addItemView.lambda.15.lambda.14..inlined.addTextChangedListener.default.1 textListItemSpec$addItemView$lambda$15$lambda$14$$inlined$addTextChangedListener$default$10 = new TextWatcher(((KeItemListContentBinding)w0), textListItem0, ((KeItemListContentBinding)w0), this, v1, view0, v, textListItemContent0) {
                    final KeItemListContentBinding $contentsBinding$inlined;
                    final KeItemListContentBinding $contentsBinding$inlined$1;
                    final int $index$inlined;
                    final TextListItem $item$inlined;
                    final TextListItem $item$inlined$1;
                    final TextListItemContent $itemText$inlined;
                    final int $position$inlined;
                    final View $view$inlined;

                    {
                        this.$item$inlined = textListItem0;
                        this.$contentsBinding$inlined = keItemListContentBinding0;
                        this.$item$inlined$1 = textListItem1;
                        this.$contentsBinding$inlined$1 = keItemListContentBinding1;
                        TextListItemSpec.this = textListItemSpec0;
                        this.$position$inlined = v;
                        this.$view$inlined = view0;
                        this.$index$inlined = v1;
                        this.$itemText$inlined = textListItemContent0;
                        super();
                    }

                    @Override  // android.text.TextWatcher
                    public void afterTextChanged(Editable editable0) {
                        if(!this.$item$inlined.isDead() && !this.$item$inlined.getItems().isEmpty() && this.$item$inlined.getItems().size() > this.$contentsBinding$inlined.getIndex()) {
                            TextListItemContent textListItemContent0 = (TextListItemContent)this.$item$inlined.getItems().get(this.$contentsBinding$inlined.getIndex());
                            A.checkNotNull(editable0, "null cannot be cast to non-null type android.text.SpannableStringBuilder");
                            textListItemContent0.setText(((SpannableStringBuilder)editable0));
                        }
                    }

                    @Override  // android.text.TextWatcher
                    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
                    }

                    @Override  // android.text.TextWatcher
                    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
                        if(!this.$item$inlined$1.isDead()) {
                            Object object0 = this.$contentsBinding$inlined$1.keListItemContent.getTag(id.ke_internal_stop_watching_me);
                            if(!A.areEqual((object0 instanceof Boolean ? ((Boolean)object0) : null), Boolean.TRUE) && charSequence0 != null && TextListItemSpec.this.isInputEnter(charSequence0, v)) {
                                if(!TextListItemSpec.this.isLastIndex(this.$item$inlined$1.getItems(), this.$contentsBinding$inlined$1.getIndex()) || !TextListItemSpec.this.isInputEnterWithBlank(charSequence0)) {
                                    KeditorEditText keditorEditText0 = this.$contentsBinding$inlined$1.keListItemContent;
                                    int v3 = T.indexOf$default(keditorEditText0.text(), "\n", 0, false, 6, null);
                                    if(v3 >= 0) {
                                        keditorEditText0.setTag(id.ke_internal_stop_watching_me, Boolean.TRUE);
                                        keditorEditText0.addSpace(v3 + 1);
                                        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder(keditorEditText0.getText(), v3 + 1, keditorEditText0.textLength());
                                        keditorEditText0.delete(v3, keditorEditText0.textLength());
                                        this.$item$inlined$1.setFocused(this.$contentsBinding$inlined$1.getIndex() + 1);
                                        TextListItemContent textListItemContent0 = new TextListItemContent(spannableStringBuilder0, 0, 0);
                                        this.$item$inlined$1.getItems().add(this.$contentsBinding$inlined$1.getIndex() + 1, textListItemContent0);
                                        KeditorEditText keditorEditText1 = TextListItemSpec.this.addItemView(this.$view$inlined, this.$item$inlined$1, textListItemContent0, this.$contentsBinding$inlined$1.getIndex() + 1, this.$position$inlined);
                                        if(keditorEditText1 != null) {
                                            keditorEditText1.post(new com.kakao.keditor.plugin.itemspec.textlist.TextListItemSpec.addItemView.1.1.2.1.1.1(this.$item$inlined$1, this.$index$inlined, this.$itemText$inlined, keditorEditText1));
                                        }
                                        keditorEditText0.setTag(id.ke_internal_stop_watching_me, Boolean.FALSE);
                                    }
                                }
                                else {
                                    KeEvent keEvent0 = KeEvent.INSTANCE;
                                    keEvent0.postInScope(new AddKeditorItems(f0.listOf(Companion.newInstance$default(ParagraphItem.Companion, true, false, 2, null)), this.$position$inlined, false, false, 12, null));
                                    this.$item$inlined$1.getItems().remove(this.$contentsBinding$inlined$1.getIndex());
                                    TextListItemSpec.this.removeItemView(this.$view$inlined, this.$item$inlined$1, this.$contentsBinding$inlined$1.getIndex());
                                    if(this.$item$inlined$1.getItems().size() == 0) {
                                        keEvent0.postInScope(new RemoveItem(this.$position$inlined, false, 2, null));
                                    }
                                }
                            }
                        }
                    }
                };
                ((KeItemListContentBinding)w0).keListItemContent.addTextChangedListener(textListItemSpec$addItemView$lambda$15$lambda$14$$inlined$addTextChangedListener$default$10);
                a a0 = new a(((KeItemListContentBinding)w0), textListItem0, linearLayout0, this, view0);
                ((KeItemListContentBinding)w0).keListItemContent.setOnKeyListener(a0);
                Keditor keditor0 = Keditor.INSTANCE;
                Integer integer0 = this.getEditorId();
                if(KeditorStandardKt.getOr(keditor0.getLocalConfigs(), integer0, null) == null || !((Map)z.h(keditor0, integer0)).containsKey("set_keyboard_suggestion_off")) {
                    Object object1 = keditor0.getConfig().get("set_keyboard_suggestion_off");
                    if(!(object1 instanceof Boolean)) {
                        object1 = null;
                    }
                    boolean0 = (Boolean)object1;
                }
                else {
                    Object object0 = ((Map)z.h(keditor0, integer0)).get("set_keyboard_suggestion_off");
                    if(!(object0 instanceof Boolean)) {
                        object0 = null;
                    }
                    boolean0 = (Boolean)object0;
                }
                if(A.areEqual((boolean0 == null ? null : boolean0), Boolean.TRUE)) {
                    ((KeItemListContentBinding)w0).keListItemContent.setSuggestionOff();
                }
                linearLayout0.addView(((KeItemListContentBinding)w0).getRoot(), v);
                this.updateItemViewIndices(view0, textListItem0);
                return ((KeItemListContentBinding)w0).keListItemContent;
            }
        }
        return null;

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.keditor.plugin.itemspec.textlist.TextListItemSpec.addItemView.1.1.2.1.1.1 implements Runnable {
            final int $index;
            final TextListItem $item;
            final TextListItemContent $itemText;
            final KeditorEditText $newItemView;

            public com.kakao.keditor.plugin.itemspec.textlist.TextListItemSpec.addItemView.1.1.2.1.1.1(TextListItem textListItem0, int v, TextListItemContent textListItemContent0, KeditorEditText keditorEditText0) {
                this.$item = textListItem0;
                this.$index = v;
                this.$itemText = textListItemContent0;
                this.$newItemView = keditorEditText0;
                super();
            }

            @Override
            public final void run() {
                this.$item.setFocused(this.$index);
                this.$itemText.clearSelection();
                this.$newItemView.setSelection(0, 1);
                this.$newItemView.requestFocus();
            }
        }

    }

    private static final boolean addItemView$lambda$15$lambda$14$lambda$13(KeItemListContentBinding keItemListContentBinding0, TextListItem textListItem0, LinearLayout linearLayout0, TextListItemSpec textListItemSpec0, View view0, View view1, int v, KeyEvent keyEvent0) {
        A.checkNotNullParameter(textListItem0, "$item");
        A.checkNotNullParameter(linearLayout0, "$it");
        A.checkNotNullParameter(textListItemSpec0, "this$0");
        A.checkNotNullParameter(view0, "$view");
        if(keyEvent0.getAction() == 0 && v == 67) {
            int v1 = keItemListContentBinding0.keListItemContent.getSelectionStart();
            if(v1 == keItemListContentBinding0.keListItemContent.getSelectionEnd() && v1 == 0 && keItemListContentBinding0.getIndex() > 0) {
                TextListItemContent textListItemContent0 = (TextListItemContent)textListItem0.getItems().get(keItemListContentBinding0.getIndex() - 1);
                int v2 = textListItemContent0.getText().length();
                SpannableStringBuilder spannableStringBuilder0 = textListItemContent0.getText().append(keItemListContentBinding0.keListItemContent.getText());
                A.checkNotNullExpressionValue(spannableStringBuilder0, "append(...)");
                textListItemContent0.setText(spannableStringBuilder0);
                textListItemContent0.setSelectionStart(v2);
                textListItemContent0.setSelectionEnd(v2);
                textListItem0.getItems().remove(keItemListContentBinding0.getIndex());
                if(keItemListContentBinding0.getIndex() > 0) {
                    int v3 = keItemListContentBinding0.keListItemContent.textLength();
                    textListItem0.setFocused(keItemListContentBinding0.getIndex() - 1);
                    KeItemListContentBinding keItemListContentBinding1 = (KeItemListContentBinding)i.bind(linearLayout0.getChildAt(textListItem0.getFocused()));
                    if(keItemListContentBinding1 != null) {
                        KeditorEditText keditorEditText0 = keItemListContentBinding1.keListItemContent;
                        if(keditorEditText0 != null) {
                            keditorEditText0.setText(textListItemContent0.getText());
                            keditorEditText0.setSelection(Math.max(keditorEditText0.textLength() - v3, 0), Math.max(keditorEditText0.textLength() - v3, 0));
                            keditorEditText0.requestFocus();
                        }
                    }
                }
                textListItemSpec0.removeItemView(view0, textListItem0, keItemListContentBinding0.getIndex());
            }
        }
        return false;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void bind(KeditorItem keditorItem0, View view0) {
        if(keditorItem0 instanceof TextListItem && view0 != null) {
            W w0 = i.bind(view0);
            A.checkNotNull(w0);
            A.checkNotNullExpressionValue(((KeItemListBinding)w0).keListItems, "keListItems");
            this.getMenuBinding().setListItem(((TextListItem)keditorItem0));
            this.getMenuBinding().setTextMenuListener(new TextMenuClickListener(keditorItem0, ((KeItemListBinding)w0).keListItems) {
                final KeditorItem $item;
                final LinearLayout $listLayout;

                {
                    TextListItemSpec.this = textListItemSpec0;
                    this.$item = keditorItem0;
                    this.$listLayout = linearLayout0;
                    super();
                }

                private final void listToParagraphItem(TextListItem textListItem0) {
                    int v = TextListItemSpec.this.indexOf(textListItem0);
                    SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
                    textListItem0.die();
                    int v1 = 0;
                    for(Object object0: textListItem0.getItems()) {
                        if(v1 < 0) {
                            h0.throwIndexOverflow();
                        }
                        if(v1 != 0) {
                            spannableStringBuilder0.append("\n");
                            int v2 = spannableStringBuilder0.length();
                            SpanUtil.INSTANCE.clearSpan(spannableStringBuilder0, v2 - 1, 1);
                        }
                        spannableStringBuilder0.append(((TextListItemContent)object0).getText());
                        ++v1;
                    }
                    ParagraphItem paragraphItem0 = new ParagraphItem(spannableStringBuilder0, true, false, 4, null);
                    paragraphItem0.setSelectionStart(spannableStringBuilder0.length());
                    paragraphItem0.setSelectionEnd(paragraphItem0.getSelectionStart());
                    paragraphItem0.setParagraphStyle(ParagraphStyle.ParagraphStyle5);
                    ReplaceItems viewRequest$ReplaceItems0 = new ReplaceItems(v, f0.listOf(paragraphItem0), v, false, 8, null);
                    KeEvent.INSTANCE.postInScope(viewRequest$ReplaceItems0);
                    Keditor.clickEvent$default(Keditor.INSTANCE, "textlist-toolbar", "remove", null, 4, null);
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
                    DefaultImpls.onBlockQuoteTypeClicked(this, s);
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onBoldClicked() {
                    com.kakao.keditor.plugin.itemspec.textlist.TextListItemSpec.bind.1.onBoldClicked.1 textListItemSpec$bind$1$onBoldClicked$10 = new l() {
                        final KeditorItem $item;

                        {
                            this.$item = keditorItem0;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((KeditorEditText)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(KeditorEditText keditorEditText0) {
                            A.checkNotNullParameter(keditorEditText0, "it");
                            SetStyle setStyle0 = new SetStyle(Bold.INSTANCE);
                            setStyle0.setFocusedItem(this.$item);
                            ParagraphPluginExtKt.handleCommonTextRenderingRequest(keditorEditText0, setStyle0);
                        }
                    };
                    TextListItemSpec.this.findItemContent(this.$listLayout, textListItemSpec$bind$1$onBoldClicked$10);
                    Keditor.clickEvent$default(Keditor.INSTANCE, "textlist-toolbar", "bold", null, 4, null);
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onColorPickerClicked(ColorType colorType0, int v) {
                    TextForegroundColor overlayCategory$TextForegroundColor0 = v == 0 ? TextForegroundColor.INSTANCE : TextBackgroundColor.INSTANCE;
                    if(A.areEqual(TextListItemSpec.this.getMenuBinding().getActiveOverlayCategory(), overlayCategory$TextForegroundColor0)) {
                        TextListItemSpec.this.getMenuBinding().setActiveOverlayCategory(null);
                        KeEvent.INSTANCE.postInScope(HideSoftInputOverlay.INSTANCE);
                    }
                    else {
                        Context context0 = TextListItemSpec.this.getMenuBinding().getRoot().getContext();
                        A.checkNotNullExpressionValue(context0, "getContext(...)");
                        ShowSoftInputOverlay toolbarRequest$ShowSoftInputOverlay0 = new ShowSoftInputOverlay(new ColorPickerOverlayMenu(context0, null, 0, 0, colorType0, new ToolbarOverlayMenuClickedListener(TextListItemSpec.this, this.$listLayout, this.$item) {
                            final KeditorItem $item;
                            final LinearLayout $listLayout;
                            final int $target;

                            {
                                this.$target = v;
                                TextListItemSpec.this = textListItemSpec0;
                                this.$listLayout = linearLayout0;
                                this.$item = keditorItem0;
                                super();
                            }

                            public void onOverlayMenuClicked(ColorType colorType0) {
                                A.checkNotNullParameter(colorType0, "colorType");
                                int v = Color.parseColor(colorType0.getColorCode());
                                int v1 = this.$target;
                                if(v1 == 0) {
                                    TextListItemSpec.this.getMenuBinding().setTextColor(colorType0);
                                    com.kakao.keditor.plugin.itemspec.textlist.TextListItemSpec.bind.1.onColorPickerClicked.overlay.1.onOverlayMenuClicked.1 textListItemSpec$bind$1$onColorPickerClicked$overlay$1$onOverlayMenuClicked$10 = new l(this.$item) {
                                        final int $colorCode;
                                        final KeditorItem $item;

                                        {
                                            this.$colorCode = v;
                                            this.$item = keditorItem0;
                                            super(1);
                                        }

                                        @Override  // U7.l
                                        public Object invoke(Object object0) {
                                            this.invoke(((KeditorEditText)object0));
                                            return L.INSTANCE;
                                        }

                                        public final void invoke(KeditorEditText keditorEditText0) {
                                            A.checkNotNullParameter(keditorEditText0, "it");
                                            SetTextColor setTextColor0 = new SetTextColor(this.$colorCode);
                                            setTextColor0.setFocusedItem(this.$item);
                                            ParagraphPluginExtKt.handleCommonTextRenderingRequest(keditorEditText0, setTextColor0);
                                        }
                                    };
                                    TextListItemSpec.this.findItemContent(this.$listLayout, textListItemSpec$bind$1$onColorPickerClicked$overlay$1$onOverlayMenuClicked$10);
                                }
                                else if(v1 == 1) {
                                    TextListItemSpec.this.getMenuBinding().setTextBackgroundColor(colorType0);
                                    com.kakao.keditor.plugin.itemspec.textlist.TextListItemSpec.bind.1.onColorPickerClicked.overlay.1.onOverlayMenuClicked.2 textListItemSpec$bind$1$onColorPickerClicked$overlay$1$onOverlayMenuClicked$20 = new l(this.$item) {
                                        final int $colorCode;
                                        final KeditorItem $item;

                                        {
                                            this.$colorCode = v;
                                            this.$item = keditorItem0;
                                            super(1);
                                        }

                                        @Override  // U7.l
                                        public Object invoke(Object object0) {
                                            this.invoke(((KeditorEditText)object0));
                                            return L.INSTANCE;
                                        }

                                        public final void invoke(KeditorEditText keditorEditText0) {
                                            A.checkNotNullParameter(keditorEditText0, "it");
                                            SetTextBackgroundColor setTextBackgroundColor0 = new SetTextBackgroundColor(this.$colorCode);
                                            setTextBackgroundColor0.setFocusedItem(this.$item);
                                            ParagraphPluginExtKt.handleCommonTextRenderingRequest(keditorEditText0, setTextBackgroundColor0);
                                        }
                                    };
                                    TextListItemSpec.this.findItemContent(this.$listLayout, textListItemSpec$bind$1$onColorPickerClicked$overlay$1$onOverlayMenuClicked$20);
                                }
                                KeEvent.INSTANCE.postInScope(HideSoftInputOverlay.INSTANCE);
                                TextListItemSpec.this.getMenuBinding().setActiveOverlayCategory(null);
                            }

                            @Override  // com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuClickedListener
                            public void onOverlayMenuClicked(Object object0) {
                                this.onOverlayMenuClicked(((ColorType)object0));
                            }
                        }, 14, null), overlayCategory$TextForegroundColor0, false, 4, null);
                        KeEvent.INSTANCE.postInScope(toolbarRequest$ShowSoftInputOverlay0);
                        TextListItemSpec.this.getMenuBinding().setActiveOverlayCategory(overlayCategory$TextForegroundColor0);
                    }
                    Keditor.clickEvent$default(Keditor.INSTANCE, "textlist-toolbar", (v == 0 ? "colorPalette" : "backColorPalette"), null, 4, null);
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onFontStyleClicked(FontStyle fontStyle0) {
                    A.checkNotNullParameter(fontStyle0, "fontStyle");
                    com.kakao.keditor.toolbar.category.OverlayCategory.FontStyle overlayCategory$FontStyle0 = com.kakao.keditor.toolbar.category.OverlayCategory.FontStyle.INSTANCE;
                    if(A.areEqual(TextListItemSpec.this.getMenuBinding().getActiveOverlayCategory(), overlayCategory$FontStyle0)) {
                        TextListItemSpec.this.getMenuBinding().setActiveOverlayCategory(null);
                        KeEvent.INSTANCE.postInScope(HideSoftInputOverlay.INSTANCE);
                    }
                    else {
                        Context context0 = TextListItemSpec.this.getMenuBinding().getRoot().getContext();
                        A.checkNotNullExpressionValue(context0, "getContext(...)");
                        ShowSoftInputOverlay toolbarRequest$ShowSoftInputOverlay0 = new ShowSoftInputOverlay(new FontStyleOverlayMenu(context0, null, 0, 0, fontStyle0, new ToolbarOverlayMenuClickedListener(this.$listLayout, this.$item) {
                            final KeditorItem $item;
                            final LinearLayout $listLayout;

                            {
                                TextListItemSpec.this = textListItemSpec0;
                                this.$listLayout = linearLayout0;
                                this.$item = keditorItem0;
                                super();
                            }

                            public void onOverlayMenuClicked(FontStyle fontStyle0) {
                                A.checkNotNullParameter(fontStyle0, "fontStyle");
                                TextListItemSpec.this.getMenuBinding().setFontStyle(fontStyle0);
                                com.kakao.keditor.plugin.itemspec.textlist.TextListItemSpec.bind.1.onFontStyleClicked.overlay.1.onOverlayMenuClicked.1 textListItemSpec$bind$1$onFontStyleClicked$overlay$1$onOverlayMenuClicked$10 = new l(TextListItemSpec.this, this.$item) {
                                    final FontStyle $fontStyle;
                                    final KeditorItem $item;

                                    {
                                        this.$fontStyle = fontStyle0;
                                        TextListItemSpec.this = textListItemSpec0;
                                        this.$item = keditorItem0;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke(((KeditorEditText)object0));
                                        return L.INSTANCE;
                                    }

                                    public final void invoke(KeditorEditText keditorEditText0) {
                                        A.checkNotNullParameter(keditorEditText0, "it");
                                        Context context0 = TextListItemSpec.this.getMenuBinding().getRoot().getContext();
                                        A.checkNotNullExpressionValue(context0, "getContext(...)");
                                        Typeface typeface0 = this.$fontStyle.getTypeface(context0);
                                        SetFont setFont0 = new SetFont(this.$fontStyle.getFamilyName(), typeface0);
                                        setFont0.setFocusedItem(this.$item);
                                        ParagraphPluginExtKt.handleCommonTextRenderingRequest(keditorEditText0, setFont0);
                                    }
                                };
                                TextListItemSpec.this.findItemContent(this.$listLayout, textListItemSpec$bind$1$onFontStyleClicked$overlay$1$onOverlayMenuClicked$10);
                                KeEvent.INSTANCE.postInScope(HideSoftInputOverlay.INSTANCE);
                                TextListItemSpec.this.getMenuBinding().setActiveOverlayCategory(null);
                                Context context0 = TextListItemSpec.this.getMenuBinding().getRoot().getContext();
                                A.checkNotNullExpressionValue(context0, "getContext(...)");
                                String s = fontStyle0.getDescription(context0);
                                Keditor.INSTANCE.clickEvent("textlist-toolbar", "font", s);
                            }

                            @Override  // com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuClickedListener
                            public void onOverlayMenuClicked(Object object0) {
                                this.onOverlayMenuClicked(((FontStyle)object0));
                            }
                        }, 14, null), overlayCategory$FontStyle0, false, 4, null);
                        KeEvent.INSTANCE.postInScope(toolbarRequest$ShowSoftInputOverlay0);
                        TextListItemSpec.this.getMenuBinding().setActiveOverlayCategory(overlayCategory$FontStyle0);
                    }
                    Keditor.clickEvent$default(Keditor.INSTANCE, "textlist-toolbar", "font", null, 4, null);
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onItalicClicked() {
                    com.kakao.keditor.plugin.itemspec.textlist.TextListItemSpec.bind.1.onItalicClicked.1 textListItemSpec$bind$1$onItalicClicked$10 = new l() {
                        final KeditorItem $item;

                        {
                            this.$item = keditorItem0;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((KeditorEditText)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(KeditorEditText keditorEditText0) {
                            A.checkNotNullParameter(keditorEditText0, "it");
                            SetStyle setStyle0 = new SetStyle(Italic.INSTANCE);
                            setStyle0.setFocusedItem(this.$item);
                            ParagraphPluginExtKt.handleCommonTextRenderingRequest(keditorEditText0, setStyle0);
                        }
                    };
                    TextListItemSpec.this.findItemContent(this.$listLayout, textListItemSpec$bind$1$onItalicClicked$10);
                    Keditor.clickEvent$default(Keditor.INSTANCE, "textlist-toolbar", "italic", null, 4, null);
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onLinkTextClicked() {
                    TextListItemSpec.this.findItemContent(this.$listLayout, com.kakao.keditor.plugin.itemspec.textlist.TextListItemSpec.bind.1.onLinkTextClicked.1.INSTANCE);
                    Keditor.clickEvent$default(Keditor.INSTANCE, "textlist-toolbar", "link", null, 4, null);

                    @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/kakao/keditor/widget/KeditorEditText;", "it", "Lkotlin/L;", "invoke", "(Lcom/kakao/keditor/widget/KeditorEditText;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    final class com.kakao.keditor.plugin.itemspec.textlist.TextListItemSpec.bind.1.onLinkTextClicked.1 extends Lambda implements l {
                        public static final com.kakao.keditor.plugin.itemspec.textlist.TextListItemSpec.bind.1.onLinkTextClicked.1 INSTANCE;

                        static {
                            com.kakao.keditor.plugin.itemspec.textlist.TextListItemSpec.bind.1.onLinkTextClicked.1.INSTANCE = new com.kakao.keditor.plugin.itemspec.textlist.TextListItemSpec.bind.1.onLinkTextClicked.1();
                        }

                        public com.kakao.keditor.plugin.itemspec.textlist.TextListItemSpec.bind.1.onLinkTextClicked.1() {
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((KeditorEditText)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(KeditorEditText keditorEditText0) {
                            A.checkNotNullParameter(keditorEditText0, "it");
                            ParagraphPluginExtKt.handleCommonTextRenderingRequest(keditorEditText0, SetTextLink.INSTANCE);
                        }
                    }

                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onListClicked() {
                }

                @Override  // com.kakao.keditor.plugin.itemspec.menulistener.TextMenuClickListener
                public void onListTypeClicked(String s) {
                    A.checkNotNullParameter(s, "listType");
                    ListType listType0 = ListType.Companion.getByName(s);
                    TextListItem textListItem0 = TextListItemSpec.this.getMenuBinding().getListItem();
                    if(A.areEqual(listType0.getStyle(), (textListItem0 == null ? null : textListItem0.getStyle()))) {
                        this.listToParagraphItem(((TextListItem)this.$item));
                        return;
                    }
                    int v = this.$listLayout.getChildCount();
                    for(int v1 = 0; v1 < v; ++v1) {
                        KeItemListContentBinding keItemListContentBinding0 = (KeItemListContentBinding)i.bind(this.$listLayout.getChildAt(v1));
                        if(keItemListContentBinding0 != null) {
                            keItemListContentBinding0.setType(listType0);
                        }
                        if(v1 == this.$listLayout.getChildCount() - 1) {
                            ((TextListItem)this.$item).setStyle(listType0.getStyle());
                            TextListItemSpec.this.getMenuBinding().setListItem(((TextListItem)this.$item));
                        }
                    }
                    Keditor.INSTANCE.clickEvent("textlist-toolbar", "style", s);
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
                    com.kakao.keditor.plugin.itemspec.textlist.TextListItemSpec.bind.1.onStrikeClicked.1 textListItemSpec$bind$1$onStrikeClicked$10 = new l() {
                        final KeditorItem $item;

                        {
                            this.$item = keditorItem0;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((KeditorEditText)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(KeditorEditText keditorEditText0) {
                            A.checkNotNullParameter(keditorEditText0, "it");
                            SetStyle setStyle0 = new SetStyle(Strikethrough.INSTANCE);
                            setStyle0.setFocusedItem(this.$item);
                            ParagraphPluginExtKt.handleCommonTextRenderingRequest(keditorEditText0, setStyle0);
                        }
                    };
                    TextListItemSpec.this.findItemContent(this.$listLayout, textListItemSpec$bind$1$onStrikeClicked$10);
                    Keditor.clickEvent$default(Keditor.INSTANCE, "textlist-toolbar", "strikethrough", null, 4, null);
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
                    com.kakao.keditor.plugin.itemspec.textlist.TextListItemSpec.bind.1.onUnderlineClicked.1 textListItemSpec$bind$1$onUnderlineClicked$10 = new l() {
                        final KeditorItem $item;

                        {
                            this.$item = keditorItem0;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((KeditorEditText)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(KeditorEditText keditorEditText0) {
                            A.checkNotNullParameter(keditorEditText0, "it");
                            SetStyle setStyle0 = new SetStyle(Underline.INSTANCE);
                            setStyle0.setFocusedItem(this.$item);
                            ParagraphPluginExtKt.handleCommonTextRenderingRequest(keditorEditText0, setStyle0);
                        }
                    };
                    TextListItemSpec.this.findItemContent(this.$listLayout, textListItemSpec$bind$1$onUnderlineClicked$10);
                    Keditor.clickEvent$default(Keditor.INSTANCE, "textlist-toolbar", "underline", null, 4, null);
                }
            });
        }
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ContextMenuHandler
    public void createContextMenu(Context context0) {
        A.checkNotNullParameter(context0, "context");
        W w0 = i.inflate(LayoutInflater.from(context0), this.getContextMenulayout(), null, false);
        ((KeToolbarListMenuBinding)w0).setActiveOverlayCategory(MorePlugin.INSTANCE);
        A.checkNotNullExpressionValue(w0, "apply(...)");
        this.setMenuBinding(((KeToolbarListMenuBinding)w0));
        View view0 = this.getMenuBinding().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        this.setContextMenuLayoutView(view0);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem createKeditorItem() {
        return this.createKeditorItem();
    }

    public TextListItem createKeditorItem() {
        return TextListItem.Companion.newInstance(true);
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

    private final void findItemContent(LinearLayout linearLayout0, l l0) {
        int v = linearLayout0.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            KeItemListContentBinding keItemListContentBinding0 = (KeItemListContentBinding)i.bind(linearLayout0.getChildAt(v1));
            if(keItemListContentBinding0 != null && (keItemListContentBinding0.keListItemContent != null && keItemListContentBinding0.keListItemContent.hasFocus())) {
                A.checkNotNullExpressionValue(keItemListContentBinding0.keListItemContent, "keListItemContent");
                l0.invoke(keItemListContentBinding0.keListItemContent);
            }
        }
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

    public final KeToolbarListMenuBinding getMenuBinding() {
        KeToolbarListMenuBinding keToolbarListMenuBinding0 = this.menuBinding;
        if(keToolbarListMenuBinding0 != null) {
            return keToolbarListMenuBinding0;
        }
        A.throwUninitializedPropertyAccessException("menuBinding");
        return null;
    }

    public final int getPlaceholderRes() {
        return this.placeholderRes;
    }

    private final boolean isInputEnter(CharSequence charSequence0, int v) {
        return T.contains$default(charSequence0, "\n", false, 2, null);
    }

    private final boolean isInputEnterWithBlank(CharSequence charSequence0) {
        return T.isBlank(new Regex("\n").replace(charSequence0, ""));
    }

    private final boolean isLastIndex(List list0, int v) {
        return v == h0.getLastIndex(list0);
    }

    @Override  // com.kakao.keditor.plugin.HasItemDecoration
    public a1 itemDecoration() {
        return TextListItemDecoration.INSTANCE;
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
        KeToolbarListMenuBinding keToolbarListMenuBinding0 = this.getMenuBinding();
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
        keToolbarListMenuBinding0.setIsActiveBold(z);
        KeToolbarListMenuBinding keToolbarListMenuBinding1 = this.getMenuBinding();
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
        keToolbarListMenuBinding1.setIsActiveItalic(z2);
        KeToolbarListMenuBinding keToolbarListMenuBinding2 = this.getMenuBinding();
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
        keToolbarListMenuBinding2.setIsActiveUnderLine(z3);
        KeToolbarListMenuBinding keToolbarListMenuBinding3 = this.getMenuBinding();
        Iterable iterable3 = itemSpecRequest$TextSelectionChanged0.getSpans();
        if(!(iterable3 instanceof Collection) || !((Collection)iterable3).isEmpty()) {
            for(Object object3: iterable3) {
                if(((CharacterStyle)object3) instanceof KeStrikethroughSpan) {
                    z4 = true;
                    break;
                }
            }
        }
        keToolbarListMenuBinding3.setIsActiveStrike(z4);
        KeToolbarListMenuBinding keToolbarListMenuBinding4 = this.getMenuBinding();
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
        keToolbarListMenuBinding4.setIsActiveLink(z1);
        KeToolbarListMenuBinding keToolbarListMenuBinding5 = this.getMenuBinding();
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
        keToolbarListMenuBinding5.setFontStyle(fontStyle0);
        KeToolbarListMenuBinding keToolbarListMenuBinding6 = this.getMenuBinding();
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
        keToolbarListMenuBinding6.setTextColor(colorType0);
        KeToolbarListMenuBinding keToolbarListMenuBinding7 = this.getMenuBinding();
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
        keToolbarListMenuBinding7.setTextBackgroundColor(colorType1);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public void onItemBound(View view0, KeditorItem keditorItem0, int v, KeditorState keditorState0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(keditorItem0, "item");
        A.checkNotNullParameter(keditorState0, "editorState");
        KeItemListBinding keItemListBinding0 = (KeItemListBinding)i.bind(view0);
        if(keItemListBinding0 != null) {
            LinearLayout linearLayout0 = keItemListBinding0.keListItems;
            if(linearLayout0 != null) {
                linearLayout0.removeAllViews();
                int v1 = ((TextListItem)keditorItem0).getItems().size();
                for(int v2 = 0; v2 < v1; ++v2) {
                    KeditorEditText keditorEditText0 = this.addItemView(view0, ((TextListItem)keditorItem0), ((TextListItemContent)((TextListItem)keditorItem0).getItems().get(v2)), v2, v);
                    if(keditorEditText0 != null && ((TextListItem)keditorItem0).getFocused() == v2 && !IntStandardKt.containsFlag(keditorState0.getState(), 2) && !IntStandardKt.containsFlag(keditorState0.getState(), 4)) {
                        keditorEditText0.setSelection(keditorEditText0.textLength(), keditorEditText0.textLength());
                        EditTextStandardKt.restoreFocus(keditorEditText0, ((TextItem)keditorItem0));
                    }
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
        KeItemListBinding keItemListBinding0 = (KeItemListBinding)i.bind(view0);
        if(keItemListBinding0 != null) {
            TextListItem textListItem0 = null;
            LinearLayout linearLayout0 = keItemListBinding0.keListItems;
            if(linearLayout0 != null) {
                if(viewRequest0 instanceof ScrollToSpecificTextIndex) {
                    KeItemListContentBinding keItemListContentBinding0 = (KeItemListContentBinding)i.bind(linearLayout0.getChildAt(((ScrollToSpecificTextIndex)viewRequest0).getInnerItemIndex()));
                    if(keItemListContentBinding0 != null) {
                        KeditorEditText keditorEditText0 = keItemListContentBinding0.keListItemContent;
                        if(keditorEditText0 != null) {
                            A.checkNotNull(keditorEditText0);
                            this.renderEditTextScrollToOffset(keditorEditText0, ((ScrollToSpecificTextIndex)viewRequest0).getOffset());
                        }
                    }
                }
                else if(viewRequest0 instanceof ReplaceText) {
                    GrammarCheckTextItem grammarCheckTextItem0 = ((ReplaceText)viewRequest0).getItem();
                    if(grammarCheckTextItem0 instanceof TextListItem) {
                        textListItem0 = (TextListItem)grammarCheckTextItem0;
                    }
                    if(textListItem0 != null) {
                        TextListItemContent textListItemContent0 = (TextListItemContent)s0.getOrNull(textListItem0.getItems(), ((ReplaceText)viewRequest0).getInnerIndex());
                        if(textListItemContent0 != null) {
                            SpannableStringBuilder spannableStringBuilder0 = textListItemContent0.getText();
                            if(spannableStringBuilder0 != null) {
                                spannableStringBuilder0.replace(((ReplaceText)viewRequest0).getStart(), ((ReplaceText)viewRequest0).getEnd(), ((ReplaceText)viewRequest0).getChangeText());
                            }
                        }
                    }
                }
                else if(viewRequest0 instanceof HighlightGrammarError) {
                    GrammarCheckTextItem grammarCheckTextItem1 = ((HighlightGrammarError)viewRequest0).getGrammarError().getItem();
                    if(grammarCheckTextItem1 instanceof TextListItem) {
                        textListItem0 = (TextListItem)grammarCheckTextItem1;
                    }
                    if(textListItem0 != null) {
                        TextListItemContent textListItemContent1 = (TextListItemContent)s0.getOrNull(textListItem0.getItems(), ((HighlightGrammarError)viewRequest0).getGrammarError().getItemInnerIndex());
                        if(textListItemContent1 != null) {
                            textListItem0.setKeGrammarSpan(textListItemContent1.getText(), ((HighlightGrammarError)viewRequest0).getGrammarError().getStartIndex(), ((HighlightGrammarError)viewRequest0).getGrammarError().getLength(), ((HighlightGrammarError)viewRequest0).isFocused(), ((HighlightGrammarError)viewRequest0).getOnClickAction(), Keditor.INSTANCE.getContext());
                            RefreshPosition viewRequest$RefreshPosition0 = new RefreshPosition(this.indexOf(textListItem0));
                            KeEvent.INSTANCE.postInScope(viewRequest$RefreshPosition0);
                        }
                    }
                }
                else if(viewRequest0 instanceof ClearGrammarError) {
                    GrammarCheckTextItem grammarCheckTextItem2 = ((ClearGrammarError)viewRequest0).getGrammarError().getItem();
                    if(grammarCheckTextItem2 instanceof TextListItem) {
                        textListItem0 = (TextListItem)grammarCheckTextItem2;
                    }
                    if(textListItem0 != null) {
                        TextListItemContent textListItemContent2 = (TextListItemContent)s0.getOrNull(textListItem0.getItems(), ((ClearGrammarError)viewRequest0).getGrammarError().getItemInnerIndex());
                        if(textListItemContent2 != null) {
                            textListItem0.clearKeGrammarSpansIn(textListItemContent2.getText(), ((ClearGrammarError)viewRequest0).getGrammarError().getStartIndex(), ((ClearGrammarError)viewRequest0).getGrammarError().getLength());
                            RefreshPosition viewRequest$RefreshPosition1 = new RefreshPosition(this.indexOf(textListItem0));
                            KeEvent.INSTANCE.postInScope(viewRequest$RefreshPosition1);
                        }
                    }
                }
            }
        }
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemViewHandler
    public View onViewCreated(ViewGroup viewGroup0, LayoutInflater layoutInflater0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(layoutInflater0, "layoutInflater");
        View view0 = ((KeItemListBinding)i.inflate(layoutInflater0, this.getLayout(), viewGroup0, false)).getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    private final void removeItemView(View view0, TextListItem textListItem0, int v) {
        KeItemListBinding keItemListBinding0 = (KeItemListBinding)i.bind(view0);
        LinearLayout linearLayout0 = keItemListBinding0 == null ? null : keItemListBinding0.keListItems;
        if(linearLayout0 != null) {
            linearLayout0.removeViewAt(v);
            this.updateItemViewIndices(view0, textListItem0);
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

    public final void setMenuBinding(KeToolbarListMenuBinding keToolbarListMenuBinding0) {
        A.checkNotNullParameter(keToolbarListMenuBinding0, "<set-?>");
        this.menuBinding = keToolbarListMenuBinding0;
    }

    public final void setPlaceholderRes(int v) {
        this.placeholderRes = v;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public Item toCdmItem(KeditorItem keditorItem0) {
        return this.toCdmItem(((TextListItem)keditorItem0));
    }

    public Item toCdmItem(TextListItem textListItem0) {
        A.checkNotNullParameter(textListItem0, "item");
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        linkedHashMap0.put("style", textListItem0.getValueOrBypass("style", textListItem0.getStyle()));
        Item cDM$Item0 = new Item("list", linkedHashMap0, null, 4, null);
        Iterable iterable0 = textListItem0.getItems();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(TextListItemContentSpec.INSTANCE.convertToCdmItem(((TextListItemContent)object0)));
        }
        cDM$Item0.setChildren(s0.toMutableList(arrayList0));
        return cDM$Item0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        return this.toKeditorItem(context0, cDM$Item0, map0);
    }

    public TextListItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(cDM$Item0, "item");
        A.checkNotNullParameter(map0, "attr");
        TextListItem textListItem0 = new TextListItem(false);
        textListItem0.setStyle(this.popValueOrDefault(map0, "style", ListType.DECIMAL.getStyle(), true));
        List list0 = cDM$Item0.getChildren();
        if(list0 != null) {
            for(Object object0: list0) {
                textListItem0.getItems().add(TextListItemContentSpec.INSTANCE.convertToKeditorItem(context0, ((Item)object0)));
            }
        }
        return textListItem0;
    }

    private final void updateItemViewIndices(View view0, TextListItem textListItem0) {
        KeItemListBinding keItemListBinding0 = (KeItemListBinding)i.bind(view0);
        LinearLayout linearLayout0 = keItemListBinding0 == null ? null : keItemListBinding0.keListItems;
        if(linearLayout0 != null) {
            int v = textListItem0.getItems().size();
            for(int v1 = 0; v1 < v && linearLayout0.getChildAt(v1) != null; ++v1) {
                KeItemListContentBinding keItemListContentBinding0 = (KeItemListContentBinding)i.bind(linearLayout0.getChildAt(v1));
                if(keItemListContentBinding0 != null) {
                    keItemListContentBinding0.setIndex(v1);
                }
                if(v1 == 0 && keItemListContentBinding0 != null) {
                    KeditorEditText keditorEditText0 = keItemListContentBinding0.keListItemContent;
                    if(keditorEditText0 != null) {
                        keditorEditText0.setHint(this.placeholderRes);
                    }
                }
            }
        }
    }
}

