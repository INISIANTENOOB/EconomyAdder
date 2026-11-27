package com.economyadder.command.discord;

import github.scarsz.discordsrv.dependencies.jda.api.entities.Message;

/**
 * @author INISIANTENOOB
 */
public interface Command {

    void execute(Message message, String[] args);

}
