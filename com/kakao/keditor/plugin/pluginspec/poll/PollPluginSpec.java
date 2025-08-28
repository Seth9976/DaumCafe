package com.kakao.keditor.plugin.pluginspec.poll;

import U7.l;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.provider.MediaStore.Images.Media;
import android.view.View;
import android.widget.Toast;
import androidx.recyclerview.widget.z1;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.event.EventFlow;
import com.kakao.keditor.plugin.ActivityResultHandler;
import com.kakao.keditor.plugin.EditorOpener.IntentLauncher;
import com.kakao.keditor.plugin.EditorOpener;
import com.kakao.keditor.plugin.EditorResultHandler;
import com.kakao.keditor.plugin.EditorSupporter;
import com.kakao.keditor.plugin.KeditorPluginType;
import com.kakao.keditor.plugin.PickerSupporter;
import com.kakao.keditor.plugin.R.drawable;
import com.kakao.keditor.plugin.R.id;
import com.kakao.keditor.plugin.R.string;
import com.kakao.keditor.plugin.attrs.item.ImageUploadable;
import com.kakao.keditor.plugin.attrs.item.Uploadable;
import com.kakao.keditor.plugin.extension.IntentKt;
import com.kakao.keditor.plugin.itemspec.ItemSpecs;
import com.kakao.keditor.plugin.itemspec.poll.PollItem;
import com.kakao.keditor.plugin.itemspec.poll.PollSubItem;
import com.kakao.keditor.plugin.pluginspec.PluginSpec.DefaultImpls;
import com.kakao.keditor.plugin.pluginspec.PluginSpec;
import com.kakao.keditor.plugin.pluginspec.poll.creator.PollCreatorActivity;
import com.kakao.keditor.plugin.pluginspec.poll.creator.PollCreatorAdapter;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuItem;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.PluginSpecRequest.EditKeditorItem;
import com.kakao.keditor.util.eventbus.PluginSpecRequest;
import com.kakao.keditor.util.eventbus.ViewRequest.AddKeditorItems;
import com.kakao.keditor.util.eventbus.ViewRequest.ReplaceItems;
import com.kakao.keditor.widget.KeditorEditText;
import java.util.Collection;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import l.w;

