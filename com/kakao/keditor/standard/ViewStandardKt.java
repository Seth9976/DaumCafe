package com.kakao.keditor.standard;

import U7.l;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import com.kakao.common.util.UnitConversionKt;
import com.kakao.keditor.R.color;
import com.kakao.keditor.R.id;
import com.kakao.keditor.widget.KeditorEditText;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import u0.h;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001A\u001B\u0010\u0004\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001A\u0013\u0010\u0007\u001A\u00020\u0006*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001A\u0013\u0010\t\u001A\u00020\u0003*\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001A\u0013\u0010\u000B\u001A\u00020\u0003*\u00020\u0000H\u0000¢\u0006\u0004\b\u000B\u0010\n\u001A\u0013\u0010\f\u001A\u00020\u0003*\u00020\u0000H\u0000¢\u0006\u0004\b\f\u0010\n\u001A\u0013\u0010\r\u001A\u00020\u0003*\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\n\u001A\u0017\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u000F0\u000E*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001AC\u0010\u0010\u001A\n\u0012\u0004\u0012\u00020\u000F\u0018\u00010\u000E*\u00020\u00002\u0010\b\u0002\u0010\u0013\u001A\n\u0012\u0004\u0012\u00020\u000F\u0018\u00010\u00122\u0016\b\u0002\u0010\u0015\u001A\u0010\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014¢\u0006\u0004\b\u0010\u0010\u0016\u001A\u0017\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\u00170\u000E*\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0011\u001AC\u0010\u0018\u001A\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000E*\u00020\u00002\u0010\b\u0002\u0010\u0013\u001A\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00122\u0016\b\u0002\u0010\u0015\u001A\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0016\u001A\'\u0010\u001A\u001A\u0004\u0018\u00010\u0000*\u00020\u00002\u0012\u0010\u0019\u001A\u000E\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0014¢\u0006\u0004\b\u001A\u0010\u001B\u001A\u0019\u0010\u001E\u001A\u00020\u0006*\u00020\u00002\u0006\u0010\u001D\u001A\u00020\u001C¢\u0006\u0004\b\u001E\u0010\u001F\u001A\u0011\u0010 \u001A\u00020\u0003*\u00020\u0000¢\u0006\u0004\b \u0010\n¨\u0006!"}, d2 = {"Landroid/view/View;", "", "scale", "Lkotlin/L;", "setScale", "(Landroid/view/View;F)V", "", "hasIsEnableState", "(Landroid/view/View;)Z", "saveIsEnableState", "(Landroid/view/View;)V", "restoreIsEnableState", "disableWithChild", "disableFocusableWithChild", "", "Landroid/widget/EditText;", "findAllEditText", "(Landroid/view/View;)Ljava/util/List;", "", "list", "Lkotlin/Function1;", "onFound", "(Landroid/view/View;Ljava/util/List;LU7/l;)Ljava/util/List;", "Lcom/kakao/keditor/widget/KeditorEditText;", "findAllKeditorEditText", "condition", "findParent", "(Landroid/view/View;LU7/l;)Landroid/view/View;", "Landroid/view/ViewGroup;", "viewGroup", "isDescendentOf", "(Landroid/view/View;Landroid/view/ViewGroup;)Z", "setShadowBlur", "keditor_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class ViewStandardKt {
    public static final void disableFocusableWithChild(View view0) {
        A.checkNotNullParameter(view0, "<this>");
        view0.setFocusable(false);
        if(view0 instanceof ViewGroup) {
            int v = ((ViewGroup)view0).getChildCount();
            for(int v1 = 0; v1 < v; ++v1) {
                View view1 = ((ViewGroup)view0).getChildAt(v1);
                if(view1 instanceof ViewGroup) {
                    ViewStandardKt.disableFocusableWithChild(view1);
                }
                else {
                    view1.setFocusable(false);
                }
            }
        }
    }

    public static final void disableWithChild(View view0) {
        A.checkNotNullParameter(view0, "<this>");
        view0.setEnabled(false);
        if(view0 instanceof ViewGroup) {
            int v = ((ViewGroup)view0).getChildCount();
            for(int v1 = 0; v1 < v; ++v1) {
                View view1 = ((ViewGroup)view0).getChildAt(v1);
                if(view1 instanceof ViewGroup) {
                    ViewStandardKt.disableWithChild(view1);
                }
                else {
                    view1.setEnabled(false);
                }
            }
        }
    }

    public static final List findAllEditText(View view0) {
        A.checkNotNullParameter(view0, "<this>");
        if(!(view0 instanceof ViewGroup)) {
            return view0 instanceof EditText ? f0.listOf(view0) : h0.emptyList();
        }
        List list0 = ViewStandardKt.findAllEditText$default(view0, new ArrayList(), null, 2, null);
        return list0 == null ? h0.emptyList() : list0;
    }

    public static final List findAllEditText(View view0, List list0, l l0) {
        A.checkNotNullParameter(view0, "<this>");
        if(view0 instanceof ViewGroup) {
            int v = ((ViewGroup)view0).getChildCount();
            if(v >= 0) {
                for(int v1 = 0; true; ++v1) {
                    View view1 = ((ViewGroup)view0).getChildAt(v1);
                    if(view1 != null) {
                        ViewStandardKt.findAllEditText(view1, list0, l0);
                    }
                    if(v1 == v) {
                        break;
                    }
                }
            }
        }
        else if(view0 instanceof EditText) {
            if(list0 != null) {
                list0.add(view0);
            }
            if(l0 != null) {
                l0.invoke(view0);
            }
        }
        return list0;
    }

    public static List findAllEditText$default(View view0, List list0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = null;
        }
        if((v & 2) != 0) {
            l0 = null;
        }
        return ViewStandardKt.findAllEditText(view0, list0, l0);
    }

    public static final List findAllKeditorEditText(View view0) {
        A.checkNotNullParameter(view0, "<this>");
        if(!(view0 instanceof ViewGroup)) {
            return view0 instanceof KeditorEditText ? f0.listOf(view0) : h0.emptyList();
        }
        List list0 = ViewStandardKt.findAllKeditorEditText$default(view0, new ArrayList(), null, 2, null);
        return list0 == null ? h0.emptyList() : list0;
    }

    public static final List findAllKeditorEditText(View view0, List list0, l l0) {
        A.checkNotNullParameter(view0, "<this>");
        if(view0 instanceof ViewGroup) {
            int v = ((ViewGroup)view0).getChildCount();
            if(v >= 0) {
                for(int v1 = 0; true; ++v1) {
                    View view1 = ((ViewGroup)view0).getChildAt(v1);
                    if(view1 != null) {
                        ViewStandardKt.findAllKeditorEditText(view1, list0, l0);
                    }
                    if(v1 == v) {
                        break;
                    }
                }
            }
        }
        else if(view0 instanceof KeditorEditText) {
            if(list0 != null) {
                list0.add(view0);
            }
            if(l0 != null) {
                l0.invoke(view0);
            }
        }
        return list0;
    }

    public static List findAllKeditorEditText$default(View view0, List list0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = null;
        }
        if((v & 2) != 0) {
            l0 = null;
        }
        return ViewStandardKt.findAllKeditorEditText(view0, list0, l0);
    }

    public static final View findParent(View view0, l l0) {
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(l0, "condition");
        if(view0.getParent() instanceof View) {
            ViewParent viewParent0 = view0.getParent();
            A.checkNotNull(viewParent0, "null cannot be cast to non-null type android.view.View");
            if(((Boolean)l0.invoke(((View)viewParent0))).booleanValue()) {
                ViewParent viewParent1 = view0.getParent();
                A.checkNotNull(viewParent1, "null cannot be cast to non-null type android.view.View");
                return (View)viewParent1;
            }
            ViewParent viewParent2 = view0.getParent();
            A.checkNotNull(viewParent2, "null cannot be cast to non-null type android.view.View");
            return ViewStandardKt.findParent(((View)viewParent2), l0);
        }
        return null;
    }

    public static final boolean hasIsEnableState(View view0) {
        A.checkNotNullParameter(view0, "<this>");
        return view0.getTag(id.is_enabled) != null;
    }

    public static final boolean isDescendentOf(View view0, ViewGroup viewGroup0) {
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(viewGroup0, "viewGroup");
        return ViewStandardKt.findParent(view0, new l(viewGroup0) {
            final ViewGroup $viewGroup;

            {
                this.$viewGroup = viewGroup0;
                super(1);
            }

            public final Boolean invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                return Boolean.valueOf(A.areEqual(view0, this.$viewGroup));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((View)object0));
            }
        }) != null;
    }

    public static final void restoreIsEnableState(View view0) {
        A.checkNotNullParameter(view0, "<this>");
        Object object0 = view0.getTag(id.is_enabled);
        Boolean boolean0 = object0 instanceof Boolean ? ((Boolean)object0) : null;
        view0.setEnabled((boolean0 == null ? true : boolean0.booleanValue()));
    }

    public static final void saveIsEnableState(View view0) {
        A.checkNotNullParameter(view0, "<this>");
        view0.setTag(id.is_enabled, Boolean.valueOf(view0.isEnabled()));
    }

    public static final void setScale(View view0, float f) {
        A.checkNotNullParameter(view0, "<this>");
        view0.setScaleX(f);
        view0.setScaleY(f);
    }

    public static final void setShadowBlur(View view0) {
        A.checkNotNullParameter(view0, "<this>");
        view0.setElevation(UnitConversionKt.dp2px(6.0f));
        view0.setOutlineSpotShadowColor(h.getColor(view0.getContext(), color.ke_zeplin_color_01_05per_light_only));
    }
}

