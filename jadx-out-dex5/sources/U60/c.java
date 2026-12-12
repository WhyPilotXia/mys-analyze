package U60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c implements android.hardware.SensorEventListener {
    public android.hardware.SensorManager a;
    public float b;
    public boolean e;
    public float f;
    public int c = -2;
    public java.util.Map<java.lang.String, java.lang.String> d = new java.util.HashMap();
    public int g = 0;
    public java.util.List<java.lang.Float> h = new java.util.ArrayList();

    public c(android.content.Context context) {
        this.b = -1.0f;
        this.e = false;
        this.f = -1.0f;
        android.hardware.SensorManager sensorManager = (android.hardware.SensorManager) context.getSystemService("sensor");
        this.a = sensorManager;
        android.hardware.Sensor defaultSensor = sensorManager.getDefaultSensor(5);
        if (defaultSensor != null) {
            this.a.registerListener(this, defaultSensor, 0);
            float maximumRange = defaultSensor.getMaximumRange();
            this.f = maximumRange;
            this.d.put("MAX_RANGE", java.lang.String.valueOf(maximumRange));
            if (this.f == 0.0f) {
                com.dtf.face.log.RecordService.getInstance().recordEvent(com.dtf.face.log.RecordLevel.LOG_INFO, "sensorEx", new java.lang.String[]{"maxRange", java.lang.String.valueOf(this.f)});
            }
        } else {
            this.e = true;
            this.d.put("MAX_RANGE", java.lang.String.valueOf(-1000000));
            this.b = -1000000.0f;
        }
        this.d.put("NO_MOON", java.lang.String.valueOf(0.001f));
        this.d.put("FULLMOON", java.lang.String.valueOf(0.25f));
        this.d.put("CLOUDY", java.lang.String.valueOf(100.0f));
        this.d.put("SUNRISE", java.lang.String.valueOf(400.0f));
        this.d.put("OVERCAST", java.lang.String.valueOf(10000.0f));
        this.d.put("SHADE", java.lang.String.valueOf(20000.0f));
        this.d.put("SUNLIGHT", java.lang.String.valueOf(110000.0f));
        this.d.put("SUNLIGHT_MAX", java.lang.String.valueOf(120000.0f));
    }

    public void a() {
        if (this.g > 0 || this.h.size() > 0) {
            com.dtf.face.log.RecordService.getInstance().recordEvent(com.dtf.face.log.RecordLevel.LOG_INFO, "sensorEx", new java.lang.String[]{"zeroValueCount", java.lang.String.valueOf(this.g), "outOfRangeValues", java.util.Arrays.toString(this.h.toArray()), "maxRange", java.lang.String.valueOf(this.f)});
            this.h.clear();
        }
        android.hardware.SensorManager sensorManager = this.a;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
            this.a = null;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(android.hardware.Sensor sensor, int i) {
        this.c = i;
        if (!this.d.containsKey("SENSOR_INFO")) {
            this.d.put("SENSOR_INFO", sensor.toString());
        }
        this.d.put("SENSOR_ACCURACY", java.lang.String.valueOf(i));
        if (i < 3) {
            com.dtf.face.log.RecordService.getInstance().recordEvent(com.dtf.face.log.RecordLevel.LOG_INFO, "sensorEx", new java.lang.String[]{"accuracy", java.lang.String.valueOf(i)});
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(android.hardware.SensorEvent sensorEvent) {
        this.e = true;
        if (sensorEvent.sensor.getType() == 5) {
            float f = sensorEvent.values[0];
            this.b = f;
            if (f == 0.0f) {
                this.g++;
            }
            float f2 = this.f;
            if (f2 <= 0.0f || f <= f2) {
                return;
            }
            this.h.add(java.lang.Float.valueOf(f));
        }
    }
}
