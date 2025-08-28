package net.daum.android.cafe.activity.write.article;

import Nb.c;
import Nb.p;
import Nb.r;
import Nb.s;
import U7.a;
import android.widget.ArrayAdapter;
import com.kakao.keditor.plugin.itemspec.RootItemSpec;
import com.kakao.keditor.plugin.itemspec.blockquote.BlockQuoteItemSpec;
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
import com.kakao.keditor.plugin.pluginspec.html.HtmlPluginSpec;
import com.kakao.keditor.plugin.pluginspec.image.ImagePluginSpec;
import com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridPluginSpec;
import com.kakao.keditor.plugin.pluginspec.opengraph.OpenGraphPluginSpec;
import com.kakao.keditor.plugin.pluginspec.paragraph.ParagraphPluginSpec;
import com.kakao.keditor.plugin.pluginspec.poll.PollPluginSpec;
import com.kakao.keditor.plugin.pluginspec.textlist.TextListPluginSpec;
import com.kakao.keditor.plugin.pluginspec.video.VideoPluginSpec;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.text.T;
import net.daum.android.cafe.P0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.write.article.data.NotValidCause;
import net.daum.android.cafe.activity.write.article.draftlist.DraftListActivity;
import net.daum.android.cafe.extension.Y;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity;
import tb.d;
import xd.m;

public final class j implements a {
    public final int b;
    public final CafeNewBaseAppCompatActivity c;

