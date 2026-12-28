package net.firemuffin303.ovenAPI.api.command;

import org.apache.logging.log4j.util.InternalApi;

import java.util.ArrayList;
import java.util.List;

public class CommandRegistry {
    private static final List<CommandHandler> COMMAND_HANDLERS = new ArrayList<>();

    public static void register(CommandHandler commandHandler){
        COMMAND_HANDLERS.add(commandHandler);
    }

    @InternalApi
    public static List<CommandHandler> getCommandHandlers() {
        return COMMAND_HANDLERS;
    }
}
