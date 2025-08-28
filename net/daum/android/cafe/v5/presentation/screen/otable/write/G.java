package net.daum.android.cafe.v5.presentation.screen.otable.write;

import Nb.c;
import Nb.i;
import Nb.m;
import Nb.p;
import Nb.r;
import U7.a;
import com.kakao.keditor.plugin.itemspec.RootItemSpec;
import com.kakao.keditor.plugin.itemspec.blockquote.BlockQuoteItemSpec;
import com.kakao.keditor.plugin.itemspec.codeblock.CodeBlockItemSpec;
import com.kakao.keditor.plugin.itemspec.contentsearch.ContentSearchItemSpec;
import com.kakao.keditor.plugin.itemspec.emoticon.EmoticonItemSpec;
import com.kakao.keditor.plugin.itemspec.file.FileItemSpec;
import com.kakao.keditor.plugin.itemspec.horizontalrule.HorizontalRuleItemSpec;
import com.kakao.keditor.plugin.itemspec.html.HtmlItemSpec;
import com.kakao.keditor.plugin.itemspec.image.ImageItemSpec;
import com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridItemSpec;
import com.kakao.keditor.plugin.itemspec.opengraph.OpenGraphItemSpec;
import com.kakao.keditor.plugin.itemspec.paragraph.ParagraphItemSpec;
import com.kakao.keditor.plugin.itemspec.poll.PollItemSpec;
import com.kakao.keditor.plugin.itemspec.table.TableItemSpec;
import com.kakao.keditor.plugin.itemspec.textlist.TextListItemSpec;
import com.kakao.keditor.plugin.itemspec.video.VideoItemSpec;
import com.kakao.keditor.plugin.pluginspec.PluginSpec;
import com.kakao.keditor.plugin.pluginspec.align.AlignPluginSpec;
import com.kakao.keditor.plugin.pluginspec.blockquote.BlockQuotePluginSpec;
import com.kakao.keditor.plugin.pluginspec.emoticon.EmoticonPluginSpec;
import com.kakao.keditor.plugin.pluginspec.file.FilePluginSpec;
import com.kakao.keditor.plugin.pluginspec.grammarcheck.GrammarCheckPluginSpec;
import com.kakao.keditor.plugin.pluginspec.horizontalrule.HorizontalRulePluginSpec;
import com.kakao.keditor.plugin.pluginspec.image.ImagePluginSpec;
import com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridPluginSpec;
import com.kakao.keditor.plugin.pluginspec.opengraph.OpenGraphPluginSpec;
import com.kakao.keditor.plugin.pluginspec.paragraph.ParagraphPluginSpec;
import com.kakao.keditor.plugin.pluginspec.poll.PollPluginSpec;
import com.kakao.keditor.plugin.pluginspec.textlist.TextListPluginSpec;
import com.kakao.keditor.plugin.pluginspec.video.VideoPluginSpec;
import kotlin.L;
import kotlin.collections.h0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.Y;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.j;
import net.daum.android.cafe.v5.presentation.screen.otable.write.grammarcheck.OtableGrammarCheckViewModel;
import net.daum.android.cafe.v5.presentation.screen.view.z;
import tb.d;

public final class g implements a {
    public final int b;
    public final Object c;