@KeditorPluginType(type = "poll")
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u00042\u00020\u0005B\u0007\u00A2\u0006\u0004\b\u0006\u0010\u0007J\u000F\u0010\t\u001A\u00020\bH\u0016\u00A2\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\f\u001A\u00020\b2\u0006\u0010\u000B\u001A\u00020\nH\u0016\u00A2\u0006\u0004\b\f\u0010\rR\"\u0010\u000F\u001A\u00020\u000E8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u000F\u0010\u0010\u001A\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u0017\u001A\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001A\u0004\b\u0019\u0010\u001A\"\u0004\b\u001B\u0010\u001CR$\u0010\u001E\u001A\u0004\u0018\u00010\u001D8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b\u001E\u0010\u001F\u001A\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010$\u001A\u0004\u0018\u00010\u000E8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b$\u0010%\u001A\u0004\b&\u0010\'\"\u0004\b(\u0010)R$\u0010*\u001A\u0004\u0018\u00010\u000E8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b*\u0010%\u001A\u0004\b+\u0010\'\"\u0004\b,\u0010)R$\u0010.\u001A\u0004\u0018\u00010-8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b.\u0010/\u001A\u0004\b0\u00101\"\u0004\b2\u00103R$\u00105\u001A\u0004\u0018\u0001048\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b5\u00106\u001A\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010;\u001A\u00020\u000E8V@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b;\u0010\u0010\u001A\u0004\b<\u0010\u0012\"\u0004\b=\u0010\u0014R*\u0010?\u001A\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010>8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b?\u0010@\u001A\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010F\u001A\u0004\u0018\u00010E8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bF\u0010G\u001A\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010L\u001A\u00020\u000E8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bL\u0010\u0010\u001A\u0004\bM\u0010\u0012\"\u0004\bN\u0010\u0014R$\u0010P\u001A\u0004\u0018\u00010O8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bP\u0010Q\u001A\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010W\u001A\u0004\u0018\u00010V8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bW\u0010X\u001A\u0004\bY\u0010Z\"\u0004\b[\u0010\\\u00A8\u0006]"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/poll/PollPluginSpec;", "Lcom/kakao/keditor/plugin/pluginspec/PluginSpec;", "Lcom/kakao/keditor/plugin/EditorSupporter;", "Lcom/kakao/keditor/plugin/itemspec/poll/PollItem;", "Lcom/kakao/keditor/plugin/ActivityResultHandler;", "Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerSupporter;", "<init>", "()V", "Lkotlin/L;", "runIconClick", "Lcom/kakao/keditor/util/eventbus/PluginSpecRequest;", "request", "onRequest", "(Lcom/kakao/keditor/util/eventbus/PluginSpecRequest;)V", "", "editorId", "I", "getEditorId", "()I", "setEditorId", "(I)V", "", "", "itemSpecKeys", "Ljava/util/List;", "getItemSpecKeys", "()Ljava/util/List;", "setItemSpecKeys", "(Ljava/util/List;)V", "Landroid/view/View;", "contextMenuIcon", "Landroid/view/View;", "getContextMenuIcon", "()Landroid/view/View;", "setContextMenuIcon", "(Landroid/view/View;)V", "contextMenuResource", "Ljava/lang/Integer;", "getContextMenuResource", "()Ljava/lang/Integer;", "setContextMenuResource", "(Ljava/lang/Integer;)V", "contextMenuDescription", "getContextMenuDescription", "setContextMenuDescription", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "itemSpecs", "Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "getItemSpecs", "()Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;", "setItemSpecs", "(Lcom/kakao/keditor/plugin/itemspec/ItemSpecs;)V", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "toolbarOverlayMenuItem", "Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "getToolbarOverlayMenuItem", "()Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;", "setToolbarOverlayMenuItem", "(Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlayMenuItem;)V", "editorRequestCode", "getEditorRequestCode", "setEditorRequestCode", "Lcom/kakao/keditor/plugin/EditorOpener;", "editorOpener", "Lcom/kakao/keditor/plugin/EditorOpener;", "getEditorOpener", "()Lcom/kakao/keditor/plugin/EditorOpener;", "setEditorOpener", "(Lcom/kakao/keditor/plugin/EditorOpener;)V", "Lcom/kakao/keditor/plugin/EditorResultHandler;", "editorResultHandler", "Lcom/kakao/keditor/plugin/EditorResultHandler;", "getEditorResultHandler", "()Lcom/kakao/keditor/plugin/EditorResultHandler;", "setEditorResultHandler", "(Lcom/kakao/keditor/plugin/EditorResultHandler;)V", "pollImagePickerRequestCode", "getPollImagePickerRequestCode", "setPollImagePickerRequestCode", "Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerOpener;", "pollImagePickerOpener", "Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerOpener;", "getPollImagePickerOpener", "()Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerOpener;", "setPollImagePickerOpener", "(Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerOpener;)V", "Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerResultHandler;", "pollImagePickerResultHandler", "Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerResultHandler;", "getPollImagePickerResultHandler", "()Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerResultHandler;", "setPollImagePickerResultHandler", "(Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerResultHandler;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PollPluginSpec implements ActivityResultHandler, EditorSupporter, PluginSpec, PollImagePickerSupporter {
    private Integer contextMenuDescription;
    private View contextMenuIcon;
    private Integer contextMenuResource;
    private int editorId;
    private EditorOpener editorOpener;
    private int editorRequestCode;
    private EditorResultHandler editorResultHandler;
    private List itemSpecKeys;
    private ItemSpecs itemSpecs;
    private PollImagePickerOpener pollImagePickerOpener;
    private int pollImagePickerRequestCode;
    private PollImagePickerResultHandler pollImagePickerResultHandler;
    private ToolbarOverlayMenuItem toolbarOverlayMenuItem;

    public PollPluginSpec() {
        super();
        this.itemSpecKeys = f0.listOf("poll");
        this.toolbarOverlayMenuItem = new ToolbarOverlayMenuItem(id.ke_overlay_poll, drawable.ke_toolbar_btn_menu_item_poll, string.cd_add_poll, string.plugin_more_poll, null, 16, null);
        this.editorRequestCode = -1;
        this.editorOpener = new IntentLauncher() {
            {
                PollPluginSpec.this = pollPluginSpec0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.EditorOpener$IntentLauncher
            public Intent getEditorIntent(w w0, KeditorItem keditorItem0) {
                return this.getEditorIntent(w0, ((PollItem)keditorItem0));
            }

            public Intent getEditorIntent(w w0, PollItem pollItem0) {
                int v1;
                A.checkNotNullParameter(w0, "activity");
                Intent intent0 = new Intent(w0, PollCreatorActivity.class);
                PollPluginSpec pollPluginSpec0 = PollPluginSpec.this;
                if(pollItem0 != null) {
                    intent0.putExtra("data", pollItem0);
                    intent0.putExtra("keditor_item_index", pollPluginSpec0.indexOf(pollItem0));
                }
                int v = 0;
                if(pollItem0 == null) {
                    v1 = 0;
                }
                else {
                    List list0 = pollItem0.getSubItems();
                    if(list0 == null || list0 instanceof Collection && list0.isEmpty()) {
                        v1 = 0;
                    }
                    else {
                        v1 = 0;
                        for(Object object0: list0) {
                            if(((PollSubItem)object0).getImage().length() > 0) {
                                ++v1;
                                if(v1 < 0) {
                                    h0.throwCountOverflow();
                                }
                            }
                        }
                    }
                }
                KeditorView keditorView0 = pollPluginSpec0.findKeditorView();
                if(keditorView0 != null) {
                    List list1 = keditorView0.allUploadableItems();
                    if(list1 != null) {
                        if(!(list1 instanceof Collection) || !list1.isEmpty()) {
                            for(Object object1: list1) {
                                if(((Uploadable)object1) instanceof ImageUploadable) {
                                    ++v;
                                    if(v < 0) {
                                        h0.throwCountOverflow();
                                    }
                                }
                            }
                        }
                        if(v >= v1) {
                            intent0.putExtra("other_image_uploadable_count", v - v1);
                        }
                    }
                }
                intent0.putExtra("attached_poll_image_count", v1);
                intent0.putExtra("editor_id", pollPluginSpec0.getEditorId());
                intent0.putExtra("request_code", pollPluginSpec0.getPollImagePickerRequestCode());
                return intent0;
            }
        };
        this.editorResultHandler = new com.kakao.keditor.plugin.pluginspec.poll.PollPluginSpec.editorResultHandler.1();
        this.pollImagePickerRequestCode = 1000;
        this.pollImagePickerOpener = new com.kakao.keditor.plugin.pluginspec.poll.PollPluginSpec.pollImagePickerOpener.1();
        this.pollImagePickerResultHandler = new com.kakao.keditor.plugin.pluginspec.poll.PollPluginSpec.pollImagePickerResultHandler.1();

        @Metadata(d1 = {"\u0000\u001D\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0003\u001A\u00020\u00022\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/kakao/keditor/plugin/pluginspec/poll/PollPluginSpec$editorResultHandler$1", "Lcom/kakao/keditor/plugin/EditorResultHandler;", "", "resultCode", "Landroid/content/Intent;", "data", "Lkotlin/L;", "onEditorResult", "(ILandroid/content/Intent;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public final class com.kakao.keditor.plugin.pluginspec.poll.PollPluginSpec.editorResultHandler.1 implements EditorResultHandler {
            public com.kakao.keditor.plugin.pluginspec.poll.PollPluginSpec.editorResultHandler.1() {
                super();
            }

            @Override  // com.kakao.keditor.plugin.EditorResultHandler
            public void onEditorResult(int v, Intent intent0) {
                if(v != -1) {
                    return;
                }
                if(intent0 != null) {
                    PollItem pollItem0 = (PollItem)IntentKt.getSerializableExtraCompat(intent0, "data", PollItem.class);
                    if(pollItem0 != null) {
                        if(intent0.getBooleanExtra("is_edit_flag", false)) {
                            ReplaceItems viewRequest$ReplaceItems0 = new ReplaceItems(0, f0.listOf(pollItem0), 0, false, 13, null);
                            KeEvent.INSTANCE.postInScope(viewRequest$ReplaceItems0);
                            return;
                        }
                        AddKeditorItems viewRequest$AddKeditorItems0 = new AddKeditorItems(f0.listOf(pollItem0), 0, false, false, 14, null);
                        KeEvent.INSTANCE.postInScope(viewRequest$AddKeditorItems0);
                    }
                }
            }
        }


        @Metadata(d1 = {"\u0000\'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J7\u0010\n\u001A\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001A\u00020\u00022\u000E\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00070\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000B¨\u0006\f"}, d2 = {"com/kakao/keditor/plugin/pluginspec/poll/PollPluginSpec$pollImagePickerOpener$1", "Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerOpener$IntentLauncher;", "Ll/w;", "pollCreatorActivity", "", "Lcom/kakao/keditor/plugin/attrs/item/ImageUploadable;", "otherImages", "Lcom/kakao/keditor/plugin/itemspec/poll/PollSubItem;", "currentPollImages", "Landroid/content/Intent;", "getPollImagePickerIntent", "(Ll/w;Ljava/util/List;Ljava/util/List;)Landroid/content/Intent;", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public final class com.kakao.keditor.plugin.pluginspec.poll.PollPluginSpec.pollImagePickerOpener.1 extends com.kakao.keditor.plugin.pluginspec.poll.PollImagePickerOpener.IntentLauncher {
            public com.kakao.keditor.plugin.pluginspec.poll.PollPluginSpec.pollImagePickerOpener.1() {
                super();
            }

            @Override  // com.kakao.keditor.plugin.pluginspec.poll.PollImagePickerOpener$IntentLauncher
            public Intent getPollImagePickerIntent(w w0, List list0, List list1) {
                A.checkNotNullParameter(w0, "pollCreatorActivity");
                A.checkNotNullParameter(list1, "currentPollImages");
                Intent intent0 = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                intent0.setType("image/*");
                return Intent.createChooser(intent0, Keditor.INSTANCE.getContext().getString(string.cd_add_image));
            }
        }


        @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\b\u0010\t\u001A\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000B\u0010\f¨\u0006\r"}, d2 = {"com/kakao/keditor/plugin/pluginspec/poll/PollPluginSpec$pollImagePickerResultHandler$1", "Lcom/kakao/keditor/plugin/pluginspec/poll/PollImagePickerResultHandler;", "Landroid/app/Activity;", "activity", "Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollCreatorAdapter;", "pollAdapter", "", "resultCode", "Landroid/content/Intent;", "data", "Lkotlin/L;", "onPollImagePickerResult", "(Landroid/app/Activity;Lcom/kakao/keditor/plugin/pluginspec/poll/creator/PollCreatorAdapter;ILandroid/content/Intent;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public final class com.kakao.keditor.plugin.pluginspec.poll.PollPluginSpec.pollImagePickerResultHandler.1 implements PollImagePickerResultHandler {
            public com.kakao.keditor.plugin.pluginspec.poll.PollPluginSpec.pollImagePickerResultHandler.1() {
                super();
            }

            @Override  // com.kakao.keditor.plugin.pluginspec.poll.PollImagePickerResultHandler
            public void onPollImagePickerResult(Activity activity0, PollCreatorAdapter pollCreatorAdapter0, int v, Intent intent0) {
                A.checkNotNullParameter(activity0, "activity");
                A.checkNotNullParameter(pollCreatorAdapter0, "pollAdapter");
                if(v != -1) {
                    return;
                }
                if(intent0 != null && intent0.getData() != null) {
                    pollCreatorAdapter0.setPollImage(String.valueOf(intent0.getData()));
                }
            }
        }

    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public boolean addToolbarOverlayMenu() {
        return true;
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

    @Override  // com.kakao.keditor.plugin.EditorSupporter
    public EditorOpener getEditorOpener() {
        return this.editorOpener;
    }

    @Override  // com.kakao.keditor.plugin.EditorSupporter
    public int getEditorRequestCode() {
        return this.editorRequestCode == -1 ? DefaultImpls.pluginId$default(this, 0, 1, null) : this.editorRequestCode;
    }

    @Override  // com.kakao.keditor.plugin.EditorSupporter
    public EditorResultHandler getEditorResultHandler() {
        return this.editorResultHandler;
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

    @Override  // com.kakao.keditor.plugin.pluginspec.poll.PollImagePickerSupporter
    public PollImagePickerOpener getPollImagePickerOpener() {
        return this.pollImagePickerOpener;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.poll.PollImagePickerSupporter
    public int getPollImagePickerRequestCode() {
        return this.pollImagePickerRequestCode;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.poll.PollImagePickerSupporter
    public PollImagePickerResultHandler getPollImagePickerResultHandler() {
        return this.pollImagePickerResultHandler;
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
        A.checkNotNullParameter(pluginSpecRequest0, "request");
        if(pluginSpecRequest0 instanceof EditKeditorItem) {
            Activity activity0 = this.findActivity();
            if(activity0 != null) {
                KeditorItem keditorItem0 = ((EditKeditorItem)pluginSpecRequest0).getItem();
                A.checkNotNull(keditorItem0, "null cannot be cast to non-null type com.kakao.keditor.plugin.itemspec.poll.PollItem");
                if(!((PollItem)keditorItem0).getEditable()) {
                    Toast.makeText(activity0, string.ke_poll_edit_disable_alert, 0).show();
                    return;
                }
                KeditorItem keditorItem1 = ((EditKeditorItem)pluginSpecRequest0).getItem();
                A.checkNotNull(keditorItem1, "null cannot be cast to non-null type com.kakao.keditor.plugin.itemspec.poll.PollItem");
                com.kakao.keditor.plugin.EditorSupporter.DefaultImpls.openEditor$default(this, activity0, null, ((PollItem)keditorItem1), 2, null);
            }
        }
        else {
            if(pluginSpecRequest0 instanceof OpenPollImagePicker) {
                this.openPollImagePicker(((OpenPollImagePicker)pluginSpecRequest0).getActivity(), null, ((OpenPollImagePicker)pluginSpecRequest0).getPollImages());
                return;
            }
            if(pluginSpecRequest0 instanceof OnPollImagePickerResult) {
                PollImagePickerResultHandler pollImagePickerResultHandler0 = this.getPollImagePickerResultHandler();
                if(pollImagePickerResultHandler0 != null) {
                    pollImagePickerResultHandler0.onPollImagePickerResult(((OnPollImagePickerResult)pluginSpecRequest0).getActivity(), ((OnPollImagePickerResult)pluginSpecRequest0).getPollAdapter(), ((OnPollImagePickerResult)pluginSpecRequest0).getResultCode(), ((OnPollImagePickerResult)pluginSpecRequest0).getIntent());
                }
            }
        }
    }

    @Override  // com.kakao.keditor.plugin.EditorSupporter
    public void openEditor(Activity activity0, EventFlow eventFlow0, KeditorItem keditorItem0) {
        this.openEditor(activity0, eventFlow0, ((PollItem)keditorItem0));
    }

    public void openEditor(Activity activity0, EventFlow eventFlow0, PollItem pollItem0) {
        com.kakao.keditor.plugin.EditorSupporter.DefaultImpls.openEditor(this, activity0, eventFlow0, pollItem0);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.poll.PollImagePickerSupporter
    public void openPollImagePicker(Activity activity0, List list0, List list1) {
        com.kakao.keditor.plugin.pluginspec.poll.PollImagePickerSupporter.DefaultImpls.openPollImagePicker(this, activity0, list0, list1);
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
        Activity activity0 = this.findActivity();
        if(activity0 != null) {
            com.kakao.keditor.plugin.EditorSupporter.DefaultImpls.openEditor$default(this, activity0, null, null, 2, null);
        }
        Keditor.clickEvent$default(Keditor.INSTANCE, "moremenu", "poll", null, 4, null);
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

    @Override  // com.kakao.keditor.plugin.EditorSupporter
    public void setEditorOpener(EditorOpener editorOpener0) {
        this.editorOpener = editorOpener0;
    }

    @Override  // com.kakao.keditor.plugin.EditorSupporter
    public void setEditorRequestCode(int v) {
        this.editorRequestCode = v;
    }

    @Override  // com.kakao.keditor.plugin.EditorSupporter
    public void setEditorResultHandler(EditorResultHandler editorResultHandler0) {
        this.editorResultHandler = editorResultHandler0;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void setItemSpecKeys(List list0) {
        this.itemSpecKeys = list0;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void setItemSpecs(ItemSpecs itemSpecs0) {
        this.itemSpecs = itemSpecs0;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.poll.PollImagePickerSupporter
    public void setPollImagePickerOpener(PollImagePickerOpener pollImagePickerOpener0) {
        this.pollImagePickerOpener = pollImagePickerOpener0;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.poll.PollImagePickerSupporter
    public void setPollImagePickerRequestCode(int v) {
        this.pollImagePickerRequestCode = v;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.poll.PollImagePickerSupporter
    public void setPollImagePickerResultHandler(PollImagePickerResultHandler pollImagePickerResultHandler0) {
        this.pollImagePickerResultHandler = pollImagePickerResultHandler0;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.PluginSpec
    public void setToolbarOverlayMenuItem(ToolbarOverlayMenuItem toolbarOverlayMenuItem0) {
        this.toolbarOverlayMenuItem = toolbarOverlayMenuItem0;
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

