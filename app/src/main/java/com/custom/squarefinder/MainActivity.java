package com.custom.squarefinder;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;

import com.github.ma1co.pmcademo.app.BaseActivity;
import com.sony.scalar.hardware.CameraEx;

import java.io.IOException;

public class MainActivity extends BaseActivity implements SurfaceHolder.Callback {
    private static final String TAG = "Square";

    private CameraEx camera;
    private SurfaceHolder surfaceHolder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Window window = getWindow();
        window.setFormat(PixelFormat.TRANSPARENT);
        window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        FrameLayout root = new FrameLayout(this);
        root.setBackgroundDrawable(null);

        SurfaceView surfaceView = new SurfaceView(this);
        surfaceView.setZOrderOnTop(false);
        surfaceView.setZOrderMediaOverlay(false);
        surfaceHolder = surfaceView.getHolder();
        surfaceHolder.setFormat(PixelFormat.TRANSPARENT);
        surfaceHolder.setType(SurfaceHolder.SURFACE_TYPE_PUSH_BUFFERS);
        root.addView(surfaceView, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT));

        View overlay = new View(this) {
            private final Paint paint = new Paint();

            {
                paint.setColor(Color.BLACK);
                paint.setStyle(Paint.Style.FILL);
            }

            @Override
            protected void onDraw(Canvas canvas) {
                int width = getWidth();
                int height = getHeight();
                float squareSize = Math.min(width, height);
                float left = (width - squareSize) / 2.0f;
                float right = left + squareSize;
                canvas.drawRect(0, 0, left, height, paint);
                canvas.drawRect(right, 0, width, height, paint);
            }
        };
        overlay.setBackgroundDrawable(null);
        root.addView(overlay, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT));

        setContentView(root);
    }

    @Override
    protected void setColorDepth(boolean highQuality) {
        super.setColorDepth(false);
    }

    @Override
    protected void onResume() {
        super.onResume();
        camera = CameraEx.open(0, null);
        surfaceHolder.addCallback(this);
    }

    @Override
    protected void onPause() {
        if (camera != null) {
            camera.getNormalCamera().stopPreview();
            camera.release();
            camera = null;
        }
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this);
        }
        super.onPause();
    }

    @Override
    public void surfaceCreated(SurfaceHolder holder) {
        try {
            camera.getNormalCamera().setPreviewDisplay(holder);
            camera.getNormalCamera().startPreview();
        } catch (IOException e) {
            Log.e(TAG, "Unable to attach the camera preview surface", e);
        }
    }

    @Override
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
    }

    @Override
    public void surfaceDestroyed(SurfaceHolder holder) {
    }

    @Override
    protected boolean onFocusKeyDown() {
        camera.getNormalCamera().autoFocus(null);
        return true;
    }

    @Override
    protected boolean onFocusKeyUp() {
        camera.getNormalCamera().cancelAutoFocus();
        return true;
    }

    @Override
    protected boolean onShutterKeyDown() {
        camera.getNormalCamera().takePicture(null, null, null);
        return true;
    }

    @Override
    protected boolean onShutterKeyUp() {
        camera.cancelTakePicture();
        return true;
    }

    @Override
    protected boolean onMenuKeyDown() {
        finish();
        return true;
    }

    @Override
    protected boolean onDeleteKeyDown() {
        finish();
        return true;
    }
}
