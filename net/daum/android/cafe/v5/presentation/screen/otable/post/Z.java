package net.daum.android.cafe.v5.presentation.screen.otable.post;

import Ib.F0;
import U7.l;
import android.content.Context;
import androidx.fragment.app.A0;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.M;
import net.daum.android.cafe.Q;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.WriterSuspendStatus;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.PostStatus;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.h0;
import od.e;
import od.f;
import od.h;
import od.j;
import od.k;
import pb.b;
import pb.d;

public final class z implements l {
    public final int b;
    public final OtablePostFragment c;

    public z(OtablePostFragment otablePostFragment0, int v) {
        this.b = v;
        this.c = otablePostFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        K0 k00;
        OtablePostFragment otablePostFragment0 = this.c;
        switch(this.b) {
            case 0: {
                boolean z = true;
                A.checkNotNullParameter(((od.l)object0), "it");
                otablePostFragment0.getClass();
                F0 f00 = null;
                if(A.areEqual(((od.l)object0), f.INSTANCE)) {
                    otablePostFragment0.n().canWriteCommentAndDoNext(new y(otablePostFragment0, null));
                    otablePostFragment0.m(Layer.comment_write_btn_2);
                }
                else if(A.areEqual(((od.l)object0), e.INSTANCE)) {
                    OtablePostFragment.p(otablePostFragment0, null, null, 3);
                    otablePostFragment0.m(Layer.comment_view_btn_6);
                }
                else if(A.areEqual(((od.l)object0), k.INSTANCE)) {
                    otablePostFragment0.s(true);
                    otablePostFragment0.m(Layer.table_visit_btn);
                }
                else if(((od.l)object0) instanceof j) {
                    boolean z1 = otablePostFragment0.n().getTableType().isCertified();
                    boolean z2 = otablePostFragment0.o().requirePostInfo().getPostStatus().isNormal();
                    b b0 = d.Companion;
                    if(z1 || !z2) {
                        z = false;
                    }
                    d d0 = b.newInstance$default(b0, z, false, false, 6, null).setShareDialogResultListener(new V(otablePostFragment0));
                    A0 a00 = otablePostFragment0.getParentFragmentManager();
                    A.checkNotNullExpressionValue(a00, "getParentFragmentManager(...)");
                    d0.show(a00, d.TAG);
                    otablePostFragment0.m(otablePostFragment0.o().getViewType().getLayerShareBtn());
                    otablePostFragment0.m(((j)(((od.l)object0))).getLayer());
                }
                else if(A.areEqual(((od.l)object0), h.INSTANCE)) {
                    U0 u00 = (U0)((i)otablePostFragment0.o().getPostInfoFlow()).getValue();
                    if(u00 != null) {
                        boolean z3 = otablePostFragment0.o().isNormalViewType();
                        s s0 = v.Companion;
                        boolean z4 = ((Boolean)((i)otablePostFragment0.o().isNightMode()).getValue()).booleanValue();
                        boolean z5 = otablePostFragment0.n().requireOtableHome().isCreator();
                        boolean z6 = u00.isMyPost();
                        CommentInputStatus commentInputStatus0 = u00.getCommentInputClosed();
                        WriterSuspendStatus writerSuspendStatus0 = u00.getWriterSuspendStatus();
                        PostStatus postStatus0 = u00.getPostStatus();
                        String s1 = u00.getNoticePostId();
                        if(s1 == null) {
                            k00 = null;
                        }
                        else if(A.areEqual(s1, otablePostFragment0.requirePostId(otablePostFragment0))) {
                            k00 = K0.INSTANCE;
                        }
                        else {
                            k00 = new M0(s1);
                        }
                        if(k00 == null) {
                            k00 = L0.INSTANCE;
                        }
                        v v0 = s0.newInstance(z3, z4, new j0(z5, writerSuspendStatus0, z6, commentInputStatus0, postStatus0, k00), otablePostFragment0.B);
                        A0 a01 = otablePostFragment0.getChildFragmentManager();
                        A.checkNotNullExpressionValue(a01, "getChildFragmentManager(...)");
                        v0.show(a01, s0.getTAG());
                        otablePostFragment0.m(Layer.post_more_btn);
                    }
                }
                F0 f01 = otablePostFragment0.v;
                if(f01 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    f00 = f01;
                }
                f00.favoriteGuidePopup.setGoneWithAnimation();
                otablePostFragment0.getMainTabBarController().toggleOrGone(A.areEqual(((od.l)object0), od.i.INSTANCE));
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((x0)object0), "factory");
                return ((M)(((x0)object0))).create(otablePostFragment0.requireTableId(), otablePostFragment0.requirePostId(otablePostFragment0));
            }
            case 2: {
                A.checkNotNullParameter(((h0)object0), "factory");
                return ((Q)(((h0)object0))).create(otablePostFragment0.requireTableId(), otablePostFragment0.requirePostId(otablePostFragment0));
            }
            case 3: {
                A.checkNotNullParameter(((OcafeProfile)object0), "it");
                otablePostFragment0.refresh();
                return L.INSTANCE;
            }
            case 4: {
                A.checkNotNullParameter(((OcafeProfile)object0), "it");
                otablePostFragment0.n().requestIdentityVerificationEvent();
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((OcafeProfile)object0), "it");
                Context context0 = otablePostFragment0.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                net.daum.android.cafe.v5.presentation.screen.otable.post.A a0 = new net.daum.android.cafe.v5.presentation.screen.otable.post.A(otablePostFragment0, 2);
                Rc.b.INSTANCE.showBlock(context0, a0);
                return L.INSTANCE;
            }
        }
    }
}

