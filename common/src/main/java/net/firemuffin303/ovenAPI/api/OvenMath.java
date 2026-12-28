package net.firemuffin303.ovenAPI.api;

import net.minecraft.util.Mth;

public class OvenMath {

    public static float remap(float iMin, float iMax, float oMin, float oMax, float progress){
        float t = Mth.inverseLerp(progress,iMin,iMax);
        return lerp(oMin,oMax,t);
    }


    public static float lerp(float min,float max,float progress){
        return (1-progress) * min+ max * progress;
    }
}
