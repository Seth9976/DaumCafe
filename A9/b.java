package A9;

import Ab.w;
import Ib.M2;
import Ib.g3;
import Ib.v3;
import Ib.z;
import Id.i;
import Jd.a;
import Jd.d;
import Q8.r;
import V6.f;
import android.view.View.OnClickListener;
import android.view.View;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.O;
import com.kakao.emoticon.model.EmoticonViewParam;
import com.kakao.emoticon.ui.widget.EmoticonView;
import com.kakao.keditor.plugin.attrs.text.ColorType;
import com.kakao.keditor.plugin.itemspec.paragraph.overlay.ColorPickerOverlayMenu;
import db.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.articlelist.ArticleListFragment;
import net.daum.android.cafe.activity.cafe.articlelist.o;
import net.daum.android.cafe.activity.cafe.articlelist.p;
import net.daum.android.cafe.activity.profile.view.G;
import net.daum.android.cafe.activity.profile.view.I;
import net.daum.android.cafe.activity.write.article.CafeWriteArticleActivity;
import net.daum.android.cafe.activity.write.article.data.Mode;
import net.daum.android.cafe.activity.write.article.data.dto.DraftEntry;
import net.daum.android.cafe.activity.write.article.u;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.MenuItem.MenuBoard;
import net.daum.android.cafe.model.Rolecode;
import net.daum.android.cafe.model.commentwrite.CommentAttachment;
import net.daum.android.cafe.model.profile.Member;
import net.daum.android.cafe.model.profile.ProfileModel;
import net.daum.android.cafe.util.z0;
import vd.g;

