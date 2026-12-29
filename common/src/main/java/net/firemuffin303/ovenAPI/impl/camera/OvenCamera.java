package net.firemuffin303.ovenAPI.impl.camera;

public record OvenCamera(float intensity, float startIntensity, float tickTimer, float endTick) {
    public OvenCamera() {
        this(0, 0, 0, 0);
    }


}
