package com.kakao.keditor.plugin.pluginspec.grammarcheck;

import U7.a;
import U7.l;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.z1;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.event.EventFlow;
import com.kakao.keditor.plugin.ActivityResultHandler;
import com.kakao.keditor.plugin.EditorSupporter;
import com.kakao.keditor.plugin.KeditorPluginType;
import com.kakao.keditor.plugin.PickerOpener.IntentLauncher;
import com.kakao.keditor.plugin.PickerOpener;
import com.kakao.keditor.plugin.PickerResultHandler;
import com.kakao.keditor.plugin.PickerSupporter;
import com.kakao.keditor.plugin.R.drawable;
import com.kakao.keditor.plugin.R.id;
import com.kakao.keditor.plugin.R.string;
import com.kakao.keditor.plugin.itemspec.ItemSpecs;
import com.kakao.keditor.plugin.itemspec.grammarcheck.GrammarCheckResponse;
import com.kakao.keditor.plugin.itemspec.paragraph.GrammarCheckTextItem;
import com.kakao.keditor.plugin.pluginspec.PluginSpec.DefaultImpls;
import com.kakao.keditor.plugin.pluginspec.PluginSpec;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuItem;
import com.kakao.keditor.util.eventbus.PluginSpecRequest;
import com.kakao.keditor.widget.KeditorEditText;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import l.w;