    public j(CafeNewBaseAppCompatActivity cafeNewBaseAppCompatActivity0, int v) {
        this.b = v;
        this.c = cafeNewBaseAppCompatActivity0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        NotValidCause notValidCause0;
        CafeNewBaseAppCompatActivity cafeNewBaseAppCompatActivity0 = this.c;
        switch(this.b) {
            case 0: {
                ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).l().cancelProgress();
                return L.INSTANCE;
            }
            case 1: {
                return ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).k();
            }
            case 2: {
                if(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).l().getHasOldDraftArticles()) {
                    String[] arr_s = ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).getResources().getStringArray(P0.open_draft);
                    A.checkNotNullExpressionValue(arr_s, "getStringArray(...)");
                    ArrayAdapter arrayAdapter0 = new ArrayAdapter(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0), V0.item_cafe_flatdialog_list, 0x1020014, arr_s);
                    new m(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0), 0, 2, null).setTitle(Z0.WriteArticleActivity_draft_list_dialog_title).setAdapter(arrayAdapter0, new i(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0), 2)).show();
                    return L.INSTANCE;
                }
                String s = ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).l().getCafeInfo().getGrpid();
                A.checkNotNullExpressionValue(s, "getGrpid(...)");
                DraftListActivity.Companion.startForResult(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0), s);
                return L.INSTANCE;
            }
            case 3: {
                if(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).k().isEmpty()) {
                    ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).l().getEventValidation().postValue(NotValidCause.EmptyContentForDraft);
                    return L.INSTANCE;
                }
                ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).m(false);
                return L.INSTANCE;
            }
            case 4: {
                if(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).l().getSelectedBoard().getValue() == null) {
                    notValidCause0 = NotValidCause.EmptyBoard;
                }
                else if(T.isBlank(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).l().getInputSubjectText())) {
                    notValidCause0 = NotValidCause.EmptySubject;
                }
                else if(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).k().isEmpty()) {
                    notValidCause0 = NotValidCause.EmptyContent;
                }
                else {
                    notValidCause0 = !((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).l().isAlbumBoard() || !s.filterImageUploadable(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).k().allUploadableItems()).isEmpty() ? null : NotValidCause.AlbumBoardMustHasImage;
                }
                if(notValidCause0 != null) {
                    ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).l().getEventValidation().postValue(notValidCause0);
                    return L.INSTANCE;
                }
                if(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).k().hasLocalUploadableItems()) {
                    ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).l().uploadItems(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).k().localUploadableItems(), b.INSTANCE);
                    return L.INSTANCE;
                }
                ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).l().removeNotAttachedItem(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).k().allUploadableItems());
                String s1 = ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).k().exportToJson();
                ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).l().postArticle(s1);
                return L.INSTANCE;
            }
            case 5: {
                List list0 = ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).l().getBoards();
                int v = V0.item_cafe_flatdialog_list;
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: list0) {
                    String s2 = z.replaceFullSpaceToHalfSpace(((Board)object0).getName());
                    A.checkNotNullExpressionValue(s2, "replaceFullSpaceToHalfSpace(...)");
                    arrayList0.add(s2);
                }
                ArrayAdapter arrayAdapter1 = new ArrayAdapter(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0), v, 0x1020014, arrayList0);
                new m(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0), 0, 2, null).setTitle(Z0.select_board).setAdapter(arrayAdapter1, new net.daum.android.cafe.activity.write.article.m(list0, ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0), 1)).show();
                return L.INSTANCE;
            }
            case 6: {
                Object object1 = ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).l().getHeads().getValue();
                A.checkNotNull(object1);
                ArrayList arrayList1 = new ArrayList();
                String s3 = ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).getString(Z0.WriteFragment_head_cont_select_cancel);
                A.checkNotNullExpressionValue(s3, "getString(...)");
                arrayList1.add(s3);
                arrayList1.addAll(((List)object1));
                ArrayAdapter arrayAdapter2 = new ArrayAdapter(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0), V0.item_cafe_flatdialog_list, 0x1020014, arrayList1);
                new m(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0), 0, 2, null).setTitle(Z0.WriteFragment_select_title_head).setAdapter(arrayAdapter2, new net.daum.android.cafe.activity.write.article.m(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0), arrayList1, 2)).show();
                return L.INSTANCE;
            }
            case 7: {
                if(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).k().isModified()) {
                    if(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).l().isTempSave()) {
                        ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).q();
                        return L.INSTANCE;
                    }
                    ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).p();
                    return L.INSTANCE;
                }
                ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).finish();
                return L.INSTANCE;
            }
            case 8: {
                ParagraphItemSpec paragraphItemSpec0 = new ParagraphItemSpec();
                HorizontalRuleItemSpec horizontalRuleItemSpec0 = new HorizontalRuleItemSpec();
                BlockQuoteItemSpec blockQuoteItemSpec0 = new BlockQuoteItemSpec();
                TextListItemSpec textListItemSpec0 = new TextListItemSpec();
                FileItemSpec fileItemSpec0 = new FileItemSpec();
                ImageItemSpec imageItemSpec0 = new ImageItemSpec();
                ImageGridItemSpec imageGridItemSpec0 = new ImageGridItemSpec();
                OpenGraphItemSpec openGraphItemSpec0 = new OpenGraphItemSpec();
                openGraphItemSpec0.setLoader(new d(new j(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0), 12), new o(0)));
                openGraphItemSpec0.setDefaultImageResource(S0.img_80_placeholder);
                return h0.mutableListOf(new RootItemSpec[]{paragraphItemSpec0, horizontalRuleItemSpec0, blockQuoteItemSpec0, textListItemSpec0, fileItemSpec0, imageItemSpec0, imageGridItemSpec0, openGraphItemSpec0, new VideoItemSpec(), new HtmlItemSpec(), new EmoticonItemSpec(), new PollItemSpec(), new TableItemSpec()});
            }
            case 9: {
                ImagePluginSpec imagePluginSpec0 = new ImagePluginSpec();
                Nb.m.setKeditorImageConfigs(imagePluginSpec0, ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).getPhotoPicker(), ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).getPhotoEditor());
                VideoPluginSpec videoPluginSpec0 = new VideoPluginSpec();
                r.setKeditorVideoConfigs(videoPluginSpec0, ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).getPhotoPicker());
                EmoticonPluginSpec emoticonPluginSpec0 = new EmoticonPluginSpec();
                ParagraphPluginSpec paragraphPluginSpec0 = new ParagraphPluginSpec();
                AlignPluginSpec alignPluginSpec0 = new AlignPluginSpec();
                BlockQuotePluginSpec blockQuotePluginSpec0 = new BlockQuotePluginSpec();
                HorizontalRulePluginSpec horizontalRulePluginSpec0 = new HorizontalRulePluginSpec();
                TextListPluginSpec textListPluginSpec0 = new TextListPluginSpec();
                FilePluginSpec filePluginSpec0 = new FilePluginSpec();
                c.setKeditorFileConfigs(filePluginSpec0);
                PollPluginSpec pollPluginSpec0 = new PollPluginSpec();
                p.setKeditorPollConfigs(pollPluginSpec0, ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).getPhotoPicker());
                HtmlPluginSpec htmlPluginSpec0 = new HtmlPluginSpec();
                htmlPluginSpec0.setAddToolbarOverlayMenu(false);
                GrammarCheckPluginSpec grammarCheckPluginSpec0 = new GrammarCheckPluginSpec();
                grammarCheckPluginSpec0.setGrammarChecker(new sb.b(((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0)));
                ImageGridPluginSpec imageGridPluginSpec0 = new ImageGridPluginSpec();
                Nb.i.setKeditorImageGridConfigs(imageGridPluginSpec0, ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).getPhotoPicker(), ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).getPhotoEditor());
                return h0.mutableListOf(new PluginSpec[]{imagePluginSpec0, videoPluginSpec0, emoticonPluginSpec0, paragraphPluginSpec0, alignPluginSpec0, blockQuotePluginSpec0, horizontalRulePluginSpec0, textListPluginSpec0, filePluginSpec0, pollPluginSpec0, htmlPluginSpec0, grammarCheckPluginSpec0, imageGridPluginSpec0, new OpenGraphPluginSpec()});
            }
            case 10: {
                CafeWriteArticleActivity.G = ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).k().exportToJson();
                Y.toast("copy");
                return L.INSTANCE;
            }
            case 11: {
                ((CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0).l()._setContentForOnlyUseDebug(CafeWriteArticleActivity.G);
                Y.toast("paste");
                return L.INSTANCE;
            }
            case 12: {
                return (CafeWriteArticleActivity)cafeNewBaseAppCompatActivity0;
            }
            default: {
                ((WriteCafeSelectActivity)cafeNewBaseAppCompatActivity0).finish();
                return L.INSTANCE;
            }
        }
    }
}

