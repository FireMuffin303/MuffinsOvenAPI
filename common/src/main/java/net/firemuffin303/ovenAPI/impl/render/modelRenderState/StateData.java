package net.firemuffin303.ovenAPI.impl.render.modelRenderState;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public class StateData {
    private Map<String,Object> data;

    protected StateData(Map<String,Object> map){
        this.data = map;
    }

    protected StateData(){
        this(new HashMap<>());
    }

    public ItemStack getRightHandStack(){
        return (ItemStack) this.getDataOrDefault("rightHandItemStack",ItemStack.EMPTY);
    }

    public ItemStack getLeftHandStack(){
        return (ItemStack) this.getDataOrDefault("leftHandItemStack",ItemStack.EMPTY);
    }

    public HumanoidModel.ArmPose getRightArmPos(){
        return (HumanoidModel.ArmPose) this.getDataOrDefault("rightArmPose", HumanoidModel.ArmPose.EMPTY);
    }

    public HumanoidModel.ArmPose getLeftArmPose(){
        return (HumanoidModel.ArmPose) this.getDataOrDefault("leftArmPose", HumanoidModel.ArmPose.EMPTY);
    }

    public HumanoidArm getMainArm(){
        return (HumanoidArm) this.getDataOrDefault("mainArm", HumanoidArm.RIGHT);
    }

    public Object getData(String id){
        return this.data.getOrDefault(id,null);
    }

    public Object getDataOrDefault(String id,Object defaultValue){
        return this.data.getOrDefault(id,defaultValue);
    }

    public Map<String, Object> getData() {
        return data;
    }

    public static <T> StateData createData(T object){
        try{
            Map<String, Object> data = new HashMap<>();

            for(Field field : object.getClass().getFields()){
                data.put(field.getName(),field.get(object));
            }

            return new StateData(data);

        }catch (Exception e){
            return new StateData();
        }
    }
}
