package com.faceAI.demo.SysCamera.verify;

import androidx.appcompat.app.AlertDialog;
import com.faceAI.demo.R;

/** 同一次核验中的各类失败共用三次重试机会。每个 Activity 持有自己的实例。 */
final class VerifyRetryDialog {
    private static final int MAX_RETRIES = 3;
    private final Runnable retry;
    private int retryCount;

    VerifyRetryDialog(Runnable retry) {
        this.retry = retry;
    }

    void show(AlertDialog.Builder dialog, Runnable finishWithFailure) {
        dialog.setCancelable(false)
                .setNegativeButton(R.string.device_list_cancel_button, (d, which) -> finishWithFailure.run())
                .setPositiveButton(retryCount < MAX_RETRIES ? R.string.retry : R.string.confirm, (d, which) -> {
                    if (retryCount < MAX_RETRIES) {
                        retry.run();
                    } else {
                        finishWithFailure.run();
                    }
                    retryCount++;
                }).show();
    }
}
