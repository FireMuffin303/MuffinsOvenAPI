package net.firemuffin303.ovenAPI;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import net.firemuffin303.ovenAPI.api.command.CommandHandler;
import net.firemuffin303.ovenAPI.api.command.CommandRegistry;
import net.firemuffin303.ovenAPI.impl.attacking.AttackWhileUsingItem;
import net.firemuffin303.ovenAPI.impl.camera.CameraAPI;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.resources.Identifier;

// This class is part of the common project meaning it is shared between all supported loaders. Code written here can only
// import and access the vanilla codebase, libraries used by vanilla, and optionally third party libraries that provide
// common compatible binaries. This means common code can not directly use loader specific concepts such as Forge events
// however it will be compatible with all supported mod loaders.
public class MuffinsOvenAPICommon {

    // The loader specific projects are able to import and use any code from the common project. This allows you to
    // write the majority of your code here and load it from your loader specific projects. This example has some
    // code that gets invoked by the entry point of the loader specific projects.
    public static void init() {
        AttackWhileUsingItem.init();
        CameraAPI.init();

        CommandRegistry.register(new CommandHandler() {
            @Override
            public void handle(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext buildContext, Commands.CommandSelection selection) {
                dispatcher.register(
                        Commands.literal("ovenAPI:shoulder")
                                .then(Commands.literal("set")
                                        .then(Commands.argument("player",EntityArgument.player())
                                                .then(Commands.literal("left")
                                                        .then(Commands.argument("entity", EntityArgument.entity())
                                                                .executes(context -> {
                                                                    return Command.SINGLE_SUCCESS;
                                                                })
                                                        )
                                                )
                                                .then(Commands.literal("right")
                                                        .then(Commands.argument("entity", EntityArgument.entity())
                                                                .executes(context -> {
                                                                    return Command.SINGLE_SUCCESS;
                                                                })
                                                        )
                                                )
                                        )
                                )
                                .then(Commands.literal("unset")
                                        .then(Commands.argument("player",EntityArgument.player())
                                                .then(Commands.literal("left")
                                                        .executes(context -> {
                                                            return Command.SINGLE_SUCCESS;
                                                        })
                                                )
                                                .then(Commands.literal("right")
                                                        .executes(context -> {
                                                            return Command.SINGLE_SUCCESS;
                                                        })
                                                )
                                        )
                                )
                );


            }
        });
    }

    public static Identifier createID(String id){
        return Identifier.fromNamespaceAndPath(Constants.MOD_ID,id);
    }
}