@KeditorPluginType(type = "grammar_check")
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u001F\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\bH\u0016\u00A2\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\r\u001A\u00020\nH\u0016\u00A2\u0006\u0004\b\r\u0010\u0005J\u000F\u0010\u000F\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0017\u0010\u0013\u001A\u00020\n2\u0006\u0010\u0012\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001A\u00020\u00158\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001A\u0004\b\u0018\u0010\u0019\"\u0004\b\u001A\u0010\u001BR*\u0010\u001E\u001A\n\u0012\u0004\u0012\u00020\u001D\u0018\u00010\u001C8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u001E\u0010\u001F\u001A\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010%\u001A\u0004\u0018\u00010$8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b%\u0010&\u001A\u0004\b\'\u0010(\"\u0004\b)\u0010*R$\u0010+\u001A\u0004\u0018\u00010\u00158\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b+\u0010,\u001A\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00101\u001A\u0004\u0018\u00010\u00158\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b1\u0010,\u001A\u0004\b2\u0010.\"\u0004\b3\u00100R$\u0010\t\u001A\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\t\u00104\u001A\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010:\u001A\u0004\u0018\u0001098\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b:\u0010;\u001A\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010\u000F\u001A\u00020\u000E8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u000F\u0010@\u001A\u0004\bA\u0010\u0010\"\u0004\bB\u0010CR$\u0010E\u001A\u0004\u0018\u00010D8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bE\u0010F\u001A\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010K\u001A\u00020\u00158\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bK\u0010\u0017\u001A\u0004\bL\u0010\u0019\"\u0004\bM\u0010\u001BR$\u0010O\u001A\u0004\u0018\u00010N8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bO\u0010P\u001A\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010V\u001A\u0004\u0018\u00010U8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bV\u0010W\u001A\u0004\bX\u0010Y\"\u0004\bZ\u0010[\u00A8\u0006\\"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarCheckPluginSpec;", "Lcom/kakao/keditor/plugin/pluginspec/PluginSpec;", "Lcom/kakao/keditor/plugin/PickerSupporter;", "Lcom/kakao/keditor/plugin/ActivityResultHandler;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "itemSpecs", "Lkotlin/L;", "initPluginSpec", "(Landroid/content/Context;Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;)V", "runIconClick", "", "addToolbarOverlayMenu", "()Z", "Ll/w;", "activity", "startGrammarCheck", "(Ll/w;)V", "", "editorId", "I", "getEditorId", "()I", "setEditorId", "(I)V", "", "", "itemSpecKeys", "Ljava/util/List;", "getItemSpecKeys", "()Ljava/util/List;", "setItemSpecKeys", "(Ljava/util/List;)V", "Landroid/view/View;", "contextMenuIcon", "Landroid/view/View;", "getContextMenuIcon", "()Landroid/view/View;", "setContextMenuIcon", "(Landroid/view/View;)V", "contextMenuResource", "Ljava/lang/Integer;", "getContextMenuResource", "()Ljava/lang/Integer;", "setContextMenuResource", "(Ljava/lang/Integer;)V", "contextMenuDescription", "getContextMenuDescription", "setContextMenuDescription", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "getItemSpecs", "()Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "setItemSpecs", "(Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;)V", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "toolbarOverlayMenuItem", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "getToolbarOverlayMenuItem", "()Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "setToolbarOverlayMenuItem", "(Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;)V", "Z", "getAddToolbarOverlayMenu", "setAddToolbarOverlayMenu", "(Z)V", "Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarChecker;", "grammarChecker", "Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarChecker;", "getGrammarChecker", "()Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarChecker;", "setGrammarChecker", "(Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarChecker;)V", "pickerRequestCode", "getPickerRequestCode", "setPickerRequestCode", "Lcom/kakao/keditor/plugin/PickerOpener;", "pickerOpener", "Lcom/kakao/keditor/plugin/PickerOpener;", "getPickerOpener", "()Lcom/kakao/keditor/plugin/PickerOpener;", "setPickerOpener", "(Lcom/kakao/keditor/plugin/PickerOpener;)V", "Lcom/kakao/keditor/plugin/PickerResultHandler;", "pickerResultHandler", "Lcom/kakao/keditor/plugin/PickerResultHandler;", "getPickerResultHandler", "()Lcom/kakao/keditor/plugin/PickerResultHandler;", "setPickerResultHandler", "(Lcom/kakao/keditor/plugin/PickerResultHandler;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class GrammarCheckPluginSpec implements ActivityResultHandler, PickerSupporter, PluginSpec {
    private boolean addToolbarOverlayMenu;
    private Integer contextMenuDescription;
    private View contextMenuIcon;
    private Integer contextMenuResource;
    private int editorId;
    private GrammarChecker grammarChecker;
    private List itemSpecKeys;
    private ItemSpecs itemSpecs;
    private PickerOpener pickerOpener;
    private int pickerRequestCode;
    private PickerResultHandler pickerResultHandler;
    private ToolbarOverlayMenuItem toolbarOverlayMenuItem;

    public GrammarCheckPluginSpec() {
        super();
        int v;
        this.itemSpecKeys = h0.emptyList();
        this.toolbarOverlayMenuItem = new ToolbarOverlayMenuItem(id.ke_overlay_grammar, drawable.btn_grammar_wordcheck, string.grammar, string.grammar, null, 16, null);
        this.addToolbarOverlayMenu = true;
        GrammarChecker grammarChecker0 = this.grammarChecker;
        if(grammarChecker0 == null) {
            v = 0;
        }
        else {
            Integer integer0 = grammarChecker0.getRequestCode();
            v = integer0 == null ? 0 : ((int)integer0);
        }
        this.pickerRequestCode = v;
        this.pickerOpener = new com.kakao.keditor.plugin.pluginspec.grammarcheck.GrammarCheckPluginSpec.pickerOpener.1();
        this.pickerResultHandler = new PickerResultHandler() {
            {
                GrammarCheckPluginSpec.this = grammarCheckPluginSpec0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.PickerResultHandler
            public void onPickerResult(int v, Intent intent0) {
                if(v != -1) {
                    return;
                }
                boolean z = false;
                GrammarChecker grammarChecker0 = GrammarCheckPluginSpec.this.getGrammarChecker();
                if(grammarChecker0 != null) {
                    if(intent0 != null) {
                        z = intent0.getBooleanExtra("grammar_checked_all", false);
                    }
                    grammarChecker0.onGrammarCheckerClosed(z, new a() {
                        {
                            GrammarCheckPluginSpec.this = grammarCheckPluginSpec0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            KeditorView keditorView0 = GrammarCheckPluginSpec.this.findKeditorView();
                            if(keditorView0 != null) {
                                Context context0 = keditorView0.getContext();
                                A.checkNotNullExpressionValue(context0, "getContext(...)");
                                String s = new GrammarCheckRepository(context0).getSavedCDMJson();
                                if(s == null) {
                                    s = "";
                                }
                                keditorView0.loadWithKeepOriginal(s);
                            }
                        }
                    });
                }
            }
        };

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001A\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarCheckPluginSpec$pickerOpener$1", "Lcom/kakao/keditor/plugin/PickerOpener$IntentLauncher;", "Ll/w;", "activity", "Landroid/content/Intent;", "getPickerIntent", "(Ll/w;)Landroid/content/Intent;", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public final class com.kakao.keditor.plugin.pluginspec.grammarcheck.GrammarCheckPluginSpec.pickerOpener.1 extends IntentLauncher {
            public com.kakao.keditor.plugin.pluginspec.grammarcheck.GrammarCheckPluginSpec.pickerOpener.1() {
                super();
            }

            @Override  // com.kakao.keditor.plugin.PickerOpener$IntentLauncher
            public Intent getPickerIntent(w w0) {
                A.checkNotNullParameter(w0, "activity");
                return new Intent(w0, GrammarCheckActivity.class);
            }
        }

    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public boolean addToolbarOverlayMenu() {
        return this.addToolbarOverlayMenu;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public View createIconForContextMenu(Context context0) {
        return DefaultImpls.createIconForContextMenu(this, context0);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public List createKeditorItems(int v) {
        return DefaultImpls.createKeditorItems(this, v);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public Activity findActivity() {
        return DefaultImpls.findActivity(this);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public KeditorView findKeditorView() {
        return DefaultImpls.findKeditorView(this);
    }

    public final boolean getAddToolbarOverlayMenu() {
        return this.addToolbarOverlayMenu;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public Integer getContextMenuDescription() {
        return this.contextMenuDescription;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public View getContextMenuIcon() {
        return this.contextMenuIcon;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public Integer getContextMenuResource() {
        return this.contextMenuResource;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public int getEditorId() {
        return this.editorId;
    }

    public final GrammarChecker getGrammarChecker() {
        return this.grammarChecker;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public z1 getHolder(View view0) {
        return DefaultImpls.getHolder(this, view0);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public KeditorItem getItem(int v) {
        return DefaultImpls.getItem(this, v);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public KeditorItem getItem(View view0) {
        return DefaultImpls.getItem(this, view0);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public List getItemSpecKeys() {
        return this.itemSpecKeys;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public ItemSpecs getItemSpecs() {
        return this.itemSpecs;
    }

    @Override  // com.kakao.keditor.plugin.PickerSupporter
    public PickerOpener getPickerOpener() {
        return this.pickerOpener;
    }

    @Override  // com.kakao.keditor.plugin.PickerSupporter
    public int getPickerRequestCode() {
        return this.pickerRequestCode;
    }

    @Override  // com.kakao.keditor.plugin.PickerSupporter
    public PickerResultHandler getPickerResultHandler() {
        return this.pickerResultHandler;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public Integer getPosition(View view0) {
        return DefaultImpls.getPosition(this, view0);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public ToolbarOverlayMenuItem getToolbarOverlayMenuItem() {
        return this.toolbarOverlayMenuItem;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public boolean hasItemSpec(String s) {
        return DefaultImpls.hasItemSpec(this, s);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public L ifFoundItem(View view0, l l0) {
        return DefaultImpls.ifFoundItem(this, view0, l0);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public L ifFoundPosition(View view0, l l0) {
        return DefaultImpls.ifFoundPosition(this, view0, l0);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public int indexOf(KeditorItem keditorItem0) {
        return DefaultImpls.indexOf(this, keditorItem0);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void initPluginSpec(Context context0, ItemSpecs itemSpecs0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(itemSpecs0, "itemSpecs");
        if(this.grammarChecker == null) {
            throw new Exception("[" + this + "] KeditorPlugin must have grammarChecker");
        }
        DefaultImpls.initPluginSpec(this, context0, itemSpecs0);
    }

    @Override  // com.kakao.keditor.plugin.ActivityResultHandler
    public void onActivityResult(int v, int v1, Intent intent0) {
        com.kakao.keditor.plugin.ActivityResultHandler.DefaultImpls.onActivityResult(this, v, v1, intent0);
    }

    @Override  // com.kakao.keditor.plugin.ActivityResultHandler
    public L onEditorActivityResult(EditorSupporter editorSupporter0, int v, Intent intent0) {
        return com.kakao.keditor.plugin.ActivityResultHandler.DefaultImpls.onEditorActivityResult(this, editorSupporter0, v, intent0);
    }

    @Override  // com.kakao.keditor.plugin.ActivityResultHandler
    public L onPickerActivityResult(PickerSupporter pickerSupporter0, int v, Intent intent0) {
        return com.kakao.keditor.plugin.ActivityResultHandler.DefaultImpls.onPickerActivityResult(this, pickerSupporter0, v, intent0);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.RequestHandler
    public void onRequest(PluginSpecRequest pluginSpecRequest0) {
        DefaultImpls.onRequest(this, pluginSpecRequest0);
    }

    @Override  // com.kakao.keditor.plugin.PickerSupporter
    public void openPicker(Activity activity0, EventFlow eventFlow0) {
        com.kakao.keditor.plugin.PickerSupporter.DefaultImpls.openPicker(this, activity0, eventFlow0);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public int pluginId(int v) {
        return DefaultImpls.pluginId(this, v);
    }

    @Override  // com.kakao.keditor.plugin.ActivityResultHandler
    public void registerForActivityResult(w w0) {
        com.kakao.keditor.plugin.ActivityResultHandler.DefaultImpls.registerForActivityResult(this, w0);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public void renderEditTextScrollToOffset(KeditorEditText keditorEditText0, int v) {
        DefaultImpls.renderEditTextScrollToOffset(this, keditorEditText0, v);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void runIconClick() {
        KeditorView keditorView0 = this.findKeditorView();
        w w0 = null;
        Context context0 = keditorView0 == null ? null : keditorView0.getContext();
        if(context0 instanceof w) {
            w0 = (w)context0;
        }
        if(w0 != null) {
            this.startGrammarCheck(w0);
        }
        Keditor.clickEvent$default(Keditor.INSTANCE, "moremenu", "grammarCheck", null, 4, null);
    }

    public final void setAddToolbarOverlayMenu(boolean z) {
        this.addToolbarOverlayMenu = z;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void setContextMenuDescription(Integer integer0) {
        this.contextMenuDescription = integer0;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void setContextMenuIcon(View view0) {
        this.contextMenuIcon = view0;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void setContextMenuResource(Integer integer0) {
        this.contextMenuResource = integer0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.KeditorBridge
    public void setEditorId(int v) {
        this.editorId = v;
    }

    public final void setGrammarChecker(GrammarChecker grammarChecker0) {
        this.grammarChecker = grammarChecker0;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void setItemSpecKeys(List list0) {
        this.itemSpecKeys = list0;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void setItemSpecs(ItemSpecs itemSpecs0) {
        this.itemSpecs = itemSpecs0;
    }

    @Override  // com.kakao.keditor.plugin.PickerSupporter
    public void setPickerOpener(PickerOpener pickerOpener0) {
        this.pickerOpener = pickerOpener0;
    }

    @Override  // com.kakao.keditor.plugin.PickerSupporter
    public void setPickerRequestCode(int v) {
        this.pickerRequestCode = v;
    }

    @Override  // com.kakao.keditor.plugin.PickerSupporter
    public void setPickerResultHandler(PickerResultHandler pickerResultHandler0) {
        this.pickerResultHandler = pickerResultHandler0;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void setToolbarOverlayMenuItem(ToolbarOverlayMenuItem toolbarOverlayMenuItem0) {
        this.toolbarOverlayMenuItem = toolbarOverlayMenuItem0;
    }

    private final void startGrammarCheck(w w0) {
        String s;
        GrammarCheckingDialogFragment grammarCheckingDialogFragment0 = new GrammarCheckingDialogFragment();
        grammarCheckingDialogFragment0.show(w0.getSupportFragmentManager(), "grammar_checking_dialog");
        KeditorView keditorView0 = this.findKeditorView();
        if(keditorView0 == null) {
            s = "";
        }
        else {
            List list0 = keditorView0.grammarCheckItems();
            if(list0 == null) {
                s = "";
            }
            else {
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: list0) {
                    n0.addAll(arrayList0, ((GrammarCheckTextItem)object0).parseGrammarCheckTexts());
                }
                s = s0.joinToString$default(arrayList0, "\n", null, null, 0, null, null, 62, null);
                if(s == null) {
                    s = "";
                }
            }
        }
        GrammarChecker grammarChecker0 = this.grammarChecker;
        if(grammarChecker0 != null) {
            grammarChecker0.grammarCheckAsync(s, new l(this) {
                final w $activity;

                {
                    this.$activity = w0;
                    GrammarCheckPluginSpec.this = grammarCheckPluginSpec0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((GrammarCheckResponse)object0));
                    return L.INSTANCE;
                }

                public final void invoke(GrammarCheckResponse grammarCheckResponse0) {
                    String s;
                    A.checkNotNullParameter(grammarCheckResponse0, "result");
                    GrammarCheckRepository grammarCheckRepository0 = new GrammarCheckRepository(this.$activity);
                    KeditorView keditorView0 = GrammarCheckPluginSpec.this.findKeditorView();
                    if(keditorView0 == null) {
                        s = "";
                    }
                    else {
                        s = keditorView0.exportToJson();
                        if(s == null) {
                            s = "";
                        }
                    }
                    grammarCheckRepository0.putSavedCDMJson(s);
                    grammarCheckRepository0.putGrammarCheckResult(grammarCheckResponse0);
                    com.kakao.keditor.plugin.PickerSupporter.DefaultImpls.openPicker$default(GrammarCheckPluginSpec.this, this.$activity, null, 2, null);
                }
            }, new a() {
                final GrammarCheckingDialogFragment $grammarDialog;

                {
                    this.$grammarDialog = grammarCheckingDialogFragment0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    this.$grammarDialog.dismissAllowingStateLoss();
                }
            });
        }
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public String type() {
        return DefaultImpls.type(this);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public boolean typeOf(String s) {
        return DefaultImpls.typeOf(this, s);
    }
}

