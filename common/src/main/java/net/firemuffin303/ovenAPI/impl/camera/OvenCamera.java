package net.firemuffin303.ovenAPI.impl.camera;

public class OvenCamera {
    public final float intensity;
    public final float startIntensity;
    public final float startTick;
    public final float endTick;

    public OvenCamera(){
        this(0,0,0,0);
    }

    public OvenCamera(float intensity,float startIntensity,float startTick,float endTick){
        this.intensity = intensity;
        this.startIntensity = startIntensity;
        this.startTick = startTick;
        this.endTick = endTick;
    }


}
