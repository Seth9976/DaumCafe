package com.kakao.keditor.plugin.pluginspec.imagegrid.editor;

import U7.p;
import android.view.View;
import androidx.lifecycle.D0;
import androidx.lifecycle.E0;
import com.kakao.keditor.plugin.pluginspec.imagegrid.editor.actions.OnAddClicked;
import com.kakao.keditor.plugin.pluginspec.imagegrid.editor.actions.OnCloseClicked;
import com.kakao.keditor.plugin.pluginspec.imagegrid.editor.actions.OnConfirmClicked;
import com.kakao.keditor.plugin.pluginspec.imagegrid.editor.actions.OnDeleteClicked;
import com.kakao.keditor.plugin.pluginspec.imagegrid.editor.actions.OnEditClicked;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.O;
import kotlinx.coroutines.flow.U;
import kotlinx.coroutines.flow.Y;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.l;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000B\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u000B\u0010\bJ\u0015\u0010\f\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\f\u0010\bR\u001A\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u000E0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000F\u0010\u0010R\u001D\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u000E0\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001A\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/editor/ImageGridViewModel;", "Landroidx/lifecycle/D0;", "<init>", "()V", "Landroid/view/View;", "v", "Lkotlin/L;", "onCloseClicked", "(Landroid/view/View;)V", "onDeleteClicked", "onAddClicked", "onEditClicked", "onConfirmClicked", "Lkotlinx/coroutines/flow/O;", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/editor/actions/Action;", "_action", "Lkotlinx/coroutines/flow/O;", "Lkotlinx/coroutines/flow/U;", "action", "Lkotlinx/coroutines/flow/U;", "getAction", "()Lkotlinx/coroutines/flow/U;", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ImageGridViewModel extends D0 {
    private final O _action;
    private final U action;

    public ImageGridViewModel() {
        super();
        O o0 = Y.MutableSharedFlow$default(0, 0, null, 7, null);
        this._action = o0;
        this.action = j.asSharedFlow(o0);
    }

    public final U getAction() {
        return this.action;
    }

    public final void onAddClicked(View view0) {
        A.checkNotNullParameter(view0, "v");
        l.launch$default(E0.getViewModelScope(this), null, null, new p(null) {
            int label;

            {
                ImageGridViewModel.this = imageGridViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.keditor.plugin.pluginspec.imagegrid.editor.ImageGridViewModel.onAddClicked.1(ImageGridViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.keditor.plugin.pluginspec.imagegrid.editor.ImageGridViewModel.onAddClicked.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return ImageGridViewModel.this._action.emit(OnAddClicked.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public final void onCloseClicked(View view0) {
        A.checkNotNullParameter(view0, "v");
        l.launch$default(E0.getViewModelScope(this), null, null, new p(null) {
            int label;

            {
                ImageGridViewModel.this = imageGridViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.keditor.plugin.pluginspec.imagegrid.editor.ImageGridViewModel.onCloseClicked.1(ImageGridViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.keditor.plugin.pluginspec.imagegrid.editor.ImageGridViewModel.onCloseClicked.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return ImageGridViewModel.this._action.emit(OnCloseClicked.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public final void onConfirmClicked(View view0) {
        A.checkNotNullParameter(view0, "v");
        l.launch$default(E0.getViewModelScope(this), null, null, new p(null) {
            int label;

            {
                ImageGridViewModel.this = imageGridViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.keditor.plugin.pluginspec.imagegrid.editor.ImageGridViewModel.onConfirmClicked.1(ImageGridViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.keditor.plugin.pluginspec.imagegrid.editor.ImageGridViewModel.onConfirmClicked.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return ImageGridViewModel.this._action.emit(OnConfirmClicked.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public final void onDeleteClicked(View view0) {
        A.checkNotNullParameter(view0, "v");
        l.launch$default(E0.getViewModelScope(this), null, null, new p(null) {
            int label;

            {
                ImageGridViewModel.this = imageGridViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.keditor.plugin.pluginspec.imagegrid.editor.ImageGridViewModel.onDeleteClicked.1(ImageGridViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.keditor.plugin.pluginspec.imagegrid.editor.ImageGridViewModel.onDeleteClicked.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return ImageGridViewModel.this._action.emit(OnDeleteClicked.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public final void onEditClicked(View view0) {
        A.checkNotNullParameter(view0, "v");
        l.launch$default(E0.getViewModelScope(this), null, null, new p(null) {
            int label;

            {
                ImageGridViewModel.this = imageGridViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.keditor.plugin.pluginspec.imagegrid.editor.ImageGridViewModel.onEditClicked.1(ImageGridViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.keditor.plugin.pluginspec.imagegrid.editor.ImageGridViewModel.onEditClicked.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return ImageGridViewModel.this._action.emit(OnEditClicked.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }
}

