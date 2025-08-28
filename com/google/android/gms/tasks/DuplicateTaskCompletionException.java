package com.google.android.gms.tasks;

import N4.j;

public final class DuplicateTaskCompletionException extends IllegalStateException {
    private DuplicateTaskCompletionException(String s, Throwable throwable0) {
        super(s, throwable0);
    }

    public static IllegalStateException of(j j0) {
        if(!j0.isComplete()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception exception0 = j0.getException();
        if(exception0 != null) {
            return new DuplicateTaskCompletionException("Complete with: failure", exception0);
        }
        if(j0.isSuccessful()) {
            return new DuplicateTaskCompletionException("Complete with: " + ("result " + j0.getResult()), null);
        }
        return j0.isCanceled() ? new DuplicateTaskCompletionException("Complete with: cancellation", null) : new DuplicateTaskCompletionException("Complete with: unknown issue", null);
    }
}

