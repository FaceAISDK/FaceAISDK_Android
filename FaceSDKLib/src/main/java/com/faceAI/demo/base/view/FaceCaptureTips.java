package com.faceAI.demo.base.view;

import static com.ai.face.faceVerify.verify.VerifyStatus.ALIVE_DETECT_TYPE_ENUM.*;
import static com.ai.face.faceVerify.verify.VerifyStatus.VERIFY_DETECT_TIPS_ENUM.*;

import androidx.annotation.StringRes;
import com.faceAI.demo.R;

/** 人脸采集页共用的提示。返回 0 时，保留画面上已有的文字。 */
public final class FaceCaptureTips {
    private FaceCaptureTips() {}

    @StringRes
    public static int messageFor(int actionCode) {
        switch (actionCode) {
            case NO_FACE_REPEATEDLY:
                return R.string.no_face_detected_tips;
            case FACE_TOO_SMALL:
                return R.string.come_closer_tips;
            case FACE_TOO_LARGE:
                return R.string.far_away_tips;
            case CLOSE_EYE:
                return R.string.no_close_eye_tips;
            case HEAD_CENTER:
                return R.string.keep_face_tips;
            case TILT_HEAD:
                return R.string.no_tilt_head_tips;
            case HEAD_LEFT:
                return R.string.head_turn_left_tips;
            case HEAD_RIGHT:
                return R.string.head_turn_right_tips;
            case HEAD_UP:
                return R.string.no_look_up_tips;
            case HEAD_DOWN:
                return R.string.no_look_down_tips;
            default:
                return 0;
        }
    }
}
