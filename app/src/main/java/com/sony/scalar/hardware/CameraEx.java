package com.sony.scalar.hardware;

import android.hardware.Camera;
import android.view.SurfaceHolder;

import java.io.IOException;

public final class CameraEx {
    private final Camera camera;
    private final NormalCamera normalCamera;

    private CameraEx(Camera camera) {
        this.camera = camera;
        this.normalCamera = new NormalCamera(camera);
    }

    public static CameraEx open(int cameraId, Object parameters) {
        return new CameraEx(Camera.open(cameraId));
    }

    public NormalCamera getNormalCamera() {
        return normalCamera;
    }

    public void cancelTakePicture() {
    }

    public void release() {
        camera.release();
    }

    public static final class NormalCamera {
        private final Camera camera;

        private NormalCamera(Camera camera) {
            this.camera = camera;
        }

        public void setPreviewDisplay(SurfaceHolder holder) throws IOException {
            camera.setPreviewDisplay(holder);
        }

        public void startPreview() {
            camera.startPreview();
        }

        public void stopPreview() {
            camera.stopPreview();
        }

        public void autoFocus(Camera.AutoFocusCallback callback) {
            camera.autoFocus(callback);
        }

        public void cancelAutoFocus() {
            camera.cancelAutoFocus();
        }

        public void takePicture(Camera.ShutterCallback shutter,
                                Camera.PictureCallback raw,
                                Camera.PictureCallback jpeg) {
            camera.takePicture(shutter, raw, jpeg);
        }
    }
}