public final class b implements View.OnClickListener {
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public b(Object object0, int v, Object object1, Object object2) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        this.e = object2;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        Object object0 = null;
        Object object1 = this.e;
        Object object2 = this.d;
        Object object3 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNull(view0);
                FavoriteState favoriteState0 = ((Board)object2).getFavoriteState();
                A.checkNotNullExpressionValue(favoriteState0, "getFavoriteState(...)");
                String s = ((MenuBoard)object1).getFldid();
                ((e)object3).getClass();
                a.show$default(d.Companion.create(view0, favoriteState0).setOnStateChangeListener(new c(((e)object3), 0, favoriteState0, s)), z0.dp2px(-8), 0, 2, null);
                return;
            }
            case 1: {
                ((Fd.d)object3).c.remove(((CommentAttachment)object2));
                g3 g30 = ((Fd.d)object3).b;
                A.checkNotNullExpressionValue(g30.llCommentWriterMultiPhotos, "llCommentWriterMultiPhotos");
                for(Object object4: ViewGroupKt.getChildren(g30.llCommentWriterMultiPhotos)) {
                    if(A.areEqual(((View)object4), ((v3)object1).getRoot())) {
                        object0 = object4;
                        break;
                    }
                    if(false) {
                        break;
                    }
                }
                if(((View)object0) != null) {
                    g30.llCommentWriterMultiPhotos.removeView(((View)object0));
                }
                if(g30.llCommentWriterMultiPhotos.getChildCount() == 0) {
                    g30.commentWriterAttachRemove.performClick();
                    return;
                }
                View.OnClickListener view$OnClickListener0 = ((Fd.d)object3).d;
                if(view$OnClickListener0 != null) {
                    view$OnClickListener0.onClick(view0);
                }
                return;
            }
            case 2: {
                if(((V6.e)object3).c != ((V6.d)object2).getAdapterPosition()) {
                    if(((f)object1).isSelectable()) {
                        V6.c c0 = ((V6.e)object3).d;
                        if(c0 != null) {
                            ((U6.f)c0).onTabClicked(((V6.d)object2).getAdapterPosition());
                            return;
                        }
                    }
                    else {
                        ((f)object1).doClick(((V6.d)object2).itemView.getContext(), ((V6.d)object2).itemView);
                    }
                }
                return;
            }
            case 3: {
                EmoticonView.f(((EmoticonView)object3), ((EmoticonViewParam)object2), ((View.OnClickListener)object1));
                return;
            }
            case 4: {
                A.checkNotNullParameter(view0, "view");
                ((i)object3).dismiss();
                int v = view0.getId();
                if(v == T0.popup_menu_article_button_edit) {
                    t.click$default(Section.memo, Page.article_list, Layer.modify_btn_2, null, null, null, 56, null);
                    O o0 = ((ArticleListFragment)object2).getActivity();
                    if(o0 != null) {
                        w.startWriteMemoActivity(o0, ((Article)object1).getCafeInfo().getGrpcode(), ((Article)object1).getFldid(), ((Article)object1), RequestCode.WRITE_ACTIVITY_EDIT.getCode());
                        return;
                    }
                }
                else if(v == T0.popup_menu_article_button_spam) {
                    t.click$default(Section.memo, Page.article_list, Layer.spam_btn, null, null, null, 56, null);
                    O o1 = ((ArticleListFragment)object2).getActivity();
                    if(o1 != null) {
                        new r().doAction(o1, ((Article)object1), new o(((ArticleListFragment)object2), ((Article)object1)));
                        return;
                    }
                }
                else if(v == T0.popup_menu_article_button_delete) {
                    t.click$default(Section.memo, Page.article_list, Layer.delete_btn_3, null, null, null, 56, null);
                    O o2 = ((ArticleListFragment)object2).getActivity();
                    if(o2 != null) {
                        new Q8.d().deleteArticle(o2, ((Article)object1), new p(((ArticleListFragment)object2)));
                    }
                }
                return;
            }
            case 5: {
                ((I)object3).getClass();
                List list0 = ((ProfileModel)object2).getCafeInfo().getCafeRoleInfo().getChangableRolecodes();
                A.checkNotNullExpressionValue(list0, "getChangableRolecodes(...)");
                int v1 = 0;
                Iterator iterator1 = list0.iterator();
                while(true) {
                    if(!iterator1.hasNext()) {
                        v1 = -1;
                        break;
                    }
                    Object object5 = iterator1.next();
                    if(A.areEqual(((Rolecode)object5).getCode(), ((Member)object1).getRolecode())) {
                        break;
                    }
                    ++v1;
                }
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object6: list0) {
                    arrayList0.add(((Rolecode)object6).getCustomName());
                }
                m m0 = new m();
                g g0 = db.o.getBuilder();
                m0.initialize(((I)object3).a, g0);
                m0.setItem(arrayList0);
                m0.setSelectedPosition(v1);
                new xd.m(((I)object3).a, 0, 2, null).setTitle(Z0.ProfileSetting_modify_grade_dialog_title).setSingleChoiceItems(m0, v1, new Ab.b(m0, 21)).setPositiveButton(Z0.ProfileSetting_modify_grade_dialog_ok, new Q8.e(4, ((Member)object1), list0, ((I)object3))).setNegativeButton(Z0.cancel, new G(1)).show();
                return;
            }
            case 6: {
                if(view0.isSelected()) {
                    ((CafeWriteArticleActivity)object3).o(false);
                    ((wb.b)((Ref.ObjectRef)object2).element).dismiss();
                    Mode mode0 = (Mode)((net.daum.android.cafe.v5.presentation.base.i)((CafeWriteArticleActivity)object3).l().getEditMode()).getValue();
                    if(Mode.Companion.isNotEditable(mode0)) {
                        wb.a.hideSoftInput(((CafeWriteArticleActivity)object3));
                        return;
                    }
                }
                else {
                    if(!((wb.e)object1).isKeyboardOpen()) {
                        wb.a.showSoftInput(((CafeWriteArticleActivity)object3));
                    }
                    ((CafeWriteArticleActivity)object3).o(true);
                    String s1 = ((ColorType)((net.daum.android.cafe.v5.presentation.base.i)((CafeWriteArticleActivity)object3).l().getSubjectColor()).getValue()).getColorCode();
                    ColorType colorType0 = ColorType.Companion.getTypeByString(s1);
                    if(colorType0 == null) {
                        colorType0 = ColorType.CLEAR;
                    }
                    wb.b b0 = (wb.b)((Ref.ObjectRef)object2).element;
                    z z1 = ((CafeWriteArticleActivity)object3).x;
                    if(z1 == null) {
                        A.throwUninitializedPropertyAccessException("binding");
                    }
                    else {
                        object0 = z1;
                    }
                    A.checkNotNullExpressionValue(object0.subjectFieldToolbar, "subjectFieldToolbar");
                    ColorPickerOverlayMenu colorPickerOverlayMenu0 = new ColorPickerOverlayMenu(((CafeWriteArticleActivity)object3), null, 0, 7, colorType0, new u(((CafeWriteArticleActivity)object3), ((wb.b)((Ref.ObjectRef)object2).element)), 6, null);
                    b0.show(object0.subjectFieldToolbar, colorPickerOverlayMenu0);
                }
                return;
            }
            default: {
                boolean z = ((M2)object3).checkBox.isChecked();
                ((M2)object3).checkBox.setChecked(!z);
                Boolean boolean0 = Boolean.valueOf(((M2)object3).checkBox.isChecked());
                Long long0 = ((DraftEntry)object1).getId();
                ((net.daum.android.cafe.activity.write.article.draftlist.c)object2).c.invoke(boolean0, long0);
            }
        }
    }
}

