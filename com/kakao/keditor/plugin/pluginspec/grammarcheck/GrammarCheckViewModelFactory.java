package com.kakao.keditor.plugin.pluginspec.grammarcheck;

import androidx.lifecycle.D0;
import androidx.lifecycle.J0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;
import n1.c;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\'\u0010\n\u001A\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001A\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\n\u0010\u000BR\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarCheckViewModelFactory;", "Landroidx/lifecycle/J0;", "Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarCheckRepository;", "repository", "<init>", "(Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarCheckRepository;)V", "Landroidx/lifecycle/D0;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/D0;", "Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarCheckRepository;", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class GrammarCheckViewModelFactory implements J0 {
    private final GrammarCheckRepository repository;

    public GrammarCheckViewModelFactory(GrammarCheckRepository grammarCheckRepository0) {
        A.checkNotNullParameter(grammarCheckRepository0, "repository");
        super();
        this.repository = grammarCheckRepository0;
    }

    @Override  // androidx.lifecycle.J0
    public D0 create(Class class0) {
        A.checkNotNullParameter(class0, "modelClass");
        if(!class0.isAssignableFrom(GrammarCheckViewModel.class)) {
            throw new IllegalArgumentException();
        }
        return new GrammarCheckViewModel(this.repository);
    }

    @Override  // androidx.lifecycle.J0
    public D0 create(Class class0, c c0) {
        return J0.super.create(class0, c0);
    }

    @Override  // androidx.lifecycle.J0
    public D0 create(d d0, c c0) {
        return J0.super.create(d0, c0);
    }
}

