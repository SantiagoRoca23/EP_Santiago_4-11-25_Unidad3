package com.example.ep_santiago_4_11_25_unidad3;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class AcelerometroFragment extends Fragment implements SensorEventListener {
    private SensorManager sensorManager;
    private Sensor acelerometro;
    private TextView xTextView, yTextView, zTextView;
    private float lastX, lastY, lastZ;
    private long lastUpdate = 0;
    private OnMovimientoListener movimientoListener;

    public interface OnMovimientoListener {
        void onMovimientoDetectado();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_acelerometro, container, false);
        xTextView = view.findViewById(R.id.textViewX);
        yTextView = view.findViewById(R.id.textViewY);
        zTextView = view.findViewById(R.id.textViewZ);
        return view;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnMovimientoListener) {
            movimientoListener = (OnMovimientoListener) context;
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (sensorManager != null && acelerometro != null) {
            sensorManager.registerListener(this, acelerometro, SensorManager.SENSOR_DELAY_UI);
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        sensorManager = (SensorManager) requireActivity().getSystemService(Context.SENSOR_SERVICE);
        if (sensorManager != null) {
            acelerometro = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        }
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];
            xTextView.setText("X: " + x);
            yTextView.setText("Y: " + y);
            zTextView.setText("Z: " + z);
            long curTime = System.currentTimeMillis();
            if ((curTime - lastUpdate) > 500) {
                float delta = Math.abs(x + y + z - lastX - lastY - lastZ);
                if (delta > 2) { // Umbral básico para movimiento
                    if (movimientoListener != null) movimientoListener.onMovimientoDetectado();
                }
                lastX = x;
                lastY = y;
                lastZ = z;
                lastUpdate = curTime;
            }
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {}
}