    public g(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        Object object0 = this.c;
        switch(this.b) {
            case 0: {
                ((OtableWriteActivity)object0).j(SelectTableActionPosition.SELECTOR);
                return L.INSTANCE;
            }
            case 1: {
                ParagraphItemSpec paragraphItemSpec0 = new ParagraphItemSpec();
                paragraphItemSpec0.setPlaceholderRes(Z0.OtableWriteActivity_keditor_placeholder);
                HorizontalRuleItemSpec horizontalRuleItemSpec0 = new HorizontalRuleItemSpec();
                BlockQuoteItemSpec blockQuoteItemSpec0 = new BlockQuoteItemSpec();
                TextListItemSpec textListItemSpec0 = new TextListItemSpec();
                FileItemSpec fileItemSpec0 = new FileItemSpec();
                ImageItemSpec imageItemSpec0 = new ImageItemSpec();
                ImageGridItemSpec imageGridItemSpec0 = new ImageGridItemSpec();
                OpenGraphItemSpec openGraphItemSpec0 = new OpenGraphItemSpec();
                openGraphItemSpec0.setLoader(new d(new g(((OtableWriteActivity)object0), 6), new l()));  // 初始化器: Ljava/lang/Object;-><init>()V
                openGraphItemSpec0.setDefaultImageResource(S0.img_80_placeholder);
                return h0.mutableListOf(new RootItemSpec[]{paragraphItemSpec0, horizontalRuleItemSpec0, blockQuoteItemSpec0, textListItemSpec0, fileItemSpec0, imageItemSpec0, imageGridItemSpec0, openGraphItemSpec0, new VideoItemSpec(), new HtmlItemSpec(), new CodeBlockItemSpec(), new ContentSearchItemSpec(), new EmoticonItemSpec(), new PollItemSpec(), new TableItemSpec()});
            }
            case 2: {
                ImagePluginSpec imagePluginSpec0 = new ImagePluginSpec();
                m.setKeditorImageConfigs(imagePluginSpec0, ((OtableWriteActivity)object0).getPhotoPicker(), ((OtableWriteActivity)object0).getPhotoEditor());
                VideoPluginSpec videoPluginSpec0 = new VideoPluginSpec();
                r.setKeditorVideoConfigs(videoPluginSpec0, ((OtableWriteActivity)object0).getPhotoPicker());
                EmoticonPluginSpec emoticonPluginSpec0 = new EmoticonPluginSpec();
                ParagraphPluginSpec paragraphPluginSpec0 = new ParagraphPluginSpec();
                AlignPluginSpec alignPluginSpec0 = new AlignPluginSpec();
                BlockQuotePluginSpec blockQuotePluginSpec0 = new BlockQuotePluginSpec();
                HorizontalRulePluginSpec horizontalRulePluginSpec0 = new HorizontalRulePluginSpec();
                TextListPluginSpec textListPluginSpec0 = new TextListPluginSpec();
                FilePluginSpec filePluginSpec0 = new FilePluginSpec();
                c.setKeditorFileConfigs(filePluginSpec0);
                PollPluginSpec pollPluginSpec0 = new PollPluginSpec();
                p.setKeditorPollConfigs(pollPluginSpec0, ((OtableWriteActivity)object0).getPhotoPicker());
                GrammarCheckPluginSpec grammarCheckPluginSpec0 = new GrammarCheckPluginSpec();
                grammarCheckPluginSpec0.setGrammarChecker(((OtableGrammarCheckViewModel)((OtableWriteActivity)object0).y.getValue()));
                ImageGridPluginSpec imageGridPluginSpec0 = new ImageGridPluginSpec();
                i.setKeditorImageGridConfigs(imageGridPluginSpec0, ((OtableWriteActivity)object0).getPhotoPicker(), ((OtableWriteActivity)object0).getPhotoEditor());
                return h0.mutableListOf(new PluginSpec[]{imagePluginSpec0, videoPluginSpec0, emoticonPluginSpec0, paragraphPluginSpec0, alignPluginSpec0, blockQuotePluginSpec0, horizontalRulePluginSpec0, textListPluginSpec0, filePluginSpec0, pollPluginSpec0, grammarCheckPluginSpec0, imageGridPluginSpec0, new OpenGraphPluginSpec()});
            }
            case 3: {
                ((OtableWriteActivity)object0).i().cancelProgress();
                return L.INSTANCE;
            }
            case 4: {
                ((OtableWriteActivity)object0).getOnBackPressedDispatcher().onBackPressed();
                return L.INSTANCE;
            }
            case 5: {
                ((OtableWriteActivity)object0).i().pasteForDebug();
                Y.toast("paste");
                return L.INSTANCE;
            }
            case 6: {
                return (OtableWriteActivity)object0;
            }
            case 7: {
                return ((OtableWriteActivity)object0).h();
            }
            case 8: {
                return new z(((OtableWriteActivity)object0), new g(((OtableWriteActivity)object0), 3));
            }
            default: {
                ((j)object0).invoke();
                return L.INSTANCE;
            }
        }
    }
}

